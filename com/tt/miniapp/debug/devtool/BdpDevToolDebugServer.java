package com.tt.miniapp.debug.devtool;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.os.Process;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.debug.devtool.handler.DefaultRequestHandler;
import com.tt.miniapp.debug.devtool.handler.DevToolHttpHandler;
import com.tt.miniapp.debug.devtool.handler.DevToolWebSocketHandler;
import com.tt.miniapp.debug.devtool.handler.UiAutoTestHttpHandler;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.BindException;
import java.net.SocketException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BdpDevToolDebugServer extends TransmitThread {
    public static final List<BdpDebugRequestHandler> mDevToolHandlers;
    public static final DevToolWebSocketHandler mDevToolWebSocketHandler;
    public static final UiAutoTestHttpHandler mUiAutoTestHandler;
    public static final AtomicBoolean started;
    public static final Map<String, TechType> techTypes;
    public CallbackRunnable _d_p;
    public static final BdpDevToolDebugServer INSTANCE = new BdpDevToolDebugServer();
    public static final AtomicInteger mThreadId = new AtomicInteger();

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            com_tt_miniapp_debug_devtool_BdpDevToolDebugServer_fork_by_async_run();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void startServer() {
        if (started.getAndSet(true)) {
            return;
        }
        ThreadMethodProxy.start(this);
    }

    public static final class WorkThread extends TransmitThread {
        public CallbackRunnable _d_p;
        public final LocalSocket socket;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_tt_miniapp_debug_devtool_BdpDevToolDebugServer$WorkThread_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void com_tt_miniapp_debug_devtool_BdpDevToolDebugServer$WorkThread_fork_by_async_run() throws java.lang.Throwable {
            /*
                r7 = this;
                r6 = 0
                android.net.LocalSocket r0 = r7.socket     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L57
                java.io.InputStream r1 = r0.getInputStream()     // Catch: java.lang.Exception -> L1f java.lang.Throwable -> L57
                android.net.LocalSocket r0 = r7.socket     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L49
                java.io.OutputStream r6 = r0.getOutputStream()     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L49
                r7.looper(r1, r6)     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L49
                if (r1 == 0) goto L15
                com.bytedance.bdp.bdpbase.util.IOUtils.close(r1)
            L15:
                if (r6 == 0) goto L46
                com.bytedance.bdp.bdpbase.util.IOUtils.close(r6)
                return
            L1b:
                r4 = move-exception
                r5 = r6
                r6 = r1
                goto L21
            L1f:
                r4 = move-exception
                r5 = r6
            L21:
                java.lang.String r3 = "c.tt.m.deb.dev3.bdp123"
                java.lang.String r2 = "com_tt_miniapp_debug_devtool_BdpDevToolDebugServer$WorkThread_fork_by_async_run"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L47
                java.lang.String r3 = "BdpDevToolDebugServer"
                r0 = 2
                java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L47
                java.lang.String r1 = "workThread"
                r0 = 0
                r2[r0] = r1     // Catch: java.lang.Throwable -> L47
                r0 = 1
                r2[r0] = r4     // Catch: java.lang.Throwable -> L47
                com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r2)     // Catch: java.lang.Throwable -> L47
                if (r6 == 0) goto L41
                com.bytedance.bdp.bdpbase.util.IOUtils.close(r6)
            L41:
                if (r5 == 0) goto L46
                com.bytedance.bdp.bdpbase.util.IOUtils.close(r5)
            L46:
                return
            L47:
                r0 = move-exception
                goto L4c
            L49:
                r0 = move-exception
                r5 = r6
                r6 = r1
            L4c:
                if (r6 == 0) goto L51
                com.bytedance.bdp.bdpbase.util.IOUtils.close(r6)
            L51:
                if (r5 == 0) goto L58
                com.bytedance.bdp.bdpbase.util.IOUtils.close(r5)
                throw r0
            L57:
                r0 = move-exception
            L58:
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.debug.devtool.BdpDevToolDebugServer.WorkThread.com_tt_miniapp_debug_devtool_BdpDevToolDebugServer$WorkThread_fork_by_async_run():void");
        }

        public WorkThread(LocalSocket socket) {
            Intrinsics.checkNotNullParameter(socket, "socket");
            this.socket = socket;
        }

        private final void looper(InputStream inputStream, OutputStream outputStream) throws IOException {
            BdpDebugHttpRequest request;
            Object next;
            BdpDebugRequestHandler bdpDebugRequestHandler;
            BdpDebugHttpReader bdpDebugHttpReader = new BdpDebugHttpReader(inputStream);
            BdpDebugHttpWriter bdpDebugHttpWriter = new BdpDebugHttpWriter(outputStream);
            do {
                request = bdpDebugHttpReader.readRequest();
                if (request == null) {
                    BdpLogger.i("BdpDevToolDebugServer", "request is null");
                    return;
                }
                BdpLogger.i("BdpDevToolDebugServer", request);
                Iterator<T> it = BdpDevToolDebugServer.mDevToolHandlers.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((BdpDebugRequestHandler) next).accept(request)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                bdpDebugRequestHandler = (BdpDebugRequestHandler) next;
                if (bdpDebugRequestHandler == null) {
                    BdpLogger.i("BdpDevToolDebugServer", "handler is null");
                    return;
                }
            } while (bdpDebugRequestHandler.handle(request, bdpDebugHttpReader, bdpDebugHttpWriter));
            BdpLogger.i("BdpDevToolDebugServer", "not keep-live");
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        techTypes = linkedHashMap;
        DevToolWebSocketHandler devToolWebSocketHandler = new DevToolWebSocketHandler(linkedHashMap);
        mDevToolWebSocketHandler = devToolWebSocketHandler;
        UiAutoTestHttpHandler uiAutoTestHttpHandler = new UiAutoTestHttpHandler(linkedHashMap);
        mUiAutoTestHandler = uiAutoTestHttpHandler;
        mDevToolHandlers = CollectionsKt__CollectionsKt.listOf((Object[]) new BdpDebugRequestHandler[]{uiAutoTestHttpHandler, new DevToolHttpHandler(linkedHashMap), devToolWebSocketHandler, new DefaultRequestHandler()});
        started = new AtomicBoolean(false);
    }

    private final LocalServerSocket bindToLocalSocket() throws InterruptedException, BindException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("miniapp_debug_devtools_remote_");
        sb.append(Process.myPid());
        String strRelease = StringBuilderCache.release(sb);
        BindException bindException = null;
        int i = 2;
        while (true) {
            try {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Trying to bind to @");
                    sb2.append(strRelease);
                    BdpLogger.d("BdpDevToolDebugServer", StringBuilderCache.release(sb2));
                }
                return new LocalServerSocket(strRelease);
            } catch (BindException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.dev3.bdp25", "bitlocsoc", "java/net/BindException", ProfileManager.VERSION);
                BdpLogger.w("BdpDevToolDebugServer", "Binding error, sleep 1000 ms...", e);
                if (bindException == null) {
                    bindException = e;
                }
                Thread.sleep(1000L);
                int i2 = i - 1;
                if (i > 0) {
                    i = i2;
                } else {
                    Intrinsics.checkNotNull(bindException);
                    throw bindException;
                }
            }
        }
    }

    public void com_tt_miniapp_debug_devtool_BdpDevToolDebugServer_fork_by_async_run() throws InterruptedException, IOException {
        LocalServerSocket localServerSocketBindToLocalSocket = bindToLocalSocket();
        BdpLogger.i("BdpDevToolDebugServer", "Listening on");
        while (!Thread.interrupted()) {
            try {
                LocalSocket socket = localServerSocketBindToLocalSocket.accept();
                Intrinsics.checkNotNullExpressionValue(socket, "socket");
                WorkThread workThread = new WorkThread(socket);
                ThreadMethodProxy.setName(workThread, "BdpDevToolDebugServer-" + mThreadId.incrementAndGet());
                workThread.setDaemon(true);
                ThreadMethodProxy.start(workThread);
            } catch (InterruptedIOException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.deb.dev3.bdp25", "com_tt_miniapp_debug_devtool_BdpDevToolDebugServer_fork_by_async_run", "java/io/InterruptedIOException", ProfileManager.VERSION);
            } catch (SocketException e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.deb.dev3.bdp25", "com_tt_miniapp_debug_devtool_BdpDevToolDebugServer_fork_by_async_run", "java/net/SocketException", ProfileManager.VERSION);
                if (Thread.interrupted()) {
                    break;
                } else {
                    BdpLogger.w("BdpDevToolDebugServer", "I/O error", e2);
                }
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.deb.dev3.bdp25", "com_tt_miniapp_debug_devtool_BdpDevToolDebugServer_fork_by_async_run", "java/io/IOException", ProfileManager.VERSION);
                BdpLogger.w("BdpDevToolDebugServer", "I/O error", e3);
            }
        }
        BdpLogger.i("BdpDevToolDebugServer", "Server shutdown");
    }

    public final void addTechType(String name, TechType techType) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(techType, "techType");
        techTypes.put(name, techType);
    }

    public final void sendToRemoteDevTool(String uniqueId, String str, String str2) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpDevToolDebugServer", "sendToRemoteDevTool", str, str2);
        }
        mDevToolWebSocketHandler.sendToRemoteDevTool(uniqueId, str, str2);
    }
}
