package com.bytedance.minigame.merge.appbase.service.shortcut;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.game.DiversionTool;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes30.dex */
public class ShortcutEventReporter {
    public static String getTriggerType(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 6 ? "setting_back" : "user_exit" : "update_guide" : "game_auto" : "user_setting" : "api";
    }

    public static void reportDialogShow(BdpAppContext bdpAppContext) {
        AppBrandLogger.d("ShortcutEventReporter", "mp_add_desktop_icon_pop_up");
        new BdpAppEvent.Builder("mp_add_desktop_icon_pop_up", bdpAppContext.getAppInfo()).build().flush();
    }

    public static void reportLearnMore(BdpAppContext bdpAppContext) {
        AppBrandLogger.d("ShortcutEventReporter", "mp_add_desktop_icon_learn_more_show");
        new BdpAppEvent.Builder("mp_add_desktop_icon_learn_more_show", bdpAppContext.getAppInfo()).build().flush();
    }

    public static void reportMicroDownloadShow(BdpAppContext bdpAppContext) {
        AppBrandLogger.d("ShortcutEventReporter", "mp_miniapk_download_popup_show");
        new BdpAppEvent.Builder("mp_miniapk_download_popup_show", bdpAppContext.getAppInfo()).build().flush();
    }

    public static void reportClick(BdpAppContext bdpAppContext, String str) {
        AppBrandLogger.d("ShortcutEventReporter", "mp_add_desktop_icon_click", "params", str);
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_icon_click", bdpAppContext.getAppInfo());
        builder.kv("group_id", ((DiversionTool) bdpAppContext.getService(DiversionTool.class)).getRealtimeGroupId());
        builder.kv("trigger_by", str);
        builder.build().flush();
    }

    public static void reportDialogOption(BdpAppContext bdpAppContext, String str) {
        AppBrandLogger.d("ShortcutEventReporter", "mp_add_desktop_icon_select_option");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_icon_select_option", bdpAppContext.getAppInfo());
        builder.kv("select_option", str);
        builder.build().flush();
    }

    public static void reportMicroDownloadClick(BdpAppContext bdpAppContext, String str) {
        AppBrandLogger.d("ShortcutEventReporter", "mp_miniapk_download_popup_click");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_miniapk_download_popup_click", bdpAppContext.getAppInfo());
        builder.kv("result", str);
        builder.build().flush();
    }

    public static void reportDownloadResult(BdpAppContext bdpAppContext, String str, String str2) {
        AppBrandLogger.d("ShortcutEventReporter", "mp_add_desktop_download_result", "params", str);
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_download_result", bdpAppContext.getAppInfo());
        builder.kv("result_type", str);
        builder.kv("trigger_by", str2);
        builder.build().flush();
    }

    public static void reportInstallResult(BdpAppContext bdpAppContext, String str, String str2) {
        AppBrandLogger.d("ShortcutEventReporter", "mp_add_desktop_install_result", "params", str);
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_install_result", bdpAppContext.getAppInfo());
        builder.kv("result_type", str);
        builder.kv("trigger_by", str2);
        builder.build().flush();
    }

    public static void reportResult(BdpAppContext bdpAppContext, String str, String str2, String str3, String str4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        AppBrandLogger.d("ShortcutEventReporter", "mp_add_desktop_icon_click_result", "params", StringBuilderCache.release(sb), str2);
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_add_desktop_icon_click_result", bdpAppContext.getAppInfo());
        builder.kv("desktop_type", str4);
        builder.kv("result_type", str);
        builder.kv("error_msg", str2);
        builder.kv("trigger_by", str3);
        builder.build().flush();
    }
}
