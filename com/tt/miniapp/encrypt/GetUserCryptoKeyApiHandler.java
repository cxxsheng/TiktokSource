package com.tt.miniapp.encrypt;

import X.AbstractC476670Ifu;
import X.C476650Ifs;
import X.C476660Ift;
import X.C476690Ifw;
import android.app.Application;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.bytedance.bdp.bdpbase.util.TTCodeHolder;
import com.bytedance.bdp.netapi.apt.miniappBasic.service.AbsGetUserCryptoKeyRequester;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetUserCryptoKeyApiHandler extends AbstractC476670Ifu {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        String appId = getContext().getAppInfo().getAppId();
        final String str = "";
        if (appId == null) {
            appId = "";
        }
        String platformSession = InnerHostProcessBridge.getPlatformSession(appId);
        if (platformSession != null) {
            str = platformSession;
        }
        if (str.length() == 0) {
            callbackRequestNoLogin();
            return;
        }
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getInst().getService(Bdp…ass.java).hostApplication");
        TTCode code = TTCodeHolder.getCode(hostApplication);
        final BdpAppContext context = getContext();
        AbsGetUserCryptoKeyRequester absGetUserCryptoKeyRequester = new AbsGetUserCryptoKeyRequester(str, context) { // from class: com.tt.miniapp.encrypt.GetUserCryptoKeyApiHandler$handleApi$requester$1
            public final /* synthetic */ String $session;

            @Override // com.bytedance.bdp.appbase.netapi.base.AbsNetRequester
            public String getPlatformSessionParam() {
                return this.$session;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullExpressionValue(context, "context");
            }
        };
        String str2 = code.code;
        Intrinsics.checkNotNullExpressionValue(str2, "ttCode.code");
        Chain<NetResult<C476650Ifs>> chainRequestGetUserCryptoKey = absGetUserCryptoKeyRequester.requestGetUserCryptoKey(new C476660Ift(new C476690Ifw(str2)));
        chainRequestGetUserCryptoKey.runOnIO();
        Chain<N> map = chainRequestGetUserCryptoKey.map(new ALambdaS587S0200000_11(this, code, 207));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 521);
        map.catchJava(Throwable.class, new ICnCall() { // from class: com.tt.miniapp.encrypt.GetUserCryptoKeyApiHandler$handleApi$$inlined$catch$1
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final R call(Throwable param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return (R) function2.invoke(flow, param);
            }
        }).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserCryptoKeyApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
