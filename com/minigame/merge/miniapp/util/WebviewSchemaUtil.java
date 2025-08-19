package com.minigame.merge.miniapp.util;

import X.C0JOC;
import X.C484670Iso;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.service.protocol.domains.DomainService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.utils.PhoneCallHelper;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes4.dex */
public class WebviewSchemaUtil extends ContextService<C484670Iso> {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public static boolean isLark() {
        String appId = HostAppInfoUtil.getInstance().getAppId();
        if (!"1161".equals(appId) && !"1664".equals(appId)) {
            return false;
        }
        return true;
    }

    public WebviewSchemaUtil(C484670Iso c484670Iso) {
        super(c484670Iso);
    }

    public static String getSchema(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return "";
        }
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme)) {
            return "";
        }
        return scheme;
    }

    public boolean isDefaultSchema(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.equals("wss") || lowerCase.equals("https")) {
            z = true;
        }
        GameAppInfo gameAppInfo = getAppContext().e;
        if (gameAppInfo == null || ((gameAppInfo.isLocalTest() && !gameAppInfo.isAudit()) || isLark())) {
            return z | lowerCase.equals("http");
        }
        return z;
    }

    public boolean isWhiteList(String str, String str2) {
        AppBrandLogger.d("WebviewSchemaUtil", "isWhiteList =  url ", str2);
        if (!TextUtils.isEmpty(str2)) {
            String lowerCase = str2.toLowerCase();
            if (lowerCase.equals("tel") || lowerCase.equals("mailto") || lowerCase.equals("sms")) {
                return true;
            }
        }
        Map<String, List<String>> domainMap = ((DomainService) getAppContext().getService(DomainService.class)).getDomainMap();
        if (domainMap == null || domainMap.isEmpty() || !domainMap.containsKey(str) || domainMap.get(str) == null || !domainMap.get(str).contains(str2)) {
            return false;
        }
        return true;
    }

    public boolean openSchema(String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.getDefault());
        if (lowerCase.startsWith("tel")) {
            if (lowerCase.startsWith("tel")) {
                try {
                    PhoneCallHelper.markPhoneCall(HostAppInfoUtil.getHostApplication(), str2);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.web52", "opscwfla6", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("WebviewSchemaUtilFlavor", "openSchema tel", e);
                    return false;
                }
            }
            return false;
        }
        if (lowerCase.startsWith("mailto")) {
            try {
                Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(str2));
                intent.setFlags(268435456);
                FragmentActivity currentActivity = getAppContext().getCurrentActivity();
                if (currentActivity == null) {
                    return true;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
                return true;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.uti.web48", "senmai2", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("WebviewSchemaUtil", e2);
                return false;
            }
        }
        try {
            Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str2));
            intent2.setFlags(268435456);
            FragmentActivity currentActivity2 = getAppContext().getCurrentActivity();
            if (currentActivity2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity2, intent2);
            }
            C0JOC.LIZ(getAppContext(), str2);
            return true;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.uti.web48", "act1otsc", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("WebviewSchemaUtil", e3);
            return false;
        }
    }
}
