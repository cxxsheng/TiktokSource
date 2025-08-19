package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyCatBaseXBridgeKt;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckydogWidgetIsInstalled {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0T
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckydogWidgetIsInstalled";
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v12 */
            /* JADX WARN: Type inference failed for: r0v15, types: [boolean] */
            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                int iIsWidgetInstalled;
                XReadableArray array = xReadableMap.getArray("installNameList");
                if (array != null && array.size() != 0) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List<Object> list = array.toList();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof String) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        LuckyDogApiConfigManager.INSTANCE.getClass();
                        InterfaceC1153250g0W interfaceC1153250g0W = LuckyDogApiConfigManager.LJIILL;
                        if (interfaceC1153250g0W != null) {
                            iIsWidgetInstalled = interfaceC1153250g0W.isWidgetInstalled(str);
                        } else {
                            iIsWidgetInstalled = 0;
                        }
                        linkedHashMap.put(str, Integer.valueOf(iIsWidgetInstalled));
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("installResult", linkedHashMap);
                    luckyDogXBridgeCallbackProxy.getClass();
                    luckyDogXBridgeCallbackProxy.invoke(LuckyCatBaseXBridgeKt.LIZ("success", linkedHashMap2));
                    return;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                luckyDogXBridgeCallbackProxy.getClass();
                luckyDogXBridgeCallbackProxy.invoke(LuckyCatBaseXBridgeKt.LIZ("installedList is empty", linkedHashMap3));
            }
        };
    }
}
