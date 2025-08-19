package com.ss.mediakit.net;

import android.net.Network;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.LocalDNS;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.Locale;
import java.util.concurrent.Future;
import org.json.JSONException;

/* loaded from: classes49.dex */
public class LocalDNS extends BaseDNS {
    public InetAddress[] mAddress;
    public Future mFuture;
    public int mLocalDNSType;
    public boolean mRet;

    @Override // com.ss.mediakit.net.BaseDNS
    public boolean isRunning() {
        return this.mRet;
    }

    /* renamed from: com.ss.mediakit.net.LocalDNS$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;

        /* renamed from: com_ss_mediakit_net_LocalDNS$1_-353022343_java_net_InetAddress_getHostAddress, reason: not valid java name */
        public static String m1033x21423ec1(InetAddress inetAddress) {
            if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                return inetAddress.getHostAddress();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                return inetAddress.getHostAddress();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
            extraInfo.setHashTokenValue(-353022343);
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

        public static /* synthetic */ String lambda$run$1() {
            return String.format(Locale.US, "do local by cellular network", new Object[0]);
        }

        public static /* synthetic */ String lambda$run$2() {
            return String.format(Locale.US, "do local by default network", new Object[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$run$0() {
            return String.format(Locale.US, "----call local dns, host:%s", LocalDNS.this.mHostname);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$run$4() {
            return String.format(Locale.US, "****end call local dns, not get address host:%s", LocalDNS.this.mHostname);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$run$5() {
            return String.format(Locale.US, "****end call local dns, iplist null host:%s", LocalDNS.this.mHostname);
        }

        public static /* synthetic */ String lambda$run$6() {
            return String.format(Locale.US, "****default expiredtime:%d force expiredtime:%d ", Integer.valueOf(AVMDLDNSParser.mGlobalDefaultExpiredTime), Integer.valueOf(AVMDLDNSParser.mGlobalForceExpiredTime));
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxr
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$run$0();
                }
            });
            try {
                Network curNetwork = AVMDLMultiNetwork.getCurNetwork();
                if (curNetwork != null) {
                    AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxs
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return LocalDNS.AnonymousClass1.lambda$run$1();
                        }
                    });
                    LocalDNS localDNS = LocalDNS.this;
                    localDNS.mAddress = curNetwork.getAllByName(localDNS.mHostname);
                } else {
                    AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxt
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return LocalDNS.AnonymousClass1.lambda$run$2();
                        }
                    });
                    LocalDNS localDNS2 = LocalDNS.this;
                    localDNS2.mAddress = InetAddress.getAllByName(localDNS2.mHostname);
                }
                LocalDNS localDNS3 = LocalDNS.this;
                localDNS3.mRet = true;
                if (localDNS3.mAddress == null) {
                    AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxu
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return this.LIZ.lambda$run$4();
                        }
                    });
                    LocalDNS localDNS4 = LocalDNS.this;
                    localDNS4.notifyError(new AVMDLDNSInfo(localDNS4.mLocalDNSType, localDNS4.mHostname, (String) null, 0L, localDNS4.mId, localDNS4.mTaskType));
                    return;
                }
                final String strRelease = "";
                int i = 0;
                while (true) {
                    InetAddress[] inetAddressArr = LocalDNS.this.mAddress;
                    if (i >= inetAddressArr.length) {
                        break;
                    }
                    String strM1033x21423ec1 = m1033x21423ec1(inetAddressArr[i]);
                    if (!TextUtils.isEmpty(strM1033x21423ec1)) {
                        if (TextUtils.isEmpty(strRelease)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strRelease);
                            sb.append(strM1033x21423ec1);
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            sb2.append(strM1033x21423ec1);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                    }
                    i++;
                }
                if (TextUtils.isEmpty(strRelease)) {
                    AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxv
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return this.LIZ.lambda$run$5();
                        }
                    });
                    LocalDNS localDNS5 = LocalDNS.this;
                    localDNS5.notifyError(new AVMDLDNSInfo(localDNS5.mLocalDNSType, localDNS5.mHostname, (String) null, 0L, localDNS5.mId, localDNS5.mTaskType));
                    return;
                }
                AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxw
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return LocalDNS.AnonymousClass1.lambda$run$6();
                    }
                });
                int i2 = AVMDLDNSParser.mGlobalForceExpiredTime;
                if (i2 <= 0) {
                    i2 = AVMDLDNSParser.mGlobalDefaultExpiredTime;
                }
                LocalDNS localDNS6 = LocalDNS.this;
                int i3 = localDNS6.mLocalDNSType;
                String str = localDNS6.mHostname;
                long jCurrentTimeMillis = System.currentTimeMillis() + (i2 * 1000);
                LocalDNS localDNS7 = LocalDNS.this;
                AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(i3, str, strRelease, jCurrentTimeMillis, localDNS7.mId, localDNS7.mTaskType);
                aVMDLDNSInfo.setDnsExtInfo("ttl", i2);
                IPCache.getInstance().put(LocalDNS.this.mHostname, aVMDLDNSInfo);
                LocalDNS.this.notifySuccess(aVMDLDNSInfo);
                if (AVMDLLog.isLogLevelEnabled(1)) {
                    AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxx
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return this.LIZ.lambda$run$7(strRelease);
                        }
                    });
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.mediakit.ne.LocalDNS$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                LocalDNS.this.mRet = true;
                AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxp
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return this.LIZ.lambda$run$3(th);
                    }
                });
                LocalDNS localDNS8 = LocalDNS.this;
                localDNS8.notifyError(new AVMDLDNSInfo(localDNS8.mLocalDNSType, localDNS8.mHostname, (String) null, 0L, localDNS8.mId, localDNS8.mTaskType));
            }
        }

        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$run$3(Throwable th) {
            return String.format(Locale.US, "****end call local dns, end exception:%s host:%s", th, LocalDNS.this.mHostname);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$run$7(String str) {
            return String.format(Locale.US, "****end call local dns, suc iplist:%s host:%s", str, LocalDNS.this.mHostname);
        }
    }

    public static class MyRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final WeakReference<LocalDNS> mLocalDNSRef;

        public static /* synthetic */ String lambda$run$0() {
            return String.format(Locale.US, "----implement delayed check for local dns", new Object[0]);
        }

        public static /* synthetic */ String lambda$run$1() {
            return String.format(Locale.US, "****end implement delayed check for local dns, dns object null", new Object[0]);
        }

        public static /* synthetic */ String lambda$run$2() {
            return String.format(Locale.US, "****end implement delayed check cancel local dns,", new Object[0]);
        }

        @Override // java.lang.Runnable
        public void run() {
            AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxy
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return LocalDNS.MyRunnable.lambda$run$0();
                }
            });
            LocalDNS localDNS = this.mLocalDNSRef.get();
            if (localDNS == null) {
                AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxz
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return LocalDNS.MyRunnable.lambda$run$1();
                    }
                });
            } else if (!localDNS.mRet) {
                localDNS.cancel();
                AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy0
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return LocalDNS.MyRunnable.lambda$run$2();
                    }
                });
                localDNS.notifyError(new AVMDLDNSInfo(localDNS.mLocalDNSType, localDNS.mHostname, (String) null, 0L, localDNS.mId, -1));
            }
        }

        public MyRunnable(LocalDNS localDNS) {
            this.mLocalDNSRef = new WeakReference<>(localDNS);
        }
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void close() {
        super.close();
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$new$0() {
        return String.format(Locale.US, "host:%s, use LocalDNS type:%d", this.mHostname, Integer.valueOf(this.mLocalDNSType));
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void cancel() {
        if (this.mCancelled) {
            return;
        }
        this.mCancelled = true;
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    @Override // com.ss.mediakit.net.BaseDNS
    public void start() {
        try {
            this.mFuture = AVMDLThreadPool.addExecuteTask(new AnonymousClass1());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.loc51", "st", "java/lang/Exception", ProfileManager.VERSION);
            AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxo
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$start$1(e);
                }
            });
            notifyError(new AVMDLDNSInfo(this.mLocalDNSType, this.mHostname, (String) null, 0L, this.mId, this.mTaskType));
        }
        this.mHandler.postDelayed(new MyRunnable(this), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$start$1(Exception exc) {
        return String.format(Locale.US, "****end call local dns, exception:%s host:%s", exc, this.mHostname);
    }

    public LocalDNS(int i, String str, Handler handler, int i2) {
        super(str, handler, i2);
        this.mLocalDNSType = i;
        AVMDLLog.d("LocalDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxq
            @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
            public final String get() {
                return this.LIZ.lambda$new$0();
            }
        });
        AVMDLLog.d("LocalDNS", "DNS use LocalDNS");
    }
}
