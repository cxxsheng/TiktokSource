package com.bytedance.android.xr.business.effect.panel.view;

import X.C0XNL;
import X.C1812040x95;
import X.C1814920xDj;
import X.C1814940xDl;
import X.C1818730xJs;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class XrSwitchButton extends RelativeLayout {
    public static final /* synthetic */ int h = 0;
    public final View a;
    public final View b;
    public final TextView c;
    public final TextView d;
    public AnimatorSet e;
    public boolean f;
    public C1818730xJs g;

    public final boolean getRemoteMode() {
        return this.f;
    }

    public final TextView getTvMine() {
        return this.c;
    }

    static {
        new Object() { // from class: X.0xDm
        };
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        addView(this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XrSwitchButton.onFinishInflate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                View it = view;
                Intrinsics.checkNotNullParameter(it, "it");
                C1814920xDj.LIZ.getClass();
                if (C1814920xDj.LIZ()) {
                    XrToast xrToast = XrToast.a;
                    ToastType toastType = ToastType.TYPE_NORMAL;
                    xrToast.getClass();
                    XrToast.LIZJ(null, "多人通话暂不支持切换作用方", toastType, null);
                    XrSwitchButton.this.LIZ(null, false);
                } else {
                    XrSwitchButton xrSwitchButton = XrSwitchButton.this;
                    if (xrSwitchButton.f) {
                        xrSwitchButton.LIZ(null, false);
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, C1812040x95.LIZ(new Function1<View, Unit>() { // from class: com.bytedance.android.xr.business.effect.panel.view.XrSwitchButton.onFinishInflate.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                View it = view;
                Intrinsics.checkNotNullParameter(it, "it");
                C1814920xDj.LIZ.getClass();
                if (C1814920xDj.LIZ()) {
                    XrToast xrToast = XrToast.a;
                    ToastType toastType = ToastType.TYPE_NORMAL;
                    xrToast.getClass();
                    XrToast.LIZJ(null, "多人通话暂不支持切换作用方", toastType, null);
                } else {
                    XrSwitchButton xrSwitchButton = XrSwitchButton.this;
                    if (!xrSwitchButton.f) {
                        xrSwitchButton.LIZ(null, true);
                    }
                }
                return Unit.INSTANCE;
            }
        }));
    }

    public final void setStickerSwitchBus(C1818730xJs bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        this.g = bus;
    }

    private final void setEnableSwitch(TextView textView) {
        if (textView != null) {
            textView.setAlpha(0.5f);
            textView.setBackgroundResource(R.color.transparent);
            textView.setClickable(true);
        }
    }

    private final void setUnableSwitch(TextView textView) {
        if (textView != null) {
            textView.setAlpha(1.0f);
            textView.setBackgroundResource(R.drawable.__res_0x7f0875b3);
            textView.setClickable(false);
        }
    }

    public final void LIZIZ(Function0<Unit> finish) {
        Intrinsics.checkNotNullParameter(finish, "finish");
        if (this.f) {
            LIZJ(new ALambdaS561S0200000_36(this, (XrSwitchButton) finish, (Function0<Unit>) 14), false);
        } else {
            finish.invoke();
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ef.pa.v.XrSwitchButton", "com_bytedance_android_xr_business_effect_panel_view_XrSwitchButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public XrSwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4571, (ViewGroup) null);
        this.a = viewInflate;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0hx_res_0x7f0aaca5);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3cv_res_0x7f0abecb);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3cx_res_0x7f0abecd);
        this.f = false;
    }

    public final void LIZJ(Function0 function0, boolean z) {
        AnimatorSet.Builder builderPlay;
        AnimatorSet.Builder builderWith;
        AnimatorSet.Builder builderPlay2;
        AnimatorSet.Builder builderWith2;
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null && animatorSet.isRunning()) {
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.e = animatorSet2;
        animatorSet2.setInterpolator(PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f));
        float measuredWidth = this.b.getMeasuredWidth();
        if (z) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.b, "translationX", 0.0f, measuredWidth);
            objectAnimatorOfFloat.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.c, "alpha", 1.0f, 0.5f);
            objectAnimatorOfFloat2.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.d, "alpha", 0.5f, 1.0f);
            objectAnimatorOfFloat3.setDuration(400L);
            AnimatorSet animatorSet3 = this.e;
            if (animatorSet3 != null && (builderPlay2 = animatorSet3.play(objectAnimatorOfFloat)) != null && (builderWith2 = builderPlay2.with(objectAnimatorOfFloat2)) != null) {
                builderWith2.with(objectAnimatorOfFloat3);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.b, "translationX", measuredWidth, 0.0f);
            objectAnimatorOfFloat4.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.c, "alpha", 0.5f, 1.0f);
            objectAnimatorOfFloat5.setDuration(400L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.d, "alpha", 1.0f, 0.5f);
            objectAnimatorOfFloat6.setDuration(400L);
            AnimatorSet animatorSet4 = this.e;
            if (animatorSet4 != null && (builderPlay = animatorSet4.play(objectAnimatorOfFloat4)) != null && (builderWith = builderPlay.with(objectAnimatorOfFloat5)) != null) {
                builderWith.with(objectAnimatorOfFloat6);
            }
        }
        AnimatorSet animatorSet5 = this.e;
        if (animatorSet5 != null) {
            animatorSet5.start();
        }
        AnimatorSet animatorSet6 = this.e;
        if (animatorSet6 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet6, new C1814940xDl(function0));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0116, code lost:
    
        if (r7.isEmpty() != false) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final kotlin.jvm.functions.Function0 r11, final boolean r12) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.business.effect.panel.view.XrSwitchButton.LIZ(kotlin.jvm.functions.Function0, boolean):void");
    }
}
