package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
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
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatGetGeckoInfo {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0g3V
            public final String a = "luckycatGetGeckoInfo";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                boolean z;
                File resRootDir;
                String strValueOf;
                XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(xReadableMap, "channels", null);
                String strLIZ = C1155120g3X.LIZ(XCollectionsKt.optString(xReadableMap, "accesskey", ""));
                if (strLIZ != null && strLIZ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C1160410gC4.LIZJ("luckycatGetGeckoInfo", "accesskey is empty");
                    c1151110fx4.LIZ(0, new JSONObject(), "accesskey is empty");
                    return;
                }
                if (xReadableArrayOptArray != null && xReadableArrayOptArray.size() > 0) {
                    GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
                    if (geckoClientFromRegister == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("gecko client is null, accessKey = ");
                        sb.append(strLIZ);
                        C1160410gC4.LIZJ("luckycatGetGeckoInfo", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("gecko client is null, accessKey = ");
                        sb2.append(strLIZ);
                        c1151110fx4.LIZ(0, new JSONObject(), StringBuilderCache.release(sb2));
                        return;
                    }
                    GeckoConfig config = geckoClientFromRegister.getConfig();
                    if (config != null && (resRootDir = config.getResRootDir()) != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            int size = xReadableArrayOptArray.size();
                            for (int i = 0; i < size; i++) {
                                String string = xReadableArrayOptArray.getString(i);
                                if (!TextUtils.isEmpty(string)) {
                                    Long latestChannelVersion = ResLoadUtils.getLatestChannelVersion(resRootDir, strLIZ, string);
                                    if (latestChannelVersion == null || (strValueOf = String.valueOf(latestChannelVersion.longValue())) == null) {
                                        strValueOf = "";
                                    }
                                    if (!TextUtils.isEmpty(strValueOf)) {
                                        jSONObject.put(string, strValueOf);
                                    } else {
                                        jSONObject.put(string, GeckoXAdapter.INVALID_BUCKET_ID);
                                    }
                                }
                            }
                            c1151110fx4.LIZ(1, jSONObject, "");
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.luc82", "h", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("exception: ");
                            sb3.append(th.getMessage());
                            C1160410gC4.LIZIZ("luckycatGetGeckoInfo", StringBuilderCache.release(sb3));
                            th.getMessage();
                            c1151110fx4.LIZ(0, new JSONObject(), "");
                            return;
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("resRootDir is null, accessKey = ");
                    sb4.append(strLIZ);
                    C1160410gC4.LIZJ("luckycatGetGeckoInfo", StringBuilderCache.release(sb4));
                    c1151110fx4.LIZ(0, new JSONObject(), "resRootDir is null");
                    return;
                }
                C1160410gC4.LIZJ("luckycatGetGeckoInfo", "channels is empty");
                c1151110fx4.LIZ(0, new JSONObject(), "channels is empty");
            }
        };
    }
}
