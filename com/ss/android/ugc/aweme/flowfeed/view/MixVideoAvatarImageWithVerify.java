package com.ss.android.ugc.aweme.flowfeed.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;

/* loaded from: classes12.dex */
public class MixVideoAvatarImageWithVerify extends AvatarImageWithVerify {

    public static final class a {
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public int getVerifyIconSize() {
        return UnitUtils.dp2px(16.0d);
    }

    public MixVideoAvatarImageWithVerify(Context context) {
        super(context, null);
        SmartAvatarImageView smartAvatarImageView = this.a;
        if (smartAvatarImageView != null) {
            smartAvatarImageView.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.flo4.v.MixVideoAvatarImageWithVerify", "com_ss_android_ugc_aweme_flowfeed_view_MixVideoAvatarImageWithVerify_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MixVideoAvatarImageWithVerify(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        SmartAvatarImageView smartAvatarImageView = this.a;
        if (smartAvatarImageView != null) {
            smartAvatarImageView.setVisibility(8);
        }
    }
}
