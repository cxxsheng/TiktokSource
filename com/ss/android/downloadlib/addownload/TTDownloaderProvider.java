package com.ss.android.downloadlib.addownload;

import android.content.ContentProvider;
import android.content.ContentUris;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import com.bytedance.android.ug.expore.ExploreServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes35.dex */
public class TTDownloaderProvider extends ContentProvider {
    public TTDownloaderClickIdDBHelper dbHelper;
    public boolean isInit;

    public String com_ss_android_downloadlib_addownload_TTDownloaderProvider__getType$___twin___(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(this, uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(this, uri);
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(this, uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(this, uri, strArr, str, strArr2, str2);
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(this, uri, contentValues, str, strArr);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        if (this.dbHelper == null && !this.isInit) {
            DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.TTDownloaderProvider.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    TTDownloaderProvider.this.dbHelper = new TTDownloaderClickIdDBHelper(TTDownloaderProvider.this.getContext());
                    TTDownloaderProvider.this.isInit = true;
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            return true;
        }
        return true;
    }

    public static String com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_getType(TTDownloaderProvider tTDownloaderProvider, Uri uri) {
        ExploreServiceImpl.LJIIJ().onProviderCall("getType", uri, tTDownloaderProvider.getClass().getCanonicalName());
        return tTDownloaderProvider.com_ss_android_downloadlib_addownload_TTDownloaderProvider__getType$___twin___(uri);
    }

    public Uri com_ss_android_downloadlib_addownload_TTDownloaderProvider__insert$___twin___(Uri uri, ContentValues contentValues) {
        TTDownloaderClickIdDBHelper tTDownloaderClickIdDBHelper = this.dbHelper;
        if (tTDownloaderClickIdDBHelper != null) {
            try {
                return ContentUris.withAppendedId(uri, tTDownloaderClickIdDBHelper.getWritableDatabase().insert("ttdownloaderClickId", null, contentValues));
            } catch (SQLiteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.TTDownloaderProvider", "com_ss_android_downloadlib_addownload_TTDownloaderProvider__insert$___twin___", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(false, e, "insert database error");
            }
        }
        return null;
    }

    public static Uri com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_insert(TTDownloaderProvider tTDownloaderProvider, Uri uri, ContentValues contentValues) {
        ExploreServiceImpl.LJIIJ().onProviderCall("insert", uri, tTDownloaderProvider.getClass().getCanonicalName());
        return tTDownloaderProvider.com_ss_android_downloadlib_addownload_TTDownloaderProvider__insert$___twin___(uri, contentValues);
    }

    public int com_ss_android_downloadlib_addownload_TTDownloaderProvider__delete$___twin___(Uri uri, String str, String[] strArr) {
        TTDownloaderClickIdDBHelper tTDownloaderClickIdDBHelper = this.dbHelper;
        if (tTDownloaderClickIdDBHelper != null) {
            return tTDownloaderClickIdDBHelper.getWritableDatabase().delete("ttdownloaderClickId", str, strArr);
        }
        return Integer.MIN_VALUE;
    }

    public static int com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_delete(TTDownloaderProvider tTDownloaderProvider, Uri uri, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("delete", uri, tTDownloaderProvider.getClass().getCanonicalName());
        return tTDownloaderProvider.com_ss_android_downloadlib_addownload_TTDownloaderProvider__delete$___twin___(uri, str, strArr);
    }

    public int com_ss_android_downloadlib_addownload_TTDownloaderProvider__update$___twin___(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        TTDownloaderClickIdDBHelper tTDownloaderClickIdDBHelper = this.dbHelper;
        if (tTDownloaderClickIdDBHelper != null) {
            return tTDownloaderClickIdDBHelper.getWritableDatabase().update("ttdownloaderClickId", contentValues, str, strArr);
        }
        return Integer.MIN_VALUE;
    }

    public static int com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_update(TTDownloaderProvider tTDownloaderProvider, Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ExploreServiceImpl.LJIIJ().onProviderCall("update", uri, tTDownloaderProvider.getClass().getCanonicalName());
        return tTDownloaderProvider.com_ss_android_downloadlib_addownload_TTDownloaderProvider__update$___twin___(uri, contentValues, str, strArr);
    }

    public Cursor com_ss_android_downloadlib_addownload_TTDownloaderProvider__query$___twin___(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        TTDownloaderClickIdDBHelper tTDownloaderClickIdDBHelper = this.dbHelper;
        if (tTDownloaderClickIdDBHelper != null) {
            try {
                return tTDownloaderClickIdDBHelper.getWritableDatabase().query("ttdownloaderClickId", strArr, str, strArr2, null, null, str2, null);
            } catch (SQLiteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.TTDownloaderProvider", "com_ss_android_downloadlib_addownload_TTDownloaderProvider__query$___twin___", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(false, e, "query database error");
                return null;
            }
        }
        return null;
    }

    public static Cursor com_ss_android_downloadlib_addownload_TTDownloaderProvider_com_bytedance_alliance_lancet_FakeDauFixHelperLancet_query(TTDownloaderProvider tTDownloaderProvider, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        ExploreServiceImpl.LJIIJ().onProviderCall("query", uri, tTDownloaderProvider.getClass().getCanonicalName());
        return tTDownloaderProvider.com_ss_android_downloadlib_addownload_TTDownloaderProvider__query$___twin___(uri, strArr, str, strArr2, str2);
    }
}
