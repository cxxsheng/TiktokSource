package com.ss.android.ugc.aweme.feed.widget.right;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.antiburn.IAntiBurn;
import com.bytedance.dux.antiburn.MiuiAntiBurnDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FeedCommentImageView extends AppCompatImageView implements IAntiBurn {
    public final MiuiAntiBurnDelegate a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedCommentImageView(Context context) {
        this(context, null, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedCommentImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.dux.antiburn.IAntiBurn
    public boolean getScreenAntiBurnEnabled() {
        return this.a.getScreenAntiBurnEnabled();
    }

    @Override // android.widget.ImageView, android.view.View, com.bytedance.dux.antiburn.IAntiBurn
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.c = true;
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.dux.antiburn.IAntiBurn
    public void setScreenAntiBurnEnabled(boolean z) {
        this.a.b = z;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.rig3.FeedCommentImageView", "com_ss_android_ugc_aweme_feed_widget_right_FeedCommentImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedCommentImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new MiuiAntiBurnDelegate(this);
    }

    public /* synthetic */ FeedCommentImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
