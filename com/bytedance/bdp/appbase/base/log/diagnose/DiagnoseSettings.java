package com.bytedance.bdp.appbase.base.log.diagnose;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.vcloud.vctrace.BuildConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DiagnoseSettings {
    public static final DiagnoseSettings LIZ = new DiagnoseSettings();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(192));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(34));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(191));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(BuildConfig.VERSION_CODE));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(189));

    public static SharedPreferences LIZ() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-sharedPref>(...)");
        return (SharedPreferences) value;
    }

    public static final boolean getEnable() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    @JvmStatic
    public static final void pruneLogDebugMode() {
        Long l;
        LIZ.getClass();
        SharedPreferences.Editor editorEdit = LIZ().edit();
        Map<String, ?> all = LIZ().getAll();
        Intrinsics.checkNotNullExpressionValue(all, "sharedPref.all");
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof Long) && (l = (Long) value) != null) {
                if (System.currentTimeMillis() > l.longValue() + (((Number) LJ.getValue()).intValue() * 1000)) {
                    l.longValue();
                    editorEdit.remove(entry.getKey());
                }
            }
        }
        editorEdit.apply();
    }

    @JvmStatic
    public static final boolean logDebugMode(String str) {
        if (getEnable() && !TextUtils.isEmpty(str)) {
            LIZ.getClass();
            if (LIZ().contains(str)) {
                long j = LIZ().getLong(str, 0L);
                if (j > 0 && System.currentTimeMillis() - j < ((Number) LJ.getValue()).intValue() * 1000) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final void setLogDebugMode(String appId, boolean z) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        LIZ.getClass();
        SharedPreferences.Editor editorEdit = LIZ().edit();
        if (z) {
            editorEdit.putLong(appId, System.currentTimeMillis());
        } else {
            editorEdit.remove(appId);
        }
        editorEdit.apply();
    }
}
