package com.bytedance.im.core.customer_box.db.dao;

import X.C20405914mE;
import X.InterfaceC20413314nQ;
import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.customer_box.db.CSBDaoProvider;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.splitdb.proxy.BaseSingleDBProxy;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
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
public final class CSBMsgDao extends CSBDaoProvider {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBCSBMsgColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBCSBMsgColumn[] $VALUES;
        public static final DBCSBMsgColumn COLUMN_BUSINESS_ID;
        public static final DBCSBMsgColumn COLUMN_CONTENT;
        public static final DBCSBMsgColumn COLUMN_CONVERSATION_ID;
        public static final DBCSBMsgColumn COLUMN_CREATE_TIME;
        public static final DBCSBMsgColumn COLUMN_EXT;
        public static final DBCSBMsgColumn COLUMN_INBOX_TYPE;
        public static final DBCSBMsgColumn COLUMN_INDEX;
        public static final DBCSBMsgColumn COLUMN_SERVER_ID;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBCSBMsgColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBCSBMsgColumn[] values() {
            return (DBCSBMsgColumn[]) $VALUES.clone();
        }

        static {
            DBCSBMsgColumn dBCSBMsgColumn = new DBCSBMsgColumn("COLUMN_CONVERSATION_ID", 0, "conversation_id", "TEXT");
            COLUMN_CONVERSATION_ID = dBCSBMsgColumn;
            DBCSBMsgColumn dBCSBMsgColumn2 = new DBCSBMsgColumn("COLUMN_SERVER_ID", 1, "server_id", "BIGINT NOT NULL");
            COLUMN_SERVER_ID = dBCSBMsgColumn2;
            DBCSBMsgColumn dBCSBMsgColumn3 = new DBCSBMsgColumn("COLUMN_BUSINESS_ID", 2, "business_id", "INTEGER NOT NULL");
            COLUMN_BUSINESS_ID = dBCSBMsgColumn3;
            DBCSBMsgColumn dBCSBMsgColumn4 = new DBCSBMsgColumn("COLUMN_INBOX_TYPE", 3, "inbox_type", "INTEGER");
            COLUMN_INBOX_TYPE = dBCSBMsgColumn4;
            DBCSBMsgColumn dBCSBMsgColumn5 = new DBCSBMsgColumn("COLUMN_INDEX", 4, "index_in_conversation", "BIGINT");
            COLUMN_INDEX = dBCSBMsgColumn5;
            DBCSBMsgColumn dBCSBMsgColumn6 = new DBCSBMsgColumn("COLUMN_CREATE_TIME", 5, "create_time", "BIGINT");
            COLUMN_CREATE_TIME = dBCSBMsgColumn6;
            DBCSBMsgColumn dBCSBMsgColumn7 = new DBCSBMsgColumn("COLUMN_CONTENT", 6, MiPushMessage.KEY_CONTENT, "TEXT");
            COLUMN_CONTENT = dBCSBMsgColumn7;
            DBCSBMsgColumn dBCSBMsgColumn8 = new DBCSBMsgColumn("COLUMN_EXT", 7, "ext", "TEXT");
            COLUMN_EXT = dBCSBMsgColumn8;
            DBCSBMsgColumn[] dBCSBMsgColumnArr = {dBCSBMsgColumn, dBCSBMsgColumn2, dBCSBMsgColumn3, dBCSBMsgColumn4, dBCSBMsgColumn5, dBCSBMsgColumn6, dBCSBMsgColumn7, dBCSBMsgColumn8};
            $VALUES = dBCSBMsgColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBCSBMsgColumnArr);
        }

        public static DBCSBMsgColumn valueOf(String str) {
            return (DBCSBMsgColumn) Enum.valueOf(DBCSBMsgColumn.class, str);
        }

        public DBCSBMsgColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final TableSchema getTableSchema() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DBCSBMsgColumn dBCSBMsgColumn : DBCSBMsgColumn.getEntries()) {
            linkedHashMap.put(dBCSBMsgColumn.getKey(), new ColumnSchema(dBCSBMsgColumn.getKey(), "csb_msg", dBCSBMsgColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        DBCSBMsgColumn dBCSBMsgColumn2 = DBCSBMsgColumn.COLUMN_CONVERSATION_ID;
        DBCSBMsgColumn dBCSBMsgColumn3 = DBCSBMsgColumn.COLUMN_BUSINESS_ID;
        DBCSBMsgColumn dBCSBMsgColumn4 = DBCSBMsgColumn.COLUMN_INBOX_TYPE;
        linkedHashMap2.put("index_conversation_id", new IndexSchema("index_conversation_id", "csb_msg", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{dBCSBMsgColumn2.getKey(), dBCSBMsgColumn3.getKey(), dBCSBMsgColumn4.getKey()})));
        linkedHashMap2.put("index_conv_id_msg_id_biz", new IndexSchema("index_conv_id_msg_id_biz", "csb_msg", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{dBCSBMsgColumn3.getKey(), dBCSBMsgColumn4.getKey(), DBCSBMsgColumn.COLUMN_SERVER_ID.getKey()})));
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(DBCSBMsgColumn.getEntries(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS399S0000000_41.get$arr$(17), 30, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PRIMARY KEY (");
        sb.append(dBCSBMsgColumn3.getKey());
        sb.append(", ");
        sb.append(dBCSBMsgColumn2.getKey());
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE TABLE IF NOT EXISTS csb_msg (");
        sb2.append(strJoinToString$default);
        sb2.append(", ");
        sb2.append(strRelease);
        sb2.append(')');
        return new TableSchema("csb_msg", linkedHashMap, linkedHashMap2, MapsKt__MapsKt.emptyMap(), StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBMsgDao(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final List<CSBMessageModel> j3(ICursor iCursor) {
        boolean z;
        int columnIndex = iCursor.getColumnIndex(DBCSBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBCSBMsgColumn.COLUMN_SERVER_ID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBCSBMsgColumn.COLUMN_INDEX.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBCSBMsgColumn.COLUMN_CONTENT.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBCSBMsgColumn.COLUMN_CREATE_TIME.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBCSBMsgColumn.COLUMN_EXT.getKey());
        ArrayList arrayList = new ArrayList();
        while (iCursor.moveToNext()) {
            CSBMessageModel cSBMessageModel = new CSBMessageModel();
            String string = iCursor.getString(columnIndex);
            String str = "";
            if (string == null) {
                string = "";
            }
            cSBMessageModel.LIZJ = string;
            cSBMessageModel.LIZIZ = iCursor.getLong(columnIndex2);
            cSBMessageModel.LIZ = iCursor.getLong(columnIndex3);
            String string2 = iCursor.getString(columnIndex4);
            if (string2 != null) {
                str = string2;
            }
            cSBMessageModel.LJ = str;
            cSBMessageModel.LIZLLL = iCursor.getLong(columnIndex5);
            String string3 = iCursor.getString(columnIndex6);
            if (string3 != null && string3.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    cSBMessageModel.LJFF = GsonUtil.convertMap(string3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.customer_box.db.da.CSBMsgDao", "buli", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
                    if (cSBBoxBridge != null) {
                        C20405914mE.LIZIZ(cSBBoxBridge, "parse csb msg ext error", e, 4);
                    }
                }
            }
            arrayList.add(cSBMessageModel);
        }
        return arrayList;
    }

    public final boolean m3(BusinessBoxType boxType, List<CSBMessageModel> data) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.isEmpty()) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            return ((Boolean) h3().u3("insertOrUpdateCSBMessages", new ALambdaS160S0400000_41((List) data, (List<CSBMessageModel>) this, (CSBMsgDao) new ContentValues(), (ContentValues) boxType, (BusinessBoxType) 1))).booleanValue();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBMsgDao", "insertOrUpdateCSBMessages", "java/lang/Throwable", ProfileManager.VERSION);
                InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
                if (cSBBoxBridge != null) {
                    C20405914mE.LIZIZ(cSBBoxBridge, "insertOrUpdateCSBMessages error", th, 4);
                }
                getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "insertOrUpdateCSBMessages", null);
                return false;
            } finally {
                getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "insertOrUpdateCSBMessages", null);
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
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default((List) it.next(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (CSBMsgDao$deleteConversationMsg$1$ids$1) new Function1<String, CharSequence>() { // from class: com.bytedance.im.core.customer_box.db.dao.CSBMsgDao$deleteConversationMsg$1$ids$1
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
                sb.append(DBCSBMsgColumn.COLUMN_BUSINESS_ID.getKey());
                sb.append('=');
                sb.append(boxType.LIZ);
                sb.append(" AND ");
                sb.append(DBCSBMsgColumn.COLUMN_INBOX_TYPE.getKey());
                sb.append('=');
                sb.append(boxType.LIZIZ);
                sb.append(" AND ");
                sb.append(DBCSBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append(" IN(");
                sb.append(strJoinToString$default);
                sb.append(')');
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DELETE FROM csb_msg WHERE ");
                sb2.append(strRelease);
                BaseSingleDBProxy.v3(h3(), StringBuilderCache.release(sb2));
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBMsgDao", "deleteConversationMsg", "java/lang/Throwable", ProfileManager.VERSION);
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

    public final CSBMessageModel l3(BusinessBoxType boxType, String conversationId) {
        ICursor iCursorX3;
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT * FROM csb_msg WHERE ");
            sb.append(DBCSBMsgColumn.COLUMN_BUSINESS_ID.getKey());
            sb.append("=? AND ");
            sb.append(DBCSBMsgColumn.COLUMN_INBOX_TYPE.getKey());
            sb.append("=? AND ");
            sb.append(DBCSBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb.append("=? LIMIT 1");
            iCursorX3 = h3().x3(StringBuilderCache.release(sb), false, new String[]{String.valueOf(boxType.LIZ), String.valueOf(boxType.LIZIZ), conversationId});
            if (iCursorX3 != null) {
                try {
                    return (CSBMessageModel) CollectionsKt___CollectionsKt.firstOrNull((List) j3(iCursorX3));
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.customer_box.db.da.CSBMsgDao", "getLastMsg", "java/lang/Throwable", ProfileManager.VERSION);
                        InterfaceC20413314nQ cSBBoxBridge = getBridge().getCSBBoxBridge();
                        if (cSBBoxBridge != null) {
                            C20405914mE.LIZIZ(cSBBoxBridge, "getLastCSBMsg", th, 4);
                        }
                        return null;
                    } finally {
                        h3().close(iCursorX3);
                        getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "getLastCSBMsg", null);
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorX3 = null;
        }
        return null;
    }
}
