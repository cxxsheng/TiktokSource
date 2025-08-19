package com.bytedance.minigame.merge.appbase.auth.filter;

import X.C472780IZd;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class InnerPermissionWhiteListManager {
    public static final Companion Companion = new Companion();
    public static volatile InnerPermissionWhiteListManager instance;
    public final String appId;
    public boolean isWhiteListAppId;
    public final int maxRetryTimes;
    public final HashMap<Integer, Integer> permissionRetryTimesMap = new HashMap<>();

    public static final class Companion {
        public final InnerPermissionWhiteListManager getInstance(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            InnerPermissionWhiteListManager innerPermissionWhiteListManager = InnerPermissionWhiteListManager.instance;
            if (innerPermissionWhiteListManager == null) {
                synchronized (this) {
                    innerPermissionWhiteListManager = InnerPermissionWhiteListManager.instance;
                    if (innerPermissionWhiteListManager == null) {
                        innerPermissionWhiteListManager = new InnerPermissionWhiteListManager(appId);
                        InnerPermissionWhiteListManager.instance = innerPermissionWhiteListManager;
                    }
                }
            }
            return innerPermissionWhiteListManager;
        }
    }

    public final boolean canPermissionRetryAgain(BdpPermission permission) {
        Integer num;
        Intrinsics.checkNotNullParameter(permission, "permission");
        Integer num2 = 0;
        if (!this.isWhiteListAppId) {
            return false;
        }
        if (this.permissionRetryTimesMap.containsKey(Integer.valueOf(permission.getPermissionId())) && (num = this.permissionRetryTimesMap.get(Integer.valueOf(permission.getPermissionId()))) != null) {
            num2 = num;
        }
        if (num2.intValue() >= this.maxRetryTimes) {
            return false;
        }
        return true;
    }

    public InnerPermissionWhiteListManager(String str) {
        int iOptInt;
        this.appId = str;
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL(GameSettings.MG_AUTHORIZE_CONFIG.toString());
        if (jSONObjectLIZLLL != null) {
            iOptInt = jSONObjectLIZLLL.optInt("max_retry_times");
        } else {
            iOptInt = 0;
        }
        this.maxRetryTimes = iOptInt;
        JSONArray jSONArray = (jSONObjectLIZLLL == null || (jSONArray = jSONObjectLIZLLL.optJSONArray("allow_list")) == null) ? new JSONArray() : jSONArray;
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (jSONArray.optString(i).equals(this.appId)) {
                this.isWhiteListAppId = true;
                return;
            }
        }
    }

    public final void markPermissionRequest(List<? extends BdpPermission> permissionList) {
        Intrinsics.checkNotNullParameter(permissionList, "permissionList");
        for (BdpPermission bdpPermission : permissionList) {
            if (this.permissionRetryTimesMap.containsKey(Integer.valueOf(bdpPermission.getPermissionId()))) {
                Integer num = this.permissionRetryTimesMap.get(Integer.valueOf(bdpPermission.getPermissionId()));
                if (num == null) {
                    num = 0;
                }
                Intrinsics.checkNotNullExpressionValue(num, "permissionRetryTimesMap[…ission.permissionId] ?: 0");
                this.permissionRetryTimesMap.put(Integer.valueOf(bdpPermission.getPermissionId()), Integer.valueOf(num.intValue() + 1));
            } else {
                this.permissionRetryTimesMap.put(Integer.valueOf(bdpPermission.getPermissionId()), 1);
            }
        }
    }
}
