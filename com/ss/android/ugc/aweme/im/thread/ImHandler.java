package com.ss.android.ugc.aweme.im.thread;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.TraceLogParams;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ImHandler implements IImHandler {
    public final Handler handler;
    public boolean isMainHandler;
    public WeakReference<IHandle> mRef;
    public IHandle mRef2;
    public String name;

    public final Handler getHandler() {
        return this.handler;
    }

    public final WeakReference<IHandle> getMRef() {
        return this.mRef;
    }

    public final IHandle getMRef2() {
        return this.mRef2;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isMainHandler() {
        return this.isMainHandler;
    }

    public final void setMRef(WeakReference<IHandle> weakReference) {
        this.mRef = weakReference;
    }

    public final void setMRef2(IHandle iHandle) {
        this.mRef2 = iHandle;
    }

    public final void setMainHandler(boolean z) {
        this.isMainHandler = z;
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public boolean hasMessages(int i) {
        return QmiHandler.hasMessages2(this.handler, i);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void removeCallbacksAndMessages(Object obj) {
        QmiHandler.removeCallbacksAndMessages2(this.handler, obj);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void removeMessages(int i) {
        QmiHandler.removeMessages2(this.handler, i);
    }

    public final void sendEmptyMessage(int i) {
        this.handler.sendEmptyMessage(i);
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public Message obtainMessage(int i) {
        Message messageObtainMessage = this.handler.obtainMessage(i);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        return messageObtainMessage;
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void removeCallbacks(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        QmiHandler.removeCallbacks2(this.handler, runnable);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void sendMessage(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.handler.sendMessage(msg);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void sendMessageAtFront(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        AsyncStackHandler.sendMessageAtFrontOfQueue(this.handler, msg);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImHandler(Looper looper) {
        this(looper, null, false);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public boolean post(final Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        TraceLogParams.LIZLLL.getClass();
        final TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        return this.handler.post(new Runnable() { // from class: X.14bB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TraceLogParams.LIZLLL.getClass();
                TraceLogParams.Companion.LIZ().set(traceLogParams);
                r.run();
            }
        });
    }

    public final void sendEmptyMessageDelayed(int i, long j) {
        this.handler.sendEmptyMessageDelayed(i, j);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImHandler(Looper looper, IHandle iHandle) {
        this(looper, iHandle, true);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void removeMessages(int i, Object obj) {
        QmiHandler.removeMessages2(this.handler, i, obj);
    }

    public final boolean sendMessageAtTime(Message msg, long j) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return this.handler.sendMessageAtTime(msg, j);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void sendMessageDelayed(Message msg, long j) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.handler.sendMessageDelayed(msg, j);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void postDelayed(final Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TraceLogParams.LIZLLL.getClass();
        final TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        this.handler.postDelayed(new Runnable() { // from class: X.14bC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TraceLogParams.LIZLLL.getClass();
                TraceLogParams.Companion.LIZ().set(traceLogParams);
                runnable.run();
            }
        }, j);
    }

    public ImHandler(final Looper looper, IHandle iHandle, final boolean z) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.name = "";
        if (z) {
            this.mRef = new WeakReference<>(iHandle);
        } else {
            this.mRef2 = iHandle;
        }
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.14Tw
            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final void dispatchMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    try {
                        super.dispatchMessage(msg);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.thr2.ImHandler$1", "com_ss_android_ugc_aweme_im_thread_ImHandler$1_fork_by_async_dispatchMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                IHandle mRef2;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (z) {
                        WeakReference<IHandle> mRef = this.getMRef();
                        if (mRef != null) {
                            mRef2 = mRef.get();
                        }
                    }
                    mRef2 = this.getMRef2();
                    if (mRef2 != null) {
                        mRef2.handleMsg(msg);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }

            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final boolean sendMessageAtTime(Message msg, long j) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                return super.sendMessageAtTime(msg, j);
            }

            {
                new HashMap();
            }
        };
        QmiHandler.setName2(transmitHandler, "ImHandler_<init>");
        this.handler = transmitHandler;
        this.isMainHandler = Intrinsics.areEqual(looper, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }
}
