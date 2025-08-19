package com.huawei.updatesdk.service.otaupdate;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.service.appmgr.bean.ApkUpgradeInfo;
import com.huawei.updatesdk.service.e.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public class e extends AsyncTask<Void, Void, com.huawei.updatesdk.a.b.d.a.d> {
    public Context a;
    public CheckUpdateCallBack b;
    public UpdateParams c;
    public Toast d;
    public boolean e;
    public List<String> f = new ArrayList();
    public com.huawei.updatesdk.a.b.d.b g;

    public e(Context context, UpdateParams updateParams, CheckUpdateCallBack checkUpdateCallBack) {
        this.c = updateParams;
        this.a = context;
        this.b = checkUpdateCallBack;
        h.a().a(updateParams.getServiceZone());
        if (TextUtils.isEmpty(h.a().b())) {
            h.a().c(updateParams.getAppStorePkgName());
        }
    }

    private PackageInfo a(Context context, String str) {
        PackageInfo packageInfoA = com.huawei.updatesdk.service.e.c.a(str, context);
        if (packageInfoA != null) {
            return packageInfoA;
        }
        PackageInfo packageInfo = new PackageInfo();
        m727xa67e165a(packageInfo, str);
        packageInfo.versionName = "1.0";
        packageInfo.versionCode = 1;
        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.targetSdkVersion = 19;
        packageInfo.applicationInfo = applicationInfo;
        return packageInfo;
    }

    private com.huawei.updatesdk.a.b.d.a.d a(Context context, List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(context, it.next()));
        }
        com.huawei.updatesdk.service.appmgr.bean.a aVarA = com.huawei.updatesdk.service.appmgr.bean.a.a(arrayList);
        aVarA.a(0);
        if (isCancelled()) {
            return null;
        }
        com.huawei.updatesdk.a.b.d.b bVar = new com.huawei.updatesdk.a.b.d.b(aVarA, null);
        this.g = bVar;
        return bVar.a();
    }

    private void a(Context context, ApkUpgradeInfo apkUpgradeInfo) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) AppUpdateActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable("app_update_parm", apkUpgradeInfo);
        bundle.putBoolean("app_must_btn", this.c.isMustBtnOne());
        intent.putExtras(bundle);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        } catch (ActivityNotFoundException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("go AppUpdateActivity error: ");
            sb.append(e.toString());
            com.huawei.updatesdk.a.a.b.a.a.a.d("CheckOtaAndUpdataTask", StringBuilderCache.release(sb));
        }
    }

    private void a(List<ApkUpgradeInfo> list) {
        if (i.a(list)) {
            return;
        }
        for (ApkUpgradeInfo apkUpgradeInfo : list) {
            if (apkUpgradeInfo != null && !TextUtils.isEmpty(apkUpgradeInfo.getFullDownUrl_())) {
                apkUpgradeInfo.setDownurl_(apkUpgradeInfo.getFullDownUrl_());
            }
        }
    }

    private boolean a() {
        return !this.e && TextUtils.isEmpty(this.c.getTargetPkgName()) && i.a(this.c.getPackageList());
    }

    private void b() {
        Toast toast = this.d;
        if (toast != null) {
            toast.cancel();
        }
    }

    private void b(com.huawei.updatesdk.a.b.d.a.d dVar) {
        if (this.b != null) {
            Intent intent = new Intent();
            intent.putExtra("status", 6);
            if (dVar.d() != null) {
                intent.putExtra("failcause", dVar.d().ordinal());
            }
            intent.putExtra("failreason", dVar.e());
            intent.putExtra("responsecode", dVar.b());
            this.b.onUpdateInfo(intent);
            this.b.onUpdateStoreError(dVar.a());
        }
    }

    /* renamed from: com_huawei_updatesdk_service_otaupdate_e_-1515825094_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static void m727xa67e165a(PackageInfo packageInfo, String str) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            packageInfo.packageName = str;
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            packageInfo.packageName = str;
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1515825094);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            resultPreInvoke.getReturnValue();
        } else {
            packageInfo.packageName = str;
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, null, extraInfo, true);
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.huawei.updatesdk.a.b.d.a.d doInBackground(Void... voidArr) throws ExecutionException, InterruptedException, TimeoutException {
        com.huawei.updatesdk.a.a.b.a.a.a.a("CheckOtaAndUpdataTask", "CheckOtaAndUpdataTask doInBackground");
        com.huawei.updatesdk.service.d.a.b.a(this);
        if (Build.VERSION.SDK_INT < 24 && com.huawei.updatesdk.a.a.c.a.b.d() != 0 && com.huawei.updatesdk.service.e.c.a(com.huawei.updatesdk.a.b.a.a.a().b()) == c.a.NOT_INSTALLED && !com.huawei.updatesdk.service.e.c.c()) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("CheckOtaAndUpdataTask", "api <24,HiApp not installed and no permission");
            return null;
        }
        h.a().a(this.a);
        com.huawei.updatesdk.a.b.d.a.c.a(com.huawei.updatesdk.a.a.c.a.b.a(this.a, g.c(this.a, "upsdk_store_url")));
        String targetPkgName = this.c.getTargetPkgName();
        if (TextUtils.isEmpty(targetPkgName)) {
            targetPkgName = this.a.getPackageName();
        }
        if (!i.a(this.c.getPackageList())) {
            this.f.addAll(this.c.getPackageList());
        } else if (!TextUtils.isEmpty(targetPkgName)) {
            this.f.add(targetPkgName);
        }
        com.huawei.updatesdk.service.a.a.a().a(h.a().c());
        return a(this.a, this.f);
    }

    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(com.huawei.updatesdk.a.b.d.a.d dVar) {
        ArrayList<ApkUpgradeInfo> arrayList;
        com.huawei.updatesdk.service.d.a.b.a().remove(this);
        b();
        if (dVar == null) {
            if (this.b != null) {
                Intent intent = new Intent();
                intent.putExtra("status", 3);
                this.b.onUpdateInfo(intent);
                return;
            }
            return;
        }
        int iB = dVar.b();
        if (dVar.a() == 0 && dVar.c() == 0) {
            com.huawei.updatesdk.service.appmgr.bean.b bVar = (com.huawei.updatesdk.service.appmgr.bean.b) dVar;
            arrayList = bVar.list_;
            if (!i.a(bVar.notRcmList_)) {
                bVar.notRcmList_.get(0);
            }
            a(arrayList);
            if (i.a(arrayList) && this.b != null) {
                Intent intent2 = new Intent();
                intent2.putExtra("status", 3);
                intent2.putExtra("responsecode", iB);
                this.b.onUpdateInfo(intent2);
            }
        } else {
            b(dVar);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get app update msg failed,responseCode is ");
            sb.append(dVar.a());
            com.huawei.updatesdk.a.a.b.a.a.a.d("CheckOtaAndUpdataTask", StringBuilderCache.release(sb));
            arrayList = null;
        }
        if (i.a(arrayList)) {
            if (a()) {
                Context context = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, g.b(context, "upsdk_update_check_no_new_version"), 0));
                return;
            }
            return;
        }
        ApkUpgradeInfo apkUpgradeInfo = arrayList.get(0);
        if (this.b != null) {
            Intent intent3 = new Intent();
            intent3.putExtra("updatesdk_update_info", (Serializable) apkUpgradeInfo);
            intent3.putParcelableArrayListExtra("updatesdk_update_info_list", arrayList);
            intent3.putExtra("status", 7);
            intent3.putExtra("responsecode", iB);
            this.b.onUpdateInfo(intent3);
        }
        if (this.c.isShowImmediate()) {
            a(this.a, apkUpgradeInfo);
        }
    }

    public void a(boolean z) {
        this.e = z;
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        super.onCancelled();
        com.huawei.updatesdk.a.b.d.b bVar = this.g;
        if (bVar != null) {
            bVar.d();
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() throws Resources.NotFoundException {
        super.onPreExecute();
        d.a().a(this.b);
        if (a()) {
            Context context = this.a;
            Toast toastMakeText = Toast.makeText(context, g.b(context, "upsdk_checking_update_prompt"), 1);
            this.d = toastMakeText;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
        }
    }
}
