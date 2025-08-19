package com.ss.bduploader;

import X.C0HT0;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.bduploader.BDUploadUtil;
import com.ss.bduploader.logupload.VideoEventEngineUploader;
import com.ss.bduploader.net.BDUploadThreadPool;
import com.ss.bduploader.util.BDUrlDispatchInterface;
import com.ss.mediakit.vcnlib.VcnlibloadWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class BDUploadUtil {
    public static String DiskResumeConfigDir = "DiskResumeConfigDir";
    public static String RetryStatesInfoDir = "RetryStatesInfoDir";
    public static String SpeedTestcontextDir = "SpeedTestcontextDir";
    public static Boolean mEnableDisaptch;
    public static Boolean mEnableNativeLog;
    public static volatile boolean mIsLibraryLoaded;
    public static volatile boolean mIsXQuicLoaded;
    public static volatile BDLibraryLoaderProxy mProxy;
    public static volatile String mServerIP;
    public static volatile long mServerIPTime;
    public static String sdkConfigDir;
    public static final ReentrantLock mLock = new ReentrantLock();
    public static VideoEventEngineUploader eventEngineUploader = null;
    public static BDUrlDispatchInterface urlDispatch = null;

    public static String com_ss_bduploader_BDUploadUtil_986199006_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(986199006);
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

    public static boolean loadVcn() {
        VcnlibloadWrapper.tryLoadVcnlib();
        VcnlibloadWrapper.tryLoadVcnverifylib();
        return true;
    }

    public static synchronized boolean xquicAvalilable() {
        return mIsXQuicLoaded;
    }

    static {
        Boolean bool = Boolean.FALSE;
        mEnableDisaptch = bool;
        mEnableNativeLog = bool;
    }

    public static synchronized String getDNSServerIP() {
        if (SystemClock.elapsedRealtime() - mServerIPTime >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            BDUploadThreadPool.addExecuteTask(new Runnable() { // from class: X.0HKE
                @Override // java.lang.Runnable
                public final void run() throws UnknownHostException {
                    BDUploadUtil.lambda$getDNSServerIP$0();
                }
            });
        }
        return mServerIP;
    }

    public static /* synthetic */ void lambda$getDNSServerIP$0() throws UnknownHostException {
        try {
            InetAddress byName = InetAddress.getByName("whoami.akamai.net");
            if (byName != null) {
                mServerIP = com_ss_bduploader_BDUploadUtil_986199006_java_net_InetAddress_getHostAddress(byName);
                mServerIPTime = SystemClock.elapsedRealtime();
            }
        } catch (UnknownHostException e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.bdu1", "lam2dnsser1ip$", "java/net/UnknownHostException", ProfileManager.VERSION);
        }
    }

    public static synchronized void updateDNSServerIP() {
        if (SystemClock.elapsedRealtime() - mServerIPTime < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return;
        }
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.ss.bduploader.BDUploadUtil.1
            public CallbackRunnable _d_p;

            public static String com_ss_bduploader_BDUploadUtil$1_659978992_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
                if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                    return inetAddress.getHostAddress();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                    return inetAddress.getHostAddress();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(659978992);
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
            public void run() throws UnknownHostException {
                try {
                    InetAddress byName = InetAddress.getByName("whoami.akamai.net");
                    if (byName != null) {
                        BDUploadUtil.mServerIP = com_ss_bduploader_BDUploadUtil$1_659978992_java_net_InetAddress_getHostAddress(byName);
                        BDUploadUtil.mServerIPTime = SystemClock.elapsedRealtime();
                    }
                } catch (UnknownHostException e) {
                    CatcherTrace.reportThrowable(e, "c.s.bdu.BDUploadUtil$1", "ru", "java/net/UnknownHostException", ProfileManager.VERSION);
                }
            }
        }));
    }

    public static boolean loadLibrary() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (mProxy == null) {
            return true;
        }
        if (mProxy != null && !mIsLibraryLoaded) {
            boolean zLIZ = C0HT0.LIZ();
            boolean zLoadLibrary = mProxy.loadLibrary("ttopenssl");
            if (!zLIZ && !zLoadLibrary) {
                z = false;
            } else {
                z = true;
            }
            mProxy.loadLibrary("vcn");
            mProxy.loadLibrary("vcnverify");
            boolean zLoadLibrary2 = mProxy.loadLibrary("xquic");
            boolean zLoadLibrary3 = mProxy.loadLibrary("xquicclient");
            boolean zLoadLibrary4 = mProxy.loadLibrary("bdvideouploader");
            if (zLoadLibrary2 && zLoadLibrary3) {
                z2 = true;
            } else {
                z2 = false;
            }
            mIsXQuicLoaded = z2;
            if (!z || !zLoadLibrary4) {
                z3 = false;
            }
            mIsLibraryLoaded = z3;
        }
        return mIsLibraryLoaded;
    }

    public static void setDispatchImp(BDUrlDispatchInterface bDUrlDispatchInterface) {
        urlDispatch = bDUrlDispatchInterface;
    }

    public static void setEnableDispatch(Boolean bool) {
        mEnableDisaptch = bool;
    }

    public static void setEnableNativeLog(Boolean bool) {
        mEnableNativeLog = bool;
    }

    public static void setVideoEventUpload(VideoEventEngineUploader videoEventEngineUploader) {
        eventEngineUploader = videoEventEngineUploader;
    }

    public static void setSDKConfigDir(String str) {
        String str2 = sdkConfigDir;
        if (str2 != null && str2.length() > 0) {
            return;
        }
        sdkConfigDir = str;
    }

    public static Map<String, String> jsonToHashMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String strValueOf = String.valueOf(itKeys.next());
            map.put(strValueOf, jSONObject.optString(strValueOf));
        }
        return map;
    }

    public static void setLoadProxy(BDLibraryLoaderProxy bDLibraryLoaderProxy) {
        ReentrantLock reentrantLock = mLock;
        reentrantLock.lock();
        if (bDLibraryLoaderProxy != null) {
            try {
                mProxy = bDLibraryLoaderProxy;
            } catch (Throwable th) {
                mLock.unlock();
                throw th;
            }
        }
        reentrantLock.unlock();
    }

    public static int createDir(String str) {
        File file = new File(str);
        if (file.exists()) {
            return 1;
        }
        String str2 = File.separator;
        if (!str.endsWith(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            StringBuilderCache.release(sb);
        }
        if (file.mkdirs()) {
            return 1;
        }
        return -1;
    }

    public static synchronized boolean initInternal(StringBuffer stringBuffer) {
        boolean z;
        if (!loadLibrary()) {
            return false;
        }
        if (mProxy != null) {
            z = true;
        } else {
            z = false;
        }
        if (systemLoadInit(z, stringBuffer) != 1) {
            return false;
        }
        return true;
    }

    public static JSONObject mapToJSON(Map<String, Object> map) throws JSONException {
        if (map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put(str, obj);
                }
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.bdu1", "matjson", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String mapToString(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put(str, obj);
                }
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.bdu.bdu1", "matstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:7|(2:27|8)|14|25|15) */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.bdu.bdu1", "sysloin", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r8.append(r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.bdu.bdu1", "sysloin", "java/lang/UnsatisfiedLinkError", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r8.append(r0.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int systemLoadInit(boolean r7, java.lang.StringBuffer r8) {
        /*
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "java/lang/UnsatisfiedLinkError"
            java.lang.String r4 = "1"
            java.lang.String r3 = "sysloin"
            java.lang.String r2 = "c.s.bdu.bdu1"
            boolean r0 = com.ss.bduploader.BDUploadUtil.mIsLibraryLoaded
            r1 = 1
            if (r0 == 0) goto L11
            return r1
        L11:
            com.ss.bduploader.BDUploadUtil.mIsLibraryLoaded = r7
            boolean r0 = com.ss.bduploader.BDUploadUtil.mIsLibraryLoaded
            if (r0 != 0) goto L59
            X.C0HT0.LIZ()
            com.ss.mediakit.vcnlib.VcnlibloadWrapper.tryLoadVcnlib()
            com.ss.mediakit.vcnlib.VcnlibloadWrapper.tryLoadVcnverifylib()
            java.lang.String r0 = "xquic"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r0)     // Catch: java.lang.Throwable -> L2e java.lang.UnsatisfiedLinkError -> L33
            java.lang.String r0 = "xquicclient"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r0)     // Catch: java.lang.Throwable -> L2e java.lang.UnsatisfiedLinkError -> L33
            r0 = 1
            goto L38
        L2e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r4)
            goto L37
        L33:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
        L37:
            r0 = 0
        L38:
            com.ss.bduploader.BDUploadUtil.mIsXQuicLoaded = r0
            java.lang.String r0 = "bdvideouploader"
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(r0)     // Catch: java.lang.Throwable -> L42 java.lang.UnsatisfiedLinkError -> L4e
            com.ss.bduploader.BDUploadUtil.mIsLibraryLoaded = r1     // Catch: java.lang.Throwable -> L42 java.lang.UnsatisfiedLinkError -> L4e
            goto L59
        L42:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r4)
            java.lang.String r0 = r0.toString()
            r8.append(r0)
            goto L59
        L4e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r5, r4)
            java.lang.String r0 = r0.toString()
            r8.append(r0)
        L59:
            boolean r0 = com.ss.bduploader.BDUploadUtil.mIsLibraryLoaded
            if (r0 != 0) goto L5f
            r0 = -1
            return r0
        L5f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bduploader.BDUploadUtil.systemLoadInit(boolean, java.lang.StringBuffer):int");
    }
}
