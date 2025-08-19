package com.bytedance.keva;

import X.C1249440iVf;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lancet.LaunchKevaGetRepoLancet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public abstract class Keva {

    public interface ClearMemory {
        void clearMemory(int i);
    }

    public interface OnChangeListener {
        void onChanged(Keva keva, String str);
    }

    public static Keva getRepo(String str) {
        return com_bytedance_keva_Keva_com_ss_android_ugc_aweme_lancet_LaunchKevaGetRepoLancet_getRepo(str);
    }

    public static Keva getRepo(String str, int i) {
        return com_bytedance_keva_Keva_com_ss_android_ugc_aweme_lancet_LaunchKevaGetRepoLancet_getRepo(str, i);
    }

    public static Keva getRepoSync(String str, int i) {
        return com_bytedance_keva_Keva_com_ss_android_ugc_aweme_lancet_LaunchKevaGetRepoLancet_getRepoSync(str, i);
    }

    public abstract Map<String, Object> buildNewMap(Map<String, Object> map);

    public abstract void clear();

    public abstract boolean contains(String str);

    public abstract int count();

    public abstract void dump();

    public abstract void erase(String str);

    public abstract Map<String, ?> getAll();

    public abstract boolean getBoolean(String str, boolean z);

    public abstract byte[] getBytes(String str, byte[] bArr);

    public abstract byte[] getBytesJustDisk(String str, byte[] bArr);

    public abstract double getDouble(String str, double d);

    public abstract float getFloat(String str, float f);

    public abstract int getInt(String str, int i);

    public abstract long getLong(String str, long j);

    public abstract String getString(String str, String str2);

    public abstract String[] getStringArray(String str, String[] strArr);

    public abstract String[] getStringArrayJustDisk(String str, String[] strArr);

    public abstract String getStringJustDisk(String str, String str2);

    public abstract Set<String> getStringSet(String str, Set<String> set);

    public abstract Set<String> getStringSetJustDisk(String str, Set<String> set);

    public abstract String name();

    public abstract void registerChangeListener(OnChangeListener onChangeListener);

    public abstract void storeBoolean(String str, boolean z);

    public abstract void storeBytes(String str, byte[] bArr);

    public abstract void storeBytesJustDisk(String str, byte[] bArr);

    public abstract void storeDouble(String str, double d);

    public abstract void storeFloat(String str, float f);

    public abstract void storeInt(String str, int i);

    public abstract void storeLong(String str, long j);

    public abstract void storeString(String str, String str2);

    public abstract void storeStringArray(String str, String[] strArr);

    public abstract void storeStringArrayJustDisk(String str, String[] strArr);

    public abstract void storeStringJustDisk(String str, String str2);

    public abstract void storeStringSet(String str, Set<String> set);

    public abstract void storeStringSetJustDisk(String str, Set<String> set);

    public abstract void unRegisterChangeListener(OnChangeListener onChangeListener);

    public static void forceInit() {
        KevaImpl.forceInitImpl();
    }

    public static void clearOnLowMemory(int i) {
        KevaImpl.clearOnLowMemory(i);
    }

    public static boolean isRepoPorted(String str) {
        return KevaImpl.isRepoPorted(str);
    }

    public static Keva com_bytedance_keva_Keva__getRepo$___twin___(String str) {
        return KevaImpl.getRepo(str, 0);
    }

    public static Keva com_bytedance_keva_Keva_com_ss_android_ugc_aweme_lancet_LaunchKevaGetRepoLancet_getRepo(String str) {
        if (LaunchKevaGetRepoLancet.isHook()) {
            return LaunchKevaGetRepoLancet.getKevaProxy(str, 0);
        }
        if (!LaunchKevaGetRepoLancet.isApplicationFinished && C1249440iVf.LIZJ() && Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return getRepoSync(str, 0);
        }
        return com_bytedance_keva_Keva__getRepo$___twin___(str);
    }

    public static Keva com_bytedance_keva_Keva_com_ss_android_ugc_aweme_lancet_LaunchKevaGetRepoLancet_getRepoSync(String str, int i) {
        if (!LaunchKevaGetRepoLancet.isHook()) {
            return KevaImpl.getRepoSync(str, i);
        }
        return LaunchKevaGetRepoLancet.getKevaProxy(str, i);
    }

    public static Keva com_bytedance_keva_Keva_com_ss_android_ugc_aweme_lancet_LaunchKevaGetRepoLancet_getRepo(String str, int i) {
        if (LaunchKevaGetRepoLancet.isHook()) {
            return LaunchKevaGetRepoLancet.getKevaProxy(str, i);
        }
        if (LaunchKevaGetRepoLancet.isApplicationFinished || !C1249440iVf.LIZJ() || Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            return KevaImpl.getRepo(str, i);
        }
        return getRepoSync(str, i);
    }

    public static Keva getRepoFromSp(Context context, String str, int i) {
        return KevaImpl.getRepoFromSp(context, str, i);
    }

    public static Keva getRepoFromSpSync(Context context, String str, int i) {
        return KevaImpl.getRepoFromSpSync(context, str, i);
    }

    public static Keva getRepoSyncWithPath(String str, String str2, int i) {
        return KevaImpl.getRepoSyncWithPath(str, str2, i);
    }
}
