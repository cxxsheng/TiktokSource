package com.bytedance.xbridge.cn.gen;

import X.AbstractC1152060fyb;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatRegisterStepListener {
    public static XBridgeMethod create() {
        return new AbstractC1152060fyb() { // from class: X.0fwb
            public final String a = "luckycatRegisterStepListener";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // X.AbstractC1151130fx6
            public final void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType) throws JSONException {
                String str;
                LuckyCatConfigManager.getInstance().startStepMonitor(new InterfaceC1160070gBW() { // from class: X.0fwa
                    @Override // X.InterfaceC1160070gBW
                    public final void LIZ(int i) throws JSONException {
                        InterfaceC1155450g44 interfaceC1155450g44;
                        C1150820fwb c1150820fwb = this.LIZ;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("code", 1);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("count", i);
                            jSONObject2.put("bridge_version", UPnP.VERSION);
                            jSONObject.put("data", jSONObject2);
                            jSONObject.put("message", "success");
                            c1150820fwb.getClass();
                            InterfaceC1155450g44 interfaceC1155450g442 = (InterfaceC1155450g44) c1150820fwb.provideContext(InterfaceC1155450g44.class);
                            if (interfaceC1155450g442 != null) {
                                interfaceC1155450g442.sendEvent("luckycatOnStepChange", jSONObject);
                            } else {
                                ContextProviderFactory contextProviderFactory = (ContextProviderFactory) c1150820fwb.provideContext(ContextProviderFactory.class);
                                if (contextProviderFactory != null && (interfaceC1155450g44 = (InterfaceC1155450g44) contextProviderFactory.provideInstance(InterfaceC1155450g44.class)) != null) {
                                    interfaceC1155450g44.sendEvent("luckycatOnStepChange", jSONObject);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.LuckyCatStepXBridgeKt", "sendCurrentStepCount", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                        if (luckyCatConfigManager.isDebug()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("当前步数:");
                            sb.append(i);
                            C1160410gC4.LIZJ("LuckyCatStorageBridge", StringBuilderCache.release(sb));
                        }
                    }
                });
                JSONObject jSONObject = new JSONObject();
                try {
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
                    jSONObject.put("count", luckyCatConfigManager.getTodaySteps());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc80", "h", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
                if (luckyCatConfigManager2.isDebug()) {
                    LuckyCatConfigManager luckyCatConfigManager3 = LuckyCatConfigManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager3, "LuckyCatConfigManager.getInstance()");
                    if (luckyCatConfigManager3.isSupportPedometer()) {
                        str = "支持走路功能";
                    } else {
                        str = "不支持走路功能";
                    }
                    C1160410gC4.LIZJ("LuckyCatStorageBridge", str);
                }
                LuckyCatConfigManager luckyCatConfigManager4 = LuckyCatConfigManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager4, "LuckyCatConfigManager.getInstance()");
                if (luckyCatConfigManager4.isSupportPedometer()) {
                    c1151110fx4.LIZ(1, jSONObject, "success");
                } else {
                    c1151110fx4.LIZ(0, jSONObject, "failed");
                }
            }
        };
    }
}
