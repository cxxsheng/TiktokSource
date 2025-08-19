package com.bytedance.common.wschannel;

import android.content.ContentProvider;
import android.content.ContentResolver;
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
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.wschannel.utils.Utils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class WsChannelMultiProcessSharedProvider extends ContentProvider {
    public static final String TYPE = "type";
    public static Uri sBaseUri;
    public static MultiProcessShared sInstance;
    public static boolean sIsRegisterInMainProcess;
    public static volatile boolean sLoadValuesInit;
    public static UriMatcher sMatcher;
    public static String sShareAuthority;
    public SharedPreferences mSharedPreferences;
    public Map<String, Object> mContentValues = new ConcurrentHashMap();
    public final Object sLoadValuesInitLock = new Object();

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static class Editor {
        public Context mContext;
        public ContentValues mValues;

        public static int com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider$Editor_125102810_android_content_ContentResolver_delete(ContentResolver contentResolver, Uri uri, String str, String[] strArr) {
            if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
                return contentResolver.delete(uri, str, strArr);
            }
            Object[] objArr = {uri, str, strArr};
            if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
                return contentResolver.delete(uri, str, strArr);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
            extraInfo.setHashTokenValue(125102810);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
            return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : contentResolver.delete(uri, str, strArr);
        }

        public synchronized void commit() {
            apply();
        }

        public synchronized void apply() {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(this.mContext.getContentResolver(), WsChannelMultiProcessSharedProvider.getContentUri(this.mContext, "key", "type"), this.mValues);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider$Editor", "app1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        public void clear() {
            try {
                com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider$Editor_125102810_android_content_ContentResolver_delete(this.mContext.getContentResolver(), WsChannelMultiProcessSharedProvider.getContentUri(this.mContext, "key", "type"), null, null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider$Editor", "cle", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }

        public void remove(String str) {
            this.mValues.putNull(str);
        }

        public Editor(Context context) {
            this.mValues = new ContentValues();
            this.mContext = context.getApplicationContext();
        }

        public Editor putString(String str, String str2) {
            this.mValues.put(str, str2);
            return this;
        }

        public Editor putBoolean(String str, boolean z) {
            this.mValues.put(str, Boolean.valueOf(z));
            return this;
        }

        public Editor putFloat(String str, float f) {
            this.mValues.put(str, Float.valueOf(f));
            return this;
        }

        public Editor putInt(String str, int i) {
            this.mValues.put(str, Integer.valueOf(i));
            return this;
        }

        public Editor putLong(String str, long j) {
            this.mValues.put(str, Long.valueOf(j));
            return this;
        }
    }

    public static class MultiProcessShared {
        public Context mContext;
        public boolean mIsMainProcess;
        public SharedPreferences mSharedPreferences;

        public Editor edit() {
            return new Editor(this.mContext);
        }

        public MultiProcessShared(Context context) {
            boolean z;
            if (Utils.isMainProcess(context) && WsChannelMultiProcessSharedProvider.sIsRegisterInMainProcess) {
                z = true;
            } else {
                z = false;
            }
            this.mIsMainProcess = z;
            Context applicationContext = context.getApplicationContext();
            this.mContext = applicationContext;
            this.mSharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext.getApplicationContext(), "wschannel_multi_process_config", 4);
            Logger.debug();
        }

        public boolean getBoolean(String str, boolean z) {
            try {
                if (this.mIsMainProcess) {
                    return this.mSharedPreferences.getBoolean(str, z);
                }
                return WsChannelMultiProcessSharedProvider.getBooleanValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.mContext.getContentResolver(), WsChannelMultiProcessSharedProvider.getContentUri(this.mContext, str, "boolean"), null, null, null, null), z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider$MultiProcessShared", "gboo", "java/lang/Throwable", ProfileManager.VERSION);
                return z;
            }
        }

        public float getFloat(String str, float f) {
            try {
                if (this.mIsMainProcess) {
                    return this.mSharedPreferences.getFloat(str, f);
                }
                return WsChannelMultiProcessSharedProvider.getFloatValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.mContext.getContentResolver(), WsChannelMultiProcessSharedProvider.getContentUri(this.mContext, str, "float"), null, null, null, null), f);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider$MultiProcessShared", "gfl", "java/lang/Throwable", ProfileManager.VERSION);
                return f;
            }
        }

        public int getInt(String str, int i) {
            try {
                if (this.mIsMainProcess) {
                    return this.mSharedPreferences.getInt(str, i);
                }
                return WsChannelMultiProcessSharedProvider.getIntValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.mContext.getContentResolver(), WsChannelMultiProcessSharedProvider.getContentUri(this.mContext, str, "integer"), null, null, null, null), i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider$MultiProcessShared", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
                return i;
            }
        }

        public long getLong(String str, long j) {
            try {
                if (this.mIsMainProcess) {
                    return this.mSharedPreferences.getLong(str, j);
                }
                return WsChannelMultiProcessSharedProvider.getLongValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.mContext.getContentResolver(), WsChannelMultiProcessSharedProvider.getContentUri(this.mContext, str, "long"), null, null, null, null), j);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider$MultiProcessShared", "glon", "java/lang/Throwable", ProfileManager.VERSION);
                return j;
            }
        }

        public String getString(String str, String str2) {
            try {
                if (this.mIsMainProcess) {
                    return this.mSharedPreferences.getString(str, str2);
                }
                return WsChannelMultiProcessSharedProvider.getStringValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.mContext.getContentResolver(), WsChannelMultiProcessSharedProvider.getContentUri(this.mContext, str, "string"), null, null, null, null), str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider$MultiProcessShared", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
                return str2;
            }
        }
    }

    private synchronized SharedPreferences getMultiProcessSharedPreferences() {
        SharedPreferences sharedPreferences = this.mSharedPreferences;
        if (sharedPreferences == null) {
            SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(getContext().getApplicationContext(), "wschannel_multi_process_config", 4);
            this.mSharedPreferences = sharedPreferences2;
            return sharedPreferences2;
        }
        return sharedPreferences;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (Utils.isMainProcess(getContext())) {
            sIsRegisterInMainProcess = true;
        }
        WsChannelSdk2.monitorLifeCycle(getContext());
        if (sMatcher != null) {
            return true;
        }
        try {
            Logger.debug();
            init(getContext());
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "oc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    private void loadValues() {
        if (!sLoadValuesInit) {
            synchronized (this.sLoadValuesInitLock) {
                if (!sLoadValuesInit) {
                    SharedPreferences multiProcessSharedPreferences = getMultiProcessSharedPreferences();
                    if (multiProcessSharedPreferences == null) {
                        sLoadValuesInit = true;
                        return;
                    }
                    for (Map.Entry<String, ?> entry : multiProcessSharedPreferences.getAll().entrySet()) {
                        this.mContentValues.put(entry.getKey(), entry.getValue());
                    }
                    sLoadValuesInit = true;
                }
            }
        }
    }

    public static Editor edit(Context context) {
        return new Editor(context);
    }

    public void notifyContentChanged(Uri uri) {
        getContext().getContentResolver().notifyChange(uri, null);
    }

    public static synchronized MultiProcessShared getMultiprocessShared(Context context) {
        if (sInstance == null) {
            sInstance = new MultiProcessShared(context);
        }
        return sInstance;
    }

    public String com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__getType$___twin___(Uri uri) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vnd.android.cursor.item/vnd.");
        sb.append(sShareAuthority);
        sb.append(".item");
        return StringBuilderCache.release(sb);
    }

    public static void init(Context context) {
        if (TextUtils.isEmpty(sShareAuthority)) {
            sShareAuthority = getProviderAuthority(context, WsChannelMultiProcessSharedProvider.class.getName());
        }
        if (!TextUtils.isEmpty(sShareAuthority)) {
            Logger.debug();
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
        return new Runnable() { // from class: com.bytedance.common.wschannel.WsChannelMultiProcessSharedProvider.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                WsChannelMultiProcessSharedProvider wsChannelMultiProcessSharedProvider = WsChannelMultiProcessSharedProvider.this;
                wsChannelMultiProcessSharedProvider.notifyContentChanged(WsChannelMultiProcessSharedProvider.getContentUri(wsChannelMultiProcessSharedProvider.getContext(), str, str2));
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

    public static String com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(WsChannelMultiProcessSharedProvider wsChannelMultiProcessSharedProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, wsChannelMultiProcessSharedProvider.getClass().getCanonicalName());
        return wsChannelMultiProcessSharedProvider.com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__getType$___twin___(uri);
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
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "gboova", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return z;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "gboova", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "gflva", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return f;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "gflva", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "gint3va", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return i;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "gint3va", "java/lang/Exception", ProfileManager.VERSION);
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
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "glonva", "java/lang/Throwable", ProfileManager.VERSION);
                    cursor.close();
                    return j;
                } catch (Throwable th2) {
                    try {
                        cursor.close();
                        throw th2;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "glonva", "java/lang/Exception", ProfileManager.VERSION);
                        throw th2;
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "glonva", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "getProviderAuthority", "java/lang/Exception", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "gstrva", "java/lang/Throwable", ProfileManager.VERSION);
                cursor.close();
                return str;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "gstrva", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public Uri com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        ArrayList arrayList;
        SharedPreferences.Editor editorEdit;
        Runnable runnableCreateNotifyRunnable;
        String string;
        if (sMatcher.match(uri) == 65536) {
            try {
                loadValues();
                arrayList = new ArrayList();
                editorEdit = null;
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
                    if (Logger.debug()) {
                        if (("MultiProcessShareProvider reallly insert key = " + key + " value = " + value) != null) {
                            string = value.toString();
                        } else {
                            string = "null";
                        }
                        Logger.v("PushService", string);
                    }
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__insert$___twin___", "java/lang/Exception", ProfileManager.VERSION);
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

    public static Uri com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(WsChannelMultiProcessSharedProvider wsChannelMultiProcessSharedProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, wsChannelMultiProcessSharedProvider.getClass().getCanonicalName());
        return wsChannelMultiProcessSharedProvider.com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__insert$___twin___(uri, contentValues);
    }

    public static final synchronized Uri getContentUri(Context context, String str, String str2) {
        if (sBaseUri == null) {
            try {
                Logger.debug();
                init(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "getContentUri", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return sBaseUri.buildUpon().appendPath(str).appendPath(str2).build();
    }

    public int com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        if (sMatcher.match(uri) == 65536) {
            try {
                getMultiProcessSharedPreferences().edit().clear().commit();
                this.mContentValues.clear();
                notifyContentChanged(getContentUri(getContext(), "key", "type"));
                return 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__delete$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                return 0;
            }
        }
        throw new IllegalArgumentException("Unsupported uri " + uri);
    }

    public int com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    public static int com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(WsChannelMultiProcessSharedProvider wsChannelMultiProcessSharedProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, wsChannelMultiProcessSharedProvider.getClass().getCanonicalName());
        return wsChannelMultiProcessSharedProvider.com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__delete$___twin___(uri, str, strArr);
    }

    public static int com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(WsChannelMultiProcessSharedProvider wsChannelMultiProcessSharedProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, wsChannelMultiProcessSharedProvider.getClass().getCanonicalName());
        return wsChannelMultiProcessSharedProvider.com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00d8: MOVE (r5 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:84279512), block:B:45:0x00d8 */
    public Cursor com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i;
        Cursor cursor;
        int i2;
        if (sMatcher.match(uri) == 65536) {
            Cursor cursor2 = null;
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
                loadValues();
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
                CatcherTrace.reportThrowable(e, "c.b.com.wsc4.WsChannelMultiProcessSharedProvider", "com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__query$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                return cursor2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported uri ");
        sb.append(uri);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static Cursor com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(WsChannelMultiProcessSharedProvider wsChannelMultiProcessSharedProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, wsChannelMultiProcessSharedProvider.getClass().getCanonicalName());
        return wsChannelMultiProcessSharedProvider.com_bytedance_common_wschannel_WsChannelMultiProcessSharedProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
