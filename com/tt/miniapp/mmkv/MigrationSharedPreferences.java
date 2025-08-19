package com.tt.miniapp.mmkv;

import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes52.dex */
public class MigrationSharedPreferences implements SharedPreferences {
    public SharedPreferences kevaSp;
    public SharedPreferences newSp;

    private void monitorStatusRate(int i) {
    }

    public static class MigrationEditor implements SharedPreferences.Editor {
        public SharedPreferences.Editor kevaSpEditor;
        public SharedPreferences.Editor newSpEditor;

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.kevaSpEditor.apply();
            this.newSpEditor.apply();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.kevaSpEditor.clear();
            this.newSpEditor.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            boolean zCommit = this.kevaSpEditor.commit();
            boolean zCommit2 = this.newSpEditor.commit();
            if (zCommit && zCommit2) {
                return true;
            }
            return false;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            this.kevaSpEditor.remove(str);
            this.newSpEditor.remove(str);
            return this;
        }

        public MigrationEditor(SharedPreferences.Editor editor, SharedPreferences.Editor editor2) {
            this.kevaSpEditor = editor;
            this.newSpEditor = editor2;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            if (str == null) {
                BdpLogger.e("MigrationEditor", "Key is null. Value is a Set<String>", new Exception("Null Key"));
            }
            return this.newSpEditor.putStringSet(str, set);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            if (str == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Key is null. Value is ");
                sb.append(z);
                BdpLogger.e("MigrationEditor", StringBuilderCache.release(sb), new Exception("Null Key"));
            }
            return this.newSpEditor.putBoolean(str, z);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            if (str == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Key is null. Value is ");
                sb.append(f);
                BdpLogger.e("MigrationEditor", StringBuilderCache.release(sb), new Exception("Null Key"));
            }
            return this.newSpEditor.putFloat(str, f);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            if (str == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Key is null. Value is ");
                sb.append(i);
                BdpLogger.e("MigrationEditor", StringBuilderCache.release(sb), new Exception("Null Key"));
            }
            return this.newSpEditor.putInt(str, i);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            if (str == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Key is null. Value is ");
                sb.append(j);
                BdpLogger.e("MigrationEditor", StringBuilderCache.release(sb), new Exception("Null Key"));
            }
            return this.newSpEditor.putLong(str, j);
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            if (str == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Key is null. Value is ");
                sb.append(str2);
                BdpLogger.e("MigrationEditor", StringBuilderCache.release(sb), new Exception("Null Key"));
            }
            return this.newSpEditor.putString(str, str2);
        }
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new MigrationEditor(this.kevaSp.edit(), this.newSp.edit());
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        HashMap map = new HashMap();
        Map<String, ?> all = this.kevaSp.getAll();
        if (all != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        Map<String, ?> all2 = this.newSp.getAll();
        if (all2 != null) {
            for (Map.Entry<String, ?> entry2 : all2.entrySet()) {
                map.put(entry2.getKey(), entry2.getValue());
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.newSp.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.newSp.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (!this.kevaSp.contains(str) && !this.newSp.contains(str)) {
            return false;
        }
        return true;
    }

    public MigrationSharedPreferences(SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2) {
        this.kevaSp = sharedPreferences;
        this.newSp = sharedPreferences2;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        if (this.newSp.contains(str)) {
            monitorStatusRate(1);
            return this.newSp.getBoolean(str, z);
        }
        if (this.kevaSp.contains(str)) {
            boolean z2 = this.kevaSp.getBoolean(str, z);
            monitorStatusRate(2);
            this.newSp.edit().putBoolean(str, z2).apply();
            return z2;
        }
        return z;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        if (this.newSp.contains(str)) {
            monitorStatusRate(1);
            return this.newSp.getFloat(str, f);
        }
        if (this.kevaSp.contains(str)) {
            float f2 = this.kevaSp.getFloat(str, f);
            monitorStatusRate(2);
            this.newSp.edit().putFloat(str, f2).apply();
            return f2;
        }
        return f;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        if (this.newSp.contains(str)) {
            monitorStatusRate(1);
            return this.newSp.getInt(str, i);
        }
        if (this.kevaSp.contains(str)) {
            int i2 = this.kevaSp.getInt(str, i);
            monitorStatusRate(2);
            this.newSp.edit().putInt(str, i2).apply();
            return i2;
        }
        return i;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        if (this.newSp.contains(str)) {
            monitorStatusRate(1);
            return this.newSp.getLong(str, j);
        }
        if (this.kevaSp.contains(str)) {
            long j2 = this.kevaSp.getLong(str, j);
            monitorStatusRate(2);
            this.newSp.edit().putLong(str, j2).apply();
            return j2;
        }
        return j;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        if (this.newSp.contains(str)) {
            monitorStatusRate(1);
            return this.newSp.getStringSet(str, set);
        }
        if (this.kevaSp.contains(str)) {
            Set<String> stringSet = this.kevaSp.getStringSet(str, set);
            monitorStatusRate(2);
            this.newSp.edit().putStringSet(str, stringSet).apply();
            return stringSet;
        }
        return set;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        if (this.newSp.contains(str)) {
            monitorStatusRate(1);
            return this.newSp.getString(str, str2);
        }
        if (this.kevaSp.contains(str)) {
            try {
                String string = this.kevaSp.getString(str, str2);
                this.newSp.edit().putString(str, string).apply();
                monitorStatusRate(2);
                return string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.mm.mig3", "gstr", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("MigrationSharedPreferences", "Keva SP ClassCastException");
            }
        }
        return str2;
    }
}
