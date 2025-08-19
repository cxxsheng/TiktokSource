package com.bytedance.ies.ugc.aweme.photos.ui;

import X.C10835045m;
import X.InterfaceC1223000hp1;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SlideLeftFrameLayout extends FrameLayout {
    public static final float k = DuxUnitExtensionKt.dp2px(60.0f);
    public View a;
    public float b;
    public HandyViewPager c;
    public boolean d;
    public InterfaceC1223000hp1 e;
    public int f;
    public int g;
    public final Paint h;
    public int i;
    public float j;

    @Override // android.view.View
    public final void onFinishInflate() {
        this.a = getChildAt(0);
        super.onFinishInflate();
    }

    public final boolean LIZ() {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNeedTranslate, innerPager.canScrollHorizontally(1): ");
        HandyViewPager handyViewPager = this.c;
        if (handyViewPager != null) {
            boolValueOf = Boolean.valueOf(handyViewPager.canScrollHorizontally(1));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        HandyViewPager handyViewPager2 = this.c;
        if (handyViewPager2 != null && !handyViewPager2.canScrollHorizontally(1)) {
            return true;
        }
        return false;
    }

    public final void setSlideLeftListener(InterfaceC1223000hp1 interfaceC1223000hp1) {
        this.e = interfaceC1223000hp1;
    }

    public final void setTouchSlop(int i) {
        this.i = i;
    }

    public final void setBgColor(int i) {
        this.h.setColor(i);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        HandyViewPager handyViewPager = this.c;
        if (handyViewPager != null && !handyViewPager.canScrollHorizontally(1) && this.e != null && i > 0) {
            return true;
        }
        return super.canScrollHorizontally(i);
    }

    public final void setRadius(int i) {
        this.g = i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.g > 0) {
            setClipToOutline(true);
            setOutlineProvider(new C10835045m(this.g, measuredWidth, measuredHeight));
        }
    }

    public final void setTriggerOffset(float f) {
        if (f >= 0.0f && f <= ScreenUtils.getFixedScreenWidth(getContext())) {
            this.j = f;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        View view = this.a;
        if (view != null && view.getTranslationX() != 0.0f) {
            canvas.drawRect(0.0f, getTop(), getRight(), getBottom(), this.h);
        }
    }

    public final void setInnerPager(HandyViewPager handyViewPager) {
        Float fValueOf;
        View view = this.a;
        if (view != null) {
            fValueOf = Float.valueOf(view.getTranslationX());
        } else {
            fValueOf = null;
        }
        if (!Intrinsics.areEqual(fValueOf, 0.0f) && handyViewPager == null) {
            this.d = true;
            return;
        }
        this.d = false;
        this.c = handyViewPager;
        if (this.a == null) {
            this.a = getChildAt(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r7.getActionMasked()
            if (r1 == 0) goto L37
            r0 = 2
            if (r1 != r0) goto L3d
            boolean r0 = r6.LIZ()
            if (r0 == 0) goto L3d
            float r1 = r6.b
            float r0 = r7.getX()
            float r1 = r1 - r0
            int r0 = r6.i
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L3d
            android.view.ViewParent r0 = r6.getParent()
            r1 = 1
            if (r0 == 0) goto L2c
            r0.requestDisallowInterceptTouchEvent(r1)
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            if (r0 == 0) goto L66
            boolean r5 = r0.booleanValue()
            goto L42
        L37:
            float r0 = r7.getX()
            r6.b = r0
        L3d:
            boolean r1 = super.onInterceptTouchEvent(r7)
            goto L2c
        L42:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L59
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L59
            if (r0 == 0) goto L65
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L59
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L59
            if (r0 == 0) goto L65
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L59
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L59
            return r5
        L59:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ie.u.aw.ph.ui.SlideLeftFrameLayout"
            java.lang.String r0 = "com_bytedance_ies_ugc_aweme_photos_ui_SlideLeftFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L65:
            return r5
        L66:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.ui.SlideLeftFrameLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.photos.ui.SlideLeftFrameLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideLeftFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.h = paint;
        this.i = ViewConfiguration.get(context).getScaledTouchSlop();
        this.j = k;
        setMotionEventSplittingEnabled(false);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
    }
}
