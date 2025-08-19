package com.bytedance.android.ui.base.widget.viewflipper;

import X.C0DVA;
import X.C0DVB;
import X.C0DVC;
import X.C0XNL;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECViewFlipper extends RecyclerView {
    public final Handler countDownHandler;
    public int currentPosInternal;
    public Function0<Unit> endCallback;
    public ECViewFlipperAdapter flipperAdapter;
    public long interval;
    public boolean isInfinity;
    public boolean isRunning;
    public boolean needKeepLastView;
    public C0DVC positionChangeListener;
    public C0DVA runnable;
    public int scrollSpeed;

    public boolean com_bytedance_android_ui_base_widget_viewflipper_ECViewFlipper__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ui_base_widget_viewflipper_ECViewFlipper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter<?> adapter) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
    }

    public final class SmoothLinearLayoutManager extends LinearLayoutManager {
        public final LinearSmoothScroller smoothScroller;
        public final /* synthetic */ ECViewFlipper this$0;

        public final LinearSmoothScroller getSmoothScroller() {
            return this.smoothScroller;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmoothLinearLayoutManager(final ECViewFlipper eCViewFlipper, final Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = eCViewFlipper;
            this.smoothScroller = new LinearSmoothScroller(context) { // from class: X.0Dni
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                    return (1000 - eCViewFlipper.getScrollSpeed()) / displayMetrics.densityDpi;
                }
            };
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            this.smoothScroller.setTargetPosition(i);
            startSmoothScroll(this.smoothScroller);
        }
    }

    public final Function0<Unit> getEndCallback() {
        return this.endCallback;
    }

    public final long getInterval() {
        return this.interval;
    }

    public final boolean getNeedKeepLastView() {
        return this.needKeepLastView;
    }

    public final C0DVC getPositionChangeListener() {
        return this.positionChangeListener;
    }

    public final int getScrollSpeed() {
        return this.scrollSpeed;
    }

    public final boolean isInfinity() {
        return this.isInfinity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopFlipping();
    }

    public static abstract class ECViewFlipperAdapter extends RecyclerView.Adapter<ECViewFlipperHolder> {
        public static final C0DVB Companion = new Object() { // from class: X.0DVB
        };
        public ECViewFlipper viewFlipper;

        private final void bindFooterHolder(ECViewFlipperHolder eCViewFlipperHolder) {
        }

        public abstract int getFlipperItemCount();

        public final int getFlipperItemViewType(int i) {
            return 1;
        }

        public abstract void onBindViewFlipperHolder(ECViewFlipperHolder eCViewFlipperHolder, int i);

        public abstract ECViewFlipperHolder onCreateViewFlipperHolder(ViewGroup viewGroup, int i);

        public final ECViewFlipper getViewFlipper() {
            ECViewFlipper eCViewFlipper = this.viewFlipper;
            if (eCViewFlipper != null) {
                return eCViewFlipper;
            }
            Intrinsics.throwUninitializedPropertyAccessException("viewFlipper");
            return null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (getViewFlipper().isInfinity()) {
                return UserPublishActiveness.INVALID_VALUE;
            }
            if (getViewFlipper().getNeedKeepLastView()) {
                return getFlipperItemCount();
            }
            return getFlipperItemCount() + 1;
        }

        public final void setViewFlipper(ECViewFlipper eCViewFlipper) {
            Intrinsics.checkNotNullParameter(eCViewFlipper, "<set-?>");
            this.viewFlipper = eCViewFlipper;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            if (!getViewFlipper().getNeedKeepLastView() && i == getFlipperItemCount()) {
                return 100000;
            }
            return getFlipperItemViewType(i);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ECViewFlipperHolder holder, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            int flipperItemCount = getFlipperItemCount();
            if (flipperItemCount == 0) {
                return;
            }
            if (!getViewFlipper().getNeedKeepLastView() && i == flipperItemCount) {
                bindFooterHolder(holder);
            } else {
                onBindViewFlipperHolder(holder, i % flipperItemCount);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ECViewFlipperHolder onCreateViewHolder(ViewGroup parent, int i) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -1);
            if (i == 100000) {
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                EmptyFlipperHolder emptyFlipperHolder = new EmptyFlipperHolder(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(emptyFlipperHolder.itemView, layoutParams);
                return emptyFlipperHolder;
            }
            ECViewFlipperHolder eCViewFlipperHolderOnCreateViewFlipperHolder = onCreateViewFlipperHolder(parent, i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCViewFlipperHolderOnCreateViewFlipperHolder.itemView, layoutParams);
            return eCViewFlipperHolderOnCreateViewFlipperHolder;
        }
    }

    public final void stopFlipping() {
        QmiHandler.removeCallbacks2(this.countDownHandler, this.runnable);
        this.isRunning = false;
    }

    public final void startFlipping() {
        ECViewFlipperAdapter eCViewFlipperAdapter = this.flipperAdapter;
        if (eCViewFlipperAdapter == null || eCViewFlipperAdapter.getFlipperItemCount() <= 1 || this.isRunning) {
            return;
        }
        this.isRunning = true;
        this.countDownHandler.postDelayed(this.runnable, this.interval);
    }

    public final int getCurrentPos() {
        Integer numValueOf;
        int iIntValue;
        ECViewFlipperAdapter eCViewFlipperAdapter = this.flipperAdapter;
        if (eCViewFlipperAdapter != null) {
            numValueOf = Integer.valueOf(eCViewFlipperAdapter.getFlipperItemCount());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return -1;
        }
        if (this.isInfinity) {
            int i = this.currentPosInternal;
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 1;
            }
            return i % iIntValue;
        }
        if (this.needKeepLastView) {
            int i2 = this.currentPosInternal;
            if (numValueOf != null && i2 == numValueOf.intValue()) {
                return -1;
            }
        }
        return this.currentPosInternal;
    }

    public final void setEndCallback(Function0<Unit> function0) {
        this.endCallback = function0;
    }

    public final void setInterval(long j) {
        this.interval = j;
    }

    public final void setPositionChangeListener(C0DVC c0dvc) {
        this.positionChangeListener = c0dvc;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        setCurrentPosInternal(i);
        super.scrollToPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollToPosition(int i) {
        setCurrentPosInternal(i);
        super.smoothScrollToPosition(i);
    }

    public static class ECViewFlipperHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ECViewFlipperHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
        }
    }

    public static final class EmptyFlipperHolder extends ECViewFlipperHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyFlipperHolder(Context context) {
            super(new View(context));
            Intrinsics.checkNotNullParameter(context, "context");
        }
    }

    public final void setCurrentPosInternal(int i) {
        C0DVC c0dvc;
        int i2 = this.currentPosInternal;
        this.currentPosInternal = i;
        if (i != i2 && (c0dvc = this.positionChangeListener) != null) {
            c0dvc.LIZ();
        }
    }

    public final void setInfinity(boolean z) {
        if (!this.isRunning && this.currentPosInternal <= getCurrentPos()) {
            this.isInfinity = z;
        }
    }

    public final void setNeedKeepLastView(boolean z) {
        if (!this.isRunning && this.currentPosInternal <= getCurrentPos()) {
            this.needKeepLastView = z;
        }
    }

    public final void setScrollSpeed(int i) {
        this.scrollSpeed = Math.max(0, Math.min(i, 1000));
    }

    public final void setViewFlipperAdapter(ECViewFlipperAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.flipperAdapter = adapter;
        adapter.setViewFlipper(this);
        super.setAdapter(adapter);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECViewFlipper(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECViewFlipper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_android_ui_base_widget_viewflipper_ECViewFlipper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ECViewFlipper eCViewFlipper, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(eCViewFlipper.com_bytedance_android_ui_base_widget_viewflipper_ECViewFlipper__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, eCViewFlipper);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.ba.w.viewflipper.ECViewFlipper", "com_bytedance_android_ui_base_widget_viewflipper_ECViewFlipper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0DVA] */
    public ECViewFlipper(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.interval = 2000L;
        this.scrollSpeed = CameraPositionSearchWaitTime.DEFAULT;
        this.needKeepLastView = true;
        this.isInfinity = true;
        this.runnable = new Runnable() { // from class: X.0DVA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int flipperItemCount;
                Function0<Unit> endCallback;
                ECViewFlipper eCViewFlipper = this.a;
                if (eCViewFlipper.isRunning) {
                    ECViewFlipper.ECViewFlipperAdapter eCViewFlipperAdapter = eCViewFlipper.flipperAdapter;
                    if (eCViewFlipperAdapter != null) {
                        flipperItemCount = eCViewFlipperAdapter.getFlipperItemCount();
                    } else {
                        flipperItemCount = 0;
                    }
                    if (!this.a.isInfinity()) {
                        ECViewFlipper eCViewFlipper2 = this.a;
                        if (eCViewFlipper2.currentPosInternal >= flipperItemCount - 1 && (eCViewFlipper2.getNeedKeepLastView() || this.a.currentPosInternal >= flipperItemCount)) {
                            this.a.isRunning = false;
                            return;
                        }
                    }
                    ECViewFlipper eCViewFlipper3 = this.a;
                    eCViewFlipper3.setCurrentPosInternal(eCViewFlipper3.currentPosInternal + 1);
                    eCViewFlipper3.smoothScrollToPosition(this.a.currentPosInternal);
                    ECViewFlipper eCViewFlipper4 = this.a;
                    if (eCViewFlipper4.currentPosInternal == flipperItemCount - 1 && (endCallback = eCViewFlipper4.getEndCallback()) != null) {
                        endCallback.invoke();
                    }
                    ECViewFlipper eCViewFlipper5 = this.a;
                    eCViewFlipper5.countDownHandler.postDelayed(this, eCViewFlipper5.getInterval());
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECViewFlipper_<init>_countDownHandler");
        this.countDownHandler = transmitHandler;
        setEnabled(false);
        super.setLayoutManager(new SmoothLinearLayoutManager(this, context));
    }
}
