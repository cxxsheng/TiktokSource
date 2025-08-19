package com.ss.android.ugc.aweme.feed.avatar_entrance.ui;

import X.C0XNL;
import X.RunnableC1671206Zn;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ui.FeedAvatarEntranceRootLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class FeedAvatarEntranceRootLayout extends FrameLayout {
    public final long a;
    public boolean b;
    public boolean c;
    public float d;
    public float e;
    public final int f;
    public final RunnableC1671206Zn g;
    public Function0<Unit> h;

    public final void setOnChildClickListener(Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.h = onClick;
    }

    public final void setLongPressing(boolean z) {
        getParent().requestDisallowInterceptTouchEvent(z);
        this.b = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.c) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.b) {
            zOnTouchEvent = true;
            if (motionEvent != null && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
                setLongPressing(false);
            }
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.avatar_entrance.ui.FeedAvatarEntranceRootLayout", "com_ss_android_ugc_aweme_feed_avatar_entrance_ui_FeedAvatarEntranceRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (motionEvent == null) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(null);
        } else {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        setLongPressing(false);
                        TimonTransmit.android_view_View_removeCallbacks(this, this.g);
                    } else if (Math.abs(motionEvent.getX() - this.d) > this.f || Math.abs(motionEvent.getY() - this.e) > this.f) {
                        setLongPressing(false);
                        this.c = true;
                        TimonTransmit.android_view_View_removeCallbacks(this, this.g);
                    }
                } else {
                    TimonTransmit.android_view_View_removeCallbacks(this, this.g);
                    if (this.b) {
                        setLongPressing(false);
                        zOnInterceptTouchEvent = true;
                    } else {
                        Function0<Unit> function0 = this.h;
                        if (function0 != null) {
                            function0.invoke();
                        }
                    }
                }
            } else {
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                setLongPressing(false);
                TimonTransmit.android_view_View_postDelayed(this, this.g, this.a);
            }
            zOnInterceptTouchEvent = this.b;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.avatar_entrance.ui.FeedAvatarEntranceRootLayout", "com_ss_android_ugc_aweme_feed_avatar_entrance_ui_FeedAvatarEntranceRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.06Zn] */
    public FeedAvatarEntranceRootLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = ViewConfiguration.getLongPressTimeout();
        this.d = -1.0f;
        this.e = -1.0f;
        this.f = ViewConfiguration.get(context).getScaledTouchSlop();
        this.g = new Runnable() { // from class: X.06Zn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setLongPressing(true);
                this.a.getParent().requestDisallowInterceptTouchEvent(true);
                if (Build.VERSION.SDK_INT >= 24) {
                    FeedAvatarEntranceRootLayout feedAvatarEntranceRootLayout = this.a;
                    feedAvatarEntranceRootLayout.performLongClick(feedAvatarEntranceRootLayout.d, feedAvatarEntranceRootLayout.e);
                } else {
                    this.a.performLongClick();
                }
            }
        };
    }
}
