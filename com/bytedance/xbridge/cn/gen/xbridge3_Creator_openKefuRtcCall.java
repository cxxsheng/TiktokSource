package com.bytedance.xbridge.cn.gen;

import X.AbstractC1827400xXr;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrsdk.api.sdk.IXrtcSdkService;
import com.bytedance.android.xrtc.proxy.XrtcSdkProxy;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public class xbridge3_Creator_openKefuRtcCall {
    public static IDLXBridgeMethod create() {
        return new AbstractC1827400xXr() { // from class: X.0xXm
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                InterfaceC1827380xXp params = (InterfaceC1827380xXp) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params.toJSON());
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                C1827150xXS.LIZ("openKefuRtcCall", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                int iIntValue = params.getBizId().intValue();
                IXrtcSdkService iXrtcSdkServiceLJ = XrtcSdkProxy.LJ();
                if (iXrtcSdkServiceLJ != null) {
                    if (iIntValue <= 0) {
                        iIntValue = 1001;
                    }
                    iXrtcSdkServiceLJ.LJJJJ(null, null, 1, 1, new AwemeCallExtraParam(null, null, null, "kefu", null, null, 1, 0, null, null, null, false, null, false, null, null, Integer.valueOf(iIntValue), new AwemeCallExtraParam.CustomerCallParams(params.getImSchema(), null, false, params.getBusinessExtra(), null, null, params.getNumpadSchema()), true, null, 0, null, 0, false, false, null, null, null, null, null, new XrMobParams(XrMobEnterFrom.KEFU.getValue(), XrMobEnterMethod.KEFU.getValue(), null, null)), AFLambdaS326S0000000_28.get$arr$(19));
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, new XBaseResultModel() { // from class: X.01pe
                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final Map<String, Object> convert() {
                        return MapsKt__MapsKt.emptyMap();
                    }

                    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                    public final JSONObject toJSON() {
                        return new JSONObject();
                    }
                }, null, 2, null);
            }
        };
    }
}
