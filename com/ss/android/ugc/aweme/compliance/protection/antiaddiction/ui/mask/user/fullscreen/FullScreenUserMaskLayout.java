package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.fullscreen;

import X.C0XNL;
import X.C1103904Di;
import X.C1314580kCj;
import X.C1316760kGF;
import X.C1319170kK8;
import X.C1319190kKA;
import Y.AConsumerS115S0100000_28;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class FullScreenUserMaskLayout extends BaseUserMaskLayout {
    public final FrameLayout A;
    public final FrameLayout B;
    public final C1319170kK8 C;
    public final ConstraintLayout y;
    public final FrameLayout z;

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final int LJII() {
        return R.layout.__res_0x7f0d0a80;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout, X.InterfaceC1321880kOV
    public final void release() {
        super.release();
        Animator animator = this.C.LIZLLL;
        if (animator != null) {
            animator.cancel();
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LIZIZ() {
        int screenWidth = UIUtils.getScreenWidth(getContext());
        if (screenWidth <= 0) {
            return;
        }
        int i = (int) ((300 / 375.0d) * screenWidth);
        LayoutParamExtensionsKt.setLayoutWidth(this.y, i);
        getMainTitle().setMaxWidth(i);
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.mas.us.ful5.FullScreenUserMaskLayout", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_mask_user_fullscreen_FullScreenUserMaskLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenUserMaskLayout(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32d_res_0x7f0ac2d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.y = constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._32h_res_0x7f0ac2da);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.z = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._314_res_0x7f0ac2c9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.A = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._313_res_0x7f0ac2c8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.B = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.C = new C1319170kK8(constraintLayout, getOperateFrame(), frameLayout);
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LJFF(C1316760kGF model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LJFF(model);
        getRouteBtn().setShadowLayer(4.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000"));
        getSleepRemindLaterBtn().setShadowLayer(4.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
        getSleepIgnoreBtn().setShadowLayer(4.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000"));
        getRestIgnoreBtn().setShadowLayer(4.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
        this.A.setBackground(C1103904Di.LIZ(GradientDrawable.Orientation.TOP_BOTTOM, "#59000000", "#00000000"));
        this.B.setBackground(C1103904Di.LIZ(GradientDrawable.Orientation.BOTTOM_TOP, "#66000000", "#00000000"));
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LJI(C1316760kGF model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LJI(model);
        getMainTitle().setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A1000000"));
        getSubTitle().setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A1000000"));
        C1314580kCj c1314580kCj = model.LJ;
        Boolean bool = c1314580kCj.LIZIZ;
        if (bool != null) {
            if (!bool.booleanValue()) {
                getTitleBgMask().setBackground(C1103904Di.LIZ(GradientDrawable.Orientation.LEFT_RIGHT, "#03000000", "#99000000", "#00000000"));
            }
        } else {
            final boolean z = c1314580kCj.LIZ;
            final String str = model.LIZJ;
            Observable observableObserveOn = Observable.create(new ObservableOnSubscribe<Boolean>(z, this, str) { // from class: X.0kKP
                public final /* synthetic */ boolean LIZ;
                public final /* synthetic */ String LIZIZ;

                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Boolean> emitter) {
                    JSONArray jSONArray;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    AntiAddictionNoticeComponent.a.getClass();
                    String string = C1317600kHb.LJJJJJ.getString(AntiAddictionNoticeComponent.i.LIZLLL.LJJIIJZLJL, null);
                    if (string != null) {
                        boolean z2 = this.LIZ;
                        String str2 = this.LIZIZ;
                        try {
                            ArrayList arrayList = new ArrayList();
                            JSONObject jSONObject = new JSONObject(string);
                            if (!z2) {
                                jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "relax_mask_fe");
                            } else {
                                jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "sleep_mask_fe");
                            }
                            Intrinsics.checkNotNull(jSONArray);
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                                JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "videos");
                                Intrinsics.checkNotNull(jSONArray2);
                                int length2 = jSONArray2.length();
                                for (int i2 = 0; i2 < length2; i2++) {
                                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2);
                                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                                    String string2 = JSONObjectProtectorUtils.getString(jSONObject3, "aweme_id");
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    arrayList.add(string2);
                                }
                            }
                            emitter.onNext(Boolean.valueOf(arrayList.contains(str2)));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.mas.us.ful5.FullScreenUserMaskLayout$calculateOfficailVideo$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                            emitter.onNext(Boolean.FALSE);
                        }
                    } else {
                        emitter.onNext(Boolean.FALSE);
                    }
                    emitter.onComplete();
                }

                {
                    this.LIZIZ = str;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 75), 29), new AConsumerS115S0100000_28((Function1) AFLambdaS383S0000000_25.get$arr$(290), 29));
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LJIIJ(boolean z) {
        final C1319170kK8 c1319170kK8 = this.C;
        c1319170kK8.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setStartDelay(2000L);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(c1319170kK8, 8));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new C1319190kKA() { // from class: X.0kK6
            public DelegateAnimatorListener _d_p;

            @Override // X.C1319190kKA, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewExtensionsKt.LJIIIIZZ(c1319170kK8.LIZ);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        valueAnimatorOfFloat2.setStartDelay(2000L);
        valueAnimatorOfFloat2.setDuration(500L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS212S0100000_28(c1319170kK8, 9));
        ValueAnimator valueAnimatorOfFloat3 = ObjectAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setStartDelay(2500L);
        valueAnimatorOfFloat3.setDuration(500L);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS212S0100000_28(c1319170kK8, 7));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new C1319190kKA() { // from class: X.0kK5
            public DelegateAnimatorListener _d_p;

            @Override // X.C1319190kKA, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewExtensionsKt.LJIIIIZZ(c1319170kK8.LIZIZ);
                ViewExtensionsKt.LJIIIIZZ(c1319170kK8.LIZJ);
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        animatorSet.start();
        c1319170kK8.LIZLLL = animatorSet;
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LIZ(C1316760kGF model, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.LIZ(model, z);
        if (!z) {
            LayoutParamExtensionsKt.setLayoutMarginBottom(this.y, getStatusBarHeight());
        }
    }

    @Override // com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.mask.user.BaseUserMaskLayout
    public final void LJIIJJI(int i, int i2, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        UIUtils.updateLayout(this.z, i, i2);
    }
}
