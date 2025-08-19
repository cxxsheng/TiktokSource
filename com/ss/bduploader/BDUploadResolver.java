package com.ss.bduploader;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bduploader.net.BDUploadDNSInfo;
import com.ss.bduploader.net.BDUploadDNSParser;
import com.ss.bduploader.net.BDUploadDNSParserListener;
import com.ss.bduploader.net.BDUploadThreadPool;
import com.ss.bduploader.net.HTTPDNS;
import com.ss.bduploader.net.IPCache;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Future;

/* loaded from: classes41.dex */
public class BDUploadResolver implements BDUploadDNSParserListener {
    public static int HOST_MAX_CACHE_TIME = 60000;
    public static volatile int mDNSVersion = 1;
    public static volatile int mIsUseTTnetDNS;
    public String mError;
    public Future mFuture;
    public HostInfo mHostInfo;
    public volatile String mHostName;
    public volatile String[] mIPStr;
    public volatile boolean mRet;
    public Thread mThread;
    public int mUseDNSType = mDNSVersion;
    public static final Hashtable<String, HostInfo> mCacheHosts = new Hashtable<>();
    public static int mEnableThreadPool = 1;

    /* loaded from: classes40.dex */
    public static class HostInfo {
        public String ip;
        public long time;
    }

    private native void _notifyParserResult(String str, String str2, long j, String str3);

    public String getAddress() {
        if (this.mRet && this.mIPStr != null && this.mIPStr[0] != null) {
            return this.mIPStr[0];
        }
        return null;
    }

    public int isSuccess() {
        if (!this.mRet) {
            return 0;
        }
        if (this.mIPStr != null && this.mIPStr[0] != null) {
            return 1;
        }
        return -1;
    }

    /* loaded from: classes40.dex */
    public static class ParserHost implements Runnable {
        public CallbackRunnable _d_p;
        public String mHostName;
        public BDUploadResolver mResolver;

