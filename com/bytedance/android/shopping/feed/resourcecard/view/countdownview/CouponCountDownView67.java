package com.bytedance.android.shopping.feed.resourcecard.view.countdownview;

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

/* loaded from: classes53.dex */
public final class CouponCountDownView67 extends BaseCountDownView {
    public CouponCountDownView67() {
        throw null;
    }

    @Override // com.bytedance.android.shopping.feed.resourcecard.view.countdownview.BaseCountDownView
    public int getLayout() {
        return R.layout.__res_0x7f0d0d10;
    }

    @Override // com.bytedance.android.shopping.feed.resourcecard.view.countdownview.BaseCountDownView, androidx.appcompat.widget.LinearLayoutCompat, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.countdownview.CouponCountDownView67", "com_bytedance_android_shopping_feed_resourcecard_view_countdownview_CouponCountDownView67_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.shopping.feed.resourcecard.view.countdownview.BaseCountDownView
    public final void LIZJ(long j) {
        long j2 = j / 1000;
        if (j2 > 0) {
            TextView tvHours = getTvHours();
            if (tvHours != null) {
                tvHours.setText(getContext().getString(R.string.__res_0x7f1128a4, Long.valueOf(j2 / 3600)));
            }
            TextView tvMins = getTvMins();
            if (tvMins != null) {
                tvMins.setText(getContext().getString(R.string.__res_0x7f1128a4, Long.valueOf((j2 % 3600) / 60)));
            }
            TextView tvSecs = getTvSecs();
            if (tvSecs != null) {
                tvSecs.setText(getContext().getString(R.string.__res_0x7f1128a4, Long.valueOf((j2 % 3600) % 60)));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponCountDownView67(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
