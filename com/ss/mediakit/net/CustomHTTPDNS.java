package com.ss.mediakit.net;

import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.mediakit.net.CustomHTTPDNS;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.util.Locale;
import java.util.concurrent.Future;

/* loaded from: classes49.dex */
public class CustomHTTPDNS extends BaseDNS {
    public InetAddress[] mAddress;
    public Future mFuture;
    public boolean mRet;

    @Override // com.ss.mediakit.net.BaseDNS
    public boolean isRunning() {
        return this.mRet;
    }

    public static class MyRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final WeakReference<CustomHTTPDNS> mCustomHTTPDNSRef;

        public static /* synthetic */ String lambda$run$0() {
            return String.format(Locale.US, "----implement delayed check for custom httpdns", new Object[0]);
        }

        public static /* synthetic */ String lambda$run$1() {
            return String.format(Locale.US, "****end implement delayed check for custom httpdns, dns object null", new Object[0]);
        }

        public static /* synthetic */ String lambda$run$2() {
            return String.format(Locale.US, "****end implement delayed check cancel custom httpdns,", new Object[0]);
        }

        @Override // java.lang.Runnable
        public void run() {
            AVMDLLog.d("CustomHTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxh
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return CustomHTTPDNS.MyRunnable.lambda$run$0();
                }
            });
            CustomHTTPDNS customHTTPDNS = this.mCustomHTTPDNSRef.get();
            if (customHTTPDNS == null) {
                AVMDLLog.d("CustomHTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxi
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return CustomHTTPDNS.MyRunnable.lambda$run$1();
                    }
                });
            } else if (!customHTTPDNS.mRet) {
                customHTTPDNS.cancel();
                AVMDLLog.d("CustomHTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxj
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return CustomHTTPDNS.MyRunnable.lambda$run$2();
                    }
                });
                customHTTPDNS.notifyError(new AVMDLDNSInfo(4, customHTTPDNS.mHostname, (String) null, 0L, customHTTPDNS.mId, -1));
            }
        }

        public MyRunnable(CustomHTTPDNS customHTTPDNS) {
            this.mCustomHTTPDNSRef = new WeakReference<>(customHTTPDNS);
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

    /* renamed from: com.ss.mediakit.net.CustomHTTPDNS$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$run$0() {
            Locale locale = Locale.US;
            Object[] objArr = new Object[2];
            int i = 0;
            objArr[0] = CustomHTTPDNS.this.mHostname;
            if (AVMDLDNSParser.mCustomHttpDNSParser != null) {
                i = 1;
            }
            objArr[1] = Integer.valueOf(i);
            return String.format(locale, "----call custom httpdns, host:%s custom parser:%d", objArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$run$1() {
            return String.format(Locale.US, "****end call custom httpdns, result null or iplist null host:%s", CustomHTTPDNS.this.mHostname);
        }

        public static /* synthetic */ String lambda$run$2() {
            return String.format(Locale.US, "****default expiredtime:%d force expiredtime:%d ", Integer.valueOf(AVMDLDNSParser.mGlobalDefaultExpiredTime), Integer.valueOf(AVMDLDNSParser.mGlobalForceExpiredTime));
        }

        @Override // java.lang.Runnable
        public void run() {
            AVMDLCustomHTTPDNSParserResult host;
            long j;
            AVMDLLog.d("CustomHTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxk
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$run$0();
                }
            });
            AVMDLCustomHTTPDNSParser aVMDLCustomHTTPDNSParser = AVMDLDNSParser.mCustomHttpDNSParser;
            if (aVMDLCustomHTTPDNSParser != null) {
                host = aVMDLCustomHTTPDNSParser.parseHost(CustomHTTPDNS.this.mHostname);
            } else {
                host = null;
            }
            CustomHTTPDNS.this.mRet = true;
            if (host != null && !TextUtils.isEmpty(host.mIPList)) {
                AVMDLLog.d("CustomHTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxm
                    @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                    public final String get() {
                        return CustomHTTPDNS.AnonymousClass1.lambda$run$2();
                    }
                });
                int i = AVMDLDNSParser.mGlobalForceExpiredTime;
                if (i > 0) {
                    j = i;
                } else {
                    j = host.mTTL;
                }
                AVMDLDNSInfo aVMDLDNSInfo = new AVMDLDNSInfo(4, CustomHTTPDNS.this.mHostname, host.mIPList, System.currentTimeMillis() + (j * 1000), CustomHTTPDNS.this.mId, -1);
                IPCache.getInstance().put(CustomHTTPDNS.this.mHostname, aVMDLDNSInfo);
                CustomHTTPDNS.this.notifySuccess(aVMDLDNSInfo);
                if (AVMDLLog.isLogLevelEnabled(1)) {
                    final String str = host.mIPList;
                    AVMDLLog.d("CustomHTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxn
                        @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                        public final String get() {
                            return this.LIZ.lambda$run$3(str);
                        }
                    });
                    return;
                }
                return;
            }
            AVMDLLog.d("CustomHTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxl
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$run$1();
                }
            });
            CustomHTTPDNS customHTTPDNS = CustomHTTPDNS.this;
            customHTTPDNS.notifyError(new AVMDLDNSInfo(4, customHTTPDNS.mHostname, (String) null, 0L, customHTTPDNS.mId, customHTTPDNS.mTaskType));
        }

        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ String lambda$run$3(String str) {
            return String.format(Locale.US, "****end call custom httpdns, suc iplist:%s host:%s", str, CustomHTTPDNS.this.mHostname);
        }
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
            CatcherTrace.reportThrowable(e, "c.s.mediakit.ne.CustomHTTPDNS", "st", "java/lang/Exception", ProfileManager.VERSION);
            AVMDLLog.d("CustomHTTPDNS", new AVMDLLog.LogMessageSupplier() { // from class: X.1Hxg
                @Override // com.ss.mediakit.medialoader.AVMDLLog.LogMessageSupplier
                public final String get() {
                    return this.LIZ.lambda$start$0(e);
                }
            });
            notifyError(new AVMDLDNSInfo(4, this.mHostname, (String) null, 0L, this.mId, this.mTaskType));
        }
        this.mHandler.postDelayed(new MyRunnable(this), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$start$0(Exception exc) {
        return String.format(Locale.US, "****end call custom httpdns, exception:%s host:%s", exc, this.mHostname);
    }

    public CustomHTTPDNS(String str, Handler handler, int i) {
        super(str, handler, i);
    }
}
