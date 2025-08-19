package com.ss.android.ugc.aweme.im.zoom;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class IMSimpleLargeFontHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(350));

    public static void LIZIZ(View view, float f, int i, int i2) {
        boolean z;
        if ((i2 & 1) != 0) {
            f = ((Number) LIZ.getValue()).floatValue();
        }
        if ((i2 & 2) != 0) {
            i = -1;
        }
        if ((i2 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ(f, i, view, z);
    }

    public static void LIZ(float f, int i, View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        int i2 = view.getLayoutParams().width;
        int i3 = view.getLayoutParams().height;
        if (i2 > 0) {
            view.getLayoutParams().width = (int) (i2 * f);
        }
        if (i3 > 0) {
            int iCoerceAtMost = (int) (i3 * f);
            if (i > 0) {
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iCoerceAtMost, i);
            }
            view.getLayoutParams().height = iCoerceAtMost;
        }
        if (view instanceof TextView) {
            try {
                ((TextView) view).setTextSize(0, ((TextView) view).getTextSize() * f);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.zo.ims29", "ada1larfon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (z && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i4);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                LIZ(f, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, z);
            }
        }
    }
}
