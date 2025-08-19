package com.tt.miniapp.map.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaAppJumpService;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.map.model.ThirdMapModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes30.dex */
public class MapUtils {
    public static final BdpBpeaAppJumpService appJumpService = (BdpBpeaAppJumpService) BdpManager.getInst().getService(BdpBpeaAppJumpService.class);

    public static List<String> getLocalInstallMap(Context context) {
        ArrayList arrayList = new ArrayList(4);
        if (checkApkExist(context, "com.baidu.BaiduMap")) {
            arrayList.add(ResUtils.getString(R.string.__res_0x7f110ca1));
        }
        if (checkApkExist(context, "com.autonavi.minimap")) {
            arrayList.add(ResUtils.getString(R.string.__res_0x7f110ca3));
        }
        if (checkApkExist(context, "com.tencent.map")) {
            arrayList.add(ResUtils.getString(R.string.__res_0x7f110ca6));
        }
        return arrayList;
    }

    public static String getVersionName(Context context) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.map.ut.MapUtils", "gvena", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
            return "";
        }
    }

    public static void jumpToBaiduMap(Context context, ThirdMapModel thirdMapModel) {
        jumpToBaiduMap(context, null, thirdMapModel);
    }

    public static void jumpToGaodeMap(Context context, ThirdMapModel thirdMapModel) {
        jumpToGaodeMap(context, null, thirdMapModel);
    }

    public static void jumpToTencentMap(Context context, ThirdMapModel thirdMapModel) {
        jumpToTencentMap(context, null, thirdMapModel);
    }

    public static boolean checkApkExist(Context context, String str) {
        try {
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.map.ut.MapUtils", "checkApkExist", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            BdpLogger.printStacktrace(e);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 0) == null) {
            return false;
        }
        return true;
    }

    public static void jumpToBaiduMap(Context context, ThirdMapModel thirdMapModel, ThirdMapModel thirdMapModel2) {
        String strRelease;
        if (context != null && thirdMapModel2 != null) {
            if (thirdMapModel != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("origin_region=");
                sb.append(thirdMapModel.getName());
                sb.append("&origin=name:");
                sb.append(thirdMapModel.getName());
                sb.append("|latlng:");
                sb.append(thirdMapModel.toBD09().getPoint().latitude);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(thirdMapModel.toBD09().getPoint().longitude);
                sb.append("&");
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("baidumap://map/direction?");
            sb2.append(strRelease);
            sb2.append("destination_region=");
            sb2.append(thirdMapModel2.getName());
            sb2.append("&destination=name:");
            sb2.append(thirdMapModel2.getName());
            sb2.append("|latlng:");
            sb2.append(thirdMapModel2.toBD09().getPoint().latitude);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(thirdMapModel2.toBD09().getPoint().longitude);
            sb2.append("&mode=driving");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb2)));
            ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "jumpMap", intent);
            appJumpService.startActivity(context, intent, "bpea-miniapp_jumpToBaiduMap_startActivity");
        }
    }

    public static void jumpToGaodeMap(Context context, ThirdMapModel thirdMapModel, ThirdMapModel thirdMapModel2) {
        String strRelease;
        if (context != null && thirdMapModel2 != null) {
            if (thirdMapModel != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("&sname=");
                sb.append(thirdMapModel.getName());
                sb.append("&slat=");
                sb.append(thirdMapModel.getPoint().latitude);
                sb.append("&slon=");
                sb.append(thirdMapModel.getPoint().longitude);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("amapuri://route/plan/?sourceApplication=");
            sb2.append(getVersionName(context));
            sb2.append(strRelease);
            sb2.append("&dname=");
            sb2.append(thirdMapModel2.getName());
            sb2.append("&dlat=");
            sb2.append(thirdMapModel2.getPoint().latitude);
            sb2.append("&dlon=");
            sb2.append(thirdMapModel2.getPoint().longitude);
            sb2.append("&dev=0&t=0");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb2)));
            ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "jumpMap", intent);
            appJumpService.startActivity(context, intent, "bpea-miniapp_jumpToGaodeMap_startActivity");
        }
    }

    public static void jumpToTencentMap(Context context, ThirdMapModel thirdMapModel, ThirdMapModel thirdMapModel2) {
        String strRelease;
        if (context != null && thirdMapModel2 != null) {
            if (thirdMapModel != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("&from=");
                sb.append(thirdMapModel.getName());
                sb.append("&fromcoord=");
                sb.append(thirdMapModel.getPoint().latitude);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(thirdMapModel.getPoint().longitude);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("qqmap://map/routeplan?referer=");
            sb2.append(getVersionName(context));
            sb2.append("&type=drive");
            sb2.append(strRelease);
            sb2.append("&to=");
            sb2.append(thirdMapModel2.getName());
            sb2.append("&tocoord=");
            sb2.append(thirdMapModel2.getPoint().latitude);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(thirdMapModel2.getPoint().longitude);
            sb2.append("&policy=0");
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(StringBuilderCache.release(sb2)));
            ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "jumpMap", intent);
            appJumpService.startActivity(context, intent, "bpea-miniapp_jumpToTencentMap_startActivity");
        }
    }
}
