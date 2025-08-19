package com.ss.android.ugc.aweme.feed.ui;

import X.C08WD;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes45.dex */
public class FeedFollowUserBtn extends C08WD {
    public float o;

    @Override // X.C08WD
    public int getFollowButtonTextColorRes() {
        return R.color.__res_0x7f060095;
    }

    @Override // X.C08WD, com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn
    public int getLayout() {
        return R.layout.__res_0x7f0d086a;
    }

    @Override // X.C08WD
    public float getDefaultWidth() {
        return this.o;
    }

    @Override // X.C08WD
    public void setDefaultWidth(float f) {
        this.o = f;
    }

    @Override // X.C08WD, com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, X.C08WC
    public final int LIZ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        return RangesKt___RangesKt.coerceAtMost(super.LIZ(textView), this.e);
    }

    public final void setBackGroundClicked(boolean z) {
        if (z) {
            this.a.setBackgroundResource(getClickedBgResId());
        } else {
            this.a.setBackgroundResource(getNormalBgResId());
        }
    }

    @Override // X.C08WD, com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.FeedFollowUserBtn", "com_ss_android_ugc_aweme_feed_ui_FeedFollowUserBtn_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedFollowUserBtn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedFollowUserBtn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setClickedBgResId(R.drawable.__res_0x7f0812de);
        this.o = 126.5f;
    }
}
