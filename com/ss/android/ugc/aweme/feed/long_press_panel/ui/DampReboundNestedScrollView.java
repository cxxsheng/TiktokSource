package com.ss.android.ugc.aweme.feed.long_press_panel.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class DampReboundNestedScrollView extends FixedNestedScrollView {
    public boolean d;
    public boolean e;
    public float f;
    public int g;
    public int h;
    public float i;
    public final float j;
    public View k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9906m;
    public final Lazy n;
    public final Lazy o;

    public final int getCanDragDirection() {
        return this.g;
    }

    public final boolean getEnableDampRebound() {
        return this.d;
    }

    public final boolean getEnableTouchEvent() {
        return this.e;
    }

    public final float getMaxDragDistance() {
        return this.f;
    }

    private final SpringAnimation getReboundAnimation() {
        return (SpringAnimation) this.n.getValue();
    }

    private final int getScaledTouchSlop() {
        return ((Number) this.o.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ui.FixedNestedScrollView, android.view.View
    public final void onFinishInflate() {
        if (getChildCount() > 0) {
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        }
        super.onFinishInflate();
    }

    public final void setCanDragDirection(int i) {
        this.g = i;
    }

    public final void setEnableDampRebound(boolean z) {
        this.d = z;
    }

    public final void setEnableTouchEvent(boolean z) {
        this.e = z;
    }

    public final void setMaxDragDistance(float f) {
        this.f = f;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.f9906m = z;
    }

    public final void LJ(View view) {
        this.i = 0.0f;
        this.l = 0.0f;
        this.h = 1;
        if (!getReboundAnimation().isRunning() && view.getTranslationY() != 0.0f) {
            getReboundAnimation().start();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ui.FixedNestedScrollView, androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.e) {
            try {
                zOnTouchEvent = super.onTouchEvent(ev);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.ui.dam1", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_DampReboundNestedScrollView__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            zOnTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.lon1.ui.dam1", "com_ss_android_ugc_aweme_feed_long_press_panel_ui_DampReboundNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006b, code lost:
    
        if (com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r10) == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006d, code lost:
    
        r1 = r1 / r10.j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
    
        if (r5 == r10.h) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0074, code lost:
    
        r10.l = 1.0E-7f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        return super.dispatchTouchEvent(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b9, code lost:
    
        if (com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r10) == r4) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00dd, code lost:
    
        if (r10.l != 0.0f) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00df, code lost:
    
        r10.l = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e1, code lost:
    
        r1 = r1 - r10.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e6, code lost:
    
        if (r1 >= 0.0f) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e8, code lost:
    
        r1 = kotlin.ranges.RangesKt___RangesKt.coerceAtLeast(r1, -r10.f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00f7, code lost:
    
        if (getReboundAnimation().isRunning() == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f9, code lost:
    
        getReboundAnimation().cancel();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0100, code lost:
    
        r3.setTranslationY(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0103, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0106, code lost:
    
        if (r1 <= 0.0f) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0108, code lost:
    
        r1 = kotlin.ranges.RangesKt___RangesKt.coerceAtMost(r1, r10.f);
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.ui.DampReboundNestedScrollView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DampReboundNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DampReboundNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
        this.e = true;
        this.f = Float.MAX_VALUE;
        this.g = 1;
        this.h = 1;
        this.j = 3.0f;
        this.n = FeedDescExternalKt.LIZLLL(new ALambdaS856S0100000_25(this, 177));
        this.o = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(context, 248));
    }
}
