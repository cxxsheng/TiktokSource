package com.tt.miniapp.business.device;

import com.bytedance.bdp.appbase.service.protocol.device.RealtimeDeviceInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TmaDeviceInfoUtils {
    public static final TmaDeviceInfoUtils INSTANCE = new TmaDeviceInfoUtils();
    public static final Lazy cacheDeviceScore$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(125));

    public final RealtimeDeviceInfo.DeviceScore getCacheDeviceScore() {
        Object value = cacheDeviceScore$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-cacheDeviceScore>(...)");
        return (RealtimeDeviceInfo.DeviceScore) value;
    }
}
