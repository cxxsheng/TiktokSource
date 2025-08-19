package com.ss.android.ugc.aweme.frontier.ws.connect;

import X.C1A5E;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NetDetectManager implements TTNetDetectListener {
    public static final Companion Companion = new Companion();
    public final Handler handler;
    public final C1A5E httpClient;
    public final Queue<TTNetDetectListener> queue;

    public static final class Holder {
        public static final Holder INSTANCE = new Holder();
        public static final NetDetectManager holder = new NetDetectManager();

        public final NetDetectManager getHolder() {
            return holder;
        }
    }

    public static final class Companion {
        public final NetDetectManager getInstance() {
            return Holder.INSTANCE.getHolder();
        }
    }

    public NetDetectManager() {
        C1A5E c1a5eLIZIZ = C1A5E.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(c1a5eLIZIZ, "inst(...)");
        this.httpClient = c1a5eLIZIZ;
        this.queue = new LinkedList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NetDetectManager_<init>_handler");
        this.handler = transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.frontier.ws.connect.TTNetDetectListener
    public void onTTNetDetectResult(String jsonResult) {
        TTNetDetectListener tTNetDetectListenerPoll;
        Intrinsics.checkNotNullParameter(jsonResult, "jsonResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTTNetDetectResult: ");
        sb.append(jsonResult);
        IMLog.LIZIZ("NetDetectManager", StringBuilderCache.release(sb));
        synchronized (this.queue) {
            tTNetDetectListenerPoll = this.queue.poll();
        }
        TTNetDetectListener tTNetDetectListener = tTNetDetectListenerPoll;
        if (tTNetDetectListener != null) {
            IMLog.LIZIZ("NetDetectManager", "normal callback");
            tTNetDetectListener.onTTNetDetectResult(jsonResult);
        }
    }

    public final void tryStartNetDetect(String[] urls, int i, int i2, final TTNetDetectListener tTNetDetectListener) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryStartNetDetect: ");
        String string = Arrays.toString(urls);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        IMLog.LIZIZ("NetDetectManager", StringBuilderCache.release(sb));
        this.httpClient.getClass();
        C1A5E.LIZ();
        C1A5E.LIZJ.tryStartNetDetect(urls, i, i2);
        if (tTNetDetectListener != null) {
            this.queue.offer(tTNetDetectListener);
            this.handler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.frontier.ws.connect.NetDetectManager$tryStartNetDetect$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NetDetectManager netDetectManager = this.this$0;
                    Queue<TTNetDetectListener> queue = netDetectManager.queue;
                    TTNetDetectListener tTNetDetectListenerPoll = tTNetDetectListener;
                    synchronized (queue) {
                        if (Intrinsics.areEqual(tTNetDetectListenerPoll, netDetectManager.queue.peek())) {
                            tTNetDetectListenerPoll = netDetectManager.queue.poll();
                        } else if (netDetectManager.queue.contains(tTNetDetectListenerPoll)) {
                            netDetectManager.queue.remove(tTNetDetectListenerPoll);
                        } else {
                            tTNetDetectListenerPoll = null;
                        }
                    }
                    TTNetDetectListener tTNetDetectListener2 = tTNetDetectListenerPoll;
                    if (tTNetDetectListener2 != null) {
                        IMLog.LIZIZ("NetDetectManager", "abnormal callback");
                        tTNetDetectListener2.onTTNetDetectResult("");
                    }
                }
            }, i + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        }
    }
}
