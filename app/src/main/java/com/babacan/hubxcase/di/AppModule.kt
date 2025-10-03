package com.babacan.hubxcase.di

import com.babacan.hubxcase.data.repository.PlantRepositoryImpl
import com.babacan.hubxcase.data.service.PlantService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePlantRepository(
        service: PlantService
    ) : PlantRepositoryImpl {
         return PlantRepositoryImpl(service)
    }
}