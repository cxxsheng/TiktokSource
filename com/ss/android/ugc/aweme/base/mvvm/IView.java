package com.ss.android.ugc.aweme.base.mvvm;

import X.C07L5;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes34.dex */
public interface IView<K extends C07L5> {
    /* synthetic */ void bind(C07L5 c07l5);

    IView create(Context context, ViewGroup viewGroup);

    View getAndroidView();

    /* synthetic */ void refresh();
}
