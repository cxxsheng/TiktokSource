package com.ss.android.ad.lynx.api.model;

import android.view.View;
import com.ss.android.excitingvideo.IRewardOneMoreFragmentListener;

/* loaded from: classes40.dex */
public class AdJs2NativeParams {
    public AdJs2NativeModel mAdJs2NativeModel;
    public View mLynxView;
    public IRewardOneMoreFragmentListener mRewardOneMoreFragmentListener;

    public AdJs2NativeModel getJs2NativeModel() {
        return this.mAdJs2NativeModel;
    }

    public View getLynxView() {
        return this.mLynxView;
    }

    public IRewardOneMoreFragmentListener getRewardOneMoreFragmentListener() {
        return this.mRewardOneMoreFragmentListener;
    }

    public void setLynxView(View view) {
        this.mLynxView = view;
    }

    public AdJs2NativeParams(AdJs2NativeModel adJs2NativeModel, IRewardOneMoreFragmentListener iRewardOneMoreFragmentListener) {
        this.mAdJs2NativeModel = adJs2NativeModel;
        this.mRewardOneMoreFragmentListener = iRewardOneMoreFragmentListener;
    }
}
