package com.bytedance.xbridge.cn.gen;

import X.AbstractC21298418Gl;
import android.app.Activity;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.model.AwemeCertResult;
import com.ss.android.ugc.aweme.cert_api.model.BaseResult;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.VerifyResultEvent;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class xbridge3_Creator_adultAuthenticate {
    public static IDLXBridgeMethod create() {
        return new AbstractC21298418Gl() { // from class: X.18Go
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final InterfaceC21298618Gn params = (InterfaceC21298618Gn) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                HashMap<String, String> map = new HashMap<>();
                map.put(Scene.SCENE_SERVICE, params.getScene());
                map.put("flow", params.getFlow());
                IAwemeCert.ICertResultCallbackProxy<AwemeCertResult> iCertResultCallbackProxy = new IAwemeCert.ICertResultCallbackProxy<AwemeCertResult>() { // from class: X.18Gp
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertResultCallbackProxy
                    public final void onCertResult(int i, String str, BaseResult baseResult) {
                        int i2;
                        VerifyResultEvent verifyResultEvent = new VerifyResultEvent();
                        verifyResultEvent.LJJI("verify_result", str);
                        verifyResultEvent.LJJ(params.getTrackParams(), false);
                        verifyResultEvent.post();
                        if (i == 0) {
                            EventBusWrapper.post(new C1195400h6V());
                        }
                        InterfaceC21298318Gk interfaceC21298318Gk = (InterfaceC21298318Gk) XBridgeKTXKt.createXModel(InterfaceC21298318Gk.class);
                        if (i == 0) {
                            i2 = 1;
                        } else {
                            i2 = -1;
                        }
                        interfaceC21298318Gk.setAuthenticationStatus(Integer.valueOf(i2));
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, interfaceC21298318Gk, null, 2, null);
                    }
                };
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity != null) {
                    CertServiceImpl.LJII().startBytedCertFlow(topActivity, map, iCertResultCallbackProxy);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "activity is null", null, 4, null);
                }
            }
        };
    }
}
