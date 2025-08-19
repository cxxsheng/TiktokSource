package com.bytedance.im.core.internal.db.splitdb.dao;

import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDbIMConversationKvDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBConversationKvColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBConversationKvColumn[] $VALUES;
        public static final DBConversationKvColumn COLUMN_CONV_ID;
        public static final DBConversationKvColumn COLUMN_KEY;
        public static final DBConversationKvColumn COLUMN_VALUE;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBConversationKvColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBConversationKvColumn[] values() {
            return (DBConversationKvColumn[]) $VALUES.clone();
        }

        static {
            DBConversationKvColumn dBConversationKvColumn = new DBConversationKvColumn("COLUMN_CONV_ID", 0, "conversation_id", "TEXT");
            COLUMN_CONV_ID = dBConversationKvColumn;
            DBConversationKvColumn dBConversationKvColumn2 = new DBConversationKvColumn("COLUMN_KEY", 1, "key", "TEXT");
            COLUMN_KEY = dBConversationKvColumn2;
            DBConversationKvColumn dBConversationKvColumn3 = new DBConversationKvColumn("COLUMN_VALUE", 2, "value", "TEXT");
            COLUMN_VALUE = dBConversationKvColumn3;
            DBConversationKvColumn[] dBConversationKvColumnArr = {dBConversationKvColumn, dBConversationKvColumn2, dBConversationKvColumn3};
            $VALUES = dBConversationKvColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBConversationKvColumnArr);
        }

        public static DBConversationKvColumn valueOf(String str) {
            return (DBConversationKvColumn) Enum.valueOf(DBConversationKvColumn.class, str);
        }

        public DBConversationKvColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS conversation_kv(");
        DBConversationKvColumn[] dBConversationKvColumnArrValues = DBConversationKvColumn.values();
        int length = dBConversationKvColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBConversationKvColumn dBConversationKvColumn = dBConversationKvColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBConversationKvColumn.getKey());
            sb2.append(' ');
            sb2.append(dBConversationKvColumn.getTypeAndConstraint());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
            if (i2 == dBConversationKvColumnArrValues.length - 1) {
                sb.append("PRIMARY KEY(");
                sb.append(DBConversationKvColumn.COLUMN_CONV_ID.getKey());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(DBConversationKvColumn.COLUMN_KEY.getKey());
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
    public SplitDbIMConversationKvDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final Map<String, Map<String, String>> getAllConversationKV(List<String> list) {
        boolean z;
        String string;
        String string2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("SELECT * FROM conversation_kv");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            DBConversationKvColumn dBConversationKvColumn = DBConversationKvColumn.COLUMN_CONV_ID;
            sb2.append(dBConversationKvColumn.getKey());
            sb2.append(" IN (");
            sb.append(StringBuilderCache.release(sb2));
            sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
            sb.append(")");
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string3 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string3, false, null);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationKvColumn.getKey());
                int columnIndex2 = iCursorX3.getColumnIndex(DBConversationKvColumn.COLUMN_KEY.getKey());
                int columnIndex3 = iCursorX3.getColumnIndex(DBConversationKvColumn.COLUMN_VALUE.getKey());
                while (iCursorX3.moveToNext()) {
                    String string4 = iCursorX3.getString(columnIndex);
                    if (string4 != null && (string = iCursorX3.getString(columnIndex2)) != null && (string2 = iCursorX3.getString(columnIndex3)) != null) {
                        Map linkedHashMap2 = (Map) linkedHashMap.get(string4);
                        if (linkedHashMap2 == null) {
                            linkedHashMap2 = new LinkedHashMap();
                        }
                        linkedHashMap2.put(string, string2);
                        linkedHashMap.put(string4, linkedHashMap2);
                    }
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                h3().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMConversationKvDao.getAllConversationKV(List)", jCurrentTimeMillis);
                return linkedHashMap;
            } catch (Throwable th) {
            }
        }
        h3().close(iCursor);
        getReportManager().reportDBCost("SplitDbIMConversationKvDao.getAllConversationKV(List)", jCurrentTimeMillis);
        return linkedHashMap;
    }
}
