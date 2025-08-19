package ms.bd.c;

import X.C0HAL;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class e0 {
    public static final String a = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0, "b47604", new byte[]{95, 5, 116, 77, 28, 38, 101});

    /* renamed from: ms_bd_c_e0_-1908740557_android_content_pm_PackageManager_queryIntentActivities, reason: not valid java name */
    public static List m3599xfc89d3d3(PackageManager packageManager, Intent intent, int i) {
        if (HeliosOptimize.shouldSkip(101311, packageManager)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        Object[] objArr = {intent, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101311, packageManager, objArr)) {
            return packageManager.queryIntentActivities(intent, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Intent;I)Ljava/util/List;");
        extraInfo.setHashTokenValue(-1908740557);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101311, "android/content/pm/PackageManager", "queryIntentActivities", packageManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : packageManager.queryIntentActivities(intent, i);
    }

    public static boolean a(Context context) throws NoSuchMethodException, SecurityException {
        byte[] bArr;
        Bundle bundle;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Iterator it = m3599xfc89d3d3(packageManager, new Intent((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "9f8693", new byte[]{41, 106, 79, 80, 9, 45, 62, 9, 96, 104, 60, 97, 69, 86, 72, 37, 57, 83, 96, 105, 38, 42, 102, 99, 47, 10}), (Uri) null), 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                if (activityInfo != null && (bundle = activityInfo.applicationInfo.metaData) != null && bundle.get((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "735c91", new byte[]{62, 33, 73, 4, 3, 34, 57, 27, 106, 37, 35, 35, 85, 30, 9, 40})) != null) {
                    return true;
                }
            }
        }
        String packageName = context.getPackageName();
        if ((C0HAL.LIZ & 1) != 1) {
            Object objA = com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "bb1f81", new byte[]{114, 99, 86, 27, 17, 47, 117, 90});
            try {
                bArr = new byte[25];
                bArr[0] = 116;
                bArr[1] = 105;
                bArr[2] = 19;
                bArr[3] = 87;
                bArr[4] = 3;
                bArr[5] = 122;
                bArr[6] = 99;
            } catch (Exception e) {
                e = e;
            }
            try {
                bArr[7] = 10;
                bArr[8] = 58;
                bArr[9] = 114;
                bArr[10] = 59;
                bArr[11] = 84;
                bArr[12] = 18;
                bArr[13] = 87;
                bArr[14] = 26;
                bArr[15] = 122;
                bArr[16] = 100;
                bArr[17] = 65;
                bArr[18] = 24;
                bArr[19] = 96;
                bArr[20] = 123;
                bArr[21] = 102;
                bArr[22] = 16;
                bArr[23] = 64;
                bArr[24] = 30;
                Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ded13d", bArr)).getDeclaredMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "32a182", new byte[]{37, 53, 6, 118, 2, 55, 38, 26, 51, 100}), String.class);
                declaredMethod.setAccessible(true);
                IBinder iBinder = (IBinder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{objA});
                if (iBinder != null) {
                    Parcel parcelObtain = Parcel.obtain();
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken(a);
                        parcelObtain.writeInt(2);
                        parcelObtain.writeString(packageName);
                        parcelObtain.writeStrongBinder(new Binder());
                        if (iBinder.transact(1598837584, parcelObtain, parcelObtain2, 0)) {
                            parcelObtain2.readException();
                            return true;
                        }
                    } finally {
                        try {
                            return false;
                        } finally {
                        }
                    }
                    return false;
                }
                return false;
            } catch (Exception e2) {
                e = e2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }
}
