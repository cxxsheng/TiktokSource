package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetDeviceContacts {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fxX
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatGetDeviceContacts";
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                InterfaceC1151450fxc contactsConfig = luckyCatConfigManager.getContactsConfig();
                XReadableArray array = xReadableMap.getArray("mkeylist");
                if (array != null && array.size() != 0) {
                    ArrayList arrayList = new ArrayList();
                    int size = array.size();
                    if (size >= 0) {
                        int i = 0;
                        while (true) {
                            String string = array.getString(i);
                            if (!TextUtils.isEmpty(string)) {
                                arrayList.add(string);
                            }
                            if (i == size) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    if (contactsConfig != null) {
                        JSONObject jSONObject = new JSONObject();
                        contactsConfig.LIZJ(arrayList, new C1151460fxd(jSONObject));
                        c1151110fx4.LIZ(1, jSONObject, "success");
                        return;
                    }
                    c1151110fx4.LIZ(0, new JSONObject(), "");
                    return;
                }
                c1151110fx4.LIZ(0, new JSONObject(), "mkeylist is empty");
            }
        };
    }
}
