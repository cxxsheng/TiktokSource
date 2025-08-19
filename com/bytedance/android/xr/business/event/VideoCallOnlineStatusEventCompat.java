package com.bytedance.android.xr.business.event;

import com.bytedance.android.xr.xrsdk_api.base.user.IXrUserApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class VideoCallOnlineStatusEventCompat {
    public static final VideoCallOnlineStatusEventCompat LIZ = new VideoCallOnlineStatusEventCompat();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(76));

    public static IXrUserApi LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IXrUserApi) value;
    }
}
