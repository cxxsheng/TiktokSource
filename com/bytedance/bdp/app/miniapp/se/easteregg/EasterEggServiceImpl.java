package com.bytedance.bdp.app.miniapp.se.easteregg;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.diagnose.RuntimeContextLogService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.easteregg.EasterEggService;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.usability.UsabilityReportService;
import com.tt.miniapp.report.usability.model.DiagnoseType;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.NetUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class EasterEggServiceImpl extends EasterEggService {
    public final BdpAppContext a;
    public final String b;
    public String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasterEggServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.a = bdpAppContext;
        this.b = "EasterEggServiceImpl";
        this.c = String.valueOf(System.currentTimeMillis());
    }

    @Override // com.tt.miniapp.easteregg.EasterEggService
    public void openEasterPage(Context context, BdpAppContext appContext) {
        UsabilityReportService usabilityReportService;
        AppbrandViewWindowBase topNormalViewWindow;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnable() = ");
        Application application = BdpBaseApp.getApplication();
        Settings settings = Settings.BDP_STABILITY_CONFIG;
        Settings.BdpStabilityConfig bdpStabilityConfig = Settings.BdpStabilityConfig.SECRET_DIAGNOSIS_ENABLE;
        sb.append(SettingsDAO.getBoolean(application, false, settings, bdpStabilityConfig));
        BdpLogger.d(str, StringBuilderCache.release(sb));
        if (SettingsDAO.getBoolean(BdpBaseApp.getApplication(), false, settings, bdpStabilityConfig)) {
            if (NetUtil.isNetworkAvailable(context) && (usabilityReportService = (UsabilityReportService) getAppContext().getService(UsabilityReportService.class)) != null && (topNormalViewWindow = ((MiniAppViewService) usabilityReportService.getAppContext().getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow()) != null) {
                this.c = String.valueOf(System.currentTimeMillis());
                usabilityReportService.collectAndReportMessages(topNormalViewWindow.getCurrentPage(), DiagnoseType.NATIVE_DIAGNOSIS, this.c);
            }
            String uniqueId = getAppContext().getUniqueId();
            String str2 = this.c;
            Intent intent = new Intent(context, (Class<?>) EasterEggActivity.class);
            intent.putExtra("key_unique_id", uniqueId);
            intent.putExtra("key_direct_url", "https://developer.toutiao.com/diagnose/");
            intent.putExtra("timestamp", str2);
            intent.addFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            ((RuntimeContextLogService) this.a.getService(RuntimeContextLogService.class)).baseEnv();
            ((RuntimeContextLogService) this.a.getService(RuntimeContextLogService.class)).authorizeEnv();
        }
    }
}
