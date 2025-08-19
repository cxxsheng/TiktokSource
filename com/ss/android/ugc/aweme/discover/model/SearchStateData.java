package com.ss.android.ugc.aweme.discover.model;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SearchStateData extends ViewModel {
    public MutableLiveData<Integer> searchStateData;

    public final MutableLiveData<Integer> Yk1() {
        if (this.searchStateData == null) {
            this.searchStateData = new MutableLiveData<>();
        }
        MutableLiveData<Integer> mutableLiveData = this.searchStateData;
        Intrinsics.checkNotNull(mutableLiveData, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<kotlin.Int>");
        return mutableLiveData;
    }
}
