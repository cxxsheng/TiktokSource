package com.ss.videoarch.strategy.dataCenter.strategyData;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.strategyData.model.ConfigCacheInfo;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseStrategyMonitor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ConfigTableOperate extends BaseTableOperate {
    public static String COMMON_CONFIG = null;
    public static String FEATURE_CONFIG = null;
    public static final String SQL_OF_SWITCH;
    public static String STRATEGY_CONFIG = null;
    public static String TABLE_NAME_SWITCH = "settings_config";
    public static Map<String, ConfigCacheInfo> mConfigTableCacheInfoMap;
    public static StrategySQLMonitorLog mConfigTableMonitor;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TABLE IF NOT EXISTS ");
        sb.append(TABLE_NAME_SWITCH);
        sb.append(" (");
        sb.append("settings_name");
        sb.append(" text not null ,");
        sb.append("settings_value");
        sb.append(" text ,");
        sb.append("expand_value");
        sb.append(" text ,");
        sb.append("update_time");
        sb.append(" text ,");
        sb.append("create_time");
        sb.append(" timestamp not null default (datetime('now','localtime')))");
        SQL_OF_SWITCH = StringBuilderCache.release(sb);
        STRATEGY_CONFIG = "StrategyConfig";
        FEATURE_CONFIG = "FeatureConfig";
        COMMON_CONFIG = "CommonConfig";
        mConfigTableMonitor = new StrategySQLMonitorLog();
        mConfigTableCacheInfoMap = new ConcurrentHashMap();
    }

    public static void updateDBDataToCache() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select * from ");
        sb.append(TABLE_NAME_SWITCH);
        Cursor cursorQuerySQL = BaseTableOperate.querySQL(TABLE_NAME_SWITCH, StringBuilderCache.release(sb));
        try {
            try {
                try {
                    ConfigCacheInfo configCacheInfo = new ConfigCacheInfo();
                    long j = -1;
                    if (cursorQuerySQL != null) {
                        while (cursorQuerySQL.moveToNext()) {
                            configCacheInfo.mSettingsName = cursorQuerySQL.getString(0);
                            configCacheInfo.mSettingsValue = cursorQuerySQL.getString(1);
                            configCacheInfo.mExpandValue = cursorQuerySQL.getString(2);
                            configCacheInfo.mUpdate = cursorQuerySQL.getString(3);
                            configCacheInfo.mCreate = cursorQuerySQL.getString(4);
                            mConfigTableCacheInfoMap.put(configCacheInfo.mSettingsName, configCacheInfo);
                            j = 1;
                        }
                    }
                    mConfigTableMonitor.updateMonitorLogInfo(TABLE_NAME_SWITCH, BaseStrategyMonitor.MONITOR_QUERY_OPERATE, "update_to_cache", j, jCurrentTimeMillis, "none");
                    mConfigTableMonitor.uploadMonitorLog();
                    if (cursorQuerySQL != null) {
                        cursorQuerySQL.close();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.ConfigTableOperate", "updateDBDataToCache", "java/lang/Exception", ProfileManager.VERSION);
                    if (cursorQuerySQL != null) {
                        cursorQuerySQL.close();
                    }
                }
            } catch (Throwable th) {
                if (cursorQuerySQL != null) {
                    try {
                        cursorQuerySQL.close();
                        throw th;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.vid8.str.dataCenter.strategyData.ConfigTableOperate", "updateDBDataToCache", "java/lang/Exception", ProfileManager.VERSION);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.vid8.str.dataCenter.strategyData.ConfigTableOperate", "updateDBDataToCache", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static long addSettingsConfigToDB(List<ConfigCacheInfo> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && list.size() > 0) {
            StringBuilder sb = new StringBuilder();
            String[] strArr = {"settings_name"};
            ArrayList arrayList = new ArrayList();
            for (ConfigCacheInfo configCacheInfo : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("settings_name", configCacheInfo.mSettingsName);
                contentValues.put("settings_value", configCacheInfo.mSettingsValue);
                contentValues.put("expand_value", configCacheInfo.mExpandValue);
                contentValues.put("update_time", BaseTableOperate.getCurrentTimeFormat());
                sb.append(configCacheInfo.mSettingsName);
                arrayList.add(contentValues);
            }
            long jReplaceAll = BaseTableOperate.replaceAll(TABLE_NAME_SWITCH, strArr, arrayList);
            mConfigTableMonitor.updateMonitorLogInfo(TABLE_NAME_SWITCH, BaseStrategyMonitor.MONITOR_UPDATE_OPERATE, sb.toString(), jReplaceAll, jCurrentTimeMillis, "none");
            mConfigTableMonitor.uploadMonitorLog();
            return jReplaceAll;
        }
        return -1L;
    }

    public static ConfigCacheInfo getSettingsConfigFromDB(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConfigCacheInfo configCacheInfo = new ConfigCacheInfo();
        if (mConfigTableCacheInfoMap.containsKey(str)) {
            return mConfigTableCacheInfoMap.get(str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorQuery = BaseTableOperate.query(TABLE_NAME_SWITCH, new String[]{"settings_name", "settings_value", "expand_value", "update_time", "create_time"}, "settings_name = ?", new String[]{str}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        long j = -1;
        while (cursorQuery.moveToNext()) {
            try {
                try {
                    try {
                        configCacheInfo.mSettingsName = cursorQuery.getString(0);
                        configCacheInfo.mSettingsValue = cursorQuery.getString(1);
                        configCacheInfo.mExpandValue = cursorQuery.getString(2);
                        configCacheInfo.mUpdate = cursorQuery.getString(3);
                        configCacheInfo.mCreate = cursorQuery.getString(4);
                        mConfigTableCacheInfoMap.put(str, configCacheInfo);
                        j = 1;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.ConfigTableOperate", "getSettingsConfigFromDB", "java/lang/Exception", ProfileManager.VERSION);
                        cursorQuery.close();
                        return configCacheInfo;
                    }
                } catch (Throwable th) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.vid8.str.dataCenter.strategyData.ConfigTableOperate", "getSettingsConfigFromDB", "java/lang/Exception", ProfileManager.VERSION);
                        throw th;
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.vid8.str.dataCenter.strategyData.ConfigTableOperate", "getSettingsConfigFromDB", "java/lang/Exception", ProfileManager.VERSION);
                return configCacheInfo;
            }
        }
        mConfigTableMonitor.updateMonitorLogInfo(TABLE_NAME_SWITCH, BaseStrategyMonitor.MONITOR_QUERY_OPERATE, str, j, jCurrentTimeMillis, "none");
        mConfigTableMonitor.uploadMonitorLog();
        cursorQuery.close();
        return configCacheInfo;
    }

    public static JSONObject getConfigResultFromSettingsValue(String str, String str2) {
        JSONObject jSONObjectOptJSONObject = null;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        ConfigCacheInfo settingsConfigFromDB = getSettingsConfigFromDB(str);
        new JSONObject();
        if (settingsConfigFromDB != null && !TextUtils.isEmpty(settingsConfigFromDB.mSettingsValue)) {
            try {
                JSONObject jSONObject = new JSONObject(settingsConfigFromDB.mSettingsValue);
                if (jSONObject.has(str2)) {
                    jSONObjectOptJSONObject = jSONObject.optJSONObject(str2);
                    return jSONObjectOptJSONObject;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.ConfigTableOperate", "getConfigResultFromSettingsValue", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return jSONObjectOptJSONObject;
    }
}
