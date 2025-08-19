package com.bytedance.im.core.internal.db.splitdb.dao;

import O.O;
import android.content.ContentValues;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.db.bean.ExtKeyValueVersion;
import com.bytedance.im.core.internal.db.splitdb.proxy.BaseSingleDBProxy;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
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
public abstract class SplitDbIMConversationExtBaseDao extends SplitDbBaseDao {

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
    public SplitDbIMConversationExtBaseDao(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Map<String, Pair<Map<String, String>, Map<String, Long>>> A3(ICursor iCursor) {
        int columnIndex = iCursor.getColumnIndex(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBConversationExtColumn.COLUMN_KEY.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBConversationExtColumn.COLUMN_VALUE.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBConversationExtColumn.COLUMN_VERSION.getKey());
        HashMap map = new HashMap();
        while (iCursor.moveToNext()) {
            String string = iCursor.getString(columnIndex);
            String str = "";
            if (string == null) {
                string = "";
            }
            if (!map.containsKey(string)) {
                map.put(string, new Pair(new HashMap(), new HashMap()));
            }
            String string2 = iCursor.getString(columnIndex2);
            if (string2 == null) {
                string2 = "";
            }
            Object obj = map.get(string);
            Intrinsics.checkNotNull(obj);
            Object first = ((Pair) obj).getFirst();
            Intrinsics.checkNotNull(first, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
            HashMap map2 = (HashMap) first;
            String string3 = iCursor.getString(columnIndex3);
            if (string3 != null) {
                str = string3;
            }
            map2.put(string2, str);
            Object obj2 = map.get(string);
            Intrinsics.checkNotNull(obj2);
            Object second = ((Pair) obj2).getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.Long>");
            ((HashMap) second).put(string2, Long.valueOf(iCursor.getLong(columnIndex4)));
        }
        return map;
    }

    public final void B3(List convIdList) {
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(E3());
        sb.append(".deleteAllKeyByConvIds(List)");
        String strRelease = StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = (ArrayList) convIdList;
        if (arrayList.isEmpty()) {
            return;
        }
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        try {
            try {
                iSQLiteDatabaseT3 = h3().t3("IMConversationExtDao_deleteAllKeyByConvId");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
                sb2.append(" in (");
                StringBuilder sb3 = new StringBuilder(StringBuilderCache.release(sb2));
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb3.append("?,");
                }
                sb3.deleteCharAt(sb3.length() - 1);
                sb3.append(")");
                h3().delete(E3(), sb3.toString(), (String[]) convIdList.toArray(new String[0]));
                h3().j3(iSQLiteDatabaseT3, "IMConversationExtDao_deleteAllKeyByConvId", true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl10", "delalkbcon8ids", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("IMConversationExtDao Exception when deleteAllKeyByConvId ");
                sb4.append(Log.getStackTraceString(e));
                loge(StringBuilderCache.release(sb4));
                h3().j3(iSQLiteDatabaseT3, "IMConversationExtDao_deleteAllKeyByConvId", false);
            }
            getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
        } catch (Throwable th) {
            h3().j3(iSQLiteDatabaseT3, "IMConversationExtDao_deleteAllKeyByConvId", true);
            getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
            throw th;
        }
    }

    public final Map<String, Pair<Map<String, String>, Map<String, Long>>> D3(List<String> convIdList) {
        Map<String, Pair<Map<String, String>, Map<String, Long>>> mapEmptyMap;
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(E3());
        sb.append(".getAllKeyValue(List)");
        String strRelease = StringBuilderCache.release(sb);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (convIdList.isEmpty()) {
                return MapsKt__MapsKt.emptyMap();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("select * from ");
            sb2.append(E3());
            sb2.append(" where ");
            sb2.append(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
            sb2.append(" in ( ");
            StringBuilder sb3 = new StringBuilder(StringBuilderCache.release(sb2));
            int size = convIdList.size();
            for (int i = 0; i < size; i++) {
                sb3.append("?,");
            }
            sb3.deleteCharAt(sb3.length() - 1);
            sb3.append(")");
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb3.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, (String[]) convIdList.toArray(new String[0]));
            if (iCursorX3 != null) {
                mapEmptyMap = A3(iCursorX3);
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            if (iCursorX3 != null) {
                iCursorX3.close();
            }
            return mapEmptyMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl10", "galkva", "java/lang/Exception", ProfileManager.VERSION);
            return MapsKt__MapsKt.emptyMap();
        } finally {
            getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
        }
    }

    public final boolean y3(Map<String, ? extends List<ExtKeyValueVersion>> data) {
        ISQLiteDatabase iSQLiteDatabaseT3;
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
        HashMap map = (HashMap) data;
        if (map.isEmpty()) {
            return false;
        }
        boolean z = true;
        try {
            iSQLiteDatabaseT3 = h3().t3("IMConversationExtDao_batchInsert");
            try {
                Map<String, Pair<Map<String, String>, Map<String, Long>>> mapD3 = D3(CollectionsKt___CollectionsKt.toList(map.keySet()));
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    List<ExtKeyValueVersion> list = (List) entry.getValue();
                    Pair<Map<String, String>, Map<String, Long>> pair = mapD3.get(str);
                    if (pair == null || (mapEmptyMap = pair.getFirst()) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    HashMap map2 = new HashMap(mapEmptyMap);
                    for (ExtKeyValueVersion extKeyValueVersion : list) {
                        Pair<Map<String, String>, Map<String, Long>> pair2 = mapD3.get(str);
                        if (pair2 != null && (first = pair2.getFirst()) != null && first.containsKey(extKeyValueVersion.LIZ) == z) {
                            Pair<Map<String, String>, Map<String, Long>> pair3 = mapD3.get(str);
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
                                    sb2.append("IMConversationExtDao split localVersion is ");
                                    sb2.append(l);
                                    sb2.append(", but keyValue is ");
                                    sb2.append(extKeyValueVersion);
                                    loge(StringBuilderCache.release(sb2));
                                } else {
                                    G3(str, extKeyValueVersion);
                                }
                            } catch (Exception e) {
                                e = e;
                                try {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl10", "batinsoru", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("IMConversationExtDao Exception when batchInsertOrUpdate ");
                                    sb3.append(Log.getStackTraceString(e));
                                    loge(StringBuilderCache.release(sb3));
                                    h3().j3(iSQLiteDatabaseT3, "IMConversationExtDao_batchInsert", false);
                                    getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
                                    return false;
                                } catch (Throwable th) {
                                    th = th;
                                    h3().j3(iSQLiteDatabaseT3, "IMConversationExtDao_batchInsert", true);
                                    getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                h3().j3(iSQLiteDatabaseT3, "IMConversationExtDao_batchInsert", true);
                                getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
                                throw th;
                            }
                        } else {
                            F3(str, extKeyValueVersion);
                        }
                        map2.remove(extKeyValueVersion.LIZ);
                        z = true;
                    }
                    Set setKeySet = map2.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    LJJIJIIJIL(str, CollectionsKt___CollectionsKt.toList(setKeySet));
                    z = true;
                }
                h3().j3(iSQLiteDatabaseT3, "IMConversationExtDao_batchInsert", z);
                getReportManager().reportDBCost(strRelease, jCurrentTimeMillis);
                return true;
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e3) {
            e = e3;
            iSQLiteDatabaseT3 = null;
        } catch (Throwable th4) {
            th = th4;
            iSQLiteDatabaseT3 = null;
        }
    }

    public final void F3(String str, ExtKeyValueVersion extKeyValueVersion) {
        String str2 = extKeyValueVersion.LIZ;
        if (str2 != null && str2.length() != 0) {
            try {
                BaseSingleDBProxy.w3(h3(), E3(), z3(str, extKeyValueVersion));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl10", "insint1", "java/lang/Exception", ProfileManager.VERSION);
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

    public final void C3(String str, String str2) {
        if (str2 != null && str2.length() != 0) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(DBConversationExtColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append(" = ? and ");
                sb.append(DBConversationExtColumn.COLUMN_KEY.getKey());
                sb.append(" = ?");
                h3().delete(E3(), StringBuilderCache.release(sb), new String[]{str, str2});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl10", "delint1", "java/lang/Exception", ProfileManager.VERSION);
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
                h3().update(E3(), z3(str, extKeyValueVersion), StringBuilderCache.release(sb), new String[]{str, extKeyValueVersion.LIZ});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl10", "uint1", "java/lang/Exception", ProfileManager.VERSION);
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
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        try {
            try {
                iSQLiteDatabaseT3 = h3().t3("IMConversationExtDao_batchDelete");
                Iterator<String> it = keys.iterator();
                while (it.hasNext()) {
                    C3(str, it.next());
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl10", "batdel", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                loge(O.C("IMConversationExtDao Exception when batchDelete ", Log.getStackTraceString(e)));
                h3().j3(iSQLiteDatabaseT3, "IMConversationExtDao_batchDelete", false);
                getReportManager().reportDBCost(strC, jCurrentTimeMillis);
                return false;
            }
        } finally {
            h3().j3(iSQLiteDatabaseT3, "IMConversationExtDao_batchDelete", true);
            getReportManager().reportDBCost(strC, jCurrentTimeMillis);
        }
    }
}
