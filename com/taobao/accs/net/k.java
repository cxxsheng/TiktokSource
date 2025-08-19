package com.taobao.accs.net;

import android.content.Context;
import anet.channel.DataFrameCb;
import anet.channel.IAuth;
import anet.channel.ISessionListener;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.SessionInfo;
import anet.channel.request.Request;
import anet.channel.session.TnetSpdySession;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.StrategyTemplate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.coremedia.iso.boxes.AuthorBox;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.utl.ALog;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class k extends com.taobao.accs.net.a implements DataFrameCb {
    public boolean n;
    public long o;
    public ScheduledFuture p;
    public final Runnable q;
    public final ISessionListener r;
    public final Set<String> s;

    @Override // com.taobao.accs.net.a
    public void b() {
        this.f = 0;
    }

    @Override // com.taobao.accs.net.a
    public void d() {
        ALog.e(c(), "shut down", new Object[0]);
        this.n = false;
    }

    @Override // com.taobao.accs.net.a
    public String c() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InAppConn_");
        sb.append(this.f14190m);
        return StringBuilderCache.release(sb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        if (this.i.isAccsHeartbeatEnable()) {
            ALog.e(c(), "startAccsHeartBeat", new Object[0]);
            ScheduledFuture scheduledFuture = this.p;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledThreadPoolExecutor scheduledExecutor = ThreadPoolExecutorFactory.getScheduledExecutor();
            Runnable runnable = this.q;
            long j = this.o;
            this.p = scheduledExecutor.scheduleAtFixedRate(runnable, j, j, TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.taobao.accs.net.a
    public synchronized void a() {
        ALog.d(c(), "start", new Object[0]);
        this.n = true;
        a(this.d);
    }

    public static class a implements IAuth {
        public final String a;
        public final String b;
        public final com.taobao.accs.net.a c;

        public a(com.taobao.accs.net.a aVar, String str) {
            this.b = aVar.c();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(str);
            sb.append("/accs/");
            this.a = aVar.a(StringBuilderCache.release(sb));
            this.c = aVar;
        }

        @Override // anet.channel.IAuth
        public void auth(Session session, IAuth.AuthCallback authCallback) {
            ALog.i(this.b, AuthorBox.TYPE, "URL", this.a);
            session.request(new Request(this.a), new t(this, authCallback));
        }
    }

    public boolean b(String str) {
        ScheduledFuture<?> scheduledFuture;
        if (str != null && (scheduledFuture = this.e.a.get(str)) != null) {
            boolean zCancel = scheduledFuture.cancel(false);
            if (zCancel) {
                ALog.e(c(), "cancel", "customDataId", str);
            }
            return zCancel;
        }
        return false;
    }

    @Override // com.taobao.accs.net.a
    public void a(Context context) {
        boolean z;
        try {
            if (this.g) {
                return;
            }
            super.a(context);
            ALog.i(c(), "init awcn register new conn protocol host:", this.i.getInappHost());
            StrategyTemplate.getInstance().registerConnProtocol(this.i.getInappHost(), ConnProtocol.valueOf("http2", "0rtt", "open"));
            SessionCenter.getInstance(this.i.getAppKey()).registerAccsSessionListener(this.r);
            String inappHost = this.i.getInappHost();
            if (h() && this.i.isKeepalive()) {
                z = true;
            } else {
                ALog.d(c(), "initAwcn close keepalive", new Object[0]);
                z = false;
            }
            a(SessionCenter.getInstance(this.i.getAppKey()), inappHost, z);
            this.g = true;
            ALog.i(c(), "initAwcn success!", new Object[0]);
        } catch (Throwable th) {
            ALog.e(c(), "initAwcn", th, new Object[0]);
        }
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            ALog.e(c(), "onReceiveAccsHeartbeatResp response data is null", new Object[0]);
            return;
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i(c(), "onReceiveAccsHeartbeatResp", "data", jSONObject);
        }
        try {
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "timeInterval");
            if (i == -1) {
                ScheduledFuture scheduledFuture = this.p;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    return;
                }
                return;
            }
            long j = i * 1000;
            if (this.o != j) {
                if (i == 0) {
                    j = 3600000;
                }
                this.o = j;
                ScheduledFuture scheduledFuture2 = this.p;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                }
                ScheduledThreadPoolExecutor scheduledExecutor = ThreadPoolExecutorFactory.getScheduledExecutor();
                Runnable runnable = this.q;
                long j2 = this.o;
                this.p = scheduledExecutor.scheduleAtFixedRate(runnable, j2, j2, TimeUnit.MILLISECONDS);
            }
        } catch (JSONException e) {
            ALog.e(c(), "onReceiveAccsHeartbeatResp", "e", e.getMessage());
        }
    }

    @Override // com.taobao.accs.net.a
    public void a(boolean z, boolean z2) {
        ThreadPoolExecutorFactory.getSendScheduledExecutor().execute(new q(this));
    }

    @Override // com.taobao.accs.net.a
    public void a(String str, boolean z) {
        Session session;
        try {
            Message messageB = this.e.b(str);
            if (messageB != null && messageB.host != null && (session = SessionCenter.getInstance(this.i.getAppKey()).get(messageB.host.toString(), 0L)) != null) {
                if (z) {
                    ALog.e(c(), "close session by time out", new Object[0]);
                    session.close(true);
                } else {
                    session.ping(true);
                }
            }
        } catch (Exception e) {
            ALog.e(c(), "onTimeOut", e, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.a
    public void a(Message message, boolean z) {
        if (this.n && message != null) {
            try {
                if (ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size() <= 1000) {
                    ScheduledFuture<?> scheduledFutureSchedule = ThreadPoolExecutorFactory.getSendScheduledExecutor().schedule(new o(this, message), message.delyTime, TimeUnit.MILLISECONDS);
                    if (message.getType() == 1 && message.cunstomDataId != null) {
                        if (message.isControlFrame() && b(message.cunstomDataId)) {
                            this.e.b(message);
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
                sb.append(ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size());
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
        sb2.append(this.n);
        ALog.e(strC2, StringBuilderCache.release(sb2), new Object[0]);
    }

    @Override // com.taobao.accs.net.a
    public void a(String str, boolean z, long j) {
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new p(this, str, z), j, TimeUnit.MILLISECONDS);
    }

    public k(Context context, int i, String str) {
        super(context, i, str);
        this.n = true;
        this.o = 3600000L;
        this.q = new l(this);
        this.r = new m(this);
        this.s = Collections.synchronizedSet(new HashSet());
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new n(this), 120L, TimeUnit.SECONDS);
    }

    public void a(SessionCenter sessionCenter, String str, boolean z) {
        if (this.s.contains(str)) {
            return;
        }
        sessionCenter.registerSessionInfo(SessionInfo.create(str, z, true, new a(this, str), this));
        sessionCenter.registerPublicKey(str, this.i.getInappPubKey());
        this.s.add(str);
        ALog.i(c(), "registerSessionInfo", "host", str);
    }

    @Override // anet.channel.DataFrameCb
    public void onDataReceive(TnetSpdySession tnetSpdySession, byte[] bArr, int i, int i2) {
        if (ALog.isPrintLog(ALog.Level.E)) {
            ALog.e(c(), "onDataReceive", "type", Integer.valueOf(i2), "dataid", Integer.valueOf(i));
        }
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new r(this, i2, bArr, tnetSpdySession));
    }

    @Override // anet.channel.DataFrameCb
    public void onException(int i, int i2, boolean z, String str) {
        String strC = c();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorId:");
        sb.append(i2);
        sb.append("detail:");
        sb.append(str);
        sb.append(" dataId:");
        sb.append(i);
        sb.append(" needRetry:");
        sb.append(z);
        ALog.e(strC, StringBuilderCache.release(sb), new Object[0]);
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new s(this, i, z, i2));
    }
}
