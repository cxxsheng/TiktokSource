package com.ss.android.ugc.aweme.bizmodule.c2feed.feed.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NearbyC2ProductPriceInfoViewV4 extends NearbyC2ProductPriceInfoView {
    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.view.NearbyC2ProductPriceInfoView
    public final void LIZ() {
        View.inflate(getContext(), R.layout.__res_0x7f0d269f, this);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.view.NearbyC2ProductPriceInfoView
    public final void LIZIZ() {
        DuxTextView finalPricePostfix = getFinalPricePostfix();
        if (finalPricePostfix != null) {
            finalPricePostfix.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.c2feed.feed.view.NearbyC2ProductPriceInfoView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.v.NearbyC2ProductPriceInfoViewV4", "com_ss_android_ugc_aweme_bizmodule_c2feed_feed_view_NearbyC2ProductPriceInfoViewV4_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2ProductPriceInfoViewV4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
