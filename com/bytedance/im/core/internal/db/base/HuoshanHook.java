package com.bytedance.im.core.internal.db.base;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class HuoshanHook extends MultiInstanceBaseObject {
    public String a;

    public static final class Companion {
    }

    public static long g3(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(1058597510);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static long h3(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101326, packageInfo)) {
            return packageInfo.lastUpdateTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101326, packageInfo, objArr)) {
            return packageInfo.lastUpdateTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(1058597510);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.lastUpdateTime;
        heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HuoshanHook(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void i3(String str) {
        Boolean boolValueOf;
        int i;
        Context context;
        boolean z;
        if (Intrinsics.areEqual(this.a, str)) {
            return;
        }
        boolean zBooleanValue = false;
        if (getIMClient().getBridge().getAppId() == 8663) {
            if (getSPUtils().a.getBoolean("key_huoshan_old_db_deleted", false)) {
                logd("[IMDBLog]|[IMMsgDb][HuoshanHook]", "sp has value");
                this.a = str;
                return;
            }
            String strRelease = null;
            try {
                context = getIMClient().getContext();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.ba.huo3", "isfirins2", "java/lang/Exception", ProfileManager.VERSION);
                loge("isFirstInstall, but error", e);
            }
            if (context != null) {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0);
                if (g3(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo) == h3(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo)) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
            long uid = getUid();
            Context context2 = getIMClient().getContext();
            if (uid <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[IMDBLog]|[IMMsgDb][HuoshanHook]ensureHuoshanUpgrade uid invalid: ");
                sb.append(uid);
                loge(StringBuilderCache.release(sb));
                i = -1;
            } else if (context2 == null) {
                loge("[IMDBLog]|[IMMsgDb][HuoshanHook]ensureHuoshanUpgrade context is null");
                i = -2;
            } else {
                logi("[IMDBLog]|[IMMsgDb][HuoshanHook]deleteDbFile start");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("encrypted_");
                sb2.append(uid);
                sb2.append("_im.db");
                strRelease = StringBuilderCache.release(sb2);
                File databasePath = context2.getDatabasePath(strRelease);
                Intrinsics.checkNotNullExpressionValue(databasePath, "getDatabasePath(...)");
                if (databasePath.exists()) {
                    logi("[IMDBLog]|[IMMsgDb][HuoshanHook]deleteDbFile exists, delete");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(databasePath);
                    if (databasePath.exists()) {
                        i = 2;
                    } else {
                        i = 3;
                    }
                } else {
                    i = 1;
                }
                logi("[IMDBLog]|[IMMsgDb][HuoshanHook]deleteDbFile end");
                getSPUtils().a.putBoolean("key_huoshan_old_db_deleted", true);
                this.a = str;
            }
            logi("[IMDBLog]|[IMMsgDb][HuoshanHook]", "ensureHuoshanUpgrade complete: isFirstInstall=" + boolValueOf + ", delState=" + i);
            IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
            if (boolValueOf != null) {
                zBooleanValue = boolValueOf.booleanValue();
            }
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_huoshan_del_old_db";
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(zBooleanValue), "is_first_install");
            teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "state");
            if (strRelease != null) {
                teaEventMonitorBuilder.LIZ(strRelease, "db_name");
            }
            teaEventMonitorBuilder.LJ(1.0f);
            return;
        }
        this.a = str;
    }
}
