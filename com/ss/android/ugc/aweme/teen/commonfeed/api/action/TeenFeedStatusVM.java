package com.ss.android.ugc.aweme.teen.commonfeed.api.action;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Pair;

/* loaded from: classes45.dex */
public final class TeenFeedStatusVM extends ViewModel {
    public final MutableLiveData<Boolean> a;
    public final MutableLiveData<Pair<Integer, Boolean>> b;
    public final MutableLiveData<Pair<Integer, Boolean>> c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData e;
    public final MutableLiveData f;
    public final MutableLiveData g;
    public final MutableLiveData h;

    public final LiveData<Pair<Integer, Boolean>> getCleanModeControlVis() {
        return this.g;
    }

    public final LiveData<Pair<Integer, Boolean>> getCleanModeEvent() {
        return this.f;
    }

    public final LiveData<Integer> getCleanModeExitMob() {
        return this.h;
    }

    public final LiveData<Boolean> getLandscapeAlbumTailVis() {
        return this.e;
    }

    public TeenFeedStatusVM() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        MutableLiveData<Pair<Integer, Boolean>> mutableLiveData2 = new MutableLiveData<>();
        this.b = mutableLiveData2;
        MutableLiveData<Pair<Integer, Boolean>> mutableLiveData3 = new MutableLiveData<>();
        this.c = mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4 = new MutableLiveData<>();
        this.d = mutableLiveData4;
        this.e = mutableLiveData;
        this.f = mutableLiveData2;
        this.g = mutableLiveData3;
        this.h = mutableLiveData4;
    }

    public final void mobCleanModeExit(Integer num) {
        this.d.setValue(num);
    }

    public final void setLandscapeAlbumTailVis(boolean z) {
        this.a.setValue(Boolean.valueOf(z));
    }

    public final void setCleanMode(Integer num, boolean z) {
        this.b.setValue(new Pair<>(num, Boolean.valueOf(z)));
    }

    public final void setCleanModeControlVis(Integer num, boolean z) {
        this.c.setValue(new Pair<>(num, Boolean.valueOf(z)));
    }
}
