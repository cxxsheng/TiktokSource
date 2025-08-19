package com.bytedance.bdp.app.miniapp.pkg.requester;

import X.C0IXB;
import X.C0IZR;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.pkg.PkgUtil;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgAbTestHelper;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.meta.BaseMetaRequester;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.netapi.apt.meta.service.BatchGameMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.BatchMetaParams;
import com.bytedance.bdp.netapi.apt.meta.service.MetaModel;
import com.bytedance.bdp.serviceapi.defaults.log.AppCommonService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.MetaBox;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.tt.miniapp.manager.InnerDomainPreConnect;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAppMetaRequester extends BaseMetaRequester {
    public static final Lazy<JSONObject> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(NitaOptAB.OPEN_ALL));
    public static final Lazy<JSONObject> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(126));
    public String LIZIZ;
    public boolean LIZJ;

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public final String getBdpJsSdkVersionParam() {
        return MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public final String getBdpSdkVersionParam() {
        return (String) PkgUtil.LIZ.getValue();
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public final String getTmaJsSdkVersionParam() {
        return MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionStr();
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public final String getIsSttpkgParam() {
        JSONObject settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_TTPKG_CONFIG});
        if (settings != null && settings.optInt("sttpkg_enable", 0) == 1) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public final String getTmaAnnieJsSdkVersionParam() {
        String it = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getAnnieUpdateVersionStr();
        Intrinsics.checkNotNullExpressionValue(it, "it");
        if (it.length() <= 0) {
            return null;
        }
        return it;
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public final String getAdExperimentParam() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_ad_config");
        if (settingJson != null && settingJson.length() > 0) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(settingJson);
        }
        return null;
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public final String getPkgExperimentParam() throws JSONException {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_pkg_experiment");
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (settingJson != null) {
            try {
                Iterator<String> itKeys = settingJson.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "hostConfig.keys()");
                while (itKeys.hasNext()) {
                    String strOptString = settingJson.optString(itKeys.next());
                    if (PkgAbTestHelper.LIZ(strOptString)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("blocked build tag: ");
                        sb.append(strOptString);
                        BdpLogger.d("MiniAppMetaRequester", StringBuilderCache.release(sb));
                    } else {
                        jSONArray.put(strOptString);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.req5.min148", "getPkgExperimentParam", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("MiniAppMetaRequester", "getPkgExperimentParam error: ", e);
            }
        }
        if (jSONArray.length() > 0) {
            jSONObject.put("build_tag_list", jSONArray);
        }
        InnerDomainPreConnect innerDomainPreConnect = InnerDomainPreConnect.INSTANCE;
        if (innerDomainPreConnect.getHostTag() != null) {
            jSONObject.put("host_tag", innerDomainPreConnect.getHostTag());
            jSONObject.put("request_type", this.triggerType.getMainType().name());
        }
        if (jSONObject.length() > 0) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "expConfig.toString()");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pkg experiment param: ");
            sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            BdpLogger.d("MiniAppMetaRequester", StringBuilderCache.release(sb2));
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final BdpTask.Builder buildTask(String reqName) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        if (Intrinsics.areEqual(reqName, MetaBox.TYPE)) {
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.priority(BdpTask.Priority.V_HIGH);
            builder.onIO();
            return builder;
        }
        return super.buildTask(reqName);
    }

    public final boolean LJI(String str) {
        String strOptString;
        int i = C0IXB.LIZ[this.triggerType.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        JSONObject value = LJ.getValue();
        if (value == null || (strOptString = value.optString(str)) == null) {
            strOptString = "MANUAL";
        }
        return StringsKt__StringsJVMKt.equals("AUTO", strOptString, true);
    }

    public final Chain<List<MiniAppMetaInfo>> requestGameAppBatchMeta(BatchGameMetaParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.LongRef longRef2 = new Ref.LongRef();
        Chain<N> map = Chain.Companion.create().map(new ALambdaS172S0400000_11(longRef, longRef2, this, params, 13));
        map.trace("got batch meta request result");
        return map.map(new ALambdaS331S0300000_11(this, longRef, longRef2, 18)).certain(new ALambdaS632S0200000_11(this, longRef2, 1));
    }

    public static void LJFF(NetResult netResult) throws ErrorCodeEvent {
        int i = netResult.errInfo.errCode;
        if (i != DefLocalErrorCode.fatalError.code && i != DefLocalErrorCode.interruptError.code && i != DefLocalErrorCode.netNotAvailableError.code) {
            if (i == DefLocalErrorCode.netError.code) {
                ErrorCode.META meta = ErrorCode.META.META_REQUEST_CLIENT_NET_ERROR;
                ErrorInfo errorInfo = netResult.errInfo;
                String str = errorInfo.netMsg;
                if (str == null) {
                    str = errorInfo.msg;
                }
                ErrorCodeEvent errorCodeEvent = new ErrorCodeEvent(meta, str, errorInfo.tr, null);
                errorCodeEvent.setSubErrorCode(String.valueOf(netResult.errInfo.netCode));
                throw errorCodeEvent;
            }
            JSONObject jSONObject = netResult.origin;
            if (jSONObject != null) {
                int iOptInt = jSONObject.optInt("error", 0);
                int iOptInt2 = jSONObject.optInt("err_no", 0);
                if (iOptInt2 != 0) {
                    iOptInt = iOptInt2;
                } else if (iOptInt == 0) {
                    return;
                }
                String errMsg = jSONObject.optString("err_msg");
                C0IZR SERVER_ERROR = C0IZR.b;
                Intrinsics.checkNotNullExpressionValue(SERVER_ERROR, "SERVER_ERROR");
                Intrinsics.checkNotNullExpressionValue(errMsg, "errMsg");
                ErrorCodeEvent errorCodeEvent2 = new ErrorCodeEvent(SERVER_ERROR, errMsg, null, null);
                errorCodeEvent2.setSubErrorCode(String.valueOf(iOptInt));
                throw errorCodeEvent2;
            }
            return;
        }
        ErrorCode.META meta2 = ErrorCode.META.META_REQUEST_CLIENT_NET_ERROR;
        ErrorInfo errorInfo2 = netResult.errInfo;
        throw new ErrorCodeEvent(meta2, errorInfo2.msg, errorInfo2.tr, null);
    }

    public static String LJII(SchemaInfo schemaInfo) {
        Object objCreateFailure;
        Object obj = null;
        if (schemaInfo.getVersionType() != SchemaInfo.VersionType.latest) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version_num", schemaInfo.getAppVersion());
            jSONObject.put("version_tag", schemaInfo.getAppTag());
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.req5.min148", "gmultesve", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public final Chain<List<MiniAppMetaInfo>> requestMiniAppBatchMeta(BatchMetaParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (getMetaHostType() == 2) {
            params.path = Uri.parse("https://developer-boe.toutiao.com/api/apps/BatchMeta").getPath();
            params.hostUrl = "https://developer-boe.toutiao.com/api/apps/BatchMeta";
        }
        Ref.LongRef longRef = new Ref.LongRef();
        Ref.LongRef longRef2 = new Ref.LongRef();
        Chain<N> map = Chain.Companion.create().map(new ALambdaS172S0400000_11(longRef, longRef2, this, params, 16));
        map.trace("got batch meta request result");
        return map.map(new ALambdaS331S0300000_11(this, longRef, longRef2, 19)).certain(new ALambdaS632S0200000_11(this, longRef2, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.bdp.appbase.chain.Chain<com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo> requestAnyMeta(com.bytedance.bdp.bdpbase.schema.SchemaInfo r16) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester.requestAnyMeta(com.bytedance.bdp.bdpbase.schema.SchemaInfo):com.bytedance.bdp.appbase.chain.Chain");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppMetaRequester(Context context, TriggerType triggerType) {
        super(context, triggerType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final BdpResponse doRequest(String reqName, BdpRequest request) {
        BdpAppContext bdpAppContext;
        RuntimeContextLogService runtimeContextLogService;
        BdpAppContext bdpAppContext2;
        RuntimeContextLogService runtimeContextLogService2;
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        Intrinsics.checkNotNullParameter(request, "request");
        AppCommonService appCommonService = (AppCommonService) BdpManager.getInst().getService(AppCommonService.class);
        boolean z = false;
        if (appCommonService != null) {
            Object objAppContext = appCommonService.appContext(this.LIZIZ);
            if ((objAppContext instanceof BdpAppContext) && (bdpAppContext2 = (BdpAppContext) objAppContext) != null && (runtimeContextLogService2 = (RuntimeContextLogService) bdpAppContext2.getService(RuntimeContextLogService.class)) != null) {
                runtimeContextLogService2.startNetwork(0, request);
            }
        }
        insertCommonParams(request);
        BdpResponse bdpResponseLIZIZ = IpcRequestUtils.LIZIZ(request);
        if (bdpResponseLIZIZ != null) {
            AppCommonService appCommonService2 = (AppCommonService) BdpManager.getInst().getService(AppCommonService.class);
            if (appCommonService2 != null) {
                Object objAppContext2 = appCommonService2.appContext(this.LIZIZ);
                if ((objAppContext2 instanceof BdpAppContext) && (bdpAppContext = (BdpAppContext) objAppContext2) != null && (runtimeContextLogService = (RuntimeContextLogService) bdpAppContext.getService(RuntimeContextLogService.class)) != null) {
                    String url = request.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "request.url");
                    runtimeContextLogService.finishNetwork(0, url, bdpResponseLIZIZ);
                }
            }
            Map<String, String> headers = bdpResponseLIZIZ.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "response.headers");
            headers.put("__request_url__", request.getUrl());
            if (Intrinsics.areEqual(reqName, "gameMeta")) {
                TriggerType triggerType = this.triggerType;
                Intrinsics.checkNotNullParameter(triggerType, "triggerType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("needFetchMetaFromCDN:");
                sb.append(triggerType);
                BdpLogger.i("CDNMetaRequester", StringBuilderCache.release(sb));
                if (triggerType.getMainType() == RequestType.normal || triggerType.getMainType() == RequestType.async) {
                    if (bdpResponseLIZIZ.getCode() != 429) {
                        String stringBody = bdpResponseLIZIZ.getStringBody();
                        if (stringBody != null && stringBody.length() != 0) {
                            try {
                                if (new JSONObject(bdpResponseLIZIZ.getStringBody()).optInt("error") == 10000) {
                                    z = true;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.pk.req5.cdn", "neefetmet1fcdn", "java/lang/Exception", ProfileManager.VERSION);
                                BdpLogger.e("CDNMetaRequester", e);
                            }
                        }
                    } else {
                        z = true;
                    }
                }
                this.LIZJ = z;
            }
            return bdpResponseLIZIZ;
        }
        throw new IllegalArgumentException("response is null!");
    }

    @Override // com.bytedance.bdp.netapi.apt.meta.service.AbsMetaRequester
    public final void check_Meta_ResultValidOrThrow(MetaModel data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        super.check_Meta_ResultValidOrThrow(data, respHeader, queries, reqHeader);
    }
}
