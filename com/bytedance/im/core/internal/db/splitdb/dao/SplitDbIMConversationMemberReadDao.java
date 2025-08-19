package com.bytedance.im.core.internal.db.splitdb.dao;

import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDbIMConversationMemberReadDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBConversationMemberReadColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBConversationMemberReadColumn[] $VALUES;
        public static final DBConversationMemberReadColumn COLUMN_CONVERSATION_ID;
        public static final DBConversationMemberReadColumn COLUMN_MIN_INDEX_V1;
        public static final DBConversationMemberReadColumn COLUMN_READ_INDEX_V1;
        public static final DBConversationMemberReadColumn COLUMN_READ_ORDER_INDEX;
        public static final DBConversationMemberReadColumn COLUMN_USER_ID;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBConversationMemberReadColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBConversationMemberReadColumn[] values() {
            return (DBConversationMemberReadColumn[]) $VALUES.clone();
        }

        static {
            DBConversationMemberReadColumn dBConversationMemberReadColumn = new DBConversationMemberReadColumn("COLUMN_USER_ID", 0, "user_id", "INTEGER NOT NULL");
            COLUMN_USER_ID = dBConversationMemberReadColumn;
            DBConversationMemberReadColumn dBConversationMemberReadColumn2 = new DBConversationMemberReadColumn("COLUMN_CONVERSATION_ID", 1, "conversation_id", "TEXT");
            COLUMN_CONVERSATION_ID = dBConversationMemberReadColumn2;
            DBConversationMemberReadColumn dBConversationMemberReadColumn3 = new DBConversationMemberReadColumn("COLUMN_MIN_INDEX_V1", 2, "min_index", "BIGINT");
            COLUMN_MIN_INDEX_V1 = dBConversationMemberReadColumn3;
            DBConversationMemberReadColumn dBConversationMemberReadColumn4 = new DBConversationMemberReadColumn("COLUMN_READ_INDEX_V1", 3, "read_index", "BIGINT");
            COLUMN_READ_INDEX_V1 = dBConversationMemberReadColumn4;
            DBConversationMemberReadColumn dBConversationMemberReadColumn5 = new DBConversationMemberReadColumn("COLUMN_READ_ORDER_INDEX", 4, "read_order", "BIGINT");
            COLUMN_READ_ORDER_INDEX = dBConversationMemberReadColumn5;
            DBConversationMemberReadColumn[] dBConversationMemberReadColumnArr = {dBConversationMemberReadColumn, dBConversationMemberReadColumn2, dBConversationMemberReadColumn3, dBConversationMemberReadColumn4, dBConversationMemberReadColumn5};
            $VALUES = dBConversationMemberReadColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBConversationMemberReadColumnArr);
        }

        public static DBConversationMemberReadColumn valueOf(String str) {
            return (DBConversationMemberReadColumn) Enum.valueOf(DBConversationMemberReadColumn.class, str);
        }

        public DBConversationMemberReadColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS participant_read(");
        DBConversationMemberReadColumn[] dBConversationMemberReadColumnArrValues = DBConversationMemberReadColumn.values();
        int length = dBConversationMemberReadColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBConversationMemberReadColumn dBConversationMemberReadColumn = dBConversationMemberReadColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBConversationMemberReadColumn.getKey());
            sb2.append(' ');
            sb2.append(dBConversationMemberReadColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 < dBConversationMemberReadColumnArrValues.length - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append(");");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMConversationMemberReadDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean deleteConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBConversationMemberReadColumn.COLUMN_CONVERSATION_ID.getKey());
        sb.append("=?");
        boolean zDelete = h3().delete("participant_read", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("SplitDbIMConversationMemberReadDao.deleteConversation(String)", jCurrentTimeMillis);
        return zDelete;
    }

    public static void y3(ISQLiteStatement iSQLiteStatement, ParticipantIndexInfo participantIndexInfo) {
        iSQLiteStatement.clearBindings();
        iSQLiteStatement.bindLong(DBConversationMemberReadColumn.COLUMN_USER_ID.ordinal() + 1, participantIndexInfo.getUid());
        iSQLiteStatement.bindString(DBConversationMemberReadColumn.COLUMN_CONVERSATION_ID.ordinal() + 1, participantIndexInfo.getConversationId());
        iSQLiteStatement.bindLong(DBConversationMemberReadColumn.COLUMN_MIN_INDEX_V1.ordinal() + 1, participantIndexInfo.getMinIndex());
        iSQLiteStatement.bindLong(DBConversationMemberReadColumn.COLUMN_READ_INDEX_V1.ordinal() + 1, participantIndexInfo.getReadIndex());
        iSQLiteStatement.bindLong(DBConversationMemberReadColumn.COLUMN_READ_ORDER_INDEX.ordinal() + 1, participantIndexInfo.getReadOrder());
    }

    public static void z3(ICursor iCursor, List list) {
        int columnIndex = iCursor.getColumnIndex(DBConversationMemberReadColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBConversationMemberReadColumn.COLUMN_USER_ID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBConversationMemberReadColumn.COLUMN_MIN_INDEX_V1.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBConversationMemberReadColumn.COLUMN_READ_INDEX_V1.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBConversationMemberReadColumn.COLUMN_READ_ORDER_INDEX.getKey());
        while (iCursor.moveToNext()) {
            ParticipantIndexInfo participantIndexInfo = new ParticipantIndexInfo();
            participantIndexInfo.setConversationId(iCursor.getString(columnIndex));
            participantIndexInfo.setUid(iCursor.getLong(columnIndex2));
            participantIndexInfo.setMinIndex(iCursor.getLong(columnIndex3));
            participantIndexInfo.setReadIndex(iCursor.getLong(columnIndex4));
            participantIndexInfo.setReadOrder(iCursor.getLong(columnIndex5));
            ((ArrayList) list).add(participantIndexInfo);
        }
    }

    public final int removeMemberNoTrans(String str, List<Long> list) {
        if (str == null || str.length() == 0 || list.isEmpty()) {
            return 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationMemberReadColumn.COLUMN_CONVERSATION_ID.getKey());
        sb2.append("=?");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" AND ");
        sb3.append(DBConversationMemberReadColumn.COLUMN_USER_ID.getKey());
        sb3.append("=?");
        sb.append(StringBuilderCache.release(sb3));
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        Iterator<Long> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (h3().delete("participant_read", strRelease, new String[]{str, String.valueOf(it.next().longValue())})) {
                i++;
            }
        }
        return i;
    }
}
