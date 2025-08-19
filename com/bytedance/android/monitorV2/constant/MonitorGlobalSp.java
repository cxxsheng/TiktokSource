package com.bytedance.android.monitorV2.constant;

import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MonitorGlobalSp {
    public static SharedPreferences LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(77));
    public static final Application LIZJ = HybridMultiMonitor.getInstance().LIZ;

    public static SharedPreferences LIZJ() {
        return (SharedPreferences) LIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZ() {
        Application application = LIZJ;
        if (application == null) {
            return false;
        }
        if (LIZIZ == null) {
            LIZIZ = KevaSpAopHook.getSharedPreferences(application, "monitor_sdk", 4);
        }
        SharedPreferences sharedPreferences = LIZIZ;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.getBoolean("monitor_validation_switch", false);
    }

    @JvmStatic
    public static final long LIZIZ(String key) {
        SharedPreferences sharedPreferencesLIZJ;
        Intrinsics.checkNotNullParameter(key, "key");
        if (LIZJ == null || (sharedPreferencesLIZJ = LIZJ()) == null) {
            return 0L;
        }
        return sharedPreferencesLIZJ.getLong(key, 0L);
    }

    @JvmStatic
    public static final String LIZLLL(String key, String defValue) {
        SharedPreferences sharedPreferencesLIZJ;
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        if (LIZJ != null && (sharedPreferencesLIZJ = LIZJ()) != null && (string = sharedPreferencesLIZJ.getString(key, defValue)) != null) {
            return string;
        }
        return defValue;
    }

    @JvmStatic
    public static final void LJ(String key, long j) {
        SharedPreferences sharedPreferencesLIZJ;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutLong;
        Intrinsics.checkNotNullParameter(key, "key");
        if (LIZJ != null && (sharedPreferencesLIZJ = LIZJ()) != null && (editorEdit = sharedPreferencesLIZJ.edit()) != null && (editorPutLong = editorEdit.putLong(key, j)) != null) {
            editorPutLong.apply();
        }
    }

    @JvmStatic
    public static final void LJFF(String key, String value) {
        SharedPreferences sharedPreferencesLIZJ;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (LIZJ != null && (sharedPreferencesLIZJ = LIZJ()) != null && (editorEdit = sharedPreferencesLIZJ.edit()) != null && (editorPutString = editorEdit.putString(key, value)) != null) {
            editorPutString.apply();
        }
    }
}
