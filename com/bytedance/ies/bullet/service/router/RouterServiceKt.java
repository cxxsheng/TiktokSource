package com.bytedance.ies.bullet.service.router;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class RouterServiceKt {
    public static final String getQueryParameterSafely(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!uri.isHierarchical()) {
            return null;
        }
        return uri.getQueryParameter(key);
    }
}
