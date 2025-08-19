package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.openplatform.IMiniAppLocalService;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class h implements ILocalTestDepend {

    public static final class a {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final boolean enableBoeSkipDomainCheck() {
        return LIZ().getBoolean("enable_boe_skip_domain", false);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final boolean enableBoeSkipHttpCheck() {
        return LIZ().getBoolean("enable_boe_skip_http", false);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final boolean enableUseWebLivePlayerTool() {
        return LIZ().getBoolean("enable_use_web_liveplayer", false);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final boolean enableUseWebVideoTool() {
        return LIZ().getBoolean("enable_use_web_video", false);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final boolean getAlwaysShowGameCenterGuideTip() {
        return LIZ().getBoolean("force_mini_game_always_show_game_center_guide_tip", false);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final boolean getForceMiniGameAddShortcut() {
        return LIZ().getBoolean("force_mini_game_add_shortcut", false);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final String getMiniAppStartMode() {
        String string = LIZ().getString("miniapp_start_mode_config", "default");
        if (string == null) {
            return "default";
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final boolean getSkipEnterPermissionCheck() {
        return LIZ().getBoolean("skip_enter_permission_check", false);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final boolean getSkipMiniGameRealNameAuth() {
        return LIZ().getBoolean("skip_mini_game_real_name_auth", true);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void initHbridDevTool() {
        IMiniAppLocalService miniAppLocalService = LocalTest.get().getMiniAppLocalService();
        if (miniAppLocalService != null) {
            miniAppLocalService.initHbridDevToolInSubProcess();
        }
    }

    public static SharedPreferences LIZ() {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme_micro_app_local_test_config", 4);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final boolean isHbridDevToolEnable() {
        IMiniAppLocalService miniAppLocalService = LocalTest.get().getMiniAppLocalService();
        if (miniAppLocalService != null) {
            return miniAppLocalService.isHbridDevToolEnable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void setHybridDevToolEnable(boolean z) {
        IMiniAppLocalService miniAppLocalService = LocalTest.get().getMiniAppLocalService();
        if (miniAppLocalService != null) {
            miniAppLocalService.setHybridDevToolEnable(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void recordAlwaysShowGameCenterGuideTip(boolean z) {
        LIZ().edit().putBoolean("force_mini_game_always_show_game_center_guide_tip", z).apply();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void recordBoeSkipDomainCheck(boolean z) {
        LIZ().edit().putBoolean("enable_boe_skip_domain", z).apply();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void recordBoeSkipHttpCheck(boolean z) {
        LIZ().edit().putBoolean("enable_boe_skip_http", z).apply();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void recordForceMiniGameAddShortcut(boolean z) {
        LIZ().edit().putBoolean("force_mini_game_add_shortcut", z).apply();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void recordMiniAppStartMode(String startMode) {
        Intrinsics.checkNotNullParameter(startMode, "startMode");
        LIZ().edit().putString("miniapp_start_mode_config", startMode).apply();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void recordSkipEnterPermissionCheck(boolean z) {
        LIZ().edit().putBoolean("skip_enter_permission_check", z).apply();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void recordSkipMiniGameRealNameAuth(boolean z) {
        LIZ().edit().putBoolean("skip_mini_game_real_name_auth", z).apply();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void recordUseWebLivePlayerTool(boolean z) {
        LIZ().edit().putBoolean("enable_use_web_liveplayer", z).apply();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void recordUseWebVideoTool(boolean z) {
        LIZ().edit().putBoolean("enable_use_web_video", z).apply();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend
    public final void handleBulletCardTagClick(ViewGroup containerView, View view) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        IMiniAppLocalService miniAppLocalService = LocalTest.get().getMiniAppLocalService();
        if (miniAppLocalService != null) {
            miniAppLocalService.handleBulletCardTagClick(containerView, view);
        }
    }
}
