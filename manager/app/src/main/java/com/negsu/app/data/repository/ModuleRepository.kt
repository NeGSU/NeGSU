package com.negsu.app.data.repository

import com.negsu.app.data.model.Module
import com.negsu.app.data.model.ModuleUpdateInfo

interface ModuleRepository {
    suspend fun getModules(): Result<List<Module>>
    suspend fun checkUpdate(module: Module): Result<ModuleUpdateInfo>
}
