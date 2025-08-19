package com.bytedance.android.livesdk.utils;

import X.C12M1;
import X.C12M5;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class NetworkHelperKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T extends FlexModel<T>, R> C12M5<R> castTo(C12M5<T> c12m5, Class<R> type) {
        Intrinsics.checkNotNullParameter(c12m5, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        if (c12m5.getClass().isAssignableFrom(C12M1.class) && InterfaceC21248217yn.class.isAssignableFrom(type)) {
            DATA data = c12m5.LIZJ;
            if (data instanceof FlexModel) {
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<T of com.bytedance.android.livesdk.utils.NetworkHelperKt.castTo>");
                InterfaceC21248217yn interfaceC21248217ynCastToOrNull = ((FlexModel) data).castToOrNull(type);
                if (interfaceC21248217ynCastToOrNull != null) {
                    return new C12M1(interfaceC21248217ynCastToOrNull, c12m5.LIZLLL);
                }
            } else if (data instanceof InterfaceC21248217yn) {
                Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<T of com.bytedance.android.livesdk.utils.NetworkHelperKt.castTo>");
                FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance((FlexModel) data);
                if (flexOriginInstance != null) {
                    return new C12M1(flexOriginInstance, c12m5.LIZLLL);
                }
            }
        }
        return c12m5;
    }
}
