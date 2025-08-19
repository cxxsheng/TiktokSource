package com.ss.android.ugc.aweme.collect.component;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MultiImageLayout extends ViewGroup {
    public final int a;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.com3.MultiImageLayout", "com_ss_android_ugc_aweme_collect_component_MultiImageLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiImageLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int childCount = getChildCount();
        if (childCount != 3) {
            if (childCount != 4) {
                super.onMeasure(i, i2);
                return;
            }
            measureChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824));
            measureChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824));
            measureChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 2), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824));
            measureChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 3), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824));
            setMeasuredDimension(i, i2);
            return;
        }
        measureChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824), i2);
        measureChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824));
        measureChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 2), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824), View.MeasureSpec.makeMeasureSpec((size - this.a) / 2, 1073741824));
        setMeasuredDimension(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = ((i3 - i) - i5) / 2;
        int i7 = ((i4 - i2) - i5) / 2;
        int childCount = getChildCount();
        if (childCount != 3) {
            if (childCount == 4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).layout(i, i2, i6, i7);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1).layout(this.a + i6, i2, i3, i7);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 2).layout(i, this.a + i7, i6, i4);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 3);
                int i8 = this.a;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i6 + i8, i7 + i8, i3, i4);
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0).layout(i, i2, i6, i4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 1).layout(this.a + i6, i2, i3, i7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 2);
        int i9 = this.a;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.layout(i6 + i9, i7 + i9, i3, i4);
    }
}
