package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.ss.android.ugc.aweme.task.UnLoginAwardTask;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_receiveAward {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0flJ
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "receiveAward";
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                C1143800flH c1143800flH = new C1143800flH();
                c1143800flH.LJI();
                UnLoginAwardTask.LIZJ(c1143800flH);
                C639802Uv.LIZ(callback, 1, "success", new JSONObject());
            }
        };
    }
}
