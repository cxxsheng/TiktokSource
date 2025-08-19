package com.ss.android.ugc.aweme.closefriends.moment.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import defpackage.v2;

/* loaded from: classes12.dex */
public class MomentRoundedImageView extends SmartImageView {
    public float a;

    public final float getRadius() {
        return this.a;
    }

    public final void setRadius(float f) {
        this.a = f;
        getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(f));
    }

    @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.v.MomentRoundedImageView", "com_ss_android_ugc_aweme_closefriends_moment_view_MomentRoundedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MomentRoundedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
