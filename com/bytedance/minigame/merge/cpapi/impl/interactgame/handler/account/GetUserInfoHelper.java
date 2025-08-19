package com.bytedance.minigame.merge.cpapi.impl.interactgame.handler.account;

import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GetUserInfoHelper {
    public static final GetUserInfoHelper INSTANCE = new GetUserInfoHelper();

    public final boolean isGetUserInfoNewLogic(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject miniGameSettings = BdpInnerSettingsHelper.getMiniGameSettings("bdp_user_info_config");
        if (miniGameSettings != null) {
            JSONArray jSONArrayOptJSONArray = miniGameSettings.optJSONArray("allow_list");
            if (jSONArrayOptJSONArray != null) {
                String appId = context.getAppInfo().getAppId();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    if (Intrinsics.areEqual(appId, jSONArrayOptJSONArray.optString(i))) {
                        return false;
                    }
                }
            }
            long versionCode = context.getAppInfo().getVersionCode();
            long jOptLong = miniGameSettings.optLong("breaking_change_ddl");
            if (1 <= jOptLong && jOptLong < versionCode) {
                ((AuthorizationService) context.getService(AuthorizationService.class)).getAuthorizeManager().removePermissionRecord(MiniAppPermissions.USER_INFO);
                return true;
            }
        }
        return false;
    }
}
