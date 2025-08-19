package com.bytedance.im.core.customer_box.db.dao;

import X.C20405914mE;
import X.InterfaceC20413314nQ;
import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.customer_box.db.CSBDaoProvider;
import com.bytedance.im.core.customer_box.db.dao.CSBMsgDao;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.splitdb.proxy.BaseSingleDBProxy;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS160S0400000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBConversationDao extends CSBDaoProvider {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBCSBConversationColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBCSBConversationColumn[] $VALUES;
        public static final DBCSBConversationColumn COLUMN_BADGE_COUNT;
        public static final DBCSBConversationColumn COLUMN_BUSINESS_ID;
        public static final DBCSBConversationColumn COLUMN_CONVERSATION_ID;
        public static final DBCSBConversationColumn COLUMN_CONVERSATION_SHORT_ID;
        public static final DBCSBConversationColumn COLUMN_COUNT_STATUS;
        public static final DBCSBConversationColumn COLUMN_EXT;
        public static final DBCSBConversationColumn COLUMN_IMPORTANT_BADGE_COUNT;
        public static final DBCSBConversationColumn COLUMN_INBOX_TYPE;
        public static final DBCSBConversationColumn COLUMN_LAST_MSG_SERVER_ID;
        public static final DBCSBConversationColumn COLUMN_MIN_INDEX;
        public static final DBCSBConversationColumn COLUMN_READ_BADGE_COUNT;
        public static final DBCSBConversationColumn COLUMN_READ_IMPORTANT_BADGE_COUNT;
        public static final DBCSBConversationColumn COLUMN_SORT_ORDER;
        public static final DBCSBConversationColumn COLUMN_STATUS;
        public static final DBCSBConversationColumn COLUMN_TYPE;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBCSBConversationColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBCSBConversationColumn[] values() {
            return (DBCSBConversationColumn[]) $VALUES.clone();
        }

        static {
            DBCSBConversationColumn dBCSBConversationColumn = new DBCSBConversationColumn("COLUMN_BUSINESS_ID", 0, "business_id", "INTEGER");
            COLUMN_BUSINESS_ID = dBCSBConversationColumn;
            DBCSBConversationColumn dBCSBConversationColumn2 = new DBCSBConversationColumn("COLUMN_CONVERSATION_ID", 1, "conversation_id", "TEXT NOT NULL");
            COLUMN_CONVERSATION_ID = dBCSBConversationColumn2;
            DBCSBConversationColumn dBCSBConversationColumn3 = new DBCSBConversationColumn("COLUMN_INBOX_TYPE", 2, "inbox_type", "INTEGER");
            COLUMN_INBOX_TYPE = dBCSBConversationColumn3;
            DBCSBConversationColumn dBCSBConversationColumn4 = new DBCSBConversationColumn("COLUMN_CONVERSATION_SHORT_ID", 3, "conversation_short_id", "BIGINT");
            COLUMN_CONVERSATION_SHORT_ID = dBCSBConversationColumn4;
            DBCSBConversationColumn dBCSBConversationColumn5 = new DBCSBConversationColumn("COLUMN_TYPE", 4, "type", "INTEGER");
            COLUMN_TYPE = dBCSBConversationColumn5;
            DBCSBConversationColumn dBCSBConversationColumn6 = new DBCSBConversationColumn("COLUMN_BADGE_COUNT", 5, "badge_count", "INTEGER");
            COLUMN_BADGE_COUNT = dBCSBConversationColumn6;
            DBCSBConversationColumn dBCSBConversationColumn7 = new DBCSBConversationColumn("COLUMN_READ_BADGE_COUNT", 6, "read_badge_count", "INTEGER");
            COLUMN_READ_BADGE_COUNT = dBCSBConversationColumn7;
            DBCSBConversationColumn dBCSBConversationColumn8 = new DBCSBConversationColumn("COLUMN_IMPORTANT_BADGE_COUNT", 7, "important_badge_count", "INTEGER");
            COLUMN_IMPORTANT_BADGE_COUNT = dBCSBConversationColumn8;
            DBCSBConversationColumn dBCSBConversationColumn9 = new DBCSBConversationColumn("COLUMN_READ_IMPORTANT_BADGE_COUNT", 8, "read_important_badge_count", "INTEGER");
            COLUMN_READ_IMPORTANT_BADGE_COUNT = dBCSBConversationColumn9;
            DBCSBConversationColumn dBCSBConversationColumn10 = new DBCSBConversationColumn("COLUMN_SORT_ORDER", 9, "sort_order", "BIGINT");
            COLUMN_SORT_ORDER = dBCSBConversationColumn10;
            DBCSBConversationColumn dBCSBConversationColumn11 = new DBCSBConversationColumn("COLUMN_MIN_INDEX", 10, "min_index", "BIGINT");
            COLUMN_MIN_INDEX = dBCSBConversationColumn11;
            DBCSBConversationColumn dBCSBConversationColumn12 = new DBCSBConversationColumn("COLUMN_LAST_MSG_SERVER_ID", 11, "last_msg_server_id", "BIGINT");
            COLUMN_LAST_MSG_SERVER_ID = dBCSBConversationColumn12;
            DBCSBConversationColumn dBCSBConversationColumn13 = new DBCSBConversationColumn("COLUMN_COUNT_STATUS", 12, "count_status", "INTEGER");
            COLUMN_COUNT_STATUS = dBCSBConversationColumn13;
            DBCSBConversationColumn dBCSBConversationColumn14 = new DBCSBConversationColumn("COLUMN_STATUS", 13, "status", "INTEGER");
            COLUMN_STATUS = dBCSBConversationColumn14;
            DBCSBConversationColumn dBCSBConversationColumn15 = new DBCSBConversationColumn("COLUMN_EXT", 14, "ext", "TEXT");
            COLUMN_EXT = dBCSBConversationColumn15;
            DBCSBConversationColumn[] dBCSBConversationColumnArr = {dBCSBConversationColumn, dBCSBConversationColumn2, dBCSBConversationColumn3, dBCSBConversationColumn4, dBCSBConversationColumn5, dBCSBConversationColumn6, dBCSBConversationColumn7, dBCSBConversationColumn8, dBCSBConversationColumn9, dBCSBConversationColumn10, dBCSBConversationColumn11, dBCSBConversationColumn12, dBCSBConversationColumn13, dBCSBConversationColumn14, dBCSBConversationColumn15};
            $VALUES = dBCSBConversationColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBCSBConversationColumnArr);
        }

        public static DBCSBConversationColumn valueOf(String str) {
            return (DBCSBConversationColumn) Enum.valueOf(DBCSBConversationColumn.class, str);
        }

        public DBCSBConversationColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final TableSchema getTableSchema() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DBCSBConversationColumn dBCSBConversationColumn : DBCSBConversationColumn.getEntries()) {
            linkedHashMap.put(dBCSBConversationColumn.getKey(), new ColumnSchema(dBCSBConversationColumn.getKey(), "csb_conversation", dBCSBConversationColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        DBCSBConversationColumn dBCSBConversationColumn2 = DBCSBConversationColumn.COLUMN_CONVERSATION_ID;
        DBCSBConversationColumn dBCSBConversationColumn3 = DBCSBConversationColumn.COLUMN_BUSINESS_ID;
        DBCSBConversationColumn dBCSBConversationColumn4 = DBCSBConversationColumn.COLUMN_INBOX_TYPE;
        linkedHashMap2.put("index_conv_id", new IndexSchema("index_conv_id", "csb_conversation", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{dBCSBConversationColumn2.getKey(), dBCSBConversationColumn3.getKey(), dBCSBConversationColumn4.getKey()})));
        linkedHashMap2.put("index_inbox_business", new IndexSchema("index_inbox_business", "csb_conversation", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{dBCSBConversationColumn4.getKey(), dBCSBConversationColumn3.getKey()})));
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(DBCSBConversationColumn.getEntries(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS399S0000000_41.get$arr$(16), 30, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRIMARY KEY (");
        sb.append(dBCSBConversationColumn3.getKey());
        sb.append(',');
        sb.append(dBCSBConversationColumn2.getKey());
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE TABLE IF NOT EXISTS csb_conversation(");
        sb2.append(strJoinToString$default);
        sb2.append(", ");
        sb2.append(strRelease);
        sb2.append(')');
        return new TableSchema("csb_conversation", linkedHashMap, linkedHashMap2, mapEmptyMap, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBConversationDao(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void m3(BusinessBoxType boxType, List params) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ((Boolean) h3().u3("insertOrUpdateCSBConversations", new ALambdaS160S0400000_41(params, (List<CSBConversationModel>) new ContentValues(), (ContentValues) boxType, (BusinessBoxType) this, (CSBConversationDao) 0))).booleanValue();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBConversationDao", "insertOrUpdateCSBConversations", "java/lang/Throwable", ProfileManager.VERSION);
                InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
                if (cSBBoxBridge != null) {
                    C20405914mE.LIZIZ(cSBBoxBridge, "insertOrUpdateCSBConversations error", th, 4);
                }
            } finally {
                getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "insertOrUpdateCSBConversations", null);
            }
        }
    }

    public final void k3(BusinessBoxType boxType, List conversationIds) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
        List listChunked = CollectionsKt___CollectionsKt.chunked(conversationIds, 100);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Iterator it = listChunked.iterator();
            while (it.hasNext()) {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default((List) it.next(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (CSBConversationDao$deleteConversations$1$ids$1) new Function1<String, CharSequence>() { // from class: com.bytedance.im.core.customer_box.db.dao.CSBConversationDao$deleteConversations$1$ids$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                        String id = str;
                        Intrinsics.checkNotNullParameter(id, "id");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('\'');
                        sb.append(id);
                        sb.append('\'');
                        return StringBuilderCache.release(sb);
                    }
                }, 30, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(DBCSBConversationColumn.COLUMN_BUSINESS_ID.getKey());
                sb.append('=');
                sb.append(boxType.LIZ);
                sb.append(" AND ");
                sb.append(DBCSBConversationColumn.COLUMN_INBOX_TYPE.getKey());
                sb.append('=');
                sb.append(boxType.LIZIZ);
                sb.append(" AND ");
                sb.append(DBCSBConversationColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append(" IN(");
                sb.append(strJoinToString$default);
                sb.append(')');
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DELETE FROM csb_conversation WHERE ");
                sb2.append(strRelease);
                BaseSingleDBProxy.v3(h3(), StringBuilderCache.release(sb2));
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBConversationDao", "deleteConversations", "java/lang/Throwable", ProfileManager.VERSION);
                InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
                if (cSBBoxBridge != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("deleteBoxConversations");
                    sb3.append(" error");
                    C20405914mE.LIZIZ(cSBBoxBridge, StringBuilderCache.release(sb3), th, 4);
                }
            } finally {
                getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "deleteBoxConversations", null);
            }
        }
    }

    public final List<CSBConversationModel> l3(BusinessBoxType boxType, List<String> conversationIds) {
        ICursor iCursorX3;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
        if (((ArrayList) conversationIds).isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        List listChunked = CollectionsKt___CollectionsKt.chunked(conversationIds, 100);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default((List) it.next(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (CSBConversationDao$getCSBConversations$1$values$1) new Function1<String, CharSequence>() { // from class: com.bytedance.im.core.customer_box.db.dao.CSBConversationDao$getCSBConversations$1$values$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                    String id = str;
                    Intrinsics.checkNotNullParameter(id, "id");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('\'');
                    sb.append(id);
                    sb.append('\'');
                    return StringBuilderCache.release(sb);
                }
            }, 30, null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT * FROM csb_conversation WHERE ");
            sb.append(DBCSBConversationColumn.COLUMN_CONVERSATION_ID.getKey());
            sb.append(" IN (");
            sb.append(strJoinToString$default);
            sb.append(") AND ");
            sb.append(DBCSBConversationColumn.COLUMN_BUSINESS_ID.getKey());
            sb.append("=? AND ");
            sb.append(DBCSBConversationColumn.COLUMN_INBOX_TYPE.getKey());
            sb.append("=?");
            try {
                CSBConversationDao cSBConversationDao = this;
                iCursorX3 = cSBConversationDao.h3().x3(StringBuilderCache.release(sb), false, new String[]{String.valueOf(boxType.LIZ), String.valueOf(boxType.LIZIZ)});
                if (iCursorX3 != null) {
                    try {
                        arrayList.addAll(cSBConversationDao.j3(boxType, iCursorX3));
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBConversationDao", "getCSBConversations", "java/lang/Throwable", ProfileManager.VERSION);
                            InterfaceC20413314nQ cSBBoxBridge = cSBConversationDao.getBridge().getCSBBoxBridge();
                            if (cSBBoxBridge != null) {
                                C20405914mE.LIZIZ(cSBBoxBridge, "getCSBConversaions error", th, 4);
                            }
                        } finally {
                            cSBConversationDao.h3().close(iCursorX3);
                            cSBConversationDao.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "getCSBConversaions", null);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                iCursorX3 = null;
            }
        }
        return arrayList;
    }

    public final List<String> n3(BusinessBoxType boxType, List<String> keepConversationIds) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(keepConversationIds, "keepConversationIds");
        List listChunked = CollectionsKt___CollectionsKt.chunked(keepConversationIds, 100);
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = listChunked.iterator();
        while (true) {
            ICursor iCursorX3 = null;
            if (it.hasNext()) {
                try {
                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default((List) it.next(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (CSBConversationDao$queryUselessConversationIds$1$ids$1) new Function1<String, CharSequence>() { // from class: com.bytedance.im.core.customer_box.db.dao.CSBConversationDao$queryUselessConversationIds$1$ids$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                            String id = str;
                            Intrinsics.checkNotNullParameter(id, "id");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('\'');
                            sb.append(id);
                            sb.append('\'');
                            return StringBuilderCache.release(sb);
                        }
                    }, 30, null);
                    StringBuilder sb = StringBuilderCache.get();
                    DBCSBConversationColumn dBCSBConversationColumn = DBCSBConversationColumn.COLUMN_CONVERSATION_ID;
                    sb.append(dBCSBConversationColumn.getKey());
                    sb.append(" NOT IN (");
                    sb.append(strJoinToString$default);
                    sb.append(") AND ");
                    sb.append(DBCSBConversationColumn.COLUMN_BUSINESS_ID.getKey());
                    sb.append('=');
                    sb.append(boxType.LIZ);
                    sb.append(" AND ");
                    sb.append(DBCSBConversationColumn.COLUMN_INBOX_TYPE.getKey());
                    sb.append('=');
                    sb.append(boxType.LIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SELECT ");
                    sb2.append(dBCSBConversationColumn.getKey());
                    sb2.append(" FROM csb_conversation WHERE ");
                    sb2.append(strRelease);
                    iCursorX3 = h3().x3(StringBuilderCache.release(sb2), false, null);
                    if (iCursorX3 != null && iCursorX3.moveToNext()) {
                        String string = iCursorX3.getString(iCursorX3.getColumnIndex(dBCSBConversationColumn.getKey()));
                        if (string == null) {
                            string = "";
                        }
                        arrayList.add(string);
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            } else {
                getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "CSBConversationDao.queryUselessConversationIds", null);
                return arrayList;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    public final List<CSBConversationModel> j3(BusinessBoxType boxType, ICursor iCursor) {
        ?? arrayList;
        boolean z;
        ArrayList arrayList2 = new ArrayList();
        int columnIndex = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_CONVERSATION_SHORT_ID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_TYPE.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_BADGE_COUNT.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_READ_BADGE_COUNT.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_IMPORTANT_BADGE_COUNT.getKey());
        int columnIndex7 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_READ_IMPORTANT_BADGE_COUNT.getKey());
        int columnIndex8 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_SORT_ORDER.getKey());
        int columnIndex9 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_MIN_INDEX.getKey());
        int columnIndex10 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_LAST_MSG_SERVER_ID.getKey());
        int columnIndex11 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_COUNT_STATUS.getKey());
        int columnIndex12 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_STATUS.getKey());
        int columnIndex13 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_EXT.getKey());
        int columnIndex14 = iCursor.getColumnIndex(DBCSBConversationColumn.COLUMN_INBOX_TYPE.getKey());
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (iCursor.moveToNext()) {
            CSBConversationModel cSBConversationModel = new CSBConversationModel();
            String string = iCursor.getString(columnIndex);
            if (string == null) {
                string = "";
            }
            cSBConversationModel.LIZ = string;
            cSBConversationModel.LIZJ = iCursor.getLong(columnIndex2);
            cSBConversationModel.LIZIZ = iCursor.getInt(columnIndex3);
            cSBConversationModel.LIZLLL = iCursor.getInt(columnIndex4);
            cSBConversationModel.LJ = iCursor.getInt(columnIndex5);
            cSBConversationModel.LJFF = iCursor.getInt(columnIndex6);
            cSBConversationModel.LJI = iCursor.getInt(columnIndex7);
            cSBConversationModel.LJIIJ = iCursor.getLong(columnIndex8);
            cSBConversationModel.LJII = iCursor.getLong(columnIndex9);
            arrayList3.add(Long.valueOf(iCursor.getLong(columnIndex10)));
            cSBConversationModel.LJIIIIZZ = iCursor.getInt(columnIndex11);
            cSBConversationModel.LJIIIZ = iCursor.getInt(columnIndex12);
            iCursor.getInt(columnIndex14);
            String string2 = iCursor.getString(columnIndex13);
            if (string2 != null && string2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    cSBConversationModel.LJIIL = GsonUtil.convertMap(string2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.customer_box.db.da.CSBConversationDao", "buli", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge != null) {
                        C20405914mE.LIZIZ(cSBBoxBridge, "covert csb conversation ext error", e, 4);
                    }
                }
            }
            arrayList2.add(cSBConversationModel);
            linkedHashMap.put(cSBConversationModel.LIZ, cSBConversationModel);
        }
        CSBMsgDao cSBMsgDaoI3 = i3();
        cSBMsgDaoI3.getClass();
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        if (arrayList3.isEmpty()) {
            arrayList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            arrayList = new ArrayList();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = CollectionsKt___CollectionsKt.chunked(arrayList3, 100).iterator();
            while (it.hasNext()) {
                ICursor iCursorX3 = null;
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default((List) it.next(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT * FROM csb_msg WHERE ");
                sb.append(CSBMsgDao.DBCSBMsgColumn.COLUMN_SERVER_ID.getKey());
                sb.append(" IN (");
                sb.append(strJoinToString$default);
                sb.append(") AND ");
                sb.append(CSBMsgDao.DBCSBMsgColumn.COLUMN_BUSINESS_ID.getKey());
                sb.append('=');
                sb.append(boxType.LIZ);
                sb.append(" AND ");
                sb.append(CSBMsgDao.DBCSBMsgColumn.COLUMN_INBOX_TYPE.getKey());
                sb.append('=');
                sb.append(boxType.LIZIZ);
                try {
                    iCursorX3 = cSBMsgDaoI3.h3().x3(StringBuilderCache.release(sb), false, null);
                    if (iCursorX3 != null) {
                        try {
                            arrayList.addAll(cSBMsgDaoI3.j3(iCursorX3));
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBMsgDao", "queryCSBMsgs", "java/lang/Throwable", ProfileManager.VERSION);
                                InterfaceC20413314nQ cSBBoxBridge2 = cSBMsgDaoI3.getBridge().getCSBBoxBridge();
                                if (cSBBoxBridge2 != null) {
                                    C20405914mE.LIZIZ(cSBBoxBridge2, "queryCSBMsgs error", th, 4);
                                }
                            } finally {
                                cSBMsgDaoI3.h3().close(iCursorX3);
                                cSBMsgDaoI3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "queryCSBMsgs", null);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        }
        for (CSBMessageModel cSBMessageModel : arrayList) {
            CSBConversationModel cSBConversationModel2 = (CSBConversationModel) linkedHashMap.get(cSBMessageModel.LIZJ);
            if (cSBConversationModel2 != null) {
                cSBConversationModel2.LJIIJJI = cSBMessageModel;
            }
        }
        return arrayList2;
    }
}
