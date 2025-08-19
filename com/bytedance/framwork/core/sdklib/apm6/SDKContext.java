package com.bytedance.framwork.core.sdklib.apm6;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.http.DefaultHttpService;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IHttpService;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class SDKContext {
    public static Map<String, String> commonParams;
    public static volatile Context context;
    public static boolean debugMode;
    public static final ConcurrentHashMap<Long, JSONObject> headers = new ConcurrentHashMap<>();
    public static volatile boolean isReportEnable = false;
    public static FileLock lock;

    public static Context getContext() {
        return context;
    }

    public static boolean isDebugMode() {
        return debugMode;
    }

    public static synchronized JSONObject getHeader() {
        ConcurrentHashMap<Long, JSONObject> concurrentHashMap = headers;
        Iterator<Long> it = concurrentHashMap.keySet().iterator();
        if (it.hasNext()) {
            return concurrentHashMap.get(it.next());
        }
        return null;
    }

    public static Map<String, String> getCommonParams() {
        if (!TextUtils.isEmpty(commonParams.get("device_id"))) {
            return commonParams;
        }
        Iterator<Long> it = headers.keySet().iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = headers.get(it.next());
            if (jSONObject != null) {
                try {
                    Long.parseLong(jSONObject.optString("device_id"));
                    commonParams.put("device_id", jSONObject.optString("device_id"));
                    break;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.SDKContext", "gcomp", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        return commonParams;
    }

    public static synchronized boolean isReportEnableInCurProcess() {
        if (isReportEnable) {
            return true;
        }
        FileChannel channel = null;
        try {
            File lockFile = DiskEnvironmentHelper.getLockFile();
            if (!lockFile.exists()) {
                lockFile.createNewFile();
            }
            channel = new RandomAccessFile(lockFile, "rw").getChannel();
            if (channel != null) {
                FileLock fileLockTryLock = channel.tryLock();
                lock = fileLockTryLock;
                if (fileLockTryLock != null) {
                    isReportEnable = fileLockTryLock.isValid();
                }
            }
            boolean z = isReportEnable;
            if (channel != null && !isReportEnable) {
                try {
                    channel.close();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.SDKContext", "isReportEnableInCurProcess", "java/io/IOException", ProfileManager.VERSION);
                }
            }
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.SDKContext", "isReportEnableInCurProcess", "java/lang/Throwable", ProfileManager.VERSION);
            if (channel != null && !isReportEnable) {
                try {
                    channel.close();
                    return false;
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.framwork.co.sdklib.apm6.SDKContext", "isReportEnableInCurProcess", "java/io/IOException", ProfileManager.VERSION);
                    return false;
                }
            }
            return false;
        }
    }

    public static void setDebugMode(boolean z) {
        debugMode = z;
    }

    public static synchronized void setContext(Context context2) {
        if (context != null) {
            return;
        }
        context = context2;
    }

    public static synchronized JSONObject getHeaderInfo(long j) {
        return headers.get(Long.valueOf(j));
    }

    public static void setCommonParams(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            if (commonParams == null) {
                commonParams = new HashMap();
            }
            commonParams.putAll(map);
            commonParams.remove("aid");
        }
    }

    public static synchronized void setHeader(String str, JSONObject jSONObject) {
        try {
            headers.put(Long.valueOf(Long.parseLong(str)), jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.SDKContext", "setHeader", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("APM-SDK", "setHeader", e);
        }
    }

    public static HttpResponse doPost(String str, Map<String, String> map, byte[] bArr) {
        IHttpService iHttpService = (IHttpService) ServiceManager.getService(IHttpService.class);
        if (iHttpService != null) {
            return iHttpService.doPost(str, bArr, map);
        }
        return DefaultHttpService.doPost(str, bArr, map);
    }
}
