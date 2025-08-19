package com.huawei.hms.utils;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.PackageManagerHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.xiaomi.mipush.sdk.Constants;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class HMSPackageManager {
    public static HMSPackageManager l;

    /* renamed from: m, reason: collision with root package name */
    public static final Object f8201m = new Object();
    public static final Object n = new Object();
    public static final Object o = new Object();
    public final Context a;
    public final PackageManagerHelper b;
    public String c;
    public String d;
    public int e;
    public String f;
    public String g;
    public String h;
    public int i;
    public int j;
    public long k;

    /* renamed from: com_huawei_hms_utils_HMSPackageManager_-982158015_android_content_pm_ApplicationInfo_packageName, reason: not valid java name */
    public static String m712x2c5b86ba(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-982158015);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static String com_huawei_hms_utils_HMSPackageManager_2104569235_android_content_pm_ApplicationInfo_packageName(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(2104569235);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    public String getInnerServiceAction() {
        return "com.huawei.hms.core.internal";
    }

    public void resetMultiServiceState() {
        d();
    }

    public String getHMSFingerprint() {
        String str = this.d;
        if (str == null) {
            return HuaweiApiAvailability.SERVICES_SIGNATURE;
        }
        return str;
    }

    public final void a() {
        new TransmitThread(new a(), "Thread-asyncOnceCheckMDMState").start();
    }

    public final void e() {
        synchronized (n) {
            this.c = null;
            this.d = null;
            this.e = 0;
        }
    }

    public int getHmsMultiServiceVersion() {
        return this.b.getPackageVersionCode(getHMSPackageNameForMultiService());
    }

    public int getHmsVersionCode() {
        return this.b.getPackageVersionCode(getHMSPackageName());
    }

    public String getServiceAction() {
        if (!TextUtils.isEmpty(this.h)) {
            return this.h;
        }
        return "com.huawei.hms.core.aidlservice";
    }

    public final void d() {
        synchronized (n) {
            this.f = null;
            this.g = null;
            this.h = null;
            this.i = 0;
        }
    }

    public void refresh() {
        if (TextUtils.isEmpty(this.c) || TextUtils.isEmpty(this.d)) {
            i();
        }
    }

    public void refreshForMultiService() {
        if (TextUtils.isEmpty(this.f) || TextUtils.isEmpty(this.g)) {
            j();
        }
    }

    public final boolean b() {
        String hmsPath = ReadApkFileUtil.getHmsPath(this.a);
        if (hmsPath == null) {
            HMSLog.i("HMSPackageManager", "hmsPath is null!");
            return false;
        }
        if (!ReadApkFileUtil.isCertFound(hmsPath)) {
            HMSLog.i("HMSPackageManager", "NO huawer.cer in HMS!");
            return false;
        }
        if (!ReadApkFileUtil.checkSignature()) {
            HMSLog.i("HMSPackageManager", "checkSignature fail!");
            return false;
        }
        if (!ReadApkFileUtil.verifyApkHash(hmsPath)) {
            HMSLog.i("HMSPackageManager", "verifyApkHash fail!");
            return false;
        }
        return true;
    }

    public String getHMSPackageNameForMultiService() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageNameForMultiService");
        refreshForMultiService();
        String str = this.f;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.b.getPackageStates(str))) {
                HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                j();
            }
            String str2 = this.f;
            if (str2 != null) {
                return str2;
            }
            return HuaweiApiAvailability.SERVICES_PACKAGE;
        }
        return HuaweiApiAvailability.SERVICES_PACKAGE;
    }

    public class a implements Runnable {
        public CallbackRunnable _d_p;

        /* renamed from: com_huawei_hms_utils_HMSPackageManager$a_-693752295_android_content_pm_ApplicationInfo_packageName, reason: not valid java name */
        public static String m713x9571d440(ApplicationInfo applicationInfo) {
            if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
                return applicationInfo.packageName;
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
                return applicationInfo.packageName;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
            extraInfo.setHashTokenValue(-693752295);
            extraInfo.psm = 1;
            Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return (String) resultPreInvoke.getReturnValue();
            }
            String str = applicationInfo.packageName;
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
            return str;
        }

        @Override // java.lang.Runnable
        public void run() {
            HMSLog.i("HMSPackageManager", "enter asyncOnceCheckMDMState");
            Iterator<ResolveInfo> it = HMSPackageManager.this.a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128).iterator();
            while (it.hasNext()) {
                if (HuaweiApiAvailability.SERVICES_PACKAGE.equals(m713x9571d440(it.next().serviceInfo.applicationInfo))) {
                    HMSPackageManager.this.c();
                }
            }
            HMSLog.i("HMSPackageManager", "quit asyncOnceCheckMDMState");
        }

        public a() {
        }
    }

    public final int c() {
        synchronized (o) {
            HMSLog.i("HMSPackageManager", "enter checkHmsIsSpoof");
            long packageFirstInstallTime = this.b.getPackageFirstInstallTime(HuaweiApiAvailability.SERVICES_PACKAGE);
            int i = 1;
            if (this.j != 3 && this.k == packageFirstInstallTime) {
                HMSLog.i("HMSPackageManager", O.C("quit checkHmsIsSpoof cached state: ", a(this.j)));
                return this.j;
            }
            if (b()) {
                i = 2;
            }
            this.j = i;
            this.k = this.b.getPackageFirstInstallTime(HuaweiApiAvailability.SERVICES_PACKAGE);
            HMSLog.i("HMSPackageManager", O.C("quit checkHmsIsSpoof state: ", a(this.j)));
            return this.j;
        }
    }

    public String getHMSPackageName() {
        HMSLog.i("HMSPackageManager", "Enter getHMSPackageName");
        refresh();
        String str = this.c;
        if (str != null) {
            if (PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.b.getPackageStates(str))) {
                HMSLog.i("HMSPackageManager", "The package name is not installed and needs to be refreshed again");
                i();
            }
            String str2 = this.c;
            if (str2 != null) {
                return str2;
            }
        }
        if (!PackageManagerHelper.PackageStates.NOT_INSTALLED.equals(this.b.getPackageStates(HuaweiApiAvailability.SERVICES_PACKAGE))) {
            HuaweiApiAvailability.SERVICES_SIGNATURE.equalsIgnoreCase(this.b.getPackageSignature(HuaweiApiAvailability.SERVICES_PACKAGE));
        }
        return HuaweiApiAvailability.SERVICES_PACKAGE;
    }

    public PackageManagerHelper.PackageStates getHMSPackageStates() {
        synchronized (f8201m) {
            refresh();
            PackageManagerHelper.PackageStates packageStates = this.b.getPackageStates(this.c);
            PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
            if (packageStates == packageStates2) {
                e();
                return packageStates2;
            }
            if (HuaweiApiAvailability.SERVICES_PACKAGE.equals(this.c) && c() == 1) {
                return PackageManagerHelper.PackageStates.SPOOF;
            }
            if (packageStates == PackageManagerHelper.PackageStates.ENABLED && !this.d.equals(this.b.getPackageSignature(this.c))) {
                return packageStates2;
            }
            return packageStates;
        }
    }

    public PackageManagerHelper.PackageStates getHMSPackageStatesForMultiService() {
        synchronized (f8201m) {
            refreshForMultiService();
            PackageManagerHelper.PackageStates packageStates = this.b.getPackageStates(this.f);
            PackageManagerHelper.PackageStates packageStates2 = PackageManagerHelper.PackageStates.NOT_INSTALLED;
            if (packageStates == packageStates2) {
                d();
                return packageStates2;
            }
            if (HuaweiApiAvailability.SERVICES_PACKAGE.equals(this.f) && c() == 1) {
                return PackageManagerHelper.PackageStates.SPOOF;
            }
            if (packageStates == PackageManagerHelper.PackageStates.ENABLED && !this.g.equals(this.b.getPackageSignature(this.f))) {
                return packageStates2;
            }
            return packageStates;
        }
    }

    public final void i() {
        synchronized (n) {
            Pair<String, String> pairF = f();
            if (pairF == null) {
                HMSLog.e("HMSPackageManager", "<initHmsPackageInfo> Failed to find HMS apk");
                e();
                return;
            }
            this.c = (String) pairF.first;
            this.d = (String) pairF.second;
            this.e = this.b.getPackageVersionCode(getHMSPackageName());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<initHmsPackageInfo> Succeed to find HMS apk: ");
            sb.append(this.c);
            sb.append(" version: ");
            sb.append(this.e);
            HMSLog.i("HMSPackageManager", StringBuilderCache.release(sb));
        }
    }

    public final void j() {
        synchronized (n) {
            Pair<String, String> pairG = g();
            if (pairG == null) {
                HMSLog.e("HMSPackageManager", "<initHmsPackageInfoForMultiService> Failed to find HMS apk");
                d();
                return;
            }
            this.f = (String) pairG.first;
            this.g = (String) pairG.second;
            this.i = this.b.getPackageVersionCode(getHMSPackageNameForMultiService());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<initHmsPackageInfoForMultiService> Succeed to find HMS apk: ");
            sb.append(this.f);
            sb.append(" version: ");
            sb.append(this.i);
            HMSLog.i("HMSPackageManager", StringBuilderCache.release(sb));
        }
    }

    public final boolean k() {
        Bundle bundle;
        PackageManager packageManager = this.a.getPackageManager();
        if (packageManager == null) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to get 'PackageManager' instance.");
            return true;
        }
        try {
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.");
        } catch (RuntimeException e) {
            HMSLog.e("HMSPackageManager", "In isMinApkVersionEffective, Failed to read meta data for HMSCore API level.", e);
            return true;
        }
        if (!TextUtils.isEmpty(this.h) && (this.h.equals("com.huawei.hms.core") || this.h.equals("com.huawei.hms.core.internal"))) {
            HMSLog.i("HMSPackageManager", O.C("action = ", this.h, " exist"));
            return false;
        }
        ApplicationInfo applicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, getHMSPackageName(), 128).applicationInfo;
        if (applicationInfo != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("com.huawei.hms.kit.api_level:hmscore") && (getHmsVersionCode() >= 50000000 || getHmsVersionCode() <= 19999999)) {
            HMSLog.i("HMSPackageManager", "MinApkVersion is disabled.");
            return false;
        }
        return true;
    }

    public final Pair<String, String> f() {
        List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core.aidlservice"), 128);
        if (listQueryIntentServices.size() == 0) {
            return null;
        }
        for (ResolveInfo resolveInfo : listQueryIntentServices) {
            String strM712x2c5b86ba = m712x2c5b86ba(resolveInfo.serviceInfo.applicationInfo);
            Bundle bundle = resolveInfo.serviceInfo.metaData;
            if (bundle == null) {
                HMSLog.e("HMSPackageManager", O.C("skip package ", strM712x2c5b86ba, " for metadata is null"));
            } else if (!bundle.containsKey("hms_app_signer")) {
                HMSLog.e("HMSPackageManager", O.C("skip package ", strM712x2c5b86ba, " for no signer"));
            } else if (!bundle.containsKey("hms_app_cert_chain")) {
                HMSLog.e("HMSPackageManager", O.C("skip package ", strM712x2c5b86ba, " for no cert chain"));
            } else {
                String packageSignature = this.b.getPackageSignature(strM712x2c5b86ba);
                new StringBuilder();
                if (!a(O.C(strM712x2c5b86ba, "&", packageSignature), bundle.getString("hms_app_signer"), bundle.getString("hms_app_cert_chain"))) {
                    HMSLog.e("HMSPackageManager", "checkSigner failed");
                } else {
                    return new Pair<>(strM712x2c5b86ba, packageSignature);
                }
            }
        }
        return null;
    }

    public final Pair<String, String> g() {
        Pair<String, String> pairF = f();
        if (pairF != null) {
            HMSLog.i("HMSPackageManager", "aidlService pkgName: " + ((String) pairF.first));
            this.h = "com.huawei.hms.core.aidlservice";
            return pairF;
        }
        ArrayList<b> arrayListH = h();
        if (arrayListH == null) {
            HMSLog.e("HMSPackageManager", "PackagePriorityInfo list is null");
            return null;
        }
        Iterator<b> it = arrayListH.iterator();
        while (it.hasNext()) {
            b next = it.next();
            String str = next.a;
            String str2 = next.b;
            String str3 = next.c;
            String str4 = next.d;
            String packageSignature = this.b.getPackageSignature(str);
            if (a(str + "&" + packageSignature + "&" + str2, str3, str4)) {
                HMSLog.i("HMSPackageManager", "result: " + str + ", " + str2 + ", " + next.f);
                this.h = "com.huawei.hms.core";
                b(str2);
                return new Pair<>(str, packageSignature);
            }
        }
        return null;
    }

    public final ArrayList<b> h() {
        List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent("com.huawei.hms.core"), 128);
        if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
            ArrayList<b> arrayList = new ArrayList<>();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                String strCom_huawei_hms_utils_HMSPackageManager_2104569235_android_content_pm_ApplicationInfo_packageName = com_huawei_hms_utils_HMSPackageManager_2104569235_android_content_pm_ApplicationInfo_packageName(resolveInfo.serviceInfo.applicationInfo);
                long packageFirstInstallTime = this.b.getPackageFirstInstallTime(strCom_huawei_hms_utils_HMSPackageManager_2104569235_android_content_pm_ApplicationInfo_packageName);
                Bundle bundle = resolveInfo.serviceInfo.metaData;
                if (bundle == null) {
                    HMSLog.e("HMSPackageManager", O.C("package ", strCom_huawei_hms_utils_HMSPackageManager_2104569235_android_content_pm_ApplicationInfo_packageName, " get metaData is null"));
                } else {
                    String strA = a(bundle, "hms_app_checker_config");
                    String strA2 = a(strA);
                    if (TextUtils.isEmpty(strA2)) {
                        HMSLog.i("HMSPackageManager", O.C("get priority fail. hmsCheckerCfg: ", strA));
                    } else {
                        String strA3 = a(bundle, "hms_app_signer_v2");
                        if (TextUtils.isEmpty(strA3)) {
                            HMSLog.i("HMSPackageManager", "get signerV2 fail.");
                        } else {
                            String strA4 = a(bundle, "hms_app_cert_chain");
                            if (TextUtils.isEmpty(strA4)) {
                                HMSLog.i("HMSPackageManager", "get certChain fail.");
                            } else {
                                HMSLog.i("HMSPackageManager", O.C("add: ", strCom_huawei_hms_utils_HMSPackageManager_2104569235_android_content_pm_ApplicationInfo_packageName, ", ", strA, ", ", Long.valueOf(packageFirstInstallTime)));
                                arrayList.add(new b(strCom_huawei_hms_utils_HMSPackageManager_2104569235_android_content_pm_ApplicationInfo_packageName, strA, strA3, strA4, strA2, packageFirstInstallTime));
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList);
            return arrayList;
        }
        HMSLog.e("HMSPackageManager", "resolveInfoList is null or empty");
        return null;
    }

    public static class b implements Comparable<b> {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public Long f;

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            if (TextUtils.equals(this.e, bVar.e)) {
                return this.f.compareTo(bVar.f);
            }
            return this.e.compareTo(bVar.e);
        }

        public b(String str, String str2, String str3, String str4, String str5, long j) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = Long.valueOf(j);
        }
    }

    public HMSPackageManager(Context context) {
        this.a = context;
        this.b = new PackageManagerHelper(context);
    }

    public final void b(String str) {
        String strA = a(str);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        strA.substring(9);
    }

    public boolean hmsVerHigherThan(int i) {
        if (this.e >= i || !k()) {
            return true;
        }
        int packageVersionCode = this.b.getPackageVersionCode(getHMSPackageName());
        this.e = packageVersionCode;
        if (packageVersionCode >= i) {
            return true;
        }
        return false;
    }

    public static HMSPackageManager getInstance(Context context) {
        synchronized (f8201m) {
            if (l == null) {
                if (context.getApplicationContext() != null) {
                    l = new HMSPackageManager(context.getApplicationContext());
                } else {
                    l = new HMSPackageManager(context);
                }
                l.j();
                l.a();
            }
        }
        return l;
    }

    public final String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf("priority=");
        if (iIndexOf == -1) {
            HMSLog.e("HMSPackageManager", "get indexOfIdentifier -1");
            return null;
        }
        int iIndexOf2 = str.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP, iIndexOf);
        if (iIndexOf2 == -1) {
            iIndexOf2 = str.length();
        }
        return str.substring(iIndexOf, iIndexOf2);
    }

    public boolean isApkNeedUpdate(int i) {
        int hmsVersionCode = getHmsVersionCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current versionCode:");
        sb.append(hmsVersionCode);
        sb.append(", target version requirements: ");
        sb.append(i);
        HMSLog.i("HMSPackageManager", StringBuilderCache.release(sb));
        if (hmsVersionCode < i) {
            return true;
        }
        return false;
    }

    public boolean isApkUpdateNecessary(int i) {
        int hmsVersionCode = getHmsVersionCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current versionCode:");
        sb.append(hmsVersionCode);
        sb.append(", minimum version requirements: ");
        sb.append(i);
        HMSLog.i("HMSPackageManager", StringBuilderCache.release(sb));
        if (k() && hmsVersionCode < i) {
            return true;
        }
        return false;
    }

    public static String a(int i) {
        if (i == 1) {
            return "SPOOFED";
        }
        if (i == 2) {
            return "SUCCESS";
        }
        if (i == 3) {
            return "UNCHECKED";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid checkMDM state: ");
        sb.append(i);
        HMSLog.e("HMSPackageManager", StringBuilderCache.release(sb));
        return "";
    }

    public final String a(Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            HMSLog.e("HMSPackageManager", O.C("no ", str, " in metaData"));
            return null;
        }
        return bundle.getString(str);
    }

    public final boolean a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            List<X509Certificate> listB = com.huawei.hms.device.a.b(str3);
            if (listB.size() == 0) {
                HMSLog.e("HMSPackageManager", "certChain is empty");
                return false;
            }
            if (!com.huawei.hms.device.a.a(com.huawei.hms.device.a.a(this.a), listB)) {
                HMSLog.e("HMSPackageManager", "failed to verify cert chain");
                return false;
            }
            X509Certificate x509Certificate = listB.get(listB.size() - 1);
            if (!com.huawei.hms.device.a.a(x509Certificate, "Huawei CBG HMS")) {
                HMSLog.e("HMSPackageManager", "CN is invalid");
                return false;
            }
            if (!com.huawei.hms.device.a.b(x509Certificate, "Huawei CBG Cloud Security Signer")) {
                HMSLog.e("HMSPackageManager", "OU is invalid");
                return false;
            }
            if (com.huawei.hms.device.a.a(x509Certificate, str, str2)) {
                return true;
            }
            HMSLog.e("HMSPackageManager", O.C("signature is invalid: ", str));
            return false;
        }
        HMSLog.e("HMSPackageManager", "args is invalid");
        return false;
    }
}
