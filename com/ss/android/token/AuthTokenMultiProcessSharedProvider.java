package com.ss.android.token;

import O.O;
import X.C0HC9;
import X.C0HCA;
import X.C0VYC;
import X.C0VZ8;
import X.C804190VZu;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.AuthTokenMultiProcessSharedProvider;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AuthTokenMultiProcessSharedProvider extends ContentProvider {
    public static final String TYPE = "type";
    public static Uri sBaseUri = null;
    public static C0HCA sInstance = null;
    public static UriMatcher sMatcher = null;
    public static String sShareAuthority = null;
    public static String sSpName = "token_shared_preference";
    public Map<String, Object> mContentValues = new ConcurrentHashMap();
    public volatile boolean mHasCreate = false;
    public final Object mLock = new Object();
    public SharedPreferences mSharedPreferences;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static boolean isInitWithFailure() {
        if (TextUtils.isEmpty(sShareAuthority) || sMatcher == null) {
            return true;
        }
        return false;
    }

    private void delayOnCreate() {
        if (!this.mHasCreate) {
            synchronized (this.mLock) {
                if (!this.mHasCreate) {
                    loadValues();
                    this.mHasCreate = true;
                }
            }
        }
    }

    private synchronized SharedPreferences getMultiProcessSharedPreferences() {
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(getContext().getApplicationContext(), sSpName, 4);
            this.mSharedPreferences = sharedPreferences2;
            return sharedPreferences2;
        }
        return sharedPreferences;
    }

    private void loadValues() throws JSONException {
        SharedPreferences multiProcessSharedPreferences = getMultiProcessSharedPreferences();
        if (multiProcessSharedPreferences == null) {
            return;
        }
        for (Map.Entry<String, ?> entry : multiProcessSharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && key != null) {
                this.mContentValues.put(key, value);
            } else {
                try {
                    C0VYC.LIZ("AuthTokenMultiProcessShared", "MultiProcessShareProvider loadValues key_ = " + key + " value_ = " + value);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key_", key);
                    jSONObject.put("value_", value);
                    TTTokenMonitor.onTokenEvent("token_sp_error", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "loadValues", "java/lang/Exception", ProfileManager.VERSION);
                    TTTokenMonitor.LIZLLL(e);
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (TTAccountInit.LIZIZ != null) {
            TTAccountInit.LIZIZ.isLocalTest();
        }
        if (getContext() != null && (getContext().getApplicationContext() instanceof Application)) {
            C804190VZu.LIZJ((Application) getContext().getApplicationContext());
        }
        if (sMatcher == null) {
            try {
                C0VYC.LIZ("AuthTokenMultiProcessSharedProvider", "init form onCreate");
                init(getContext());
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "oc", "java/lang/Exception", ProfileManager.VERSION);
                TTTokenMonitor.LIZLLL(e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return true;
    }

    public static C0HC9 edit(Context context) {
        return new C0HC9(context);
    }

    public static SharedPreferences getSharedPreferences(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, sSpName, 4);
    }

    public void notifyContentChanged(Uri uri) {
        getContext().getContentResolver().notifyChange(uri, null);
    }

    public String com_ss_android_token_AuthTokenMultiProcessSharedProvider__getType$___twin___(Uri uri) {
        delayOnCreate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vnd.android.cursor.item/vnd.");
        sb.append(sShareAuthority);
        sb.append(".item");
        return StringBuilderCache.release(sb);
    }

    public static void init(Context context) {
        if (TextUtils.isEmpty(sShareAuthority)) {
            sShareAuthority = getProviderAuthority(context, AuthTokenMultiProcessSharedProvider.class.getName());
        }
        if (!TextUtils.isEmpty(sShareAuthority)) {
            C0VYC.LIZ("AuthTokenMultiProcessSharedProvider", sShareAuthority);
            UriMatcher uriMatcher = new UriMatcher(-1);
            sMatcher = uriMatcher;
            uriMatcher.addURI(sShareAuthority, "*/*", LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(sShareAuthority);
            sBaseUri = Uri.parse(StringBuilderCache.release(sb));
            return;
        }
        throw new IllegalStateException("Must Set AuthTokenMultiProcessSharedProvider Authority");
    }

    private Runnable createNotifyRunnable(final String str, final String str2) {
        return new Runnable() { // from class: X.0HCB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AuthTokenMultiProcessSharedProvider authTokenMultiProcessSharedProvider = this.c;
                authTokenMultiProcessSharedProvider.notifyContentChanged(AuthTokenMultiProcessSharedProvider.getContentUri(authTokenMultiProcessSharedProvider.getContext(), str, str2));
            }
        };
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (providerInfo != null) {
            sShareAuthority = providerInfo.authority;
        }
        super.attachInfo(context, providerInfo);
    }

    public static String com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(AuthTokenMultiProcessSharedProvider authTokenMultiProcessSharedProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, authTokenMultiProcessSharedProvider.getClass().getCanonicalName());
        return authTokenMultiProcessSharedProvider.com_ss_android_token_AuthTokenMultiProcessSharedProvider__getType$___twin___(uri);
    }

    public static float getFloatValue(Cursor cursor, float f) {
        try {
            if (cursor == null) {
                return f;
            }
            try {
                if (cursor.moveToFirst()) {
                    f = cursor.getFloat(0);
                }
                cursor.close();
                return f;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gflva", "java/lang/Throwable", ProfileManager.VERSION);
                    TTTokenMonitor.LIZLLL(th);
                    cursor.close();
                    return f;
                } catch (Throwable th2) {
                    try {
                        cursor.close();
                        throw th2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gflva", "java/lang/Exception", ProfileManager.VERSION);
                        TTTokenMonitor.LIZLLL(e);
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gflva", "java/lang/Exception", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(e2);
            return f;
        }
    }

    public static int getIntValue(Cursor cursor, int i) {
        try {
            if (cursor == null) {
                return i;
            }
            try {
                if (cursor.moveToFirst()) {
                    i = cursor.getInt(0);
                }
                cursor.close();
                return i;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gint3va", "java/lang/Throwable", ProfileManager.VERSION);
                    TTTokenMonitor.LIZLLL(th);
                    cursor.close();
                    return i;
                } catch (Throwable th2) {
                    try {
                        cursor.close();
                        throw th2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gint3va", "java/lang/Exception", ProfileManager.VERSION);
                        TTTokenMonitor.LIZLLL(e);
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gint3va", "java/lang/Exception", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(e2);
            return i;
        }
    }

    public static long getLongValue(Cursor cursor, long j) {
        try {
            if (cursor == null) {
                return j;
            }
            try {
                if (cursor.moveToFirst()) {
                    j = cursor.getLong(0);
                }
                cursor.close();
                return j;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "glonva", "java/lang/Throwable", ProfileManager.VERSION);
                    TTTokenMonitor.LIZLLL(th);
                    cursor.close();
                    return j;
                } catch (Throwable th2) {
                    try {
                        cursor.close();
                        throw th2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "glonva", "java/lang/Exception", ProfileManager.VERSION);
                        TTTokenMonitor.LIZLLL(e);
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "glonva", "java/lang/Exception", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(e2);
            return j;
        }
    }

    public static String getStringValue(Cursor cursor, String str) {
        try {
            if (cursor == null) {
                return str;
            }
            try {
                if (cursor.moveToFirst()) {
                    str = cursor.getString(0);
                }
                cursor.close();
                return str;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gstrva", "java/lang/Throwable", ProfileManager.VERSION);
                    TTTokenMonitor.LIZLLL(th);
                    cursor.close();
                    return str;
                } catch (Throwable th2) {
                    try {
                        cursor.close();
                        throw th2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gstrva", "java/lang/Exception", ProfileManager.VERSION);
                        TTTokenMonitor.LIZLLL(e);
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gstrva", "java/lang/Exception", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(e2);
            return str;
        }
    }

    public static boolean getBooleanValue(Cursor cursor, boolean z) {
        try {
            if (cursor == null) {
                return z;
            }
            try {
                if (cursor.moveToFirst()) {
                    if (cursor.getInt(0) > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                cursor.close();
                return z;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gboova", "java/lang/Throwable", ProfileManager.VERSION);
                    TTTokenMonitor.LIZLLL(th);
                    cursor.close();
                    return z;
                } catch (Throwable th2) {
                    try {
                        cursor.close();
                        throw th2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gboova", "java/lang/Exception", ProfileManager.VERSION);
                        TTTokenMonitor.LIZLLL(e);
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "gboova", "java/lang/Exception", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(e2);
            return z;
        }
    }

    public static String getProviderAuthority(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                for (ProviderInfo providerInfo : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 8).providers) {
                    if (str.equals(providerInfo.name)) {
                        return providerInfo.authority;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "getProviderAuthority", "java/lang/Exception", ProfileManager.VERSION);
                TTTokenMonitor.LIZLLL(e);
            }
            new StringBuilder();
            return O.C(context.getPackageName(), ".auth_token.SHARE_PROVIDER_AUTHORITY");
        }
        return null;
    }

    public Uri com_ss_android_token_AuthTokenMultiProcessSharedProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        ArrayList arrayList;
        SharedPreferences.Editor editorEdit;
        Runnable runnableCreateNotifyRunnable;
        delayOnCreate();
        if (isInitWithFailure()) {
            return null;
        }
        if (sMatcher.match(uri) == 65536) {
            try {
                arrayList = new ArrayList();
                editorEdit = null;
                for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                    Object value = entry.getValue();
                    String key = entry.getKey();
                    C0VYC.LIZ("AuthTokenMultiProcessShared", "MultiProcessShareProvider reallly insert key = " + key + " value = " + C0VZ8.LJIIIZ(value));
                    if (key != null) {
                        if (value == null) {
                            this.mContentValues.remove(key);
                        } else {
                            Object obj = this.mContentValues.get(key);
                            if (obj == null || !obj.equals(value)) {
                                this.mContentValues.put(key, value);
                            }
                        }
                        C0VYC.LIZ("AuthTokenMultiProcessShared", "MultiProcessShareProvider reallly insert key = " + key + " value = " + C0VZ8.LJIIIZ(value));
                        if (editorEdit == null) {
                            editorEdit = getMultiProcessSharedPreferences().edit();
                        }
                        if (value == null) {
                            editorEdit.remove(key);
                        } else {
                            if (value instanceof String) {
                                editorEdit.putString(key, (String) value);
                                runnableCreateNotifyRunnable = createNotifyRunnable(key, "string");
                            } else if (value instanceof Boolean) {
                                editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                                runnableCreateNotifyRunnable = createNotifyRunnable(key, "boolean");
                            } else if (value instanceof Long) {
                                editorEdit.putLong(key, ((Long) value).longValue());
                                runnableCreateNotifyRunnable = createNotifyRunnable(key, "long");
                            } else if (value instanceof Integer) {
                                editorEdit.putInt(key, ((Integer) value).intValue());
                                runnableCreateNotifyRunnable = createNotifyRunnable(key, "integer");
                            } else if (value instanceof Float) {
                                editorEdit.putFloat(key, ((Float) value).floatValue());
                                runnableCreateNotifyRunnable = createNotifyRunnable(key, "float");
                            } else {
                                throw new IllegalArgumentException("Unsupported type " + uri);
                            }
                            if (runnableCreateNotifyRunnable != null) {
                                arrayList.add(runnableCreateNotifyRunnable);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "com_ss_android_token_AuthTokenMultiProcessSharedProvider__insert$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                TTTokenMonitor.LIZLLL(e);
            }
            if (editorEdit == null) {
                return null;
            }
            editorEdit.apply();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            return null;
        }
        throw new IllegalArgumentException("Unsupported uri " + uri);
    }

    public static Uri com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(AuthTokenMultiProcessSharedProvider authTokenMultiProcessSharedProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, authTokenMultiProcessSharedProvider.getClass().getCanonicalName());
        return authTokenMultiProcessSharedProvider.com_ss_android_token_AuthTokenMultiProcessSharedProvider__insert$___twin___(uri, contentValues);
    }

    public static synchronized C0HCA getMultiprocessShared(Context context, String str, boolean z) {
        if (sInstance == null) {
            sInstance = new C0HCA(context, str, z);
        }
        return sInstance;
    }

    public static final synchronized Uri getContentUri(Context context, String str, String str2) {
        if (sBaseUri == null) {
            try {
                C0VYC.LIZ("MultiProcessSharedProvider", "init form getContentUri");
                init(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "getContentUri", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                TTTokenMonitor.LIZLLL(e);
                return null;
            }
        }
        return sBaseUri.buildUpon().appendPath(str).appendPath(str2).build();
    }

    public int com_ss_android_token_AuthTokenMultiProcessSharedProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        delayOnCreate();
        if (isInitWithFailure()) {
            return 0;
        }
        if (sMatcher.match(uri) == 65536) {
            try {
                this.mContentValues.clear();
                getMultiProcessSharedPreferences().edit().clear().commit();
                notifyContentChanged(getContentUri(getContext(), "key", "type"));
                return 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "com_ss_android_token_AuthTokenMultiProcessSharedProvider__delete$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                TTTokenMonitor.LIZLLL(e);
                return 0;
            }
        }
        throw new IllegalArgumentException("Unsupported uri " + uri);
    }

    public int com_ss_android_token_AuthTokenMultiProcessSharedProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    public static int com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(AuthTokenMultiProcessSharedProvider authTokenMultiProcessSharedProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, authTokenMultiProcessSharedProvider.getClass().getCanonicalName());
        return authTokenMultiProcessSharedProvider.com_ss_android_token_AuthTokenMultiProcessSharedProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(AuthTokenMultiProcessSharedProvider authTokenMultiProcessSharedProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, authTokenMultiProcessSharedProvider.getClass().getCanonicalName());
        return authTokenMultiProcessSharedProvider.com_ss_android_token_AuthTokenMultiProcessSharedProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00fd: MOVE (r7 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:84345085), block:B:47:0x00fd */
    public Cursor com_ss_android_token_AuthTokenMultiProcessSharedProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        Cursor cursor;
        int i2;
        delayOnCreate();
        Cursor cursor2 = null;
        if (isInitWithFailure()) {
            return null;
        }
        if (sMatcher.match(uri) == 65536) {
            try {
                i = 1;
            } catch (Exception e) {
                e = e;
            }
            try {
                if ("all".equals(uri.getPathSegments().get(1))) {
                    Map<String, ?> all = getMultiProcessSharedPreferences().getAll();
                    MatrixCursor matrixCursor = new MatrixCursor(new String[]{"key_column", "value_column", "type_column"});
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor.newRow();
                        String str3 = "string";
                        if (!(value instanceof String)) {
                            if (value instanceof Boolean) {
                                str3 = "boolean";
                                if (((Boolean) value).booleanValue()) {
                                    i2 = 1;
                                } else {
                                    i2 = 0;
                                }
                                value = Integer.valueOf(i2);
                            } else if (value instanceof Integer) {
                                str3 = "integer";
                            } else if (value instanceof Long) {
                                str3 = "long";
                            } else if (value instanceof Float) {
                                str3 = "float";
                            }
                        }
                        rowBuilderNewRow.add(key);
                        rowBuilderNewRow.add(value);
                        rowBuilderNewRow.add(str3);
                    }
                    return matrixCursor;
                }
                String str4 = uri.getPathSegments().get(0);
                if (!this.mContentValues.containsKey(str4)) {
                    return null;
                }
                MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{str4});
                Object objValueOf = this.mContentValues.get(str4);
                MatrixCursor.RowBuilder rowBuilderNewRow2 = matrixCursor2.newRow();
                if (objValueOf instanceof Boolean) {
                    if (!((Boolean) objValueOf).booleanValue()) {
                        i = 0;
                    }
                    objValueOf = Integer.valueOf(i);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MultiProcessShareProvider  get key = ");
                sb.append(str4);
                sb.append(" value = ");
                sb.append(C0VZ8.LJIIIZ(objValueOf));
                C0VYC.LIZ("AuthTokenMultiProcessShared", StringBuilderCache.release(sb));
                rowBuilderNewRow2.add(objValueOf);
                return matrixCursor2;
            } catch (Exception e2) {
                e = e2;
                cursor2 = cursor;
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider", "com_ss_android_token_AuthTokenMultiProcessSharedProvider__query$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                TTTokenMonitor.LIZLLL(e);
                return cursor2;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unsupported uri ");
        sb2.append(uri);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public static Cursor com_ss_android_token_AuthTokenMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(AuthTokenMultiProcessSharedProvider authTokenMultiProcessSharedProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, authTokenMultiProcessSharedProvider.getClass().getCanonicalName());
        return authTokenMultiProcessSharedProvider.com_ss_android_token_AuthTokenMultiProcessSharedProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
