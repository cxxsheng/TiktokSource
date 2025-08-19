package com.bytedance.pangle.e;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ResultReceiver;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.e.f;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.MethodUtils;
import java.io.File;
import java.io.FileDescriptor;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class e implements f.a {
    public static volatile IBinder a;
    public static volatile Object b;

    public interface a {
    }

    public static class b extends ResultReceiver {
        public a a;

        public b() {
            super(null);
        }

        @Override // android.os.ResultReceiver
        public final void onReceiveResult(int i, Bundle bundle) {
            super.onReceiveResult(i, bundle);
        }
    }

    public static void a(String[] strArr) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        parcelObtain.writeFileDescriptor(FileDescriptor.in);
        parcelObtain.writeFileDescriptor(FileDescriptor.out);
        parcelObtain.writeFileDescriptor(FileDescriptor.err);
        parcelObtain.writeStringArray(strArr);
        parcelObtain.writeStrongBinder(null);
        new b().writeToParcel(parcelObtain, 0);
        try {
            a.transact(1598246212, parcelObtain, parcelObtain2, 0);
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

    public static Object a(Field field, Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            Object obj2 = field.get(obj);
            field.setAccessible(false);
            return obj2;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.pangle.e.f.a
    public final boolean a(String str, int i) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        boolean z;
        PackageManager packageManager;
        Field field;
        IBinder iBinderAsBinder;
        if (a == null && (packageManager = Zeus.getAppApplication().getPackageManager()) != null && (field = FieldUtils.getField(packageManager.getClass(), "mPM")) != null) {
            Object objA = a(field, packageManager);
            b = objA;
            if ((objA instanceof IInterface) && (iBinderAsBinder = ((IInterface) b).asBinder()) != null) {
                a = iBinderAsBinder;
            }
        }
        if (str != null) {
            String strB = com.bytedance.pangle.d.c.b(str, i);
            String strE = com.bytedance.pangle.d.c.e(str, i);
            try {
                com.bytedance.pangle.util.h.a(strB, strE);
            } catch (Exception unused) {
            }
            String packageName = Zeus.getAppApplication().getPackageName();
            String strA = com.bytedance.pangle.e.b.a();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 == 30) {
                if (b != null && packageName != null && strE != null && strA != null) {
                    a(b, "notifyDexLoad", new Object[]{packageName, Collections.singletonMap(strE, "PCL[]"), strA}, new Class[]{String.class, Map.class, String.class});
                }
            } else if (i2 == 29 && b != null && packageName != null && strE != null && strA != null) {
                a(b, "notifyDexLoad", new Object[]{packageName, Collections.singletonList("dalvik.system.DexClassLoader"), Collections.singletonList(strE), strA}, new Class[]{String.class, List.class, List.class, String.class});
            }
        }
        String strE2 = com.bytedance.pangle.d.c.e(str, i);
        String strH = com.bytedance.pangle.d.c.h(str, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strH);
        sb.append(File.separator);
        sb.append(com.bytedance.pangle.e.b.a(strE2));
        String strRelease = StringBuilderCache.release(sb);
        int i3 = 1;
        while (true) {
            a(new String[]{"compile", "-m", "speed", "-f", "--secondary-dex", Zeus.getAppApplication().getPackageName()});
            if (com.bytedance.pangle.e.b.a(strRelease)) {
                z = true;
                break;
            }
            i3++;
            if (i3 > 3) {
                z = false;
                break;
            }
        }
        if (str != null) {
            try {
                com.bytedance.pangle.util.g.a(com.bytedance.pangle.d.c.g(str, i), com.bytedance.pangle.d.c.f(str, i));
            } catch (Exception unused2) {
            }
            try {
                File file = new File(com.bytedance.pangle.d.c.e(str, i));
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            } catch (Exception unused3) {
            }
            a(new String[]{"reconcile-secondary-dex-files", Zeus.getAppApplication().getPackageName()});
        }
        return z;
    }

    public static Object a(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
        try {
            return MethodUtils.invokeMethod(obj, str, objArr, clsArr);
        } catch (Exception unused) {
            return null;
        }
    }
}
