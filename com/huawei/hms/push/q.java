package com.huawei.hms.push;

import O.O;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.huawei.hms.support.log.HMSLog;
import java.lang.reflect.Field;

/* loaded from: classes3.dex */
public class q {
    public static int a(Context context, String str) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                return bundle.getInt(str);
            }
            return 0;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.w("ResourceLoader", "load meta data resource failed.");
            return 0;
        }
    }

    public static int a(Context context, String str, String str2) throws NoSuchFieldException, NumberFormatException {
        try {
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), str2, str, context.getPackageName());
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0) {
                new StringBuilder();
                Field field = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(O.C(context.getPackageName(), ".R$", str)).getField(str2);
                iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = Integer.parseInt(field.get(field.getName()).toString());
                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0) {
                    HMSLog.i("ResourceLoader", O.C("Error-resourceType=", str, "--resourceName=", str2, "--resourceId =", Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier)));
                }
            }
            return iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        } catch (ClassNotFoundException e) {
            HMSLog.e("ResourceLoader", O.C("!!!! ResourceLoader: ClassNotFoundException-resourceType=", str, "--resourceName=", str2), e);
            return 0;
        } catch (IllegalAccessException e2) {
            HMSLog.e("ResourceLoader", O.C("!!!! ResourceLoader: IllegalAccessException-resourceType=", str, "--resourceName=", str2), e2);
            return 0;
        } catch (IllegalArgumentException e3) {
            HMSLog.e("ResourceLoader", O.C("!!!! ResourceLoader: IllegalArgumentException-resourceType=", str, "--resourceName=", str2), e3);
            return 0;
        } catch (NoSuchFieldException e4) {
            HMSLog.e("ResourceLoader", O.C("!!!! ResourceLoader: NoSuchFieldException-resourceType=", str, "--resourceName=", str2), e4);
            return 0;
        } catch (NumberFormatException e5) {
            HMSLog.e("ResourceLoader", O.C("!!!! ResourceLoader: NumberFormatException-resourceType=", str, "--resourceName=", str2), e5);
            return 0;
        }
    }
}
