package com.bytedance.ies.bullet.core;

import android.net.Uri;
import android.view.View;

/* loaded from: classes26.dex */
public interface OnGlobalLifeCycleListener {
    void onLoadUriFail(Uri uri, View view);

    void onLoadUriSuccess(Uri uri, View view);
}
