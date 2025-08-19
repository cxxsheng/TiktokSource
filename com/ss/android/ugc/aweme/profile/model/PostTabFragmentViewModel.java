package com.ss.android.ugc.aweme.profile.model;

import X.C0M64;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PostTabFragmentViewModel extends ViewModel {
    public static final Companion Companion = new Companion();
    public final C0M64<Boolean> _inFilterRequest;
    public final LiveData<Boolean> inFilterRequest;
    public C0M64<Integer> filterType = new C0M64<>();
    public MutableLiveData<Integer> tabType = new MutableLiveData<>();

    public final C0M64<Integer> Yk1() {
        return this.filterType;
    }

    public final MutableLiveData<Integer> Zk1() {
        return this.tabType;
    }

    public PostTabFragmentViewModel() {
        C0M64<Boolean> c0m64 = new C0M64<>();
        this._inFilterRequest = c0m64;
        this.inFilterRequest = c0m64;
        this.filterType.setValue(-1);
    }

    public static final class Companion {
        @JvmStatic
        public static PostTabFragmentViewModel LIZ(Fragment fragment) {
            Intrinsics.checkNotNull(fragment);
            return (PostTabFragmentViewModel) ViewModelProviders.of(fragment).get(PostTabFragmentViewModel.class);
        }
    }

    public final void Cq0(boolean z) {
        this._inFilterRequest.setValue(Boolean.valueOf(z));
    }
}
