package com.babacan.hubxcase.domain.repository

import com.babacan.hubxcase.data.model.BlogCard
import com.babacan.hubxcase.data.model.PlantCategory
import kotlinx.coroutines.flow.Flow

interface PlantRepository {
    fun getQuestions(): Flow<Result<List<BlogCard>>>
    fun getCategories(): Flow<Result<List<PlantCategory>>>
}