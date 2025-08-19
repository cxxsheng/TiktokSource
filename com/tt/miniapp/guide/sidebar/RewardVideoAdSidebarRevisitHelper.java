package com.tt.miniapp.guide.sidebar;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RewardVideoAdSidebarRevisitHelper {
    public static final RewardVideoAdSidebarRevisitHelper INSTANCE = new RewardVideoAdSidebarRevisitHelper();

    private final JSONObject getConfigs() {
        return MiniAppSettingsHelper.getSettings("bdp_reward_ad_sidebar_revisit_config");
    }

    private final List<String> getValidEnterPosition() {
        JSONObject configs = getConfigs();
        if (configs != null) {
            return MiniAppSettingsHelper.optListString(configs, "valid_enter_position");
        }
        return null;
    }

    private final List<String> getValidLaunchFrom() {
        JSONObject configs = getConfigs();
        if (configs != null) {
            return MiniAppSettingsHelper.optListString(configs, "valid_launch_from");
        }
        return null;
    }

    public final String getButtonSchema() {
        JSONObject configs = getConfigs();
        if (configs != null) {
            return configs.optString("btn_schema");
        }
        return null;
    }

    public final String getButtonText() {
        JSONObject configs = getConfigs();
        if (configs != null) {
            return configs.optString("btn_text");
        }
        return null;
    }

    public final String getResUrl() {
        JSONObject configs = getConfigs();
        if (configs != null) {
            return configs.optString("res_url");
        }
        return null;
    }

    private final boolean getAbEnable() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_reward_ad_sidebar_revisit_ab_config");
        if (settingJson == null || !settingJson.optBoolean("enable")) {
            return false;
        }
        return true;
    }

    private final boolean isSideMenuInMainPage() {
        return ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).isSideMenuInMainPageSync();
    }

    public final boolean configIsEnabled() {
        JSONObject configs = getConfigs();
        if (configs != null && configs.optBoolean("enable") && getAbEnable() && isSideMenuInMainPage()) {
            return true;
        }
        return false;
    }

    public final boolean isSceneValid(SchemaInfo schemaInfo) {
        List<String> validEnterPosition;
        String strOptString;
        if (schemaInfo == null) {
            return false;
        }
        String launchFrom = schemaInfo.getLaunchFrom();
        JSONObject bdpLog = schemaInfo.getBdpLog();
        String customField = null;
        if (bdpLog != null && (strOptString = bdpLog.optString("enter_position")) != null && strOptString.length() != 0) {
            JSONObject bdpLog2 = schemaInfo.getBdpLog();
            if (bdpLog2 != null) {
                customField = bdpLog2.optString("enter_position");
            }
        } else {
            customField = schemaInfo.getCustomField("enter_position");
            if (customField == null) {
                customField = "";
            }
        }
        List<String> validLaunchFrom = getValidLaunchFrom();
        if (validLaunchFrom == null || (validEnterPosition = getValidEnterPosition()) == null || !validLaunchFrom.contains(launchFrom) || !CollectionsKt___CollectionsKt.contains(validEnterPosition, customField)) {
            return false;
        }
        return true;
    }

    public final void mpSidebarEducationPageShow(BdpAppContext appContext, String funcFrom) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(funcFrom, "funcFrom");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_sidebar_education_page_show", appContext.getAppInfo());
        builder.kv("function_from", funcFrom);
        builder.build().flush();
    }

    public final void mpSidebarEducationPageClick(BdpAppContext appContext, String funcFrom, String clickType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(funcFrom, "funcFrom");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_sidebar_education_page_click", appContext.getAppInfo());
        builder.kv("function_from", funcFrom);
        builder.kv("click_type", clickType);
        builder.build().flush();
    }
}
