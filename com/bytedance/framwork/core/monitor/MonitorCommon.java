package com.bytedance.framwork.core.monitor;

import X.C1285360jRb;
import X.C445540HSj;
import X.C629902Ra;
import X.C713202jf;
import X.InterfaceC1286490jTQ;
import X.InterfaceC1286640jTf;
import X.InterfaceC1286650jTg;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.alog.IALogActiveUploadObserver;
import com.bytedance.apm.config.ApmStartConfig;
import com.bytedance.apm.core.IDynamicParams;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.FileUtils;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MonitorCommon {
    public static final MonitorCommon sInstance = new MonitorCommon();
    public static volatile InterfaceC1286650jTg sAlogUploadStrategy = new C629902Ra();

    public interface IGetCommonParams {
        Map<String, String> getCommonParams();

        String getSessionId();

        long getUid();
    }

    public static MonitorCommon getInstance() {
        if (ApmDelegate.getInstance().isConfigReady()) {
            return sInstance;
        }
        return null;
    }

    public static void setStopWhenInBackground(boolean z) {
        ApmContext.setStopWhenBackground(z);
    }

    public static void setConfigUrl(List<String> list) {
        if (!ListUtils.isEmpty(list)) {
            ApmDelegate.getInstance().setConfigUrlCompat(list);
        }
    }

    public static void setDefaultReportUrlList(List<String> list) {
        if (!ListUtils.isEmpty(list)) {
            ApmDelegate.getInstance().setDefaultLogReportUrlsCompat(list);
        }
    }

    public static C1285360jRb buildUploadRequest(List<String> list) {
        String strLIZ;
        C1285360jRb c1285360jRb = new C1285360jRb();
        JSONObject header = ApmContext.getHeader();
        if (header != null) {
            c1285360jRb.LIZIZ = header.optString("aid");
            c1285360jRb.LIZ = header.optString("device_id");
        }
        ApmContext.getContext();
        if (C713202jf.LIZ().contains(Constants.COLON_SEPARATOR)) {
            ApmContext.getContext();
            strLIZ = C713202jf.LIZ();
        } else {
            strLIZ = "main";
        }
        c1285360jRb.LIZJ = strLIZ;
        c1285360jRb.LIZLLL = list;
        c1285360jRb.LJ = header;
        return c1285360jRb;
    }

    public static boolean checkParamsForUploadRequest(C1285360jRb c1285360jRb) {
        List<String> list;
        if (!TextUtils.isEmpty(c1285360jRb.LIZIZ) && !TextUtils.isEmpty(c1285360jRb.LIZ) && !TextUtils.isEmpty(c1285360jRb.LIZJ) && (list = c1285360jRb.LIZLLL) != null && list.size() != 0) {
            return true;
        }
        return false;
    }

    public static String getZipFileName(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf == -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".zip");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str.substring(0, iLastIndexOf));
        sb2.append(".zip");
        return StringBuilderCache.release(sb2);
    }

    public static void setExceptionUploadUrl(String str) {
        if (!ApmDelegate.getInstance().isStarted()) {
            ExceptionMonitor.setUploadUrl(str);
        }
        if (!TextUtils.isEmpty(str)) {
            ApmDelegate.getInstance().setExceptionLogReportUrlsCompat(Arrays.asList(str));
        }
    }

    public static String zipUploadFile(List<String> list) throws Throwable {
        File file = new File(list.get(0));
        File file2 = new File(file.getParent(), getZipFileName(file.getName()));
        if (file2.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
        }
        try {
            FileUtils.compress(file2.getAbsolutePath(), (String[]) list.toArray(new String[0]));
            return file2.getAbsolutePath();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.mon.MonitorCommon", "zipUploadFile", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public boolean addHeaderInfo(String str, String str2) {
        return ApmContext.extendHeader(str, str2);
    }

    public static boolean Init(Context context, JSONObject jSONObject, IGetCommonParams iGetCommonParams) {
        return init(context, jSONObject, iGetCommonParams);
    }

    public static boolean init(Context context, JSONObject jSONObject, final IGetCommonParams iGetCommonParams) {
        ApmDelegate apmDelegate = ApmDelegate.getInstance();
        ApmStartConfig.Builder builder = ApmStartConfig.builder();
        builder.LIZIZ(jSONObject);
        builder.dynamicParams(new IDynamicParams() { // from class: com.bytedance.framwork.core.monitor.MonitorCommon.1
            @Override // com.bytedance.apm.core.IDynamicParams
            public Map<String, String> getCommonParams() {
                IGetCommonParams iGetCommonParams2 = iGetCommonParams;
                if (iGetCommonParams2 == null) {
                    return Collections.emptyMap();
                }
                return iGetCommonParams2.getCommonParams();
            }

            @Override // com.bytedance.apm.core.IDynamicParams
            public String getSessionId() {
                IGetCommonParams iGetCommonParams2 = iGetCommonParams;
                if (iGetCommonParams2 == null) {
                    return "";
                }
                return iGetCommonParams2.getSessionId();
            }

            @Override // com.bytedance.apm.core.IDynamicParams
            public long getUid() {
                IGetCommonParams iGetCommonParams2 = iGetCommonParams;
                if (iGetCommonParams2 == null) {
                    return 0L;
                }
                return iGetCommonParams2.getUid();
            }
        });
        apmDelegate.start(builder.build());
        return true;
    }

    public static void activeUploadAlog(String str, long j, long j2, String str2, IALogActiveUploadObserver iALogActiveUploadObserver) {
        ApmAgent.activeUploadAlog(str, j, j2, str2, iALogActiveUploadObserver, null);
    }

    public static void activeUploadAlog(String str, long j, long j2, String str2, InterfaceC1286640jTf interfaceC1286640jTf) {
        AsyncEventManager.getInstance().submitTask(new Runnable(str, j, j2, str2, interfaceC1286640jTf) { // from class: com.bytedance.framwork.core.monitor.MonitorCommon.2
            public CallbackRunnable _d_p;
            public final /* synthetic */ InterfaceC1286640jTf val$aLogCrashObserver;
            public final /* synthetic */ String val$alogFilesDir;
            public final /* synthetic */ long val$endTime;
            public final /* synthetic */ String val$scene;
            public final /* synthetic */ long val$startTime;

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                MonitorCommon.tryUploadAlog(this.val$alogFilesDir, this.val$startTime, this.val$endTime, this.val$scene, null);
            }
        });
    }

    public static void tryUploadAlog(String str, long j, long j2, String str2, InterfaceC1286640jTf interfaceC1286640jTf) throws Throwable {
        if (ApmContext.getContext() == null || TextUtils.isEmpty(str) || !new File(str).exists()) {
            return;
        }
        if (interfaceC1286640jTf != null) {
            interfaceC1286640jTf.flushAlogDataToFile();
        }
        activeUploadAlogInternal(str, j, j2, str2, null);
    }

    public static void activeUploadAlogInternal(String str, long j, long j2, String str2, InterfaceC1286490jTQ interfaceC1286490jTQ) throws Throwable {
        List listLIZ;
        boolean zLIZ;
        if (sAlogUploadStrategy != null) {
            InterfaceC1286650jTg interfaceC1286650jTg = sAlogUploadStrategy;
            ApmContext.getContext();
            listLIZ = interfaceC1286650jTg.LIZ(str, j, j2);
        } else {
            listLIZ = null;
        }
        if (!ListUtils.isEmpty(listLIZ)) {
            C1285360jRb c1285360jRbBuildUploadRequest = buildUploadRequest(listLIZ);
            if (!checkParamsForUploadRequest(c1285360jRbBuildUploadRequest)) {
                ApmAgent.monitorStatusRate("apm_event_stats_alog_fail", 5, null);
                if (interfaceC1286490jTQ != null) {
                    interfaceC1286490jTQ.LIZ(null, false);
                    return;
                }
                return;
            }
            String strZipUploadFile = zipUploadFile(c1285360jRbBuildUploadRequest.LIZLLL);
            if (TextUtils.isEmpty(strZipUploadFile)) {
                zLIZ = C445540HSj.LIZ(c1285360jRbBuildUploadRequest.LIZIZ, c1285360jRbBuildUploadRequest.LIZ, c1285360jRbBuildUploadRequest.LIZJ, c1285360jRbBuildUploadRequest.LIZLLL, str2, c1285360jRbBuildUploadRequest.LJ, null);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(strZipUploadFile);
                zLIZ = C445540HSj.LIZ(c1285360jRbBuildUploadRequest.LIZIZ, c1285360jRbBuildUploadRequest.LIZ, c1285360jRbBuildUploadRequest.LIZJ, arrayList, str2, c1285360jRbBuildUploadRequest.LJ, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strZipUploadFile));
            }
            if (interfaceC1286490jTQ != null) {
                interfaceC1286490jTQ.LIZ(null, zLIZ);
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("e_dir", str);
            jSONObject.put("e_start_time", j);
            jSONObject.put("e_end_time", j2);
            File file = new File(str);
            if (file.exists() && file.listFiles() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("[");
                File[] fileArrListFiles = file.listFiles();
                for (File file2 : fileArrListFiles) {
                    sb.append(file2.getName());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append("]");
                jSONObject.put("e_file", sb.toString());
            } else {
                jSONObject.put("e_file", "null");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.mon.MonitorCommon", "activeUploadAlogInternal", "java/lang/Exception", ProfileManager.VERSION);
        }
        ApmAgent.monitorStatusRate("apm_event_stats_alog_fail", 4, jSONObject);
        if (interfaceC1286490jTQ != null) {
            try {
                interfaceC1286490jTQ.LIZ(null, false);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.framwork.co.mon.MonitorCommon", "activeUploadAlogInternal", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
