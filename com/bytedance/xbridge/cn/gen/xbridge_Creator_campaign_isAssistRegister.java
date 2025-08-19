package com.bytedance.xbridge.cn.gen;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class xbridge_Creator_campaign_isAssistRegister {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0KVj
            public final String a = "campaign.isAssistRegister";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                try {
                    C20710515uG.LIZ(this.a);
                    int i2 = 1;
                    if (AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId())) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (!AccountProxyService.userService().isLogin()) {
                        i2 = 0;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("isAssistRegister", Integer.valueOf(i));
                    linkedHashMap.put("isLogin", Integer.valueOf(i2));
                    onSuccess(callback, linkedHashMap, "success");
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get status  isAccountAssist ");
                    sb.append(i);
                    sb.append("  is Login ");
                    sb.append(i2);
                    campaignLogger.i("AssistMethod", StringBuilderCache.release(sb));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.bri.cam35", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("get status error ");
                    sb2.append(th.getMessage());
                    campaignLogger2.i("AssistMethod", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("unknown error ");
                    sb3.append(th.getMessage());
                    XCoreBridgeMethod.onFailure$default(this, callback, 0, StringBuilderCache.release(sb3), null, 8, null);
                }
            }
        };
    }
}
