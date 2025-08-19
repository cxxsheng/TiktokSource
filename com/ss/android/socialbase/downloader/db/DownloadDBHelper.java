package com.ss.android.socialbase.downloader.db;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;

/* loaded from: classes3.dex */
public class DownloadDBHelper extends SQLiteOpenHelper {
    public static volatile DownloadDBHelper instance;
    public final String TAG;
    public boolean mIgnoreDuplicateColumn;
    public boolean tempDirSetted;

    public static DownloadDBHelper getInstance() {
        return getInstance("downloader.db");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() throws SQLException {
        Context appContext = DownloadComponentManager.getAppContext();
        if (!this.tempDirSetted && appContext != null) {
            try {
                File file = new File("/data/data/" + appContext.getPackageName() + "/database/main/");
                if (!file.exists()) {
                    file.mkdir();
                }
                super.getReadableDatabase().execSQL("PRAGMA temp_store_directory = tempDir");
                this.tempDirSetted = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.DownloadDBHelper", "getReadableDatabase", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                Logger.globalError("DownloadDBHelper", "getReadableDatabase", "Error:" + e);
            }
            return super.getReadableDatabase();
        }
        return super.getReadableDatabase();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        super.onConfigure(sQLiteDatabase);
        if (Build.VERSION.SDK_INT == 28) {
            sQLiteDatabase.disableWriteAheadLogging();
        }
    }

    public DownloadDBHelper(String str) {
        super(DownloadComponentManager.getAppContext(), str, (SQLiteDatabase.CursorFactory) null, 20);
        this.TAG = "DownloadDBHelper";
        this.tempDirSetted = false;
    }

    public static DownloadDBHelper getInstance(String str) {
        if (instance == null) {
            synchronized (DownloadDBHelper.class) {
                if (instance == null) {
                    instance = new DownloadDBHelper(str);
                }
            }
        }
        return instance;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (Logger.debug()) {
            Logger.globalDebug("DownloadDBHelper", "onCreate", "Run");
        }
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS downloader( _id INTEGER PRIMARY KEY, url TEXT, savePath TEXT, tempPath TEXT, name TEXT, chunkCount INTEGER, status INTEGER, curBytes INTEGER, totalBytes INTEGER, eTag TEXT, onlyWifi INTEGER, force INTEGER, retryCount INTEGER, extra TEXT, mimeType TEXT, title TEXT, notificationEnable INTEGER, notificationVisibility INTEGER, isFirstDownload INTEGER, isFirstSuccess INTEGER, needHttpsToHttpRetry INTEGER, downloadTime INTEGER, packageName TEXT, md5 TEXT, retryDelay INTEGER, curRetryTime INTEGER, retryDelayStatus INTEGER, defaultHttpServiceBackUp INTEGER, chunkRunnableReuse INTEGER, retryDelayTimeArray TEXT, chunkDowngradeRetry INTEGER, backUpUrlsStr TEXT, backUpUrlRetryCount INTEGER, realDownloadTime INTEGER, retryScheduleMinutes INTEGER, independentProcess INTEGER, auxiliaryJsonobjectString TEXT, iconUrl TEXT, appVersionCode INTEGER, taskId TEXT, downloadStartTimeStamp INTEGER, downloadFinishTimeStamp INTEGER, installedTimeStamp INTEGER, hasDoInstallation INTEGER, cacheLifeTimeMax INTEGER, pcdnUrlsStr TEXT, cdnUrlsStr TEXT, backCurBytes INTEGER, realBackDownloadTime INTEGER, monitorScene TEXT)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS segments( _id INTEGER PRIMARY KEY,info TEXT )");
        if (Logger.debug()) {
            Logger.globalDebug("DownloadDBHelper", "onCreate", "Run End");
        }
    }

    private void dropAndCreateDBTable(SQLiteDatabase sQLiteDatabase) throws SQLException {
        if (Logger.debug()) {
            Logger.globalError("DownloadDBHelper", "dropAndCreateDBTable", "Run");
        }
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS downloader");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS segments");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDBHelper", "dropAndCreateDBTable", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.globalError("DownloadDBHelper", "dropAndCreateDBTable", "Error: " + th);
        }
        onCreate(sQLiteDatabase);
        if (Logger.debug()) {
            Logger.globalError("DownloadDBHelper", "dropAndCreateDBTable", "Run End");
        }
    }

    private void addItem(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
        try {
            sQLiteDatabase.execSQL("ALTER TABLE downloader ADD " + str);
        } catch (SQLException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.db.DownloadDBHelper", "ait", "android/database/SQLException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            Logger.globalError("DownloadDBHelper", "addItem", "Error:" + e);
            if (this.mIgnoreDuplicateColumn) {
                String message = e.getMessage();
                if (!TextUtils.isEmpty(message) && message.contains("duplicate column")) {
                    Logger.globalError("DownloadDBHelper", "addItem", "duplicate column");
                    return;
                }
                throw e;
            }
            throw e;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OldVersion: ");
            sb.append(i);
            sb.append(" newVersion: ");
            sb.append(i2);
            Logger.globalDebug("DownloadDBHelper", "onDowngrade", StringBuilderCache.release(sb));
        }
        if (DownloadSetting.obtainGlobal().optInt("support_sqlite_downgrade") > 0) {
            dropAndCreateDBTable(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (Logger.debug()) {
            Logger.globalDebug("DownloadDBHelper", "onUpgrade", "Run OldVersion: " + i + " newVersion: " + i2);
        }
        try {
            onUpgradeImpl(sQLiteDatabase, i, i2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.db.DownloadDBHelper", "oupg", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.globalError("DownloadDBHelper", "onUpgrade", "Error:" + th);
            if (DownloadSetting.obtainGlobal().optInt("sqlite_upgrade_fail_drop_table") > 0) {
                dropAndCreateDBTable(sQLiteDatabase);
            } else {
                throw th;
            }
        }
        if (Logger.debug()) {
            Logger.globalDebug("DownloadDBHelper", "onUpgrade", "Run End");
        }
    }

    private void onUpgradeImpl(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        boolean z;
        if (DownloadSetting.obtainGlobal().optInt("sqlite_upgrade_ignore_duplicate_column") > 0) {
            z = true;
        } else {
            z = false;
        }
        this.mIgnoreDuplicateColumn = z;
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OldVersion: ");
            sb.append(i);
            sb.append(" newVersion: ");
            sb.append(i2);
            sb.append(" ignoreDuplicateColumn:");
            sb.append(this.mIgnoreDuplicateColumn);
            Logger.globalDebug("DownloadDBHelper", "onUpgradeImpl", StringBuilderCache.release(sb));
        }
        switch (i) {
            case 1:
                addItem(sQLiteDatabase, "mimeType TEXT");
                addItem(sQLiteDatabase, "title TEXT");
                addItem(sQLiteDatabase, "notificationEnable INTEGER");
                addItem(sQLiteDatabase, "notificationVisibility INTEGER");
            case 2:
                addItem(sQLiteDatabase, "isFirstDownload INTEGER");
            case 3:
                addItem(sQLiteDatabase, "isFirstSuccess INTEGER");
            case 4:
                addItem(sQLiteDatabase, "needHttpsToHttpRetry INTEGER");
                addItem(sQLiteDatabase, "downloadTime INTEGER");
            case 5:
                addItem(sQLiteDatabase, "packageName TEXT");
                addItem(sQLiteDatabase, "md5 TEXT");
            case 6:
                addItem(sQLiteDatabase, "retryDelay INTEGER");
                addItem(sQLiteDatabase, "curRetryTime INTEGER");
                addItem(sQLiteDatabase, "retryDelayStatus INTEGER");
                addItem(sQLiteDatabase, "defaultHttpServiceBackUp INTEGER");
            case 7:
            case 8:
                addItem(sQLiteDatabase, "chunkRunnableReuse INTEGER");
            case 9:
                addItem(sQLiteDatabase, "retryDelayTimeArray TEXT");
            case 10:
                addItem(sQLiteDatabase, "chunkDowngradeRetry INTEGER");
                addItem(sQLiteDatabase, "backUpUrlsStr TEXT");
                addItem(sQLiteDatabase, "backUpUrlRetryCount INTEGER");
                addItem(sQLiteDatabase, "realDownloadTime INTEGER");
                addItem(sQLiteDatabase, "retryScheduleMinutes INTEGER");
                addItem(sQLiteDatabase, "independentProcess INTEGER");
            case 11:
                addItem(sQLiteDatabase, "auxiliaryJsonobjectString TEXT");
            case 12:
                addItem(sQLiteDatabase, "iconUrl TEXT");
                addItem(sQLiteDatabase, "appVersionCode INTEGER");
            case 13:
                sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS segments( _id INTEGER PRIMARY KEY,info TEXT )");
            case 14:
                addItem(sQLiteDatabase, "taskId TEXT");
            case 15:
                addItem(sQLiteDatabase, "downloadStartTimeStamp INTEGER");
                addItem(sQLiteDatabase, "downloadFinishTimeStamp INTEGER");
                addItem(sQLiteDatabase, "installedTimeStamp INTEGER");
                addItem(sQLiteDatabase, "hasDoInstallation INTEGER");
            case 16:
                addItem(sQLiteDatabase, "cacheLifeTimeMax INTEGER");
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                addItem(sQLiteDatabase, "pcdnUrlsStr TEXT");
                addItem(sQLiteDatabase, "cdnUrlsStr TEXT");
            case 18:
                addItem(sQLiteDatabase, "backCurBytes INTEGER");
                addItem(sQLiteDatabase, "realBackDownloadTime INTEGER");
            case 19:
                addItem(sQLiteDatabase, "monitorScene TEXT");
                break;
        }
    }
}
