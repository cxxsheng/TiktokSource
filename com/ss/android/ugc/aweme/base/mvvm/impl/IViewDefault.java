package com.ss.android.ugc.aweme.base.mvvm.impl;

import X.C07L5;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.base.mvvm.IView;

/* loaded from: classes34.dex */
public abstract class IViewDefault<K extends C07L5> implements IView<K> {
    public View mView;

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public abstract /* synthetic */ void bind(C07L5 c07l5);

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public void refresh() {
    }

    @Override // com.ss.android.ugc.aweme.base.mvvm.IView
    public View getAndroidView() {
        return this.mView;
    }

    public Activity getActivity() {
        View androidView = getAndroidView();
        if (androidView == null) {
            return null;
        }
        return (Activity) androidView.getContext();
    }

    public Context getContext() {
        View androidView = getAndroidView();
        if (androidView == null) {
            return null;
        }
        return androidView.getContext();
    }

    public IViewDefault(Context context) {
    }
}
