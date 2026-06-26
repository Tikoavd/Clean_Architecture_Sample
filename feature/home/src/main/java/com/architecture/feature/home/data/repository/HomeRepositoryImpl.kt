package com.architecture.feature.home.data.repository

import com.architecture.core.domain.utils.emitFlow
import com.architecture.feature.home.data.api.ProductsApi
import com.architecture.feature.home.domain.models.Category
import com.architecture.feature.home.domain.models.Product
import com.architecture.feature.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import org.koin.core.annotation.Single

@Single
class HomeRepositoryImpl(
    private val productsApi: ProductsApi
) : HomeRepository {

    private val cacheMutex = Mutex()
    private var cacheProducts: List<Product>? = null

    override fun getProducts(): Flow<List<Product>> = emitFlow {
        cacheMutex.withLock {
            if (cacheProducts == null) {
                cacheProducts = productsApi.getProducts().map { it.toDomain() }
            }
            cacheProducts.orEmpty()
        }
    }

    override fun getCategories(): Flow<List<Category>> = emitFlow {
        productsApi.getCategories().map { it.toDomain() }
    }
}
