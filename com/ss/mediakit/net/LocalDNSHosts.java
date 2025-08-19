package com.ss.mediakit.net;

import android.os.Handler;
import android.text.TextUtils;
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
import com.ss.mediakit.net.LocalDNSHosts;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.Locale;
import java.util.concurrent.Future;

/* loaded from: classes49.dex */
public class LocalDNSHosts {
    public InetAddress[] mAddress;
    public boolean mCancelled;
    public Future mFuture;
    public Handler mHandler;
    public String[] mHosts;
    public String mId;
    public AVMDLNetClient mNetClient;
    public boolean mRet;

    public boolean isRunning() {
        return this.mRet;
    }

    public static class MyRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final WeakReference<LocalDNSHosts> mLocalDNSRef;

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
            AVMDLLog.d("BatchParseLocalDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy5
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return LocalDNSHosts.MyRunnable.lambda$run$0();
                }
            });
            LocalDNSHosts localDNSHosts = this.mLocalDNSRef.get();
            if (localDNSHosts == null) {
                AVMDLLog.d("BatchParseLocalDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy6
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return LocalDNSHosts.MyRunnable.lambda$run$1();
                    }
                });
            } else if (!localDNSHosts.mRet) {
                localDNSHosts.cancel();
                AVMDLLog.d("BatchParseLocalDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy7
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return LocalDNSHosts.MyRunnable.lambda$run$2();
                    }
                });
            }
        }

        public MyRunnable(LocalDNSHosts localDNSHosts) {
            this.mLocalDNSRef = new WeakReference<>(localDNSHosts);
        }
    }

    public void close() {
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    /* renamed from: com.ss.mediakit.net.LocalDNSHosts$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;

        /* renamed from: com_ss_mediakit_net_LocalDNSHosts$1_-44266740_java_net_InetAddress_getHostAddress, reason: not valid java name */
        public static String m1034x1ebe4df0(InetAddress inetAddress) {
            if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                return inetAddress.getHostAddress();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                return inetAddress.getHostAddress();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
            extraInfo.setHashTokenValue(-44266740);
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

        public static /* synthetic */ String lambda$run$2() {
            return String.format(Locale.US, "****default expiredtime:%d force expiredtime:%d ", Integer.valueOf(AVMDLDNSParser.mGlobalDefaultExpiredTime), Integer.valueOf(AVMDLDNSParser.mGlobalForceExpiredTime));
        }

        @Override // java.lang.Runnable
        public void run() {
            AVMDLLog.d("BatchParseLocalDNSHosts", "----call local dns batch parse");
            int i = 0;
            while (true) {
                LocalDNSHosts localDNSHosts = LocalDNSHosts.this;
                String[] strArr = localDNSHosts.mHosts;
                if (i < strArr.length) {
                    if (!TextUtils.isEmpty(strArr[i])) {
                        try {
                            LocalDNSHosts localDNSHosts2 = LocalDNSHosts.this;
                            localDNSHosts2.mAddress = InetAddress.getAllByName(localDNSHosts2.mHosts[i]);
                            final String strRelease = "";
                            int i2 = 0;
                            while (true) {
                                InetAddress[] inetAddressArr = LocalDNSHosts.this.mAddress;
                                if (i2 >= inetAddressArr.length) {
                                    break;
                                }
                                String strM1034x1ebe4df0 = m1034x1ebe4df0(inetAddressArr[i2]);
                                if (!TextUtils.isEmpty(strM1034x1ebe4df0)) {
                                    if (TextUtils.isEmpty(strRelease)) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(strRelease);
                                        sb.append(strM1034x1ebe4df0);
                                        strRelease = StringBuilderCache.release(sb);
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(strRelease);
                                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        sb2.append(strM1034x1ebe4df0);
                                        strRelease = StringBuilderCache.release(sb2);
                                    }
                                }
                                i2++;
                            }
                            if (AVMDLLog.isLogLevelEnabled(1)) {
                                final String str = LocalDNSHosts.this.mHosts[i];
                                AVMDLLog.d("BatchParseLocalDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy3
                                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                    public final String get() {
                                        return LocalDNSHosts.AnonymousClass1.lambda$run$1(str, strRelease);
                                    }
                                });
                            }
                            if (!TextUtils.isEmpty(strRelease)) {
                                AVMDLLog.d("BatchParseLocalDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy4
                                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                    public final String get() {
                                        return LocalDNSHosts.AnonymousClass1.lambda$run$2();
                                    }
                                });
                                int i3 = AVMDLDNSParser.mGlobalForceExpiredTime;
                                if (i3 <= 0) {
                                    i3 = AVMDLDNSParser.mGlobalDefaultExpiredTime;
                                }
                                IPCache.getInstance().put(LocalDNSHosts.this.mHosts[i], new AVMDLDNSInfo(0, LocalDNSHosts.this.mHosts[i], strRelease, (i3 * 1000) + System.currentTimeMillis(), LocalDNSHosts.this.mId, -1));
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.mediakit.ne.LocalDNSHosts$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            if (AVMDLLog.isLogLevelEnabled(1)) {
                                final String str2 = LocalDNSHosts.this.mHosts[i];
                                AVMDLLog.d("BatchParseLocalDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy2
                                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                                    public final String get() {
                                        return LocalDNSHosts.AnonymousClass1.lambda$run$0(str2, th);
                                    }
                                });
                            }
                        }
                    }
                    i++;
                } else {
                    localDNSHosts.mRet = true;
                    AVMDLLog.d("BatchParseLocalDNSHosts", "****end call local dns batch parse");
                    return;
                }
            }
        }

        public AnonymousClass1() {
        }

        public static /* synthetic */ String lambda$run$0(String str, Throwable th) {
            return String.format(Locale.US, "host:%s pasrse err:%s", str, th.getMessage());
        }

        public static /* synthetic */ String lambda$run$1(String str, String str2) {
            return String.format(Locale.US, "host:%s pasrse suc result:%s", str, str2);
        }
    }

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

    public void start() {
        try {
            this.mFuture = AVMDLThreadPool.addExecuteTask(new AnonymousClass1());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.LocalDNSHosts", "st", "java/lang/Exception", ProfileManager.VERSION);
            AVMDLLog.d("BatchParseLocalDNSHosts", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hy1
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return LocalDNSHosts.lambda$start$0(e);
                }
            });
        }
        this.mHandler.postDelayed(new MyRunnable(this), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public static /* synthetic */ String lambda$start$0(Exception exc) {
        return String.format(Locale.US, "****end call local dns, exception:%s", exc);
    }

    public LocalDNSHosts(String[] strArr, Handler handler) {
        this.mHosts = strArr;
        this.mHandler = handler;
    }
}
