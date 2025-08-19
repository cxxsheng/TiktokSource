package com.bytedance.xbridge.cn.gen;

import X.C14XA;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class xbridge3_Creator_ec_setAddress {
    public static IDLXBridgeMethod create() {
        return new C14XA() { // from class: X.14XD
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                C14XC params = (C14XC) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Map<String, Object> address = params.getAddress();
                try {
                    AddressSDK addressSDK = AddressSDK.LIZ;
                    JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(address);
                    boolean zIsSession = params.isSession();
                    AddressSDK.LIZ.LJIJI(jSONObject, params.getSourceType().intValue(), zIsSession, new IResultCallback() { // from class: X.14X8
                        @Override // com.bytedance.android.shopping.api.address.IResultCallback
                        public final void onSuccess(JSONObject jSONObject2) {
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(C14X9.class), null, 2, null);
                        }

                        @Override // com.bytedance.android.shopping.api.address.IResultCallback
                        public final void onFailed(int i, String str) {
                            String str2 = str;
                            CompletionBlock<C14X9> completionBlock = callback;
                            if (str2 == null) {
                                str2 = "";
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i, str2, null, 4, null);
                        }
                    }, null);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.hy.br.EcSetAddressMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
    }
}
