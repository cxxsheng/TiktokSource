package com.ss.android.ugc.aweme.feed.long_press_panel.ui;

import X.C0XNL;
import Y.ARunnableS13S0110000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LPPViewMeasureOpt;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class LongPressPanelIconSmartCircleImageView extends SmartCircleImageView {
    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, android.widget.ImageView, android.view.View
    public final void onVisibilityAggregated(boolean z) throws IllegalAccessException, IllegalArgumentException {
        if (((Boolean) LPPViewMeasureOpt.LIZ.getValue()).booleanValue()) {
            TimonTransmit.android_view_View_post(this, new ARunnableS13S0110000_4(this, z, 0));
        } else {
            super.onVisibilityAggregated(z);
        }
    }

    @Override // com.bytedance.lighten.loader.SmartCircleImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.LongPressPanelIconSmartCircleImageView", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_LongPressPanelIconSmartCircleImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LongPressPanelIconSmartCircleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
