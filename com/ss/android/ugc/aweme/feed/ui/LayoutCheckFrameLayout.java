package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C1240910iHu;
import X.C1275350jBS;
import X.C173700eq;
import X.C1BIP;
import X.C1BJU;
import X.C1CS6;
import X.C1CSD;
import X.C21314118Mm;
import X.ChoreographerFrameCallbackC2234661CRp;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.LayoutCheckFrameLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LayoutCheckFrameLayout extends SafeRequestLayoutFrameLayout implements C1BIP, C1BJU {
    public final String b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final ChoreographerFrameCallbackC2234661CRp f;
    public boolean g;
    public boolean h;

    public RenderNode updateDisplayListIfDirty() {
        return com_ss_android_ugc_aweme_feed_ui_LayoutCheckFrameLayout_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren5(this);
    }

    public boolean getIsFeedTouchIntercepted() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = C173700eq.LIZ;
        if (C173700eq.LIZ) {
            Choreographer.getInstance().postFrameCallback(this.f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        boolean z = C173700eq.LIZ;
        if (C173700eq.LIZ) {
            Choreographer.getInstance().removeFrameCallback(this.f);
        }
    }

    @Override // X.C1BIP
    public void setEnableDrawChild(boolean z) {
        this.g = z;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.e = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1CRp] */
    public LayoutCheckFrameLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZJ() && C1275350jBS.LIZ("remove_layout_check_frame_layout_bg")) {
            setBackground(null);
        } else {
            setBackgroundResource(R.drawable.__res_0x7f08130b);
        }
        this.b = "LayoutCheckFrameLayout";
        this.f = new Choreographer.FrameCallback() { // from class: X.1CRp
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                LayoutCheckFrameLayout layoutCheckFrameLayout = this.a;
                if (layoutCheckFrameLayout.c && !layoutCheckFrameLayout.d) {
                    C2234671CRq.LIZ(layoutCheckFrameLayout);
                }
                LayoutCheckFrameLayout layoutCheckFrameLayout2 = this.a;
                layoutCheckFrameLayout2.c = layoutCheckFrameLayout2.isLayoutRequested();
                this.a.d = false;
                Choreographer.getInstance().postFrameCallback(this);
            }
        };
        this.g = true;
    }

    public static RenderNode com_ss_android_ugc_aweme_feed_ui_LayoutCheckFrameLayout_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren5(LayoutCheckFrameLayout layoutCheckFrameLayout) {
        Intrinsics.checkNotNull(layoutCheckFrameLayout, "null cannot be cast to non-null type android.view.ViewGroup");
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (layoutCheckFrameLayout.getParent() instanceof C1CS6)) {
            ViewParent parent = layoutCheckFrameLayout.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(layoutCheckFrameLayout)) {
                return super.updateDisplayListIfDirty();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return super.updateDisplayListIfDirty();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.h) {
            zOnInterceptTouchEvent = true;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.LayoutCheckFrameLayout", "com_ss_android_ugc_aweme_feed_ui_LayoutCheckFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.SafeRequestLayoutFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.LayoutCheckFrameLayout", "com_ss_android_ugc_aweme_feed_ui_LayoutCheckFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d = true;
    }

    @Override // X.C1BJU
    public final void LIZ(String str, boolean z) {
        C1240910iHu c1240910iHu = C1240910iHu.LIZIZ;
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFeedTouchIntercept curIntercept: ");
        sb.append(this.h);
        sb.append(", intercept: ");
        sb.append(z);
        sb.append(", reason: ");
        sb.append(str);
        c1240910iHu.i(str2, StringBuilderCache.release(sb));
        if (this.h == z) {
            return;
        }
        this.h = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1CRp] */
    public LayoutCheckFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZJ() && C1275350jBS.LIZ("remove_layout_check_frame_layout_bg")) {
            setBackground(null);
        } else {
            setBackgroundResource(R.drawable.__res_0x7f08130b);
        }
        this.b = "LayoutCheckFrameLayout";
        this.f = new Choreographer.FrameCallback() { // from class: X.1CRp
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                LayoutCheckFrameLayout layoutCheckFrameLayout = this.a;
                if (layoutCheckFrameLayout.c && !layoutCheckFrameLayout.d) {
                    C2234671CRq.LIZ(layoutCheckFrameLayout);
                }
                LayoutCheckFrameLayout layoutCheckFrameLayout2 = this.a;
                layoutCheckFrameLayout2.c = layoutCheckFrameLayout2.isLayoutRequested();
                this.a.d = false;
                Choreographer.getInstance().postFrameCallback(this);
            }
        };
        this.g = true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.g && super.drawChild(canvas, view, j)) {
            return true;
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.e) {
            this.e = false;
            if (Intrinsics.areEqual(Build.BRAND, "vivo")) {
                requestLayout();
            }
        }
    }
}
