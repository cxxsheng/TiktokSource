package com.tt.miniapp.business.permission;

import X.C0IYM;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.permission.BdpApiPermissionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.InnerEventHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpApiPermissionServiceImpl implements BdpApiPermissionService {
    public final String TAG = "PermissionService";
    public final Lazy pluginMethodWhitelist$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(518));

    @Override // com.bytedance.bdp.appbase.service.protocol.permission.BdpApiPermissionService
    public void preload() {
        getPluginMethodWhitelist();
    }

    private final JSONObject getPluginMethodWhitelist() {
        return (JSONObject) this.pluginMethodWhitelist$delegate.getValue();
    }

    private final boolean isAllowPlugin(String str, String str2) {
        JSONObject pluginMethodWhitelist;
        JSONArray jSONArrayOptJSONArray;
        if (str == null || str2 == null || (pluginMethodWhitelist = getPluginMethodWhitelist()) == null || (jSONArrayOptJSONArray = pluginMethodWhitelist.optJSONArray(str)) == null) {
            return false;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(str2, jSONArrayOptJSONArray.opt(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.permission.BdpApiPermissionService
    public boolean isApiInBlockList(BdpAppContext appContext, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (Intrinsics.areEqual(str2, "dynamicPlugin") && !isAllowPlugin(str3, str)) {
            BdpLogger.e(this.TAG, "Plugin denied by whitelist", str);
            return true;
        }
        if (!CollectionsKt___CollectionsKt.contains(C0IYM.LIZ(appContext), str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("intercept event:");
        sb.append(str);
        InnerEventHelper.mpTechnologyMsg(appContext, StringBuilderCache.release(sb));
        return true;
    }
}
