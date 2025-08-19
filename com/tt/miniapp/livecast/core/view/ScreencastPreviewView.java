package com.tt.miniapp.livecast.core.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class ScreencastPreviewView extends FrameLayout {
    public float mInitialMotionX;
    public float mInitialMotionY;
    public float mLastMotionX;
    public float mLastMotionY;
    public Runnable mRunnableFps;
    public final MySurfaceView mSurfaceView;
    public final TextView mTextView;

    public final View getView() {
        return this;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_livecast_core_view_ScreencastPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static final class MySurfaceView extends SurfaceView implements SurfaceHolder.Callback {
        public AsyncContext _async_context;
        public final SurfaceHolder surfaceHolder;

        public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
            if (callback != null) {
                CallbackContextCarrier.captureAndSet(callback);
            }
            surfaceHolder.addCallback(callback);
        }

        public boolean com_tt_miniapp_livecast_core_view_ScreencastPreviewView$MySurfaceView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_tt_miniapp_livecast_core_view_ScreencastPreviewView$MySurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_tt_miniapp_livecast_core_view_ScreencastPreviewView$MySurfaceView_fork_by_transmit_surfaceCreated(surfaceHolder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public final SurfaceHolder getSurfaceHolder() {
            return this.surfaceHolder;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public MySurfaceView(Context context) {
            this(context, null);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        public void com_tt_miniapp_livecast_core_view_ScreencastPreviewView$MySurfaceView_fork_by_transmit_surfaceCreated(SurfaceHolder p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            BdpLogger.i("ScreencastMonitorView", "surfaceCreated");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            BdpLogger.i("ScreencastMonitorView", "surfaceDestroyed");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MySurfaceView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            Intrinsics.checkNotNullParameter(context, "context");
            SurfaceHolder holder = getHolder();
            Intrinsics.checkNotNullExpressionValue(holder, "holder");
            this.surfaceHolder = holder;
            android_view_SurfaceHolder_fork_by_transmit_addCallback(holder, this);
        }

        public static boolean com_tt_miniapp_livecast_core_view_ScreencastPreviewView$MySurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MySurfaceView mySurfaceView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(mySurfaceView.com_tt_miniapp_livecast_core_view_ScreencastPreviewView$MySurfaceView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, mySurfaceView);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.v.ScreencastPreviewView$MySurfaceView", "com_tt_miniapp_livecast_core_view_ScreencastPreviewView$MySurfaceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder p0, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            BdpLogger.i("ScreencastMonitorView", "surfaceChanged");
        }
    }

    public final SurfaceHolder getSurfaceHolder() {
        return this.mSurfaceView.getSurfaceHolder();
    }

    public final void stopMonitorFps() {
        Runnable runnable = this.mRunnableFps;
        if (runnable != null) {
            BdpPool.cancelRunnable(runnable);
            this.mRunnableFps = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScreencastPreviewView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final boolean processDown(MotionEvent motionEvent) {
        this.mLastMotionX = 0.0f;
        this.mLastMotionY = 0.0f;
        this.mInitialMotionX = motionEvent.getRawX();
        this.mInitialMotionY = motionEvent.getRawY();
        return true;
    }

    public final void updateFps(int i) {
        TextView textView = this.mTextView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FPS:");
        sb.append(i);
        textView.setText(StringBuilderCache.release(sb));
    }

    public boolean com_tt_miniapp_livecast_core_view_ScreencastPreviewView__onTouchEvent$___twin___(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3 && action != 4) {
                        return super.onTouchEvent(event);
                    }
                } else {
                    return processMove(event);
                }
            }
            return true;
        }
        return processDown(event);
    }

    private final boolean processMove(MotionEvent motionEvent) {
        View view;
        int left;
        int right;
        int top;
        int bottom;
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Object parent2 = getParent();
        if (parent2 != null) {
            view = (View) parent2;
        } else {
            view = null;
        }
        if (view != null) {
            left = view.getLeft();
            right = view.getRight();
            top = view.getTop();
            bottom = view.getBottom();
        } else {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        }
        float f = this.mLastMotionX;
        if (f == 0.0f) {
            f = this.mInitialMotionX;
        }
        float f2 = this.mLastMotionY;
        if (f2 == 0.0f) {
            f2 = this.mInitialMotionY;
        }
        float rawX = motionEvent.getRawX() - f;
        float rawY = motionEvent.getRawY() - f2;
        this.mLastMotionX = motionEvent.getRawX();
        this.mLastMotionY = motionEvent.getRawY();
        float x = getX() + rawX;
        float f3 = left;
        if (x < f3) {
            x = f3;
        }
        if (x > right - getMeasuredWidth()) {
            x = right - getMeasuredWidth();
        }
        float y = getY() + rawY;
        if (y < getMeasuredHeight() + top) {
            y = top + getMeasuredHeight();
        }
        if (y > bottom - getMeasuredHeight()) {
            y = bottom - getMeasuredHeight();
        }
        setX(x);
        setY(y);
        return true;
    }

    public final void startMonitorFps(final Function0<Integer> fn, final long j) {
        Intrinsics.checkNotNullParameter(fn, "fn");
        Runnable runnable = new Runnable() { // from class: com.tt.miniapp.livecast.core.view.ScreencastPreviewView.startMonitorFps.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ScreencastPreviewView.this.updateFps(fn.invoke().intValue());
                BdpPool.postMain(j, this);
            }
        };
        BdpPool.postMain(j, runnable);
        this.mRunnableFps = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreencastPreviewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        MySurfaceView mySurfaceView = new MySurfaceView(context, null);
        this.mSurfaceView = mySurfaceView;
        addView(mySurfaceView, new FrameLayout.LayoutParams(-1, -1));
        TextView textView = new TextView(context);
        this.mTextView = textView;
        textView.setTextSize(12.0f);
        textView.setTextColor(-65536);
        addView(textView, new FrameLayout.LayoutParams(-2, -2));
    }

    public static boolean com_tt_miniapp_livecast_core_view_ScreencastPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ScreencastPreviewView screencastPreviewView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(screencastPreviewView.com_tt_miniapp_livecast_core_view_ScreencastPreviewView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, screencastPreviewView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.liv7.co.v.ScreencastPreviewView", "com_tt_miniapp_livecast_core_view_ScreencastPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(300, 1073741824), View.MeasureSpec.makeMeasureSpec(MathKt__MathJVMKt.roundToInt(300 * ((UIUtils.getScreenHeight(getContext()) * 1.0d) / UIUtils.getScreenWidth(getContext()))), 1073741824));
    }
}
