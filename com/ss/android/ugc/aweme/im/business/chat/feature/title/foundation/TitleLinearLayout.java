package com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TitleLinearLayout extends LinearLayout {
    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.tit1.fou.TitleLinearLayout", "com_ss_android_ugc_aweme_im_business_chat_feature_title_foundation_TitleLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r10, int r11) {
        /*
            r9 = this;
            int r1 = android.view.View.MeasureSpec.getMode(r10)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r1 == r0) goto L10
            r0 = 1073741824(0x40000000, float:2.0)
            if (r1 == r0) goto L10
        Lc:
            super.onMeasure(r10, r11)
            return
        L10:
            r6 = 0
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r9, r6)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.rips.slot.SlotView
            if (r0 == 0) goto Lc
            com.ss.android.ugc.aweme.im.rips.slot.SlotView r5 = (com.ss.android.ugc.aweme.im.rips.slot.SlotView) r5
            if (r5 == 0) goto Lc
            int r4 = android.view.View.MeasureSpec.getSize(r10)
            int r1 = r9.getChildCount()
            r0 = 1
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r0, r1)
            java.util.Iterator r8 = r0.iterator()
            r7 = 0
        L2f:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L69
            r0 = r8
            kotlin.collections.IntIterator r0 = (kotlin.collections.IntIterator) r0
            int r0 = r0.nextInt()
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r9, r0)
            boolean r0 = r1 instanceof android.view.ViewStub
            if (r0 != 0) goto L67
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r0 = r1.getVisibility()
            if (r0 != 0) goto L67
            r1.measure(r6, r6)
            int r3 = r1.getMeasuredWidth()
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
            int r1 = r2.leftMargin
            int r0 = r2.rightMargin
            int r1 = r1 + r0
            int r3 = r3 + r1
        L65:
            int r7 = r7 + r3
            goto L2f
        L67:
            r3 = 0
            goto L65
        L69:
            int r4 = r4 - r7
            r5.setMaxWidth(r4)
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.TitleLinearLayout.onMeasure(int, int):void");
    }
}
