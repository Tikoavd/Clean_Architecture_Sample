package com.architecture.feature.home.domain.usecase

import com.architecture.core.domain.dispatchers.DispatchersProvider
import com.architecture.feature.home.domain.models.Category
import com.architecture.feature.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import org.koin.core.annotation.Factory

@Factory
class GetCategoriesUseCase(
    private val homeRepository: HomeRepository,
    private val dispatcherProvider: DispatchersProvider
) {
    operator fun invoke(): Flow<List<Category>> = homeRepository.getCategories()
        .flowOn(dispatcherProvider.io)
}
