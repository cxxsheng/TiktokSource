package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import X.C938603ev;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;

/* loaded from: classes15.dex */
public class AvatarImageWithVerifyAndLive2 extends AvatarImageWithVerifyAndLive {
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public FrameLayout s;

    public final FrameLayout getAnimationWrapperView() {
        return this.s;
    }

    public final FrameLayout.LayoutParams getAnimationWrapperViewParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public int getVerifyIconSize() {
        return (int) C938603ev.LIZ(16);
    }

    private final float getMReferenceHeight() {
        return ((Number) this.p.getValue()).floatValue();
    }

    private final float getMReferenceLiveTagHeight() {
        return ((Number) this.r.getValue()).floatValue();
    }

    private final float getMReferenceLiveTagWidth() {
        return ((Number) this.q.getValue()).floatValue();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive, com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public final void LIZLLL() {
        super.LIZLLL();
        this.s = new FrameLayout(getContext());
    }

    public final float getMReferenceWidth() {
        return ((Number) this.o.getValue()).floatValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.AvatarImageWithVerifyAndLive2", "com_ss_android_ugc_aweme_discover_widget_AvatarImageWithVerifyAndLive2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AvatarImageWithVerifyAndLive2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(357));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 755));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(356));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(355));
    }

    public final void LJIIIIZZ(float f, float f2) {
        int mReferenceLiveTagWidth = (int) ((f * getMReferenceLiveTagWidth()) / getMReferenceWidth());
        int mReferenceLiveTagHeight = (int) ((f2 * getMReferenceLiveTagHeight()) / getMReferenceHeight());
        SmartImageView smartImageView = this.n;
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = mReferenceLiveTagWidth;
            layoutParams.height = mReferenceLiveTagHeight;
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
    }
}
