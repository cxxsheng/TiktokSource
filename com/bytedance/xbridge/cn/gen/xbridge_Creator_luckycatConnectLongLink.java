package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod;
import com.bytedance.ug.sdk.luckydog.api.jsb.LuckyDogXBridgeCallbackProxy;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.link.LongLinkManager;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_luckycatConnectLongLink {
    public static XBridgeMethod create() {
        return new BaseLuckyDogXBridgeMethod() { // from class: X.0g0w
            public final String a = "luckycatConnectLongLink";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.jsb.BaseLuckyDogXBridgeMethod
            public final void handle(XReadableMap xReadableMap, LuckyDogXBridgeCallbackProxy luckyDogXBridgeCallbackProxy, XBridgePlatformType xBridgePlatformType) {
                boolean zTryStartConnect;
                LuckyDogLogger.i(this.a, "luckycatConnectLongLink on call");
                String strOptString = XCollectionsKt.optString(xReadableMap, "roomID", "");
                JSONObject jSONObject = new JSONObject();
                Activity curActivity = getCurActivity();
                try {
                    long j = Long.parseLong(strOptString);
                    LongLinkManager longLinkManager = LongLinkManager.getInstance();
                    synchronized (longLinkManager) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("tryStartConnect() called; roomId = ");
                        sb.append(j);
                        LuckyDogLogger.i("long_link_LongLinkManager", StringBuilderCache.release(sb));
                        zTryStartConnect = longLinkManager.tryStartConnect(curActivity, j, longLinkManager.a, longLinkManager.b);
                    }
                    if (zTryStartConnect) {
                        jSONObject.put("is_success", 1);
                        jSONObject.put("err_msg", "success");
                    } else {
                        jSONObject.put("is_success", 0);
                        jSONObject.put("err_msg", "fail 栈顶activity为空，或者roomId为小于0");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.lin.xb.luc91", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.i("long_link_LinkXBridge", th.getLocalizedMessage());
                }
                luckyDogXBridgeCallbackProxy.invoke(1, jSONObject, "");
            }
        };
    }
}
