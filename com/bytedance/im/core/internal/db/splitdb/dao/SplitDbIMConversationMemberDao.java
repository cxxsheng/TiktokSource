package com.bytedance.im.core.internal.db.splitdb.dao;

import android.content.ContentValues;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.IMConversationMemberDao;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS54S0001000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes37.dex */
public final class SplitDbIMConversationMemberDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBConversationMemberColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBConversationMemberColumn[] $VALUES;
        public static final DBConversationMemberColumn COLUMN_ALIAS;
        public static final DBConversationMemberColumn COLUMN_CONVERSATION_ID;
        public static final DBConversationMemberColumn COLUMN_MENTION_TIME;
        public static final DBConversationMemberColumn COLUMN_ROLE;
        public static final DBConversationMemberColumn COLUMN_SEC_UID;
        public static final DBConversationMemberColumn COLUMN_SILENT;
        public static final DBConversationMemberColumn COLUMN_SILENT_TIME;
        public static final DBConversationMemberColumn COLUMN_SORT_ORDER;
        public static final DBConversationMemberColumn COLUMN_USER_ID;
        public static final DBConversationMemberColumn COLUMN_USER_LOCAL_CREATE_TIME;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBConversationMemberColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBConversationMemberColumn[] values() {
            return (DBConversationMemberColumn[]) $VALUES.clone();
        }

        static {
            DBConversationMemberColumn dBConversationMemberColumn = new DBConversationMemberColumn("COLUMN_USER_ID", 0, "user_id", "INTEGER NOT NULL");
            COLUMN_USER_ID = dBConversationMemberColumn;
            DBConversationMemberColumn dBConversationMemberColumn2 = new DBConversationMemberColumn("COLUMN_SORT_ORDER", 1, "sort_order", "BIGINT");
            COLUMN_SORT_ORDER = dBConversationMemberColumn2;
            DBConversationMemberColumn dBConversationMemberColumn3 = new DBConversationMemberColumn("COLUMN_ROLE", 2, "role", "INTEGER");
            COLUMN_ROLE = dBConversationMemberColumn3;
            DBConversationMemberColumn dBConversationMemberColumn4 = new DBConversationMemberColumn("COLUMN_CONVERSATION_ID", 3, "conversation_id", "TEXT");
            COLUMN_CONVERSATION_ID = dBConversationMemberColumn4;
            DBConversationMemberColumn dBConversationMemberColumn5 = new DBConversationMemberColumn("COLUMN_ALIAS", 4, MiPushMessage.KEY_ALIAS, "TEXT");
            COLUMN_ALIAS = dBConversationMemberColumn5;
            DBConversationMemberColumn dBConversationMemberColumn6 = new DBConversationMemberColumn("COLUMN_SEC_UID", 5, "sec_uid", "TEXT");
            COLUMN_SEC_UID = dBConversationMemberColumn6;
            DBConversationMemberColumn dBConversationMemberColumn7 = new DBConversationMemberColumn("COLUMN_SILENT", 6, "silent", "INTEGER");
            COLUMN_SILENT = dBConversationMemberColumn7;
            DBConversationMemberColumn dBConversationMemberColumn8 = new DBConversationMemberColumn("COLUMN_SILENT_TIME", 7, "silent_time", "INTEGER");
            COLUMN_SILENT_TIME = dBConversationMemberColumn8;
            DBConversationMemberColumn dBConversationMemberColumn9 = new DBConversationMemberColumn("COLUMN_USER_LOCAL_CREATE_TIME", 8, "user_local_create_time", "INTEGER");
            COLUMN_USER_LOCAL_CREATE_TIME = dBConversationMemberColumn9;
            DBConversationMemberColumn dBConversationMemberColumn10 = new DBConversationMemberColumn("COLUMN_MENTION_TIME", 9, "mention_time", "INTEGER");
            COLUMN_MENTION_TIME = dBConversationMemberColumn10;
            DBConversationMemberColumn[] dBConversationMemberColumnArr = {dBConversationMemberColumn, dBConversationMemberColumn2, dBConversationMemberColumn3, dBConversationMemberColumn4, dBConversationMemberColumn5, dBConversationMemberColumn6, dBConversationMemberColumn7, dBConversationMemberColumn8, dBConversationMemberColumn9, dBConversationMemberColumn10};
            $VALUES = dBConversationMemberColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBConversationMemberColumnArr);
        }

        public static DBConversationMemberColumn valueOf(String str) {
            return (DBConversationMemberColumn) Enum.valueOf(DBConversationMemberColumn.class, str);
        }

        public DBConversationMemberColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS participant(");
        DBConversationMemberColumn[] dBConversationMemberColumnArrValues = DBConversationMemberColumn.values();
        int length = dBConversationMemberColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBConversationMemberColumn dBConversationMemberColumn = dBConversationMemberColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBConversationMemberColumn.getKey());
            sb2.append(' ');
            sb2.append(dBConversationMemberColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 < dBConversationMemberColumnArrValues.length - 1) {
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
    public SplitDbIMConversationMemberDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean deleteConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
        sb2.append("=?");
        boolean zDelete = h3().delete("participant", StringBuilderCache.release(sb2), new String[]{str});
        getReportManager().reportDBCost("SplitDbIMConversationMemberDao.deleteConversation(String)", jCurrentTimeMillis);
        return zDelete;
    }

    public static HashMap C3(ICursor iCursor) {
        int columnIndex = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_ALIAS.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_ROLE.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_USER_ID.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SEC_UID.getKey());
        int columnIndex7 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SILENT.getKey());
        int columnIndex8 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SILENT_TIME.getKey());
        HashMap map = new HashMap();
        while (iCursor.moveToNext()) {
            String string = iCursor.getString(columnIndex2);
            if (string == null) {
                string = "";
            }
            long j = iCursor.getLong(columnIndex5);
            Member member = new Member();
            member.setAlias(iCursor.getString(columnIndex));
            member.setConversationId(string);
            member.setRole(iCursor.getInt(columnIndex3));
            member.setSortOrder(iCursor.getLong(columnIndex4));
            member.setUid(j);
            member.setSecUid(iCursor.getString(columnIndex6));
            member.setSilent(iCursor.getInt(columnIndex7));
            member.setSilentUtilTime(iCursor.getLong(columnIndex8));
            if (!map.containsKey(string)) {
                map.put(string, new HashMap());
            }
            HashMap map2 = (HashMap) map.get(string);
            if (map2 != null) {
                map2.put(String.valueOf(j), member);
            }
        }
        return map;
    }

    public static Member z3(ICursor iCursor) {
        Member member = new Member();
        member.setAlias(iCursor.getString(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_ALIAS.getKey())));
        member.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey())));
        member.setRole(iCursor.getInt(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_ROLE.getKey())));
        member.setSortOrder(iCursor.getLong(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey())));
        member.setUid(iCursor.getLong(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_USER_ID.getKey())));
        member.setSecUid(iCursor.getString(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SEC_UID.getKey())));
        member.setSilent(iCursor.getInt(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SILENT.getKey())));
        member.setSilentUtilTime(iCursor.getLong(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SILENT_TIME.getKey())));
        member.setLocalCreateDataTime(iCursor.getLong(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_USER_LOCAL_CREATE_TIME.getKey())));
        member.setMentionTime(iCursor.getLong(iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_MENTION_TIME.getKey())));
        return member;
    }

    public final ContentValues D3(Member member) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationMemberColumn.COLUMN_USER_ID.getKey(), Long.valueOf(member.getUid()));
        contentValues.put(DBConversationMemberColumn.COLUMN_ALIAS.getKey(), member.getAlias());
        contentValues.put(DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey(), member.getConversationId());
        contentValues.put(DBConversationMemberColumn.COLUMN_ROLE.getKey(), Integer.valueOf(member.getRole()));
        contentValues.put(DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey(), Long.valueOf(member.getSortOrder()));
        contentValues.put(DBConversationMemberColumn.COLUMN_SEC_UID.getKey(), member.getSecUid());
        contentValues.put(DBConversationMemberColumn.COLUMN_SILENT.getKey(), Integer.valueOf(member.getSilent()));
        contentValues.put(DBConversationMemberColumn.COLUMN_SILENT_TIME.getKey(), Long.valueOf(member.getSilentUtilTime()));
        contentValues.put(DBConversationMemberColumn.COLUMN_USER_LOCAL_CREATE_TIME.getKey(), Long.valueOf(member.getLocalCreateDataTime()));
        contentValues.put(DBConversationMemberColumn.COLUMN_MENTION_TIME.getKey(), Long.valueOf(member.getMentionTime()));
        return contentValues;
    }

    public final List<Long> getMemberIdList(String str) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            DBConversationMemberColumn dBConversationMemberColumn = DBConversationMemberColumn.COLUMN_USER_ID;
            sb2.append(dBConversationMemberColumn.getKey());
            sb2.append(" FROM participant");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ORDER BY ");
            sb4.append(DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
            sb.append(StringBuilderCache.release(sb4));
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationMemberColumn.getKey());
                while (iCursorX3.moveToNext()) {
                    arrayList.add(Long.valueOf(iCursorX3.getLong(columnIndex)));
                }
                iCursor = iCursorX3;
            }
            getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMemberIdList(String)", jCurrentTimeMillis);
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    public final List<Member> getMemberList(String str) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("SELECT * FROM participant");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
            sb2.append("=?");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" ORDER BY ");
            sb3.append(DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
            sb.append(StringBuilderCache.release(sb3));
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                A3(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
            getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMemberList(String)", jCurrentTimeMillis);
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    public final Map<String, List<Member>> getMembersMap(List<String> list) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (List list2 : SplitDbBaseDao.x3(getIMClient().getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit, list)) {
            ICursor iCursor = null;
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM participant");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" WHERE ");
                DBConversationMemberColumn dBConversationMemberColumn = DBConversationMemberColumn.COLUMN_CONVERSATION_ID;
                sb2.append(dBConversationMemberColumn.getKey());
                sb2.append(" IN (");
                sb.append(StringBuilderCache.release(sb2));
                sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2));
                sb.append(")");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" ORDER BY ");
                sb3.append(dBConversationMemberColumn.getKey());
                sb3.append(',');
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(' ');
                sb4.append(DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
                sb.append(StringBuilderCache.release(sb4));
                IMConvDBProxy iMConvDBProxyH3 = h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    B3(iCursorX3, linkedHashMap);
                    iCursor = iCursorX3;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMembersMapV2(List)", jCurrentTimeMillis);
        return linkedHashMap;
    }

    public final List<Member> queryGroupMembersByUid(List<String> list) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new ArrayList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryGroupMembersByUid, uidList: ");
        sb.append(list);
        logDbFlow(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb2 = new StringBuilder("SELECT * FROM participant");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBConversationMemberColumn.COLUMN_USER_ID.getKey());
            sb3.append(" IN (");
            sb2.append(StringBuilderCache.release(sb3));
            sb2.append(getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
            sb2.append(")");
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                A3(iCursorX3, arrayList, new ALambdaS54S0001000_41(iCursorX3.getColumnIndex(DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey()), 0));
                iCursor = iCursorX3;
            }
            getReportManager().reportDBCost("SplitDbIMConversationMemberDao.queryGroupMembersByUid(List)", jCurrentTimeMillis);
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    public final Map<String, List<Long>> getMemberIdMap(List<String> list) {
        boolean z;
        boolean z2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb = new StringBuilder();
        for (List list2 : SplitDbBaseDao.x3(getIMClient().getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit, list)) {
            StringsKt.clear(sb);
            ICursor iCursor = null;
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                DBConversationMemberColumn dBConversationMemberColumn = DBConversationMemberColumn.COLUMN_CONVERSATION_ID;
                sb2.append(dBConversationMemberColumn.getKey());
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(' ');
                DBConversationMemberColumn dBConversationMemberColumn2 = DBConversationMemberColumn.COLUMN_USER_ID;
                sb3.append(dBConversationMemberColumn2.getKey());
                sb3.append(" FROM participant");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" WHERE ");
                sb4.append(dBConversationMemberColumn.getKey());
                sb4.append(" IN (");
                sb.append(StringBuilderCache.release(sb4));
                sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2));
                sb.append(")");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" ORDER BY ");
                sb5.append(dBConversationMemberColumn.getKey());
                sb5.append(',');
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(' ');
                sb6.append(DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
                sb.append(StringBuilderCache.release(sb6));
                IMConvDBProxy iMConvDBProxyH3 = h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    int columnIndex = iCursorX3.getColumnIndex(dBConversationMemberColumn.getKey());
                    int columnIndex2 = iCursorX3.getColumnIndex(dBConversationMemberColumn2.getKey());
                    while (iCursorX3.moveToNext()) {
                        String string2 = iCursorX3.getString(columnIndex);
                        long j = iCursorX3.getLong(columnIndex2);
                        if (string2 == null || string2.length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            List arrayList = (List) linkedHashMap.get(string2);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(Long.valueOf(j));
                            linkedHashMap.put(string2, arrayList);
                        }
                    }
                    iCursor = iCursorX3;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        getReportManager().reportDBCost("SplitDbIMConversationMemberDao.getMemberIdMapV2(List)", jCurrentTimeMillis);
        return linkedHashMap;
    }

    public static void B3(ICursor iCursor, Map map) {
        int columnIndex = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_ALIAS.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_ROLE.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_USER_ID.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SEC_UID.getKey());
        int columnIndex7 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SILENT.getKey());
        int columnIndex8 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SILENT_TIME.getKey());
        while (iCursor.moveToNext()) {
            String string = iCursor.getString(columnIndex2);
            if (string != null) {
                Member member = new Member();
                member.setAlias(iCursor.getString(columnIndex));
                member.setConversationId(string);
                member.setRole(iCursor.getInt(columnIndex3));
                member.setSortOrder(iCursor.getLong(columnIndex4));
                member.setUid(iCursor.getLong(columnIndex5));
                member.setSecUid(iCursor.getString(columnIndex6));
                member.setSilent(iCursor.getInt(columnIndex7));
                member.setSilentUtilTime(iCursor.getLong(columnIndex8));
                List arrayList = (List) ((LinkedHashMap) map).get(string);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(member);
                map.put(string, arrayList);
            }
        }
    }

    public static void A3(ICursor iCursor, List list, Function1 function1) {
        int columnIndex = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_ALIAS.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_ROLE.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_USER_ID.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SEC_UID.getKey());
        int columnIndex7 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SILENT.getKey());
        int columnIndex8 = iCursor.getColumnIndex(DBConversationMemberColumn.COLUMN_SILENT_TIME.getKey());
        while (iCursor.moveToNext()) {
            if (function1 == null || ((Boolean) function1.invoke(iCursor)).booleanValue()) {
                Member member = new Member();
                member.setAlias(iCursor.getString(columnIndex));
                member.setConversationId(iCursor.getString(columnIndex2));
                member.setRole(iCursor.getInt(columnIndex3));
                member.setSortOrder(iCursor.getLong(columnIndex4));
                member.setUid(iCursor.getLong(columnIndex5));
                member.setSecUid(iCursor.getString(columnIndex6));
                member.setSilent(iCursor.getInt(columnIndex7));
                member.setSilentUtilTime(iCursor.getLong(columnIndex8));
                ((ArrayList) list).add(member);
            }
        }
    }

    public final void y3(StringBuilder sb, String str, String str2, List<String> list) {
        sb.append(" ");
        sb.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=?");
        sb.append(" and ");
        sb.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_ID.key);
        sb.append("=? ");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(str);
        arrayList.add(str2);
    }
}
