package com.ss.android.ugc.aweme.im.business.chat.msgcell.ref;

import X.C0XNL;
import X.C1743720vMt;
import X.InterfaceC1702190uHu;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FixWidthFrameLayout extends FrameLayout implements InterfaceC1702190uHu {
    public final ArrayList<View> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public Function0<Unit> e;
    public final Lazy f;
    public boolean g;
    public Triple<? extends WeakReference<Context>, Integer, Integer> h;
    public int i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FixWidthFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getForceDoubleMargin() {
        return this.c;
    }

    public final boolean getLimitChildMaxWith() {
        return this.b;
    }

    public final boolean getNoWidthLimit() {
        return this.g;
    }

    private final GestureDetector getGestureDetector() {
        return (GestureDetector) this.f.getValue();
    }

    public final int getRealMaxWidth() {
        Integer numValueOf;
        Resources resources;
        DisplayMetrics displayMetrics;
        Resources resources2;
        Configuration configuration;
        Triple<? extends WeakReference<Context>, Integer, Integer> triple = this.h;
        WeakReference<Context> first = triple.getFirst();
        Integer second = triple.getSecond();
        Integer third = triple.getThird();
        Context context = getContext();
        Integer numValueOf2 = null;
        if (context != null && (resources2 = context.getResources()) != null && (configuration = resources2.getConfiguration()) != null) {
            numValueOf = Integer.valueOf(configuration.orientation);
        } else {
            numValueOf = null;
        }
        Context context2 = getContext();
        if (context2 != null && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            numValueOf2 = Integer.valueOf(displayMetrics.widthPixels);
        }
        if (this.i != 0 && Intrinsics.areEqual(first.get(), getContext()) && Intrinsics.areEqual(second, numValueOf) && Intrinsics.areEqual(third, numValueOf2)) {
            return this.i;
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        int iLIZ = C1743720vMt.LIZ(0, context3, this.c);
        this.i = iLIZ;
        this.h = new Triple<>(new WeakReference(getContext()), numValueOf, numValueOf2);
        return iLIZ;
    }

    public final void setForceDoubleMargin(boolean z) {
        this.c = z;
    }

    public final void setLimitChildMaxWith(boolean z) {
        this.b = z;
    }

    public final void setNoWidthLimit(boolean z) {
        this.g = z;
    }

    @Override // X.InterfaceC1702190uHu
    public void setRunOnBlockedTouch(Function0<Unit> function0) {
        this.e = function0;
    }

    @Override // X.InterfaceC1702190uHu
    public void setShouldBlockTouch(boolean z) {
        this.d = z;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            getGestureDetector().onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.ref4.FixWidthFrameLayout", "com_ss_android_ugc_aweme_im_business_chat_msgcell_ref_FixWidthFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.d
            if (r0 == 0) goto L18
            r1 = 1
            if (r7 == 0) goto L18
            int r0 = r7.getActionMasked()
            if (r0 != 0) goto L18
        Ld:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L3c
            boolean r5 = r0.booleanValue()
            goto L1d
        L18:
            boolean r1 = super.onInterceptTouchEvent(r7)
            goto Ld
        L1d:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L2f
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L3b
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L2f
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L3b
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L2f
            return r5
        L2f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.bu.cha.msgcell.ref4.FixWidthFrameLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_im_business_chat_msgcell_ref_FixWidthFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L3b:
            return r5
        L3c:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z;
        int childMeasureSpec;
        int childMeasureSpec2;
        if (this.g) {
            super.onMeasure(i, i2);
            return;
        }
        int childCount = getChildCount();
        int i3 = 1073741824;
        if (View.MeasureSpec.getMode(i) == 1073741824 && View.MeasureSpec.getMode(i2) == 1073741824) {
            z = false;
        } else {
            z = true;
        }
        this.a.clear();
        int iCombineMeasuredStates = 0;
        int iMax = 0;
        int i4 = 0;
        int iMax2 = 0;
        while (i4 < childCount) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getRealMaxWidth(), View.MeasureSpec.getMode(i3));
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (layoutParams2.width > getRealMaxWidth() && this.b) {
                    layoutParams2.width = -1;
                }
                measureChildWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iMakeMeasureSpec, 0, i2, 0);
                iMax = Math.max(iMax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
                iMax2 = Math.max(iMax2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin);
                iCombineMeasuredStates = FrameLayout.combineMeasuredStates(iCombineMeasuredStates, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredState());
                if (z && (layoutParams2.width == -1 || layoutParams2.height == -1)) {
                    this.a.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
            i4++;
            i3 = 1073741824;
        }
        int iMax3 = Math.max(iMax2, getSuggestedMinimumHeight());
        int iMax4 = Math.max(iMax, getSuggestedMinimumWidth());
        Drawable foreground = getForeground();
        if (foreground != null) {
            iMax3 = Math.max(iMax3, foreground.getMinimumHeight());
            iMax4 = Math.max(iMax4, foreground.getMinimumWidth());
        }
        setMeasuredDimension(FrameLayout.resolveSizeAndState(iMax4, i, iCombineMeasuredStates), FrameLayout.resolveSizeAndState(iMax3, i2, iCombineMeasuredStates << 16));
        int size = this.a.size();
        if (size > 1) {
            int i5 = 0;
            do {
                View view = this.a.get(i5);
                Intrinsics.checkNotNullExpressionValue(view, "get(...)");
                View view2 = view;
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                int i6 = marginLayoutParams.width;
                if (i6 == -1) {
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredWidth() - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin), 1073741824);
                } else {
                    childMeasureSpec = FrameLayout.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, i6);
                }
                int i7 = marginLayoutParams.height;
                if (i7 == -1) {
                    childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getMeasuredHeight() - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin), 1073741824);
                } else {
                    childMeasureSpec2 = FrameLayout.getChildMeasureSpec(i2, marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, i7);
                }
                view2.measure(childMeasureSpec, childMeasureSpec2);
                i5++;
            } while (i5 < size);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FixWidthFrameLayout(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = new ArrayList<>(1);
        this.b = true;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(context, this, 73));
        this.h = new Triple<>(new WeakReference(null), null, null);
    }
}
