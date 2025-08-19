package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.text.TextUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatUpdateGeckoGroup {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0g3U
            public final String a = "luckycatUpdateGeckoGroup";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                boolean z;
                String strLIZ = C1155120g3X.LIZ(XCollectionsKt.optString(xReadableMap, "accesskey", ""));
                int i = 0;
                if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C1160410gC4.LIZJ("luckycatUpdateGeckoGroup", "accesskey is empty");
                    c1151110fx4.LIZ(0, new JSONObject(), "accesskey is empty");
                    return;
                }
                InterfaceC1156210g5I geckoClient = C1156280g5P.b.getGeckoClient(strLIZ);
                if (geckoClient == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("client is empty, accessKey = ");
                    sb.append(strLIZ);
                    C1160410gC4.LIZJ("luckycatUpdateGeckoGroup", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("client is empty, accessKey = ");
                    sb2.append(strLIZ);
                    c1151110fx4.LIZ(0, new JSONObject(), StringBuilderCache.release(sb2));
                    return;
                }
                XReadableArray array = xReadableMap.getArray("groups");
                if (array != null && array.size() != 0) {
                    ArrayList arrayList = new ArrayList();
                    int size = array.size();
                    if (size >= 0) {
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
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        geckoClient.LIZJ((String) it.next());
                    }
                    c1151110fx4.LIZ(1, new JSONObject(), "");
                    return;
                }
                C1160410gC4.LIZJ("luckycatUpdateGeckoGroup", "groups is empty");
                c1151110fx4.LIZ(0, new JSONObject(), "groups is empty");
            }
        };
    }
}
