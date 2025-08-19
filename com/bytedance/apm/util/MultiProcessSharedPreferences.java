package com.bytedance.apm.util;

import X.C1284320jPv;
import X.C1284350jPy;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.apm.util.MultiProcessSharedPreferences;
import com.bytedance.apm.util.SpPair;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class MultiProcessSharedPreferences extends ContentProvider implements SharedPreferences {
    public static String MONITOR_CONFIG_SP_NAME = "apm_config";
    public static String MONITOR_PROVIDER_SUFFIX = ".apm6";
    public Application mApp;
    public ContentResolver mContentResolver;
    public Uri mDefaultUri;
    public String mUriString;

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public int com_bytedance_apm_util_MultiProcessSharedPreferences__delete$___twin___(Uri uri, String str, String[] strArr) {
        return -1;
    }

    public String com_bytedance_apm_util_MultiProcessSharedPreferences__getType$___twin___(Uri uri) {
        return null;
    }

    public Uri com_bytedance_apm_util_MultiProcessSharedPreferences__insert$___twin___(Uri uri, ContentValues contentValues) {
        return null;
    }

    public Cursor com_bytedance_apm_util_MultiProcessSharedPreferences__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public int com_bytedance_apm_util_MultiProcessSharedPreferences__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return -1;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public MultiProcessSharedPreferences() {
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new SharedPreferences.Editor() { // from class: X.0H97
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
                    MultiProcessSharedPreferences multiProcessSharedPreferences = this.LIZJ;
                    GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, multiProcessSharedPreferences.mDefaultUri, multiProcessSharedPreferences.mUriString, "edit", bundle);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.uti.MultiProcessSharedPreferences$EditorImpl", "app1", "java/lang/Exception", ProfileManager.VERSION);
                    C1284320jPv.LIZJ("MultiProcessSharedPref", "apply exception: ", e);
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
                this.LIZIZ.put(str, ListUtils.LIZJ(set));
                return this;
            }
        };
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        this.mContentResolver = getContext().getContentResolver();
        return false;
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
            map.put(next.a, next.b);
        }
        return map;
    }

    public static SharedPreferences getSharedPreferences(Context context) {
        return getProviderSharedPreferences(context);
    }

    public static SharedPreferences getProviderSharedPreferences(Context context) {
        Application application;
        if (context instanceof Application) {
            application = (Application) context;
        } else {
            application = (Application) context.getApplicationContext();
        }
        return new MultiProcessSharedPreferences(application);
    }

    public MultiProcessSharedPreferences(Application application) {
        this.mApp = application;
        Uri spUri = getSpUri(application);
        this.mDefaultUri = spUri;
        this.mUriString = spUri.toString();
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSpUri is ");
            sb.append(this.mDefaultUri);
            C1284320jPv.LIZ("MultiProcessSharedPref", StringBuilderCache.release(sb));
        }
    }

    public static Uri getSpUri(Context context) {
        Uri uri;
        String packageName = context.getPackageName();
        String providerAuthority = ToolUtils.getProviderAuthority(context, MultiProcessSharedPreferences.class.getName());
        if (TextUtils.isEmpty(providerAuthority)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(packageName);
            sb.append(MONITOR_PROVIDER_SUFFIX);
            uri = Uri.parse(StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("content://");
            sb2.append(providerAuthority);
            uri = Uri.parse(StringBuilderCache.release(sb2));
            if (C1284350jPy.LIZ()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("authority is ");
                sb3.append(uri);
                C1284320jPv.LIZ("MultiProcessSharedPref", StringBuilderCache.release(sb3));
            }
        }
        return uri.buildUpon().appendPath("sp").appendPath(MONITOR_CONFIG_SP_NAME).build();
    }

    private synchronized android.util.Pair<SharedPreferences, String> parseMethod(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String str = null;
        if (pathSegments == null || pathSegments.size() < 2 || !"sp".equals(pathSegments.get(0))) {
            return null;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(getContext(), pathSegments.get(1), 0);
        if (pathSegments.size() > 2) {
            str = pathSegments.get(2);
        }
        return new android.util.Pair<>(sharedPreferences, str);
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        String strRelease;
        Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call;
        if (this.mDefaultUri == null) {
            return false;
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
            bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(contentResolver, uri, strRelease, "contains", null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.MultiProcessSharedPreferences", "con11", "java/lang/Throwable", ProfileManager.VERSION);
            C1284320jPv.LIZJ("APM-AsyncTask", "contains", th);
        }
        if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call == null || !bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getBoolean("contains")) {
            return false;
        }
        return true;
    }

    private Bundle containsSP(SharedPreferences sharedPreferences, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("contains", sharedPreferences.contains(str));
        return bundle;
    }

    public static String com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(MultiProcessSharedPreferences multiProcessSharedPreferences, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, multiProcessSharedPreferences.getClass().getCanonicalName());
        return multiProcessSharedPreferences.com_bytedance_apm_util_MultiProcessSharedPreferences__getType$___twin___(uri);
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        ArrayList<SpPair> pairs = getPairs(str, str2);
        if (pairs == null) {
            return null;
        }
        return (String) pairs.get(0).b;
    }

    private void editSP(SharedPreferences sharedPreferences, Bundle bundle) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bundle.getBoolean("clear")) {
            editorEdit.clear();
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("edit");
        if (parcelableArrayList == null) {
            return;
        }
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            SpPair spPair = (SpPair) it.next();
            Object obj = spPair.b;
            if (obj == null) {
                editorEdit.remove(spPair.a);
            } else {
                edit(editorEdit, spPair.a, obj);
            }
        }
        editorEdit.commit();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        ArrayList<SpPair> pairs = getPairs(str, String.valueOf(z));
        if (pairs == null) {
            return z;
        }
        Object obj = pairs.get(0).b;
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
        Object obj = pairs.get(0).b;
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
        Object obj = pairs.get(0).b;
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
        Object obj = pairs.get(0).b;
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
        if (pairs == null || pairs.get(0).b == null) {
            return null;
        }
        String[] strArr = (String[]) pairs.get(0).b;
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
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.MultiProcessSharedPreferences", "getPairs", "java/lang/Exception", ProfileManager.VERSION);
            bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = null;
        }
        if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call == null) {
            return null;
        }
        bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.setClassLoader(getClass().getClassLoader());
        return bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getParcelableArrayList("sp");
    }

    public static Uri com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(MultiProcessSharedPreferences multiProcessSharedPreferences, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, multiProcessSharedPreferences.getClass().getCanonicalName());
        return multiProcessSharedPreferences.com_bytedance_apm_util_MultiProcessSharedPreferences__insert$___twin___(uri, contentValues);
    }

    public static void edit(SharedPreferences.Editor editor, String str, Object obj) {
        if (obj instanceof String) {
            editor.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Float) {
            editor.putFloat(str, ((Float) obj).floatValue());
        } else if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
        } else {
            if (!(obj instanceof String[])) {
                return;
            }
            editor.putStringSet(str, new HashSet(Arrays.asList((Object[]) obj)));
        }
    }

    private Bundle querySP(SharedPreferences sharedPreferences, String str, Object obj) {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (str == null) {
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                arrayList.add(new SpPair(entry.getKey(), entry.getValue()));
            }
            bundle.putParcelableArrayList("sp", arrayList);
            return bundle;
        }
        Object obj2 = sharedPreferences.getAll().get(str);
        if (obj2 != null) {
            obj = obj2;
        }
        if (obj instanceof Set) {
            obj = com.bytedance.apm6.util.ListUtils.LIZJ((Set) obj);
        }
        arrayList.add(new SpPair(str, obj));
        bundle.putParcelableArrayList("sp", arrayList);
        return bundle;
    }

    public Bundle com_bytedance_apm_util_MultiProcessSharedPreferences__call$___twin___(String str, String str2, Bundle bundle) {
        SpPair spPair;
        if (bundle != null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        android.util.Pair<SharedPreferences, String> method = parseMethod(Uri.parse(str));
        Object obj = null;
        if (method == null) {
            return null;
        }
        if ("query".equals(str2)) {
            if (bundle != null && (spPair = (SpPair) bundle.getParcelable("sp")) != null) {
                obj = spPair.b;
            }
            return querySP((SharedPreferences) method.first, (String) method.second, obj);
        }
        if ("contains".equals(str2)) {
            return containsSP((SharedPreferences) method.first, (String) method.second);
        }
        if ("edit".equals(str2) && bundle != null) {
            try {
                editSP((SharedPreferences) method.first, bundle);
                long jClearCallingIdentity = Binder.clearCallingIdentity();
                this.mContentResolver.notifyChange(Uri.parse(str), null);
                Binder.restoreCallingIdentity(jClearCallingIdentity);
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.uti.MultiProcessSharedPreferences", "com_bytedance_apm_util_MultiProcessSharedPreferences__call$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                C1284320jPv.LIZJ("MultiProcessSharedPref", "edit", th);
            }
        }
        return null;
    }

    public static Bundle com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(MultiProcessSharedPreferences multiProcessSharedPreferences, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, multiProcessSharedPreferences.getClass().getCanonicalName());
        return multiProcessSharedPreferences.com_bytedance_apm_util_MultiProcessSharedPreferences__call$___twin___(str, str2, bundle);
    }

    public static int com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(MultiProcessSharedPreferences multiProcessSharedPreferences, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, multiProcessSharedPreferences.getClass().getCanonicalName());
        return multiProcessSharedPreferences.com_bytedance_apm_util_MultiProcessSharedPreferences__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(MultiProcessSharedPreferences multiProcessSharedPreferences, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, multiProcessSharedPreferences.getClass().getCanonicalName());
        return multiProcessSharedPreferences.com_bytedance_apm_util_MultiProcessSharedPreferences__update$___twin___(uri, contentValues, str, strArr);
    }

    public static Cursor com_bytedance_apm_util_MultiProcessSharedPreferences_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(MultiProcessSharedPreferences multiProcessSharedPreferences, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, multiProcessSharedPreferences.getClass().getCanonicalName());
        return multiProcessSharedPreferences.com_bytedance_apm_util_MultiProcessSharedPreferences__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
