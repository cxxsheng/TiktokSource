package com.bytedance.mira.oat;

import X.C02TI;
import X.C02TL;
import X.C444690HPc;
import X.C457930Hqm;
import X.C458640Hrv;
import X.C458650Hrw;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class Dex2OatImpl {
    public static volatile Context LIZ;
    public static volatile IBinder LIZIZ;
    public static volatile Object LIZJ;

    public static class ResultReceiverCallbackWrapper extends ResultReceiver {
        public ResultReceiverCallbackWrapper() {
            super(null);
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) {
            super.onReceiveResult(i, bundle);
        }
    }

    public static void LIZJ() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Field fieldLIZ;
        IBinder iBinderAsBinder;
        if (LIZ != null && LIZIZ == null) {
            PackageManager packageManager = LIZ.getPackageManager();
            Object obj = null;
            if (packageManager != null && (fieldLIZ = C02TL.LIZ(packageManager.getClass(), "mPM")) != null) {
                try {
                    if (!fieldLIZ.isAccessible()) {
                        fieldLIZ.setAccessible(true);
                    }
                    Object obj2 = fieldLIZ.get(packageManager);
                    fieldLIZ.setAccessible(false);
                    obj = obj2;
                } catch (Exception unused) {
                }
                LIZJ = obj;
                if ((LIZJ instanceof IInterface) && (iBinderAsBinder = ((IInterface) LIZJ).asBinder()) != null) {
                    LIZIZ = iBinderAsBinder;
                }
            }
        }
    }

    public static void LIZIZ(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        parcelObtain.writeFileDescriptor(FileDescriptor.in);
        parcelObtain.writeFileDescriptor(FileDescriptor.out);
        parcelObtain.writeFileDescriptor(FileDescriptor.err);
        parcelObtain.writeStringArray(strArr);
        parcelObtain.writeStrongBinder(null);
        new ResultReceiverCallbackWrapper().writeToParcel(parcelObtain, 0);
        try {
            LIZIZ.transact(1598246212, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } catch (Exception unused) {
        } catch (Throwable th) {
            parcelObtain.recycle();
            parcelObtain2.recycle();
            throw th;
        }
        parcelObtain.recycle();
        parcelObtain2.recycle();
    }

    public static void LIZLLL(int i, String str) {
        if (str != null && LIZ != null) {
            String strLJIIL = C458640Hrv.LJIIL(i, str);
            String strLJIILIIL = C458640Hrv.LJIILIIL(i, str);
            try {
                C444690HPc.LIZJ(strLJIIL, strLJIILIIL);
            } catch (Exception unused) {
            }
            String packageName = LIZ.getPackageName();
            String strLIZIZ = C458650Hrw.LIZIZ();
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    if (LIZJ != null && packageName != null && strLJIILIIL != null && strLIZIZ != null) {
                        C02TI.LJ(LIZJ, "notifyDexLoad", new Object[]{packageName, Collections.singletonMap(strLJIILIIL, "PCL[]"), strLIZIZ}, new Class[]{String.class, Map.class, String.class});
                        return;
                    }
                    return;
                }
                if (LIZJ != null && packageName != null && strLJIILIIL != null && strLIZIZ != null) {
                    C02TI.LJ(LIZJ, "notifyDexLoad", new Object[]{packageName, Collections.singletonList("dalvik.system.DexClassLoader"), Collections.singletonList(strLJIILIIL), strLIZIZ}, new Class[]{String.class, List.class, List.class, String.class});
                }
            } catch (Exception unused2) {
            }
        }
    }

    public static void LJ(int i, String str) {
        String packageName;
        if (str != null && LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("version-");
            sb.append(i);
            String path = new File(C458640Hrv.LIZ(str, StringBuilderCache.release(sb), "apk")).getPath();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("version-");
            sb2.append(i);
            try {
                C444690HPc.LIZLLL(new File(C458640Hrv.LIZ(str, StringBuilderCache.release(sb2), "apk", "temp")).getPath(), path);
            } catch (Exception unused) {
            }
            try {
                File file = new File(C458640Hrv.LJIILIIL(i, str));
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Exception unused2) {
            }
            String[] strArr = new String[2];
            strArr[0] = "reconcile-secondary-dex-files";
            if (LIZ == null) {
                packageName = "";
            } else {
                packageName = LIZ.getPackageName();
            }
            strArr[1] = packageName;
            LIZIZ(strArr);
        }
    }

    public static void LIZ(int i, String str, String str2) {
        String strLIZ;
        String packageName;
        String strLJIILIIL = C458640Hrv.LJIILIIL(i, str2);
        if (C457930Hqm.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("version-");
            sb.append(i);
            strLIZ = C458640Hrv.LIZ(str2, StringBuilderCache.release(sb), "apk", "temp", "oat", C458650Hrw.LIZIZ());
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("version-");
            sb2.append(i);
            strLIZ = C458640Hrv.LIZ(str2, StringBuilderCache.release(sb2), "dalvik-cache");
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strLIZ);
        sb3.append(File.separator);
        sb3.append(C458650Hrw.LIZLLL(strLJIILIIL));
        File file = new File(StringBuilderCache.release(sb3));
        int i2 = 1;
        do {
            String[] strArr = new String[6];
            strArr[0] = "compile";
            strArr[1] = "-m";
            strArr[2] = str;
            strArr[3] = "-f";
            strArr[4] = "--secondary-dex";
            if (LIZ == null) {
                packageName = "";
            } else {
                packageName = LIZ.getPackageName();
            }
            strArr[5] = packageName;
            LIZIZ(strArr);
            if (!file.exists()) {
                i2++;
            } else {
                return;
            }
        } while (i2 <= 3);
    }
}
