package com.babacan.hubxcase.data.repository

import com.babacan.hubxcase.data.model.BlogCard
import com.babacan.hubxcase.data.model.PlantCategory
import com.babacan.hubxcase.domain.repository.PlantRepository
import com.babacan.hubxcase.data.service.PlantService
import kotlinx.coroutines.flow.Flow

import javax.inject.Inject

class PlantRepositoryImpl @Inject constructor(
    private val api: PlantService
) : PlantRepository {
    override fun getQuestions(): Flow<Result<List<BlogCard>>> {
        TODO("Not yet implemented")
    }

    override fun getCategories(): Flow<Result<List<PlantCategory>>> {
        TODO("Not yet implemented")
    }


}