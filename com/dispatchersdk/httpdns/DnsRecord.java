package com.dispatchersdk.httpdns;

import X.C1A3L;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.dispatchersdk.httpdns.DnsRecord;
import com.dispatchersdk.httpdns.HttpDns;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;

/* loaded from: classes41.dex */
public final class DnsRecord {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final C1A3L LJFF;

    public enum CacheStaleReason {
        CACHE_UNSET,
        CACHE_VALID,
        CACHE_STALE_BOTH,
        CACHE_STALE_NETCHANGED,
        CACHE_STALE_EXPIRED,
        PRELOAD_BATCH,
        REFRESH_BATCH
    }

    public DnsRecord(String str, long j, List<String> list, List<String> list2, int i) {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1A3L
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                super.handleMessage(message);
                if (message != null && (message.obj instanceof DnsRecord)) {
                    int i2 = message.what;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 3) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("remove httpdns cache for host : ");
                                    sb.append(this.r.LIZ);
                                    StringBuilderCache.release(sb);
                                    HttpDns.getService().removeHttpDnsCache(this.r.LIZ);
                                    return;
                                }
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("add host : ");
                            sb2.append(this.r.LIZ);
                            sb2.append(" to stale cache host list");
                            StringBuilderCache.release(sb2);
                            HttpDns.getService().addHttpDnsStaleCacheHost(this.r.LIZ);
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("remove localdns cache for host : ");
                        sb3.append(this.r.LIZ);
                        StringBuilderCache.release(sb3);
                        HttpDns.getService().removeLocalDnsStaleCache(this.r.LIZ);
                        return;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("refresh httpdns cache for host : ");
                    sb4.append(this.r.LIZ);
                    StringBuilderCache.release(sb4);
                    HttpDns.getService().refreshHttpDnsCache(this.r.LIZ);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "DnsRecord_<init>_mHandler");
        this.LJFF = (C1A3L) transmitHandler;
        this.LIZ = str;
        this.LJ = j;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = i;
    }
}
