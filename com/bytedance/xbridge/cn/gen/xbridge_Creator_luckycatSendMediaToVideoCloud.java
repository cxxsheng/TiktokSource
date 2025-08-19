package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatSendMediaToVideoCloud {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0gDL
            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return "luckycatSendMediaToVideoCloud";
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) {
                try {
                    C18HA c18ha = (C18HA) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)), C18HA.class);
                    if (c18ha != null) {
                        LuckyCatConfigManager.getInstance().sendMediaToVideoCloud(c18ha, new C14O9() { // from class: X.0gDM
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.C14O9
                            public final void LIZ(Map map) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("send success, code=");
                                sb.append(1);
                                sb.append(", msg=");
                                sb.append("success");
                                sb.append(", extra=");
                                sb.append(map);
                                C1160410gC4.LIZJ("LuckyCatStorageBridge", StringBuilderCache.release(sb));
                                C1161200gDL c1161200gDL = this.LIZ;
                                C1151110fx4 c1151110fx42 = c1151110fx4;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
                                Object obj = linkedHashMap2.get("traceId");
                                String str = "";
                                if (obj == null) {
                                    obj = "";
                                }
                                linkedHashMap.put("traceId", obj);
                                Object obj2 = linkedHashMap2.get("errorInfo");
                                if (obj2 == null) {
                                    obj2 = "";
                                }
                                linkedHashMap.put("errorInfo", obj2);
                                Object obj3 = linkedHashMap2.get("videoInfo");
                                if (obj3 != 0) {
                                    str = obj3;
                                }
                                linkedHashMap.put("videoInfo", str);
                                c1161200gDL.onSuccess(c1151110fx42, linkedHashMap, "success");
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.C14O9
                            public final void LIZIZ(int i, String str, Map<String, Object> map) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("send fail, code=");
                                sb.append(i);
                                sb.append(", msg=");
                                sb.append(str);
                                sb.append(", extra=");
                                sb.append(map);
                                C1160410gC4.LIZJ("LuckyCatStorageBridge", StringBuilderCache.release(sb));
                                C1161200gDL c1161200gDL = this.LIZ;
                                C1151110fx4 c1151110fx42 = c1151110fx4;
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
                                Object obj = linkedHashMap2.get("traceId");
                                String str2 = "";
                                if (obj == null) {
                                    obj = "";
                                }
                                linkedHashMap.put("traceId", obj);
                                Object obj2 = linkedHashMap2.get("errorInfo");
                                if (obj2 == null) {
                                    obj2 = "";
                                }
                                linkedHashMap.put("errorInfo", obj2);
                                Object obj3 = linkedHashMap2.get("videoInfo");
                                if (obj3 != 0) {
                                    str2 = obj3;
                                }
                                linkedHashMap.put("videoInfo", str2);
                                c1161200gDL.onFailure(c1151110fx42, i, str, linkedHashMap);
                            }
                        });
                        return;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc27", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Exception");
                    sb.append(e.getMessage());
                    C1160410gC4.LIZJ("LuckyCatStorageBridge", StringBuilderCache.release(sb));
                }
                C1160410gC4.LIZJ("LuckyCatStorageBridge", "mediaToVCModel == null");
                XCoreBridgeMethod.onFailure$default(this, c1151110fx4, 0, null, null, 12, null);
            }
        };
    }
}
