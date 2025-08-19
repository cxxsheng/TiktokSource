package com.bytedance.ies.ugc.aweme.classroom.utils.hostutil;

import android.content.Context;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostApp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AppUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(80));

    public static Context LIZ() {
        Context applicationContext = ((IBaseHostApp) LIZ.getValue()).application().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }
}
