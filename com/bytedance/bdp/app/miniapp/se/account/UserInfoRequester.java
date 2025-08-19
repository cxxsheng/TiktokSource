package com.bytedance.bdp.app.miniapp.se.account;

import X.C478430Iik;
import X.C478440Iil;
import X.C478470Iio;
import X.C486970IwW;
import com.bytedance.bdp.app.miniapp.pkg.requester.IpcRequestUtils;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.netapi.base.ReqParamError;
import com.bytedance.bdp.appbase.netapi.base.RespParamError;
import com.bytedance.bdp.appbase.service.protocol.app.SandboxAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.netapi.apt.miniappSe.service.AbsUserInfoRequester;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UserInfoRequester extends AbsUserInfoRequester {
    public static final Lazy<JSONObject> LIZIZ = LazyKt__LazyJVMKt.lazy((UserInfoRequester$Companion$callContainerJo$2) new Function0<JSONObject>() { // from class: com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester$Companion$callContainerJo$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("micro_app_call_container_opt");
        }
    });

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getHostSessionParam() throws ReqParamError {
        String str = ((UserInfoManager) this.LIZ.getService(UserInfoManager.class)).getHostClientUserInfo().sessionId;
        if (str != null && str.length() > 0) {
            return str;
        }
        throw new ReqParamError("host session is empty");
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final String getPlatformSessionParam() throws ReqParamError {
        String appId = ((SandboxAppService) this.LIZ.getService(SandboxAppService.class)).getAppId();
        if (appId != null) {
            String platformSession = InnerHostProcessBridge.getPlatformSession(appId);
            if (platformSession != null && platformSession.length() > 0) {
                return platformSession;
            }
            throw new ReqParamError("platform session is empty");
        }
        throw new ReqParamError("appid is null");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoRequester(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIIIZ(String openId) {
        Intrinsics.checkNotNullParameter(openId, "openId");
        KVUtil.getSharedPreferences(this.LIZ.getApplicationContext(), "tmaOpenid").edit().putString("openId", openId).commit();
    }

    @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
    public final BdpResponse doRequest(String reqName, BdpRequest request) {
        Intrinsics.checkNotNullParameter(reqName, "reqName");
        Intrinsics.checkNotNullParameter(request, "request");
        int iNetworkId = ((RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class)).networkId();
        RuntimeContextLogService runtimeContextLogService = (RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class);
        if (runtimeContextLogService != null) {
            runtimeContextLogService.startNetwork(iNetworkId, request);
        }
        BdpResponse bdpResponseLIZIZ = IpcRequestUtils.LIZIZ(request);
        if (bdpResponseLIZIZ != null) {
            RuntimeContextLogService runtimeContextLogService2 = (RuntimeContextLogService) this.LIZ.getService(RuntimeContextLogService.class);
            if (runtimeContextLogService2 != null) {
                String url = request.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "request.url");
                runtimeContextLogService2.finishNetwork(iNetworkId, url, bdpResponseLIZIZ);
            }
            return bdpResponseLIZIZ;
        }
        throw new IllegalArgumentException("response is null!");
    }

    public final Chain<NetResult<C478440Iil>> LJIIIIZZ(final long j, C486970IwW params, final boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        Chain<N> map = LJ(params).map(new Function2<Flow, NetResult<C478440Iil>, NetResult<C478440Iil>>() { // from class: com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester$loginMiniAppPlatform$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:41:0x00f9  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ com.bytedance.bdp.appbase.netapi.base.NetResult<X.C478440Iil> invoke(com.bytedance.bdp.appbase.chain.Flow r11, com.bytedance.bdp.appbase.netapi.base.NetResult<X.C478440Iil> r12) throws com.bytedance.bdp.appbase.netapi.base.ReqParamError {
                /*
                    Method dump skipped, instructions count: 260
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.se.account.UserInfoRequester$loginMiniAppPlatform$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(63);
        return map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoK
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        });
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappSe.service.AbsUserInfoRequester
    public final void LIZ(C478440Iil data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) throws RespParamError {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        C478470Iio c478470Iio = data.LIZ;
        if (c478470Iio.LIZ) {
            String str = c478470Iio.LIZLLL;
            if (str != null && str.length() != 0) {
                if (data.LIZ.LJI == null) {
                    throw new RespParamError("isLogin=true but session_expires is null!");
                }
                return;
            }
            throw new RespParamError("isLogin=true but session is empty!");
        }
    }

    @Override // com.bytedance.bdp.netapi.apt.miniappSe.service.AbsUserInfoRequester
    public final void LIZIZ(C478430Iik data, Map<String, String> respHeader, Map<String, String> queries, Map<String, String> reqHeader) throws RespParamError {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(respHeader, "respHeader");
        Intrinsics.checkNotNullParameter(queries, "queries");
        Intrinsics.checkNotNullParameter(reqHeader, "reqHeader");
        if (Intrinsics.areEqual(((HashMap) queries).get("withCredentials"), "true")) {
            String str = data.LIZ.LIZJ;
            if (str != null && str.length() != 0) {
                String str2 = data.LIZ.LJ;
                if (str2 != null && str2.length() != 0) {
                    String str3 = data.LIZ.LIZLLL;
                    if (str3 == null || str3.length() == 0) {
                        throw new RespParamError("withCredentials==true, encryptedData can't be empty");
                    }
                    return;
                }
                throw new RespParamError("withCredentials==true, iv can't be empty");
            }
            throw new RespParamError("withCredentials==true, signature can't be empty");
        }
    }
}
