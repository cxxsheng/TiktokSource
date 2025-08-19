package com.ss.android.ugc.aweme.feed.quick.helper.uisize;

import X.C0V29;
import X.C0V3A;
import X.C471180ISz;
import X.C807040VeV;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MusicUiSizeManager extends C0V29 {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final float LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 463));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 459));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 460));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 461));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 458));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 456));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 462));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 457));

    public final float LJI() {
        return ((Number) this.LJFF.getValue()).floatValue();
    }

    @Override // X.C0V29
    public final void LJ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.sbh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).setClipChildren(false);
        }
    }

    @Override // X.C0V29
    public final void LJFF(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.sbh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).setClipChildren(false);
        }
    }

    public MusicUiSizeManager(float f) {
        this.LIZ = f;
    }

    @Override // X.C0V29, X.InterfaceC792940Uwr
    public final void LIZIZ(View root) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(root, "root");
        int iLIZIZ = C471180ISz.LIZIZ();
        if (iLIZIZ != 0) {
            if (iLIZIZ != 1 && iLIZIZ != 2) {
                fFloatValue = ((Number) this.LIZIZ.getValue()).floatValue();
            } else {
                C807040VeV c807040VeV = C807040VeV.LIZ;
                Context context = root.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c807040VeV.getClass();
                if (C807040VeV.LIZLLL(context)) {
                    fFloatValue = ((Number) this.LIZLLL.getValue()).floatValue();
                } else {
                    fFloatValue = ((Number) this.LJ.getValue()).floatValue();
                }
            }
        } else {
            fFloatValue = ((Number) this.LIZJ.getValue()).floatValue();
        }
        C0V3A.LIZ(root, R.id._4ld_res_0x7f0ac674, null, Float.valueOf(fFloatValue));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._4ld_res_0x7f0ac674);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setClipChildren(false);
        }
    }

    @Override // X.C0V29
    public final void LIZLLL(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        C0V3A.LIZ(root, R.id.tg4, Float.valueOf(LJI()), Float.valueOf(LJI()));
        C0V3A.LIZ(root, R.id.rqu, Float.valueOf(LJI()), Float.valueOf(LJI()));
        C0V3A.LIZ(root, R.id.rqq, Float.valueOf(LJI()), Float.valueOf(LJI()));
        C0V3A.LIZ(root, R.id.xz__res_0x7f0a9c9c, Float.valueOf(LJI()), Float.valueOf(LJI()));
        C0V3A.LIZ(root, R.id.sqk, Float.valueOf(((Number) this.LJI.getValue()).floatValue()), Float.valueOf(((Number) this.LJI.getValue()).floatValue()));
        C0V3A.LIZ(root, R.id.rt5, Float.valueOf(((Number) this.LJII.getValue()).floatValue()), Float.valueOf(LJI()));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.dvq);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(((Number) this.LJIIIIZZ.getValue()).floatValue()))).intValue();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.sbh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
            ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).setClipChildren(false);
        }
    }
}
