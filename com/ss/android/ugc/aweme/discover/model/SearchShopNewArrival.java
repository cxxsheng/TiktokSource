package com.ss.android.ugc.aweme.discover.model;

import androidx.lifecycle.MutableLiveData;

/* loaded from: classes15.dex */
public final class SearchShopNewArrival {
    public static final SearchShopNewArrival INSTANCE = new SearchShopNewArrival();
    public static final MutableLiveData<Boolean> hasCheckedNewArrival = new MutableLiveData<>();

    public static MutableLiveData LIZ() {
        return hasCheckedNewArrival;
    }
}
