package com.huawei.updatesdk.service.c;

import android.content.Context;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class h {
    public static String[] a;

    public static String[] a() {
        if (a == null) {
            a = a(com.huawei.updatesdk.a.b.a.a.a().b());
        }
        return (String[]) a.clone();
    }

    public static String[] a(Context context) throws NoSuchMethodException, SecurityException {
        String strB = b(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strB);
        String str = File.separator;
        sb.append(str);
        sb.append("Android");
        sb.append(str);
        sb.append("data");
        sb.append(str);
        sb.append(context.getPackageName());
        sb.append(str);
        sb.append("files");
        return new String[]{StringBuilderCache.release(sb)};
    }

    public static String b(Context context) throws NoSuchMethodException, SecurityException {
        boolean zBooleanValue;
        String str;
        Object systemService = context.getSystemService("storage");
        StorageVolume[] storageVolumeArr = new StorageVolume[0];
        try {
            Method method = StorageManager.class.getMethod("getVolumeList", new Class[0]);
            method.setAccessible(true);
            storageVolumeArr = (StorageVolume[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, systemService, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("StorageManage", "can not find method:getVolumeList", e);
        }
        if (storageVolumeArr == null || storageVolumeArr.length <= 0) {
            return null;
        }
        Method methodB = b();
        Method methodC = c();
        for (StorageVolume storageVolume : storageVolumeArr) {
            if (methodB != null) {
                try {
                    zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodB, storageVolume, new Object[0])).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException e2) {
                    com.huawei.updatesdk.a.a.b.a.a.a.a("StorageManage", "can not invoke method:getVolumeList", e2);
                }
            } else {
                zBooleanValue = false;
            }
            try {
                str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodC, storageVolume, new Object[0]);
            } catch (IllegalAccessException | InvocationTargetException e3) {
                com.huawei.updatesdk.a.a.b.a.a.a.a("StorageManage", "can not invoke method:getPath", e3);
                str = "";
            }
            if (!zBooleanValue && !str.contains("usb")) {
                return str;
            }
        }
        return null;
    }

    public static Method b() throws NoSuchMethodException, SecurityException {
        Method method = null;
        try {
            method = StorageVolume.class.getMethod("isRemovable", new Class[0]);
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("StorageManage", "can not find method:isRemovable", e);
            return method;
        }
    }

    public static Method c() throws NoSuchMethodException, SecurityException {
        Method method = null;
        try {
            method = StorageVolume.class.getMethod("getPath", new Class[0]);
            method.setAccessible(true);
            return method;
        } catch (Exception e) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("StorageManage", "can not find method:getPath", e);
            return method;
        }
    }
}
