package com.bytedance.sdk.adinnovation.loki;

import X.C1565470qjO;
import X.InterfaceC1564260qhR;
import X.InterfaceC1564270qhS;
import android.content.Context;
import kotlin.jvm.internal.ALambdaS59S1300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdInnovation {
    public static boolean LIZ;

    public static void LIZ(Context context, boolean z, InterfaceC1564270qhS appInfo, InterfaceC1564260qhR resourceConfig) {
        String str;
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(resourceConfig, "resourceConfig");
        if (LIZ) {
            return;
        }
        if (z) {
            str = "49077650b1c008ddd3556a1afa08abd1";
        } else {
            str = "2e00ab79b254b2f09ca94ea913ac333c";
        }
        C1565470qjO.LIZJ.LIZIZ(new ALambdaS59S1300000_31(context, str, appInfo, resourceConfig, 4));
        LIZ = true;
    }
}
