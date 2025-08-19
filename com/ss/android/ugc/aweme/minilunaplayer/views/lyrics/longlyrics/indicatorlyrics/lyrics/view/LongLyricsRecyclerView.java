package com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view;

import X.C0XNL;
import X.C2255808lt;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.lyrics.view.LongLyricsRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class LongLyricsRecyclerView extends RecyclerView {
    public final C2255808lt a;
    public boolean b;
    public volatile boolean c;
    public final Lazy d;
    public float e;
    public boolean f;

    public final boolean getDisableTouchEvent() {
        return this.f;
    }

    private final int getMMoveDetectDistance() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final void setDisableTouchEvent(boolean z) {
        this.f = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.lon6.indicatorlyrics.lyr1.v.LongLyricsRecyclerView", "com_ss_android_ugc_aweme_minilunaplayer_views_lyrics_longlyrics_indicatorlyrics_lyrics_view_LongLyricsRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.f) {
            return false;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        int action = ev.getAction();
        if (action == 0) {
            this.e = ev.getY();
        } else if (action == 2) {
            if (Math.abs(ev.getY() - this.e) <= getMMoveDetectDistance()) {
                return false;
            }
            this.c = true;
            if (!this.b) {
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.08lr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a.onReceiveFirstMoveEvent();
                    }
                });
                this.b = true;
                return zDispatchTouchEvent;
            }
        } else {
            if (action == 1) {
                this.c = false;
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.08ls
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.a.onReceiveUpEvent();
                    }
                });
                this.b = false;
                return zDispatchTouchEvent;
            }
            if (action == 3) {
                this.c = false;
                this.b = false;
                return zDispatchTouchEvent;
            }
        }
        return zDispatchTouchEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongLyricsRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C2255808lt();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(757));
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08lq
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    if (this.a.getWidth() != 0 && this.a.getHeight() != 0) {
                        ViewTreeObserver viewTreeObserver2 = this.a.getViewTreeObserver();
                        if (viewTreeObserver2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        LongLyricsRecyclerView longLyricsRecyclerView = this.a;
                        longLyricsRecyclerView.a.y70(Integer.valueOf(longLyricsRecyclerView.getWidth()), Integer.valueOf(this.a.getHeight()));
                    }
                }
            });
        }
    }
}
