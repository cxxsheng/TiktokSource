package com.ss.android.excitingvideo;

import X.C21433118nW;
import X.InterfaceC21285518Bm;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoCacheModel;

/* loaded from: classes40.dex */
public interface IRewardOneMoreFragmentListener {
    void addRewardStateView(int i);

    boolean canChangeVideo();

    void createRewardOneMoreFragment(ExcitingAdParamsModel excitingAdParamsModel, VideoCacheModel videoCacheModel);

    boolean getEnableRewardOneMore();

    LifecycleOwner getLifecycleOwner();

    C21433118nW getRewardOnceMoreAdParams();

    int getRewardOneMoreCount();

    InterfaceC21285518Bm getRewardOneMoreMiniAppListener();

    boolean removeRewardOneMoreFragment();

    void removeRewardStateView();

    void setLoadingDesc(int i, boolean z);
}
