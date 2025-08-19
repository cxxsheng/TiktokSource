package com.bytedance.android.xr.business.ab;

import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("xr_force_kefu_media_mode_2")
/* loaded from: classes31.dex */
public final class XrKefuMediaModeExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(49));

    public static boolean LIZ(XrRoomInfo xrRoomInfo) {
        if (xrRoomInfo == null || !((Boolean) LIZ.getValue()).booleanValue() || !xrRoomInfo.LJI.isKefuCallV2()) {
            return false;
        }
        return true;
    }
}
