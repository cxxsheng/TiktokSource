package com.ss.android.ugc.aweme.homepage.bubble.expr;

import X.C19277810Nh;
import android.graphics.Typeface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("homepage_bubble_style")
/* loaded from: classes33.dex */
public final class HomeTabBubbleStyleExpr {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.homepage.bubble.expr.HomeTabBubbleStyleExpr$mType$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 2;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "homepage_bubble_style", 31744, 2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.expr.HomeTabBubbleStyleExpr$mType$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = HomeTabBubbleStyleExpr.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZJ() {
        if (LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    public static C19277810Nh LIZ() {
        int iLIZIZ = LIZIZ();
        if (iLIZIZ != 1 && iLIZIZ != 4) {
            if (iLIZIZ != 2 && iLIZIZ != 3) {
                if (iLIZIZ != 5 && iLIZIZ != 6) {
                    Typeface typefaceCreate = Typeface.create("Regular", 0);
                    Intrinsics.checkNotNull(typefaceCreate);
                    return new C19277810Nh(typefaceCreate, R.color.ConstTextInverse, R.color.ConstTextInverse, R.color.__res_0x7f060df7, R.color.__res_0x7f060df7);
                }
                Typeface typefaceCreate2 = Typeface.create("Regular", 0);
                Intrinsics.checkNotNull(typefaceCreate2);
                return new C19277810Nh(typefaceCreate2, R.color.ConstTextInverse, R.color.TextReverse, R.color.__res_0x7f060df6, R.color.__res_0x7f060df8);
            }
            Typeface typefaceCreate3 = Typeface.create("Regular", 0);
            Intrinsics.checkNotNull(typefaceCreate3);
            return new C19277810Nh(typefaceCreate3, R.color.TextReverse, R.color.TextReverse, R.color.__res_0x7f060df8, R.color.__res_0x7f060df8);
        }
        Typeface typefaceCreate4 = Typeface.create("Regular", 0);
        Intrinsics.checkNotNull(typefaceCreate4);
        return new C19277810Nh(typefaceCreate4, R.color.ConstTextInverse, R.color.ConstTextInverse, R.color.__res_0x7f060df6, R.color.__res_0x7f060df6);
    }
}
