package com.ss.android.ugc.aweme.base.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes15.dex */
public class AvatarImageWithVerifyAndLive extends AvatarImageWithVerify {
    public SmartImageView n;

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public void LIZ() {
        super.LIZ();
        addView(this.n, getLiveLayoutParams());
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public void LIZLLL() {
        super.LIZLLL();
        SmartImageView smartImageView = new SmartImageView(getContext());
        this.n = smartImageView;
        try {
            smartImageView.setImageDrawable(getResources().getDrawable(R.drawable.__res_0x7f08420a));
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.ava15", "in", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.n.setVisibility(8);
    }

    public FrameLayout.LayoutParams getLiveLayoutParams() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 41), (int) UIUtils.dip2Px(getContext(), 17));
        layoutParams.gravity = 49;
        return layoutParams;
    }

    public final void LJII(boolean z) {
        if (!z) {
            this.n.setVisibility(8);
        } else {
            this.n.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.ava15", "com_ss_android_ugc_aweme_base_ui_AvatarImageWithVerifyAndLive_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AvatarImageWithVerifyAndLive(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public AvatarImageWithVerifyAndLive(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
    }
}
