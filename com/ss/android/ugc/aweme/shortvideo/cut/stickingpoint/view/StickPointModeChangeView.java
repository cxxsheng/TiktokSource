package com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view;

import X.C0XNL;
import X.C1900810zSG;
import X.InterfaceC675990QWs;
import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.DmtThreeAngleView;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.view.StickPointModeChangeView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class StickPointModeChangeView extends FrameLayout {
    public StyleTextView a;
    public StyleTextView b;
    public DmtThreeAngleView c;
    public final int[] d;
    public final int[] e;
    public int f;
    public int g;
    public InterfaceC675990QWs h;
    public final Runnable i;

    public final int getCurrentMode() {
        return this.f;
    }

    public final void setStickPointModeChangeListener(InterfaceC675990QWs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.v.StickPointModeChangeView", "com_ss_android_ugc_aweme_shortvideo_cut_stickingpoint_view_StickPointModeChangeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i) {
        this.f = i;
        StyleTextView styleTextView = null;
        if (i == 1) {
            StyleTextView styleTextView2 = this.a;
            if (styleTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
                styleTextView2 = null;
            }
            styleTextView2.setSelected(true);
            StyleTextView styleTextView3 = this.b;
            if (styleTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                styleTextView3 = null;
            }
            styleTextView3.setSelected(false);
            StyleTextView styleTextView4 = this.b;
            if (styleTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                styleTextView4 = null;
            }
            styleTextView4.setTypeface(Typeface.defaultFromStyle(0));
            StyleTextView styleTextView5 = this.b;
            if (styleTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                styleTextView5 = null;
            }
            styleTextView5.getPaint().setFakeBoldText(false);
            StyleTextView styleTextView6 = this.a;
            if (styleTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
                styleTextView6 = null;
            }
            styleTextView6.LJIJJ();
            StyleTextView styleTextView7 = this.a;
            if (styleTextView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
            } else {
                styleTextView = styleTextView7;
            }
            styleTextView.getPaint().setFakeBoldText(true);
        } else {
            StyleTextView styleTextView8 = this.a;
            if (styleTextView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
                styleTextView8 = null;
            }
            styleTextView8.setSelected(false);
            StyleTextView styleTextView9 = this.b;
            if (styleTextView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                styleTextView9 = null;
            }
            styleTextView9.setSelected(true);
            StyleTextView styleTextView10 = this.a;
            if (styleTextView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
                styleTextView10 = null;
            }
            styleTextView10.setTypeface(Typeface.defaultFromStyle(0));
            StyleTextView styleTextView11 = this.a;
            if (styleTextView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
                styleTextView11 = null;
            }
            styleTextView11.getPaint().setFakeBoldText(false);
            StyleTextView styleTextView12 = this.b;
            if (styleTextView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                styleTextView12 = null;
            }
            styleTextView12.LJIJJ();
            StyleTextView styleTextView13 = this.b;
            if (styleTextView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
            } else {
                styleTextView = styleTextView13;
            }
            styleTextView.getPaint().setFakeBoldText(true);
        }
        InterfaceC675990QWs interfaceC675990QWs = this.h;
        if (interfaceC675990QWs != null) {
            interfaceC675990QWs.LIZ(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickPointModeChangeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new int[2];
        this.e = new int[2];
        String str = C1900810zSG.LIZ;
        this.f = 1;
        Runnable runnable = new Runnable() { // from class: X.0QWq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StyleTextView styleTextView = this.a.a;
                StyleTextView styleTextView2 = null;
                if (styleTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
                    styleTextView = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(styleTextView, this.a.d);
                StyleTextView styleTextView3 = this.a.b;
                if (styleTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                    styleTextView3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(styleTextView3, this.a.e);
                DmtThreeAngleView dmtThreeAngleView = this.a.c;
                if (dmtThreeAngleView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("angleView");
                    dmtThreeAngleView = null;
                }
                ViewGroup.LayoutParams layoutParams = dmtThreeAngleView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                StickPointModeChangeView stickPointModeChangeView = this.a;
                if (stickPointModeChangeView.f == 1) {
                    int i = stickPointModeChangeView.d[0];
                    StyleTextView styleTextView4 = stickPointModeChangeView.a;
                    if (styleTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
                        styleTextView4 = null;
                    }
                    int measuredWidth = i + (styleTextView4.getMeasuredWidth() / 2);
                    DmtThreeAngleView dmtThreeAngleView2 = this.a.c;
                    if (dmtThreeAngleView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("angleView");
                        dmtThreeAngleView2 = null;
                    }
                    layoutParams2.leftMargin = measuredWidth - (dmtThreeAngleView2.getMeasuredWidth() / 2);
                } else {
                    int i2 = stickPointModeChangeView.e[0];
                    StyleTextView styleTextView5 = stickPointModeChangeView.b;
                    if (styleTextView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                        styleTextView5 = null;
                    }
                    int measuredWidth2 = i2 + (styleTextView5.getMeasuredWidth() / 2);
                    DmtThreeAngleView dmtThreeAngleView3 = this.a.c;
                    if (dmtThreeAngleView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("angleView");
                        dmtThreeAngleView3 = null;
                    }
                    layoutParams2.leftMargin = measuredWidth2 - (dmtThreeAngleView3.getMeasuredWidth() / 2);
                }
                DmtThreeAngleView dmtThreeAngleView4 = this.a.c;
                if (dmtThreeAngleView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("angleView");
                    dmtThreeAngleView4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtThreeAngleView4, layoutParams2);
                StickPointModeChangeView stickPointModeChangeView2 = this.a;
                int i3 = stickPointModeChangeView2.e[0] - stickPointModeChangeView2.d[0];
                StyleTextView styleTextView6 = stickPointModeChangeView2.b;
                if (styleTextView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
                    styleTextView6 = null;
                }
                int measuredWidth3 = styleTextView6.getMeasuredWidth();
                StyleTextView styleTextView7 = this.a.a;
                if (styleTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
                } else {
                    styleTextView2 = styleTextView7;
                }
                stickPointModeChangeView2.g = i3 + ((measuredWidth3 - styleTextView2.getMeasuredWidth()) / 2);
            }
        };
        this.i = runnable;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2117, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.y2e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r_z_res_0x7f0a78ed);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (StyleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.awa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtThreeAngleView dmtThreeAngleView = (DmtThreeAngleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = dmtThreeAngleView;
        StyleTextView styleTextView = null;
        if (dmtThreeAngleView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("angleView");
            dmtThreeAngleView = null;
        }
        dmtThreeAngleView.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061bc6));
        DmtThreeAngleView dmtThreeAngleView2 = this.c;
        if (dmtThreeAngleView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("angleView");
            dmtThreeAngleView2 = null;
        }
        dmtThreeAngleView2.setRoundRadius((int) UIUtils.dip2Px(viewInflate.getContext(), 4.0f));
        StyleTextView styleTextView2 = this.a;
        if (styleTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
            styleTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView2, new ACListenerS53S0100000_16(this, 103));
        StyleTextView styleTextView3 = this.b;
        if (styleTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("normalModeView");
            styleTextView3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(styleTextView3, new ACListenerS53S0100000_16(this, 104));
        this.f = 1;
        StyleTextView styleTextView4 = this.a;
        if (styleTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickPointModeView");
        } else {
            styleTextView = styleTextView4;
        }
        TimonTransmit.android_view_View_post(styleTextView, runnable);
        LIZ(this.f);
    }
}
