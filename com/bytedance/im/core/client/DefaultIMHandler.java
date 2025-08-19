package com.bytedance.im.core.client;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.TraceLogParams;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DefaultIMHandler implements IImHandler {
    public final Handler handler;
    public boolean isMainHandler;

    public final Handler getHandler() {
        return this.handler;
    }

    public final boolean isMainHandler() {
        return this.isMainHandler;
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
        this.handler.sendMessage(msg);
    }

    public DefaultIMHandler(Looper looper) {
        Intrinsics.checkNotNullParameter(looper, "looper");
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "DefaultIMHandler_<init>_handler");
        this.handler = transmitHandler;
        this.isMainHandler = Intrinsics.areEqual(looper, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public boolean post(final Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        TraceLogParams.LIZLLL.getClass();
        final TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        return this.handler.post(new Runnable() { // from class: com.bytedance.im.core.client.DefaultIMHandler.post.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TraceLogParams.LIZLLL.getClass();
                TraceLogParams.Companion.LIZ().set(traceLogParams);
                r.run();
            }
        });
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void sendMessageDelayed(Message message, long j) {
        if (message != null) {
            this.handler.sendMessageDelayed(message, j);
        }
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void removeMessages(int i, Object obj) {
        QmiHandler.removeMessages2(this.handler, i, obj);
    }

    @Override // com.bytedance.im.core.utils.IImHandler
    public void postDelayed(final Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TraceLogParams.LIZLLL.getClass();
        final TraceLogParams traceLogParams = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
        this.handler.postDelayed(new Runnable() { // from class: com.bytedance.im.core.client.DefaultIMHandler.postDelayed.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TraceLogParams.LIZLLL.getClass();
                TraceLogParams.Companion.LIZ().set(traceLogParams);
                runnable.run();
            }
        }, j);
    }
}
