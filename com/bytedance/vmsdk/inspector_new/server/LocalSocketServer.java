package com.bytedance.vmsdk.inspector_new.server;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.inspector_new.ChromeDiscoveryHandler;
import com.bytedance.vmsdk.inspector_new.InspectorClientNew;
import com.bytedance.vmsdk.inspector_new.server.http.HandlerRegistry;
import com.bytedance.vmsdk.inspector_new.server.http.LightHttpServer;
import com.bytedance.vmsdk.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes40.dex */
public class LocalSocketServer {
    public LightHttpServer mLightHttpServer;
    public LocalServerSocket mServerSocket;
    public final AtomicInteger mThreadId = new AtomicInteger();
    public final HandlerRegistry mHandlerRegistry = new HandlerRegistry();
    public final ChromeDiscoveryHandler mChromeDiscoveryHandler = new ChromeDiscoveryHandler();

    private LightHttpServer createServer() {
        this.mChromeDiscoveryHandler.register(this.mHandlerRegistry);
        return new LightHttpServer(this.mHandlerRegistry);
    }

    public void start() {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.18SZ
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$start$0();
            }
        }));
    }

    public void onRelease() throws IOException {
        LocalServerSocket localServerSocket = this.mServerSocket;
        if (localServerSocket != null) {
            try {
                localServerSocket.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ser4.loc41", "orel", "java/io/IOException", ProfileManager.VERSION);
            }
        }
    }

    public class WorkerThread extends TransmitThread {
        public CallbackRunnable _d_p;
        public final LocalSocket mSocket;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_bytedance_vmsdk_inspector_new_server_LocalSocketServer$WorkerThread_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void com_bytedance_vmsdk_inspector_new_server_LocalSocketServer$WorkerThread_fork_by_async_run() {
            try {
                LocalSocketServer.this.mLightHttpServer.serve(new SocketLike(this.mSocket, new LeakyBufferedInputStream(this.mSocket.getInputStream(), 1024)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ser4.loc79", "com_bytedance_vmsdk_inspector_new_server_LocalSocketServer$WorkerThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public WorkerThread(LocalSocket localSocket) {
            this.mSocket = localSocket;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("JsEngine_");
            sb.append(ThreadUtils.getProcessName());
            sb.append("_devtools_remote");
            this.mServerSocket = new LocalServerSocket(StringBuilderCache.release(sb));
            this.mLightHttpServer = createServer();
            while (!Thread.interrupted()) {
                WorkerThread workerThread = new WorkerThread(this.mServerSocket.accept());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LocalSocketServer_WorkerThread_");
                sb2.append(this.mThreadId.incrementAndGet());
                ThreadMethodProxy.setName(workerThread, StringBuilderCache.release(sb2));
                workerThread.setDaemon(true);
                ThreadMethodProxy.start(workerThread);
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ser4.loc41", "lam134", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public void addInspectorClient(InspectorClientNew inspectorClientNew) {
        this.mChromeDiscoveryHandler.addInspectorClient(inspectorClientNew);
        this.mHandlerRegistry.register(inspectorClientNew.getExactPathMatcher(), inspectorClientNew.getWebSocketHandler());
    }

    public void removeInspect(InspectorClientNew inspectorClientNew) {
        this.mChromeDiscoveryHandler.removeInspectorClient(inspectorClientNew);
        this.mHandlerRegistry.unregister(inspectorClientNew.getExactPathMatcher(), inspectorClientNew.getWebSocketHandler());
    }
}
