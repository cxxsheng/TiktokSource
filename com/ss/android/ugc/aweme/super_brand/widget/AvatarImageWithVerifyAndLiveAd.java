package com.ss.android.ugc.aweme.super_brand.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS852S0100000_21;

/* loaded from: classes15.dex */
public final class AvatarImageWithVerifyAndLiveAd extends AvatarImageWithVerifyAndLive {
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public FrameLayout s;

    public final FrameLayout getAnimationWrapperView() {
        return this.s;
    }

    private final FrameLayout.LayoutParams getAnimationWrapperViewParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public int getVerifyIconSize() {
        return UnitUtils.dp2px(16.0d);
    }

    private final int getMReferenceHeight() {
        return ((Number) this.p.getValue()).intValue();
    }

    private final int getMReferenceLiveTagHeight() {
        return ((Number) this.r.getValue()).intValue();
    }

    private final int getMReferenceLiveTagWidth() {
        return ((Number) this.q.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive, com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public final void LIZLLL() {
        super.LIZLLL();
        this.s = new FrameLayout(getContext());
    }

    public final int getMReferenceWidth() {
        return ((Number) this.o.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive
    public FrameLayout.LayoutParams getLiveLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UnitUtils.dp2px(38.0d), UnitUtils.dp2px(15.0d));
        layoutParams.gravity = 49;
        return layoutParams;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive, com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public final void LIZ() {
        FrameLayout frameLayout = this.s;
        if (frameLayout != null) {
            frameLayout.addView(this.a, getAvatarLayoutParams());
            frameLayout.addView(this.n, getLiveLayoutParams());
        }
        addView(this.s, 0, getAnimationWrapperViewParams());
        addView(this.b, LIZIZ(getVerifyIconSize()));
        addView(this.c, LIZIZ(getVerifyIconSize()));
        addView(this.d, LIZIZ(getVerifyIconSize()));
        addView(this.e, LIZIZ(getVerifyIconSize()));
        addView(this.f, LIZIZ(getVerifyIconSize()));
        addView(this.g, LIZIZ(getVerifyIconSize()));
    }

    public final void setAnimationWrapperView(FrameLayout frameLayout) {
        this.s = frameLayout;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive, com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sup8.w.AvatarImageWithVerifyAndLiveAd", "com_ss_android_ugc_aweme_super_brand_widget_AvatarImageWithVerifyAndLiveAd_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AvatarImageWithVerifyAndLiveAd(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(946));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1036));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(945));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(944));
    }
}
