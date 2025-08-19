package com.ss.android.ugc.aweme.im.abtest;

import X.C1723670uqY;
import X.C1723710uqc;
import X.C1723720uqd;
import X.C1865690yXc;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ab_im_experience_opt_part1")
/* loaded from: classes29.dex */
public final class ABIMExperienceOptPart1 {

    @Group(isDefault = true, value = "线上")
    public static final C1723670uqY LIZ = new C1723670uqY(new C1723720uqd(false, false, false, false, false, false), new C1723710uqc(0, 0, null, null, null, null, null, null, null, null, null, 0, 4095, null));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(143));

    public static boolean LIZ() {
        return LJIILLIIL().LIZ().LIZ();
    }

    public static boolean LIZJ() {
        return LJIILLIIL().LIZ().LIZIZ();
    }

    public static boolean LIZLLL() {
        return LJIILLIIL().LIZ().LIZJ();
    }

    public static boolean LJFF() {
        return LJIILLIIL().LIZ().LIZLLL();
    }

    public static boolean LJIIIIZZ() {
        return LJIILLIIL().LIZ().LJ();
    }

    public static int LJIIJJI() {
        return LJIILLIIL().LIZIZ().LJII();
    }

    public static float LJIIL() {
        AhaUtil.Companion.getClass();
        return C1865690yXc.LIZ(LJIIJJI());
    }

    public static C1723670uqY LJIILLIIL() {
        return (C1723670uqY) LIZIZ.getValue();
    }

    public static int LIZIZ() {
        return LJIILLIIL().LIZIZ().LIZIZ().LIZ();
    }

    public static float LJ() {
        AhaUtil.Companion.getClass();
        return C1865690yXc.LIZ(LJIILLIIL().LIZIZ().LIZJ());
    }

    public static int LJII() {
        return LJIILLIIL().LIZIZ().LIZLLL().LIZ();
    }

    public static int LJIIIZ() {
        return LJIILLIIL().LIZIZ().LJ().LIZ();
    }

    public static int LJIIJ() {
        return LJIILLIIL().LIZIZ().LJFF().LIZ();
    }

    public static float LJIILIIL() {
        AhaUtil.Companion.getClass();
        return C1865690yXc.LIZ(LJIILLIIL().LIZIZ().LJIIIIZZ());
    }

    public static boolean LJIILJJIL() {
        if (LJIILLIIL().LIZ().LJFF() && !TiktokSkinHelper.isNightMode()) {
            return true;
        }
        return false;
    }

    public static int LJIILL() {
        return LJIILLIIL().LIZIZ().LJIIIZ().LIZ();
    }

    public static void LJIJ(View view) {
        GradientDrawable gradientDrawable;
        Drawable background;
        if (LJFF()) {
            Drawable drawableMutate = null;
            if (view != null && (background = view.getBackground()) != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setCornerRadius(LJIIL());
                view.setBackground(gradientDrawable);
            }
        }
    }

    public static Drawable LJI(Context context) {
        float fLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (LJIILJJIL()) {
            gradientDrawable.setColor(LJIILLIIL().LIZIZ().LIZLLL().LIZ());
        } else {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060ee5));
        }
        if (LJFF()) {
            fLIZ = LJIIL();
        } else {
            AhaUtil.Companion.getClass();
            fLIZ = C1865690yXc.LIZ(22.0f);
        }
        gradientDrawable.setCornerRadius(fLIZ);
        return gradientDrawable;
    }

    public static Drawable LJIIZILJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setColors(new int[]{-13560548, -15198430});
        gradientDrawable.setCornerRadius(LJIIL());
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, ContextCompat.getDrawable(context, R.drawable.im_ic_video_loading_center)});
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }
}
