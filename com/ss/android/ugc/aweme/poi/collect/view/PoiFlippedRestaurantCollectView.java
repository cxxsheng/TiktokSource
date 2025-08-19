package com.ss.android.ugc.aweme.poi.collect.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PoiFlippedRestaurantCollectView extends PoiRankFeedBottomCollectView {
    public PoiFlippedRestaurantCollectView() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.poi.collect.view.PoiRankFeedBottomCollectView, X.AbstractC20743415zZ
    public int getLayoutId() {
        return R.layout.__res_0x7f0d29cb;
    }

    @Override // com.ss.android.ugc.aweme.poi.collect.view.PoiRankFeedBottomCollectView, X.AbstractC20743315zY, X.AbstractC20743415zZ, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.col.v.PoiFlippedRestaurantCollectView", "com_ss_android_ugc_aweme_poi_collect_view_PoiFlippedRestaurantCollectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFlippedRestaurantCollectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
