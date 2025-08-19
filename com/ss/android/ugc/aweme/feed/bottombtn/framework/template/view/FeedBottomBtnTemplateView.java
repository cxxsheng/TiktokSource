package com.ss.android.ugc.aweme.feed.bottombtn.framework.template.view;

import X.C0XNL;
import X.C14F1;
import X.C14F2;
import X.C1679960ti3;
import X.C21620319cc;
import X.InterpolatorC836940Wld;
import Y.AUListenerS198S0100000_13;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxRightIconButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnIconPosition;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.ugc.aweme.BtnIconInfo;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes36.dex */
public final class FeedBottomBtnTemplateView extends LinearLayout {
    public final DuxRightIconButton a;
    public final DuxRightIconButton b;

    public final void setSingleBtnText(CharSequence charSequence) {
        this.a.setText(charSequence);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bot1.fra1.tem.v.FeedBottomBtnTemplateView", "com_ss_android_ugc_aweme_feed_bottombtn_framework_template_view_FeedBottomBtnTemplateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBottomBtnTemplateView(Context context) {
        Float fValueOf;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout.inflate(context, R.layout.__res_0x7f0d07ea, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.z___res_0x7f0aab1b);
        DuxRightIconButton duxRightIconButton = (DuxRightIconButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        duxRightIconButton.setIconTint(null);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.a = duxRightIconButton;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.z__);
        DuxRightIconButton duxRightIconButton2 = (DuxRightIconButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        duxRightIconButton2.setIconTint(null);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.b = duxRightIconButton2;
        if (C21620319cc.LIZIZ.LIZJ().LIZIZ() != null) {
            fValueOf = Float.valueOf(r0.LIZ);
        } else if (!FeedMainModuleLargeFontAdaption.LIZ()) {
            return;
        } else {
            fValueOf = Float.valueOf(r1.dataService().LIZIZ().LIZ);
        }
        if (fValueOf != null) {
            duxRightIconButton.setTextSize(1, fValueOf.floatValue());
            duxRightIconButton2.setTextSize(1, fValueOf.floatValue());
        }
    }

    public final void LJ(int i) {
        DuxRightIconButton duxRightIconButton;
        int defaultColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (i != 1) {
            if (i != 2) {
                return;
            } else {
                duxRightIconButton = this.b;
            }
        } else {
            duxRightIconButton = this.a;
        }
        ColorStateList backgroundTintList = duxRightIconButton.getBackgroundTintList();
        if (backgroundTintList == null || (defaultColor = backgroundTintList.getDefaultColor()) == (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"))) {
            return;
        }
        ValueAnimator valueAnimatorOfArgb = ObjectAnimator.ofArgb(defaultColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        valueAnimatorOfArgb.setDuration(320L);
        valueAnimatorOfArgb.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfArgb.addUpdateListener(new AUListenerS198S0100000_13(duxRightIconButton, 5));
        valueAnimatorOfArgb.start();
    }

    public static int LIZ(int i, BtnIconPosition btnIconPosition) {
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        C1679960ti3 c1679960ti3LIZIZ = c21620319cc.LIZJ().LIZIZ();
        if (c1679960ti3LIZIZ != null) {
            if (btnIconPosition == BtnIconPosition.LEFT) {
                return c1679960ti3LIZIZ.LIZIZ;
            }
            if (btnIconPosition == BtnIconPosition.RIGHT) {
                return c1679960ti3LIZIZ.LIZJ;
            }
        }
        if (FeedMainModuleLargeFontAdaption.LIZ()) {
            return (int) (i * c21620319cc.dataService().LIZIZ().LJ);
        }
        return i;
    }

    public final void LIZLLL(C14F2 config, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.a.setVisibility(0);
        LayoutParamExtensionsKt.LJ(this.a, 0);
        this.b.setVisibility(8);
        LayoutParamExtensionsKt.LJI(0, this.b);
        LIZIZ(this.a, config, onClickListener);
    }

    public final void LIZIZ(DuxRightIconButton duxRightIconButton, C14F2 c14f2, View.OnClickListener onClickListener) {
        int iIntValue;
        Integer height;
        int iIntValue2;
        Integer height2;
        duxRightIconButton.setText(c14f2.LIZ);
        duxRightIconButton.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c14f2.LIZIZ)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxRightIconButton, onClickListener);
        BtnIconInfo btnIconInfo = c14f2.LIZJ;
        if (btnIconInfo != null) {
            if (btnIconInfo.position == BtnIconPosition.LEFT.getValue()) {
                UrlModel urlModel = btnIconInfo.iconUrl;
                if (urlModel != null && (height2 = urlModel.getHeight()) != null) {
                    iIntValue2 = height2.intValue();
                } else {
                    iIntValue2 = 16;
                }
                duxRightIconButton.setIconSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, Math.min(LIZ(iIntValue2, r1), 32), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                UrlModel urlModel2 = btnIconInfo.iconUrl;
                if (urlModel2 == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FeedBottomBtnTemplateView$loadIcon$1(this, urlModel2, new ALambdaS904S0100000_20(duxRightIconButton, 122), null), 3, null);
                return;
            }
            if (btnIconInfo.position != BtnIconPosition.RIGHT.getValue()) {
                return;
            }
            UrlModel urlModel3 = btnIconInfo.iconUrl;
            if (urlModel3 != null && (height = urlModel3.getHeight()) != null) {
                iIntValue = height.intValue();
            } else {
                iIntValue = 12;
            }
            duxRightIconButton.setIconSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, Math.min(LIZ(iIntValue, r1), 32), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            UrlModel urlModel4 = btnIconInfo.iconUrl;
            if (urlModel4 == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FeedBottomBtnTemplateView$loadIcon$1(this, urlModel4, new ALambdaS897S0100000_13(duxRightIconButton, 154), null), 3, null);
        }
    }

    public final void LIZJ(C14F1 leftConfig, View.OnClickListener leftOnClickListener, C14F1 rightConfig, View.OnClickListener rightOnClickListener) {
        Intrinsics.checkNotNullParameter(leftConfig, "leftConfig");
        Intrinsics.checkNotNullParameter(leftOnClickListener, "leftOnClickListener");
        Intrinsics.checkNotNullParameter(rightConfig, "rightConfig");
        Intrinsics.checkNotNullParameter(rightOnClickListener, "rightOnClickListener");
        this.a.setVisibility(0);
        float f = 3;
        LayoutParamExtensionsKt.LJ(this.a, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.b.setVisibility(0);
        LayoutParamExtensionsKt.LJI(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.b);
        LIZIZ(this.a, leftConfig, leftOnClickListener);
        LIZIZ(this.b, rightConfig, rightOnClickListener);
    }
}
