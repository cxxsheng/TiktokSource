package com.bytedance.bdp.bdpplatform;

import X.C482660IpZ;
import X.C483730IrI;
import X.C483740IrJ;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.bdp.bdpbase.core.BdpApp;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpError;
import com.bytedance.bdp.bdpbase.core.BdpPluginConfig;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.BdpServiceInfo;
import com.bytedance.bdp.bdpbase.util.PreloadRecordUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.bdpplatform.helper.BdpLogHelper;
import com.bytedance.bdp.serviceapi.defaults.event.BdpLoadErrorCodeEvent;
import com.bytedance.bdp.serviceapi.defaults.event.BdpPageTimelineService;
import com.bytedance.bdp.serviceapi.defaults.event.LoadErrorCode;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.util.TimeMeter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class Bdp {
    public Bdp() {
    }

    public static Bdp getInst() {
        return C483740IrJ.LIZ;
    }

    public boolean enableNewMiraPluginErrorCode() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("miniapp_mira_plugin_config");
        if (settingJson != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("miniapp_mira_plugin_config:");
            sb.append(settingJson);
            BdpLogHelper.LIZ("Bdp", StringBuilderCache.release(sb));
            return settingJson.optBoolean("use_new_error_code", true);
        }
        return false;
    }

    private void checkNullService() {
        Package r1;
        List<BdpServiceInfo> allBdpService = BdpManager.getInst().getAllBdpService();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (BdpServiceInfo bdpServiceInfo : allBdpService) {
            if (bdpServiceInfo != null && bdpServiceInfo.getService() != null && BdpManager.getInst().getService(bdpServiceInfo.getService()) == null && (r1 = bdpServiceInfo.getService().getPackage()) != null && r1.getName() != null) {
                if (r1.getName().startsWith("com.bytedance.bdp")) {
                    arrayList.add(bdpServiceInfo);
                } else {
                    arrayList2.add(bdpServiceInfo);
                }
            }
        }
        if (arrayList.size() != 0) {
            StringBuilder sb = new StringBuilder("The following services' implementation is null:\r\n");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(((BdpServiceInfo) it.next()).getService().getName());
                sb.append("\r\n");
            }
            throw new RuntimeException(sb.toString());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            BdpServiceInfo bdpServiceInfo2 = (BdpServiceInfo) it2.next();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(bdpServiceInfo2.getService().getName());
            sb2.append("'s implementation is null");
            String strRelease = StringBuilderCache.release(sb2);
            if (!BdpManager.getInst().isDebugMode()) {
                BdpLogHelper.LIZIZ();
            }
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).w("Bdp", strRelease);
        }
    }

    public void open(String str) {
        open(str, null, null);
    }

    private void dispatchBdpStatusError(BdpAppStatusListener bdpAppStatusListener, BdpError bdpError) {
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchFinish(bdpError.getCode(), bdpError.getMsg(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    public void open(String str, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener) {
        ?? arrayList;
        C483730IrI c483730IrI;
        String bdpTimelineData;
        String schema;
        String schemaOri = str;
        BdpStartUpParam bdpStartUpParam2 = bdpStartUpParam;
        if (TextUtils.isEmpty(schemaOri)) {
            BdpLogHelper.e("Bdp", "bdp openApplication error schema is null");
            dispatchBdpStatusError(bdpAppStatusListener, new BdpError(-1, "schema is null"));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Bdp.open schema: ");
        sb.append(schemaOri);
        String strRelease = StringBuilderCache.release(sb);
        int length = strRelease.length();
        if (length <= 3800) {
            arrayList = Collections.singletonList(strRelease);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("<continue_");
            sb2.append((System.nanoTime() / 100) % 100000);
            sb2.append(">");
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = new StringBuilder((strRelease2.length() * 2) + 3800);
            arrayList = new ArrayList((length / 3800) + 1);
            int i = 0;
            do {
                sb3.setLength(0);
                if (i > 0) {
                    sb3.append(strRelease2);
                }
                int i2 = i + 3800;
                if (i2 >= length) {
                    sb3.append((CharSequence) strRelease, i, length);
                } else {
                    sb3.append((CharSequence) strRelease, i, i2);
                    sb3.append(strRelease2);
                }
                arrayList.add(sb3.toString());
                i = i2;
            } while (i < length);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            BdpLogHelper.LIZ("Bdp", (String) it.next());
        }
        if (bdpStartUpParam2 == null) {
            bdpStartUpParam2 = new BdpStartUpParam();
        }
        String routeId = bdpStartUpParam2.getRouteId();
        bdpStartUpParam2.resetStartTime();
        bdpStartUpParam2.setAppStatusListener(bdpAppStatusListener);
        Intrinsics.checkNotNullParameter(schemaOri, "schemaOri");
        SchemaInfo.Builder builder = new SchemaInfo.Builder(schemaOri);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null && (bdpTimelineData = schemaInfoBuild.getBdpTimelineData()) != null && !Intrinsics.areEqual(bdpTimelineData, "null")) {
            builder.removeCustomField("bdp_timeline");
            SchemaInfo schemaInfoBuild2 = builder.build();
            if (schemaInfoBuild2 != null && (schema = schemaInfoBuild2.toSchema()) != null) {
                schemaOri = schema;
            }
            c483730IrI = new C483730IrI(schemaOri, schemaInfoBuild, bdpTimelineData);
        } else {
            c483730IrI = new C483730IrI(schemaOri, schemaInfoBuild, null);
        }
        final SchemaInfo schemaInfoBuild3 = c483730IrI.LIZIZ;
        final String str2 = c483730IrI.LIZ;
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeCPU(new Runnable() { // from class: X.0Itu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SchemaChecker schemaChecker = SchemaChecker.INSTANCE;
                String value = schemaChecker.checkLaunchFrom(schemaInfoBuild3).getValue();
                String value2 = schemaChecker.checkTTid(schemaInfoBuild3).getValue();
                String value3 = schemaChecker.checkScene(schemaInfoBuild3).getValue();
                String value4 = schemaChecker.checkBdpSum(str2).getValue();
                C481720Io3 c481720Io3 = new C481720Io3("bdp_schema_assess", schemaInfoBuild3);
                c481720Io3.LIZIZ(value, "launch_from_check");
                c481720Io3.LIZIZ(value2, "ttid_check");
                c481720Io3.LIZIZ(value3, "scene_check");
                c481720Io3.LIZIZ(value4, "bdpsum_check");
                c481720Io3.LIZIZ(str2, "schema_string");
                c481720Io3.LIZ();
            }
        });
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("parse schema costTime: ");
        sb4.append(TimeMeter.nowDiff(bdpStartUpParam2.getStartUptimeMillis()));
        BdpLogHelper.LIZ("Bdp", StringBuilderCache.release(sb4));
        long startCurTimeMs = bdpStartUpParam2.getStartCurTimeMs();
        if (schemaInfoBuild3 == null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("parse schema fail:");
            sb5.append(str2);
            BdpLogHelper.e("Bdp", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("parse schema fail:");
            sb6.append(str2);
            dispatchBdpStatusError(bdpAppStatusListener, new BdpError(-1, StringBuilderCache.release(sb6)));
            ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).schemaError(routeId, startCurTimeMs, str2, "micro_app");
            return;
        }
        if (bdpStartUpParam2.getAssignedTechType() != 0 && schemaInfoBuild3.getTechType() == 0) {
            SchemaInfo.Builder builder2 = new SchemaInfo.Builder(schemaInfoBuild3);
            builder2.customField("tech_type", String.valueOf(bdpStartUpParam2.getAssignedTechType()));
            schemaInfoBuild3 = builder2.build();
        }
        PreloadRecordUtil.RecordData recordDataTakePreloadRecord = PreloadRecordUtil.takePreloadRecord(schemaInfoBuild3.getAppId());
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).bdpShowAndOpen(routeId, schemaInfoBuild3, startCurTimeMs, c483730IrI.LIZJ);
        ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).routeStart(routeId, schemaInfoBuild3, startCurTimeMs, recordDataTakePreloadRecord);
        if (TextUtils.isEmpty(bdpStartUpParam2.getPluginName())) {
            BdpApp bdpAppFindSupportBdpApp = BdpManager.getInst().findSupportBdpApp(schemaInfoBuild3.getTechType());
            if (bdpAppFindSupportBdpApp != null) {
                BdpLogHelper.LIZ("Bdp", "open bdp app with plugin ready (no plugin name passed)");
                BdpLogHelper.LIZ("Bdp", Log.getStackTraceString(new RuntimeException()));
                ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).bdpPluginReady(routeId, -1L);
                bdpAppFindSupportBdpApp.open(str2, bdpStartUpParam2, bdpAppStatusListener);
                return;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("bdpapp module not found,schema is: ");
            sb7.append(str2);
            BdpLogHelper.e("Bdp", StringBuilderCache.release(sb7));
            if (BdpLogHelper.LIZIZ() || BdpManager.getInst().isDebugMode()) {
                ToastUtils.INSTANCE.showToast(hostApplication, "bdpapp module not found", 1);
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("bdpapp module not found,schema is");
            sb8.append(str2);
            dispatchBdpStatusError(bdpAppStatusListener, new BdpError(-10101, StringBuilderCache.release(sb8)));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("error_code", -10101);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.bdp105", "op", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("bdpapp module not found, error json ex: ");
                sb9.append(e.getMessage());
                BdpLogHelper.e("Bdp", StringBuilderCache.release(sb9));
            }
            ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(routeId, new BdpLoadErrorCodeEvent(LoadErrorCode.EnvCheck.BDP_MODULE_NOT_FOUND, "", "bdpapp module not found", null, jSONObject));
            return;
        }
        installPluginForOpen(str2, schemaInfoBuild3, routeId, bdpStartUpParam2, bdpAppStatusListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void preload(com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity r23, java.util.Map<java.lang.String, java.lang.String> r24, final com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener r25) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpplatform.Bdp.preload(com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity, java.util.Map, com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener):void");
    }

    private void installPluginForOpen(final String str, final SchemaInfo schemaInfo, final String str2, final BdpStartUpParam bdpStartUpParam, final BdpAppStatusListener bdpAppStatusListener) throws JSONException {
        BdpPluginService bdpPluginService = (BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class);
        final long outerPluginStartTime = bdpStartUpParam.getOuterPluginStartTime();
        if (bdpPluginService.isPluginReady(bdpStartUpParam.getPluginName())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("plugin is ready pluginName:");
            sb.append(bdpStartUpParam.getPluginName());
            BdpLogHelper.LIZ("Bdp", StringBuilderCache.release(sb));
            if (outerPluginStartTime > 0) {
                ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).bdpPluginReady(str2, TimeMeter.nowDiff(outerPluginStartTime));
            } else {
                ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).bdpPluginReady(str2, -1L);
            }
            doAppOpenAfterPluginReady(str, schemaInfo, str2, bdpStartUpParam, bdpAppStatusListener);
            return;
        }
        BdpPluginConfig.Builder builder = new BdpPluginConfig.Builder();
        Bundle extras = bdpStartUpParam.getExtras();
        boolean z = true;
        if (extras != null) {
            z = true ^ extras.getBoolean("launch_from_feed_direct_play", false);
        }
        builder.setShowDialog(z);
        if (bdpStartUpParam.getPluginInstallContext() != null) {
            builder.setContext(bdpStartUpParam.getPluginInstallContext());
        } else {
            builder.setContext(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication());
        }
        C482660IpZ.LIZ(schemaInfo, "start", null, null, true, 1, "");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("download and install plugin pluginName:");
        sb2.append(bdpStartUpParam.getPluginName());
        BdpLogHelper.LIZ("Bdp", StringBuilderCache.release(sb2));
        if (outerPluginStartTime <= 0) {
            outerPluginStartTime = TimeMeter.currentMillis();
        }
        builder.setListener(new IBdpPluginInstallListener() { // from class: X.0IrH
            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public final void onDownloadProgressUpdate(long j, long j2) {
            }

            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public final void onSuccess(String str3, boolean z2) throws JSONException {
                ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).bdpPluginReady(str2, TimeMeter.nowDiff(outerPluginStartTime));
                C482660IpZ.LIZ(schemaInfo, "success", Long.valueOf(TimeMeter.nowDiff(outerPluginStartTime)), str3, z2, 1, "");
                this.LJI.doAppOpenAfterPluginReady(str, schemaInfo, str2, bdpStartUpParam, bdpAppStatusListener);
            }

            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public final void onFailed(String str3, boolean z2, int i) throws JSONException {
                if (!this.LJI.enableNewMiraPluginErrorCode()) {
                    this.LJI.reportPluginLoadError(schemaInfo, bdpAppStatusListener, outerPluginStartTime, str2, str3, z2, i, "");
                }
            }

            @Override // com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener
            public final void onFailedWithMessage(String str3, boolean z2, int i, Throwable th) throws JSONException {
                String message;
                if (this.LJI.enableNewMiraPluginErrorCode()) {
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = "";
                    }
                    this.LJI.reportPluginLoadError(schemaInfo, bdpAppStatusListener, outerPluginStartTime, str2, str3, z2, i, message);
                }
            }
        });
        builder.setPackageName(bdpStartUpParam.getPluginName());
        bdpPluginService.install(builder.build());
    }

    public void doAppOpenAfterPluginReady(String str, SchemaInfo schemaInfo, String str2, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener) throws JSONException {
        if (schemaInfo.getTechType() == 16) {
            ((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).ensureSonicPlugin(schemaInfo, bdpStartUpParam.getPluginName());
        }
        BdpManager.getInst().addPluginBdpRuntimeProvider(bdpStartUpParam.getPluginName());
        BdpApp bdpAppFindSupportBdpApp = BdpManager.getInst().findSupportBdpApp(schemaInfo.getTechType());
        if (bdpAppFindSupportBdpApp != null) {
            bdpAppFindSupportBdpApp.open(str, bdpStartUpParam, bdpAppStatusListener);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdpapp moudle not found,schema is: ");
        sb.append(str);
        BdpLogHelper.e("Bdp", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bdpapp moudle not found,schema is");
        sb2.append(str);
        dispatchBdpStatusError(bdpAppStatusListener, new BdpError(-10101, StringBuilderCache.release(sb2)));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("error_code", -10101);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.bdp105", "doAppOpenAfterPluginReady", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("bdpapp moudle not found, error json ex: ");
            sb3.append(e.getMessage());
            BdpLogHelper.e("Bdp", StringBuilderCache.release(sb3));
        }
        ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(str2, new BdpLoadErrorCodeEvent(LoadErrorCode.EnvCheck.BDP_MODULE_NOT_FOUND, "", "bdp app module not found", null, jSONObject));
    }

    public void reportPluginLoadError(SchemaInfo schemaInfo, BdpAppStatusListener bdpAppStatusListener, long j, String str, String str2, boolean z, int i, String str3) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("plugin install fail: packageName: ");
        sb.append(str2);
        sb.append(" isSilent: ");
        sb.append(z);
        sb.append(" errorCode: ");
        sb.append(i);
        sb.append(" errorMsg: ");
        sb.append(str3);
        BdpLogHelper.e("Bdp", StringBuilderCache.release(sb));
        C482660IpZ.LIZ(schemaInfo, "fail", Long.valueOf(TimeMeter.nowDiff(j)), str2, z, i, str3);
        dispatchBdpStatusError(bdpAppStatusListener, new BdpError(-10101, "plugin install fail"));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("packageName", str2);
            jSONObject.put("isSilent", z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.bdp105", "reportPluginLoadError", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("plugin install fail, error json ex: ");
            sb2.append(e.getMessage());
            BdpLogHelper.e("Bdp", StringBuilderCache.release(sb2));
        }
        ((BdpPageTimelineService) BdpManager.getInst().getService(BdpPageTimelineService.class)).loadFailed(str, new BdpLoadErrorCodeEvent(LoadErrorCode.Mira.MIRA_INSTALL_FAILED_ERROR, i + "", str3, null, jSONObject));
    }
}
