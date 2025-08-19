package com.bytedance.timon.network.header.sampling;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timon.network.api.INetworkComplianceApiService;
import com.bytedance.timon.network.api.NetworkComplianceBusinessService;
import com.bytedance.timon.network.header.sampling.config.HeaderSamplingConfig;
import com.bytedance.timon.network.header.sampling.config.HeaderSamplingConfigManager;
import com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes21.dex */
public final class NetworkComplianceHeaderSamplingService implements INetworkComplianceApiService {
    public static volatile NetworkComplianceHeaderSamplingService LIZ;

    public static NetworkComplianceHeaderSamplingService LIZLLL() {
        if (LIZ == null) {
            synchronized (NetworkComplianceHeaderSamplingService.class) {
                if (LIZ == null) {
                    LIZ = new NetworkComplianceHeaderSamplingService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZ() {
        return "timon_http_sampling";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZIZ() {
        return "http_sampling_enable";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void init() {
        NetworkComplianceBusinessService networkComplianceBusinessServiceLIZ = NetworkComplianceBusinessServiceImpl.LIZ();
        JsonObject jsonObjectLJJIIJ = networkComplianceBusinessServiceLIZ.LJJIIJ("timon_http_sampling");
        if (jsonObjectLJJIIJ != null) {
            HeaderSamplingConfigManager.LIZ(jsonObjectLJJIIJ);
            HeaderSamplingConfig headerSamplingConfig = HeaderSamplingConfigManager.LIZ;
            if (headerSamplingConfig != null && headerSamplingConfig.getHttpSamplingEnable()) {
                networkComplianceBusinessServiceLIZ.LJJIJIL(new INetworkComplianceApi() { // from class: X.0iLR
                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final String name() {
                        return "header_sampling";
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Type LIZ() {
                        return INetworkComplianceApi.Type.REQUEST_FUSE;
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Priority priority() {
                        return INetworkComplianceApi.Priority.MIDDLE;
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final C1243010iLI LIZIZ(C1242280iK7 c1242280iK7) {
                        HeaderSamplingConfig headerSamplingConfig2;
                        int ratio;
                        int iMin;
                        HeaderSamplingConfig headerSamplingConfig3 = HeaderSamplingConfigManager.LIZ;
                        if ((headerSamplingConfig3 != null && !headerSamplingConfig3.getHttpSamplingEnable()) || (headerSamplingConfig2 = HeaderSamplingConfigManager.LIZ) == null) {
                            return null;
                        }
                        String headerKey = headerSamplingConfig2.getHeaderKey();
                        int ratio2 = headerSamplingConfig2.getGlobal().getRatio();
                        String category = headerSamplingConfig2.getGlobal().getCategory();
                        if (ratio2 == 1) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("timon_");
                            sb.append(category);
                            sb.append('_');
                            sb.append(ratio2);
                            return new C1243010iLI(null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(headerKey, StringBuilderCache.release(sb))), null, null, false, false, 61);
                        }
                        HeaderSamplingConfig.HeaderSamplingPathConfig headerSamplingPathConfigLIZIZ = HeaderSamplingConfigManager.LIZIZ(c1242280iK7.LIZJ, c1242280iK7.LIZLLL);
                        if (headerSamplingPathConfigLIZIZ != null) {
                            ratio = headerSamplingPathConfigLIZIZ.getRatio();
                        } else {
                            ratio = UserPublishActiveness.INVALID_VALUE;
                        }
                        HeaderSamplingConfig.Mode mode = headerSamplingConfig2.getCondition().getMode();
                        boolean z = ScenesDetector.LIZ;
                        if (!ScenesDetector.LJI()) {
                            iMin = mode.getHasAgreedPrivacy();
                        } else {
                            iMin = UserPublishActiveness.INVALID_VALUE;
                        }
                        if (ScenesDetector.LJIIIIZZ()) {
                            iMin = Math.min(iMin, mode.isBasicMode());
                        }
                        if (ScenesDetector.LJIIJJI()) {
                            iMin = Math.min(iMin, mode.isTeenMode());
                        }
                        if (ScenesDetector.LJIIJ()) {
                            iMin = Math.min(iMin, mode.isSilentMode());
                        }
                        if (ScenesDetector.LJII()) {
                            iMin = Math.min(iMin, mode.getAppStatus());
                        }
                        Pair pair = new Pair(category, Integer.valueOf(ratio2));
                        if (ratio < ((Number) pair.getSecond()).intValue()) {
                            pair = new Pair(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, Integer.valueOf(ratio));
                        }
                        if (iMin < ((Number) pair.getSecond()).intValue()) {
                            pair = new Pair("mode", Integer.valueOf(iMin));
                        }
                        if (((Number) pair.getSecond()).intValue() == Integer.MAX_VALUE) {
                            return null;
                        }
                        String str = (String) pair.getFirst();
                        int iIntValue = ((Number) pair.getSecond()).intValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("timon_");
                        sb2.append(str);
                        sb2.append('_');
                        sb2.append(iIntValue);
                        return new C1243010iLI(null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(headerKey, StringBuilderCache.release(sb2))), null, null, false, false, 61);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void LIZJ(JsonObject jsonObject) {
        HeaderSamplingConfigManager.LIZ(jsonObject);
    }
}
