package com.bytedance.im.core.internal.db.splitdb.dao;

import android.content.ContentValues;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDbIMMentionDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBMentionColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBMentionColumn[] $VALUES;
        public static final DBMentionColumn COLUMN_CONVERSATION_ID;
        public static final DBMentionColumn COLUMN_CREATED_TIME;
        public static final DBMentionColumn COLUMN_MSG_UUID;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBMentionColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBMentionColumn[] values() {
            return (DBMentionColumn[]) $VALUES.clone();
        }

        static {
            DBMentionColumn dBMentionColumn = new DBMentionColumn("COLUMN_MSG_UUID", 0, UserBox.TYPE, "TEXT PRIMARY KEY");
            COLUMN_MSG_UUID = dBMentionColumn;
            DBMentionColumn dBMentionColumn2 = new DBMentionColumn("COLUMN_CONVERSATION_ID", 1, "conversation_id", "TEXT NOT NULL");
            COLUMN_CONVERSATION_ID = dBMentionColumn2;
            DBMentionColumn dBMentionColumn3 = new DBMentionColumn("COLUMN_CREATED_TIME", 2, "created_time", "INTEGER");
            COLUMN_CREATED_TIME = dBMentionColumn3;
            DBMentionColumn[] dBMentionColumnArr = {dBMentionColumn, dBMentionColumn2, dBMentionColumn3};
            $VALUES = dBMentionColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBMentionColumnArr);
        }

        public static DBMentionColumn valueOf(String str) {
            return (DBMentionColumn) Enum.valueOf(DBMentionColumn.class, str);
        }

        public DBMentionColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS mention(");
        DBMentionColumn[] dBMentionColumnArrValues = DBMentionColumn.values();
        int length = dBMentionColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBMentionColumn dBMentionColumn = dBMentionColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBMentionColumn.getKey());
            sb2.append(' ');
            sb2.append(dBMentionColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 < dBMentionColumnArrValues.length - 1) {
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
    public SplitDbIMMentionDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean deleteAll(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (deleteAll(it.next())) {
                i++;
            }
        }
        getReportManager().reportDBCost("SplitDbIMMentionDao.deleteAll(List)", jCurrentTimeMillis);
        if (i == ((ArrayList) list).size()) {
            return true;
        }
        return false;
    }

    public final boolean deleteAll(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMentionColumn.COLUMN_CONVERSATION_ID.getKey());
        sb.append("=?");
        boolean zU3 = getIMMessageDBProxy().u3(str, "mention", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("SplitDbIMMentionDao.deleteAll(String)", jCurrentTimeMillis);
        return zU3;
    }

    public final boolean upsert(Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (message != null && !message.isSelf() && message.isBeenMentionedAnyway()) {
            ContentValues contentValues = new ContentValues();
            String key = DBMentionColumn.COLUMN_MSG_UUID.getKey();
            String uuid = message.getUuid();
            String str = "";
            if (uuid == null) {
                uuid = "";
            }
            contentValues.put(key, uuid);
            String key2 = DBMentionColumn.COLUMN_CONVERSATION_ID.getKey();
            String conversationId = message.getConversationId();
            if (conversationId != null) {
                str = conversationId;
            }
            contentValues.put(key2, str);
            contentValues.put(DBMentionColumn.COLUMN_CREATED_TIME.getKey(), Long.valueOf(message.getCreatedAt()));
            if (IMMessageDBProxy.I3(getIMMessageDBProxy(), message.getConversationId(), "mention", contentValues) <= 0) {
                z = false;
            }
            getReportManager().reportDBCost("SplitDbIMMentionDao.upsert(Message)", jCurrentTimeMillis);
        }
        return z;
    }

    public final boolean delete(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMentionColumn.COLUMN_MSG_UUID.getKey());
        sb.append("=?");
        boolean zU3 = getIMMessageDBProxy().u3(str, "mention", StringBuilderCache.release(sb), new String[]{str2});
        getReportManager().reportDBCost("SplitDbIMMentionDao.delete(String,String)", jCurrentTimeMillis);
        return zU3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x040b  */
    /* JADX WARN: Type inference failed for: r25v2, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.util.List<com.bytedance.im.core.model.Message>> getUnreadSelfMentionedMsgMap(java.util.List<java.lang.String> r39, java.util.Map<java.lang.String, java.lang.Long> r40) {
        /*
            Method dump skipped, instructions count: 1119
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMentionDao.getUnreadSelfMentionedMsgMap(java.util.List, java.util.Map):java.util.Map");
    }
}
