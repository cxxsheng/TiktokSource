package com.tt.miniapp.guide;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class RevisitGuideUtil {
    public static final RevisitGuideUtil INSTANCE = new RevisitGuideUtil();

    public final boolean canPreloadLynx(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (SettingsDAO.getInt(appContext.getApplicationContext(), 1, Settings.BDP_REVISIT_GUIDE, Settings.BdpRevisitGuide.PRELOAD_LYNX_OPEN) != 1) {
            return false;
        }
        return true;
    }

    public final List<String> getPopupSchemaLaunchFromList(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        List<String> listString = SettingsDAO.getListString(appContext.getApplicationContext(), Settings.BDP_REVISIT_GUIDE, Settings.BdpRevisitGuide.POPUP_SCHEMA_LAUNCH_FROM_LIST);
        Intrinsics.checkNotNullExpressionValue(listString, "getListString(\n         …_SCHEMA_LAUNCH_FROM_LIST)");
        return listString;
    }

    public final long getShowCaptionDayInterval(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return SettingsDAO.getLong(appContext.getApplicationContext(), 1L, Settings.BDP_REVISIT_GUIDE, Settings.BdpRevisitGuide.SHOW_CAPTION_DAY_INTERVAL);
    }

    public final long getShowCaptionDayTotalCnt(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return SettingsDAO.getLong(appContext.getApplicationContext(), 1L, Settings.BDP_REVISIT_GUIDE, Settings.BdpRevisitGuide.SHOW_CAPTION_DAY_TOTAL_COUNT);
    }

    public final List<String> getShowCaptionLaunchFromList(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        List<String> listString = SettingsDAO.getListString(appContext.getApplicationContext(), Settings.BDP_REVISIT_GUIDE, Settings.BdpRevisitGuide.SHOW_CAPTION_LAUNCH_FROM_LIST);
        Intrinsics.checkNotNullExpressionValue(listString, "getListString(\n         …CAPTION_LAUNCH_FROM_LIST)");
        return listString;
    }

    public final long getShowCaptionTotalCnt(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return SettingsDAO.getLong(appContext.getApplicationContext(), 1L, Settings.BDP_REVISIT_GUIDE, Settings.BdpRevisitGuide.SHOW_CAPTION_TOTAL_COUNT);
    }

    public final String getGuideMainTitle(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String string = SettingsDAO.getString(appContext.getApplicationContext(), ResUtils.getString(R.string.__res_0x7f115aa2), Settings.BDP_REVISIT_GUIDE, Settings.BdpRevisitGuide.GUIDE_MAIN_TITLE);
        Intrinsics.checkNotNullExpressionValue(string, "getString(\n            a…itGuide.GUIDE_MAIN_TITLE)");
        return string;
    }

    public final String getGuideSubTitle(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String string = SettingsDAO.getString(appContext.getApplicationContext(), ResUtils.getString(R.string.__res_0x7f115aa1), Settings.BDP_REVISIT_GUIDE, Settings.BdpRevisitGuide.GUIDE_SUB_TITLE);
        Intrinsics.checkNotNullExpressionValue(string, "getString(\n            a…sitGuide.GUIDE_SUB_TITLE)");
        return string;
    }

    public final void mpRevisitGuidancePushShow(BdpAppContext appContext, String condition, boolean z, String guideType, String awardType) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_revisit_guidance_push_show", appContext.getAppInfo());
        builder.kv("trigger_condition", condition);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.kv("if_new_version_guidance", str);
        builder.kv("guidance_type", guideType);
        builder.kv("award_type", awardType);
        builder.build().flush();
    }

    public final void mpGuidancePushResult(BdpAppContext appContext, String guideType, String awardType, JSONObject jSONObject, boolean z, String noMatchResult) {
        String str;
        String strOptString;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        Intrinsics.checkNotNullParameter(noMatchResult, "noMatchResult");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_guidance_push_result", appContext.getAppInfo());
        String strOptString2 = null;
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("welfare_id");
        }
        String str2 = "";
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        builder.kv("welfare_id", strOptString2);
        builder.kv("award_type", awardType);
        if (jSONObject != null && (strOptString = jSONObject.optString("welfare_id")) != null) {
            str2 = strOptString;
        }
        builder.kv("scene_activity_id", str2);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.kv("push_result", str);
        builder.kv("guidance_type", guideType);
        builder.kv("no_match_reason", noMatchResult);
        builder.build().flush();
    }

    public final void mpRevisitGuidancePushClick(BdpAppContext appContext, String condition, String clickPosition, boolean z, String guideType, String awardType, long j) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(awardType, "awardType");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_revisit_guidance_push_click", appContext.getAppInfo());
        builder.kv("trigger_condition", condition);
        builder.kv("click_position", clickPosition);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builder.kv("if_new_version_guidance", str);
        builder.kv("guidance_type", guideType);
        builder.kv("award_type", awardType);
        builder.kv("duration", Long.valueOf(j));
        builder.build().flush();
    }
}
