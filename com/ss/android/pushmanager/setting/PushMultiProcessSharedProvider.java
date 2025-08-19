package com.ss.android.pushmanager.setting;

import O.O;
import X.C0HAY;
import X.C0HZA;
import X.C441100HBh;
import X.C441110HBi;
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
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class PushMultiProcessSharedProvider extends ContentProvider {
    public static final String TYPE = "type";
    public static boolean mAllowStartOthersProcess;
    public static Uri sBaseUri;
    public static boolean sCurIsProviderProcess;
    public static C441110HBi sInstance;
    public static UriMatcher sMatcher;
    public static String sShareAuthority;
    public Map<String, Object> mContentValues = new ConcurrentHashMap();
    public volatile boolean mHasCreate = false;
    public final Object mLock = new Object();
    public SharedPreferences mSharedPreferences;

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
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
            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(getContext().getApplicationContext(), "push_multi_process_config", 4);
            this.mSharedPreferences = sharedPreferences2;
            return sharedPreferences2;
        }
        return sharedPreferences;
    }

    private void loadValues() {
        SharedPreferences multiProcessSharedPreferences = getMultiProcessSharedPreferences();
        if (multiProcessSharedPreferences == null) {
            return;
        }
        for (Map.Entry<String, ?> entry : multiProcessSharedPreferences.getAll().entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && value != null) {
                this.mContentValues.put(key, value);
            }
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        sCurIsProviderProcess = true;
        Context context = getContext();
        if (context != null) {
            C0HAY.LIZ((Application) context.getApplicationContext());
        }
        if (sMatcher != null) {
            return true;
        }
        try {
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("MultiProcessSharedProvider", "init form onCreate");
            }
            init(context);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "oc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void setAllowStartOthersProcess(boolean z) {
        mAllowStartOthersProcess = z;
    }

    public static C441100HBh edit(Context context) {
        return new C441100HBh(context);
    }

    public void notifyContentChanged(Uri uri) {
        getContext().getContentResolver().notifyChange(uri, null);
    }

    public static synchronized C441110HBi getMultiprocessShared(Context context) {
        if (sInstance == null) {
            sInstance = new C441110HBi(context);
        }
        return sInstance;
    }

    public String com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__getType$___twin___(Uri uri) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getType:");
        sb.append(uri.toString());
        C0HZA.LIZIZ("MultiProcessSharedProvider", StringBuilderCache.release(sb));
        sCurIsProviderProcess = true;
        delayOnCreate();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("vnd.android.cursor.item/vnd.");
        sb2.append(sShareAuthority);
        sb2.append(".item");
        return StringBuilderCache.release(sb2);
    }

    public static boolean allowStartOthersProcess(Context context) {
        boolean zLJJIIZ = ToolUtils.LJJIIZ(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mAllowStartOthersProcess  is ");
        sb.append(mAllowStartOthersProcess);
        sb.append(" isSmpProcess is ");
        sb.append(zLJJIIZ);
        C0HZA.LIZIZ("PushMultiProcessSP", StringBuilderCache.release(sb));
        if (!zLJJIIZ) {
            return true;
        }
        Boolean boolLJJII = ToolUtils.LJJII(context);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isMainProcessStartEd is ");
        sb2.append(boolLJJII);
        C0HZA.LIZIZ("PushMultiProcessSP", StringBuilderCache.release(sb2));
        if (boolLJJII != null && boolLJJII.booleanValue()) {
            return true;
        }
        return mAllowStartOthersProcess;
    }

    public static void init(Context context) {
        if (TextUtils.isEmpty(sShareAuthority)) {
            sShareAuthority = getProviderAuthority(context, PushMultiProcessSharedProvider.class.getName());
        }
        if (!TextUtils.isEmpty(sShareAuthority)) {
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("MultiProcessSharedProvider", sShareAuthority);
            }
            UriMatcher uriMatcher = new UriMatcher(-1);
            sMatcher = uriMatcher;
            uriMatcher.addURI(sShareAuthority, "*/*", LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(sShareAuthority);
            sBaseUri = Uri.parse(StringBuilderCache.release(sb));
            return;
        }
        throw new IllegalStateException("Must Set MultiProcessSharedProvider Authority");
    }

    private Runnable createNotifyRunnable(final String str, final String str2) {
        return new Runnable() { // from class: X.0HC4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PushMultiProcessSharedProvider pushMultiProcessSharedProvider = this.c;
                pushMultiProcessSharedProvider.notifyContentChanged(PushMultiProcessSharedProvider.getContentUri(pushMultiProcessSharedProvider.getContext(), str, str2));
            }
        };
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (providerInfo != null) {
            sShareAuthority = providerInfo.authority;
        }
        sCurIsProviderProcess = true;
        super.attachInfo(context, providerInfo);
    }

    public static String com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(PushMultiProcessSharedProvider pushMultiProcessSharedProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, pushMultiProcessSharedProvider.getClass().getCanonicalName());
        return pushMultiProcessSharedProvider.com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__getType$___twin___(uri);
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
                CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "gboova", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "gboova", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "gflva", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return f;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "gflva", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "gint3va", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return i;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "gint3va", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "glonva", "java/lang/Throwable", ProfileManager.VERSION);
                    cursor.close();
                    return j;
                } catch (Throwable th2) {
                    try {
                        cursor.close();
                        throw th2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "glonva", "java/lang/Exception", ProfileManager.VERSION);
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "glonva", "java/lang/Exception", ProfileManager.VERSION);
            return j;
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "gstrva", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return str;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "gstrva", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static String getProviderAuthority(Context context, String str) {
        C0HZA.LIZIZ("MultiProcessSharedProvider", O.C("getProviderAuthority:", str));
        if (context != null && !StringUtils.isEmpty(str)) {
            try {
                for (ProviderInfo providerInfo : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 8).providers) {
                    if (str.equals(providerInfo.name)) {
                        return providerInfo.authority;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "getProviderAuthority", "java/lang/Exception", ProfileManager.VERSION);
            }
            new StringBuilder();
            return O.C(context.getPackageName(), ".push.SHARE_PROVIDER_AUTHORITY");
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009a A[Catch: Exception -> 0x0167, TryCatch #0 {Exception -> 0x0167, blocks: (B:7:0x002f, B:8:0x003d, B:10:0x0043, B:17:0x007d, B:19:0x0085, B:21:0x008b, B:23:0x0096, B:25:0x009a, B:27:0x00b3, B:28:0x00b7, B:31:0x00c0, B:33:0x00ca, B:34:0x00cf, B:36:0x00d3, B:50:0x0131, B:37:0x00e0, B:39:0x00e4, B:40:0x00f4, B:42:0x00f8, B:43:0x0108, B:45:0x010c, B:46:0x011c, B:48:0x0120, B:51:0x0136, B:52:0x014c, B:22:0x0091, B:16:0x005f, B:55:0x0150, B:56:0x0157, B:58:0x015d), top: B:64:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c0 A[Catch: Exception -> 0x0167, TryCatch #0 {Exception -> 0x0167, blocks: (B:7:0x002f, B:8:0x003d, B:10:0x0043, B:17:0x007d, B:19:0x0085, B:21:0x008b, B:23:0x0096, B:25:0x009a, B:27:0x00b3, B:28:0x00b7, B:31:0x00c0, B:33:0x00ca, B:34:0x00cf, B:36:0x00d3, B:50:0x0131, B:37:0x00e0, B:39:0x00e4, B:40:0x00f4, B:42:0x00f8, B:43:0x0108, B:45:0x010c, B:46:0x011c, B:48:0x0120, B:51:0x0136, B:52:0x014c, B:22:0x0091, B:16:0x005f, B:55:0x0150, B:56:0x0157, B:58:0x015d), top: B:64:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.net.Uri com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__insert$___twin___(android.net.Uri r11, android.content.ContentValues r12) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.pushmanager.setting.PushMultiProcessSharedProvider.com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__insert$___twin___(android.net.Uri, android.content.ContentValues):android.net.Uri");
    }

    public static Uri com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(PushMultiProcessSharedProvider pushMultiProcessSharedProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, pushMultiProcessSharedProvider.getClass().getCanonicalName());
        return pushMultiProcessSharedProvider.com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__insert$___twin___(uri, contentValues);
    }

    public static final synchronized Uri getContentUri(Context context, String str, String str2) {
        if (sBaseUri == null) {
            try {
                if (C0HZA.LIZ) {
                    C0HZA.LIZIZ("MultiProcessSharedProvider", "init form getContentUri");
                }
                init(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "getContentUri", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return sBaseUri.buildUpon().appendPath(str).appendPath(str2).build();
    }

    public int com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("delete:");
        sb.append(uri.toString());
        sb.append(" ");
        sb.append(str);
        C0HZA.LIZIZ("MultiProcessSharedProvider", StringBuilderCache.release(sb));
        sCurIsProviderProcess = true;
        delayOnCreate();
        if (isInitWithFailure() || sMatcher.match(uri) == 65536) {
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unsupported uri ");
        sb2.append(uri);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public int com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        sCurIsProviderProcess = true;
        throw new UnsupportedOperationException();
    }

    public static int com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(PushMultiProcessSharedProvider pushMultiProcessSharedProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, pushMultiProcessSharedProvider.getClass().getCanonicalName());
        return pushMultiProcessSharedProvider.com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(PushMultiProcessSharedProvider pushMultiProcessSharedProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, pushMultiProcessSharedProvider.getClass().getCanonicalName());
        return pushMultiProcessSharedProvider.com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Object objValueOf;
        boolean z;
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query:");
        sb.append(uri.toString());
        C0HZA.LIZIZ("MultiProcessSharedProvider", StringBuilderCache.release(sb));
        int i2 = 1;
        sCurIsProviderProcess = true;
        delayOnCreate();
        MatrixCursor matrixCursor = null;
        if (isInitWithFailure()) {
            return null;
        }
        if (sMatcher.match(uri) == 65536) {
            try {
                if ("all".equals(uri.getPathSegments().get(1))) {
                    Map<String, ?> all = getMultiProcessSharedPreferences().getAll();
                    MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{"key_column", "value_column", "type_column"});
                    try {
                        for (Map.Entry<String, ?> entry : all.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            MatrixCursor.RowBuilder rowBuilderNewRow = matrixCursor2.newRow();
                            String str3 = "string";
                            if (!(value instanceof String)) {
                                if (value instanceof Boolean) {
                                    str3 = "boolean";
                                    if (((Boolean) value).booleanValue()) {
                                        i = 1;
                                    } else {
                                        i = 0;
                                    }
                                    value = Integer.valueOf(i);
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
                        return matrixCursor2;
                    } catch (Exception e) {
                        e = e;
                        matrixCursor = matrixCursor2;
                    }
                } else {
                    String str4 = uri.getPathSegments().get(0);
                    boolean zEqual = StringUtils.equal(str4, "current_app_state");
                    boolean zEqual2 = StringUtils.equal(str4, "current_app_foreground");
                    if (!this.mContentValues.containsKey(str4) && !zEqual && !zEqual2) {
                        return null;
                    }
                    MatrixCursor matrixCursor3 = new MatrixCursor(new String[]{str4});
                    try {
                        if (zEqual) {
                            objValueOf = Boolean.valueOf(ActivityLifecycleObserver.getIns().isApplicationActive());
                        } else if (zEqual2) {
                            if (!ActivityLifecycleObserver.getIns().isBackGround()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            objValueOf = Boolean.valueOf(z);
                        } else {
                            objValueOf = this.mContentValues.get(str4);
                        }
                        MatrixCursor.RowBuilder rowBuilderNewRow2 = matrixCursor3.newRow();
                        if (objValueOf instanceof Boolean) {
                            if (!((Boolean) objValueOf).booleanValue()) {
                                i2 = 0;
                            }
                            objValueOf = Integer.valueOf(i2);
                        }
                        if (C0HZA.LIZ) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MultiProcessShareProvider reallly get key = ");
                            sb2.append(str4);
                            sb2.append(" value = ");
                            sb2.append(objValueOf.toString());
                            C0HZA.LIZIZ("PushService", StringBuilderCache.release(sb2));
                        }
                        rowBuilderNewRow2.add(objValueOf);
                        return matrixCursor3;
                    } catch (Exception e2) {
                        e = e2;
                        matrixCursor = matrixCursor3;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
            CatcherTrace.reportThrowable(e, "c.s.a.pus9.set.PushMultiProcessSharedProvider", "com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__query$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            return matrixCursor;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Unsupported uri ");
        sb3.append(uri);
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public static Cursor com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(PushMultiProcessSharedProvider pushMultiProcessSharedProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, pushMultiProcessSharedProvider.getClass().getCanonicalName());
        return pushMultiProcessSharedProvider.com_ss_android_pushmanager_setting_PushMultiProcessSharedProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
