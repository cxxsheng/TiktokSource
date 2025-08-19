package com.ss.android.ugc.aweme.newfollow.ui;

import X.C05L9;
import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AutoWarpView extends FrameLayout {
    public int a;
    public C05L9 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final List<Integer> g;
    public final Map<Integer, Integer> h;

    public final C05L9 getAdapter() {
        return this.b;
    }

    public final int getCurLine() {
        return this.f;
    }

    public final int getMaxLine() {
        return this.c;
    }

    public final int getSpacingHorizontal() {
        return this.d;
    }

    public final int getSpacingVerticals() {
        return this.e;
    }

    public final void setCurLine(int i) {
        this.f = i;
    }

    public final void setMaxLine(int i) {
        this.c = i;
    }

    public final void setSpacingHorizontal(int i) {
        this.d = i;
    }

    public final void setSpacingVerticals(int i) {
        this.e = i;
    }

    public final void setHorizontalGravity(int i) {
        this.a = i;
        requestLayout();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new20.ui.AutoWarpView", "com_ss_android_ugc_aweme_newfollow_ui_AutoWarpView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAdapter(C05L9 c05l9) {
        int iLIZ;
        C05L9 c05l92;
        this.b = c05l9;
        if (c05l9 != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c05l9.LIZ = context;
            c05l9.LIZIZ = this;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            C05L9 c05l93 = this.b;
            if (c05l93 != null && (iLIZ = c05l93.LIZ()) != 0 && (c05l92 = this.b) != null) {
                for (int i = 0; i < iLIZ; i++) {
                    addView(c05l92.LIZIZ(i));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoWarpView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1;
        this.c = -1;
        this.g = new ArrayList();
        this.h = new LinkedHashMap();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0400bb, R.attr.__res_0x7f04066c, R.attr.__res_0x7f04066e, R.attr.__res_0x7f0408e9, R.attr.__res_0x7f040eef}, R.attr.__res_0x7f0400bb, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.d = (int) typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
            this.e = (int) typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
            this.a = typedArrayObtainStyledAttributes.getInteger(1, 1);
            this.c = typedArrayObtainStyledAttributes.getInteger(3, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d3  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r11, int r12) {
        /*
            r10 = this;
            X.05L9 r0 = r10.b
            if (r0 != 0) goto L8
            super.onMeasure(r11, r12)
            return
        L8:
            java.util.List<java.lang.Integer> r0 = r10.g
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.Map<java.lang.Integer, java.lang.Integer> r0 = r10.h
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.clear()
            int r9 = android.view.View.MeasureSpec.getSize(r11)
            int r0 = r10.getPaddingLeft()
            int r9 = r9 - r0
            int r0 = r10.getPaddingRight()
            int r9 = r9 - r0
            X.05L9 r0 = r10.b
            r6 = 0
            if (r0 == 0) goto L6e
            r5 = 0
            r8 = 0
            r4 = 0
        L2c:
            int r0 = r10.getChildCount()
            if (r5 >= r0) goto L6d
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r10, r5)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r6)
            r3.measure(r1, r0)
            int r2 = r3.getMeasuredWidth()
            int r7 = r3.getMeasuredHeight()
            int r3 = r9 - r8
            if (r2 < r3) goto L96
            if (r8 == 0) goto L98
            java.util.Map<java.lang.Integer, java.lang.Integer> r2 = r10.h
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            int r0 = r10.d
            int r3 = r3 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.put(r1, r0)
            int r4 = r4 + 1
            int r0 = r10.c
            if (r4 != r0) goto L94
            int r0 = r10.getChildCount()
            int r0 = r0 - r5
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(r10, r5, r0)
        L6d:
            r6 = r4
        L6e:
            r10.f = r6
            int r3 = android.view.View.MeasureSpec.getSize(r11)
            java.util.List<java.lang.Integer> r0 = r10.g
            int r2 = kotlin.collections.CollectionsKt.sumOfInt(r0)
            int r1 = r10.e
            java.util.List<java.lang.Integer> r0 = r10.g
            int r0 = r0.size()
            int r0 = r0 + (-1)
            int r1 = r1 * r0
            int r2 = r2 + r1
            int r0 = r10.getPaddingTop()
            int r2 = r2 + r0
            int r0 = r10.getPaddingBottom()
            int r2 = r2 + r0
            r10.setMeasuredDimension(r3, r2)
            return
        L94:
            r8 = 0
            goto L2c
        L96:
            if (r8 != 0) goto Ld3
        L98:
            int r1 = r4 + 1
            java.util.List<java.lang.Integer> r0 = r10.g
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r1 <= r0) goto Ld3
            java.util.List<java.lang.Integer> r1 = r10.g
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
        Laf:
            int r0 = r10.getMeasuredWidth()
            if (r2 <= r0) goto Lb9
            int r2 = r10.getMeasuredWidth()
        Lb9:
            int r0 = r10.d
            int r2 = r2 + r0
            int r8 = r8 + r2
            java.util.Map<java.lang.Integer, java.lang.Integer> r3 = r10.h
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            int r1 = r9 - r8
            int r0 = r10.d
            int r1 = r1 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r3.put(r2, r0)
            int r5 = r5 + 1
            goto L2c
        Ld3:
            java.util.List<java.lang.Integer> r0 = r10.g
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r4)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 >= r7) goto Laf
            java.util.List<java.lang.Integer> r1 = r10.g
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.set(r4, r0)
            goto Laf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newfollow.ui.AutoWarpView.onMeasure(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r16, int r17, int r18, int r19, int r20) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.newfollow.ui.AutoWarpView.onLayout(boolean, int, int, int, int):void");
    }
}
