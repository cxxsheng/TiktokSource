package com.ss.android.ugc.aweme.widget;

import X.C015I;
import X.C0XNL;
import X.C938603ev;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class SearchCommodityTabLayout extends DmtTabLayout {
    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SearchCommodityTabLayout", "com_ss_android_ugc_aweme_widget_SearchCommodityTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCommodityTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout, android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int tabStripLeftPadding = getTabStripLeftPadding() + getTabStripRightPadding();
        int tabCount = getTabCount();
        for (int i3 = 0; i3 < tabCount; i3++) {
            View viewLJIIL = LJIIL(i3);
            if (viewLJIIL.getVisibility() == 0) {
                tabStripLeftPadding += viewLJIIL.getMeasuredWidth();
            }
        }
        if (tabStripLeftPadding > getMeasuredWidth()) {
            LJIJJ((int) C938603ev.LIZ(5), (int) C938603ev.LIZ(5));
            int tabCount2 = getTabCount();
            for (int i4 = 0; i4 < tabCount2; i4++) {
                View viewLJIIL2 = LJIIL(i4);
                if (viewLJIIL2.getVisibility() == 0) {
                    viewLJIIL2.setPadding((int) C938603ev.LIZ(11), 0, (int) C938603ev.LIZ(11), 0);
                }
            }
        }
        if (C015I.LIZ()) {
            setTabPaddingTop((int) C938603ev.LIZ(2));
        }
    }
}
