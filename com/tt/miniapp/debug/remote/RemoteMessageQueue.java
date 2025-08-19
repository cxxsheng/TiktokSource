package com.tt.miniapp.debug.remote;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.WebSocket;

/* loaded from: classes43.dex */
public final class RemoteMessageQueue {
    public final String TAG;
    public boolean isEnableSend;
    public final Looper looper;
    public final Handler mHandler;
    public final LinkedList<String> mMessageQueue;
    public Function1<? super String, Boolean> mRemoteSender;

    public final Looper getLooper() {
        return this.looper;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void enable() {
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteMessageQueue.enable.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RemoteMessageQueue remoteMessageQueue = RemoteMessageQueue.this;
                if (remoteMessageQueue.isEnableSend) {
                    return;
                }
                BdpLogger.i(remoteMessageQueue.getTAG(), "enable");
                RemoteMessageQueue remoteMessageQueue2 = RemoteMessageQueue.this;
                remoteMessageQueue2.isEnableSend = true;
                remoteMessageQueue2.executeSendMessage();
            }
        });
    }

    public final void release() {
        AsyncStackHandler.postAtFrontOfQueue(this.mHandler, new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteMessageQueue.release.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RemoteMessageQueue remoteMessageQueue = RemoteMessageQueue.this;
                remoteMessageQueue.isEnableSend = false;
                remoteMessageQueue.mMessageQueue.clear();
                RemoteMessageQueue.this.mRemoteSender = null;
            }
        });
    }

    public final void disable() {
        if (Intrinsics.areEqual(Looper.myLooper(), this.looper)) {
            this.isEnableSend = false;
        } else {
            this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteMessageQueue.disable.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RemoteMessageQueue.this.isEnableSend = false;
                }
            });
        }
    }

    public final void executeSendMessage() {
        Boolean boolInvoke;
        if (this.mRemoteSender == null || !this.isEnableSend) {
            return;
        }
        while (!this.mMessageQueue.isEmpty() && this.mRemoteSender != null && this.isEnableSend) {
            String strPoll = this.mMessageQueue.poll();
            if (strPoll != null) {
                Function1<? super String, Boolean> function1 = this.mRemoteSender;
                if (function1 != null) {
                    boolInvoke = function1.invoke(strPoll);
                } else {
                    boolInvoke = null;
                }
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send msg ");
                sb.append(strPoll);
                sb.append(" result: ");
                sb.append(boolInvoke);
                BdpLogger.i(str, StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(boolInvoke, Boolean.FALSE)) {
                    this.mMessageQueue.offer(strPoll);
                    return;
                }
            }
        }
    }

    public final class WebSocketMessageSender implements Function1<String, Boolean> {
        public final /* synthetic */ RemoteMessageQueue this$0;
        public final WebSocket webSocket;

        @Override // kotlin.jvm.functions.Function1
        public Boolean invoke(String p1) {
            Intrinsics.checkNotNullParameter(p1, "p1");
            return Boolean.valueOf(this.webSocket.send(p1));
        }

        public WebSocketMessageSender(RemoteMessageQueue remoteMessageQueue, WebSocket webSocket) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            this.this$0 = remoteMessageQueue;
            this.webSocket = webSocket;
        }
    }

    public final void send(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteMessageQueue.send.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RemoteMessageQueue.this.mMessageQueue.offer(text);
                RemoteMessageQueue.this.executeSendMessage();
            }
        });
    }

    public final void sendAtFront(final String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteMessageQueue.sendAtFront.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RemoteMessageQueue.this.mMessageQueue.offerFirst(text);
                RemoteMessageQueue.this.executeSendMessage();
            }
        });
    }

    public final void setSender(final Function1<? super String, Boolean> sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteMessageQueue.setSender.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RemoteMessageQueue remoteMessageQueue = RemoteMessageQueue.this;
                remoteMessageQueue.mRemoteSender = sender;
                remoteMessageQueue.executeSendMessage();
            }
        });
    }

    public final void setSocket(final WebSocket webSocket) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        this.mHandler.post(new Runnable() { // from class: com.tt.miniapp.debug.remote.RemoteMessageQueue.setSocket.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RemoteMessageQueue remoteMessageQueue = RemoteMessageQueue.this;
                remoteMessageQueue.mRemoteSender = new WebSocketMessageSender(remoteMessageQueue, webSocket);
                RemoteMessageQueue.this.executeSendMessage();
            }
        });
    }

    public RemoteMessageQueue(String TAG, Looper looper) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        Intrinsics.checkNotNullParameter(looper, "looper");
        this.TAG = TAG;
        this.looper = looper;
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "RemoteMessageQueue_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mMessageQueue = new LinkedList<>();
    }
}
