package com.ss.android.ugc.aweme.app;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Type;
import java.util.Set;

/* loaded from: classes52.dex */
public class SharePrefCacheItem<T> {
    public final T LIZ;
    public final String LIZIZ;
    public final Type LIZJ;

    public static SharedPreferences LIZ() {
        return SharePrefCache.inst().getSharePref();
    }

    public T getCache() {
        T stringSet;
        SharedPreferences sharedPreferencesLIZ = LIZ();
        try {
            Class<?> cls = this.LIZ.getClass();
            if (cls == String.class) {
                stringSet = (T) sharedPreferencesLIZ.getString(this.LIZIZ, (String) this.LIZ);
            } else if (cls == Integer.class) {
                stringSet = Integer.valueOf(sharedPreferencesLIZ.getInt(this.LIZIZ, ((Integer) this.LIZ).intValue()));
            } else if (cls == Float.class) {
                stringSet = Float.valueOf(sharedPreferencesLIZ.getFloat(this.LIZIZ, ((Float) this.LIZ).floatValue()));
            } else if (cls == Long.class) {
                stringSet = Long.valueOf(sharedPreferencesLIZ.getLong(this.LIZIZ, ((Long) this.LIZ).longValue()));
            } else if (cls == Boolean.class) {
                stringSet = Boolean.valueOf(sharedPreferencesLIZ.getBoolean(this.LIZIZ, ((Boolean) this.LIZ).booleanValue()));
            } else if (Set.class.isAssignableFrom(cls)) {
                stringSet = sharedPreferencesLIZ.getStringSet(this.LIZIZ, (Set) this.LIZ);
            } else {
                throw new AssertionError();
            }
            if (stringSet == null) {
                LIZIZ(this.LIZ, false);
                stringSet = this.LIZ;
            }
            return stringSet.getClass() != this.LIZ.getClass() ? this.LIZ : (T) stringSet;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.sha21", "gca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return this.LIZ;
        }
    }

    public final void LIZLLL(T t2, boolean z) {
        if (t2 == null) {
            return;
        }
        LIZIZ(t2, z);
    }

    public SharePrefCacheItem(String str, T t2) {
        if (t2 != null) {
            this.LIZ = t2;
            this.LIZIZ = str;
            return;
        }
        throw null;
    }

    public final void LJ(SharedPreferences.Editor editor, T t2) {
        if (editor != null) {
            LIZJ(editor, t2);
            return;
        }
        throw new IllegalArgumentException("editor can not be null!");
    }

    public SharePrefCacheItem(String str, Type type) {
        type.getClass();
        this.LIZ = null;
        this.LIZIZ = str;
        this.LIZJ = type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LIZIZ(T t2, boolean z) {
        if (t2 == 0) {
            return;
        }
        SharedPreferences.Editor editorEdit = LIZ().edit();
        if (t2 instanceof String) {
            editorEdit.putString(this.LIZIZ, (String) t2);
        } else if (t2 instanceof Integer) {
            editorEdit.putInt(this.LIZIZ, ((Integer) t2).intValue());
        } else if (t2 instanceof Float) {
            editorEdit.putFloat(this.LIZIZ, ((Float) t2).floatValue());
        } else if (t2 instanceof Long) {
            editorEdit.putLong(this.LIZIZ, ((Long) t2).longValue());
        } else if (t2 instanceof Boolean) {
            editorEdit.putBoolean(this.LIZIZ, ((Boolean) t2).booleanValue());
        } else if (t2 instanceof Set) {
            editorEdit.putStringSet(this.LIZIZ, (Set) t2);
        }
        if (z) {
            editorEdit.commit();
        } else {
            editorEdit.apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LIZJ(SharedPreferences.Editor editor, T t2) {
        if (t2 instanceof String) {
            editor.putString(this.LIZIZ, (String) t2);
            return;
        }
        if (t2 instanceof Integer) {
            editor.putInt(this.LIZIZ, ((Integer) t2).intValue());
            return;
        }
        if (t2 instanceof Float) {
            editor.putFloat(this.LIZIZ, ((Float) t2).floatValue());
            return;
        }
        if (t2 instanceof Long) {
            editor.putLong(this.LIZIZ, ((Long) t2).longValue());
        } else if (t2 instanceof Boolean) {
            editor.putBoolean(this.LIZIZ, ((Boolean) t2).booleanValue());
        } else {
            if (!(t2 instanceof Set)) {
                return;
            }
            editor.putStringSet(this.LIZIZ, (Set) t2);
        }
    }
}
