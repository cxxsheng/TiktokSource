package com.ss.android.ugc.aweme.homepage.tab.ui.bottom;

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

/* loaded from: classes15.dex */
public final class BottomTabAvatarImageWithVerifyAndLive extends AvatarImageWithVerifyAndLive {
    public FrameLayout o;

    public final FrameLayout getAnimationWrapperView() {
        return this.o;
    }

    public final FrameLayout.LayoutParams getAnimationWrapperViewParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public int getVerifyIconSize() {
        return UnitUtils.dp2px(16.0d);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive, com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public final void LIZLLL() {
        super.LIZLLL();
        this.o = new FrameLayout(getContext());
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive
    public FrameLayout.LayoutParams getLiveLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UnitUtils.dp2px(27.0d), UnitUtils.dp2px(11.0d));
        layoutParams.gravity = 81;
        return layoutParams;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerifyAndLive, com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public final void LIZ() {
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            frameLayout.addView(this.a, getAvatarLayoutParams());
            frameLayout.addView(this.n, getLiveLayoutParams());
        }
        addView(this.o, 0, getAnimationWrapperViewParams());
        addView(this.b, LIZIZ(getVerifyIconSize()));
        addView(this.c, LIZIZ(getVerifyIconSize()));
        addView(this.d, LIZIZ(getVerifyIconSize()));
        addView(this.e, LIZIZ(getVerifyIconSize()));
        addView(this.f, LIZIZ(getVerifyIconSize()));
        addView(this.g, LIZIZ(getVerifyIconSize()));
    }

    public final void setAnimationWrapperView(FrameLayout frameLayout) {
        this.o = frameLayout;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.bot.BottomTabAvatarImageWithVerifyAndLive", "com_ss_android_ugc_aweme_homepage_tab_ui_bottom_BottomTabAvatarImageWithVerifyAndLive_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public BottomTabAvatarImageWithVerifyAndLive(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }
}
