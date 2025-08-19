package com.ss.android.ugc.aweme.im.utils;

import X.C0MYS;
import X.C1740710vI2;
import X.C1CM3;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.common.utility.UIUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.drawable.DrawableCreator$Shape;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class MessageCellStyleHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(100));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(99));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(98));

    public static Drawable LIZJ() {
        int i;
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            i = R.color.__res_0x7f060f3d;
        } else {
            i = R.color.__res_0x7f060f30;
        }
        C1CM3 c1cm3 = new C1CM3();
        c1cm3.LIZ = DrawableCreator$Shape.Rectangle;
        c1cm3.LIZIZ = i;
        c1cm3.LIZJ = UIUtils.dip2Px(C1740710vI2.LIZJ(), 20.0f);
        c1cm3.LJIJI = i;
        c1cm3.LJIJ = 0.0f;
        GradientDrawable gradientDrawableLIZ = c1cm3.LIZ();
        Intrinsics.checkNotNullExpressionValue(gradientDrawableLIZ, "build(...)");
        return gradientDrawableLIZ;
    }

    @JvmStatic
    public static final C0MYS LIZ(boolean z) {
        if (z) {
            return (C0MYS) LIZ.getValue();
        }
        return (C0MYS) LIZIZ.getValue();
    }

    @JvmStatic
    public static final C0MYS LIZIZ(boolean z) {
        if (z) {
            return (C0MYS) LIZ.getValue();
        }
        return (C0MYS) LIZJ.getValue();
    }
}
