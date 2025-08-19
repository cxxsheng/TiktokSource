package com.bytedance.android.shopping.api.ligo.api;

import android.net.Uri;

/* loaded from: classes7.dex */
public interface ILigoComponentRegistry {
    ILigoComponentFactory getComponentFactory(Uri uri);

    void register(Uri uri, ILigoComponentFactory iLigoComponentFactory);
}
