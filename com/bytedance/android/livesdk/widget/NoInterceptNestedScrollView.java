package com.bytedance.android.livesdk.widget;

import O.O;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NoInterceptNestedScrollView extends NestedScrollView {
    public OverScroller a;
    public Method b;

    public NoInterceptNestedScrollView() {
        throw null;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.noi", "com_bytedance_android_livesdk_widget_NoInterceptNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getActionMasked() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                if (this.a == null) {
                    Field declaredField = NestedScrollView.class.getDeclaredField("mScroller");
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                    }
                    OverScroller overScroller = null;
                    if (declaredField == null) {
                        obj = null;
                    } else {
                        obj = declaredField.get(this);
                    }
                    if (obj instanceof OverScroller) {
                        overScroller = (OverScroller) obj;
                    }
                    this.a = overScroller;
                }
                if (this.b == null) {
                    Method declaredMethod = NestedScrollView.class.getDeclaredMethod("abortAnimatedScroll", new Class[0]);
                    this.b = declaredMethod;
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                    }
                }
                OverScroller overScroller2 = this.a;
                if (overScroller2 == null || !overScroller2.isFinished()) {
                    ALogger.i("NoInterceptNestedScrollView", "setParentScrollerFinish set mScroller finish");
                    Method method = this.b;
                    if (method != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[0]);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.w.noi", "separ4scr7fin1", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("NoInterceptNestedScrollView", O.C("setParentScrollerFinish error, ", th.getMessage()));
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                SafetyGuard.ensureNotReachHere("NoInterceptNestedScrollView ".concat(message));
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.noi", "com_bytedance_android_livesdk_widget_NoInterceptNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoInterceptNestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
