package com.tt.miniapp.report.preload;

import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.ipc.annotation.RemoteInterface;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import java.util.Map;
import org.json.JSONObject;

@RemoteInterface(implementClass = PreloadTimelineProviderImpl.class)
/* loaded from: classes43.dex */
public interface PreloadTimelineProvider extends IpcInterface {
    void adDependInitStart(long j, String str, String str2, Map<String, Long> map);

    void adDependInitSuc(long j, String str, String str2, Map<String, Long> map);

    void asyncSdkInitStart(long j, String str, String str2, Map<String, Long> map);

    void asyncSdkInitSuc(long j, String str, String str2, Map<String, Long> map);

    void cloudInitStart(long j, String str, String str2, Map<String, Long> map);

    void cloudInitSuc(long j, String str, String str2, Map<String, Long> map);

    void ctrScore(long j, String str, double d, double d2);

    void delayFinish(String str, long j, boolean z);

    void jscCreatedFailed(long j, String str, int i, String str2, String str3, String str4, String str5);

    void jscCreatedStart(long j, String str, String str2, Map<String, Long> map);

    void jscCreatedSuc(long j, String str, int i, long j2, String str2, String str3, String str4, Map<String, Long> map);

    void lynxEnvInitStart(long j, String str, String str2, Map<String, Long> map);

    void lynxEnvInitSuc(long j, String str, String str2, Map<String, Long> map);

    void otherPreloadTasksSuc(long j, String str, String str2, long j2, long j3, long j4, long j5, long j6, long j7);

    void pdfCreatedSuc(long j, String str, long j2, String str2);

    void pfCreatedSuc(long j, String str, long j2, String str2);

    void pitayaInferResult(long j, String str, boolean z, boolean z2, String str2, JSONObject jSONObject, JSONObject jSONObject2, String str3);

    void pitayaReady(long j, String str, boolean z);

    void pkgDownloadFailed(long j, String str, String str2, String str3);

    void pkgDownloadSuc(long j, String str, long j2, int i, long j3, long j4, boolean z);

    void preStart(long j, long j2, int i, String str, String str2, String str3, SchemaInfo schemaInfo, String str4);

    void preloadClassSuc(long j, String str, long j2, String str2);

    void preloadFinish(long j, String str, String str2, String str3);

    void preloadModeConfig(long j, String str, boolean z, boolean z2);

    void preloadPluginReady(long j, String str, long j2, String str2);

    void sdkInitStart(long j, String str, String str2, Map<String, Long> map);

    void sdkInitSuc(long j, String str, String str2, long j2, Map<String, Long> map, String str3);

    void strategyInfer(long j, String str, boolean z, boolean z2, boolean z3);

    void videoEngineCreatedSuc(long j, String str, long j2, String str2);

    void viewCreatedSuc(long j, String str, long j2, long j3, String str2);

    void webCreatedFailed(long j, String str, int i, String str2, String str3, String str4, String str5);

    void webCreatedStart(long j, String str, String str2, Map<String, Long> map, boolean z);

    void webCreatedSuc(long j, String str, int i, long j2, String str2, String str3, String str4, Map<String, Long> map);

    void workerCreatedFailed(long j, String str, int i, String str2, String str3, String str4, String str5);

    void workerCreatedStart(long j, String str, String str2, Map<String, Long> map);

    void workerCreatedSuc(long j, String str, int i, long j2, String str2, String str3, String str4, Map<String, Long> map);

    void xPluginPkgDownloadFailed(long j, String str, String[] strArr, String[] strArr2, String[] strArr3);

    void xPluginPkgDownloadSuc(long j, String str, Long[] lArr, String[] strArr, String[] strArr2);

    public static final class DefaultImpls {
        public static /* synthetic */ void delayFinish$default(PreloadTimelineProvider preloadTimelineProvider, String str, long j, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    j = 30000;
                }
                if ((i & 4) != 0) {
                    z = false;
                }
                preloadTimelineProvider.delayFinish(str, j, z);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delayFinish");
        }
    }
}
