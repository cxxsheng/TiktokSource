package com.taobao.accs.net;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.strategy.IConnStrategy;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.AuthorBox;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URL;
import java.net.URLEncoder;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.android.spdy.RequestPriority;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdyDataProvider;
import org.android.spdy.SpdyRequest;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.Spdycb;
import org.android.spdy.SuperviseConnectInfo;
import org.android.spdy.SuperviseData;

/* loaded from: classes3.dex */
public class u extends com.taobao.accs.net.a implements SessionCb, Spdycb {
    public long A;
    public int B;
    public boolean C;
    public boolean D;
    public j E;
    public String F;
    public ScheduledFuture<?> n;
    public String o;
    public int p;
    public String q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList<Message> f14191t;
    public a u;
    public boolean v;
    public String w;
    public SpdyAgent x;
    public SpdySession y;
    public final Object z;

    @Override // org.android.spdy.SessionCb
    public byte[] getSSLMeta(SpdySession spdySession) {
        return null;
    }

    @Override // com.taobao.accs.net.a
    public boolean h() {
        return false;
    }

    @Override // org.android.spdy.SessionCb
    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        return -1;
    }

    @Override // com.taobao.accs.net.a
    public void a(Context context) {
        if (this.g) {
            return;
        }
        super.a(context);
        GlobalAppRuntimeInfo.setBackground(false);
        this.g = true;
        ALog.i(c(), "init awcn success!", new Object[0]);
    }

    private void s() {
        this.k = null;
        l();
        this.D = true;
    }

    @Override // com.taobao.accs.net.a
    public void b() {
        this.C = false;
        this.f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void q() {
        if (this.c == 1) {
            return;
        }
        this.A = System.currentTimeMillis();
        i.a(this.d).a();
    }

    @Override // com.taobao.accs.net.a
    public String c() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SilenceConn_");
        sb.append(this.f14190m);
        return StringBuilderCache.release(sb);
    }

    @Override // com.taobao.accs.net.a
    public void d() {
        super.d();
        this.v = false;
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new w(this));
        ALog.e(c(), "shut down", new Object[0]);
    }

    @Override // com.taobao.accs.net.a
    public String g() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(this.i.getChannelHost());
        return StringBuilderCache.release(sb);
    }

    public void l() {
        ALog.e(c(), " force close!", new Object[0]);
        try {
            this.y.closeSession();
        } catch (Exception unused) {
        }
        c(3);
    }

    public String m() {
        String channelHost = this.i.getChannelHost();
        ALog.i(c(), "getChannelHost", "host", channelHost);
        if (channelHost == null) {
            return "";
        }
        return channelHost;
    }

    private int o() {
        int channelPubKey = this.i.getChannelPubKey();
        if (channelPubKey > 0) {
            ALog.i(c(), "getPublicKeyType use custom pub key", "pubKey", Integer.valueOf(channelPubKey));
            return channelPubKey;
        }
        return 4;
    }

    private void r() {
        try {
            SpdyAgent.enableDebug = ALog.isPrintLog;
            this.x = SpdyAgent.getInstance(this.d, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
            if (!SpdyAgent.checkLoadSucc()) {
                ALog.e(c(), "initClient", new Object[0]);
                this.x = null;
            }
        } catch (Throwable th) {
            ALog.e(c(), "initClient", th, new Object[0]);
        }
    }

    private void p() {
        if (this.y == null) {
            c(3);
            return;
        }
        try {
            String strG = UtilityImpl.g(this.d);
            String strEncode = URLEncoder.encode(strG);
            String strA = UtilityImpl.a(i(), this.i.getAppSecret(), strG);
            String strA2 = a(this.w);
            ALog.e(c(), AuthorBox.TYPE, "url", strA2);
            if (!a(strEncode, i(), strA)) {
                ALog.e(c(), "auth param error!", new Object[0]);
                s();
            } else {
                SpdyRequest spdyRequest = new SpdyRequest(new URL(strA2), "GET", RequestPriority.DEFAULT_PRIORITY, 80000, 40000);
                spdyRequest.setDomain(m());
                this.y.submitRequest(spdyRequest, new SpdyDataProvider((byte[]) null), m(), this);
            }
        } catch (Throwable th) {
            ALog.e(c(), "auth exception ", th, new Object[0]);
            s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        SessionInfo sessionInfo;
        String ip;
        u uVar = this;
        int i = uVar.s;
        if (i != 2 && i != 1) {
            if (uVar.E == null) {
                uVar.E = new j();
            }
            List<IConnStrategy> listA = uVar.E.a(uVar.m());
            int port = 443;
            if (listA != null && listA.size() > 0) {
                for (IConnStrategy iConnStrategy : listA) {
                    if (iConnStrategy != null) {
                        ALog.i(uVar.c(), "connect", "ip", iConnStrategy.getIp(), "port", Integer.valueOf(iConnStrategy.getPort()));
                    }
                }
                if (uVar.D) {
                    uVar.E.b();
                    uVar.D = false;
                }
                IConnStrategy iConnStrategyA = uVar.E.a();
                if (iConnStrategyA == null) {
                    ip = uVar.m();
                } else {
                    ip = iConnStrategyA.getIp();
                }
                uVar.o = ip;
                if (iConnStrategyA != null) {
                    port = iConnStrategyA.getPort();
                }
                uVar.p = port;
            } else {
                uVar.o = uVar.m();
                if (System.currentTimeMillis() % 2 == 0) {
                    port = 80;
                }
                uVar.p = port;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(uVar.o);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(uVar.p);
            sb.append("/accs/");
            uVar.w = StringBuilderCache.release(sb);
            ALog.e(uVar.c(), "connect", "URL", uVar.w);
            uVar.F = String.valueOf(System.currentTimeMillis());
            if (uVar.x != null) {
                try {
                    uVar.q = UtilityImpl.a();
                    uVar.r = UtilityImpl.b();
                    uVar.A = System.currentTimeMillis();
                    uVar.c(2);
                    synchronized (uVar.z) {
                        try {
                            if (!TextUtils.isEmpty(uVar.q) && uVar.r >= 0 && uVar.C) {
                                ALog.e(uVar.c(), "connect", "proxy", uVar.q, "port", Integer.valueOf(uVar.r));
                                String str = uVar.o;
                                int i2 = uVar.p;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(uVar.m());
                                sb2.append("_");
                                sb2.append(uVar.b);
                                sessionInfo = new SessionInfo(str, i2, StringBuilderCache.release(sb2), uVar.q, uVar.r, uVar.F, uVar, 4226);
                            } else {
                                ALog.e(uVar.c(), "connect normal", new Object[0]);
                                String str2 = uVar.o;
                                int i3 = uVar.p;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(uVar.m());
                                sb3.append("_");
                                sb3.append(uVar.b);
                                String strRelease = StringBuilderCache.release(sb3);
                                String str3 = uVar.F;
                                uVar = uVar;
                                sessionInfo = new SessionInfo(str2, i3, strRelease, null, 0, str3, uVar, 4226);
                            }
                            sessionInfo.setPubKeySeqNum(uVar.o());
                            sessionInfo.setConnectionTimeoutMs(40000);
                            uVar.y = uVar.x.createSession(sessionInfo);
                            uVar.z.wait();
                        } catch (InterruptedException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        } catch (Exception e2) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            uVar.C = false;
                        }
                    }
                } catch (Exception e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
        }
    }

    public class a extends TransmitThread {
        public CallbackRunnable _d_p;
        public int a;
        public long b;
        public final String d;

        @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_taobao_accs_net_u$a_fork_by_async_run();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x005c A[Catch: all -> 0x0462, TryCatch #1 {, blocks: (B:7:0x0028, B:9:0x0034, B:10:0x0046, B:12:0x005c, B:13:0x0068, B:135:0x03cc, B:136:0x03cf), top: B:178:0x0028, inners: #5 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void com_taobao_accs_net_u$a_fork_by_async_run() {
            /*
                Method dump skipped, instructions count: 1131
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.net.u.a.com_taobao_accs_net_u$a_fork_by_async_run():void");
        }

        private void a(boolean z) throws InterruptedException {
            if (u.this.s != 1) {
                ALog.d(u.this.c(), "tryConnect", "force", Boolean.valueOf(z));
                if (!UtilityImpl.f(u.this.d)) {
                    ALog.e(this.d, "Network not available", new Object[0]);
                    return;
                }
                if (z) {
                    this.a = 0;
                }
                ALog.i(this.d, "tryConnect", "force", Boolean.valueOf(z), "failTimes", Integer.valueOf(this.a));
                if (u.this.s == 1 || this.a < 4) {
                    if (u.this.s != 1) {
                        if (u.this.c == 1 && this.a == 0) {
                            ALog.i(this.d, "tryConnect in app, no sleep", new Object[0]);
                        } else {
                            ALog.i(this.d, "tryConnect, need sleep", new Object[0]);
                            try {
                                Thread.sleep(5000L);
                            } catch (InterruptedException e) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                        u.this.n();
                        if (u.this.s != 1) {
                            this.a++;
                            ALog.e(this.d, "try connect fail, ready for reconnect", new Object[0]);
                            a(false);
                            return;
                        }
                        this.b = System.currentTimeMillis();
                        return;
                    }
                    return;
                }
                u.this.C = true;
                ALog.e(this.d, "tryConnect fail", "maxTimes", 4);
                return;
            }
            if (u.this.s == 1 && System.currentTimeMillis() - this.b > 5000) {
                this.a = 0;
            }
        }

        public a(String str) {
            super(str);
            this.d = getName();
            this.a = 0;
        }
    }

    @Override // com.taobao.accs.net.a
    public void a() {
        this.v = true;
        ALog.d(c(), "start", new Object[0]);
        a(this.d);
        if (this.u == null) {
            ALog.i(c(), "start thread", new Object[0]);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetworkThread_");
            sb.append(this.f14190m);
            a aVar = new a(StringBuilderCache.release(sb));
            this.u = aVar;
            ThreadMethodProxy.setPriority(aVar, 2);
            ThreadMethodProxy.start(this.u);
        }
        a(false, false);
    }

    public boolean b(String str) {
        boolean z;
        String str2;
        synchronized (this.f14191t) {
            z = true;
            int size = this.f14191t.size() - 1;
            while (true) {
                if (size < 0) {
                    z = false;
                    break;
                }
                Message message = this.f14191t.get(size);
                if (message != null && message.getType() == 1 && (str2 = message.cunstomDataId) != null && str2.equals(str)) {
                    this.f14191t.remove(size);
                    break;
                }
                size--;
            }
        }
        return z;
    }

    private synchronized void c(int i) {
        ALog.e(c(), "notifyStatus start", "status", a(i));
        if (i == this.s) {
            ALog.i(c(), "ignore notifyStatus", new Object[0]);
            return;
        }
        this.s = i;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    q();
                    i.a(this.d).d();
                    synchronized (this.z) {
                        try {
                            this.z.notifyAll();
                        } catch (Exception unused) {
                        }
                    }
                    this.e.a(-10);
                    a(false, true);
                }
            } else {
                ScheduledFuture<?> scheduledFuture = this.n;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                }
                ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new x(this, this.F), 120000L, TimeUnit.MILLISECONDS);
            }
            ALog.i(c(), "notifyStatus end", "status", a(i));
        }
        i.a(this.d).f();
        q();
        ScheduledFuture<?> scheduledFuture2 = this.n;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
        synchronized (this.z) {
            try {
                this.z.notifyAll();
            } catch (Exception unused2) {
            }
        }
        synchronized (this.f14191t) {
            try {
                this.f14191t.notifyAll();
            } catch (Exception unused3) {
            }
        }
        ALog.i(c(), "notifyStatus end", "status", a(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Message message) {
        if (message.command != null && this.f14191t.size() != 0) {
            for (int size = this.f14191t.size() - 1; size >= 0; size--) {
                Message message2 = this.f14191t.get(size);
                if (message2 != null && message2.command != null && message2.getPackageName().equals(message.getPackageName())) {
                    int iIntValue = message.command.intValue();
                    if ((iIntValue == 1 || iIntValue == 2) && (message2.command.intValue() == 1 || message2.command.intValue() == 2)) {
                        this.f14191t.remove(size);
                    }
                    String strC = c();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clearRepeatControlCommand message:");
                    sb.append(message2.command);
                    sb.append("/");
                    sb.append(message2.getPackageName());
                    ALog.d(strC, StringBuilderCache.release(sb), new Object[0]);
                }
            }
            com.taobao.accs.data.d dVar = this.e;
            if (dVar != null) {
                dVar.b(message);
            }
        }
    }

    @Override // org.android.spdy.SessionCb
    public void bioPingRecvCallback(SpdySession spdySession, int i) {
        String strC = c();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bioPingRecvCallback uniId:");
        sb.append(i);
        ALog.w(strC, StringBuilderCache.release(sb), new Object[0]);
    }

    @Override // com.taobao.accs.net.a
    public void a(String str, boolean z) {
        try {
            c(4);
            l();
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.taobao.accs.net.a
    public void a(boolean z, boolean z2) {
        double dRandom;
        String strC = c();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try ping, force:");
        sb.append(z);
        ALog.d(strC, StringBuilderCache.release(sb), new Object[0]);
        if (this.c == 1) {
            ALog.d(c(), "INAPP, skip", new Object[0]);
            return;
        }
        if (z2) {
            dRandom = Math.random() * 10.0d * 1000.0d;
        } else {
            dRandom = 0.0d;
        }
        Message messageBuildPing = Message.BuildPing(z, (int) dRandom);
        int pingTimeout = this.i.getPingTimeout();
        if (pingTimeout > 0) {
            messageBuildPing.timeout = pingTimeout;
        }
        b(messageBuildPing, z);
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        this.B = superviseConnectInfo.connectTime;
        ALog.e(c(), "spdySessionConnectCB", "sessionConnectInterval", Integer.valueOf(this.B), "sslTime", Integer.valueOf(superviseConnectInfo.handshakeTime), "reuse", Integer.valueOf(superviseConnectInfo.sessionTicketReused));
        p();
    }

    @Override // com.taobao.accs.net.a
    public void a(Message message, boolean z) {
        if (this.v && message != null) {
            try {
                if (ThreadPoolExecutorFactory.getScheduledExecutor().getQueue().size() <= 1000) {
                    ScheduledFuture<?> scheduledFutureSchedule = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new v(this, message, z), message.delyTime, TimeUnit.MILLISECONDS);
                    if (message.getType() == 1 && message.cunstomDataId != null) {
                        if (message.isControlFrame()) {
                            b(message.cunstomDataId);
                        }
                        this.e.a.put(message.cunstomDataId, scheduledFutureSchedule);
                        return;
                    }
                    return;
                }
                throw new RejectedExecutionException("accs");
            } catch (RejectedExecutionException unused) {
                this.e.a(message, 70008);
                String strC = c();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send queue full count:");
                sb.append(ThreadPoolExecutorFactory.getScheduledExecutor().getQueue().size());
                ALog.e(strC, StringBuilderCache.release(sb), new Object[0]);
                return;
            } catch (Throwable th) {
                this.e.a(message, -8);
                ALog.e(c(), "send error", th, new Object[0]);
                return;
            }
        }
        String strC2 = c();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not running or msg null! ");
        sb2.append(this.v);
        ALog.e(strC2, StringBuilderCache.release(sb2), new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyRequestRecvCallback(SpdySession spdySession, long j, Object obj) {
        ALog.d(c(), "spdyRequestRecvCallback", new Object[0]);
    }

    public u(Context context, int i, String str) {
        super(context, i, str);
        this.s = 3;
        this.f14191t = new LinkedList<>();
        this.v = true;
        this.x = null;
        this.y = null;
        this.z = new Object();
        this.B = -1;
        this.C = false;
        this.D = false;
        r();
    }

    @Override // org.android.spdy.SessionCb
    public void spdyPingRecvCallback(SpdySession spdySession, long j, Object obj) {
        String strC = c();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("spdyPingRecvCallback uniId:");
        sb.append(j);
        ALog.d(strC, StringBuilderCache.release(sb), new Object[0]);
        if (j < 0) {
            return;
        }
        this.e.b();
        i.a(this.d).e();
        i.a(this.d).a();
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionFailedError(SpdySession spdySession, int i, Object obj) {
        int i2;
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e) {
                String strC = c();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("session cleanUp has exception: ");
                sb.append(e);
                ALog.e(strC, StringBuilderCache.release(sb), new Object[0]);
            }
        }
        a aVar = this.u;
        if (aVar != null) {
            i2 = aVar.a;
        } else {
            i2 = 0;
        }
        ALog.e(c(), "spdySessionFailedError", "retryTimes", Integer.valueOf(i2), "errorId", Integer.valueOf(i));
        this.C = false;
        this.D = true;
        c(3);
    }

    private boolean a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            return true;
        }
        c(3);
        return false;
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i, int i2) {
        b(i);
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i) {
        ALog.e(c(), "spdySessionCloseCallback", "errorCode", Integer.valueOf(i));
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e) {
                String strC = c();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("session cleanUp has exception: ");
                sb.append(e);
                ALog.e(strC, StringBuilderCache.release(sb), new Object[0]);
            }
        }
        c(3);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyOnStreamResponse(SpdySession spdySession, long j, Map<String, List<String>> map, Object obj) throws NumberFormatException {
        this.A = System.currentTimeMillis();
        try {
            Map<String, String> mapA = UtilityImpl.a(map);
            ALog.d("SilenceConn_", "spdyOnStreamResponse", "header", map);
            int i = Integer.parseInt(mapA.get(":status"));
            ALog.e(c(), "spdyOnStreamResponse", "httpStatusCode", Integer.valueOf(i));
            if (i == 200) {
                c(1);
                String str = mapA.get("x-at");
                if (!TextUtils.isEmpty(str)) {
                    this.k = str;
                }
            } else {
                s();
            }
        } catch (Exception e) {
            ALog.e(c(), e.toString(), new Object[0]);
            l();
        }
        ALog.d(c(), "spdyOnStreamResponse", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z, long j, SpdyByteArray spdyByteArray, Object obj) {
        ALog.d(c(), "spdyDataChunkRecvCB", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataRecvCallback(SpdySession spdySession, boolean z, long j, int i, Object obj) {
        ALog.d(c(), "spdyDataRecvCallback", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataSendCallback(SpdySession spdySession, boolean z, long j, int i, Object obj) {
        ALog.d(c(), "spdyDataSendCallback", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyStreamCloseCallback(SpdySession spdySession, long j, int i, Object obj, SuperviseData superviseData) {
        ALog.d(c(), "spdyStreamCloseCallback", new Object[0]);
        if (i != 0) {
            ALog.e(c(), "spdyStreamCloseCallback", "statusCode", Integer.valueOf(i));
            s();
        }
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i, int i2, int i3, int i4, byte[] bArr) {
        q();
        ALog.e(c(), "onFrame", "type", Integer.valueOf(i2), "len", Integer.valueOf(bArr.length));
        StringBuilder sb = new StringBuilder();
        if (ALog.isPrintLog(ALog.Level.D) && bArr.length < 512) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (byte b : bArr) {
                sb.append(Integer.toHexString(b & 255));
                sb.append(" ");
            }
            String strC = c();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) sb);
            sb2.append(" log time:");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALog.d(strC, StringBuilderCache.release(sb2), new Object[0]);
        }
        if (i2 == 200) {
            try {
                this.e.a(bArr);
            } catch (Throwable th) {
                ALog.e(c(), "onDataReceive ", th, new Object[0]);
            }
            ALog.d(c(), "try handle msg", new Object[0]);
            f();
        } else {
            ALog.e(c(), "drop frame", "len", Integer.valueOf(bArr.length));
        }
        ALog.d(c(), "spdyCustomControlFrameRecvCallback", new Object[0]);
    }
}
