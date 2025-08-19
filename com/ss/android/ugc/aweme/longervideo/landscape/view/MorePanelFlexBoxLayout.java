package com.ss.android.ugc.aweme.longervideo.landscape.view;

import X.AbstractC2228708hW;
import X.C0XNL;
import X.C1501905na;
import Y.AComparatorS58S0000000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MorePanelFlexBoxLayout extends ViewGroup {
    public int a;
    public int b;
    public int c;
    public final ArrayList<AbstractC2228708hW> d;

    public final void setHorizontalSpace(int i) {
        this.a = C1501905na.LIZIZ(i);
    }

    public final void setMaxLineWidth(int i) {
        this.c = C1501905na.LIZIZ(i);
    }

    public final void setVerticalSpace(int i) {
        this.b = C1501905na.LIZIZ(i);
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.MorePanelFlexBoxLayout", "com_ss_android_ugc_aweme_longervideo_landscape_view_MorePanelFlexBoxLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MorePanelFlexBoxLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = ScreenUtils.getScreenWidth(context);
        this.d = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int childCount = getChildCount();
        this.d.clear();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AbstractC2228708hW) && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                this.d.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
        ArrayList<AbstractC2228708hW> arrayList = this.d;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS58S0000000_4(8));
        }
        int size3 = this.d.size();
        int i4 = 0;
        int i5 = 0;
        int measuredHeight = 0;
        int measuredWidth = 0;
        int i6 = 0;
        while (i4 < size3) {
            AbstractC2228708hW abstractC2228708hW = this.d.get(i4);
            Intrinsics.checkNotNullExpressionValue(abstractC2228708hW, "get(...)");
            AbstractC2228708hW abstractC2228708hW2 = abstractC2228708hW;
            measuredWidth += abstractC2228708hW2.getMeasuredWidth();
            if (abstractC2228708hW2.getMeasuredHeight() > measuredHeight) {
                measuredHeight = abstractC2228708hW2.getMeasuredHeight();
            }
            if (measuredWidth > i6) {
                i6 = measuredWidth;
            }
            i4++;
            if (i4 < this.d.size()) {
                if (this.a + measuredWidth + this.d.get(i4).getMeasuredWidth() > this.c) {
                    i5 += measuredHeight + this.b;
                    measuredHeight = 0;
                    measuredWidth = 0;
                } else {
                    measuredWidth += this.a;
                }
            }
        }
        int i7 = i5 + measuredHeight;
        if (mode != 1073741824) {
            size = i6;
        }
        if (mode2 != 1073741824) {
            size2 = i7;
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        this.d.clear();
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AbstractC2228708hW) && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                this.d.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
        ArrayList<AbstractC2228708hW> arrayList = this.d;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS58S0000000_4(7));
        }
        int i6 = 0;
        int measuredHeight = 0;
        int measuredWidth = 0;
        int i7 = 0;
        while (i6 < this.d.size()) {
            AbstractC2228708hW abstractC2228708hW = this.d.get(i6);
            Intrinsics.checkNotNullExpressionValue(abstractC2228708hW, "get(...)");
            AbstractC2228708hW abstractC2228708hW2 = abstractC2228708hW;
            if (abstractC2228708hW2.getMeasuredHeight() > measuredHeight) {
                measuredHeight = abstractC2228708hW2.getMeasuredHeight();
            }
            abstractC2228708hW2.layout(measuredWidth, i7, abstractC2228708hW2.getMeasuredWidth() + measuredWidth, abstractC2228708hW2.getMeasuredHeight() + i7);
            measuredWidth += abstractC2228708hW2.getMeasuredWidth();
            i6++;
            if (i6 < this.d.size()) {
                if (this.a + measuredWidth + this.d.get(i6).getMeasuredWidth() > this.c) {
                    i7 += measuredHeight + this.b;
                    measuredHeight = 0;
                    measuredWidth = 0;
                } else {
                    measuredWidth += this.a;
                }
            }
        }
    }
}
