package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatAdTrack {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0gDW
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatAdTrack";
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                String string = xReadableMap.getString("track_label");
                XReadableArray array = xReadableMap.getArray("urls");
                if (TextUtils.isEmpty(string)) {
                    C1160410gC4.LIZJ("luckycatAdTrack", "track label is null");
                    XCoreBridgeMethod.onFailure$default(this, c1151110fx4, 0, "track label is null", null, 8, null);
                    return;
                }
                if (array != null && array.size() != 0) {
                    List<Object> list = array.toList();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof String) {
                            arrayList.add(obj);
                        }
                    }
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                    luckyCatConfigManager.getAdTrackConfig().LIZJ(string, arrayList);
                    XCoreBridgeMethod.onSuccess$default(this, c1151110fx4, new LinkedHashMap(), null, 4, null);
                    return;
                }
                C1160410gC4.LIZJ("luckycatAdTrack", "trackUrls is null");
                XCoreBridgeMethod.onFailure$default(this, c1151110fx4, 0, "trackUrls is null", null, 8, null);
            }
        };
    }
}
