package com.bytedance.xbridge.cn.gen;

import X.AbstractC1570270qr8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class xbridge3_Creator_useBusinessJump {
    public static IDLXBridgeMethod create() {
        return new AbstractC1570270qr8() { // from class: X.0qr7
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                Integer numValueOf;
                JSONObject jSONObject;
                InterfaceC1570280qr9 params = (InterfaceC1570280qr9) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Map<String, Object> businessInfo = params.getBusinessInfo();
                String strValueOf = String.valueOf(businessInfo.get("cid"));
                String strValueOf2 = String.valueOf(businessInfo.get("log_extra"));
                HashMap map = new HashMap();
                map.put("open_url", params.getOpenURL());
                map.put("local_time_ms", String.valueOf(System.currentTimeMillis()));
                try {
                    jSONObject = new JSONObject(strValueOf2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.hy.im.bri.use98", "gadrit", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (jSONObject.has("rit")) {
                    numValueOf = Integer.valueOf(jSONObject.optInt("rit"));
                } else {
                    numValueOf = null;
                }
                map.put("ad_rit", numValueOf);
                C1550150qKg c1550150qKg = new C1550150qKg();
                c1550150qKg.LIZ = Long.parseLong(strValueOf);
                c1550150qKg.LIZIZ = strValueOf2;
                c1550150qKg.LIZJ = params.getOpenURL();
                c1550150qKg.LJI = new JSONObject(map);
                String tag = params.getTag();
                if (tag != null) {
                    c1550150qKg.LJ = tag;
                }
                String refer = params.getRefer();
                if (refer != null) {
                    c1550150qKg.LJFF = refer;
                }
                if (C1570310qrC.LIZIZ.LJIIIIZZ(bridgeContext.getOwnerActivity(), c1550150qKg)) {
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1570290qrA.class), null, 2, null);
                } else {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "", null, 4, null);
                }
            }
        };
    }
}
