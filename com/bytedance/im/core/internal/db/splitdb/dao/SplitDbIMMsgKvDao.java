package com.bytedance.im.core.internal.db.splitdb.dao;

import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDbIMMsgKvDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBMsgKvColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBMsgKvColumn[] $VALUES;
        public static final DBMsgKvColumn COLUMN_CONVERSATION_ID;
        public static final DBMsgKvColumn COLUMN_KEY;
        public static final DBMsgKvColumn COLUMN_MSG_UUID;
        public static final DBMsgKvColumn COLUMN_VALUE;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBMsgKvColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBMsgKvColumn[] values() {
            return (DBMsgKvColumn[]) $VALUES.clone();
        }

        static {
            DBMsgKvColumn dBMsgKvColumn = new DBMsgKvColumn("COLUMN_MSG_UUID", 0, UserBox.TYPE, "TEXT");
            COLUMN_MSG_UUID = dBMsgKvColumn;
            DBMsgKvColumn dBMsgKvColumn2 = new DBMsgKvColumn("COLUMN_KEY", 1, "key", "TEXT");
            COLUMN_KEY = dBMsgKvColumn2;
            DBMsgKvColumn dBMsgKvColumn3 = new DBMsgKvColumn("COLUMN_VALUE", 2, "value", "TEXT");
            COLUMN_VALUE = dBMsgKvColumn3;
            DBMsgKvColumn dBMsgKvColumn4 = new DBMsgKvColumn("COLUMN_CONVERSATION_ID", 3, "conversation_id", "TEXT");
            COLUMN_CONVERSATION_ID = dBMsgKvColumn4;
            DBMsgKvColumn[] dBMsgKvColumnArr = {dBMsgKvColumn, dBMsgKvColumn2, dBMsgKvColumn3, dBMsgKvColumn4};
            $VALUES = dBMsgKvColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBMsgKvColumnArr);
        }

        public static DBMsgKvColumn valueOf(String str) {
            return (DBMsgKvColumn) Enum.valueOf(DBMsgKvColumn.class, str);
        }

        public DBMsgKvColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS message_kv(");
        DBMsgKvColumn[] dBMsgKvColumnArrValues = DBMsgKvColumn.values();
        int length = dBMsgKvColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBMsgKvColumn dBMsgKvColumn = dBMsgKvColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBMsgKvColumn.getKey());
            sb2.append(' ');
            sb2.append(dBMsgKvColumn.getTypeAndConstraint());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
            if (i2 == dBMsgKvColumnArrValues.length - 1) {
                sb.append("PRIMARY KEY(");
                sb.append(DBMsgKvColumn.COLUMN_MSG_UUID.getKey());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(DBMsgKvColumn.COLUMN_KEY.getKey());
                sb.append("));");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMMsgKvDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean delete(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgKvColumn.COLUMN_MSG_UUID.getKey());
        sb.append("=?");
        boolean zU3 = getIMMessageDBProxy().u3(str, "message_kv", StringBuilderCache.release(sb), new String[]{str2});
        getReportManager().reportDBCost("SplitDbIMMsgKvDao.delete(String,String)", jCurrentTimeMillis);
        return zU3;
    }

    public final void y3(String str, List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBMsgKvColumn.COLUMN_MSG_UUID.getKey());
            sb2.append(" IN (");
            sb.append(StringBuilderCache.release(sb2));
            sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
            sb.append(")");
            getIMMessageDBProxy().u3(str, "message_kv", sb.toString(), null);
            getReportManager().reportDBCost("SplitDbIMMsgKvDao.deleteAll(String,List)", jCurrentTimeMillis);
        }
    }
}
