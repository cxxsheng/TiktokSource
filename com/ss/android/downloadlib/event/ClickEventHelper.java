package com.ss.android.downloadlib.event;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ClickEventHelper {
    public static volatile ClickEventHelper sInstance;
    public SQLiteDatabase mDb;

    public boolean sendClicEventkWithIdAndReqId() {
        if (DownloadSetting.obtainGlobal().optInt("click_event_switch", 0) != 1) {
            return false;
        }
        return true;
    }

    public boolean sendClickEventWithClickButton() {
        if (DownloadSetting.obtainGlobal().optInt("click_event_switch", 0) != 2) {
            return false;
        }
        return true;
    }

    public static ClickEventHelper getInstance() {
        if (sInstance == null) {
            synchronized (ClickEventHelper.class) {
                if (sInstance == null) {
                    sInstance = new ClickEventHelper();
                }
            }
        }
        return sInstance;
    }

    public ClickEventHelper() {
        try {
            this.mDb = new ClickEventDBHelper(GlobalInfo.getContext()).getWritableDatabase();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ev.ClickEventHelper", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(th, "ClickEventHelper");
        }
    }

    private void deleteClickRecord(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && j > 0 && !TextUtils.isEmpty(str)) {
            try {
                String strOptString = new JSONObject(str).optString("req_id");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                this.mDb.delete("click_event", "time < ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), strOptString});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.ClickEventHelper", "deleteClickRecord", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public boolean hasClickRecord(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.mDb;
        boolean z = false;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            try {
                String strOptString = new JSONObject(str).optString("req_id");
                if (TextUtils.isEmpty(strOptString)) {
                    return false;
                }
                cursorQuery = this.mDb.query("click_event", ClickEventDBHelper.EVENT_COLS, "time > ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), strOptString}, null, null, null, null);
                if (cursorQuery.getCount() > 0) {
                    z = true;
                }
                cursorQuery.close();
                return z;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.ClickEventHelper", "hasClickRecord", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public void recordClick(long j, String str) {
        String strOptString;
        SQLiteDatabase sQLiteDatabase = this.mDb;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && j > 0 && !TextUtils.isEmpty(str)) {
            try {
                strOptString = new JSONObject(str).optString("req_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.ClickEventHelper", "recordClick", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("ad_id", Long.valueOf(j));
            contentValues.put("req_id", strOptString);
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            this.mDb.insert("click_event", null, contentValues);
            deleteClickRecord(j, str);
        }
    }
}
