package com.ss.android.vesdk.runtime.persistence;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes30.dex */
public final class VESP {
    public boolean LIZ;
    public SharedPreferences LIZIZ;
    public SharedPreferences.Editor LIZJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VESPSingleton {
        public static final /* synthetic */ VESPSingleton[] $VALUES;
        public static final VESPSingleton INSTANCE;
        public VESP mInstance = new VESP();

        public VESP getInstance() {
            return this.mInstance;
        }

        static {
            VESPSingleton vESPSingleton = new VESPSingleton();
            INSTANCE = vESPSingleton;
            $VALUES = new VESPSingleton[]{vESPSingleton};
        }

        public static VESPSingleton[] values() {
            return (VESPSingleton[]) $VALUES.clone();
        }

        public static VESPSingleton valueOf(String str) {
            return (VESPSingleton) Enum.valueOf(VESPSingleton.class, str);
        }
    }

    public static VESP LIZIZ() {
        return VESPSingleton.INSTANCE.getInstance();
    }

    public final void LIZJ(Context context) {
        synchronized (this) {
            if (!this.LIZ) {
                this.LIZIZ = KevaSpAopHook.getSharedPreferences(context, context.getPackageName(), 0);
                this.LIZ = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T LIZ(String str, T t2) {
        if (t2 instanceof String) {
            return (T) this.LIZIZ.getString(str, (String) t2);
        }
        if (t2 instanceof Integer) {
            return (T) Integer.valueOf(this.LIZIZ.getInt(str, ((Integer) t2).intValue()));
        }
        if (t2 instanceof Boolean) {
            return (T) Boolean.valueOf(this.LIZIZ.getBoolean(str, ((Boolean) t2).booleanValue()));
        }
        if (t2 instanceof Float) {
            return (T) Float.valueOf(this.LIZIZ.getFloat(str, ((Float) t2).floatValue()));
        }
        if (t2 instanceof Long) {
            return (T) Long.valueOf(this.LIZIZ.getLong(str, ((Long) t2).longValue()));
        }
        return (T) this.LIZIZ.getString(str, null);
    }

    public final void LIZLLL(Object obj, String str, boolean z) {
        synchronized (this) {
            if (this.LIZJ == null) {
                this.LIZJ = this.LIZIZ.edit();
            }
        }
        if (obj instanceof String) {
            this.LIZJ.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            this.LIZJ.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            this.LIZJ.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            this.LIZJ.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            this.LIZJ.putLong(str, ((Long) obj).longValue());
        } else if (obj == null) {
            return;
        } else {
            this.LIZJ.putString(str, obj.toString());
        }
        if (z) {
            this.LIZJ.apply();
        } else {
            this.LIZJ.commit();
        }
    }
}
