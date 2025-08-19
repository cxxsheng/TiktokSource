package com.bytedance.commerce.base.bundle;

import android.os.Bundle;
import android.util.ArrayMap;
import com.bytedance.commerce.base.reflect.Reflect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BundleUtilKt {
    public static final ArrayMap<String, Object> get__map(Bundle bundle) {
        Object obj = Reflect.on(bundle).field("mMap").get();
        Intrinsics.checkExpressionValueIsNotNull(obj, "Reflect.on(this)\n       …ld(\"mMap\")\n        .get()");
        return (ArrayMap) obj;
    }
}
