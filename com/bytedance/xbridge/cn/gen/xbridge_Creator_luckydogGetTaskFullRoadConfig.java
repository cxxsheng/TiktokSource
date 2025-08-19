package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ConfigStatus;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* loaded from: classes37.dex */
public class xbridge_Creator_luckydogGetTaskFullRoadConfig {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.153e
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckydogGetTaskFullRoadConfig";
            }

            @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                boolean z;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                SharePrefHelper sharePrefHelper = C150M.LIZ;
                if (C150M.LIZIZ == ConfigStatus.ReadyAndOpen.getStatus()) {
                    z = true;
                } else {
                    z = false;
                }
                linkedHashMap.put("is_enable", Boolean.valueOf(z));
                ArrayList<String> arrayList = C150M.LIZJ;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                linkedHashMap.put("global_task_id_list", arrayList);
                onSuccess(luckyDogXBridgeCallbackProxy, linkedHashMap, "success");
            }
        };
    }
}
