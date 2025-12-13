package com.example.cofeeproject.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.cofeeproject.Domain.BannerModel
import com.example.cofeeproject.Domain.CategoryModel
import com.example.cofeeproject.Domain.ItemsModel
import com.example.cofeeproject.Repository.MainRepository

class MainViewModel: ViewModel() {
    private val repository = MainRepository()

    fun loadBanner(): LiveData<MutableList<BannerModel>>{
        return repository.loadBanner()
    }

    fun loadCategory(): LiveData<MutableList<CategoryModel>>
    {
        return repository.loadCategory()
    }
    fun loadPopular(): LiveData<MutableList<ItemsModel>>
    {
        return repository.loadPopular()
    }

    fun loadItems(categoryId: String): LiveData<MutableList<ItemsModel>>
    {
        return repository.loadItemCategory(categoryId)
    }

}