package com.bytedance.im.core.internal.db;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationKvDao;
import com.bytedance.im.core.internal.db.extensions.QuerySQLExtensionsForCleanPage;
import com.bytedance.im.core.internal.db.kv.KVBaseDao;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.KvInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMConversationKvDao extends KVBaseDao implements IIMConversationKvDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final String getCreator() {
        return y3();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final TableSchema getTableSchema() {
        return z3();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final String getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create index if not exists id_index on conversation_kv(");
        sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public static String y3() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_kv(");
        for (IIMConversationKvDao.DBConversationKvColumn dBConversationKvColumn : IIMConversationKvDao.DBConversationKvColumn.values()) {
            sb.append(dBConversationKvColumn.key);
            sb.append(" ");
            sb.append(dBConversationKvColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("primary key(");
        sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
        sb.append("));");
        return sb.toString();
    }

    public static TableSchema z3() {
        HashMap map = new HashMap();
        for (IIMConversationKvDao.DBConversationKvColumn dBConversationKvColumn : IIMConversationKvDao.DBConversationKvColumn.values()) {
            String str = dBConversationKvColumn.key;
            map.put(str, new ColumnSchema(str, "conversation_kv", dBConversationKvColumn.type));
        }
        HashMap map2 = new HashMap();
        map2.put("id_index", new IndexSchema("id_index", "conversation_kv", Collections.singletonList(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key)));
        return new TableSchema("conversation_kv", map, map2, Collections.emptyMap(), y3());
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final int LJIJI() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        ICursor iCursorRawQuery = null;
        try {
            iCursorRawQuery = x3().rawQuery("SELECT COUNT(*) FROM conversation_kv", null);
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                i = iCursorRawQuery.getInt(0);
            }
        } finally {
            try {
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMConversationKvDao.getConversationKvCount()", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMConversationKvDao.getConversationKvCount()", jCurrentTimeMillis);
        return i;
    }

    public IMConversationKvDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final long LJJJJI(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            QuerySQLExtensionsForCleanPage.LIZ.getClass();
            iCursorRawQuery = x3().rawQuery(QuerySQLExtensionsForCleanPage.LIZ(), new String[]{str});
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                j = iCursorRawQuery.getLong(0);
            }
        } finally {
            try {
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getConversationKvDiskSize, convId:");
                sb.append(str);
                sb.append(", size:");
                sb.append(j);
                logd(StringBuilderCache.release(sb));
                return j;
            } catch (Throwable th) {
            }
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getConversationKvDiskSize, convId:");
        sb2.append(str);
        sb2.append(", size:");
        sb2.append(j);
        logd(StringBuilderCache.release(sb2));
        return j;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean deleteKey(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            try {
                String str = IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key + " IN (" + getCommonUtil().Z1("'", list) + ")";
                boolean zDelete = x3().delete("conversation_kv", str, null);
                logi("deleteKey result:" + zDelete + ", sql: " + str);
                getReportManager().reportDBCost("IMConversationKvDao.deleteKey(List)", jCurrentTimeMillis);
                return zDelete;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc5", "deleteKey", "java/lang/Exception", ProfileManager.VERSION);
                loge("deleteKey", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                return false;
            }
        }
        logi("deleteKey is empty");
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final Map<String, Map<String, String>> getAllConversationKV(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            ICursor iCursorRawQuery = null;
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_kv where " + IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key + " in (");
                for (String str : list) {
                    sb.append("'");
                    sb.append(str);
                    sb.append("',");
                }
                sb.replace(sb.length() - 1, sb.length(), ")");
                iCursorRawQuery = x3().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        String string = iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key));
                        Map map2 = (Map) map.get(string);
                        if (map2 == null) {
                            map2 = new HashMap();
                            map.put(string, map2);
                        }
                        map2.put(iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key)), iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key)));
                    }
                    getReportManager().reportDBCost("IMConversationKvDao.getAllConversationKV(List)", jCurrentTimeMillis);
                }
                return map;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc5", "galcon3kv", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationAllKV", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                return map;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final Map<String, String> getConversationAllKV(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            return map;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from conversation_kv where ");
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
                sb.append("=?");
                iCursorRawQuery = x3().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
                    int columnIndex2 = iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key);
                    while (iCursorRawQuery.moveToNext()) {
                        map.put(iCursorRawQuery.getString(columnIndex), iCursorRawQuery.getString(columnIndex2));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc5", "gcon3alkv", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationAllKV", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationKvDao.getConversationAllKV(String)", jCurrentTimeMillis);
            return map;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean insertOrUpdateKV(Map<String, List<KvInfo>> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zExecSQL = false;
        if (map == null || map.size() == 0) {
            return false;
        }
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            try {
                iSQLiteDatabaseStartTransaction = x3().startTransaction("insertOrUpdateKV");
                StringBuilder sb = new StringBuilder();
                sb.append("INSERT OR REPLACE INTO ");
                sb.append("conversation_kv");
                sb.append(" (");
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key);
                sb.append(") VALUES ");
                for (Map.Entry<String, List<KvInfo>> entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        for (KvInfo kvInfo : entry.getValue()) {
                            sb.append("('");
                            sb.append(entry.getKey());
                            sb.append("','");
                            sb.append(kvInfo.key);
                            sb.append("','");
                            sb.append(kvInfo.value);
                            sb.append("'),");
                        }
                    }
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(";");
                zExecSQL = x3().execSQL(sb.toString());
                x3().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc5", "insorukv", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationKvDao ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                x3().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", false);
            }
            getReportManager().reportDBCost("IMConversationKvDao.insertOrUpdateKV(Map)", jCurrentTimeMillis);
            return zExecSQL;
        } catch (Throwable th) {
            x3().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", false);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean delete(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                boolean zExecSQL = x3().execSQL(O.C("delete from conversation_kv where ", IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key, "='", str, "' AND ", IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key, "='", str2, "'"));
                if (!zExecSQL) {
                    loge(O.C("delete failed:", str, ", ", str2));
                }
                getReportManager().reportDBCost("IMConversationKvDao.delete(String,String)", jCurrentTimeMillis);
                return zExecSQL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc5", "del", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationKvDao ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                return false;
            }
        }
        loge(O.C("invalid:", str, ", ", str2));
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final List<String> batchGet(List<String> list, String str) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        if (list == null || list.size() <= 0) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("(");
            for (int i = 0; i < list.size(); i++) {
                sb.append("'");
                sb.append(list.get(i));
                sb.append("'");
                if (i < list.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            sb.append(")");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("select value from conversation_kv where ");
            sb2.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
            sb2.append(" in ");
            sb2.append((Object) sb);
            sb2.append(" AND ");
            sb2.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
            sb2.append("=?");
            iCursorRawQuery = x3().rawQuery(StringBuilderCache.release(sb2), new String[]{str});
            try {
                ArrayList arrayList = new ArrayList();
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key);
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(iCursorRawQuery.getString(columnIndex));
                    }
                }
                getReportManager().reportDBCost("IMConversationKvDao.batchGet(List,String)", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList;
            } catch (Exception e) {
                e = e;
                try {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc5", "batg", "java/lang/Exception", ProfileManager.VERSION);
                    loge("batchGet", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDBHelper().close(iCursorRawQuery);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                iCursor = iCursorRawQuery;
                getIMDBHelper().close(iCursor);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final String get(String str, String str2) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        string = null;
        string = null;
        string = null;
        String string = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select value from conversation_kv where ");
            sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
            sb.append("=? AND ");
            sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
            sb.append("=?");
            iCursorRawQuery = x3().rawQuery(StringBuilderCache.release(sb), new String[]{str, str2});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            string = iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key));
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc5", "g", "java/lang/Exception", ProfileManager.VERSION);
                        loge(FetchV3Method.METHOD_GET, e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationKvDao.get(String,String)", jCurrentTimeMillis);
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDBHelper().close(iCursor);
            throw th;
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMConversationKvDao.get(String,String)", jCurrentTimeMillis);
        return string;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean insertOrUpdateKV(String str, List<KvInfo> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zExecSQL = false;
        if (TextUtils.isEmpty(str) || CollectionUtils.LIZ(list)) {
            return false;
        }
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            try {
                iSQLiteDatabaseStartTransaction = x3().startTransaction("insertOrUpdateKV");
                StringBuilder sb = new StringBuilder();
                sb.append("INSERT OR REPLACE INTO ");
                sb.append("conversation_kv");
                sb.append(" (");
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key);
                sb.append(") VALUES ");
                for (KvInfo kvInfo : list) {
                    sb.append("('");
                    sb.append(str);
                    sb.append("','");
                    sb.append(kvInfo.key);
                    sb.append("','");
                    sb.append(kvInfo.value);
                    sb.append("'),");
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(";");
                zExecSQL = x3().execSQL(sb.toString());
                x3().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc5", "insorukv", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationKvDao ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                x3().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", false);
            }
            getReportManager().reportDBCost("IMConversationKvDao.insertOrUpdateKV(String,List)", jCurrentTimeMillis);
            return zExecSQL;
        } catch (Throwable th) {
            x3().endTransaction2(iSQLiteDatabaseStartTransaction, "insertOrUpdateKV", false);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final int insertOrUpdateKV(String str, Map<String, String> map) {
        int iInsertOrUpdateKV;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        if (map == null) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertOrUpdate params map invalid, cid:");
            sb.append(str);
            sb.append(", map:");
            sb.append(map);
            loge(StringBuilderCache.release(sb));
            return 0;
        }
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (TextUtils.isEmpty(key)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("insertOrUpdate map invalid, cid:");
                    sb2.append(str);
                    sb2.append(", key: null");
                    loge(StringBuilderCache.release(sb2));
                } else {
                    if (TextUtils.isEmpty(value)) {
                        iInsertOrUpdateKV = delete(str, key);
                    } else {
                        iInsertOrUpdateKV = insertOrUpdateKV(str, key, value);
                    }
                    i += iInsertOrUpdateKV;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc5", "insorukv", "java/lang/Exception", ProfileManager.VERSION);
            loge("IMConversationKvDao ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        getReportManager().reportDBCost("IMConversationKvDao.insertOrUpdateKV(String, Map)", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean insertOrUpdate(String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str3)) {
            return delete(str, str2);
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key, str);
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key, str2);
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key, str3);
            long jReplace = x3().replace("conversation_kv", null, contentValues);
            if (jReplace < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMConversationKvDao insertOrUpdate failed, cid:");
                sb.append(str);
                sb.append(", key:");
                sb.append(str2);
                sb.append(", value:");
                sb.append(str3);
                sb.append(", result:");
                sb.append(jReplace);
                loge(StringBuilderCache.release(sb));
            }
            getReportManager().reportDBCost("IMConversationKvDao.insertOrUpdate(String,String,String)", jCurrentTimeMillis);
            if (jReplace <= 0) {
                return false;
            }
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMConversationKvDao insertOrUpdate params invalid, cid:");
        sb2.append(str);
        sb2.append(", key:");
        sb2.append(str2);
        loge(StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationKvDao
    public final boolean insertOrUpdateKV(String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str3)) {
            return delete(str, str2);
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key, str);
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key, str2);
            contentValues.put(IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key, str3);
            long jReplace = x3().replace("conversation_kv", null, contentValues);
            if (jReplace < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertOrUpdate failed, cid:");
                sb.append(str);
                sb.append(", key:");
                sb.append(str2);
                sb.append(", value:");
                sb.append(str3);
                sb.append(", result:");
                sb.append(jReplace);
                loge(StringBuilderCache.release(sb));
            }
            getReportManager().reportDBCost("IMConversationKvDao.insertOrUpdateKV(String,String,String)", jCurrentTimeMillis);
            if (jReplace <= 0) {
                return false;
            }
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("insertOrUpdate params invalid, cid:");
        sb2.append(str);
        sb2.append(", key:");
        sb2.append(str2);
        loge(StringBuilderCache.release(sb2));
        return false;
    }
}
