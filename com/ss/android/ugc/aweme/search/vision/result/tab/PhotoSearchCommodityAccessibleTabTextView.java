package com.ss.android.ugc.aweme.search.vision.result.tab;

import X.C0XNL;
import X.C0Y0G;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PhotoSearchCommodityAccessibleTabTextView extends DmtTextView {
    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.tab.PhotoSearchCommodityAccessibleTabTextView", "com_ss_android_ugc_aweme_search_vision_result_tab_PhotoSearchCommodityAccessibleTabTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        if (z) {
            TextPaint paint = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
            paint.setTypeface(Typeface.create("PingFangSC-Semibold", 1));
        } else {
            TextPaint paint2 = getPaint();
            Intrinsics.checkNotNullExpressionValue(paint2, "getPaint(...)");
            paint2.setTypeface(Typeface.create("PingFangSC-Medium", 1));
        }
    }

    public PhotoSearchCommodityAccessibleTabTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0Y0G.LIZ(this);
        TextPaint paint = getPaint();
        if (paint != null) {
            paint.setTypeface(Typeface.create("PingFangSC-Medium", 1));
        }
    }
}
