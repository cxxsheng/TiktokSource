package com.bytedance.android.livesdk.livecommerce.utils;

import X.C0OJO;
import X.C1896680zLb;
import X.C622830OOg;
import android.content.Context;
import com.bytedance.android.ec.core.slice.ectag.ECTagViewWrapper;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECBlockTagUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(202));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static ECTagViewWrapper LIZIZ(Context context, C0OJO blockTag, Float f, String str, String str2, String str3, C1896680zLb c1896680zLb, C622830OOg c622830OOg, int i) {
        SlcDisplayMetrics slcDisplayMetricsOnWidthAndScale;
        ECTagViewWrapper eCTagViewWrapper;
        float fFloatValue;
        C622830OOg c622830OOg2 = c622830OOg;
        String tagShowScene = str2;
        String str4 = str;
        if ((i & 4) != 0) {
            f = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        String tagShowPosition = "";
        if ((i & 16) != 0) {
            tagShowScene = "";
        }
        if ((i & 32) == 0) {
            tagShowPosition = str3;
        }
        if ((i & 64) != 0) {
            c1896680zLb = null;
        }
        if ((i & 128) != 0) {
            c622830OOg2 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(blockTag, "blockTag");
        Intrinsics.checkNotNullParameter(tagShowScene, "tagShowScene");
        Intrinsics.checkNotNullParameter(tagShowPosition, "tagShowPosition");
        if (LIZ()) {
            slcDisplayMetricsOnWidthAndScale = SlcDisplayMetrics.Companion.getSlcDisplayMetricsOnWidthAndScale(0.0f, 1.15f, 1.15f);
        } else {
            slcDisplayMetricsOnWidthAndScale = null;
        }
        if (c1896680zLb == null || (eCTagViewWrapper = c1896680zLb.LIZ()) == null) {
            eCTagViewWrapper = new ECTagViewWrapper(context, null, 0, slcDisplayMetricsOnWidthAndScale);
        }
        ECTagViewWrapper.LIZ(eCTagViewWrapper, blockTag.LIZ, tagShowScene, tagShowPosition, str4, blockTag.LIZLLL, c622830OOg2, 32);
        if (LIZ()) {
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            Float fValueOf = Float.valueOf(fFloatValue / 1.15f);
            float fFloatValue2 = fValueOf.floatValue();
            if (fFloatValue2 != 1.0f && fFloatValue2 > 0.0f) {
                float fFloatValue3 = fValueOf.floatValue();
                eCTagViewWrapper.setPivotX(0.0f);
                eCTagViewWrapper.setPivotY(0.0f);
                eCTagViewWrapper.setScaleX(fFloatValue3);
                eCTagViewWrapper.setScaleY(fFloatValue3);
            }
        }
        return eCTagViewWrapper;
    }
}
