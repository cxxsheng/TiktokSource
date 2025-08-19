package com.ss.android.ugc.aweme.feed.widget;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SizeChangeMarqueeView extends MarqueeView {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SizeChangeMarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.MarqueeView
    public void setTextSize(int i) {
        super.setTextSize(FeedUiOptAB.LIZIZ(i));
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.MarqueeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.SizeChangeMarqueeView", "com_ss_android_ugc_aweme_feed_widget_SizeChangeMarqueeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SizeChangeMarqueeView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        TextPaint textPaint = this.a;
        textPaint.setTextSize(FeedUiOptAB.LIZ(textPaint.getTextSize()));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070304);
        if (this.f10174m == dimensionPixelSize) {
            this.f10174m = FeedUiOptAB.LIZIZ(dimensionPixelSize);
        }
    }
}
