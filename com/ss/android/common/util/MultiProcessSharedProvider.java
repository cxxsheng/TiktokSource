package com.ss.android.common.util;

import X.C0HC7;
import X.C0HC8;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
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
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.uikit.base.AppHooks;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class MultiProcessSharedProvider extends ContentProvider {
    public static final String TYPE = "type";
    public static Uri sBaseUri;
    public static C0HC7 sInstance;
    public static UriMatcher sMatcher;
    public static String sShareAuthority;
    public Map<String, Object> mContentValues;
    public SharedPreferences mSharedPreferences;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    private synchronized SharedPreferences getMultiProcessSharedPreferences() {
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(getContext().getApplicationContext(), "multi_process_config", 4);
            this.mSharedPreferences = sharedPreferences2;
            return sharedPreferences2;
        }
        return sharedPreferences;
    }

    private synchronized void loadValues() {
        if (this.mContentValues == null) {
            this.mContentValues = new ConcurrentHashMap();
            SharedPreferences multiProcessSharedPreferences = getMultiProcessSharedPreferences();
            if (multiProcessSharedPreferences != null) {
                for (Map.Entry<String, ?> entry : multiProcessSharedPreferences.getAll().entrySet()) {
                    this.mContentValues.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (sMatcher == null) {
            try {
                Logger.debug();
                init(getContext());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "oc", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        try {
            AppHooks.InitHook initHook = AppHooks.getInitHook();
            if (initHook != null) {
                initHook.tryInit(getContext());
                return true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(getContext(), new Intent(getContext(), (Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.newmedia.message.MessageHandler")));
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.uti.MultiProcessSharedProvider", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return true;
        }
    }

    public static C0HC8 edit(Context context) {
        return new C0HC8(context);
    }

    private void notifyContentChanged(Uri uri) {
        getContext().getContentResolver().notifyChange(uri, null);
    }

    public static synchronized C0HC7 getMultiprocessShared(Context context) {
        if (sInstance == null) {
            sInstance = new C0HC7(context);
        }
        return sInstance;
    }

    public String com_ss_android_common_util_MultiProcessSharedProvider__getType$___twin___(Uri uri) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vnd.android.cursor.item/vnd.");
        sb.append(sShareAuthority);
        sb.append(".item");
        return StringBuilderCache.release(sb);
    }

    public static void init(Context context) {
        if (TextUtils.isEmpty(sShareAuthority)) {
            String providerAuthority = getProviderAuthority(context, MultiProcessSharedProvider.class.getName());
            sShareAuthority = providerAuthority;
            if (!TextUtils.isEmpty(providerAuthority)) {
                Logger.debug();
            } else {
                throw new IllegalStateException("Must Set MultiProcessSharedProvider Authority");
            }
        }
        UriMatcher uriMatcher = new UriMatcher(-1);
        sMatcher = uriMatcher;
        uriMatcher.addURI(sShareAuthority, "*/*", LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content://");
        sb.append(sShareAuthority);
        sBaseUri = Uri.parse(StringBuilderCache.release(sb));
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        sShareAuthority = providerInfo.authority;
        super.attachInfo(context, providerInfo);
    }

    public static String com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(MultiProcessSharedProvider multiProcessSharedProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, multiProcessSharedProvider.getClass().getCanonicalName());
        return multiProcessSharedProvider.com_ss_android_common_util_MultiProcessSharedProvider__getType$___twin___(uri);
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
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.MultiProcessSharedProvider", "gboova", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "gboova", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    public static float getFloatValue(Cursor cursor, float f) {
        if (cursor == null) {
            return f;
        }
        try {
            try {
                if (cursor.moveToFirst()) {
                    f = cursor.getFloat(0);
                }
                cursor.close();
                return f;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.MultiProcessSharedProvider", "gflva", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return f;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "gflva", "java/lang/Exception", ProfileManager.VERSION);
            return f;
        }
    }

    public static int getIntValue(Cursor cursor, int i) {
        if (cursor == null) {
            return i;
        }
        try {
            try {
                if (cursor.moveToFirst()) {
                    i = cursor.getInt(0);
                }
                cursor.close();
                return i;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.MultiProcessSharedProvider", "gint3va", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return i;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "gint3va", "java/lang/Exception", ProfileManager.VERSION);
            return i;
        }
    }

    public static long getLongValue(Cursor cursor, long j) {
        if (cursor == null) {
            return j;
        }
        try {
            try {
                if (cursor.moveToFirst()) {
                    j = cursor.getLong(0);
                }
                cursor.close();
                return j;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.com.uti.MultiProcessSharedProvider", "glonva", "java/lang/Throwable", ProfileManager.VERSION);
                    cursor.close();
                    return j;
                } catch (Throwable th2) {
                    try {
                        cursor.close();
                        throw th2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "glonva", "java/lang/Exception", ProfileManager.VERSION);
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.com.uti.MultiProcessSharedProvider", "glonva", "java/lang/Exception", ProfileManager.VERSION);
            return j;
        }
    }

    public static String getProviderAuthority(Context context, String str) {
        if (context != null && !StringUtils.isEmpty(str)) {
            try {
                for (ProviderInfo providerInfo : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 8).providers) {
                    if (str.equals(providerInfo.name)) {
                        return providerInfo.authority;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "getProviderAuthority", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static String getStringValue(Cursor cursor, String str) {
        if (cursor == null) {
            return str;
        }
        try {
            try {
                if (cursor.moveToFirst()) {
                    str = cursor.getString(0);
                }
                cursor.close();
                return str;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.com.uti.MultiProcessSharedProvider", "gstrva", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return str;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "gstrva", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public Uri com_ss_android_common_util_MultiProcessSharedProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        if (sMatcher.match(uri) == 65536) {
            try {
                loadValues();
                SharedPreferences.Editor editorEdit = null;
                for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                    Object value = entry.getValue();
                    String key = entry.getKey();
                    Logger.debug();
                    if (value == null) {
                        this.mContentValues.remove(key);
                    } else {
                        Object obj = this.mContentValues.get(key);
                        if (obj == null || !obj.equals(value)) {
                            this.mContentValues.put(key, value);
                        }
                    }
                    Logger.debug();
                    if (editorEdit == null) {
                        editorEdit = getMultiProcessSharedPreferences().edit();
                    }
                    if (value == null) {
                        editorEdit.remove(key);
                    } else if (value instanceof String) {
                        editorEdit.putString(key, (String) value);
                        notifyContentChanged(getContentUri(getContext(), key, "string"));
                    } else if (value instanceof Boolean) {
                        editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                        notifyContentChanged(getContentUri(getContext(), key, "boolean"));
                    } else if (value instanceof Long) {
                        editorEdit.putLong(key, ((Long) value).longValue());
                        notifyContentChanged(getContentUri(getContext(), key, "long"));
                    } else if (value instanceof Integer) {
                        editorEdit.putInt(key, ((Integer) value).intValue());
                        notifyContentChanged(getContentUri(getContext(), key, "integer"));
                    } else if (value instanceof Float) {
                        editorEdit.putFloat(key, ((Float) value).floatValue());
                        notifyContentChanged(getContentUri(getContext(), key, "float"));
                    } else {
                        throw new IllegalArgumentException("Unsupported type " + uri);
                    }
                }
                if (editorEdit == null) {
                    return null;
                }
                editorEdit.apply();
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "com_ss_android_common_util_MultiProcessSharedProvider__insert$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        throw new IllegalArgumentException("Unsupported uri " + uri);
    }

    public static Uri com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(MultiProcessSharedProvider multiProcessSharedProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, multiProcessSharedProvider.getClass().getCanonicalName());
        return multiProcessSharedProvider.com_ss_android_common_util_MultiProcessSharedProvider__insert$___twin___(uri, contentValues);
    }

    public static final synchronized Uri getContentUri(Context context, String str, String str2) {
        if (sBaseUri == null) {
            try {
                Logger.debug();
                init(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "getContentUri", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return sBaseUri.buildUpon().appendPath(str).appendPath(str2).build();
    }

    public int com_ss_android_common_util_MultiProcessSharedProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        if (sMatcher.match(uri) == 65536) {
            try {
                loadValues();
                getMultiProcessSharedPreferences().edit().clear().commit();
                this.mContentValues.clear();
                notifyContentChanged(getContentUri(getContext(), "key", "type"));
                return 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "com_ss_android_common_util_MultiProcessSharedProvider__delete$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                return 0;
            }
        }
        throw new IllegalArgumentException("Unsupported uri " + uri);
    }

    public int com_ss_android_common_util_MultiProcessSharedProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    public static int com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(MultiProcessSharedProvider multiProcessSharedProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, multiProcessSharedProvider.getClass().getCanonicalName());
        return multiProcessSharedProvider.com_ss_android_common_util_MultiProcessSharedProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(MultiProcessSharedProvider multiProcessSharedProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, multiProcessSharedProvider.getClass().getCanonicalName());
        return multiProcessSharedProvider.com_ss_android_common_util_MultiProcessSharedProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00d8: MOVE (r5 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:84279512), block:B:45:0x00d8 */
    public Cursor com_ss_android_common_util_MultiProcessSharedProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        Cursor cursor;
        int i2;
        if (sMatcher.match(uri) == 65536) {
            Cursor cursor2 = null;
            try {
                loadValues();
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
                Logger.debug();
                rowBuilderNewRow2.add(objValueOf);
                return matrixCursor2;
            } catch (Exception e2) {
                e = e2;
                cursor2 = cursor;
                CatcherTrace.reportThrowable(e, "c.s.a.com.uti.MultiProcessSharedProvider", "com_ss_android_common_util_MultiProcessSharedProvider__query$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                return cursor2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported uri ");
        sb.append(uri);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static Cursor com_ss_android_common_util_MultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(MultiProcessSharedProvider multiProcessSharedProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, multiProcessSharedProvider.getClass().getCanonicalName());
        return multiProcessSharedProvider.com_ss_android_common_util_MultiProcessSharedProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
