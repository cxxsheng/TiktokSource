package com.bytedance.sysoptimizer.javahook;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.android.internal.policy.DecorView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.proxyinstance.ProxyInstance;
import defpackage.v2;

/* loaded from: classes52.dex */
public class ProxyDecorViewV2 extends DecorView {
    public static boolean sLog;

    public boolean com_bytedance_sysoptimizer_javahook_ProxyDecorViewV2__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.android.internal.policy.DecorView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_sysoptimizer_javahook_ProxyDecorViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (sLog) {
            ProxyInstance.getCallback().d("ProxyDecorViewV2", "finalize() called");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (sLog) {
            ProxyInstance.getCallback().e("ProxyDecorViewV2", "onAttachedToWindow() called", new Throwable());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (sLog) {
            ProxyInstance.getCallback().d("ProxyDecorViewV2", "onDetachedFromWindow() called");
        }
    }

    public ProxyDecorViewV2(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDraw() called with: canvas = [");
            sb.append(canvas);
            sb.append("]");
            callback.d("ProxyDecorViewV2", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewAdded() called with: child = [");
            sb.append(view);
            sb.append("]");
            callback.d("ProxyDecorViewV2", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewRemoved() called with: child = [");
            sb.append(view);
            sb.append("]");
            callback.d("ProxyDecorViewV2", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onWindowVisibilityChanged() called with: visibility = [");
            sb.append(i);
            sb.append("]");
            callback.d("ProxyDecorViewV2", StringBuilderCache.release(sb));
        }
    }

    public ProxyDecorViewV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public static boolean com_bytedance_sysoptimizer_javahook_ProxyDecorViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ProxyDecorViewV2 proxyDecorViewV2, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(proxyDecorViewV2.com_bytedance_sysoptimizer_javahook_ProxyDecorViewV2__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, proxyDecorViewV2);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.javahook.ProxyDecorViewV2", "com_bytedance_sysoptimizer_javahook_ProxyDecorViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMeasure() called with: widthMeasureSpec = [");
            sb.append(i);
            sb.append("], heightMeasureSpec = [");
            sb.append(i2);
            sb.append("]");
            callback.d("ProxyDecorViewV2", StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVisibilityChanged() called with: changedView = [");
            sb.append(view);
            sb.append("], visibility = [");
            sb.append(i);
            sb.append("]");
            callback.d("ProxyDecorViewV2", StringBuilderCache.release(sb));
        }
    }

    public ProxyDecorViewV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ProxyDecorViewV2(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (sLog) {
            ProxyInstance.ICallback callback = ProxyInstance.getCallback();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLayout() called with: changed = [");
            sb.append(z);
            sb.append("], left = [");
            sb.append(i);
            sb.append("], top = [");
            sb.append(i2);
            sb.append("], right = [");
            sb.append(i3);
            sb.append("], bottom = [");
            sb.append(i4);
            sb.append("]");
            callback.d("ProxyDecorViewV2", StringBuilderCache.release(sb));
        }
    }
}
