package com.bytedance.locallife.aweme.groupon.basic.utils;

import android.app.Application;
import com.bytedance.commerce.base.reflect.Reflect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ApplicationUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ApplicationUtil$application$2) new Function0<Application>() { // from class: com.bytedance.locallife.aweme.groupon.basic.utils.ApplicationUtil$application$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Application invoke() {
            Lazy lazy = ApplicationUtil.LIZ;
            Object obj = Reflect.onClass("android.app.ActivityThread").call("currentApplication").get();
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            return (Application) obj;
        }
    });

    public static Application LIZ() {
        return (Application) LIZ.getValue();
    }
}
