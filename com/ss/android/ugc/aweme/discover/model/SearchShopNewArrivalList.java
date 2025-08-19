package com.ss.android.ugc.aweme.discover.model;

import androidx.lifecycle.MutableLiveData;
import java.util.Map;

/* loaded from: classes13.dex */
public final class SearchShopNewArrivalList {
    public static final SearchShopNewArrivalList INSTANCE = new SearchShopNewArrivalList();
    public static final MutableLiveData<Map<String, Boolean>> hasCheckedNewArrivalList = new MutableLiveData<>();

    public final MutableLiveData<Map<String, Boolean>> getHasCheckedNewArrivalList() {
        return hasCheckedNewArrivalList;
    }
}
