package com.bytedance.ies.utility;

import X.C2336141GPx;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.LruCache;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Set;

/* loaded from: classes48.dex */
public class SharedPrefHelper {
    public static LruCache<String, SharedPrefHelper> LIZJ;
    public final SharedPreferences LIZ;
    public SharedPreferences.Editor LIZIZ;

    public enum Type {
        STRING,
        INTEGER,
        BOOLEAN,
        FLOAT,
        LONG,
        STRING_SET,
        ALL
    }

    public final void LIZ() {
        SharedPreferences.Editor editor = this.LIZIZ;
        if (editor != null) {
            SharedPrefsEditorCompat.apply(editor);
        }
    }

    public static SharedPrefHelper LIZIZ(Context context) {
        return LIZJ(context, "default_app_sp");
    }

    public SharedPrefHelper remove(String str) {
        if (this.LIZIZ == null) {
            this.LIZIZ = this.LIZ.edit();
        }
        this.LIZIZ.remove(str);
        return this;
    }

    public final void LJIIJ(Object obj, String str) {
        LJIIIZ(obj, str);
        LIZ();
    }

    public SharedPrefHelper(Context context, String str) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context, str, 0);
    }

    public final String LJII(String str, String str2) {
        return (String) LIZLLL(str, Type.STRING, str2);
    }

    public final Set<String> LJIIIIZZ(String str, Set<String> set) {
        return (Set) LIZLLL(str, Type.STRING_SET, set);
    }

    public final boolean LJ(String str, boolean z) {
        return ((Boolean) LIZLLL(str, Type.BOOLEAN, Boolean.valueOf(z))).booleanValue();
    }

    public final int LJFF(String str, int i) {
        return ((Integer) LIZLLL(str, Type.INTEGER, Integer.valueOf(i))).intValue();
    }

    public final long LJI(String str, long j) {
        return ((Long) LIZLLL(str, Type.LONG, Long.valueOf(j))).longValue();
    }

    public static SharedPrefHelper LIZJ(Context context, String str) {
        if (context != null) {
            if (LIZJ == null) {
                LIZJ = new LruCache<>(3);
            }
            SharedPrefHelper sharedPrefHelper = LIZJ.get(str);
            if (sharedPrefHelper == null) {
                SharedPrefHelper sharedPrefHelper2 = new SharedPrefHelper(context, str);
                LIZJ.put(str, sharedPrefHelper2);
                return sharedPrefHelper2;
            }
            return sharedPrefHelper;
        }
        throw new NullPointerException("null context!!");
    }

    public final void LJIIIZ(Object obj, String str) {
        if (this.LIZIZ == null) {
            this.LIZIZ = this.LIZ.edit();
        }
        if (obj instanceof String) {
            this.LIZIZ.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            this.LIZIZ.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Boolean) {
            this.LIZIZ.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Float) {
            this.LIZIZ.putFloat(str, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Long) {
            this.LIZIZ.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof Set) {
            this.LIZIZ.putStringSet(str, (Set) obj);
        } else {
            this.LIZIZ.putString(str, String.valueOf(obj));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T LIZLLL(String str, Type type, Object obj) {
        switch (C2336141GPx.LIZ[type.ordinal()]) {
            case 1:
                return (T) this.LIZ.getString(str, (String) obj);
            case 2:
                return (T) Integer.valueOf(this.LIZ.getInt(str, ((Integer) obj).intValue()));
            case 3:
                return (T) Boolean.valueOf(this.LIZ.getBoolean(str, ((Boolean) obj).booleanValue()));
            case 4:
                return (T) Float.valueOf(this.LIZ.getFloat(str, ((Float) obj).floatValue()));
            case 5:
                return (T) Long.valueOf(this.LIZ.getLong(str, ((Long) obj).longValue()));
            case 6:
                return (T) this.LIZ.getStringSet(str, (Set) obj);
            case 7:
                return (T) this.LIZ.getAll();
            default:
                return obj;
        }
    }
}
