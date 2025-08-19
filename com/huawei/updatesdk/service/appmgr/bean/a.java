package com.huawei.updatesdk.service.appmgr.bean;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.a.a.c.a.a;
import com.huawei.updatesdk.a.a.c.d;
import com.huawei.updatesdk.a.a.c.g;
import com.huawei.updatesdk.service.a.c;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class a extends c {
    public static final int PARSE_IS_REMOVABLE_PREINSTALLED_APK = 33554432;
    public String agVersion_;
    public String buildNumber_;
    public String density_;
    public com.huawei.updatesdk.a.a.c.a.a deviceSpecParams_;
    public int emuiApiLevel_;
    public String firmwareVersion_;
    public int getSafeGame_ = 1;
    public int gmsSupport_;
    public int installCheck_;
    public int isFirstLaunch_;
    public int isFullUpgrade_;
    public int mapleVer_;
    public String packageName_;
    public String phoneType_;
    public C0163a pkgInfo_;
    public String resolution_;
    public String serviceCountry_;
    public int supportMaple_;
    public int versionCode_;
    public String version_;

    /* renamed from: com.huawei.updatesdk.service.appmgr.bean.a$a, reason: collision with other inner class name */
    public static class C0163a extends com.huawei.updatesdk.a.b.d.a.b {
        public List<b> params_;

        public void a(List<b> list) {
            this.params_ = list;
        }
    }

    public static class b extends com.huawei.updatesdk.a.b.d.a.b {
        public String fSha2_;
        public int isPre_;
        public int maple_;
        public String oldVersion_;
        public String package_;
        public String sSha2_;
        public int targetSdkVersion_;
        public int versionCode_;

        public b() {
        }

        public b(PackageInfo packageInfo) throws Throwable {
            this.package_ = com_huawei_updatesdk_service_appmgr_bean_a$b_1656526724_android_content_pm_PackageInfo_packageName(packageInfo);
            this.versionCode_ = packageInfo.versionCode;
            String str = packageInfo.versionName;
            this.oldVersion_ = str == null ? "null" : str;
            this.targetSdkVersion_ = packageInfo.applicationInfo.targetSdkVersion;
            this.isPre_ = a.b(packageInfo);
            this.maple_ = com.huawei.updatesdk.service.e.c.b(this.package_);
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr != null) {
                String strC = g.c(com.huawei.updatesdk.a.a.c.a.a(g.d(signatureArr[0].toCharsString())));
                if (!TextUtils.isEmpty(strC)) {
                    this.sSha2_ = strC.toLowerCase(Locale.getDefault());
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("packagekey");
            sb.append(this.package_);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fileshakey");
            sb2.append(this.package_);
            String strRelease2 = StringBuilderCache.release(sb2);
            if (TextUtils.isEmpty(packageInfo.applicationInfo.sourceDir)) {
                this.fSha2_ = null;
                com.huawei.updatesdk.service.a.a.a().d(strRelease);
                com.huawei.updatesdk.service.a.a.a().d(strRelease2);
                return;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(com_huawei_updatesdk_service_appmgr_bean_a$b_1656526724_android_content_pm_PackageInfo_lastUpdateTime(packageInfo));
            sb3.append(packageInfo.versionCode);
            sb3.append(this.package_);
            boolean z = !TextUtils.equals(sb3.toString(), com.huawei.updatesdk.service.a.a.a().c(strRelease));
            if (z) {
                com.huawei.updatesdk.service.a.a.a().a(strRelease, sb3.toString());
            }
            String strC2 = com.huawei.updatesdk.service.a.a.a().c(strRelease2);
            if (TextUtils.isEmpty(strC2) || z) {
                strC2 = d.a(packageInfo.applicationInfo.sourceDir, "SHA-256");
                com.huawei.updatesdk.service.a.a.a().a(strRelease2, strC2);
            }
            this.fSha2_ = strC2;
        }

        public static long com_huawei_updatesdk_service_appmgr_bean_a$b_1656526724_android_content_pm_PackageInfo_lastUpdateTime(PackageInfo packageInfo) {
            if (HeliosOptimize.shouldSkip(101326, packageInfo)) {
                return packageInfo.lastUpdateTime;
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(101326, packageInfo, objArr)) {
                return packageInfo.lastUpdateTime;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "J");
            extraInfo.setHashTokenValue(1656526724);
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

        public static String com_huawei_updatesdk_service_appmgr_bean_a$b_1656526724_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
            if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
                return packageInfo.packageName;
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
                return packageInfo.packageName;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
            extraInfo.setHashTokenValue(1656526724);
            extraInfo.psm = 1;
            Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return (String) resultPreInvoke.getReturnValue();
            }
            String str = packageInfo.packageName;
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
            return str;
        }
    }

    public a() {
        Context contextB = com.huawei.updatesdk.a.b.a.a.a().b();
        b("client.updateCheck");
        c("1.2");
        e(com.huawei.updatesdk.a.a.c.a.b.e());
        n(com.huawei.updatesdk.a.a.c.a.b.b());
        g(com.huawei.updatesdk.a.a.c.a.b.i(contextB));
        h(com.huawei.updatesdk.a.a.c.a.b.a());
        i(Build.MODEL);
        f(com.huawei.updatesdk.a.a.c.a.b.a(contextB));
        e(com.huawei.updatesdk.a.a.c.a.b.f(contextB));
        f(com.huawei.updatesdk.a.a.c.a.b.e(contextB) ? 1 : 0);
        j(com.huawei.updatesdk.a.a.c.a.b.d(contextB));
        k(com.huawei.updatesdk.a.b.a.a.a().b().getPackageName());
        g(com.huawei.updatesdk.service.e.b.a().b());
        l(com.huawei.updatesdk.service.a.a.a().c());
        c(com.huawei.updatesdk.a.a.c.a.b.f().g());
        d(com.huawei.updatesdk.a.a.c.a.b.f().h());
        a.C0160a c0160a = new a.C0160a(contextB);
        c0160a.a(true);
        this.deviceSpecParams_ = c0160a.a();
        m(com.huawei.updatesdk.a.a.c.a.b.h(contextB));
    }

    public static a a(List<PackageInfo> list) {
        a aVar = new a();
        C0163a c0163a = new C0163a();
        aVar.a(c0163a);
        ArrayList arrayList = new ArrayList();
        c0163a.a(arrayList);
        Iterator<PackageInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new b(it.next()));
        }
        return aVar;
    }

    public static boolean a(ApplicationInfo applicationInfo) {
        StringBuilder sb;
        String string;
        int i = applicationInfo.flags;
        Integer numA = com.huawei.updatesdk.service.e.c.a();
        if (numA != null && (i & numA.intValue()) != 0) {
            return true;
        }
        Field fieldB = com.huawei.updatesdk.service.e.c.b();
        if (fieldB == null) {
            return false;
        }
        try {
            return (fieldB.getInt(applicationInfo) & PARSE_IS_REMOVABLE_PREINSTALLED_APK) != 0;
        } catch (IllegalAccessException e) {
            sb = new StringBuilder("can not get hwflags");
            string = e.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.a("UpgradeRequest", sb.toString());
            return false;
        } catch (IllegalArgumentException e2) {
            sb = new StringBuilder("can not get hwflags");
            string = e2.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.a("UpgradeRequest", sb.toString());
            return false;
        }
    }

    public static int b(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if ((applicationInfo.flags & 1) == 0) {
            return 0;
        }
        return a(applicationInfo) ? 1 : 2;
    }

    public static void com_huawei_updatesdk_service_appmgr_bean_a_1105660042_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo, String str) {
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
        extraInfo.setHashTokenValue(1105660042);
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

    public static a d(String str) {
        PackageInfo packageInfo = new PackageInfo();
        com_huawei_updatesdk_service_appmgr_bean_a_1105660042_android_content_pm_PackageInfo_packageName(packageInfo, str);
        packageInfo.versionName = "1.0";
        packageInfo.versionCode = 1;
        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.targetSdkVersion = 19;
        packageInfo.applicationInfo = applicationInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(packageInfo);
        a aVarA = a(arrayList);
        aVarA.b(1);
        return aVarA;
    }

    public void a(int i) {
        this.installCheck_ = i;
    }

    public void a(C0163a c0163a) {
        this.pkgInfo_ = c0163a;
    }

    public void b(int i) {
        this.isFullUpgrade_ = i;
    }

    public void c(int i) {
        this.supportMaple_ = i;
    }

    public void d(int i) {
        this.mapleVer_ = i;
    }

    public void e(int i) {
        this.versionCode_ = i;
    }

    public void e(String str) {
        this.firmwareVersion_ = str;
    }

    public void f(int i) {
        this.gmsSupport_ = i;
    }

    public void f(String str) {
        this.density_ = str;
    }

    public void g(int i) {
        this.emuiApiLevel_ = i;
    }

    public void g(String str) {
        this.version_ = str;
    }

    public void h(String str) {
        this.buildNumber_ = str;
    }

    public void i(String str) {
        this.phoneType_ = str;
    }

    public void j(String str) {
        this.resolution_ = str;
    }

    public void k(String str) {
        this.packageName_ = str;
    }

    public void l(String str) {
        this.serviceCountry_ = str;
    }

    public void m(String str) {
        this.agVersion_ = str;
    }
}
