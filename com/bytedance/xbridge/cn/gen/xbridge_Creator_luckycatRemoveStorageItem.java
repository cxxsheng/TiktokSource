package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.storage.ContainerLocalStorage;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatRemoveStorageItem {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxC
            public final String a = "luckycatRemoveStorageItem";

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
                String strOptString = XCollectionsKt.optString(xReadableMap, "key", "");
                if (TextUtils.isEmpty(strOptString)) {
                    c1151110fx4.LIZ(-1, new JSONObject(), "msg_is_null");
                } else {
                    ContainerLocalStorage.LIZ().LIZJ(strOptString);
                    c1151110fx4.LIZ(1, new JSONObject(), "");
                }
            }
        };
    }
}
