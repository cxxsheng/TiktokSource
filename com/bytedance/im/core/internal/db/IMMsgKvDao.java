package com.bytedance.im.core.internal.db;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMMsgKvDao;
import com.bytedance.im.core.internal.db.kv.KVBaseDao;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMMsgKvDao extends KVBaseDao implements IIMMsgKvDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final String[] getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create index if not exists msg_ky_id_index on message_kv(");
        sb.append(DBConversationKvColumn.COLUMN_MSG_ID.key);
        sb.append(")");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create index if not exists msg_ky_key_index on message_kv(");
        sb2.append(DBConversationKvColumn.COLUMN_KEY.key);
        sb2.append(")");
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2)};
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final int LJJJJL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        ICursor iCursorRawQuery = null;
        try {
            iCursorRawQuery = x3().rawQuery("SELECT COUNT(*) FROM message_kv", null);
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                i = iCursorRawQuery.getInt(0);
            }
        } finally {
            try {
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgKvDao.getMsgKvCount()", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgKvDao.getMsgKvCount()", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists message_kv(");
        for (DBConversationKvColumn dBConversationKvColumn : DBConversationKvColumn.values()) {
            sb.append(dBConversationKvColumn.key);
            sb.append(" ");
            sb.append(dBConversationKvColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("primary key(");
        sb.append(DBConversationKvColumn.COLUMN_MSG_ID.key);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(DBConversationKvColumn.COLUMN_KEY.key);
        sb.append("));");
        return sb.toString();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final TableSchema getTableSchema() {
        HashMap map = new HashMap();
        for (DBConversationKvColumn dBConversationKvColumn : DBConversationKvColumn.values()) {
            String str = dBConversationKvColumn.key;
            map.put(str, new ColumnSchema(str, "message_kv", dBConversationKvColumn.type));
        }
        HashMap map2 = new HashMap();
        map2.put("msg_ky_id_index", new IndexSchema("msg_ky_id_index", "message_kv", Collections.singletonList(DBConversationKvColumn.COLUMN_MSG_ID.key)));
        map2.put("msg_ky_key_index", new IndexSchema("msg_ky_key_index", "message_kv", Collections.singletonList(DBConversationKvColumn.COLUMN_KEY.key)));
        return new TableSchema("message_kv", map, map2, Collections.emptyMap(), getCreator());
    }

    public IMMsgKvDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final Map<String, String> batchGet(Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null && !map.isEmpty()) {
            HashMap map2 = new HashMap();
            ArrayList arrayList = new ArrayList();
            if (!map.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(map.keySet());
                int i = 0;
                while (i < arrayList2.size()) {
                    int i2 = i + 1000;
                    int iMin = Math.min(i2, arrayList2.size());
                    LinkedHashMap linkedHashMap = new LinkedHashMap(1000);
                    for (Object obj : arrayList2.subList(i, iMin)) {
                        linkedHashMap.put(obj, map.get(obj));
                    }
                    arrayList.add(linkedHashMap);
                    i = i2;
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Map map3 = (Map) it.next();
                ICursor iCursorRawQuery = null;
                try {
                    List listAsList = Arrays.asList((String[]) map3.keySet().toArray(new String[0]));
                    List listAsList2 = Arrays.asList((String[]) map3.values().toArray(new String[0]));
                    DBConversationKvColumn dBConversationKvColumn = DBConversationKvColumn.COLUMN_VALUE;
                    String str = dBConversationKvColumn.key;
                    DBConversationKvColumn dBConversationKvColumn2 = DBConversationKvColumn.COLUMN_MSG_ID;
                    iCursorRawQuery = x3().rawQuery(O.C("SELECT ", str, ", ", dBConversationKvColumn2.key, " FROM message_kv WHERE ", dBConversationKvColumn2.key, " IN (", getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, listAsList), ") AND ", DBConversationKvColumn.COLUMN_KEY.key, " IN (", getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, listAsList2), ")"), null);
                    if (iCursorRawQuery != null) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationKvColumn2.key);
                        int columnIndex2 = iCursorRawQuery.getColumnIndex(dBConversationKvColumn.key);
                        while (iCursorRawQuery.moveToNext()) {
                            map2.put(iCursorRawQuery.getString(columnIndex), iCursorRawQuery.getString(columnIndex2));
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
            getReportManager().reportDBCost("IMMsgKvDao.batchGet(Map)", jCurrentTimeMillis);
            return map2;
        }
        return Collections.emptyMap();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final List<Pair<String, String>> get(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from message_kv where ");
                sb.append(DBConversationKvColumn.COLUMN_KEY.key);
                sb.append("=?");
                iCursorRawQuery = x3().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(new Pair(iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBConversationKvColumn.COLUMN_MSG_ID.key)), iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBConversationKvColumn.COLUMN_VALUE.key))));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm3", "g", "java/lang/Exception", ProfileManager.VERSION);
                loge(FetchV3Method.METHOD_GET, e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgKvDao.get(String)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final boolean delete(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                boolean zExecSQL = x3().execSQL(O.C("delete from message_kv where ", DBConversationKvColumn.COLUMN_MSG_ID.key, "='", str, "' AND ", DBConversationKvColumn.COLUMN_KEY.key, "='", str2, "'"));
                if (!zExecSQL) {
                    loge(O.C("delete failed:", str, ", ", str2));
                }
                getReportManager().reportDBCost("IMMsgKvDao.delete(String,String)", jCurrentTimeMillis);
                return zExecSQL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm3", "del", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgKvDao");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                return false;
            }
        }
        loge("IMMsgKvDao", O.C("delete invalid:", str, ", ", str2));
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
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
            sb.append("select value from message_kv where ");
            sb.append(DBConversationKvColumn.COLUMN_MSG_ID.key);
            sb.append("=? AND ");
            sb.append(DBConversationKvColumn.COLUMN_KEY.key);
            sb.append("=?");
            iCursorRawQuery = x3().rawQuery(StringBuilderCache.release(sb), new String[]{str, str2});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            string = iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBConversationKvColumn.COLUMN_VALUE.key));
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm3", "g", "java/lang/Exception", ProfileManager.VERSION);
                        loge(FetchV3Method.METHOD_GET, e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMMsgKvDao.get(String,String)", jCurrentTimeMillis);
                        return string;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDbHelperMultiInstanceExt().close(iCursor);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDbHelperMultiInstanceExt().close(iCursor);
            throw th;
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgKvDao.get(String,String)", jCurrentTimeMillis);
        return string;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgKvDao
    public final boolean insertOrUpdate(String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str3)) {
            return delete(str, str2);
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationKvColumn.COLUMN_MSG_ID.key, str);
            contentValues.put(DBConversationKvColumn.COLUMN_KEY.key, str2);
            contentValues.put(DBConversationKvColumn.COLUMN_VALUE.key, str3);
            long jReplace = x3().replace("message_kv", null, contentValues);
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
            getReportManager().reportDBCost("IMMsgKvDao.insertOrUpdate(String,String,String)", jCurrentTimeMillis);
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

    public enum DBConversationKvColumn implements MarkDb {
        COLUMN_MSG_ID(UserBox.TYPE, "TEXT"),
        COLUMN_KEY("key", "TEXT"),
        COLUMN_VALUE("value", "TEXT");

        public final String key;
        public final String type;

        DBConversationKvColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }
}
