package com.bytedance.apm.battery.dao;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.apm.ApmContext;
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
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class MonitorContentProvider extends ContentProvider {
    public static String AUTHORITY;
    public final Map<String, SQLiteOpenHelper> mDBHelpers = new HashMap();

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        return com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(this, str, str2, bundle);
    }

    public String com_bytedance_apm_battery_dao_MonitorContentProvider__getType$___twin___(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    private Bundle getPID() {
        Bundle bundle = new Bundle();
        bundle.putInt("Pid", Process.myPid());
        return bundle;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContext().getPackageName());
        sb.append(".apm");
        AUTHORITY = StringBuilderCache.release(sb);
        return false;
    }

    private synchronized Pair<SharedPreferences, String> parseMethod(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String str = null;
        if (pathSegments == null || pathSegments.size() < 2 || !"sp".equals(pathSegments.get(0))) {
            return null;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(getContext(), pathSegments.get(1), 0);
        if (pathSegments.size() > 2) {
            str = pathSegments.get(2);
        }
        return new Pair<>(sharedPreferences, str);
    }

    private synchronized Pair<SQLiteDatabase, String> parseUri(Uri uri) {
        try {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments != null && pathSegments.size() >= 2) {
                final String str = pathSegments.get(0);
                String str2 = pathSegments.get(1);
                if (str == null) {
                    return null;
                }
                SQLiteOpenHelper sQLiteOpenHelper = this.mDBHelpers.get(str);
                if (sQLiteOpenHelper == null) {
                    if (!str.contains("apm_monitor_t1.db")) {
                        return null;
                    }
                    final Context context = getContext();
                    sQLiteOpenHelper = new SQLiteOpenHelper(context, str) { // from class: X.0H98
                        @Override // android.database.sqlite.SQLiteOpenHelper
                        public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
                            try {
                                sQLiteDatabase.execSQL("CREATE TABLE t_battery ( _id INTEGER PRIMARY KEY AUTOINCREMENT, version_id Integer, front Integer, timestamp Integer, type TEXT, status Integer, scene TEXT, accumulation Integer, source TEXT, delete_flag Integer DEFAULT 0, process TEXT, main_process Integer, sid TEXT, extra1 TEXT, extra2 TEXT, extra3 TEXT, extra4 TEXT  )");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.bat13.da.dbh", "oc", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }

                        @Override // android.database.sqlite.SQLiteOpenHelper
                        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
                            if (ApmContext.isDebugMode()) {
                                C1284320jPv.LIZ("DBHelper", "Updating table from " + i + " to " + i2);
                            }
                            if (i < 2) {
                                try {
                                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS local_monitor_log");
                                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS t_apiall");
                                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS local_monitor_version");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.apm.bat13.da.dbh", "oupg", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    };
                    this.mDBHelpers.put(str, sQLiteOpenHelper);
                }
                return new Pair<>(sQLiteOpenHelper.getWritableDatabase(), str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.da.MonitorContentProvider", "pauri", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    private Bundle containsSP(SharedPreferences sharedPreferences, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("contains", sharedPreferences.contains(str));
        return bundle;
    }

    public static String com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(MonitorContentProvider monitorContentProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, monitorContentProvider.getClass().getCanonicalName());
        return monitorContentProvider.com_bytedance_apm_battery_dao_MonitorContentProvider__getType$___twin___(uri);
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
            Object obj = spPair.mValue;
            if (obj == null) {
                editorEdit.remove(spPair.mKey);
            } else {
                edit(editorEdit, spPair.mKey, obj);
            }
        }
        editorEdit.apply();
    }

    public Uri com_bytedance_apm_battery_dao_MonitorContentProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabase;
        Pair<SQLiteDatabase, String> uri2 = parseUri(uri);
        if (uri2 == null || (sQLiteDatabase = (SQLiteDatabase) uri2.first) == null) {
            return null;
        }
        try {
            long jInsert = sQLiteDatabase.insert((String) uri2.second, null, contentValues);
            if (jInsert >= 0) {
                return ContentUris.withAppendedId(uri, jInsert);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.da.MonitorContentProvider", "com_bytedance_apm_battery_dao_MonitorContentProvider__insert$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }

    public static Uri com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(MonitorContentProvider monitorContentProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, monitorContentProvider.getClass().getCanonicalName());
        return monitorContentProvider.com_bytedance_apm_battery_dao_MonitorContentProvider__insert$___twin___(uri, contentValues);
    }

    public static void execSQLForResolver(Context context, Uri uri, String str) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, null, str, null, "execSQL");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.da.MonitorContentProvider", "execSQLForResolver", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public int com_bytedance_apm_battery_dao_MonitorContentProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabase;
        Pair<SQLiteDatabase, String> uri2 = parseUri(uri);
        if (uri2 == null || (sQLiteDatabase = (SQLiteDatabase) uri2.first) == null) {
            return -1;
        }
        try {
            return sQLiteDatabase.delete((String) uri2.second, str, strArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.da.MonitorContentProvider", "com_bytedance_apm_battery_dao_MonitorContentProvider__delete$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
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
            obj = ListUtils.toArray((Set) obj);
        }
        arrayList.add(new SpPair(str, obj));
        bundle.putParcelableArrayList("sp", arrayList);
        return bundle;
    }

    public Bundle com_bytedance_apm_battery_dao_MonitorContentProvider__call$___twin___(String str, String str2, Bundle bundle) {
        SpPair spPair;
        if (bundle != null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        if ("getPid".equals(str)) {
            return getPID();
        }
        Uri.parse(str);
        Pair<SharedPreferences, String> method = parseMethod(Uri.parse(str));
        Object obj = null;
        if (method == null) {
            return null;
        }
        if ("query".equals(str2)) {
            if (bundle != null && (spPair = (SpPair) bundle.getParcelable("sp")) != null) {
                obj = spPair.mValue;
            }
            return querySP((SharedPreferences) method.first, (String) method.second, obj);
        }
        if ("contains".equals(str2)) {
            return containsSP((SharedPreferences) method.first, (String) method.second);
        }
        if ("edit".equals(str2) && bundle != null) {
            editSP((SharedPreferences) method.first, bundle);
        }
        return null;
    }

    public static Bundle com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_call(MonitorContentProvider monitorContentProvider, String str, String str2, Bundle bundle) {
        ExploreServiceImpl.LJIIJ().onProviderCall("call", null, monitorContentProvider.getClass().getCanonicalName());
        return monitorContentProvider.com_bytedance_apm_battery_dao_MonitorContentProvider__call$___twin___(str, str2, bundle);
    }

    public static int com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(MonitorContentProvider monitorContentProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, monitorContentProvider.getClass().getCanonicalName());
        return monitorContentProvider.com_bytedance_apm_battery_dao_MonitorContentProvider__delete$___twin___(uri, str, strArr);
    }

    public static Cursor rawQueryForResolver(Context context, Uri uri, String str, String[] strArr) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, null, str, strArr, "rawQuery");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.bat13.da.MonitorContentProvider", "rawQueryForResolver", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public int com_bytedance_apm_battery_dao_MonitorContentProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabase;
        Pair<SQLiteDatabase, String> uri2 = parseUri(uri);
        if (uri2 == null || (sQLiteDatabase = (SQLiteDatabase) uri2.first) == null) {
            return -1;
        }
        try {
            return sQLiteDatabase.update((String) uri2.second, contentValues, str, strArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.bat13.da.MonitorContentProvider", "com_bytedance_apm_battery_dao_MonitorContentProvider__update$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            return -1;
        }
    }

    public static int com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(MonitorContentProvider monitorContentProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, monitorContentProvider.getClass().getCanonicalName());
        return monitorContentProvider.com_bytedance_apm_battery_dao_MonitorContentProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_bytedance_apm_battery_dao_MonitorContentProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws SQLException {
        SQLiteDatabase sQLiteDatabase;
        Pair<SQLiteDatabase, String> uri2 = parseUri(uri);
        if (uri2 == null || (sQLiteDatabase = (SQLiteDatabase) uri2.first) == null) {
            return null;
        }
        if (TextUtils.equals(str2, "rawQuery")) {
            return sQLiteDatabase.rawQuery(str, strArr2);
        }
        if (TextUtils.equals(str2, "execSQL")) {
            for (String str3 : str.split(";")) {
                if (!TextUtils.isEmpty(str3)) {
                    sQLiteDatabase.execSQL(str3);
                }
            }
            return null;
        }
        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
        sQLiteQueryBuilder.setTables((String) uri2.second);
        return sQLiteQueryBuilder.query(sQLiteDatabase, strArr, str, strArr2, null, null, str2);
    }

    public static Cursor com_bytedance_apm_battery_dao_MonitorContentProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(MonitorContentProvider monitorContentProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, monitorContentProvider.getClass().getCanonicalName());
        return monitorContentProvider.com_bytedance_apm_battery_dao_MonitorContentProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
