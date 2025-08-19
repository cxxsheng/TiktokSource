package com.tt.miniapp.card;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.business.ui.CanvasRenderEngineType;
import com.tt.miniapp.card.MiniAppCardClient;
import com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer;
import com.tt.miniapp.component.nativeview.canvas.Canvas;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS133S0201000_49;
import kotlin.jvm.internal.ALambdaS191S0101000_49;
import kotlin.jvm.internal.ALambdaS21S0202000_49;
import kotlin.jvm.internal.ALambdaS23S0102000_49;
import kotlin.jvm.internal.ALambdaS322S0300000_49;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.ALambdaS85S0100100_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class MiniAppCardClient implements IBdpCard {
    public static final Companion Companion = new Companion();
    public static final String TAG = "MiniAppCardClient";
    public final BdpAppContext appContext;
    public Long firstPaintTime;
    public IpcBaseCallback<Bundle> listener;
    public Long mCanvasId;
    public final int mCardId;
    public int mCastFps;
    public final AtomicInteger mCastState;
    public Surface mCastSurface;
    public int mHeight;
    public final AtomicInteger mState;
    public int mWidth;
    public volatile View mockView;
    public volatile boolean needResumeCast;
    public final MiniAppCardClient$setupResultListener$1 setupResultListener;
    public Long successTime;
    public MiniAppCardSurfaceHolder surfaceHolder = new MiniAppCardSurfaceHolder(null);
    public final Lazy canvasRenderer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 407));

    public interface RemoveResultListener {
        void onFailed();

        void onSuccess();
    }

    public interface SetupResultListener {
        void onFailed(Exception exc);

        void onSuccess(long j);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public Long getCanvasId() {
        return this.mCanvasId;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public int getCardHeight() {
        return this.mHeight;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public int getCardId() {
        return this.mCardId;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public int getCardWidth() {
        return this.mWidth;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public View getCardView() {
        return IBdpCard.DefaultImpls.getCardView(this);
    }

    public final AbsCanvasRenderer getCanvasRenderer() {
        return (AbsCanvasRenderer) this.canvasRenderer$delegate.getValue();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void resumeCast() {
        this.mCastState.set(2);
        innerResumeCast();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void close() {
        if (this.mState.get() == 4) {
            return;
        }
        this.mState.set(4);
        logInfo("close");
        stopCast();
        removeView(null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void hide() {
        if (this.mState.get() == 4) {
            return;
        }
        this.mState.set(3);
        logInfo("hide");
        getCanvasRenderer().pause();
    }

    public final void innerResumeCast() {
        Surface surface;
        if (this.mCastState.get() != 3 && (surface = this.mCastSurface) != null) {
            BdpPool.runOnMain(new ALambdaS574S0200000_49(this, surface, 30));
        }
    }

    public final boolean isResume() {
        if (this.mState.get() == 2 || this.mState.get() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void pauseCast() {
        this.mCastState.set(3);
        BdpPool.runOnMain(new ALambdaS880S0100000_49(this, 286));
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void show() {
        if (this.mState.get() == 4) {
            return;
        }
        this.mState.set(2);
        logInfo("show");
        getCanvasRenderer().resume();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void stopCast() {
        this.mCastSurface = null;
        this.mCastState.set(4);
        BdpPool.runOnMain(new ALambdaS880S0100000_49(this, 287));
    }

    public final void onSurfaceDestroyed(Surface surface) {
        BdpPool.runOnMain(new ALambdaS574S0200000_49(this, surface, 31));
    }

    public final void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        View view = this.mockView;
        if (view != null) {
            BdpPool.runOnMain(new ALambdaS322S0300000_49(this, view, event, 6));
        }
    }

    public final void removeView(final RemoveResultListener removeResultListener) {
        View view = this.mockView;
        if (view != null) {
            logInfo("removeView");
            getCanvasRenderer().setFirstFrameListener(view, null);
            getCanvasRenderer().removeView(view, new AbsCanvasRenderer.RemoveResultListener() { // from class: com.tt.miniapp.card.MiniAppCardClient$removeView$1$1
                @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.RemoveResultListener
                public void onFailed() {
                    MiniAppCardClient.RemoveResultListener removeResultListener2 = removeResultListener;
                    if (removeResultListener2 != null) {
                        removeResultListener2.onFailed();
                    }
                }

                @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.RemoveResultListener
                public void onSuccess() {
                    MiniAppCardClient.RemoveResultListener removeResultListener2 = removeResultListener;
                    if (removeResultListener2 != null) {
                        removeResultListener2.onSuccess();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void updateCastConfig(int i) {
        if (i != -1 && this.mCastFps != i) {
            BdpPool.runOnMain(new ALambdaS191S0101000_49(this, i, 12));
        }
    }

    public final void logInfo(String str) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Card[id:");
        sb.append(this.mCardId);
        sb.append(",canvasId:");
        sb.append(this.mCanvasId);
        sb.append("] ");
        sb.append(str);
        BdpLogger.i(str2, StringBuilderCache.release(sb));
    }

    public final synchronized void createCanvasView(final SetupResultListener setupResultListener) {
        if (this.mockView != null) {
            return;
        }
        logInfo("createCanvasView start");
        Object systemService = this.appContext.getApplicationContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        this.mockView = getCanvasRenderer().addViewWithSurfaceHolder(this.surfaceHolder, this.mWidth, this.mHeight, displayMetrics.density, new Canvas.AddViewResultListener() { // from class: com.tt.miniapp.card.MiniAppCardClient.createCanvasView.1
            @Override // com.tt.miniapp.component.nativeview.canvas.Canvas.AddViewResultListener
            public void onFailed(Exception reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                MiniAppCardClient miniAppCardClient = MiniAppCardClient.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createCanvasView onFailed ");
                sb.append(reason.getMessage());
                miniAppCardClient.logInfo(StringBuilderCache.release(sb));
                SetupResultListener setupResultListener2 = setupResultListener;
                if (setupResultListener2 != null) {
                    setupResultListener2.onFailed(reason);
                }
            }

            @Override // com.tt.miniapp.component.nativeview.canvas.Canvas.AddViewResultListener
            public void onSuccess(long j) {
                MiniAppCardClient miniAppCardClient = MiniAppCardClient.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createCanvasView onSuccess ");
                sb.append(j);
                miniAppCardClient.logInfo(StringBuilderCache.release(sb));
                MiniAppCardClient.this.successTime = Long.valueOf(System.currentTimeMillis());
                SetupResultListener setupResultListener2 = setupResultListener;
                if (setupResultListener2 != null) {
                    setupResultListener2.onSuccess(j);
                }
                MiniAppCardClient.this.getCanvasRenderer().resume();
                if (MiniAppCardClient.this.needResumeCast) {
                    MiniAppCardClient.this.needResumeCast = false;
                    MiniAppCardClient.this.innerResumeCast();
                }
            }
        });
        View view = this.mockView;
        if (view != null) {
            getCanvasRenderer().setFirstFrameListener(view, new AbsCanvasRenderer.FirstFrameListener() { // from class: com.tt.miniapp.card.MiniAppCardClient$createCanvasView$2$1
                @Override // com.tt.miniapp.component.nativeview.canvas.AbsCanvasRenderer.FirstFrameListener
                public void firstPaintCallback() {
                    MiniAppCardClient miniAppCardClient = this.this$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("firstPaintCallback successTime = ");
                    sb.append(this.this$0.successTime);
                    miniAppCardClient.logInfo(StringBuilderCache.release(sb));
                    MiniAppCardClient miniAppCardClient2 = this.this$0;
                    Long l = miniAppCardClient2.successTime;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (miniAppCardClient2.firstPaintTime == null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            miniAppCardClient2.firstPaintTime = Long.valueOf(jCurrentTimeMillis);
                            long j = jCurrentTimeMillis - jLongValue;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("firstPaintCallback dur = ");
                            sb2.append(j);
                            miniAppCardClient2.logInfo(StringBuilderCache.release(sb2));
                            BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS85S0100100_35(miniAppCardClient2, j, 1));
                        }
                    }
                }
            });
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void startCast(Surface surface, int i) {
        if (surface != null && surface.isValid()) {
            this.mCastSurface = surface;
            this.mCastState.set(1);
            BdpPool.runOnMain(new ALambdaS133S0201000_49(this, surface, i, 8));
        }
        if (i != -1 && this.mCastFps != i) {
            BdpPool.runOnMain(new ALambdaS191S0101000_49(this, i, 11));
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard
    public void updateSize(int i, int i2) {
        this.mWidth = i;
        this.mHeight = i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSize width=");
        sb.append(i);
        sb.append(", height=");
        sb.append(i2);
        logInfo(StringBuilderCache.release(sb));
        BdpPool.runOnMain(new ALambdaS23S0102000_49(this, i, i2, 1));
        if (getCanvasRenderer().engineType() == CanvasRenderEngineType.KRYPTON) {
            BdpPool.postMain(100L, new ALambdaS880S0100000_49(this, 288));
        }
    }

    public final void onSurfaceChanged(Surface surface, int i, int i2) {
        BdpPool.runOnMain(new ALambdaS21S0202000_49(this, surface, i, i2, 2));
    }

    public final void onSurfaceCreate(Surface surface, int i, int i2) {
        if (surface != null) {
            BdpPool.runOnMain(new ALambdaS21S0202000_49(this, surface, i, i2, 3));
        }
    }

    /* loaded from: classes4.dex */
    public static final class Companion {
        public final MiniAppCardClient createMiniAppCard(int i, BdpAppContext appContext, int i2, int i3, IpcBaseCallback<Bundle> ipcBaseCallback) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            return new MiniAppCardClient(i, appContext, i2, i3, ipcBaseCallback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.card.MiniAppCardClient$SetupResultListener, com.tt.miniapp.card.MiniAppCardClient$setupResultListener$1] */
    public MiniAppCardClient(int i, BdpAppContext bdpAppContext, int i2, int i3, IpcBaseCallback<Bundle> ipcBaseCallback) {
        this.mCardId = i;
        this.appContext = bdpAppContext;
        this.mWidth = i2;
        this.mHeight = i3;
        this.listener = ipcBaseCallback;
        ?? r0 = new SetupResultListener() { // from class: com.tt.miniapp.card.MiniAppCardClient$setupResultListener$1
            @Override // com.tt.miniapp.card.MiniAppCardClient.SetupResultListener
            public void onFailed(Exception reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                IpcBaseCallback<Bundle> ipcBaseCallback2 = this.this$0.listener;
                if (ipcBaseCallback2 != null) {
                    ipcBaseCallback2.onResponse(103, reason.getMessage(), null);
                }
            }

            @Override // com.tt.miniapp.card.MiniAppCardClient.SetupResultListener
            public void onSuccess(long j) {
                IpcBaseCallback<Bundle> ipcBaseCallback2 = this.this$0.listener;
                if (ipcBaseCallback2 != null) {
                    Bundle bundle = new Bundle();
                    this.this$0.mCanvasId = Long.valueOf(j);
                    bundle.putLong("canvasId", j);
                    ipcBaseCallback2.onResponse(100, null, bundle);
                }
            }
        };
        this.setupResultListener = r0;
        createCanvasView(r0);
        this.mState = new AtomicInteger(1);
        this.mCastState = new AtomicInteger(0);
        this.mCastFps = -1;
    }
}
