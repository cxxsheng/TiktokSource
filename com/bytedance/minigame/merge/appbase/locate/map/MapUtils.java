package com.bytedance.minigame.merge.appbase.locate.map;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class MapUtils {
    public static String getVersionName(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.MapUtils", "gvena", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "MapUtils", e.getStackTrace());
            return "";
        }
    }

    public static List<String> getLocalInstallMap(Context context) {
        ArrayList arrayList = new ArrayList(4);
        if (checkApkExist(context, "com.baidu.BaiduMap")) {
            arrayList.add(context.getResources().getString(R.string.__res_0x7f115ca3));
        }
        if (checkApkExist(context, "com.autonavi.minimap")) {
            arrayList.add(context.getResources().getString(R.string.__res_0x7f115ca5));
        }
        if (checkApkExist(context, "com.tencent.map")) {
            arrayList.add(context.getResources().getString(R.string.__res_0x7f115ca8));
        }
        return arrayList;
    }

    public static boolean checkApkExist(Context context, String str) {
        try {
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.loc7.map.MapUtils", "checkApkExist", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            AppBrandLogger.stacktrace(6, "MapUtils", e.getStackTrace());
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0) == null) {
            return false;
        }
        return true;
    }

    public static void jumpToGaodeMap(Context context, ThirdMapModel thirdMapModel, ThirdMapModel thirdMapModel2) {
        if (thirdMapModel != null && thirdMapModel2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("amapuri://route/plan/?sourceApplication=");
            sb.append(getVersionName(context));
            sb.append("&sname=");
            sb.append(thirdMapModel.getName());
            sb.append("&slat=");
            sb.append(thirdMapModel.getPoint().latitude);
            sb.append("&slon=");
            sb.append(thirdMapModel.getPoint().longitude);
            sb.append("&dname=");
            sb.append(thirdMapModel2.getName());
            sb.append("&dlat=");
            sb.append(thirdMapModel2.getPoint().latitude);
            sb.append("&dlon=");
            sb.append(thirdMapModel2.getPoint().longitude);
            sb.append("&dev=0&t=2");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb))));
        }
    }

    public static void jumpToTencentMap(Context context, ThirdMapModel thirdMapModel, ThirdMapModel thirdMapModel2) {
        if (thirdMapModel != null && thirdMapModel2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("qqmap://map/routeplan?referer=");
            sb.append(getVersionName(context));
            sb.append("&type=walk&from=");
            sb.append(thirdMapModel.getName());
            sb.append("&fromcoord=");
            sb.append(thirdMapModel.getPoint().latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(thirdMapModel.getPoint().longitude);
            sb.append("&to=");
            sb.append(thirdMapModel2.getName());
            sb.append("&tocoord=");
            sb.append(thirdMapModel2.getPoint().latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(thirdMapModel2.getPoint().longitude);
            sb.append("&policy=0");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb))));
        }
    }

    public static void jumpToBaiduMap(Context context, ThirdMapModel thirdMapModel, ThirdMapModel thirdMapModel2) {
        if (thirdMapModel != null && thirdMapModel2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("baidumap://map/direction?coord_type=gcj02&origin_region=");
            sb.append(thirdMapModel.getName());
            sb.append("&origin=name:");
            sb.append(thirdMapModel.getName());
            sb.append("|latlng:");
            sb.append(thirdMapModel.getPoint().latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(thirdMapModel.getPoint().longitude);
            sb.append("&destination_region=");
            sb.append(thirdMapModel2.getName());
            sb.append("&destination=name:");
            sb.append(thirdMapModel2.getName());
            sb.append("|latlng:");
            sb.append(thirdMapModel2.getPoint().latitude);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(thirdMapModel2.getPoint().longitude);
            sb.append("&mode=walking");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb))));
        }
    }
}
