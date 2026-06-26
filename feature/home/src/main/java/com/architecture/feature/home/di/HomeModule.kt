package com.architecture.feature.home.di

import com.architecture.feature.home.data.api.ProductsApi
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.core.annotation.Single
import retrofit2.Retrofit

@Module
@ComponentScan("com.architecture.feature.home")
class HomeModule {

    @Single
    fun provideProductsApi(retrofit: Retrofit): ProductsApi =
        retrofit.create(ProductsApi::class.java)
}
