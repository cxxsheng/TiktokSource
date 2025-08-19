package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.storage.ContainerLocalStorage;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetStorageInfo {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxH
            public final String a = "luckycatGetStorageInfo";

            @Override // X.AbstractC1152060fyb, com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                JSONObject jSONObject = new JSONObject();
                try {
                    ContainerLocalStorage containerLocalStorageLIZ = ContainerLocalStorage.LIZ();
                    Intrinsics.checkExpressionValueIsNotNull(containerLocalStorageLIZ, "ContainerLocalStorage.getInst()");
                    jSONObject.put("keys", new JSONArray((Collection) containerLocalStorageLIZ.LIZ.getAll().keySet()));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc34", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    th.getMessage();
                }
                c1151110fx4.LIZ(1, jSONObject, "success");
            }
        };
    }
}
