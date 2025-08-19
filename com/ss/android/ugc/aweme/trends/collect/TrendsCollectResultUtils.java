package com.ss.android.ugc.aweme.trends.collect;

import X.C1332480kfb;
import X.C1335160kjv;
import X.C555070Lj4;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.popover.view.GuidePopoverView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class TrendsCollectResultUtils {
    public static final TrendsCollectResultUtils LIZ = new TrendsCollectResultUtils();

    public static void LIZIZ(Context context, boolean z, boolean z2) {
        int i;
        Integer numValueOf;
        if (context == null) {
            return;
        }
        if (z2) {
            if (!z) {
                numValueOf = Integer.valueOf(R.string.__res_0x7f118d4f);
            } else {
                return;
            }
        } else {
            if (z) {
                i = R.string.__res_0x7f1115bb;
            } else {
                i = R.string.__res_0x7f1115b2;
            }
            numValueOf = Integer.valueOf(i);
        }
        if (numValueOf != null) {
            CoroutinesUtilsKt.LJIIJ(new TrendsCollectResultUtils$showCollectResultToast$1(context, numValueOf.intValue(), null));
        }
    }

    public static void LIZ(Activity context, View anchorView, int i, int i2, final Function0 onClick) {
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        GuidePopoverView guidePopoverView = new GuidePopoverView(context, null, false, 6, null);
        LIZ.getClass();
        C1335160kjv c1335160kjv = C1332480kfb.LIZ;
        String strLJIIIIZZ = c1335160kjv.LJIIIIZZ();
        if (strLJIIIIZZ == null || StringsKt__StringsKt.isBlank(strLJIIIIZZ)) {
            strLJIIIIZZ = null;
        }
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = context.getString(R.string.__res_0x7f1130be);
            Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "getString(...)");
        }
        guidePopoverView.setStatusText(strLJIIIIZZ);
        String strLJII = c1335160kjv.LJII();
        if (strLJII == null || StringsKt__StringsKt.isBlank(strLJII)) {
            strLJII = context.getString(R.string.__res_0x7f1130bf);
            Intrinsics.checkNotNullExpressionValue(strLJII, "getString(...)");
        }
        guidePopoverView.setGuideText(strLJII);
        DuxPopover.Builder builder = new DuxPopover.Builder(context);
        builder.setUseDefaultView(false);
        builder.setView(guidePopoverView);
        builder.setBgColor(C555070Lj4.LIZ(R.color.__res_0x7f0601d2));
        builder.setOnClickListener(new DuxPopover.OnBubbleClickListener() { // from class: X.0kk4
            @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleClickListener
            public final void clickBubble() {
                onClick.invoke();
            }
        });
        DuxPopover duxPopoverBuild = builder.build();
        int i3 = -i;
        DuxWindowAdaptManager.INSTANCE.getClass();
        int i4 = DuxWindowAdaptManager.LJI(null).LIZJ;
        int width = anchorView.getWidth();
        int measuredWidth = duxPopoverBuild.getMeasuredWidth() - (DuxPopoverLayout.C * 2);
        float fFloatValue = ViewUtilsKt.LIZJ(anchorView).getFirst().floatValue() + (width / 2.0f);
        float f2 = measuredWidth / 2;
        float f3 = fFloatValue - f2;
        float f4 = f2 + fFloatValue;
        int i5 = i4 - i2;
        if (measuredWidth > i4 - (i2 * 2)) {
            f = (i4 / 2) - fFloatValue;
        } else {
            float f5 = i2;
            if (f3 < f5) {
                f = f5 - f3;
            } else {
                float f6 = i5;
                if (f4 > f6) {
                    f = f6 - f4;
                } else {
                    f = 0.0f;
                }
            }
        }
        duxPopoverBuild.show(anchorView, 48, true, -f, MathKt__MathJVMKt.roundToInt(f), i3);
    }
}
