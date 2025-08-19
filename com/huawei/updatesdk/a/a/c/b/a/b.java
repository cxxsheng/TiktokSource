package com.huawei.updatesdk.a.a.c.b.a;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.updatesdk.a.a.c.b.a.a;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public class b {
    public static a.EnumC0162a a = a.EnumC0162a.MODE_SUPPORT_UNKNOWN;
    public static a b;

    public static a a() {
        b();
        b = a == a.EnumC0162a.MODE_SUPPORT_MTK_GEMINI ? d.b() : c.b();
        return b;
    }

    public static boolean b() {
        a.EnumC0162a enumC0162a;
        if (a != a.EnumC0162a.MODE_SUPPORT_UNKNOWN) {
            return a == a.EnumC0162a.MODE_SUPPORT_HW_GEMINI || a == a.EnumC0162a.MODE_SUPPORT_MTK_GEMINI;
        }
        if (d()) {
            enumC0162a = a.EnumC0162a.MODE_SUPPORT_MTK_GEMINI;
        } else {
            if (!c()) {
                a = a.EnumC0162a.MODE_NOT_SUPPORT_GEMINI;
                return false;
            }
            enumC0162a = a.EnumC0162a.MODE_SUPPORT_HW_GEMINI;
        }
        a = enumC0162a;
        return true;
    }

    public static boolean c() {
        StringBuilder sb;
        String string;
        String strRelease;
        boolean zBooleanValue = false;
        try {
            Object objC = c.c();
            if (objC != null) {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(objC.getClass().getMethod("isMultiSimEnabled", new Class[0]), objC, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Boolean) {
                    zBooleanValue = ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
                }
            }
        } catch (IllegalAccessException e) {
            sb = StringBuilderCache.get();
            sb.append("MSimTelephonyManager.getDefault().isMultiSimEnabled()");
            string = e.toString();
            sb.append(string);
            strRelease = StringBuilderCache.release(sb);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardFactory", strRelease);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isHwGeminiSupport1 ");
            sb2.append(zBooleanValue);
            com.huawei.updatesdk.a.a.b.a.a.a.a("mutiCardFactory", StringBuilderCache.release(sb2));
            return zBooleanValue;
        } catch (NoSuchMethodException e2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("MSimTelephonyManager.getDefault().isMultiSimEnabled()?");
            sb3.append(e2.toString());
            strRelease = StringBuilderCache.release(sb3);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardFactory", strRelease);
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("isHwGeminiSupport1 ");
            sb22.append(zBooleanValue);
            com.huawei.updatesdk.a.a.b.a.a.a.a("mutiCardFactory", StringBuilderCache.release(sb22));
            return zBooleanValue;
        } catch (InvocationTargetException e3) {
            sb = StringBuilderCache.get();
            sb.append("MSimTelephonyManager.getDefault().isMultiSimEnabled()");
            string = e3.toString();
            sb.append(string);
            strRelease = StringBuilderCache.release(sb);
            com.huawei.updatesdk.a.a.b.a.a.a.d("mutiCardFactory", strRelease);
            StringBuilder sb222 = StringBuilderCache.get();
            sb222.append("isHwGeminiSupport1 ");
            sb222.append(zBooleanValue);
            com.huawei.updatesdk.a.a.b.a.a.a.a("mutiCardFactory", StringBuilderCache.release(sb222));
            return zBooleanValue;
        }
        StringBuilder sb2222 = StringBuilderCache.get();
        sb2222.append("isHwGeminiSupport1 ");
        sb2222.append(zBooleanValue);
        com.huawei.updatesdk.a.a.b.a.a.a.a("mutiCardFactory", StringBuilderCache.release(sb2222));
        return zBooleanValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7, types: [boolean] */
    public static boolean d() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        StringBuilder sb;
        String string;
        boolean z;
        String str = "FeatureOption.MTK_GEMINI_SUPPORT";
        try {
            Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.mediatek.common.featureoption.FeatureOption").getDeclaredField("MTK_GEMINI_SUPPORT");
            declaredField.setAccessible(true);
            str = declaredField.getBoolean(null);
            z = str;
        } catch (ClassNotFoundException e) {
            sb = new StringBuilder(str);
            string = e.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.b("mutiCardFactory", sb.toString());
            z = false;
            com.huawei.updatesdk.a.a.b.a.a.a.a("mutiCardFactory", "isMtkGeminiSupport " + z);
            return z;
        } catch (IllegalAccessException e2) {
            sb = new StringBuilder(str);
            string = e2.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.b("mutiCardFactory", sb.toString());
            z = false;
            com.huawei.updatesdk.a.a.b.a.a.a.a("mutiCardFactory", "isMtkGeminiSupport " + z);
            return z;
        } catch (NoSuchFieldException e3) {
            sb = new StringBuilder(str);
            string = e3.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.b("mutiCardFactory", sb.toString());
            z = false;
            com.huawei.updatesdk.a.a.b.a.a.a.a("mutiCardFactory", "isMtkGeminiSupport " + z);
            return z;
        } catch (Exception e4) {
            sb = new StringBuilder(str);
            string = e4.toString();
            sb.append(string);
            com.huawei.updatesdk.a.a.b.a.a.a.b("mutiCardFactory", sb.toString());
            z = false;
            com.huawei.updatesdk.a.a.b.a.a.a.a("mutiCardFactory", "isMtkGeminiSupport " + z);
            return z;
        }
        com.huawei.updatesdk.a.a.b.a.a.a.a("mutiCardFactory", "isMtkGeminiSupport " + z);
        return z;
    }
}
