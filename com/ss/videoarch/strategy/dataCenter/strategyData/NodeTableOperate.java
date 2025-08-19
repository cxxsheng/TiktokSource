package com.ss.videoarch.strategy.dataCenter.strategyData;

import O.O;
import android.content.ContentValues;
import android.database.Cursor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitorUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.strategy.dataCenter.config.LSSettings;
import com.ss.videoarch.strategy.dataCenter.strategyData.model.NodeCacheInfos;
import com.ss.videoarch.strategy.log.strategyMonitor.BaseLogInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class NodeTableOperate extends BaseTableOperate {
    public static String NODE_DOMAIN = "domain";
    public static String NODE_IPS = "ips";
    public static String NODE_NETWORK = "network_type";
    public static String NODE_TTL = "ttl";
    public static final String SQL_OF_NODE;
    public static String TABLE_NAME_NODE = "node_optimizer";
    public static StrategySQLMonitorLog mNodeStrategySQLMonitor;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TABLE IF NOT EXISTS ");
        sb.append(TABLE_NAME_NODE);
        sb.append(" (");
        sb.append(NODE_DOMAIN);
        sb.append(" text not null,");
        sb.append(NODE_NETWORK);
        sb.append(" text,");
        sb.append(NODE_IPS);
        sb.append(" text ,");
        sb.append(NODE_TTL);
        sb.append(" integer,");
        sb.append("expand_value");
        sb.append(" text ,");
        sb.append("update_time");
        sb.append(" text,");
        sb.append("create_time");
        sb.append(" timestamp not null default (datetime('now','localtime')))");
        SQL_OF_NODE = StringBuilderCache.release(sb);
        mNodeStrategySQLMonitor = new StrategySQLMonitorLog();
    }

    public static Set<String> getAllDomain() {
        HashSet hashSet = new HashSet();
        Cursor cursorQuerySQL = BaseTableOperate.querySQL(TABLE_NAME_NODE, O.C("select DISTINCT ", NODE_DOMAIN, " from ", TABLE_NAME_NODE));
        if (cursorQuerySQL == null) {
            return hashSet;
        }
        while (cursorQuerySQL.moveToNext()) {
            try {
                try {
                    hashSet.add(cursorQuerySQL.getString(0));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.NodeTableOperate", "getAllDomain", "java/lang/Exception", ProfileManager.VERSION);
                    cursorQuerySQL.close();
                    return hashSet;
                } catch (Throwable th) {
                    try {
                        cursorQuerySQL.close();
                        throw th;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.vid8.str.dataCenter.strategyData.NodeTableOperate", "getAllDomain", "java/lang/Exception", ProfileManager.VERSION);
                        throw th;
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.vid8.str.dataCenter.strategyData.NodeTableOperate", "getAllDomain", "java/lang/Exception", ProfileManager.VERSION);
                return hashSet;
            }
        }
        cursorQuerySQL.close();
        return hashSet;
    }

    public static long replaceAllRecord(List<NodeCacheInfos> list) {
        if (list != null && list.size() > 0) {
            String[] strArr = {NODE_DOMAIN, NODE_NETWORK};
            ArrayList arrayList = new ArrayList();
            for (NodeCacheInfos nodeCacheInfos : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(NODE_DOMAIN, nodeCacheInfos.mNodeDomain);
                contentValues.put(NODE_NETWORK, nodeCacheInfos.mNodeNetworkType);
                contentValues.put(NODE_IPS, nodeCacheInfos.mNodeIps);
                contentValues.put(NODE_TTL, Integer.valueOf(nodeCacheInfos.mNodeTTL));
                contentValues.put("update_time", nodeCacheInfos.mUpdateTime);
                arrayList.add(contentValues);
            }
            return BaseTableOperate.replaceAll(TABLE_NAME_NODE, strArr, arrayList);
        }
        return -1L;
    }

    public static long insertDomain(Set<String> set) {
        if (set == null) {
            return -1L;
        }
        BaseLogInfo.inst();
        String strValueOf = String.valueOf(SDKMonitorUtils.getInstance(BaseLogInfo.REAL_SDK_APP_ID).getNetWorkType());
        try {
            if (BaseTableOperate.getCount(TABLE_NAME_NODE, NODE_DOMAIN, null) < set.size()) {
                ContentValues contentValues = new ContentValues();
                for (String str : set) {
                    String str2 = TABLE_NAME_NODE;
                    String[] strArr = {NODE_DOMAIN};
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(NODE_DOMAIN);
                    sb.append(" = ?");
                    Cursor cursorQuery = BaseTableOperate.query(str2, strArr, StringBuilderCache.release(sb), new String[]{str}, null, null, null);
                    if (cursorQuery != null) {
                        int count = cursorQuery.getCount();
                        cursorQuery.close();
                        if (count == 0) {
                        }
                    }
                    contentValues.put(NODE_DOMAIN, str);
                    contentValues.put(NODE_NETWORK, strValueOf);
                    contentValues.put(NODE_TTL, Integer.valueOf(LSSettings.inst().mBasePostRequestInterval));
                    contentValues.put("update_time", BaseTableOperate.getCurrentTimeFormat());
                    BaseTableOperate.insert(TABLE_NAME_NODE, contentValues);
                    contentValues.clear();
                }
                return 0L;
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.NodeTableOperate", "insertDomain", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static HashMap<String, JSONObject> getAllData(String str, String[] strArr, String str2, String str3, String str4) {
        HashMap<String, JSONObject> map = new HashMap<>();
        Cursor cursorQuery = BaseTableOperate.query(TABLE_NAME_NODE, new String[]{NODE_DOMAIN, NODE_NETWORK, NODE_IPS, NODE_TTL, "update_time", "create_time"}, str, strArr, str2, str3, str4);
        if (cursorQuery == null) {
            return map;
        }
        while (cursorQuery.moveToNext()) {
            try {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        NodeCacheInfos nodeCacheInfos = new NodeCacheInfos();
                        nodeCacheInfos.mNodeDomain = cursorQuery.getString(0);
                        nodeCacheInfos.mNodeNetworkType = cursorQuery.getString(1);
                        nodeCacheInfos.mNodeIps = cursorQuery.getString(2);
                        nodeCacheInfos.mNodeTTL = cursorQuery.getInt(3);
                        nodeCacheInfos.mUpdateTime = cursorQuery.getString(4);
                        nodeCacheInfos.mCreateTime = cursorQuery.getString(5);
                        if (map.containsKey(nodeCacheInfos.mNodeDomain)) {
                            jSONObject = map.get(nodeCacheInfos.mNodeDomain);
                        }
                        jSONObject.put(nodeCacheInfos.mNodeNetworkType, nodeCacheInfos);
                        map.put(nodeCacheInfos.mNodeDomain, jSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.vid8.str.dataCenter.strategyData.NodeTableOperate", "gald", "java/lang/Exception", ProfileManager.VERSION);
                        cursorQuery.close();
                        return map;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.vid8.str.dataCenter.strategyData.NodeTableOperate", "gald", "java/lang/Exception", ProfileManager.VERSION);
                    return map;
                }
            } catch (Throwable th) {
                try {
                    cursorQuery.close();
                    throw th;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.vid8.str.dataCenter.strategyData.NodeTableOperate", "gald", "java/lang/Exception", ProfileManager.VERSION);
                    throw th;
                }
            }
        }
        cursorQuery.close();
        return map;
    }
}
