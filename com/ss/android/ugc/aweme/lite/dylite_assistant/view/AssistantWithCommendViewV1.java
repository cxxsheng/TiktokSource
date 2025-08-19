package com.ss.android.ugc.aweme.lite.dylite_assistant.view;

import X.C05YO;
import X.C0XNL;
import X.C1111090euW;
import X.C1133030fTu;
import X.C1133190fUA;
import X.C1136690fZo;
import X.C1137050faO;
import X.C1137920fbn;
import X.InterfaceC1130430fPi;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS962S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class AssistantWithCommendViewV1 extends FrameLayout {
    public final C05YO a;
    public final Function0<Unit> b;
    public final C1136690fZo c;
    public LottieAnimationView d;
    public DuxImageView e;
    public DuxTextView f;
    public DuxImageView g;
    public DuxTextView h;
    public DuxTextView i;
    public LinearLayout j;
    public DuxTextView k;
    public FrameLayout l;

    public final void LIZ() {
        String strLIZ;
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        DuxImageView duxImageView = this.e;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        C1133190fUA c1133190fUALIZIZ = this.c.LIZIZ();
        if (c1133190fUALIZIZ != null && (strLIZ = c1133190fUALIZIZ.LIZ()) != null && strLIZ.length() != 0) {
            C1111090euW.LIZ(strLIZ, new ALambdaS962S0100000_25(this, 14));
            return;
        }
        ALog.i("AssistantWithCommendViewV1", "loadImgResource, imgUrl is null or empty");
        DuxImageView duxImageView2 = this.e;
        if (duxImageView2 != null) {
            duxImageView2.setImageResource(R.drawable.__res_0x7f081875);
        }
        this.b.invoke();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lit.dyl.v.AssistantWithCommendViewV1", "com_ss_android_ugc_aweme_lite_dylite_assistant_view_AssistantWithCommendViewV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssistantWithCommendViewV1(FragmentActivity context, C05YO clickListener, C1136690fZo assistantModel, String position, Function0 loadResEndCallback) throws Throwable {
        C1133030fTu c1133030fTuLIZIZ;
        String strLIZ;
        String strLIZ2;
        String strLIZJ;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(assistantModel, "assistantModel");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(loadResEndCallback, "loadResEndCallback");
        this.a = clickListener;
        this.b = loadResEndCallback;
        this.c = assistantModel;
        Integer numLIZJ = assistantModel.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doInitContentWithCommendLayout, position=");
        sb.append(position);
        sb.append(", style=");
        sb.append(numLIZJ);
        ALog.i("AssistantWithCommendViewV1", StringBuilderCache.release(sb));
        if (numLIZJ != null && numLIZJ.intValue() == 2) {
            if (Intrinsics.areEqual(position, "bottom")) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0270, this, true);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d026c, this, true);
            }
        } else {
            if (Intrinsics.areEqual(position, "bottom")) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d026f, this, true);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d026b, this, true);
            }
            this.d = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p8u);
            this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mkv);
        }
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1pm_res_0x7f0ab437);
        this.g = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mkw);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1pn_res_0x7f0ab438);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1po_res_0x7f0ab439);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pcx);
        this.k = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1pl_res_0x7f0ab436);
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iuw);
        DuxTextView duxTextView = this.f;
        String str = "";
        if (duxTextView != null) {
            C1137920fbn c1137920fbnLJI = assistantModel.LJI();
            duxTextView.setText((c1137920fbnLJI == null || (strLIZJ = c1137920fbnLJI.LIZJ()) == null) ? "" : strLIZJ);
        }
        C1137920fbn c1137920fbnLJI2 = assistantModel.LJI();
        if (c1137920fbnLJI2 != null && (strLIZ2 = c1137920fbnLJI2.LIZ()) != null && strLIZ2.length() != 0) {
            C1137920fbn c1137920fbnLJI3 = assistantModel.LJI();
            C1111090euW.LIZ(c1137920fbnLJI3 != null ? c1137920fbnLJI3.LJ() : null, new ALambdaS962S0100000_25(this, 13));
            DuxTextView duxTextView2 = this.h;
            if (duxTextView2 != null) {
                duxTextView2.setText(strLIZ2);
            }
        } else {
            DuxImageView duxImageView = this.g;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            DuxTextView duxTextView3 = this.h;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(8);
            }
        }
        DuxTextView duxTextView4 = this.i;
        if (duxTextView4 != null) {
            C1137050faO c1137050faOLJ = assistantModel.LJ();
            if (c1137050faOLJ != null && (strLIZ = c1137050faOLJ.LIZ()) != null) {
                str = strLIZ;
            }
            duxTextView4.setText(str);
        }
        String strLIZ3 = assistantModel.LIZ();
        strLIZ3 = (strLIZ3 == null || strLIZ3.length() == 0) ? "去领取" : strLIZ3;
        DuxTextView duxTextView5 = this.k;
        if (duxTextView5 != null) {
            duxTextView5.setText(strLIZ3);
        }
        if (numLIZJ != null && numLIZJ.intValue() == 2) {
            loadResEndCallback.invoke();
        } else {
            C1133190fUA c1133190fUALIZIZ = assistantModel.LIZIZ();
            if (c1133190fUALIZIZ != null && (c1133030fTuLIZIZ = c1133190fUALIZIZ.LIZIZ()) != null && c1133030fTuLIZIZ.LJ()) {
                LottieAnimationView lottieAnimationView = this.d;
                if (lottieAnimationView != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    c1133030fTuLIZIZ.LJFF(context2, "AssistantWithCommendViewV1", lottieAnimationView, new InterfaceC1130430fPi() { // from class: X.0faN
                        @Override // X.InterfaceC1130430fPi
                        public final void invoke(boolean z) {
                            if (z) {
                                ALog.i("AssistantWithCommendViewV1", "loadLottieResource, success");
                                LottieAnimationView lottieAnimationView2 = this.LIZ.d;
                                if (lottieAnimationView2 != null) {
                                    lottieAnimationView2.setVisibility(0);
                                }
                                LottieAnimationView lottieAnimationView3 = this.LIZ.d;
                                if (lottieAnimationView3 != null) {
                                    lottieAnimationView3.playAnimation();
                                }
                                DuxImageView duxImageView2 = this.LIZ.e;
                                if (duxImageView2 != null) {
                                    duxImageView2.setVisibility(8);
                                }
                                this.LIZ.b.invoke();
                                return;
                            }
                            ALog.i("AssistantWithCommendViewV1", "loadLottieResource, fail");
                            this.LIZ.LIZ();
                        }
                    });
                }
            } else {
                ALog.i("AssistantWithCommendViewV1", "loadLottieResource, lottie resource is not valid");
                LIZ();
            }
        }
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 3031));
        }
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 3032));
        }
    }
}
