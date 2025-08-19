package com.ss.android.ugc.aweme.longervideo.landscape.view;

import X.AbstractC2228708hW;
import X.C0XNL;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class MorePanelDiamondLayout extends ViewGroup {
    public final ArrayList<AbstractC2228708hW> a;
    public int b;
    public Triple<? extends View, Integer, ? extends ViewGroup.LayoutParams> c;
    public boolean d;

    public final int getMaxLineCount() {
        return this.b;
    }

    public final void LIZ() {
        Triple<? extends View, Integer, ? extends ViewGroup.LayoutParams> triple = this.c;
        if (triple != null && triple.getFirst().getParent() == null) {
            super.addView(triple.getFirst(), triple.getSecond().intValue(), triple.getThird());
        }
        this.c = null;
    }

    public final void setMaxLineCount(int i) {
        this.b = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon.lan.v.MorePanelDiamondLayout", "com_ss_android_ugc_aweme_longervideo_landscape_view_MorePanelDiamondLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MorePanelDiamondLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
        this.b = 4;
        this.d = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int childCount = getChildCount();
        this.a.clear();
        int iMax = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AbstractC2228708hW) && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                if (this.a.size() >= this.b) {
                    break;
                } else {
                    this.a.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
            iMax = Math.max(iMax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
        }
        int paddingTop = iMax + getPaddingTop() + getPaddingBottom();
        ArrayList<AbstractC2228708hW> arrayList = this.a;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS58S0000000_4(6));
        }
        if (mode != 1073741824) {
            size2 = paddingTop;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.d && this.c == null && view != null && getChildCount() == 0) {
            this.c = new Triple<>(view, Integer.valueOf(i), layoutParams);
            this.d = false;
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.08ei
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            }, 50L);
        } else {
            LIZ();
            super.addView(view, i, layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int childCount = getChildCount();
        this.a.clear();
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AbstractC2228708hW) && ViewExtensionsKt.isVisibile(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                this.a.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
        ArrayList<AbstractC2228708hW> arrayList = this.a;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS58S0000000_4(5));
        }
        Iterator<AbstractC2228708hW> it = this.a.iterator();
        int measuredWidth2 = 0;
        while (it.hasNext()) {
            measuredWidth2 += it.next().getMeasuredWidth();
        }
        if (this.a.size() > 1) {
            measuredWidth = (((getMeasuredWidth() - measuredWidth2) - getPaddingLeft()) - getPaddingRight()) / (this.a.size() - 1);
        } else {
            measuredWidth = 0;
        }
        int paddingLeft = getPaddingLeft();
        if (this.a.size() == 1) {
            AbstractC2228708hW abstractC2228708hW = this.a.get(0);
            Intrinsics.checkNotNullExpressionValue(abstractC2228708hW, "get(...)");
            AbstractC2228708hW abstractC2228708hW2 = abstractC2228708hW;
            abstractC2228708hW2.layout(paddingLeft, getPaddingTop(), abstractC2228708hW2.getMeasuredWidth() + paddingLeft, getPaddingTop() + abstractC2228708hW2.getMeasuredHeight());
            return;
        }
        for (int i6 = 0; i6 < this.a.size(); i6++) {
            AbstractC2228708hW abstractC2228708hW3 = this.a.get(i6);
            Intrinsics.checkNotNullExpressionValue(abstractC2228708hW3, "get(...)");
            AbstractC2228708hW abstractC2228708hW4 = abstractC2228708hW3;
            abstractC2228708hW4.layout(paddingLeft, getPaddingTop(), abstractC2228708hW4.getMeasuredWidth() + paddingLeft, getPaddingTop() + abstractC2228708hW4.getMeasuredHeight());
            paddingLeft += abstractC2228708hW4.getMeasuredWidth() + measuredWidth;
        }
    }
}
