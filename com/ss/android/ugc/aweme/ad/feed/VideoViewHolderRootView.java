package com.ss.android.ugc.aweme.ad.feed;

import X.C0XNL;
import X.C1CS6;
import X.C1CSD;
import X.C21314118Mm;
import X.InterfaceC285470B0s;
import android.content.Context;
import android.graphics.RenderNode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.views.BDLongClickContainerRelativeView;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoViewHolderRootView extends FrameLayout {
    public static InterfaceC285470B0s j;
    public BDLongClickContainerRelativeView a;
    public boolean b;
    public LongPressLayout c;
    public Function1<? super MotionEvent, Unit> d;
    public Function1<? super MotionEvent, Unit> e;
    public View.OnTouchListener f;
    public View.OnTouchListener g;
    public View.OnTouchListener h;
    public boolean i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoViewHolderRootView(Context context) {
        this(context, null, 6);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoViewHolderRootView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public RenderNode updateDisplayListIfDirty() {
        return com_ss_android_ugc_aweme_ad_feed_VideoViewHolderRootView_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren2(this);
    }

    public final boolean getEnableDrawChild() {
        return this.i;
    }

    public final boolean getLongClickMode() {
        return this.b;
    }

    public final BDLongClickContainerRelativeView getLongClickRelativeView() {
        return this.a;
    }

    public final LongPressLayout getLongClickView() {
        return this.c;
    }

    public final View.OnTouchListener getLongPressFastSpeedListener() {
        return this.f;
    }

    public final View.OnTouchListener getLongPressPlayControlModalListener() {
        return this.h;
    }

    public final View.OnTouchListener getLpp2FastSpeedListener() {
        return this.g;
    }

    public final Function1<MotionEvent, Unit> getSingleClickListener() {
        return this.d;
    }

    public final Function1<MotionEvent, Unit> getSingleDownListener() {
        return this.e;
    }

    public final void setEnableDrawChild(boolean z) {
        this.i = z;
    }

    public final void setLongClickRelativeView(BDLongClickContainerRelativeView bDLongClickContainerRelativeView) {
        this.a = bDLongClickContainerRelativeView;
    }

    public final void setLongClickView(LongPressLayout longPressLayout) {
        this.c = longPressLayout;
    }

    public final void setLongPressFastSpeedListener(View.OnTouchListener onTouchListener) {
        this.f = onTouchListener;
    }

    public final void setLongPressPlayControlModalListener(View.OnTouchListener onTouchListener) {
        this.h = onTouchListener;
    }

    public final void setLpp2FastSpeedListener(View.OnTouchListener onTouchListener) {
        this.g = onTouchListener;
    }

    public final void setSingleClickListener(Function1<? super MotionEvent, Unit> function1) {
        this.d = function1;
    }

    public final void setSingleDownListener(Function1<? super MotionEvent, Unit> function1) {
        this.e = function1;
    }

    @JvmStatic
    public static final void setHookDrawChild(InterfaceC285470B0s hookDrawChild) {
        Intrinsics.checkNotNullParameter(hookDrawChild, "hookDrawChild");
        j = hookDrawChild;
    }

    public static RenderNode com_ss_android_ugc_aweme_ad_feed_VideoViewHolderRootView_com_ss_android_ugc_aweme_lancet_ViewPagerLancet_updateDisplayListIfDirtyChildren2(VideoViewHolderRootView videoViewHolderRootView) {
        Intrinsics.checkNotNull(videoViewHolderRootView, "null cannot be cast to non-null type android.view.ViewGroup");
        if (C21314118Mm.LIZIZ && !C21314118Mm.LIZLLL && (videoViewHolderRootView.getParent() instanceof C1CS6)) {
            ViewParent parent = videoViewHolderRootView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.viewopt.ISyncFrameOptViewPager");
            C1CSD viewPagerSyncStrategy = ((C1CS6) parent).getViewPagerSyncStrategy();
            if (viewPagerSyncStrategy.LJ(videoViewHolderRootView)) {
                return super.updateDisplayListIfDirty();
            }
            return (RenderNode) viewPagerSyncStrategy.LJIILIIL();
        }
        return super.updateDisplayListIfDirty();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.VideoViewHolderRootView", "com_ss_android_ugc_aweme_ad_feed_VideoViewHolderRootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLongClickMode(boolean z) {
        if (this.c == null) {
            this.c = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p23);
        }
        LongPressLayout longPressLayout = this.c;
        if (longPressLayout != null) {
            longPressLayout.setEnabled(!z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" setEnableLongClick set value ");
        sb.append(!z);
        Logger.d("long_click_top_x_long_press", StringBuilderCache.release(sb));
        LongPressLayout longPressLayout2 = this.c;
        if (longPressLayout2 != null) {
            longPressLayout2.setEnableLongClick(!z);
        }
        this.b = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Function1<? super MotionEvent, Unit> function1;
        Function1<? super MotionEvent, Unit> function12;
        Intrinsics.checkNotNullParameter(ev, "ev");
        BDLongClickContainerRelativeView bDLongClickContainerRelativeView = this.a;
        if (bDLongClickContainerRelativeView != null) {
            bDLongClickContainerRelativeView.dispatchTouchEvent(ev);
        }
        View.OnTouchListener onTouchListener = this.g;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, ev);
        }
        if (this.b) {
            if (ev.getAction() == 0) {
                setLongClickMode(false);
                LongPressLayout longPressLayout = this.c;
                if (longPressLayout != null) {
                    longPressLayout.setEnabled(true);
                }
                LongPressLayout longPressLayout2 = this.c;
                if (longPressLayout2 != null) {
                    longPressLayout2.setEnableLongClick(true);
                }
            }
            ALog.i("LongPressSpeed", "dispatchEvent by longClickMode");
            return true;
        }
        View.OnTouchListener onTouchListener2 = this.h;
        if (onTouchListener2 != null && onTouchListener2.onTouch(this, ev)) {
            return true;
        }
        View.OnTouchListener onTouchListener3 = this.f;
        if (onTouchListener3 != null && onTouchListener3.onTouch(this, ev)) {
            return true;
        }
        if (ev.getAction() == 0 && (function12 = this.e) != null) {
            function12.invoke(ev);
        }
        if (ev.getAction() == 1 && (function1 = this.d) != null) {
            function1.invoke(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoViewHolderRootView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.c = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p23);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean drawChild(android.graphics.Canvas r3, android.view.View r4, long r5) {
        /*
            r2 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0B0s r0 = com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView.j
            r1 = 0
            if (r0 == 0) goto L1d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.LIZ(r2, r4, r5)
            if (r0 == 0) goto L1d
            r2.i = r1
        L1a:
            boolean r0 = r2.i
            return r0
        L1d:
            boolean r0 = X.C290140BIr.LIZ(r4)
            if (r0 == 0) goto L2a
            boolean r0 = super.drawChild(r3, r4, r5)
            if (r0 == 0) goto L2a
            r1 = 1
        L2a:
            r2.i = r1
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView.drawChild(android.graphics.Canvas, android.view.View, long):boolean");
    }
}
