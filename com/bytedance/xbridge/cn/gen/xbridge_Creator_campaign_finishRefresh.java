package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class xbridge_Creator_campaign_finishRefresh {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0enG
            public final String a = "campaign.finishRefresh";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                final Function2[] function2Arr;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                final String enterFrom = null;
                String strOptString = XCollectionsKt.optString(params, "enter_from", "");
                C1106620enJ c1106620enJ = new C1106620enJ();
                Intrinsics.checkNotNullParameter(strOptString, "<set-?>");
                c1106620enJ.LIZ = strOptString;
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handle, enterFrom: {");
                String str = c1106620enJ.LIZ;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
                    str = null;
                }
                sb.append(str);
                sb.append('}');
                campaignLogger.i("XTabFinishRefreshMethod", StringBuilderCache.release(sb));
                String str2 = c1106620enJ.LIZ;
                if (str2 != null) {
                    enterFrom = str2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
                }
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notifyRefreshFinish success ");
                sb2.append(true);
                campaignLogger.d("XTabPageBridgeContext", StringBuilderCache.release(sb2));
                List<Function2<String, Boolean, Unit>> list = C1993107kc.LIZ;
                synchronized (list) {
                    function2Arr = (Function2[]) ((ArrayList) list).toArray(new Function2[0]);
                }
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Fzu
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean c = true;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Function2<String, Boolean, Unit>[] function2Arr2 = function2Arr;
                        String str3 = enterFrom;
                        boolean z = this.c;
                        for (Function2<String, Boolean, Unit> function2 : function2Arr2) {
                            function2.invoke(str3, Boolean.valueOf(z));
                        }
                    }
                });
                XCoreBridgeMethod.onSuccess$default(this, callback, new LinkedHashMap(), null, 4, null);
            }
        };
    }
}
