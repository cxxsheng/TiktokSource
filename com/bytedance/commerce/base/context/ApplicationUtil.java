package com.bytedance.commerce.base.context;

import android.app.Application;
import com.bytedance.commerce.base.reflect.Reflect;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ApplicationUtil {
    public static final ApplicationUtil INSTANCE = new ApplicationUtil();
    public static final Lazy application$delegate = LazyKt__LazyJVMKt.lazy((ApplicationUtil$application$2) new Function0<Application>() { // from class: com.bytedance.commerce.base.context.ApplicationUtil$application$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Application invoke() {
            return ApplicationUtil.INSTANCE.__getApplication();
        }
    });

    public final Application getApplication() {
        return (Application) application$delegate.getValue();
    }

    public final Application __getApplication() {
        Object obj = Reflect.onClass("android.app.ActivityThread").call("currentApplication").get();
        Intrinsics.checkExpressionValueIsNotNull(obj, "Reflect.onClass(\"android…tion\")\n            .get()");
        return (Application) obj;
    }
}
