package com.huawei.updatesdk;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.huawei.updatesdk.a.a.c.b.b;
import com.huawei.updatesdk.service.a.a;
import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import com.huawei.updatesdk.service.otaupdate.AppUpdateActivity;
import com.huawei.updatesdk.service.otaupdate.CheckUpdateCallBack;
import com.huawei.updatesdk.service.otaupdate.UpdateParams;
import com.huawei.updatesdk.service.otaupdate.d;
import com.huawei.updatesdk.service.otaupdate.e;
import com.huawei.updatesdk.service.otaupdate.g;
import com.huawei.updatesdk.service.otaupdate.h;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.List;

/* loaded from: classes3.dex */
public final class UpdateSdkAPI {
    public static void checkAppUpdate(Context context, CheckUpdateCallBack checkUpdateCallBack, boolean z, boolean z2) {
        if (context == null) {
            return;
        }
        if (b.a(context)) {
            init(context);
            UpdateParams.Builder builder = new UpdateParams.Builder();
            builder.setIsShowImmediate(z);
            builder.setMustBtnOne(z2);
            AsyncTaskHook.executeOnExecutor(new e(context, builder.build(), checkUpdateCallBack), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), new Void[0]);
            return;
        }
        if (checkUpdateCallBack != null) {
            Intent intent = new Intent();
            intent.putExtra("status", 2);
            checkUpdateCallBack.onUpdateInfo(intent);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, g.b(context, "upsdk_no_available_network_prompt_toast"), 0));
    }

    public static void checkAppUpdate(Context context, UpdateParams updateParams, CheckUpdateCallBack checkUpdateCallBack) {
        if (context == null || updateParams == null || checkUpdateCallBack == null) {
            return;
        }
        init(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = a.a().b();
        if (updateParams.getMinIntervalDay() == 0 || Math.abs(jCurrentTimeMillis - jB) >= updateParams.getMinIntervalDay() * 86400000) {
            if (b.a(context)) {
                a.a().a(jCurrentTimeMillis);
                AsyncTaskHook.executeOnExecutor(new e(context, updateParams, checkUpdateCallBack), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), new Void[0]);
            } else {
                Intent intent = new Intent();
                intent.putExtra("status", 2);
                checkUpdateCallBack.onUpdateInfo(intent);
            }
        }
    }

    public static void checkClientOTAUpdate(Context context, CheckUpdateCallBack checkUpdateCallBack, boolean z, int i, boolean z2) {
        if (context == null || !b.a(context)) {
            return;
        }
        init(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB = a.a().b();
        if (i == 0 || Math.abs(jCurrentTimeMillis - jB) >= i * 86400000) {
            a.a().a(jCurrentTimeMillis);
            UpdateParams.Builder builder = new UpdateParams.Builder();
            builder.setIsShowImmediate(z);
            builder.setMustBtnOne(z2);
            builder.setMinIntervalDay(i);
            e eVar = new e(context, builder.build(), checkUpdateCallBack);
            eVar.a(true);
            AsyncTaskHook.executeOnExecutor(eVar, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), new Void[0]);
        }
    }

    public static void checkTargetAppUpdate(Context context, String str, CheckUpdateCallBack checkUpdateCallBack) {
        if (context == null || TextUtils.isEmpty(str)) {
            if (checkUpdateCallBack != null) {
                Intent intent = new Intent();
                intent.putExtra("status", 1);
                checkUpdateCallBack.onUpdateInfo(intent);
                return;
            }
            return;
        }
        if (checkUpdateCallBack != null) {
            if (!b.a(context)) {
                Intent intent2 = new Intent();
                intent2.putExtra("status", 2);
                checkUpdateCallBack.onUpdateInfo(intent2);
            } else {
                init(context);
                UpdateParams.Builder builder = new UpdateParams.Builder();
                builder.setMustBtnOne(false);
                builder.setTargetPkgName(str);
                AsyncTaskHook.executeOnExecutor(new e(context, builder.build(), checkUpdateCallBack), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(), new Void[0]);
            }
        }
    }

    public static void init(Context context) {
        com.huawei.updatesdk.a.b.a.a.a(context);
    }

    public static void releaseCallBack() {
        d.a().a((CheckUpdateCallBack) null);
        List<AsyncTask> listA = com.huawei.updatesdk.service.d.a.b.a();
        if (listA == null || listA.isEmpty()) {
            return;
        }
        for (AsyncTask asyncTask : listA) {
            if (asyncTask != null) {
                asyncTask.cancel(true);
            }
        }
        listA.clear();
    }

    public static void setAppStorePkgName(String str) {
        h.a().c(str);
    }

    public static void setServiceZone(String str) {
        h.a().a(str);
    }

    public static void showUpdateDialog(Context context, ApkUpgradeInfo apkUpgradeInfo, boolean z) {
        if (context == null || apkUpgradeInfo == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) AppUpdateActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("app_update_parm", apkUpgradeInfo);
        bundle.putBoolean("app_must_btn", z);
        intent.putExtras(bundle);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (ActivityNotFoundException | SecurityException unused) {
        }
    }
}
