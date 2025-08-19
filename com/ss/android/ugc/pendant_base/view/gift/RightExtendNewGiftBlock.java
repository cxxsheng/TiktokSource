package com.ss.android.ugc.pendant_base.view.gift;

import X.C491101ow;
import X.InterfaceC1130010fP2;
import X.InterfaceC1136760fZv;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ug.gecko.loader.ResLoaderExtensionKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RightExtendNewGiftBlock implements InterfaceC1130010fP2 {
    public final NewGiftPendant a;
    public final String b;
    public View c;
    public View d;
    public LottieAnimationView e;
    public boolean f;
    public String g;
    public String h;
    public JsonObject i;
    public Map<String, String> j;
    public Function1<? super C491101ow, Unit> k;

    public final View LIZ() {
        View view = this.d;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extendContentLayout");
        return null;
    }

    public final View LIZIZ() {
        View view = this.c;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("extendNewGiftLayout");
        return null;
    }

    public final LottieAnimationView LIZJ() {
        LottieAnimationView lottieAnimationView = this.e;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lottieFingerAnimationView");
        return null;
    }

    @Override // X.InterfaceC1130010fP2
    public final void release() {
        this.k = null;
        this.f = false;
        this.g = "";
        this.h = "";
        this.i = null;
        this.j = null;
    }

    @Override // X.InterfaceC1130010fP2
    public final void show() {
        if (this.c != null) {
            LIZIZ().setVisibility(0);
            this.a.a(R.id.ocw).setBackground(null);
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void hide() {
        if (this.c != null) {
            LIZIZ().setVisibility(8);
            LJFF(false);
            this.a.a(R.id.ocw).setBackground(ContextCompat.getDrawable(this.a.getContext(), R.drawable.__res_0x7f080c9a));
        }
    }

    public RightExtendNewGiftBlock(NewGiftPendant pendantView) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        this.a = pendantView;
        this.b = "RightExtendNewGiftBlock";
        this.g = "";
        this.h = "";
    }

    public final void LJFF(boolean z) {
        if (LIZJ().getVisibility() == 0) {
            if (z) {
                LIZJ().animate().alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0BCz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZJ().setVisibility(8);
                        this.a.LIZJ().setAlpha(1.0f);
                    }
                }).start();
                return;
            }
            LIZJ().cancelAnimation();
            LIZJ().setVisibility(8);
            LIZJ().setAlpha(1.0f);
        }
    }

    @Override // X.InterfaceC1130010fP2
    public final void LJJIJL(InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        View viewA = this.a.a(R.id.k1__res_0x7f0a4add);
        Intrinsics.checkNotNullParameter(viewA, "<set-?>");
        this.c = viewA;
        View viewA2 = this.a.a(R.id.ph3);
        Intrinsics.checkNotNullParameter(viewA2, "<set-?>");
        this.d = viewA2;
        Intrinsics.checkNotNullParameter(this.a.a(R.id._1_3_res_0x7f0ab793), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id._1_4_res_0x7f0ab794), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id.myk), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id._1_1_res_0x7f0ab791), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id._1_2_res_0x7f0ab792), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id.myj), "<set-?>");
        Intrinsics.checkNotNullParameter(this.a.a(R.id.wu9), "<set-?>");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.a.a(R.id.p8s);
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.e = lottieAnimationView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(), new ACListenerS43S0100000_6(this, 616));
        AFLambdaS358S0000000_6 aFLambdaS358S0000000_6 = AFLambdaS358S0000000_6.get$arr$(300);
        aFLambdaS358S0000000_6.invoke(Boolean.TRUE);
        ResLoaderExtensionKt.LIZ(LIZJ(), "aweme_ug_localres_upload", "hand_guide.zip", aFLambdaS358S0000000_6);
    }

    public final void LJ(Function0 function0, boolean z) {
        hide();
        if (function0 != null) {
            function0.invoke();
        }
    }
}
