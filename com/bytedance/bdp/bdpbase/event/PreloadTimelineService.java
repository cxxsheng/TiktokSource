package com.bytedance.bdp.bdpbase.event;

import X.C0IX9;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface PreloadTimelineService extends IBdpService {
    void adDependInitStart(String str);

    void adDependInitSuc(String str);

    void asyncSdkInitStart(String str);

    void asyncSdkInitSuc(String str);

    boolean checkCollectMemCpuEnable(PreloadEntryType preloadEntryType);

    void cloudInitStart(String str);

    void cloudInitSuc(String str);

    void ctrScore(String str, double d, double d2);

    void delayFinish(String str, long j, boolean z);

    Pair<Integer, Boolean> getSampleRateInfo();

    void jscCreatedFailed(String str, int i, String str2, String str3);

    void jscCreatedStart(String str);

    void jscCreatedSuc(String str, int i, long j, String str2);

    void jscUsed(String str, String str2);

    void lynxEnvInitStart(String str);

    void lynxEnvInitSuc(String str);

    void otherPreloadTasksSuc(String str, long j, long j2, long j3, long j4, long j5, long j6);

    void pitayaInferResult(String str, boolean z, boolean z2, String str2, JSONObject jSONObject, JSONObject jSONObject2, String str3);

    void pitayaReady(String str, boolean z);

    void pkgDownloadFailed(String str, String str2, String str3);

    void pkgDownloadSuc(String str, long j, int i, long j2, long j3, boolean z);

    void pkgUsed(String str, long j, String str2);

    void preStart(String str, PreloadEntryType preloadEntryType, String str2, SchemaInfo schemaInfo, String str3);

    void preloadClassSuc(String str, long j);

    void preloadFinish(String str, PreloadFinishType preloadFinishType, String str2);

    void preloadModeConfig(String str, boolean z, boolean z2);

    void preloadPluginReady(String str, long j, String str2);

    void sdkInitStart(String str);

    void sdkInitSuc(String str, long j, String str2);

    void sdkInitUsed(String str, String str2);

    void strategyInfer(String str, boolean z, boolean z2, boolean z3);

    void videoEngineCreatedSuc(String str, long j);

    void viewCreatedSuc(String str, long j, long j2);

    void webCreatedFailed(String str, int i, String str2, String str3, String str4);

    void webCreatedStart(String str, boolean z);

    void webCreatedSuc(String str, int i, long j, String str2, String str3);

    void webUsed(String str, String str2);

    void workerCreatedFailed(String str, int i, String str2, String str3);

    void workerCreatedStart(String str);

    void workerCreatedSuc(String str, int i, long j, String str2);

    void workerUsed(String str, String str2);

    void xPluginPkgDownloadFailed(String str, String[] strArr, String[] strArr2, String[] strArr3);

    void xPluginPkgDownloadSuc(String str, Long[] lArr, String[] strArr, String[] strArr2);

    void xPluginPkgUsed(String str, String str2, List<C0IX9> list);
}
