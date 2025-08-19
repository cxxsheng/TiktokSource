package com.google.vr.dynamite.client;

import X.C21737119vS;
import X.C21737219vT;
import android.content.Context;
import android.os.RemoteException;
import android.util.ArrayMap;
import com.GlobalProxyLancet;
import dalvik.system.DexClassLoader;

/* loaded from: classes41.dex */
public final class DynamiteClient {
    public static final ArrayMap<C21737219vT, C21737119vS> LIZ = new ArrayMap<>();

    public static synchronized C21737119vS getRemoteLibraryLoaderFromInfo(C21737219vT c21737219vT) {
        ArrayMap<C21737219vT, C21737119vS> arrayMap = LIZ;
        C21737119vS c21737119vS = arrayMap.get(c21737219vT);
        if (c21737119vS == null) {
            C21737119vS c21737119vS2 = new C21737119vS(c21737219vT);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, c21737219vT, c21737119vS2);
            return c21737119vS2;
        }
        return c21737119vS;
    }

    public static synchronized ClassLoader getRemoteDexClassLoader(Context context, String str) {
        Context remoteContext = getRemoteContext(context, str, null);
        if (remoteContext == null) {
            return null;
        }
        try {
            return new DexClassLoader(remoteContext.getPackageCodePath(), context.getCodeCacheDir().getAbsolutePath(), remoteContext.getApplicationInfo().nativeLibraryDir, context.getClassLoader());
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static synchronized ClassLoader getRemoteClassLoader(Context context, String str, String str2) {
        Context remoteContext = getRemoteContext(context, str, str2);
        if (remoteContext == null) {
            return null;
        }
        return remoteContext.getClassLoader();
    }

    public static synchronized Context getRemoteContext(Context context, String str, String str2) {
        C21737219vT c21737219vT;
        c21737219vT = new C21737219vT(str, str2);
        try {
        } catch (d unused) {
            new StringBuilder(String.valueOf(c21737219vT).length() + 52);
            return null;
        }
        return getRemoteLibraryLoaderFromInfo(c21737219vT).LIZIZ(context);
    }

    public static synchronized long loadNativeRemoteLibrary(Context context, String str, String str2) {
        C21737219vT c21737219vT = new C21737219vT(str, str2);
        C21737119vS remoteLibraryLoaderFromInfo = getRemoteLibraryLoaderFromInfo(c21737219vT);
        try {
            INativeLibraryLoader iNativeLibraryLoaderNewNativeLibraryLoader = remoteLibraryLoaderFromInfo.LIZ(context).newNativeLibraryLoader(new ObjectWrapper(remoteLibraryLoaderFromInfo.LIZIZ(context)), new ObjectWrapper(context));
            if (iNativeLibraryLoaderNewNativeLibraryLoader == null) {
                new StringBuilder(String.valueOf(c21737219vT).length() + 72);
                return 0L;
            }
            return iNativeLibraryLoaderNewNativeLibraryLoader.initializeAndLoadNativeLibrary(str2);
        } catch (RemoteException | d | IllegalArgumentException | IllegalStateException | SecurityException | UnsatisfiedLinkError unused) {
            new StringBuilder(String.valueOf(c21737219vT).length() + 54);
            return 0L;
        }
    }

    public static synchronized int checkVersion(Context context, String str, String str2, String str3) {
        C21737219vT c21737219vT = new C21737219vT(str, str2);
        C21737119vS remoteLibraryLoaderFromInfo = getRemoteLibraryLoaderFromInfo(c21737219vT);
        try {
            INativeLibraryLoader iNativeLibraryLoaderNewNativeLibraryLoader = remoteLibraryLoaderFromInfo.LIZ(context).newNativeLibraryLoader(new ObjectWrapper(remoteLibraryLoaderFromInfo.LIZIZ(context)), new ObjectWrapper(context));
            if (iNativeLibraryLoaderNewNativeLibraryLoader == null) {
                new StringBuilder(String.valueOf(c21737219vT).length() + 72);
                return -1;
            }
            return iNativeLibraryLoaderNewNativeLibraryLoader.checkVersion(str3);
        } catch (RemoteException | d | IllegalArgumentException | IllegalStateException | SecurityException | UnsatisfiedLinkError unused) {
            new StringBuilder(String.valueOf(c21737219vT).length() + 54);
            return -1;
        }
    }
}
