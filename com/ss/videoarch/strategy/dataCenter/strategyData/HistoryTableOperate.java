package com.ss.videoarch.strategy.dataCenter.strategyData;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.videoarch.strategy.IAppInfoBundle;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.strategyData.model.SessionCacheInfos;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class HistoryTableOperate extends BaseTableOperate {
    public static final String SQL_OF_HISTORY;
    public static String TABLE_NAME_HISTORY = "history_info";
    public static final String TABLE_NAME_HISTORY_TRIGGER;
    public static Map<String, IAppInfoBundle> mAppInfoBundleMap;
    public static Context mContext;
    public static StrategySQLMonitorLog mHisTableMonitor;
    public static String mPreferenceName;
    public static long mSPKey;
    public static Map<String, SessionCacheInfos> mSessionCacheInfosMap;
    public static SharedPreferences mSharedPreferences;

    public static int clearCacheData() {
        mSessionCacheInfosMap.clear();
        Context context = mContext;
        if (context == null) {
            return -1;
        }
        if (mSharedPreferences == null) {
            mSharedPreferences = KevaSpAopHook.getSharedPreferences(context, mPreferenceName, 0);
        }
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null) {
            return 0;
        }
        try {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.clear();
            editorEdit.commit();
            mSPKey = 0L;
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.HistoryTableOperate", "clecad", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TABLE IF NOT EXISTS ");
        sb.append(TABLE_NAME_HISTORY);
        sb.append(" (");
        sb.append("session_id");
        sb.append(" text not null ,");
        sb.append("domain");
        sb.append(" text ,");
        sb.append("play_time");
        sb.append(" integer ,");
        sb.append("first_frame_download_speed");
        sb.append(" integer ,");
        sb.append("first_frame_network");
        sb.append(" text ,");
        sb.append("expand_value");
        sb.append(" text,");
        sb.append("update_time");
        sb.append(" text ,");
        sb.append("create_time");
        sb.append(" timestamp not null default (datetime('now','localtime')))");
        SQL_OF_HISTORY = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE TRIGGER delete_till INSERT ON ");
        sb2.append(TABLE_NAME_HISTORY);
        sb2.append(" WHEN (select count(*) from ");
        sb2.append(TABLE_NAME_HISTORY);
        sb2.append(") > ");
        sb2.append(LSSettings.inst().mPersistenceConfigInfo.mHisTableRecordLimit);
        sb2.append(" BEGIN  DELETE FROM ");
        sb2.append(TABLE_NAME_HISTORY);
        sb2.append(" WHERE ");
        sb2.append("update_time");
        sb2.append(" IN (SELECT ");
        sb2.append("update_time");
        sb2.append(" FROM ");
        sb2.append(TABLE_NAME_HISTORY);
        sb2.append(" ORDER BY ");
        sb2.append("update_time");
        sb2.append(" limit (select count(*) -30 from ");
        sb2.append(TABLE_NAME_HISTORY);
        sb2.append(")) ; END ");
        TABLE_NAME_HISTORY_TRIGGER = StringBuilderCache.release(sb2);
        mAppInfoBundleMap = new ConcurrentHashMap();
        mSessionCacheInfosMap = new ConcurrentHashMap();
        mPreferenceName = "live_stream_strategy_hisinfo";
        mSPKey = 0L;
        mHisTableMonitor = new StrategySQLMonitorLog();
    }

    public static List<SessionCacheInfos> getSPData() {
        ArrayList arrayList = new ArrayList();
        Context context = mContext;
        if (context == null) {
            return arrayList;
        }
        if (mSharedPreferences == null) {
            mSharedPreferences = KevaSpAopHook.getSharedPreferences(context, mPreferenceName, 0);
        }
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences != null) {
            Iterator<Map.Entry<String, ?>> it = sharedPreferences.getAll().entrySet().iterator();
            while (it.hasNext()) {
                String str = (String) it.next().getValue();
                if (!TextUtils.isEmpty(str)) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str.getBytes(), 0));
                    new SessionCacheInfos();
                    try {
                        SessionCacheInfos sessionCacheInfos = (SessionCacheInfos) new ObjectInputStream(byteArrayInputStream).readObject();
                        if (sessionCacheInfos != null) {
                            arrayList.add(sessionCacheInfos);
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.HistoryTableOperate", "getSPData", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    } catch (ClassNotFoundException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.vid8.str.dataCenter.strategyData.HistoryTableOperate", "getSPData", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.vid8.str.dataCenter.strategyData.HistoryTableOperate", "getSPData", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                }
            }
        }
        return arrayList;
    }

    public static void setContext(Context context) {
        mContext = context;
    }

    public static int addSPData(SessionCacheInfos sessionCacheInfos) {
        Context context;
        if (sessionCacheInfos == null || (context = mContext) == null) {
            return -1;
        }
        if (mSharedPreferences == null) {
            mSharedPreferences = KevaSpAopHook.getSharedPreferences(context, mPreferenceName, 0);
        }
        SharedPreferences sharedPreferences = mSharedPreferences;
        if (sharedPreferences == null) {
            return 0;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ObjectOutputStream(byteArrayOutputStream).writeObject(sessionCacheInfos);
            editorEdit.putString(String.valueOf(mSPKey), new String(Base64.encode(byteArrayOutputStream.toByteArray(), 0)));
            editorEdit.commit();
            mSPKey++;
            return 0;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.HistoryTableOperate", "addSPData", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1;
        }
    }

    public static SessionCacheInfos getRecord(String str) {
        Cursor cursorQuery = BaseTableOperate.query(TABLE_NAME_HISTORY, new String[]{"domain", "play_time", "first_frame_download_speed", "first_frame_network"}, "session_id= ? ", new String[]{str}, null, null, null);
        try {
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (cursorQuery.moveToFirst()) {
                    SessionCacheInfos sessionCacheInfos = new SessionCacheInfos();
                    sessionCacheInfos.mSessionId = str;
                    sessionCacheInfos.mDomain = cursorQuery.getString(0);
                    sessionCacheInfos.mPlayTime = cursorQuery.getLong(1);
                    sessionCacheInfos.mDownloadSpeed = cursorQuery.getLong(2);
                    sessionCacheInfos.mNetwork = cursorQuery.getString(3);
                    try {
                        cursorQuery.close();
                        return sessionCacheInfos;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.HistoryTableOperate", "grec", "java/lang/Exception", ProfileManager.VERSION);
                        return sessionCacheInfos;
                    }
                }
                cursorQuery.close();
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.vid8.str.dataCenter.strategyData.HistoryTableOperate", "grec", "java/lang/Throwable", ProfileManager.VERSION);
                cursorQuery.close();
                return null;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.str.dataCenter.strategyData.HistoryTableOperate", "grec", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static long insertRecord(SessionCacheInfos sessionCacheInfos) {
        if (sessionCacheInfos == null) {
            return -1L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("session_id", sessionCacheInfos.mSessionId);
        contentValues.put("domain", sessionCacheInfos.mDomain);
        contentValues.put("play_time", Long.valueOf(sessionCacheInfos.mPlayTime));
        contentValues.put("first_frame_download_speed", Long.valueOf(sessionCacheInfos.mDownloadSpeed));
        contentValues.put("first_frame_network", sessionCacheInfos.mNetwork);
        contentValues.put("update_time", sessionCacheInfos.mUpdate);
        return BaseTableOperate.insert(TABLE_NAME_HISTORY, contentValues);
    }

    public static long replaceAllRecord(List<SessionCacheInfos> list) {
        if (list != null && list.size() > 0) {
            String[] strArr = {"session_id"};
            ArrayList arrayList = new ArrayList();
            for (SessionCacheInfos sessionCacheInfos : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("domain", sessionCacheInfos.mDomain);
                contentValues.put("session_id", sessionCacheInfos.mSessionId);
                contentValues.put("first_frame_network", sessionCacheInfos.mNetwork);
                contentValues.put("first_frame_download_speed", Long.valueOf(sessionCacheInfos.mDownloadSpeed));
                contentValues.put("play_time", Long.valueOf(sessionCacheInfos.mPlayTime));
                contentValues.put("update_time", sessionCacheInfos.mUpdate);
                arrayList.add(contentValues);
            }
            return BaseTableOperate.replaceAll(TABLE_NAME_HISTORY, strArr, arrayList);
        }
        return -1L;
    }

    public static long updateRecord(SessionCacheInfos sessionCacheInfos) {
        if (sessionCacheInfos == null) {
            return -1L;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("session_id", sessionCacheInfos.mSessionId);
        contentValues.put("domain", sessionCacheInfos.mDomain);
        contentValues.put("play_time", Long.valueOf(sessionCacheInfos.mPlayTime));
        contentValues.put("first_frame_download_speed", Long.valueOf(sessionCacheInfos.mDownloadSpeed));
        contentValues.put("first_frame_network", sessionCacheInfos.mNetwork);
        contentValues.put("update_time", sessionCacheInfos.mUpdate);
        return BaseTableOperate.update(TABLE_NAME_HISTORY, contentValues, "session_id = ? ", new String[]{sessionCacheInfos.mSessionId});
    }
}
