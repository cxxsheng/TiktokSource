package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckydog.service.DeviceUtils;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatUpdateGecko {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0g3Y
            public final String a = "luckycatUpdateGecko";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                boolean z;
                XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(xReadableMap, "channels", null);
                String strLIZ = C1155120g3X.LIZ(XCollectionsKt.optString(xReadableMap, "accesskey", ""));
                if (strLIZ != null && strLIZ.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C1160410gC4.LIZJ("luckycatUpdateGecko", "accesskey is empty");
                    c1151110fx4.LIZ(0, new JSONObject(), "accesskey is empty");
                    return;
                }
                if (xReadableArrayOptArray != null && xReadableArrayOptArray.size() > 0) {
                    GeckoClient geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(strLIZ);
                    if (geckoClientFromRegister == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("client is null, accessKey=");
                        sb.append(strLIZ);
                        C1160410gC4.LIZJ("luckycatUpdateGecko", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("client is null, accessKey=");
                        sb2.append(strLIZ);
                        c1151110fx4.LIZ(0, new JSONObject(), StringBuilderCache.release(sb2));
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : xReadableArrayOptArray.toList()) {
                        if (obj instanceof String) {
                            arrayList.add(new CheckRequestBodyModel.TargetChannel((String) obj));
                        }
                    }
                    Map<String, List<CheckRequestBodyModel.TargetChannel>> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strLIZ, arrayList));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                    if (luckyCatSettingsManger.LJ()) {
                        linkedHashMap.put("lucky_sdk_version", C439150H3u.LIZ());
                    }
                    if (luckyCatSettingsManger.LIZLLL()) {
                        DeviceUtils deviceUtils = DeviceUtils.INSTANCE;
                        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                        linkedHashMap.put("is_build_32", Integer.valueOf(deviceUtils.is32Bit(luckyCatConfigManager.getAppContext()) ? 1 : 0));
                    }
                    LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                    linkedHashMap.put("lucky_app_id", Integer.valueOf(luckyCatConfigManager2.getAppId()));
                    geckoClientFromRegister.checkUpdateMulti("default", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(strLIZ, linkedHashMap)), mapMapOf, new GeckoUpdateListener() { // from class: X.0g6y
                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateFinish() {
                            super.onUpdateFinish();
                            getClass();
                            InterfaceC1157750g7m interfaceC1157750g7m = (InterfaceC1157750g7m) UgServiceMgr.get(InterfaceC1157750g7m.class);
                            if (interfaceC1157750g7m != null) {
                                interfaceC1157750g7m.LJJJ();
                            }
                            InterfaceC1157240g6x interfaceC1157240g6x = (InterfaceC1157240g6x) UgServiceMgr.get(InterfaceC1157240g6x.class);
                            if (interfaceC1157240g6x != null) {
                                interfaceC1157240g6x.onGeckoUpdate(new JSONObject());
                            }
                        }
                    });
                    c1151110fx4.LIZ(1, new JSONObject(), "");
                    return;
                }
                C1160410gC4.LIZJ("luckycatUpdateGecko", "channels is empty");
                c1151110fx4.LIZ(0, new JSONObject(), "channels is empty");
            }
        };
    }
}
