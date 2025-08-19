package com.ss.android.ugc.aweme.discover.model;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;

/* loaded from: classes15.dex */
public final class SearchScrollerViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final MutableLiveData<Boolean> stickyStatus = new MutableLiveData<>();
    public final MutableLiveData<Boolean> isPullUpVisible = new MutableLiveData<>();
    public final NextLiveData<ScrollPosition> mixTabScrollerPosition = new NextLiveData<>();

    public static final class Companion {
    }

    public final NextLiveData<ScrollPosition> Yk1() {
        return this.mixTabScrollerPosition;
    }

    public final MutableLiveData<Boolean> Zk1() {
        return this.stickyStatus;
    }

    public final MutableLiveData<Boolean> al1() {
        return this.isPullUpVisible;
    }
}
