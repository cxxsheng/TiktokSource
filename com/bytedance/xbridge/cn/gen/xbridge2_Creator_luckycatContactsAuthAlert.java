package com.bytedance.xbridge.cn.gen;

import X.AbstractC538680Kxj;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.ALambdaS999S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class xbridge2_Creator_luckycatContactsAuthAlert {
    public static IDLXBridgeMethod create() {
        return new AbstractC538680Kxj() { // from class: X.0Kxk
            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) throws JSONException {
                InterfaceC538700Kxl params = (InterfaceC538700Kxl) xBaseParamModel;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                C1146230fpC c1146230fpC = new C1146230fpC();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_from", params.getEnterFrom());
                jSONObject.put("enter_method", params.getEnterMethod());
                jSONObject.put(Scene.SCENE_SERVICE, params.getScene());
                c1146230fpC.LIZIZ(currentActivity, jSONObject, new ALambdaS999S0100000_12(callback, (CompletionBlock<InterfaceC538600Kxb>) 7));
            }
        };
    }
}
