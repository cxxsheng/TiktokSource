package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class xbridge_Creator_reload_tab_schema {
    public static XBridgeMethod create() {
        return new XCoreBridgeMethod() { // from class: X.0fc0
            public final String a = "reload_tab_schema";

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final String getName() {
                return this.a;
            }

            @Override // com.bytedance.ies.xbridge.XBridgeMethod
            public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(type, "type");
                String strOptString = XCollectionsKt.optString(params, "schema", "");
                IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ReloadTabSchema ,taskpage = ");
                sb.append(iGoldBoosterServiceLIZ.getTaskPage());
                ALog.d("TaskPageFragment", StringBuilderCache.release(sb));
                ITaskPage taskPage = iGoldBoosterServiceLIZ.getTaskPage();
                if (taskPage != null) {
                    taskPage.reloadPage(strOptString);
                    C639802Uv.LIZ(callback, 1, "success", new JSONObject());
                } else {
                    C639802Uv.LIZ(callback, 0, "task page is null", new JSONObject());
                }
            }
        };
    }
}
