package com.bytedance.im.core.internal.db;

import O.O;
import android.content.ContentValues;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.bean.ExtKeyValueVersion;
import com.bytedance.im.core.internal.db.kv.KVBaseDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationExtBaseDao;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class IMBaseConversationExtDao extends KVBaseDao {

    public static final class Companion {
    }

    public abstract String E3();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBConversationExtColumn {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBConversationExtColumn[] $VALUES;
        public static final DBConversationExtColumn COLUMN_CONVERSATION_ID;
        public static final DBConversationExtColumn COLUMN_KEY;
        public static final DBConversationExtColumn COLUMN_VALUE;
        public static final DBConversationExtColumn COLUMN_VERSION;
        public final String key;
        public final String type;

        public static EnumEntries<DBConversationExtColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getType() {
            return this.type;
        }

        public static DBConversationExtColumn[] values() {
            return (DBConversationExtColumn[]) $VALUES.clone();
        }

        static {
            DBConversationExtColumn dBConversationExtColumn = new DBConversationExtColumn("COLUMN_CONVERSATION_ID", 0, "conversation_id", "TEXT");
            COLUMN_CONVERSATION_ID = dBConversationExtColumn;
            DBConversationExtColumn dBConversationExtColumn2 = new DBConversationExtColumn("COLUMN_KEY", 1, "key", "TEXT");
            COLUMN_KEY = dBConversationExtColumn2;
            DBConversationExtColumn dBConversationExtColumn3 = new DBConversationExtColumn("COLUMN_VALUE", 2, "value", "TEXT");
            COLUMN_VALUE = dBConversationExtColumn3;
            DBConversationExtColumn dBConversationExtColumn4 = new DBConversationExtColumn("COLUMN_VERSION", 3, "version", "BIGINT DEFAULT 0");
            COLUMN_VERSION = dBConversationExtColumn4;
            DBConversationExtColumn[] dBConversationExtColumnArr = {dBConversationExtColumn, dBConversationExtColumn2, dBConversationExtColumn3, dBConversationExtColumn4};
            $VALUES = dBConversationExtColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBConversationExtColumnArr);
        }

        public static DBConversationExtColumn valueOf(String str) {
            return (DBConversationExtColumn) Enum.valueOf(DBConversationExtColumn.class, str);
        }

        public DBConversationExtColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.type = str3;
        }
    }

    static {
        new Companion();
    }

    public final TableSchema getTableSchema() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DBConversationExtColumn dBConversationExtColumn : DBConversationExtColumn.values()) {
            String key = dBConversationExtColumn.getKey();
            linkedHashMap.put(key, new ColumnSchema(key, E3(), dBConversationExtColumn.getType()));
        }
        return new TableSchema(E3(), linkedHashMap, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), getCreator());
    }

    public final String getCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create table if not exists ");
        sb.append(E3());
        sb.append(" (");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        for (DBConversationExtColumn dBConversationExtColumn : DBConversationExtColumn.values()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(dBConversationExtColumn.getKey());
            sb3.append(' ');
            sb3.append(dBConversationExtColumn.getType());
            sb3.append(',');
            sb2.append(StringBuilderCache.release(sb3));
        }
        sb2.append("primary key(");
        sb2.append(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append(DBConversationExtColumn.COLUMN_KEY.getKey());
        sb2.append("));");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMBaseConversationExtDao(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Map<String, Pair<Map<String, String>, Map<String, Long>>> C3(List<String> convIdList) {
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        new StringBuilder();
        String strC = O.C(E3(), ".getAllKeyValue(List)");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (convIdList.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator it = CollectionsKt___CollectionsKt.chunked(convIdList, 100).iterator();
            while (it.hasNext()) {
                linkedHashMap.putAll(D3((List) it.next()));
            }
            return linkedHashMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imb", "galkva", "java/lang/Exception", ProfileManager.VERSION);
            return MapsKt__MapsKt.emptyMap();
        } finally {
            getReportManager().reportDBCost(strC, jCurrentTimeMillis);
        }
    }

    public final void A3(List convIdList) {
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(E3());
        sb.append(".deleteAllKeyByConvIds(List)");
        String strRelease = StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (convIdList.isEmpty()) {
            return;
        }
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            try {
                iSQLiteDatabaseStartTransaction = x3().startTransaction("IMConversationExtDao_deleteAllKeyByConvId");
                for (List list : CollectionsKt___CollectionsKt.chunked(convIdList, 100)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(SplitDbIMConversationExtBaseDao.DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
                    sb2.append(" in (");
                    StringBuilder sb3 = new StringBuilder(StringBuilderCache.release(sb2));
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        sb3.append("?,");
                    }
                    sb3.deleteCharAt(sb3.length() - 1);
                    sb3.append(")");
                    x3().delete(E3(), sb3.toString(), (String[]) list.toArray(new String[0]));
                }
                x3().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationExtDao_deleteAllKeyByConvId", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imb", "delalkbcon8ids", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("IMConversationExtDao Exception when deleteAllKeyByConvId ");
                sb4.append(Log.getStackTraceString(e));
                loge(StringBuilderCache.release(sb4));
                x3().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationExtDao_deleteAllKeyByConvId", false);
            }
            getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
        } catch (Throwable th) {
            x3().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationExtDao_deleteAllKeyByConvId", true);
            getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
            throw th;
        }
    }

    public final Map<String, Pair<Map<String, String>, Map<String, Long>>> D3(List<String> list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select * from ");
        sb.append(E3());
        sb.append(" where ");
        sb.append(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
        sb.append(" in ( ");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb2.append("?,");
        }
        sb2.deleteCharAt(sb2.length() - 1);
        sb2.append(")");
        ICursor iCursorRawQuery = x3().rawQuery(sb2.toString(), (String[]) list.toArray(new String[0]));
        if (iCursorRawQuery != null) {
            int columnIndex = iCursorRawQuery.getColumnIndex(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
            int columnIndex2 = iCursorRawQuery.getColumnIndex(DBConversationExtColumn.COLUMN_KEY.getKey());
            int columnIndex3 = iCursorRawQuery.getColumnIndex(DBConversationExtColumn.COLUMN_VALUE.getKey());
            int columnIndex4 = iCursorRawQuery.getColumnIndex(DBConversationExtColumn.COLUMN_VERSION.getKey());
            HashMap map = new HashMap();
            while (iCursorRawQuery.moveToNext()) {
                String string = iCursorRawQuery.getString(columnIndex);
                String str = "";
                if (string == null) {
                    string = "";
                }
                if (!map.containsKey(string)) {
                    map.put(string, new Pair(new HashMap(), new HashMap()));
                }
                String string2 = iCursorRawQuery.getString(columnIndex2);
                if (string2 == null) {
                    string2 = "";
                }
                Object obj = map.get(string);
                Intrinsics.checkNotNull(obj);
                Object first = ((Pair) obj).getFirst();
                Intrinsics.checkNotNull(first, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                HashMap map2 = (HashMap) first;
                String string3 = iCursorRawQuery.getString(columnIndex3);
                if (string3 != null) {
                    str = string3;
                }
                map2.put(string2, str);
                Object obj2 = map.get(string);
                Intrinsics.checkNotNull(obj2);
                Object second = ((Pair) obj2).getSecond();
                Intrinsics.checkNotNull(second, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Long>");
                ((HashMap) second).put(string2, Long.valueOf(iCursorRawQuery.getLong(columnIndex4)));
            }
            iCursorRawQuery.close();
            return map;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final boolean y3(Map<String, ? extends List<ExtKeyValueVersion>> data) {
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        Map<String, String> mapEmptyMap;
        Map<String, String> first;
        Long l;
        long jLongValue;
        Map<String, Long> second;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(E3());
        sb.append(".batchInsertOrUpdate(Map)");
        String strRelease = StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (data.isEmpty()) {
            return false;
        }
        try {
            iSQLiteDatabaseStartTransaction = x3().startTransaction("IMConversationExtDao_batchInsert");
            try {
                Map<String, Pair<Map<String, String>, Map<String, Long>>> mapC3 = C3(CollectionsKt___CollectionsKt.toList(data.keySet()));
                for (Map.Entry<String, ? extends List<ExtKeyValueVersion>> entry : data.entrySet()) {
                    String key = entry.getKey();
                    List<ExtKeyValueVersion> value = entry.getValue();
                    Pair<Map<String, String>, Map<String, Long>> pair = mapC3.get(key);
                    if (pair == null || (mapEmptyMap = pair.getFirst()) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    HashMap map = new HashMap(mapEmptyMap);
                    for (ExtKeyValueVersion extKeyValueVersion : value) {
                        Pair<Map<String, String>, Map<String, Long>> pair2 = mapC3.get(key);
                        if (pair2 != null && (first = pair2.getFirst()) != null && first.containsKey(extKeyValueVersion.LIZ)) {
                            Pair<Map<String, String>, Map<String, Long>> pair3 = mapC3.get(key);
                            if (pair3 != null && (second = pair3.getSecond()) != null) {
                                l = second.get(extKeyValueVersion.LIZ);
                            } else {
                                l = null;
                            }
                            try {
                                long j = extKeyValueVersion.LIZJ;
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                if (j < jLongValue && ImSdkConversationExtOpAB.LIZ(this.imSdkContext)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("IMConversationExtDao  localVersion is ");
                                    sb2.append(l);
                                    sb2.append(", but keyValue is ");
                                    sb2.append(extKeyValueVersion);
                                    loge(StringBuilderCache.release(sb2));
                                } else {
                                    G3(key, extKeyValueVersion);
                                }
                            } catch (Exception e) {
                                e = e;
                                try {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imb", "batinsoru", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("IMConversationExtDao Exception when batchInsertOrUpdate ");
                                    sb3.append(Log.getStackTraceString(e));
                                    loge(StringBuilderCache.release(sb3));
                                    x3().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationExtDao_batchInsert", false);
                                    getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
                                    return false;
                                } catch (Throwable th) {
                                    th = th;
                                    x3().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationExtDao_batchInsert", true);
                                    getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                x3().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationExtDao_batchInsert", true);
                                getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
                                throw th;
                            }
                        } else {
                            F3(key, extKeyValueVersion);
                        }
                        map.remove(extKeyValueVersion.LIZ);
                    }
                    Set setKeySet = map.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    LJJIJIIJIL(key, CollectionsKt___CollectionsKt.toList(setKeySet));
                }
                x3().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationExtDao_batchInsert", true);
                getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
                return true;
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
            iSQLiteDatabaseStartTransaction = null;
        } catch (Throwable th4) {
            th = th4;
            iSQLiteDatabaseStartTransaction = null;
        }
    }

    public final void F3(String str, ExtKeyValueVersion extKeyValueVersion) {
        String str2 = extKeyValueVersion.LIZ;
        if (str2 != null && str2.length() != 0) {
            try {
                x3().replace(E3(), null, z3(str, extKeyValueVersion));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imb", "insint1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("IMConversationExtDao Exception when insert ");
                sb.append(Log.getStackTraceString(e));
                loge(StringBuilderCache.release(sb));
            }
        }
    }

    public final ContentValues z3(String str, ExtKeyValueVersion extKeyValueVersion) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey(), str);
        contentValues.put(DBConversationExtColumn.COLUMN_KEY.getKey(), extKeyValueVersion.LIZ);
        contentValues.put(DBConversationExtColumn.COLUMN_VALUE.getKey(), extKeyValueVersion.LIZIZ);
        contentValues.put(DBConversationExtColumn.COLUMN_VERSION.getKey(), Long.valueOf(extKeyValueVersion.LIZJ));
        return contentValues;
    }

    public final void B3(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append(" = ? and ");
                sb.append(DBConversationExtColumn.COLUMN_KEY.getKey());
                sb.append(" = ?");
                x3().delete(E3(), StringBuilderCache.release(sb), new String[]{str, str2});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imb", "delint1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMConversationExtDao Exception when deleteInternal ");
                sb2.append(Log.getStackTraceString(e));
                loge(StringBuilderCache.release(sb2));
            }
        }
    }

    public final void G3(String str, ExtKeyValueVersion extKeyValueVersion) {
        String str2;
        if (str != null && str.length() != 0 && (str2 = extKeyValueVersion.LIZ) != null && str2.length() != 0) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append(" = ? and ");
                sb.append(DBConversationExtColumn.COLUMN_KEY.getKey());
                sb.append(" = ?");
                x3().update(E3(), z3(str, extKeyValueVersion), StringBuilderCache.release(sb), new String[]{str, extKeyValueVersion.LIZ});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imb", "uint1", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMConversationExtDao Exception when insert ");
                sb2.append(Log.getStackTraceString(e));
                loge(StringBuilderCache.release(sb2));
            }
        }
    }

    public final boolean LJJIJIIJIL(String str, List<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        new StringBuilder();
        String strC = O.C(E3(), ".batchDelete(String,List)");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || keys.isEmpty()) {
            return false;
        }
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            try {
                iSQLiteDatabaseStartTransaction = x3().startTransaction("IMConversationExtDao_batchDelete");
                Iterator<String> it = keys.iterator();
                while (it.hasNext()) {
                    B3(str, it.next());
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imb", "batdel", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                loge(O.C("IMConversationExtDao Exception when batchDelete ", Log.getStackTraceString(e)));
                x3().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationExtDao_batchDelete", false);
                getReportManager().reportDBCost(strC, jCurrentTimeMillis);
                return false;
            }
        } finally {
            x3().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationExtDao_batchDelete", true);
            getReportManager().reportDBCost(strC, jCurrentTimeMillis);
        }
    }
}
