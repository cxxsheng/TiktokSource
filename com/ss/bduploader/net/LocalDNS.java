package com.ss.bduploader.net;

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
import com.ss.bduploader.BDUploadLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.concurrent.Future;

/* loaded from: classes41.dex */
public class LocalDNS extends BaseDNS {
    public InetAddress[] mAddress;
    public Future mFuture;
    public boolean mRet;

    @Override // com.ss.bduploader.net.BaseDNS
    public boolean isRunning() {
        return this.mRet;
    }

    @Override // com.ss.bduploader.net.BaseDNS
    public void close() {
        super.close();
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
            this.mFuture = null;
        }
    }

    @Override // com.ss.bduploader.net.BaseDNS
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

    public static class MyRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final WeakReference<LocalDNS> mLocalDNSRef;

        @Override // java.lang.Runnable
        public void run() {
            BDUploadLog.d("LocalDNS", String.format("----implement delayed check for local dns", new Object[0]));
            LocalDNS localDNS = this.mLocalDNSRef.get();
            if (localDNS == null) {
                BDUploadLog.d("LocalDNS", String.format("****end implement delayed check for local dns, dns object null", new Object[0]));
            } else if (!localDNS.mRet) {
                localDNS.cancel();
                BDUploadLog.d("LocalDNS", String.format("****end implement delayed check cancel local dns,", new Object[0]));
                localDNS.notifyError(new BDUploadDNSInfo(0, localDNS.mHostname, null, 0L, localDNS.mId));
            }
        }

        public MyRunnable(LocalDNS localDNS) {
            this.mLocalDNSRef = new WeakReference<>(localDNS);
        }
    }

    @Override // com.ss.bduploader.net.BaseDNS
    public void start() {
        try {
            this.mFuture = BDUploadThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.bduploader.net.LocalDNS.1
                public CallbackRunnable _d_p;

                /* renamed from: com_ss_bduploader_net_LocalDNS$1_-1522890053_java_net_InetAddress_getHostAddress, reason: not valid java name */
                public static String m1008x974bc4a1(InetAddress inetAddress) {
                    if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                        return inetAddress.getHostAddress();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                        return inetAddress.getHostAddress();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                    extraInfo.setHashTokenValue(-1522890053);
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

                @Override // java.lang.Runnable
                public void run() {
                    BDUploadLog.d("LocalDNS", String.format("----call local dns, host:%s", LocalDNS.this.mHostname));
                    try {
                        LocalDNS localDNS = LocalDNS.this;
                        localDNS.mAddress = InetAddress.getAllByName(localDNS.mHostname);
                        LocalDNS localDNS2 = LocalDNS.this;
                        localDNS2.mRet = true;
                        if (localDNS2.mAddress == null) {
                            BDUploadLog.d("LocalDNS", String.format("****end call local dns, not get address host:%s", localDNS2.mHostname));
                            LocalDNS localDNS3 = LocalDNS.this;
                            localDNS3.notifyError(new BDUploadDNSInfo(0, localDNS3.mHostname, null, 0L, localDNS3.mId));
                            return;
                        }
                        String strRelease = "";
                        int i = 0;
                        while (true) {
                            InetAddress[] inetAddressArr = LocalDNS.this.mAddress;
                            if (i >= inetAddressArr.length) {
                                break;
                            }
                            String strM1008x974bc4a1 = m1008x974bc4a1(inetAddressArr[i]);
                            if (!TextUtils.isEmpty(strM1008x974bc4a1)) {
                                if (TextUtils.isEmpty(strRelease)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strRelease);
                                    sb.append(strM1008x974bc4a1);
                                    strRelease = StringBuilderCache.release(sb);
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strRelease);
                                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    sb2.append(strM1008x974bc4a1);
                                    strRelease = StringBuilderCache.release(sb2);
                                }
                            }
                            i++;
                        }
                        if (TextUtils.isEmpty(strRelease)) {
                            BDUploadLog.d("LocalDNS", String.format("****end call local dns, iplist null host:%s", LocalDNS.this.mHostname));
                            LocalDNS localDNS4 = LocalDNS.this;
                            localDNS4.notifyError(new BDUploadDNSInfo(0, localDNS4.mHostname, null, 0L, localDNS4.mId));
                        } else {
                            BDUploadLog.d("LocalDNS", String.format("****end call local dns, suc iplist:%s host:%s", strRelease, LocalDNS.this.mHostname));
                            BDUploadDNSInfo bDUploadDNSInfo = new BDUploadDNSInfo(0, LocalDNS.this.mHostname, strRelease, System.currentTimeMillis() + (BDUploadDNSParser.mGlobalDefaultExpiredTime * 1000), LocalDNS.this.mId);
                            IPCache.getInstance().put(LocalDNS.this.mHostname, bDUploadDNSInfo);
                            LocalDNS.this.notifySuccess(bDUploadDNSInfo);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.bdu.ne.LocalDNS$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        LocalDNS localDNS5 = LocalDNS.this;
                        localDNS5.mRet = true;
                        BDUploadLog.d("LocalDNS", String.format("****end call local dns, end exception:%s host:%s", th, localDNS5.mHostname));
                        LocalDNS localDNS6 = LocalDNS.this;
                        localDNS6.notifyError(new BDUploadDNSInfo(0, localDNS6.mHostname, null, 0L, localDNS6.mId));
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.ne.loc51", "st", "java/lang/Exception", ProfileManager.VERSION);
            BDUploadLog.d("LocalDNS", String.format("****end call local dns, exception:%s host:%s", e, this.mHostname));
            notifyError(new BDUploadDNSInfo(0, this.mHostname, null, 0L, this.mId));
        }
        this.mHandler.postDelayed(new MyRunnable(this), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public LocalDNS(String str, Handler handler) {
        super(str, handler);
    }
}
