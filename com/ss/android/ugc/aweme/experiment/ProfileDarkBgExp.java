package com.ss.android.ugc.aweme.experiment;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("profile_dark_bg_exp")
/* loaded from: classes14.dex */
public final class ProfileDarkBgExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(224));
        LIZ = lazy;
        boolean z2 = false;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        if (z && TiktokSkinHelper.isNightMode()) {
            z2 = true;
        }
        LIZJ = z2;
    }

    public static void LIZ(View view) {
        if (view != null && LIZJ) {
            view.setBackgroundColor(-15329770);
        }
    }

    public static void LIZIZ(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (LIZJ && view != null) {
                    view.setBackgroundColor(-15329770);
                }
            }
        }
    }

    public static void LIZJ(View view) {
        if (view != null && LIZJ) {
            view.setBackgroundDrawable(new RippleDrawable(ColorStateList.valueOf(150994943), new ColorDrawable(-15329770), null));
        }
    }
}
