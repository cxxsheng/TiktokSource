package com.ss.android.socialbase.downloader.network;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.socialbase.downloader.thread.DownloadWatchDog;
import com.ss.android.socialbase.downloader.utils.LruCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.net.InetAddress;
import java.util.List;

/* loaded from: classes35.dex */
public class DownloadDnsManager {
    public static volatile DownloadDnsManager INSTANCE;
    public final LruCache<String, DnsRecord> cache = new LruCache<>(4, 16, false);
    public final Handler cpuHandler;
    public final Looper mLooper;
    public final Handler networkHandler;

    public interface Callback {
        void onDnsResolved(String str, List<InetAddress> list);
    }

    public static class DnsRecord {
        public long timestamp;
        public List<InetAddress> value;

        public DnsRecord() {
        }
    }

    public static DownloadDnsManager getInstance() {
        if (INSTANCE == null) {
            synchronized (DownloadDnsManager.class) {
                if (INSTANCE == null) {
                    INSTANCE = new DownloadDnsManager();
                }
            }
        }
        return INSTANCE;
    }

    public DownloadDnsManager() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Network-Handler");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        Looper looper = pthreadHandlerThreadV2.getLooper();
        this.mLooper = looper;
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "DownloadDnsManager_<init>_networkHandler");
        this.networkHandler = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(DownloadWatchDog.getThreadLooper());
        QmiHandler.setName2(transmitHandler2, "DownloadDnsManager_<init>_cpuHandler");
        this.cpuHandler = transmitHandler2;
    }

    private void updateIpAddressToCache(String str, List<InetAddress> list) {
        synchronized (this.cache) {
            DnsRecord dnsRecord = this.cache.get(str);
            if (dnsRecord == null) {
                dnsRecord = new DnsRecord();
                this.cache.put(str, dnsRecord);
            }
            dnsRecord.value = list;
            dnsRecord.timestamp = System.currentTimeMillis();
        }
    }

    public void resolveDnsAsync(final String str, final Callback callback, final long j) {
        this.networkHandler.post(new Runnable() { // from class: com.ss.android.socialbase.downloader.network.DownloadDnsManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                DownloadDnsManager.this.resolveDns(str, callback, j);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x008f A[Catch: all -> 0x00ac, PHI: r8
      0x008f: PHI (r8v8 java.util.List<java.net.InetAddress>) = (r8v3 java.util.List<java.net.InetAddress>), (r8v9 java.util.List<java.net.InetAddress>) binds: [B:28:0x008d, B:23:0x0073] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x00ac, blocks: (B:2:0x0000, B:3:0x000a, B:7:0x0016, B:10:0x0034, B:12:0x003a, B:14:0x0051, B:22:0x006f, B:29:0x008f, B:31:0x0095, B:32:0x0098, B:36:0x00a5, B:34:0x00a0, B:24:0x0075, B:27:0x007f, B:20:0x005f, B:40:0x00ab, B:4:0x000b, B:5:0x0013, B:25:0x0079, B:16:0x0057), top: B:46:0x0000, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[PHI: r8
      0x009e: PHI (r8v5 java.util.List<java.net.InetAddress>) = (r8v3 java.util.List<java.net.InetAddress>), (r8v8 java.util.List<java.net.InetAddress>) binds: [B:28:0x008d, B:30:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void resolveDns(final java.lang.String r10, final com.ss.android.socialbase.downloader.network.DownloadDnsManager.Callback r11, long r12) {
        /*
            r9 = this;
            android.net.Uri r0 = android.net.Uri.parse(r10)     // Catch: java.lang.Throwable -> Lac
            java.lang.String r5 = r0.getHost()     // Catch: java.lang.Throwable -> Lac
            com.ss.android.socialbase.downloader.utils.LruCache<java.lang.String, com.ss.android.socialbase.downloader.network.DownloadDnsManager$DnsRecord> r1 = r9.cache     // Catch: java.lang.Throwable -> Lac
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lac
            com.ss.android.socialbase.downloader.utils.LruCache<java.lang.String, com.ss.android.socialbase.downloader.network.DownloadDnsManager$DnsRecord> r0 = r9.cache     // Catch: java.lang.Throwable -> La9
            java.lang.Object r4 = r0.get(r5)     // Catch: java.lang.Throwable -> La9
            com.ss.android.socialbase.downloader.network.DownloadDnsManager$DnsRecord r4 = (com.ss.android.socialbase.downloader.network.DownloadDnsManager.DnsRecord) r4     // Catch: java.lang.Throwable -> La9
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La9
            if (r4 == 0) goto L3a
            com.ss.android.socialbase.downloader.setting.DownloadSetting r2 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtainGlobal()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r1 = "dns_expire_min"
            r0 = 10
            int r2 = r2.optInt(r1, r0)     // Catch: java.lang.Throwable -> Lac
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lac
            long r0 = r4.timestamp     // Catch: java.lang.Throwable -> Lac
            long r6 = r6 - r0
            int r0 = r2 * 60
            int r0 = r0 * 1000
            long r0 = (long) r0     // Catch: java.lang.Throwable -> Lac
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 >= 0) goto L3a
            if (r11 == 0) goto L39
            java.util.List<java.net.InetAddress> r0 = r4.value     // Catch: java.lang.Throwable -> Lac
            r11.onDnsResolved(r10, r0)     // Catch: java.lang.Throwable -> Lac
        L39:
            return
        L3a:
            com.ss.android.socialbase.downloader.network.DownloadDnsManager$2 r7 = new com.ss.android.socialbase.downloader.network.DownloadDnsManager$2     // Catch: java.lang.Throwable -> Lac
            r7.<init>()     // Catch: java.lang.Throwable -> Lac
            android.os.Handler r0 = r9.cpuHandler     // Catch: java.lang.Throwable -> Lac
            r0.postDelayed(r7, r12)     // Catch: java.lang.Throwable -> Lac
            com.ss.android.socialbase.downloader.setting.DownloadSetting r2 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtainGlobal()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = "use_host_dns"
            r1 = 1
            int r0 = r2.optInt(r0, r1)     // Catch: java.lang.Throwable -> Lac
            if (r0 != r1) goto L6d
            com.ss.android.socialbase.downloader.network.IDownloadDns r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getDownloadDns()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L6d
            java.util.List r8 = r0.lookup(r5)     // Catch: java.lang.Throwable -> L5e
            if (r8 == 0) goto L75
            goto L6f
        L5e:
            r6 = move-exception
            java.lang.String r3 = "c.s.a.soc26.dow.n.DownloadDnsManager"
            java.lang.String r2 = "resolveDns"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lac
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)     // Catch: java.lang.Throwable -> Lac
        L6d:
            r8 = 0
            goto L75
        L6f:
            boolean r0 = r8.isEmpty()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto L8f
        L75:
            com.ss.android.socialbase.downloader.network.IDownloadDns r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getDefaultDownloadDns()     // Catch: java.lang.Throwable -> Lac
            java.util.List r8 = r0.lookup(r5)     // Catch: java.lang.Throwable -> L7e
            goto L8d
        L7e:
            r6 = move-exception
            java.lang.String r3 = "c.s.a.soc26.dow.n.DownloadDnsManager"
            java.lang.String r2 = "resolveDns"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lac
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)     // Catch: java.lang.Throwable -> Lac
        L8d:
            if (r8 == 0) goto L9e
        L8f:
            boolean r0 = r8.isEmpty()     // Catch: java.lang.Throwable -> Lac
            if (r0 != 0) goto L9e
            r9.updateIpAddressToCache(r5, r8)     // Catch: java.lang.Throwable -> Lac
        L98:
            android.os.Handler r0 = r9.cpuHandler     // Catch: java.lang.Throwable -> Lac
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r7)     // Catch: java.lang.Throwable -> Lac
            goto La3
        L9e:
            if (r4 == 0) goto L98
            java.util.List<java.net.InetAddress> r8 = r4.value     // Catch: java.lang.Throwable -> Lac
            goto L98
        La3:
            if (r11 == 0) goto Lbb
            r11.onDnsResolved(r10, r8)     // Catch: java.lang.Throwable -> Lac
            return
        La9:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La9
            throw r0     // Catch: java.lang.Throwable -> Lac
        Lac:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.soc26.dow.n.DownloadDnsManager"
            java.lang.String r2 = "resolveDns"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.network.DownloadDnsManager.resolveDns(java.lang.String, com.ss.android.socialbase.downloader.network.DownloadDnsManager$Callback, long):void");
    }
}
