package com.bytedance.push.settings.storage;

import O.O;
import X.C0H7Y;
import X.C0HCH;
import X.C0HCI;
import X.C0HCJ;
import X.C0HCK;
import X.C0HTK;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.storage.MainProcessSettingsProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class MainProcessSettingsProvider extends ContentProvider {
    public static final String TYPE = "type";
    public static Uri sBaseUri;
    public static volatile boolean sInProviderProcess;
    public static UriMatcher sMatcher;
    public static String sShareAuthority;

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public int com_bytedance_push_settings_storage_MainProcessSettingsProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public int com_bytedance_push_settings_storage_MainProcessSettingsProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    public static boolean isInitWithFailure() {
        if (TextUtils.isEmpty(sShareAuthority) || sMatcher == null) {
            return true;
        }
        return false;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        sInProviderProcess = true;
        if (sMatcher != null) {
            return true;
        }
        try {
            init(getContext());
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.MainProcessSettingsProvider", "oc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean isInProviderProcess(Context context) {
        if (!sInProviderProcess && !C0H7Y.LIZIZ(context)) {
            return false;
        }
        return true;
    }

    public String com_bytedance_push_settings_storage_MainProcessSettingsProvider__getType$___twin___(Uri uri) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vnd.android.cursor.item/vnd.");
        sb.append(sShareAuthority);
        sb.append(".item");
        return StringBuilderCache.release(sb);
    }

    public static void init(Context context) {
        if (TextUtils.isEmpty(sShareAuthority)) {
            sShareAuthority = getProviderAuthority(context, MainProcessSettingsProvider.class.getName());
        }
        if (!TextUtils.isEmpty(sShareAuthority)) {
            UriMatcher uriMatcher = new UriMatcher(-1);
            sMatcher = uriMatcher;
            uriMatcher.addURI(sShareAuthority, "*/*/*/*", LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(sShareAuthority);
            sBaseUri = Uri.parse(StringBuilderCache.release(sb));
            return;
        }
        throw new IllegalStateException("Must Set MultiProcessSharedProvider Authority");
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (providerInfo != null) {
            sShareAuthority = providerInfo.authority;
        }
        super.attachInfo(context, providerInfo);
    }

    public static String com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(MainProcessSettingsProvider mainProcessSettingsProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, mainProcessSettingsProvider.getClass().getCanonicalName());
        return mainProcessSettingsProvider.com_bytedance_push_settings_storage_MainProcessSettingsProvider__getType$___twin___(uri);
    }

    public static synchronized Uri getContentUri(Context context, C0HCI c0hci) {
        if (sBaseUri == null) {
            try {
                init(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.MainProcessSettingsProvider", "getContentUri", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        if (c0hci == null) {
            return sBaseUri;
        }
        return c0hci.LIZIZ(sBaseUri);
    }

    public static String getProviderAuthority(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                for (ProviderInfo providerInfo : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 8).providers) {
                    if (str.equals(providerInfo.name)) {
                        return providerInfo.authority;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.MainProcessSettingsProvider", "getProviderAuthority", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        new StringBuilder();
        return O.C(context.getPackageName(), ".push.settings");
    }

    public Uri com_bytedance_push_settings_storage_MainProcessSettingsProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        SharedPreferences.Editor editorEdit;
        ArrayList arrayList;
        String str;
        if (isInitWithFailure()) {
            return null;
        }
        if (sMatcher.match(uri) == 65536) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                return null;
            }
            String str2 = pathSegments.get(0);
            try {
                C0HCH c0hchLIZ = C0HTK.LIZ.LIZ(getContext(), str2, "main", true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert on MainProcessSettingsProvider for ");
                sb.append(str2);
                sb.append(" storage class name is ");
                sb.append(c0hchLIZ.getClass().getName());
                StringBuilderCache.release(sb);
                editorEdit = c0hchLIZ.edit();
                arrayList = new ArrayList();
                for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                    Object value = entry.getValue();
                    String key = entry.getKey();
                    if (value == null) {
                        editorEdit.remove(key);
                    } else if (value instanceof String) {
                        if (!TextUtils.equals(c0hchLIZ.getString(key), (String) value)) {
                            editorEdit.putString(key, (String) value);
                            str = "string";
                            arrayList.add(createNotifyRunnable(getContext(), str2, key, str));
                        }
                    } else if (value instanceof Boolean) {
                        if (c0hchLIZ.getBoolean(key) != ((Boolean) value).booleanValue()) {
                            editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                            str = "boolean";
                            arrayList.add(createNotifyRunnable(getContext(), str2, key, str));
                        }
                    } else if (value instanceof Long) {
                        if (c0hchLIZ.getLong(key) != ((Long) value).longValue()) {
                            editorEdit.putLong(key, ((Long) value).longValue());
                            str = "long";
                            arrayList.add(createNotifyRunnable(getContext(), str2, key, str));
                        }
                    } else if (value instanceof Integer) {
                        if (c0hchLIZ.getInt(key) != ((Integer) value).intValue()) {
                            editorEdit.putInt(key, ((Integer) value).intValue());
                            str = "integer";
                            arrayList.add(createNotifyRunnable(getContext(), str2, key, str));
                        }
                    } else if (value instanceof Float) {
                        if (c0hchLIZ.getFloat(key) != ((Float) value).floatValue()) {
                            editorEdit.putFloat(key, ((Float) value).floatValue());
                            str = "float";
                            arrayList.add(createNotifyRunnable(getContext(), str2, key, str));
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Unsupported type ");
                        sb2.append(uri);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.MainProcessSettingsProvider", "com_bytedance_push_settings_storage_MainProcessSettingsProvider__insert$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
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
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Unsupported uri ");
        sb3.append(uri);
        throw new IllegalArgumentException(StringBuilderCache.release(sb3));
    }

    public static Uri com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(MainProcessSettingsProvider mainProcessSettingsProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, mainProcessSettingsProvider.getClass().getCanonicalName());
        return mainProcessSettingsProvider.com_bytedance_push_settings_storage_MainProcessSettingsProvider__insert$___twin___(uri, contentValues);
    }

    public Bundle com_bytedance_push_settings_storage_MainProcessSettingsProvider__call$___twin___(String str, String str2, Bundle bundle) {
        C0HCK c0hck = (C0HCK) ((ConcurrentHashMap) C0HCJ.LIZ).get(str);
        if (c0hck == null) {
            return null;
        }
        return c0hck.LIZ(getContext(), "main", bundle);
    }

    public static Runnable createNotifyRunnable(final Context context, final String str, final String str2, final String str3) {
        return new Runnable() { // from class: X.0HBt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Uri contentUri = MainProcessSettingsProvider.getContentUri(context, new C0HCI(str, str2, "val", str3));
                if (contentUri == null) {
                    return;
                }
                try {
                    context.getContentResolver().notifyChange(contentUri, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.MainProcessSettingsProvider$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }

    public static Bundle com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(MainProcessSettingsProvider mainProcessSettingsProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, mainProcessSettingsProvider.getClass().getCanonicalName());
        return mainProcessSettingsProvider.com_bytedance_push_settings_storage_MainProcessSettingsProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(MainProcessSettingsProvider mainProcessSettingsProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, mainProcessSettingsProvider.getClass().getCanonicalName());
        return mainProcessSettingsProvider.com_bytedance_push_settings_storage_MainProcessSettingsProvider__delete$___twin___(uri, str, strArr);
    }

    public static synchronized Uri getObserverUri(Context context, String str, String str2, String str3) {
        if (sBaseUri == null) {
            try {
                init(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pus.set1.sto1.MainProcessSettingsProvider", "getObserverUri", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            return new C0HCI(str, str2, "val", str3).LIZIZ(sBaseUri);
        }
        return sBaseUri;
    }

    public static int com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(MainProcessSettingsProvider mainProcessSettingsProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, mainProcessSettingsProvider.getClass().getCanonicalName());
        return mainProcessSettingsProvider.com_bytedance_push_settings_storage_MainProcessSettingsProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public Cursor com_bytedance_push_settings_storage_MainProcessSettingsProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C0HCI c0hciLIZ;
        Object string;
        if (isInitWithFailure() || sMatcher.match(uri) != 65536 || (c0hciLIZ = C0HCI.LIZ(uri)) == null || TextUtils.isEmpty(c0hciLIZ.LIZ) || TextUtils.isEmpty(c0hciLIZ.LIZIZ) || TextUtils.isEmpty(c0hciLIZ.LIZLLL)) {
            return null;
        }
        C0HCH c0hchLIZ = C0HTK.LIZ.LIZ(getContext(), c0hciLIZ.LIZ, "main", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("query on MainProcessSettingsProvider for ");
        sb.append(c0hciLIZ.LIZ);
        sb.append(" storage class name is ");
        sb.append(c0hchLIZ.getClass().getName());
        sb.append(" item.key:");
        sb.append(c0hciLIZ.LIZIZ);
        StringBuilderCache.release(sb);
        String str3 = c0hciLIZ.LIZLLL;
        str3.getClass();
        switch (str3.hashCode()) {
            case -891985903:
                if (str3.equals("string")) {
                    string = c0hchLIZ.getString(c0hciLIZ.LIZIZ, c0hciLIZ.LIZJ);
                    MatrixCursor matrixCursor = new MatrixCursor(new String[]{c0hciLIZ.LIZIZ});
                    matrixCursor.newRow().add(string);
                    return matrixCursor;
                }
                throw new IllegalArgumentException("unknown type");
            case 3327612:
                if (str3.equals("long")) {
                    string = Long.valueOf(c0hchLIZ.getLong(c0hciLIZ.LIZIZ, Long.parseLong(c0hciLIZ.LIZJ)));
                    MatrixCursor matrixCursor2 = new MatrixCursor(new String[]{c0hciLIZ.LIZIZ});
                    matrixCursor2.newRow().add(string);
                    return matrixCursor2;
                }
                throw new IllegalArgumentException("unknown type");
            case 64711720:
                if (str3.equals("boolean")) {
                    string = Integer.valueOf(c0hchLIZ.getBoolean(c0hciLIZ.LIZIZ, Boolean.parseBoolean(c0hciLIZ.LIZJ)) ? 1 : 0);
                    MatrixCursor matrixCursor22 = new MatrixCursor(new String[]{c0hciLIZ.LIZIZ});
                    matrixCursor22.newRow().add(string);
                    return matrixCursor22;
                }
                throw new IllegalArgumentException("unknown type");
            case 97526364:
                if (str3.equals("float")) {
                    string = Float.valueOf(c0hchLIZ.getFloat(c0hciLIZ.LIZIZ, Float.parseFloat(c0hciLIZ.LIZJ)));
                    MatrixCursor matrixCursor222 = new MatrixCursor(new String[]{c0hciLIZ.LIZIZ});
                    matrixCursor222.newRow().add(string);
                    return matrixCursor222;
                }
                throw new IllegalArgumentException("unknown type");
            case 1958052158:
                if (str3.equals("integer")) {
                    string = Integer.valueOf(c0hchLIZ.getInt(c0hciLIZ.LIZIZ, Integer.parseInt(c0hciLIZ.LIZJ)));
                    MatrixCursor matrixCursor2222 = new MatrixCursor(new String[]{c0hciLIZ.LIZIZ});
                    matrixCursor2222.newRow().add(string);
                    return matrixCursor2222;
                }
                throw new IllegalArgumentException("unknown type");
            default:
                throw new IllegalArgumentException("unknown type");
        }
    }

    public static Cursor com_bytedance_push_settings_storage_MainProcessSettingsProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(MainProcessSettingsProvider mainProcessSettingsProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, mainProcessSettingsProvider.getClass().getCanonicalName());
        return mainProcessSettingsProvider.com_bytedance_push_settings_storage_MainProcessSettingsProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
