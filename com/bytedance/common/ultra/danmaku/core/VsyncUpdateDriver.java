package com.bytedance.common.ultra.danmaku.core;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.ultra.danmaku.core.IUpdateDriver;
import com.bytedance.common.ultra.danmaku.core.VsyncUpdateDriver;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class VsyncUpdateDriver implements IUpdateDriver, Choreographer.FrameCallback {
    public static final int $stable = 8;
    public final Runnable cancelIdleRunnable;
    public final Handler handler;
    public volatile boolean isIdle;
    public boolean isOpen;
    public final List<IUpdateDriver.Listener> observers;

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver
    public boolean isIdle() {
        return this.isIdle;
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver
    public boolean isOpen() {
        return this.isOpen;
    }

    public VsyncUpdateDriver() {
        this(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver
    public void release() {
        toggle(false);
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
    }

    public final void start() {
        Choreographer.getInstance().removeFrameCallback(this);
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver
    public void cancelIdle() {
        if (isIdle()) {
            setIdle(false);
            IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
            if (logger != null) {
                IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_driver", "cancelIdle", true, null, 8, null);
            }
            if (Intrinsics.areEqual(Looper.myLooper(), this.handler.getLooper())) {
                if (isOpen()) {
                    Iterator<T> it = this.observers.iterator();
                    while (it.hasNext()) {
                        ((IUpdateDriver.Listener) it.next()).onUpdate(System.nanoTime());
                    }
                    start();
                    return;
                }
                return;
            }
            this.handler.post(new Runnable() { // from class: com.bytedance.common.ultra.danmaku.core.VsyncUpdateDriver$cancelIdle$$inlined$runInDriverThread$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.this$0.isOpen()) {
                        Iterator<T> it2 = this.this$0.observers.iterator();
                        while (it2.hasNext()) {
                            ((IUpdateDriver.Listener) it2.next()).onUpdate(System.nanoTime());
                        }
                        this.this$0.start();
                    }
                }
            });
        }
    }

    public void setOpen(boolean z) {
        this.isOpen = z;
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver
    public void addListener(final IUpdateDriver.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.handler.post(new Runnable() { // from class: X.0XCV
            @Override // java.lang.Runnable
            public final void run() {
                VsyncUpdateDriver.addListener$lambda$9(this.a, listener);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void notify(Function1<? super IUpdateDriver.Listener, Unit> function1) {
        Iterator<T> it = this.observers.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    private final void runInDriverThread(final Function0<Unit> function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), this.handler.getLooper())) {
            function0.invoke();
        } else {
            this.handler.post(new Runnable() { // from class: com.bytedance.common.ultra.danmaku.core.VsyncUpdateDriver.runInDriverThread.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        }
    }

    public VsyncUpdateDriver(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.observers = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "VsyncUpdateDriver_<init>_handler");
        this.handler = transmitHandler;
        this.cancelIdleRunnable = new Runnable() { // from class: com.bytedance.common.ultra.danmaku.core.VsyncUpdateDriver$special$$inlined$Runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IDanmakuALog infoALog;
                DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
                if (danmakuLogInstanceHolder.getLevel() <= 4 && (infoALog = danmakuLogInstanceHolder.getInfoALog()) != null) {
                    IDanmakuALog.DefaultImpls.log$default(infoALog, "danmaku_driver", "cancelIdle:Timeout", null, 4, null);
                }
                this.this$0.setIdle(false);
                if (this.this$0.isOpen()) {
                    this.this$0.start();
                }
            }
        };
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (isOpen()) {
            if (!isIdle()) {
                Choreographer.getInstance().postFrameCallback(this);
                Iterator<T> it = this.observers.iterator();
                while (it.hasNext()) {
                    ((IUpdateDriver.Listener) it.next()).onUpdate(j);
                }
                return;
            }
            return;
        }
        Iterator<T> it2 = this.observers.iterator();
        while (it2.hasNext()) {
            ((IUpdateDriver.Listener) it2.next()).onStop();
        }
    }

    public void setIdle(boolean z) {
        this.isIdle = z;
        if (z) {
            Iterator<T> it = this.observers.iterator();
            while (it.hasNext()) {
                ((IUpdateDriver.Listener) it.next()).onIdle();
            }
        } else {
            Iterator<T> it2 = this.observers.iterator();
            while (it2.hasNext()) {
                ((IUpdateDriver.Listener) it2.next()).onResume();
            }
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver
    public void toggle(boolean z) {
        if (z != isOpen()) {
            setOpen(z);
            if (z) {
                this.handler.post(new Runnable() { // from class: X.0XCW
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.start();
                    }
                });
                Iterator<T> it = this.observers.iterator();
                while (it.hasNext()) {
                    ((IUpdateDriver.Listener) it.next()).onStart();
                }
            }
            setIdle(false);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.core.IUpdateDriver
    public void idle(long j) {
        IDanmakuALog infoALog;
        if (j > 0) {
            DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
            if (danmakuLogInstanceHolder.getLevel() <= 4 && (infoALog = danmakuLogInstanceHolder.getInfoALog()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("idle:");
                sb.append(this);
                sb.append(",timeout=");
                sb.append(j);
                IDanmakuALog.DefaultImpls.log$default(infoALog, "danmaku_driver", StringBuilderCache.release(sb), null, 4, null);
            }
            setIdle(true);
            QmiHandler.removeCallbacks2(this.handler, this.cancelIdleRunnable);
            if (j <= 9223372036854775804L) {
                this.handler.postDelayed(this.cancelIdleRunnable, j);
            }
        }
    }

    public static final void addListener$lambda$9(VsyncUpdateDriver vsyncUpdateDriver, IUpdateDriver.Listener listener) {
        vsyncUpdateDriver.observers.add(listener);
    }
}
