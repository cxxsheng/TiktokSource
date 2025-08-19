package com.bytedance.android.shopping.sku.common.utils;

import X.HandlerC361120Dz1;
import android.content.Context;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS25S1110000_7;

/* loaded from: classes53.dex */
public final class SkuCommonToast {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
        SkuCommonThreadUtils.LIZJ(new ALambdaS105S1000000_7(str, 80));
    }

    public static void LIZJ(String str) {
        HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
        SkuCommonThreadUtils.LIZJ(new ALambdaS25S1110000_7((Context) null, str, false, 3));
    }

    public static void LIZIZ(Context context, String str) {
        HandlerC361120Dz1 handlerC361120Dz1 = SkuCommonThreadUtils.LIZ;
        SkuCommonThreadUtils.LIZJ(new ALambdaS25S1110000_7(context, str, false, 3));
    }
}
