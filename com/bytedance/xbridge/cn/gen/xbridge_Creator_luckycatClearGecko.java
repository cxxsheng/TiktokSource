package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatClearGecko {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0g3W
            public final String a = "luckycatClearGecko";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                boolean z;
                File resRootDir;
                XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(xReadableMap, "channels", null);
                String strLIZ = C1155120g3X.LIZ(XCollectionsKt.optString(xReadableMap, "accesskey", ""));
                if (strLIZ != null && strLIZ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C1160410gC4.LIZJ("luckycatClearGecko", "accesskey is empty");
                    c1151110fx4.LIZ(0, new JSONObject(), "accesskey is empty");
                    return;
                }
                if (xReadableArrayOptArray != null && xReadableArrayOptArray.size() > 0) {
                    GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
                    if (geckoClientFromRegister == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("gecko client is null, accessKey = ");
                        sb.append(strLIZ);
                        C1160410gC4.LIZJ("luckycatClearGecko", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("gecko client is null, accessKey = ");
                        sb2.append(strLIZ);
                        c1151110fx4.LIZ(0, new JSONObject(), StringBuilderCache.release(sb2));
                        return;
                    }
                    GeckoConfig config = geckoClientFromRegister.getConfig();
                    if (config != null && (resRootDir = config.getResRootDir()) != null) {
                        int size = xReadableArrayOptArray.size();
                        for (int i = 0; i < size; i++) {
                            ResLoadUtils.deleteChannel(resRootDir, strLIZ, xReadableArrayOptArray.getString(i));
                        }
                        c1151110fx4.LIZ(1, new JSONObject(), "");
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("resRootDir is null, accessKey = ");
                    sb3.append(strLIZ);
                    C1160410gC4.LIZJ("luckycatClearGecko", StringBuilderCache.release(sb3));
                    c1151110fx4.LIZ(0, new JSONObject(), "resRootDir is null");
                    return;
                }
                C1160410gC4.LIZJ("luckycatClearGecko", "channels is empty");
                c1151110fx4.LIZ(0, new JSONObject(), "channels is empty");
            }
        };
    }
}