        public static String com_ss_bduploader_BDUploadResolver$ParserHost_168592548_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
            if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                return inetAddress.getHostAddress();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                return inetAddress.getHostAddress();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
            extraInfo.setHashTokenValue(168592548);
            extraInfo.psm = 1;
            Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return (String) resultPreInvoke.getReturnValue();
            }
            String hostAddress = inetAddress.getHostAddress();
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
            return hostAddress;
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x002c A[EXC_TOP_SPLITTER, PHI: r3
          0x002c: PHI (r3v1 java.net.InetAddress) = (r3v0 java.net.InetAddress), (r3v6 java.net.InetAddress), (r3v0 java.net.InetAddress), (r3v0 java.net.InetAddress) binds: [B:3:0x000b, B:10:0x0024, B:5:0x0013, B:7:0x0019] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws java.net.UnknownHostException {
            /*
                r9 = this;
                int r0 = com.ss.bduploader.BDUploadResolver.mIsUseTTnetDNS
                java.lang.String r8 = "1"
                java.lang.String r7 = "ru"
                java.lang.String r6 = "c.s.bdu.BDUploadResolver$ParserHost"
                r3 = 0
                r5 = 0
                r4 = 1
                if (r0 != r4) goto L2c
                java.lang.String r0 = r9.mHostName     // Catch: java.lang.Throwable -> L23
                java.util.List r1 = com.ss.bduploader.TTNetWrapper.dnsLookup(r0)     // Catch: java.lang.Throwable -> L23
                if (r1 == 0) goto L2c
                java.lang.Object r0 = r1.get(r5)     // Catch: java.lang.Throwable -> L23
                if (r0 == 0) goto L2c
                java.lang.Object r0 = r1.get(r5)     // Catch: java.lang.Throwable -> L23
                java.net.InetAddress r0 = (java.net.InetAddress) r0     // Catch: java.lang.Throwable -> L23
                r3 = r0
                goto L44
            L23:
                r1 = move-exception
                java.lang.String r0 = "java/lang/Throwable"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r6, r7, r0, r8)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            L2c:
                java.lang.String r0 = r9.mHostName     // Catch: java.net.UnknownHostException -> L33
                java.net.InetAddress r3 = java.net.InetAddress.getByName(r0)     // Catch: java.net.UnknownHostException -> L33
                goto L44
            L33:
                r2 = move-exception
                java.lang.String r0 = "java/net/UnknownHostException"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r6, r7, r0, r8)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
                com.ss.bduploader.BDUploadResolver r1 = r9.mResolver
                java.lang.String r0 = r2.getMessage()
                r1.mError = r0
            L44:
                if (r3 == 0) goto L73
                java.lang.String r3 = com_ss_bduploader_BDUploadResolver$ParserHost_168592548_java_net_InetAddress_getHostAddress(r3)
                com.ss.bduploader.BDUploadResolver r1 = r9.mResolver
                java.lang.String[] r0 = new java.lang.String[r4]
                r1.mIPStr = r0
                com.ss.bduploader.BDUploadResolver r0 = r9.mResolver
                java.lang.String[] r0 = r0.mIPStr
                r0[r5] = r3
                com.ss.bduploader.BDUploadResolver$HostInfo r2 = new com.ss.bduploader.BDUploadResolver$HostInfo
                r2.<init>()
                long r0 = java.lang.System.currentTimeMillis()
                r2.time = r0
                r2.ip = r3
                java.lang.String r0 = r9.mHostName
                com.ss.bduploader.BDUploadResolver.putHostInfo(r0, r2)
                long r0 = java.lang.System.currentTimeMillis()
                r2.time = r0
                com.ss.bduploader.BDUploadResolver r0 = r9.mResolver
                r0.mRet = r4
                return
            L73:
                com.ss.bduploader.BDUploadResolver r0 = r9.mResolver
                r0.mRet = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.bduploader.BDUploadResolver.ParserHost.run():void");
        }

        public ParserHost(BDUploadResolver bDUploadResolver, String str) {
            this.mResolver = bDUploadResolver;
            this.mHostName = str;
        }
    }

    public void freeAddress() {
        if (this.mUseDNSType == 1) {
            Future future = this.mFuture;
            if (future != null) {
                try {
                    future.cancel(true);
                    this.mFuture = null;
                    BDUploadLog.d("BDUploadResolver", "----cancel parser thread");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.bdu.BDUploadResolver", "freeAddress", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            Thread thread = this.mThread;
            if (thread != null) {
                try {
                    thread.interrupt();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.bdu.BDUploadResolver", "freeAddress", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        if (this.mUseDNSType == 2) {
            try {
                BDUploadDNSParser.getInstance().removeHost(this.mHostName, this);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.bdu.BDUploadResolver", "freeAddress", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
    }

    public static void setEnableDNSParserThreadPool(int i) {
        mEnableThreadPool = i;
    }

    public static void setEnableTTNetDNS(int i) {
        mIsUseTTnetDNS = i;
    }

    public void getAddressInfo(String str) {
        int i = this.mUseDNSType;
        if (i != 1) {
            if (i != 2) {
                getAddressInfoVersion_1(str);
                return;
            } else {
                getAddressInfoVersion_2(str);
                return;
            }
        }
        getAddressInfoVersion_1(str);
    }

    public static final boolean isIP(String str) {
        try {
            if (str.length() >= 7 && str.length() <= 15) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([1-9]|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3}").matcher(str).find();
            }
            if (str.charAt(0) != '[' || str.charAt(str.length() - 1) != ']') {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.BDUploadResolver", "isip", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    private void getAddressInfoVersion_1(String str) {
        this.mHostName = str;
        if (str != null && str.length() >= 1 && !"".equals(str)) {
            if (isIP(this.mHostName)) {
                this.mIPStr = new String[1];
                this.mIPStr[0] = this.mHostName;
                this.mRet = true;
                return;
            }
            Hashtable<String, HostInfo> hashtable = mCacheHosts;
            HostInfo hostInfo = hashtable.get(str);
            this.mHostInfo = hostInfo;
            if (hostInfo != null) {
                if (hostInfo.ip != null && System.currentTimeMillis() - this.mHostInfo.time < HOST_MAX_CACHE_TIME) {
                    this.mIPStr = new String[1];
                    this.mIPStr[0] = this.mHostInfo.ip;
                    this.mRet = true;
                    return;
                }
                hashtable.remove(str);
                this.mHostInfo = null;
            }
            try {
                if (mEnableThreadPool > 0) {
                    BDUploadLog.d("BDUploadResolver", "----enable dns parser thread pool");
                    this.mFuture = BDUploadThreadPool.addExecuteTask(new ParserHost(this, this.mHostName));
                    return;
                } else {
                    BDUploadLog.d("BDUploadResolver", "----disable dns parser thread pool");
                    TransmitThread transmitThread = new TransmitThread(new ParserHost(this, this.mHostName));
                    this.mThread = transmitThread;
                    ThreadMethodProxy.start(transmitThread);
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.bdu.BDUploadResolver", "getAddressInfoVersion_1", "java/lang/Exception", ProfileManager.VERSION);
                this.mRet = true;
                this.mError = e.getMessage();
                return;
            }
        }
        this.mRet = true;
    }

    private void getAddressInfoVersion_2(String str) {
        BDUploadLog.d("BDUploadResolver", "----add host to parser");
        this.mHostName = str;
        BDUploadDNSInfo bDUploadDNSInfo = IPCache.getInstance().get(str);
        if (bDUploadDNSInfo != null && bDUploadDNSInfo.mIpList != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            BDUploadLog.d("BDUploadResolver", String.format("get result from cache expiredT:%d curT:%d ", Long.valueOf(bDUploadDNSInfo.mExpiredTime), Long.valueOf(jCurrentTimeMillis)));
            if (bDUploadDNSInfo.mExpiredTime <= jCurrentTimeMillis) {
                BDUploadLog.d("BDUploadResolver", String.format("has expired try call parse:", new Object[0]));
                BDUploadDNSParser.getInstance().addHost(str, null);
            }
            String[] strArrSplit = bDUploadDNSInfo.mIpList.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit != null && strArrSplit.length > 0) {
                this.mIPStr = new String[1];
                this.mIPStr[0] = strArrSplit[0];
                this.mRet = true;
                BDUploadLog.d("BDUploadResolver", String.format("get result from cache suc, ip:%s ", strArrSplit[0]));
            }
        }
        if (!this.mRet) {
            BDUploadLog.d("BDUploadResolver", "****add host to parser");
            BDUploadDNSParser.getInstance().addHost(str, this);
        }
    }

    public static void setDNSServer(String str, String str2) {
        HTTPDNS.setDNSServerHost(str, str2);
    }

    public static synchronized void putHostInfo(String str, HostInfo hostInfo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Hashtable<String, HostInfo> hashtable = mCacheHosts;
        String key = null;
        if (hashtable.size() > 128) {
            Iterator<Map.Entry<String, HostInfo>> it = hashtable.entrySet().iterator();
            HostInfo hostInfo2 = null;
            while (it.hasNext()) {
                HostInfo value = it.next().getValue();
                key = it.next().getKey();
                if (value != null) {
                    long j = value.time;
                    if (j < jCurrentTimeMillis) {
                        hostInfo2 = value;
                        jCurrentTimeMillis = j;
                    }
                }
            }
            if (hostInfo2 != null && key != null) {
                mCacheHosts.remove(key);
            }
        }
        mCacheHosts.put(str, hostInfo);
    }

    public static void setDNSType(int i, int i2, int i3, int i4, int i5) {
        if (i != 1 && i != 2) {
            return;
        }
        BDUploadDNSParser.setIntValue(0, i2);
        BDUploadDNSParser.setIntValue(1, i3);
        BDUploadDNSParser.setIntValue(3, i4);
        BDUploadDNSParser.setIntValue(2, i5);
        mDNSVersion = i;
    }

    @Override // com.ss.bduploader.net.BDUploadDNSParserListener
    public void onCompletion(int i, String str, String str2, long j, String str3) {
        String[] strArrSplit;
        BDUploadLog.d("BDUploadResolver", String.format("notify result host:%s iplist:%s ", str, str2));
        if (!this.mRet) {
            if (str2 != null && str != null && str.equals(this.mHostName) && (strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) != null && strArrSplit.length > 0) {
                this.mIPStr = new String[1];
                this.mIPStr[0] = strArrSplit[0];
            }
            this.mRet = true;
        }
    }
}
