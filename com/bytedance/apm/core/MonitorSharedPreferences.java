package com.bytedance.apm.core;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.apm.core.MonitorSharedPreferences;
import com.bytedance.apm.core.SpPair;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class MonitorSharedPreferences implements SharedPreferences {
    public static int sTargetPID = -1;
    public Application mApp;
    public Uri mDefaultUri;
    public String mUriString;

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new SharedPreferences.Editor() { // from class: X.0H95
            public boolean LIZ;
            public final HashMap<String, Object> LIZIZ = new HashMap<>();

            @Override // android.content.SharedPreferences.Editor
            public final boolean commit() {
                apply();
                return true;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor clear() {
                this.LIZIZ.clear();
                this.LIZ = true;
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final void apply() {
                if (!this.LIZ && this.LIZIZ.isEmpty()) {
                    return;
                }
                Bundle bundle = new Bundle();
                if (this.LIZ) {
                    bundle.putBoolean("clear", true);
                }
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.LIZIZ.size());
                for (Map.Entry<String, Object> entry : this.LIZIZ.entrySet()) {
                    arrayList.add(new SpPair(entry.getKey(), entry.getValue()));
                }
                bundle.putParcelableArrayList("edit", arrayList);
                try {
                    ContentResolver contentResolver = this.LIZJ.mApp.getContentResolver();
                    MonitorSharedPreferences monitorSharedPreferences = this.LIZJ;
                    GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, monitorSharedPreferences.mDefaultUri, monitorSharedPreferences.mUriString, "edit", bundle);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.co.MonitorSharedPreferences$EditorImpl", "app1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor remove(String str) {
                this.LIZIZ.put(str, null);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putString(String str, String str2) {
                this.LIZIZ.put(str, str2);
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putBoolean(String str, boolean z) {
                this.LIZIZ.put(str, Boolean.valueOf(z));
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putFloat(String str, float f) {
                this.LIZIZ.put(str, Float.valueOf(f));
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putInt(String str, int i) {
                this.LIZIZ.put(str, Integer.valueOf(i));
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putLong(String str, long j) {
                this.LIZIZ.put(str, Long.valueOf(j));
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
                this.LIZIZ.put(str, ListUtils.toArray(set));
                return this;
            }
        };
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        ArrayList<SpPair> pairs = getPairs(null, null);
        if (pairs == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<SpPair> it = pairs.iterator();
        while (it.hasNext()) {
            SpPair next = it.next();
            map.put(next.mKey, next.mValue);
        }
        return map;
    }

    public static boolean isProviderProcess(Context context) {
        if (sTargetPID == -1) {
            sTargetPID = getProviderPID(context);
        }
        if (sTargetPID == Process.myPid()) {
            return true;
        }
        return false;
    }

    public static int getProviderPID(Context context) {
        try {
            ContentResolver contentResolver = context.getContentResolver();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(context.getPackageName());
            sb.append(".apm");
            Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, Uri.parse(StringBuilderCache.release(sb)), "getPid", null, null);
            if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null) {
                return bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("Pid", -1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.co.MonitorSharedPreferences", "getProviderPID", "java/lang/Exception", ProfileManager.VERSION);
        }
        return -1;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        String strRelease;
        try {
            ContentResolver contentResolver = this.mApp.getContentResolver();
            Uri uri = this.mDefaultUri;
            if (str != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mUriString);
                sb.append("/");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = this.mUriString;
            }
            Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, uri, strRelease, "contains", null);
            if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null && bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getBoolean("contains")) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.co.MonitorSharedPreferences", "con11", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static SharedPreferences getProviderSharedPreferences(Context context, String str) {
        Application application;
        if (context instanceof Application) {
            application = (Application) context;
        } else {
            application = (Application) context.getApplicationContext();
        }
        return new MonitorSharedPreferences(application, str);
    }

    public static SharedPreferences getSharedPreferences(Context context, String str) {
        if (isProviderProcess(context)) {
            return KevaSpAopHook.getSharedPreferences(context, str, 0);
        }
        return getProviderSharedPreferences(context, str);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        ArrayList<SpPair> pairs = getPairs(str, str2);
        if (pairs == null) {
            return null;
        }
        return (String) pairs.get(0).mValue;
    }

    public MonitorSharedPreferences(Application application, String str) {
        this.mApp = application;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content://");
        sb.append(application.getPackageName());
        sb.append(".apm");
        sb.append("/sp/");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        this.mUriString = strRelease;
        this.mDefaultUri = Uri.parse(strRelease);
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        ArrayList<SpPair> pairs = getPairs(str, String.valueOf(z));
        if (pairs == null) {
            return z;
        }
        Object obj = pairs.get(0).mValue;
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            return Boolean.valueOf((String) obj).booleanValue();
        }
        return z;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        ArrayList<SpPair> pairs = getPairs(str, String.valueOf(f));
        if (pairs == null) {
            return f;
        }
        Object obj = pairs.get(0).mValue;
        if (obj instanceof Float) {
            return ((Float) obj).floatValue();
        }
        if (obj instanceof String) {
            return Float.valueOf((String) obj).floatValue();
        }
        return f;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        ArrayList<SpPair> pairs = getPairs(str, String.valueOf(i));
        if (pairs == null) {
            return i;
        }
        Object obj = pairs.get(0).mValue;
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (obj instanceof String) {
            return Integer.decode((String) obj).intValue();
        }
        return i;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        ArrayList<SpPair> pairs = getPairs(str, String.valueOf(j));
        if (pairs == null) {
            return j;
        }
        Object obj = pairs.get(0).mValue;
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (obj instanceof String) {
            return Long.decode((String) obj).longValue();
        }
        return j;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        ArrayList<SpPair> pairs = getPairs(str, set);
        if (pairs == null || pairs.get(0).mValue == null) {
            return null;
        }
        String[] strArr = (String[]) pairs.get(0).mValue;
        HashSet hashSet = new HashSet(strArr.length);
        hashSet.addAll(Arrays.asList(strArr));
        return hashSet;
    }

    private ArrayList<SpPair> getPairs(String str, Object obj) {
        Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call;
        String strRelease;
        Bundle bundle = new Bundle();
        if (obj != null) {
            bundle.putParcelable("sp", new SpPair(str, obj));
        }
        try {
            ContentResolver contentResolver = this.mApp.getContentResolver();
            Uri uri = this.mDefaultUri;
            if (str != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.mUriString);
                sb.append("/");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = this.mUriString;
            }
            if (obj == null) {
                bundle = null;
            }
            bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, uri, strRelease, "query", bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.co.MonitorSharedPreferences", "getPairs", "java/lang/Exception", ProfileManager.VERSION);
            bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = null;
        }
        if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call == null) {
            return null;
        }
        bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.setClassLoader(getClass().getClassLoader());
        return bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getParcelableArrayList("sp");
    }
}
