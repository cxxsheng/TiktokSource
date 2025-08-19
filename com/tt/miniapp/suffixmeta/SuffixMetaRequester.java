package com.tt.miniapp.suffixmeta;

import X.C479600Ikd;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SuffixMetaRequester extends AbsSuffixMetaRequester {
    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Sdkversion() {
        return "16000201";
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Bdpdeviceplatform() {
        return BdpAppInfoUtil.getInstance().getDevicePlatform();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Bdpversioncode() {
        return BdpAppInfoUtil.getInstance().getVersionCode();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Channel() {
        return BdpAppInfoUtil.getInstance().getChannel();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Deviceplatform() {
        return BdpAppInfoUtil.getInstance().getDevicePlatform();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Osversion() {
        return BdpAppInfoUtil.getInstance().getOsVersion();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Tmajssdkversion() {
        return BdpAppInfoUtil.getInstance().getBdpSDKVersion();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Version() {
        return ((AbsSuffixMetaRequester) this).appContext.getAppInfo().getVersionType().name();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Versioncode() {
        return BdpAppInfoUtil.getInstance().getVersionCode();
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public String getQuery_SuffixMeta_Bdpdeviceid() {
        return BdpAppInfoUtil.getInstance().getDeviceId(((AbsSuffixMetaRequester) this).appContext.getAppInfo().getAppId());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuffixMetaRequester(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public BdpResponse doRequest(String reqName, BdpRequest request) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        Intrinsics.checkNotNullParameter(request, "request");
        int iNetworkId = ((RuntimeContextLogService) ((AbsSuffixMetaRequester) this).appContext.getService(RuntimeContextLogService.class)).networkId();
        RuntimeContextLogService runtimeContextLogService = (RuntimeContextLogService) ((AbsSuffixMetaRequester) this).appContext.getService(RuntimeContextLogService.class);
        if (runtimeContextLogService != null) {
            runtimeContextLogService.startNetwork(iNetworkId, request);
        }
        BdpResponse bdpResponseDoRequest = super.doRequest(reqName, request);
        RuntimeContextLogService runtimeContextLogService2 = (RuntimeContextLogService) ((AbsSuffixMetaRequester) this).appContext.getService(RuntimeContextLogService.class);
        if (runtimeContextLogService2 != null) {
            String url = request.getUrl();
            Intrinsics.checkNotNullExpressionValue(url, "request.url");
            runtimeContextLogService2.finishNetwork(iNetworkId, url, bdpResponseDoRequest);
        }
        return bdpResponseDoRequest;
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsSuffixMetaRequester
    public void check_SuffixMeta_ResultValidOrThrow(C479600Ikd data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        super.check_SuffixMeta_ResultValidOrThrow(data, respHeader, queries, reqHeader);
        JSONObject jSONObject = data.LIZ;
        String str = respHeader.get("x-tt-logid");
        if (str == null) {
            str = "";
        }
        jSONObject.put("x-tt-logid", str);
    }
}
