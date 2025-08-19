package com.bytedance.im.core.internal.db.splitdb.dao;

import X.C20431614qN;
import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.conversation.IMConversationDaoUtil;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationCoreDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationSettingDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes37.dex */
public final class SplitDbIMConversationDao extends SplitDbBaseDao {
    public static final /* synthetic */ int a = 0;

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBConversationColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBConversationColumn[] $VALUES;
        public static final DBConversationColumn COLUMN_BADGE_COUNT;
        public static final DBConversationColumn COLUMN_BIZ_UNREAD_COUNT;
        public static final DBConversationColumn COLUMN_CONVERSATION_ROLE;
        public static final DBConversationColumn COLUMN_CONVERSATION_TYPE;
        public static final DBConversationColumn COLUMN_DELETED;
        public static final DBConversationColumn COLUMN_DELETE_TIME;
        public static final DBConversationColumn COLUMN_DRAFTED_TIME;
        public static final DBConversationColumn COLUMN_DRAFT_CONTENT;
        public static final DBConversationColumn COLUMN_HAS_MORE;
        public static final DBConversationColumn COLUMN_ID;
        public static final DBConversationColumn COLUMN_INBOX_TYPE;
        public static final DBConversationColumn COLUMN_IS_FOLDED;
        public static final DBConversationColumn COLUMN_IS_IN_STRANGER_BOX;
        public static final DBConversationColumn COLUMN_IS_MEMBER;
        public static final DBConversationColumn COLUMN_IS_STRANGER;
        public static final DBConversationColumn COLUMN_LABEL_LIST_STR;
        public static final DBConversationColumn COLUMN_LAST_HINT_MSG_UUID;
        public static final DBConversationColumn COLUMN_LAST_MSG_INDEX_V1;
        public static final DBConversationColumn COLUMN_LAST_MSG_ORDER_INDEX;
        public static final DBConversationColumn COLUMN_LAST_SHOW_MSG_UUID;
        public static final DBConversationColumn COLUMN_LOCAL_INFO;
        public static final DBConversationColumn COLUMN_MAX_INDEX_V2;
        public static final DBConversationColumn COLUMN_MEMBER_COUNT;
        public static final DBConversationColumn COLUMN_MIN_INDEX_V1;
        public static final DBConversationColumn COLUMN_MIN_INDEX_V2;
        public static final DBConversationColumn COLUMN_PARTICIPANT;
        public static final DBConversationColumn COLUMN_READ_BADGE_COUNT;
        public static final DBConversationColumn COLUMN_READ_INDEX_V1;
        public static final DBConversationColumn COLUMN_READ_INDEX_V2;
        public static final DBConversationColumn COLUMN_ROOT_CONV_SHORT_ID;
        public static final DBConversationColumn COLUMN_ROOT_MSG_ID;
        public static final DBConversationColumn COLUMN_ROOT_MSG_UUID;
        public static final DBConversationColumn COLUMN_SHORT_ID;
        public static final DBConversationColumn COLUMN_SORT_ORDER;
        public static final DBConversationColumn COLUMN_STATUS;
        public static final DBConversationColumn COLUMN_STRANGER_VERSION;
        public static final DBConversationColumn COLUMN_THREAD_IMPORTANT_BADGE_COUNT;
        public static final DBConversationColumn COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT;
        public static final DBConversationColumn COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
        public static final DBConversationColumn COLUMN_THREAD_MESSAGE_COUNT;
        public static final DBConversationColumn COLUMN_THREAD_SUBSCRIBE_STATUS;
        public static final DBConversationColumn COLUMN_TICKET;
        public static final DBConversationColumn COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT;
        public static final DBConversationColumn COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT;
        public static final DBConversationColumn COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
        public static final DBConversationColumn COLUMN_UNREAD_COUNT;
        public static final DBConversationColumn COLUMN_UNREAD_DOWNGRADE_TIME;
        public static final DBConversationColumn COLUMN_UPDATED_TIME;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBConversationColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBConversationColumn[] values() {
            return (DBConversationColumn[]) $VALUES.clone();
        }

        static {
            DBConversationColumn dBConversationColumn = new DBConversationColumn("COLUMN_ID", 0, "conversation_id", "TEXT PRIMARY KEY");
            COLUMN_ID = dBConversationColumn;
            DBConversationColumn dBConversationColumn2 = new DBConversationColumn("COLUMN_SHORT_ID", 1, "short_id", "BIGINT");
            COLUMN_SHORT_ID = dBConversationColumn2;
            DBConversationColumn dBConversationColumn3 = new DBConversationColumn("COLUMN_CONVERSATION_TYPE", 2, "type", "INTEGER");
            COLUMN_CONVERSATION_TYPE = dBConversationColumn3;
            DBConversationColumn dBConversationColumn4 = new DBConversationColumn("COLUMN_CONVERSATION_ROLE", 3, "role", "INTEGER");
            COLUMN_CONVERSATION_ROLE = dBConversationColumn4;
            DBConversationColumn dBConversationColumn5 = new DBConversationColumn("COLUMN_LAST_MSG_INDEX_V1", 4, "last_msg_index", "BIGINT");
            COLUMN_LAST_MSG_INDEX_V1 = dBConversationColumn5;
            DBConversationColumn dBConversationColumn6 = new DBConversationColumn("COLUMN_UPDATED_TIME", 5, "updated_time", "INTEGER");
            COLUMN_UPDATED_TIME = dBConversationColumn6;
            DBConversationColumn dBConversationColumn7 = new DBConversationColumn("COLUMN_UNREAD_COUNT", 6, "unread_count", "INTEGER");
            COLUMN_UNREAD_COUNT = dBConversationColumn7;
            DBConversationColumn dBConversationColumn8 = new DBConversationColumn("COLUMN_READ_INDEX_V1", 7, "read_index", "BIGINT");
            COLUMN_READ_INDEX_V1 = dBConversationColumn8;
            DBConversationColumn dBConversationColumn9 = new DBConversationColumn("COLUMN_INBOX_TYPE", 8, "inbox", "INTEGER");
            COLUMN_INBOX_TYPE = dBConversationColumn9;
            DBConversationColumn dBConversationColumn10 = new DBConversationColumn("COLUMN_MIN_INDEX_V1", 9, "min_index", "BIGINT");
            COLUMN_MIN_INDEX_V1 = dBConversationColumn10;
            DBConversationColumn dBConversationColumn11 = new DBConversationColumn("COLUMN_DRAFTED_TIME", 10, "drafted_time", "INTEGER");
            COLUMN_DRAFTED_TIME = dBConversationColumn11;
            DBConversationColumn dBConversationColumn12 = new DBConversationColumn("COLUMN_TICKET", 11, "ticket", "TEXT");
            COLUMN_TICKET = dBConversationColumn12;
            DBConversationColumn dBConversationColumn13 = new DBConversationColumn("COLUMN_DRAFT_CONTENT", 12, "draft_content", "TEXT");
            COLUMN_DRAFT_CONTENT = dBConversationColumn13;
            DBConversationColumn dBConversationColumn14 = new DBConversationColumn("COLUMN_LOCAL_INFO", 13, "local_info", "TEXT");
            COLUMN_LOCAL_INFO = dBConversationColumn14;
            DBConversationColumn dBConversationColumn15 = new DBConversationColumn("COLUMN_IS_MEMBER", 14, "is_member", "INTEGER");
            COLUMN_IS_MEMBER = dBConversationColumn15;
            DBConversationColumn dBConversationColumn16 = new DBConversationColumn("COLUMN_HAS_MORE", 15, "has_more", "INTEGER");
            COLUMN_HAS_MORE = dBConversationColumn16;
            DBConversationColumn dBConversationColumn17 = new DBConversationColumn("COLUMN_MEMBER_COUNT", 16, "member_count", "INTEGER");
            COLUMN_MEMBER_COUNT = dBConversationColumn17;
            DBConversationColumn dBConversationColumn18 = new DBConversationColumn("COLUMN_STATUS", 17, "status", "INTEGER");
            COLUMN_STATUS = dBConversationColumn18;
            DBConversationColumn dBConversationColumn19 = new DBConversationColumn("COLUMN_PARTICIPANT", 18, "participant", "TEXT");
            COLUMN_PARTICIPANT = dBConversationColumn19;
            DBConversationColumn dBConversationColumn20 = new DBConversationColumn("COLUMN_LAST_SHOW_MSG_UUID", 19, "last_show_msg_uuid", "TEXT");
            COLUMN_LAST_SHOW_MSG_UUID = dBConversationColumn20;
            DBConversationColumn dBConversationColumn21 = new DBConversationColumn("COLUMN_LAST_MSG_ORDER_INDEX", 20, "last_msg_order_index", "BIGINT");
            COLUMN_LAST_MSG_ORDER_INDEX = dBConversationColumn21;
            DBConversationColumn dBConversationColumn22 = new DBConversationColumn("COLUMN_IS_STRANGER", 21, "stranger", "INTEGER DEFAULT 0");
            COLUMN_IS_STRANGER = dBConversationColumn22;
            DBConversationColumn dBConversationColumn23 = new DBConversationColumn("COLUMN_SORT_ORDER", 22, "sort_order", "INTEGER");
            COLUMN_SORT_ORDER = dBConversationColumn23;
            DBConversationColumn dBConversationColumn24 = new DBConversationColumn("COLUMN_MIN_INDEX_V2", 23, "min_index_v2", "BIGINT");
            COLUMN_MIN_INDEX_V2 = dBConversationColumn24;
            DBConversationColumn dBConversationColumn25 = new DBConversationColumn("COLUMN_MAX_INDEX_V2", 24, "max_index_v2", "BIGINT");
            COLUMN_MAX_INDEX_V2 = dBConversationColumn25;
            DBConversationColumn dBConversationColumn26 = new DBConversationColumn("COLUMN_READ_INDEX_V2", 25, "read_index_v2", "BIGINT");
            COLUMN_READ_INDEX_V2 = dBConversationColumn26;
            DBConversationColumn dBConversationColumn27 = new DBConversationColumn("COLUMN_BADGE_COUNT", 26, "badge_count", "INTEGER");
            COLUMN_BADGE_COUNT = dBConversationColumn27;
            DBConversationColumn dBConversationColumn28 = new DBConversationColumn("COLUMN_READ_BADGE_COUNT", 27, "read_badge_count", "INTEGER");
            COLUMN_READ_BADGE_COUNT = dBConversationColumn28;
            DBConversationColumn dBConversationColumn29 = new DBConversationColumn("COLUMN_STRANGER_VERSION", 28, "stranger_version", "BIGINT DEFAULT 0");
            COLUMN_STRANGER_VERSION = dBConversationColumn29;
            DBConversationColumn dBConversationColumn30 = new DBConversationColumn("COLUMN_IS_IN_STRANGER_BOX", 29, "is_in_stranger_box", "INTEGER DEFAULT 0");
            COLUMN_IS_IN_STRANGER_BOX = dBConversationColumn30;
            DBConversationColumn dBConversationColumn31 = new DBConversationColumn("COLUMN_DELETED", 30, "deleted", "INTEGER DEFAULT 0");
            COLUMN_DELETED = dBConversationColumn31;
            DBConversationColumn dBConversationColumn32 = new DBConversationColumn("COLUMN_DELETE_TIME", 31, "deleted_time", "INTEGER DEFAULT 0");
            COLUMN_DELETE_TIME = dBConversationColumn32;
            DBConversationColumn dBConversationColumn33 = new DBConversationColumn("COLUMN_UNREAD_DOWNGRADE_TIME", 32, "unread_downgrade_time", "INTEGER");
            COLUMN_UNREAD_DOWNGRADE_TIME = dBConversationColumn33;
            DBConversationColumn dBConversationColumn34 = new DBConversationColumn("COLUMN_LABEL_LIST_STR", 33, "label_str_list", "TEXT");
            COLUMN_LABEL_LIST_STR = dBConversationColumn34;
            DBConversationColumn dBConversationColumn35 = new DBConversationColumn("COLUMN_LAST_HINT_MSG_UUID", 34, "last_hint_msg_uuid", "TEXT DEFAULT NULL");
            COLUMN_LAST_HINT_MSG_UUID = dBConversationColumn35;
            DBConversationColumn dBConversationColumn36 = new DBConversationColumn("COLUMN_BIZ_UNREAD_COUNT", 35, "biz_unread_count", "INTEGER DEFAULT 0");
            COLUMN_BIZ_UNREAD_COUNT = dBConversationColumn36;
            DBConversationColumn dBConversationColumn37 = new DBConversationColumn("COLUMN_IS_FOLDED", 36, "is_folded", "INTEGER DEFAULT 0");
            COLUMN_IS_FOLDED = dBConversationColumn37;
            DBConversationColumn dBConversationColumn38 = new DBConversationColumn("COLUMN_ROOT_MSG_UUID", 37, "root_msg_uuid", "TEXT");
            COLUMN_ROOT_MSG_UUID = dBConversationColumn38;
            DBConversationColumn dBConversationColumn39 = new DBConversationColumn("COLUMN_ROOT_MSG_ID", 38, "root_msg_id", "BIGINT DEFAULT 0");
            COLUMN_ROOT_MSG_ID = dBConversationColumn39;
            DBConversationColumn dBConversationColumn40 = new DBConversationColumn("COLUMN_ROOT_CONV_SHORT_ID", 39, "root_conv_short_id", "BIGINT DEFAULT 0");
            COLUMN_ROOT_CONV_SHORT_ID = dBConversationColumn40;
            DBConversationColumn dBConversationColumn41 = new DBConversationColumn("COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT", 40, "total_thread_important_badge_count", "INTEGER DEFAULT 0");
            COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT = dBConversationColumn41;
            DBConversationColumn dBConversationColumn42 = new DBConversationColumn("COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT", 41, "total_thread_important_read_badge_count", "INTEGER DEFAULT 0");
            COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT = dBConversationColumn42;
            DBConversationColumn dBConversationColumn43 = new DBConversationColumn("COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT", 42, "total_thread_important_unread_badge_count", "INTEGER DEFAULT 0");
            COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT = dBConversationColumn43;
            DBConversationColumn dBConversationColumn44 = new DBConversationColumn("COLUMN_THREAD_IMPORTANT_BADGE_COUNT", 43, "thread_important_badge_count", "INTEGER DEFAULT 0");
            COLUMN_THREAD_IMPORTANT_BADGE_COUNT = dBConversationColumn44;
            DBConversationColumn dBConversationColumn45 = new DBConversationColumn("COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT", 44, "thread_important_read_badge_count", "INTEGER DEFAULT 0");
            COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT = dBConversationColumn45;
            DBConversationColumn dBConversationColumn46 = new DBConversationColumn("COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT", 45, "thread_important_unread_badge_count", "INTEGER DEFAULT 0");
            COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT = dBConversationColumn46;
            DBConversationColumn dBConversationColumn47 = new DBConversationColumn("COLUMN_THREAD_MESSAGE_COUNT", 46, "thread_msg_count", "INTEGER DEFAULT 0");
            COLUMN_THREAD_MESSAGE_COUNT = dBConversationColumn47;
            DBConversationColumn dBConversationColumn48 = new DBConversationColumn("COLUMN_THREAD_SUBSCRIBE_STATUS", 47, "thread_subscribe_status", "INTEGER DEFAULT 0");
            COLUMN_THREAD_SUBSCRIBE_STATUS = dBConversationColumn48;
            DBConversationColumn[] dBConversationColumnArr = {dBConversationColumn, dBConversationColumn2, dBConversationColumn3, dBConversationColumn4, dBConversationColumn5, dBConversationColumn6, dBConversationColumn7, dBConversationColumn8, dBConversationColumn9, dBConversationColumn10, dBConversationColumn11, dBConversationColumn12, dBConversationColumn13, dBConversationColumn14, dBConversationColumn15, dBConversationColumn16, dBConversationColumn17, dBConversationColumn18, dBConversationColumn19, dBConversationColumn20, dBConversationColumn21, dBConversationColumn22, dBConversationColumn23, dBConversationColumn24, dBConversationColumn25, dBConversationColumn26, dBConversationColumn27, dBConversationColumn28, dBConversationColumn29, dBConversationColumn30, dBConversationColumn31, dBConversationColumn32, dBConversationColumn33, dBConversationColumn34, dBConversationColumn35, dBConversationColumn36, dBConversationColumn37, dBConversationColumn38, dBConversationColumn39, dBConversationColumn40, dBConversationColumn41, dBConversationColumn42, dBConversationColumn43, dBConversationColumn44, dBConversationColumn45, dBConversationColumn46, dBConversationColumn47, dBConversationColumn48};
            $VALUES = dBConversationColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBConversationColumnArr);
        }

        public static DBConversationColumn valueOf(String str) {
            return (DBConversationColumn) Enum.valueOf(DBConversationColumn.class, str);
        }

        public DBConversationColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0719  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x05da  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G3(com.bytedance.im.core.db.wrapper.ICursor r68, com.bytedance.im.core.db.model.IMConversationBuildParams r69, java.util.List<com.bytedance.im.core.model.Conversation> r70, com.bytedance.im.core.db.model.ConversationInitParam r71) {
        /*
            Method dump skipped, instructions count: 2176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao.G3(com.bytedance.im.core.db.wrapper.ICursor, com.bytedance.im.core.db.model.IMConversationBuildParams, java.util.List, com.bytedance.im.core.db.model.ConversationInitParam):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x07e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x039f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x06ef  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0884  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0897  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b4(com.bytedance.im.core.db.wrapper.ICursor r97, java.util.List<com.bytedance.im.core.model.Conversation> r98, com.bytedance.im.core.db.model.ConversationInitParam r99) {
        /*
            Method dump skipped, instructions count: 3501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao.b4(com.bytedance.im.core.db.wrapper.ICursor, java.util.List, com.bytedance.im.core.db.model.ConversationInitParam):void");
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS conversation_list(");
        DBConversationColumn[] dBConversationColumnArrValues = DBConversationColumn.values();
        int length = dBConversationColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBConversationColumn dBConversationColumn = dBConversationColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBConversationColumn.getKey());
            sb2.append(' ');
            sb2.append(dBConversationColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 < dBConversationColumnArrValues.length - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append(");");
            }
            i++;
            i2 = i3;
        }
        getSPUtils().setAllowPagination();
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final List<String> L3() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("deleteAllMarkedConversation");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBConversationColumn.COLUMN_DELETED.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            String[] strArr = {ProfileManager.VERSION};
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                while (iCursorX3.moveToNext()) {
                    String string2 = iCursorX3.getString(columnIndex);
                    if (string2 != null) {
                        arrayList.add(string2);
                    }
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                h3().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMConversationDao.getAllMarkedConversation()", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        h3().close(iCursor);
        getReportManager().reportDBCost("SplitDbIMConversationDao.getAllMarkedConversation()", jCurrentTimeMillis);
        return arrayList;
    }

    public final List<Conversation> W3() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("updateConversationSortOrder");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(DBConversationColumn.COLUMN_SORT_ORDER.getKey());
            sb2.append("<?");
            sb.append(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(sb);
            A3("", sb);
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{"0"});
            if (iCursorX3 != null) {
                a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                h3().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMConversationDao.getNeedUpdateSortOrderConversation()", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        h3().close(iCursor);
        getReportManager().reportDBCost("SplitDbIMConversationDao.getNeedUpdateSortOrderConversation()", jCurrentTimeMillis);
        return arrayList;
    }

    public final List<String> getAllConversationId() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getAllConversationId");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb3.append("=0");
            sb.append(StringBuilderCache.release(sb3));
            Intrinsics.checkNotNull(sb);
            z3("", sb);
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                while (iCursorX3.moveToNext()) {
                    String string2 = iCursorX3.getString(columnIndex);
                    if (string2 != null) {
                        arrayList.add(string2);
                    }
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                h3().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMConversationDao.getAllConversationId()", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        h3().close(iCursor);
        getReportManager().reportDBCost("SplitDbIMConversationDao.getAllConversationId()", jCurrentTimeMillis);
        return arrayList;
    }

    public final String V3() {
        StringBuilder sb = new StringBuilder("SELECT ");
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        for (DBConversationColumn dBConversationColumn : DBConversationColumn.getEntries()) {
            sb2.setLength(0);
            sb2.append("conv");
            sb2.append(".");
            sb2.append(dBConversationColumn.getKey());
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
        }
        for (SplitDbIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn : SplitDbIMConversationCoreDao.DBConversationCoreColumn.getEntries()) {
            sb2.setLength(0);
            sb2.append("core");
            sb2.append(".");
            sb2.append(dBConversationCoreColumn.getKey());
            sb2.append(" AS ");
            sb2.append(K3("core", dBConversationCoreColumn.getKey()));
            String string2 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            arrayList.add(string2);
        }
        for (SplitDbIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn : SplitDbIMConversationSettingDao.DBConversationSettingColumn.getEntries()) {
            sb2.setLength(0);
            sb2.append("setting");
            sb2.append(".");
            sb2.append(dBConversationSettingColumn.getKey());
            sb2.append(" AS ");
            sb2.append(K3("setting", dBConversationSettingColumn.getKey()));
            String string3 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            arrayList.add(string3);
        }
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
        sb.append(" FROM conversation_list conv LEFT JOIN conversation_core core ON conv.");
        DBConversationColumn dBConversationColumn2 = DBConversationColumn.COLUMN_ID;
        sb.append(dBConversationColumn2.getKey());
        sb.append(" = core.");
        sb.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.getKey());
        sb.append(" LEFT JOIN conversation_setting setting ON conv.");
        sb.append(dBConversationColumn2.getKey());
        sb.append(" = setting.");
        sb.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
        D3("conv", sb);
        String string4 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        return string4;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int Z3() {
        /*
            Method dump skipped, instructions count: 825
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao.Z3():int");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMConversationDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final String O3(String str) {
        int[] iArr = {2};
        String key = DBConversationColumn.COLUMN_STATUS.getKey();
        if (str.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('.');
            sb.append(key);
            key = StringBuilderCache.release(sb);
        }
        int i = iArr[0];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('(');
        sb2.append(key);
        sb2.append(" & ");
        sb2.append(i);
        sb2.append(")=");
        sb2.append(0);
        return StringBuilderCache.release(sb2);
    }

    public final String T3(String str) {
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" ORDER BY ");
            sb.append(E3(DBConversationColumn.COLUMN_SORT_ORDER.getKey(), str));
            sb.append(" DESC");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" ORDER BY ");
        sb2.append(E3(DBConversationColumn.COLUMN_SORT_ORDER.getKey(), str));
        sb2.append(" DESC, ");
        sb2.append(E3(DBConversationColumn.COLUMN_UPDATED_TIME.getKey(), str));
        sb2.append(" DESC");
        return StringBuilderCache.release(sb2);
    }

    public final String U3(ConversationInitParam conversationInitParam) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            sb.append(V3());
            str = "conv";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SELECT * FROM conversation_list");
            str = "";
            D3("", sb2);
            sb.append((CharSequence) sb2);
        }
        if (conversationInitParam.LIZ) {
            sb.append(T3(str));
            if (conversationInitParam.LIZ && conversationInitParam.LIZJ > 0) {
                sb.append(" LIMIT ");
                sb.append(conversationInitParam.getLimit());
            }
        } else {
            sb.append(" ORDER BY ");
            sb.append(E3(DBConversationColumn.COLUMN_UPDATED_TIME.getKey(), str));
            sb.append(" DESC");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean deleteConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteConversation: ");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        IMConvDBProxy iMConvDBProxyH3 = h3();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        boolean zDelete = iMConvDBProxyH3.delete("conversation_list", StringBuilderCache.release(sb2), new String[]{str});
        getReportManager().reportDBCost("SplitDbIMConversationDao.deleteConversation(String)", jCurrentTimeMillis);
        return zDelete;
    }

    public final String P3(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = "";
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBConversationColumn.COLUMN_SHORT_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            String[] strArr = {String.valueOf(j)};
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                String string2 = iCursorX3.getString(iCursorX3.getColumnIndex(dBConversationColumn.getKey()));
                if (string2 != null) {
                    str = string2;
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                h3().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationIdByShortId(Long)", jCurrentTimeMillis);
                return str;
            } catch (Throwable th) {
            }
        }
        h3().close(iCursor);
        getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationIdByShortId(Long)", jCurrentTimeMillis);
        return str;
    }

    public final int S3(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT ");
        DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_STATUS;
        sb.append(dBConversationColumn.getKey());
        sb.append(" FROM conversation_list WHERE ");
        sb.append(DBConversationColumn.COLUMN_ID.getKey());
        sb.append("=?;");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getConversationStatus:");
        sb2.append(str);
        logDbFlow(StringBuilderCache.release(sb2));
        int iLIZIZ = 0;
        ICursor iCursor = null;
        try {
            ICursor iCursorX3 = h3().x3(strRelease, false, new String[]{str});
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    iLIZIZ = C20431614qN.LIZIZ(iCursorX3, this.imSdkContext, dBConversationColumn.getKey());
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                h3().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationStatus(String)", jCurrentTimeMillis);
                return iLIZIZ;
            } catch (Throwable th) {
            }
        }
        h3().close(iCursor);
        getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationStatus(String)", jCurrentTimeMillis);
        return iLIZIZ;
    }

    public final boolean markDeleteConversation(final String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markDeleteConversation:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        final ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.getKey(), "");
        contentValues.put(DBConversationColumn.COLUMN_DELETED.getKey(), (Integer) 1);
        contentValues.put(DBConversationColumn.COLUMN_DELETE_TIME.getKey(), Long.valueOf(System.currentTimeMillis()));
        contentValues.put(DBConversationColumn.COLUMN_LOCAL_INFO.getKey(), "");
        contentValues.put(DBConversationColumn.COLUMN_HAS_MORE.getKey(), (Integer) 1);
        contentValues.putNull(DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey());
        if (!this.imSdkContext.isPigeon()) {
            contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX_V1.getKey(), Long.valueOf(getSPUtils().F3(str)));
        }
        contentValues.put(DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.getKey(), (Integer) 0);
        contentValues.put(DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey(), (Integer) 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        final String strRelease = StringBuilderCache.release(sb2);
        final String[] strArr = {str};
        boolean zBooleanValue = ((Boolean) h3().u3("markDeleteConversation", new Function0<Boolean>() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao$markDeleteConversation$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if (this.this$0.h3().update("conversation_list", contentValues, strRelease, strArr) > 0) {
                    z = true;
                    this.this$0.o3().deleteConversation(str);
                    this.this$0.p3().deleteConversation(str);
                    this.this$0.q3().delete(str);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        })).booleanValue();
        if (zBooleanValue) {
            s3().forceDeleteAllMsg(str);
        }
        getReportManager().reportDBCost("SplitDbIMConversationDao.markDeleteConversation(String)", jCurrentTimeMillis);
        return zBooleanValue;
    }

    public final ContentValues I3(Conversation conversation) {
        ContentValues contentValues = new ContentValues();
        String key = DBConversationColumn.COLUMN_ID.getKey();
        String conversationId = conversation.getConversationId();
        String str = "";
        if (conversationId == null) {
            conversationId = "";
        }
        contentValues.put(key, conversationId);
        contentValues.put(DBConversationColumn.COLUMN_SHORT_ID.getKey(), Long.valueOf(conversation.getConversationShortId()));
        contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_INDEX_V1.getKey(), Long.valueOf(conversation.getLastMessageIndex()));
        contentValues.put(DBConversationColumn.COLUMN_UPDATED_TIME.getKey(), Long.valueOf(conversation.getUpdatedTime()));
        contentValues.put(DBConversationColumn.COLUMN_UNREAD_COUNT.getKey(), Long.valueOf(conversation.getUnreadCount()));
        String key2 = DBConversationColumn.COLUMN_TICKET.getKey();
        String ticket = conversation.getTicket();
        if (ticket == null) {
            ticket = "";
        }
        contentValues.put(key2, ticket);
        contentValues.put(DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey(), Integer.valueOf(conversation.getConversationType()));
        contentValues.put(DBConversationColumn.COLUMN_CONVERSATION_ROLE.getKey(), Integer.valueOf(conversation.getRole()));
        contentValues.put(DBConversationColumn.COLUMN_DRAFTED_TIME.getKey(), Long.valueOf(conversation.getDraftTime()));
        String key3 = DBConversationColumn.COLUMN_DRAFT_CONTENT.getKey();
        String draftContent = conversation.getDraftContent();
        if (draftContent == null) {
            draftContent = "";
        }
        contentValues.put(key3, draftContent);
        contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX_V1.getKey(), Long.valueOf(conversation.getMinIndex()));
        if (getIMClient().getOptions().serializeExtOpt) {
            String key4 = DBConversationColumn.COLUMN_LOCAL_INFO.getKey();
            String localExtStrOpt = conversation.getLocalExtStrOpt();
            if (localExtStrOpt == null) {
                localExtStrOpt = "";
            }
            contentValues.put(key4, localExtStrOpt);
        } else {
            String key5 = DBConversationColumn.COLUMN_LOCAL_INFO.getKey();
            String localExtStr = conversation.getLocalExtStr();
            if (localExtStr == null) {
                localExtStr = "";
            }
            contentValues.put(key5, localExtStr);
        }
        contentValues.put(DBConversationColumn.COLUMN_READ_INDEX_V1.getKey(), Long.valueOf(conversation.getReadIndex()));
        contentValues.put(DBConversationColumn.COLUMN_INBOX_TYPE.getKey(), Integer.valueOf(conversation.getInboxType()));
        contentValues.put(DBConversationColumn.COLUMN_IS_MEMBER.getKey(), Integer.valueOf(conversation.isMember() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_HAS_MORE.getKey(), Integer.valueOf(conversation.hasMore() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_MEMBER_COUNT.getKey(), Integer.valueOf(conversation.getMemberCount()));
        contentValues.put(DBConversationColumn.COLUMN_STATUS.getKey(), Integer.valueOf(conversation.getStatus()));
        String key6 = DBConversationColumn.COLUMN_PARTICIPANT.getKey();
        String memberStr = conversation.getMemberStr();
        if (memberStr == null) {
            memberStr = "";
        }
        contentValues.put(key6, memberStr);
        String key7 = DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.getKey();
        String lastShowMessageUuid = conversation.getLastShowMessageUuid();
        if (lastShowMessageUuid != null) {
            str = lastShowMessageUuid;
        }
        contentValues.put(key7, str);
        contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.getKey(), Long.valueOf(conversation.getLastMessageOrderIndex()));
        contentValues.put(DBConversationColumn.COLUMN_IS_STRANGER.getKey(), Integer.valueOf(conversation.isStranger() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey(), Integer.valueOf(conversation.isInStrangerBox() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_STRANGER_VERSION.getKey(), Long.valueOf(conversation.getStrangerVersion()));
        contentValues.put(DBConversationColumn.COLUMN_SORT_ORDER.getKey(), Long.valueOf(getIMConversationDaoDelegate().C(conversation)));
        contentValues.put(DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey(), Long.valueOf(conversation.getUnreadDemoteTime()));
        contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX_V2.getKey(), Long.valueOf(conversation.getMinIndexV2()));
        contentValues.put(DBConversationColumn.COLUMN_MAX_INDEX_V2.getKey(), Long.valueOf(conversation.getMaxIndexV2()));
        contentValues.put(DBConversationColumn.COLUMN_READ_INDEX_V2.getKey(), Long.valueOf(conversation.getReadIndexV2()));
        contentValues.put(DBConversationColumn.COLUMN_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getReadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_DELETED.getKey(), Integer.valueOf(conversation.getDeleted()));
        contentValues.put(DBConversationColumn.COLUMN_DELETE_TIME.getKey(), Long.valueOf(conversation.getDeleteTime()));
        contentValues.put(DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.getKey(), Long.valueOf(conversation.getBizUnreadCount()));
        contentValues.put(DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey(), conversation.getLabelListStr());
        if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
            contentValues.put(DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey(), conversation.getLastHintMessageUuid());
        }
        contentValues.put(DBConversationColumn.COLUMN_IS_FOLDED.getKey(), Integer.valueOf(conversation.isFolded() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_ROOT_MSG_UUID.getKey(), conversation.getRootMessageClientId());
        contentValues.put(DBConversationColumn.COLUMN_ROOT_MSG_ID.getKey(), Long.valueOf(conversation.getRootMessageId()));
        contentValues.put(DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.getKey(), Long.valueOf(conversation.getRootConversationShortId()));
        contentValues.put(DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantUnreadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadImportantBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadImportantReadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadImportantUnreadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadMessageCount()));
        contentValues.put(DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS.getKey(), Integer.valueOf(conversation.getThreadSubscribeStatus()));
        return contentValues;
    }

    public final List<Conversation> getStrangerConversations(int i, int i2) {
        return X3(0, i2, -1L, -1L, -1L, false, false);
    }

    public final String E3(String str, String str2) {
        if (str2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('.');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public final String K3(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final void y3(String str, StringBuilder sb) {
        if (getIMClient().getOptions().enableNotDisplayConversation) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" AND ");
            sb2.append(O3(str));
            sb.append(StringBuilderCache.release(sb2));
        }
    }

    public static void C3(String str, StringBuilder sb) {
        boolean z;
        String strRelease;
        String strRelease2;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            strRelease = DBConversationColumn.COLUMN_IS_STRANGER.getKey();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('.');
            sb2.append(DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" AND ");
        sb3.append(strRelease);
        sb3.append("=0 ");
        sb.append(StringBuilderCache.release(sb3));
        if (str.length() == 0) {
            strRelease2 = DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey();
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append('.');
            sb4.append(DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
            strRelease2 = StringBuilderCache.release(sb4);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(" AND ");
        sb5.append(strRelease2);
        sb5.append("=0 ");
        sb.append(StringBuilderCache.release(sb5));
    }

    public static void z3(String str, StringBuilder sb) {
        String strRelease;
        if (str.length() == 0) {
            strRelease = DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('.');
            sb2.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" AND ");
        sb3.append(strRelease);
        sb3.append(" IN (");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(IMEnum.ConversationType.SINGLE_CHAT);
        sb4.append(',');
        sb.append(StringBuilderCache.release(sb4));
        sb.append(String.valueOf(IMEnum.ConversationType.GROUP_CHAT));
        sb.append(")");
    }

    public final void A3(String str, StringBuilder sb) {
        String strRelease;
        if (getCommonUtil().l3()) {
            if (str.length() == 0) {
                strRelease = DBConversationColumn.COLUMN_DELETED.getKey();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('.');
                sb2.append(DBConversationColumn.COLUMN_DELETED.getKey());
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(strRelease);
            sb3.append("=0");
            sb.append(StringBuilderCache.release(sb3));
        }
    }

    public final void B3(String str, StringBuilder sb) {
        String strRelease;
        if (getFoldGroupBoxManager().g3()) {
            if (str.length() == 0) {
                strRelease = DBConversationColumn.COLUMN_IS_FOLDED.getKey();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('.');
                sb2.append(DBConversationColumn.COLUMN_IS_FOLDED.getKey());
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(strRelease);
            sb3.append("=0");
            sb.append(StringBuilderCache.release(sb3));
        }
    }

    public final void D3(String str, StringBuilder sb) {
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" WHERE ");
        sb2.append(E3(DBConversationColumn.COLUMN_IS_STRANGER.getKey(), str));
        sb2.append("=0");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" AND ");
        sb3.append(E3(DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey(), str));
        sb3.append("=0");
        sb.append(StringBuilderCache.release(sb3));
        z3(str, sb);
        A3(str, sb);
        B3(str, sb);
        y3(str, sb);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" AND ");
        sb4.append(E3(DBConversationColumn.COLUMN_SORT_ORDER.getKey(), str));
        sb4.append(">0");
        sb.append(StringBuilderCache.release(sb4));
    }

    public final void LLZIL(long j, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey(), Long.valueOf(j));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DBConversationColumn.COLUMN_ID.getKey());
            sb.append("=?");
            h3().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{str});
            getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationUnreadDowngradeTime(String,Long)", jCurrentTimeMillis);
        }
    }

    public final boolean d4(int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setConversationStatus conversationId: ");
        sb.append(str);
        sb.append(", status: ");
        sb.append(i);
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationColumn.COLUMN_STATUS.getKey(), Integer.valueOf(i));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        if (h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
            z = false;
        }
        getReportManager().reportDBCost("SplitDbIMConversationDao.setConversationStatus(String,Int)", jCurrentTimeMillis);
        return z;
    }

    public final void updateConversationLastHintMsgUuid(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            ContentValues contentValues = new ContentValues();
            if (str2 == null) {
                contentValues.putNull(DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey());
            } else {
                contentValues.put(DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey(), str2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DBConversationColumn.COLUMN_ID.getKey());
            sb.append("=?");
            h3().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{str});
            getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationLastHintMsgUuid(String,String)", jCurrentTimeMillis);
        }
    }

    public final void updateConversationLastShowMsgUuid(Conversation conversation, Message message) {
        String conversationId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0 && message != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(conversationId);
            logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.getKey(), message.getUuid());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(DBConversationColumn.COLUMN_ID.getKey());
                sb2.append("=?");
                h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId});
                getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationLastShowMsgUuid(Conversation,Message)", jCurrentTimeMillis);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ucon3lassmsuu", "java/lang/Throwable", ProfileManager.VERSION);
                loge("updateConversationLastShowMsgUuid", th);
                IMMonitor.LIZLLL(this.imSdkContext, th);
            }
        }
    }

    public final boolean updateConversationSortOrder(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setConversationSortOrder cid:");
        sb.append(str);
        sb.append(", sortOrder:");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationColumn.COLUMN_SORT_ORDER.getKey(), Long.valueOf(j));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        if (h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
            z = false;
        }
        getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationSortOrder(String,Long)", jCurrentTimeMillis);
        return z;
    }

    public final boolean updateLocalExt(String str, Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        String key = DBConversationColumn.COLUMN_LOCAL_INFO.getKey();
        getConvertUtils().getClass();
        contentValues.put(key, ConvertUtils.s3(map));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        if (h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
            z = false;
        }
        getReportManager().reportDBCost("SplitDbIMConversationDao.updateLocalExt(String,Map)", jCurrentTimeMillis);
        return z;
    }

    public final String R3(int i, int i2) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            sb.append(V3());
            str = "conv";
        } else {
            sb.append("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            str = "";
            sb2.append(E3(DBConversationColumn.COLUMN_IS_STRANGER.getKey(), ""));
            sb2.append("=0");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(E3(DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey(), ""));
            sb3.append("=0");
            sb.append(StringBuilderCache.release(sb3));
            z3("", sb);
            A3("", sb);
            B3("", sb);
            y3("", sb);
        }
        sb.append(T3(str));
        sb.append(" LIMIT ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean updateConversation(Conversation conversation, boolean z) {
        String conversationId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateConversation:");
            sb.append(conversation.getConversationId());
            logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValuesI3 = I3(conversation);
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
                contentValuesI3.remove(dBConversationColumn.getKey());
                if (TextUtils.isEmpty(conversation.getTicket())) {
                    contentValuesI3.remove(DBConversationColumn.COLUMN_TICKET.getKey());
                }
                if (conversation.getConversationShortId() <= 0) {
                    contentValuesI3.remove(DBConversationColumn.COLUMN_SHORT_ID.getKey());
                }
                if (!z) {
                    contentValuesI3.remove(DBConversationColumn.COLUMN_IS_STRANGER.getKey());
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(dBConversationColumn.getKey());
                sb2.append("=?");
                if (h3().update("conversation_list", contentValuesI3, StringBuilderCache.release(sb2), new String[]{conversation.getConversationId()}) > 0) {
                    z2 = true;
                }
                getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversation(Conversation,Boolean)", jCurrentTimeMillis);
                return z2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ucon3", "java/lang/Throwable", ProfileManager.VERSION);
                loge("updateConversation", th);
                IMMonitor.LIZLLL(this.imSdkContext, th);
            }
        }
        return z2;
    }

    public final List Q3(int i, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inbox: ");
        sb.append(0);
        sb.append(", stranger: ");
        sb.append(true);
        logDbFlow(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SELECT ");
            DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
            sb3.append(dBConversationColumn.getKey());
            sb3.append(" FROM conversation_list");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb4.append('=');
            sb4.append(1);
            sb2.append(StringBuilderCache.release(sb4));
            Intrinsics.checkNotNull(sb2);
            z3("", sb2);
            if (getCommonUtil().m3()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND ");
                sb5.append(DBConversationColumn.COLUMN_DELETED.getKey());
                sb5.append("=0");
                sb2.append(StringBuilderCache.release(sb5));
            }
            if (z) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                sb6.append(DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
                sb6.append(">0");
                sb2.append(StringBuilderCache.release(sb6));
            }
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                while (iCursorX3.moveToNext()) {
                    String string2 = iCursorX3.getString(columnIndex);
                    if (string2 != null) {
                        arrayList.add(string2);
                    }
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                h3().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationIds(Int,Boolean,Boolean,Int)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        h3().close(iCursor);
        getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationIds(Int,Boolean,Boolean,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    public final List<Conversation> getConversationBySortOrderByType(int[] iArr, long j) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (getIMClient().getOptions().paginationLoad && getIMClient().isPagination()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sortOrder:");
            sb.append(j);
            logDbFlow(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            ICursor iCursor = null;
            try {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("SELECT * FROM conversation_list");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE ");
                sb3.append(DBConversationColumn.COLUMN_IS_STRANGER.getKey());
                sb3.append("=0");
                sb2.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
                sb4.append("=0");
                sb2.append(StringBuilderCache.release(sb4));
                Intrinsics.checkNotNull(sb2);
                A3("", sb2);
                A3("", sb2);
                y3("", sb2);
                if (iArr != null) {
                    int i = 0;
                    if (iArr.length != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(" AND ");
                        sb5.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
                        sb5.append(" IN (");
                        sb2.append(StringBuilderCache.release(sb5));
                        int length = iArr.length;
                        int i2 = 0;
                        while (i < length) {
                            int i3 = i2 + 1;
                            sb2.append(iArr[i]);
                            if (i2 < iArr.length - 1) {
                                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                            i++;
                            i2 = i3;
                        }
                        sb2.append(")");
                    }
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                sb6.append(DBConversationColumn.COLUMN_SORT_ORDER.getKey());
                sb6.append('=');
                sb6.append(j);
                sb2.append(StringBuilderCache.release(sb6));
                sb2.append(T3(""));
                IMConvDBProxy iMConvDBProxyH3 = h3();
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    a4(iCursorX3, arrayList, null);
                    iCursor = iCursorX3;
                }
            } finally {
                try {
                    h3().close(iCursor);
                    getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationBySortOrderByType(IntArray,Long)", jCurrentTimeMillis);
                    return arrayList;
                } catch (Throwable th) {
                }
            }
            h3().close(iCursor);
            getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationBySortOrderByType(IntArray,Long)", jCurrentTimeMillis);
            return arrayList;
        }
        logDbFlow("failed");
        return new ArrayList();
    }

    public final void a4(ICursor iCursor, List<Conversation> list, ConversationInitParam conversationInitParam) {
        G3(iCursor, new IMConversationBuildParams(), list, conversationInitParam);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.Conversation] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final Conversation getConversation(String str, boolean z, boolean z2) {
        boolean z3;
        Conversation conversation;
        ICursor iCursor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        ?? F3 = 0;
        Conversation conversation2 = null;
        F3 = 0;
        if (z3) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConversation cid:");
        sb.append(str);
        sb.append(", fullInfo:");
        sb.append(z);
        logDbFlow(StringBuilderCache.release(sb));
        try {
            StringBuilder sb2 = new StringBuilder("SELECT * FROM conversation_list");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBConversationColumn.COLUMN_ID.getKey());
            sb3.append("=?");
            sb2.append(StringBuilderCache.release(sb3));
            if (getCommonUtil().l3() && !z2) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(DBConversationColumn.COLUMN_DELETED.getKey());
                sb4.append("=0");
                sb2.append(StringBuilderCache.release(sb4));
            }
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                    iMConversationBuildParams.LIZIZ(z);
                    F3 = F3(iCursorX3, iMConversationBuildParams, null);
                    conversation2 = F3;
                }
                conversation = conversation2;
                F3 = iCursorX3;
            } else {
                conversation = null;
            }
            try {
                getReportManager().reportDBCost("SplitDbIMConversationDao.getConversation(String,Boolean,Boolean)", jCurrentTimeMillis);
                iCursor = F3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "gcon3", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("getConversation", th);
                    IMMonitor.LIZLLL(this.imSdkContext, th);
                    iCursor = F3;
                    return conversation;
                } finally {
                    h3().close(F3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            conversation = F3;
        }
        return conversation;
    }

    public final void J3(Map<String, UnReadCountInfo> map, Map<String, String> map2, Map<String, String> map3) {
        Collection collectionEmptySet;
        if (map.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) map;
        for (Object obj : linkedHashMap2.keySet()) {
            Object obj2 = ((HashMap) map2).get(obj);
            Object obj3 = ((HashMap) map3).get(obj);
            if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint() && obj3 != null) {
                linkedHashMap.put(obj3, obj);
            } else if (obj2 != null) {
                linkedHashMap.put(obj2, obj);
            }
        }
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (linkedHashMap.isEmpty()) {
            collectionEmptySet = SetsKt__SetsKt.emptySet();
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : ((LinkedHashMap) splitDbIMMsgDaoS3.L3(linkedHashMap)).entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                Map map4 = (Map) entry.getValue();
                try {
                    StringsKt.clear(sb);
                    int i = 0;
                    for (Map.Entry entry2 : map4.entrySet()) {
                        int iIntValue2 = ((Number) entry2.getKey()).intValue();
                        splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
                        String strB3 = IMMessageDBProxy.B3(iIntValue, iIntValue2);
                        List list = (List) entry2.getValue();
                        try {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SELECT ");
                            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID;
                            sb2.append(dBMsgColumn.getKey());
                            sb2.append(" FROM ");
                            sb2.append(strB3);
                            sb.append(StringBuilderCache.release(sb2));
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(" WHERE ");
                            sb3.append(dBMsgColumn.getKey());
                            sb3.append(" IN (");
                            sb.append(StringBuilderCache.release(sb3));
                            sb.append(splitDbIMMsgDaoS3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
                            sb.append(")");
                            if (i < map4.size() - 1) {
                                sb.append(" UNION ");
                            }
                            i++;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "filexi2", "java/lang/Throwable", ProfileManager.VERSION);
                                splitDbIMMsgDaoS3.loge("filterExists", th);
                                IMMonitor.LIZLLL(splitDbIMMsgDaoS3.imSdkContext, th);
                            } finally {
                                splitDbIMMsgDaoS3.getIMMessageDBProxy().close((ICursor) null);
                            }
                        }
                    }
                    IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ICursor iCursorG3 = iMMessageDBProxy.G3(iIntValue, string, null);
                    if (iCursorG3 != null) {
                        int columnIndex = iCursorG3.getColumnIndex(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
                        while (iCursorG3.moveToNext()) {
                            String string2 = iCursorG3.getString(columnIndex);
                            if (string2 != null) {
                                linkedHashSet.add(string2);
                            }
                        }
                    } else {
                        iCursorG3 = null;
                    }
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorG3);
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            splitDbIMMsgDaoS3.logDbFlow("filterExists");
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.filterExists(Map)", jCurrentTimeMillis);
            collectionEmptySet = linkedHashSet;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionEmptySet, 10));
        Iterator it = collectionEmptySet.iterator();
        while (it.hasNext()) {
            arrayList.add(linkedHashMap.get(it.next()));
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj4 : linkedHashMap2.keySet()) {
            if (!set.contains(obj4)) {
                arrayList2.add(obj4);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            map.remove(it2.next());
        }
    }

    public final List M3(int i, long j, boolean z) {
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getLatestConversation");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
            sb2.append('=');
            sb2.append(IMEnum.ConversationType.CONSULT_CHAT);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(DBConversationColumn.COLUMN_CONVERSATION_ROLE.getKey());
            sb3.append('=');
            if (!z) {
                i2 = IMEnum.ConversationRole.CUSTOMER_SERVICE;
            } else {
                i2 = IMEnum.ConversationRole.USER;
            }
            sb3.append(i2);
            sb.append(StringBuilderCache.release(sb3));
            Intrinsics.checkNotNull(sb);
            A3("", sb);
            if (j != -1) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
                sb4.append('<');
                sb4.append(j);
                sb.append(StringBuilderCache.release(sb4));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ORDER BY ");
            sb5.append(DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
            sb5.append(" DESC");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" LIMIT ");
            sb6.append(i);
            sb.append(StringBuilderCache.release(sb6));
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                h3().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMConversationDao.getConsultConversationList(Boolean,Long,Int)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        h3().close(iCursor);
        getReportManager().reportDBCost("SplitDbIMConversationDao.getConsultConversationList(Boolean,Long,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    public final Conversation F3(ICursor iCursor, IMConversationBuildParams iMConversationBuildParams, Consumer<Conversation> consumer) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        List<Long> memberIdList;
        List<Member> memberList;
        Message lastShowMsgOpt;
        Message lastHintMessageOpt;
        ConversationCoreInfo conversationCoreInfo;
        ConversationSettingInfo conversationSettingInfo;
        List<Message> unreadSelfMentionedMsg;
        Map<String, String> conversationAllKV;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildConversation cursor=");
        sb.append(iCursor);
        sb.append(" fullInfo=");
        sb.append(iMConversationBuildParams);
        logd(StringBuilderCache.release(sb));
        Conversation conversation = new Conversation(getModuleDepend());
        String string = iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_ID.getKey()));
        conversation.setConversationId(string);
        conversation.setConversationShortId(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_SHORT_ID.getKey()));
        conversation.setUpdatedTime(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_UPDATED_TIME.getKey()));
        conversation.setUnreadCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_UNREAD_COUNT.getKey()));
        conversation.setTicket(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_TICKET.getKey())));
        conversation.setConversationType(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey()));
        conversation.setRole(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_CONVERSATION_ROLE.getKey()));
        H3(conversation, iCursor, -1, -1);
        conversation.setMinIndex(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_MIN_INDEX_V1.getKey()));
        try {
            if (getIMClient().getOptions().serializeExtOpt) {
                conversation.setLocalExtStrOpt(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LOCAL_INFO.getKey())));
            } else {
                conversation.setLocalExtStr(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LOCAL_INFO.getKey())));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "bucon3", "java/lang/Throwable", ProfileManager.VERSION);
            loge("IMConversationDao setLocalExtStr error", th);
            getIMPerfMonitor().monitorLocalExtError(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LOCAL_INFO.getKey())), th);
        }
        conversation.setReadIndex(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_READ_INDEX_V1.getKey()));
        conversation.setLastMessageIndex(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_LAST_MSG_INDEX_V1.getKey()));
        conversation.setInboxType(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_INBOX_TYPE.getKey()));
        boolean z5 = false;
        if (C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_IS_MEMBER.getKey()) == 1) {
            z = true;
        } else {
            z = false;
        }
        conversation.setIsMember(z);
        if (C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_HAS_MORE.getKey()) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        conversation.setHasMore(z2);
        conversation.setMemberCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_MEMBER_COUNT.getKey()));
        conversation.setStatus(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_STATUS.getKey()));
        conversation.setMemberStr(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_PARTICIPANT.getKey())));
        conversation.setLastShowMessageUuid(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.getKey())));
        conversation.setUnreadDemoteTime(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey()));
        conversation.setLastMessageOrderIndex(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.getKey()));
        if (C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_IS_STRANGER.getKey()) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        conversation.setStranger(z3);
        if (C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey()) == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        conversation.setInStrangerBox(z4);
        conversation.setStrangerVersion(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_STRANGER_VERSION.getKey()));
        conversation.setMinIndexV2(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_MIN_INDEX_V2.getKey()));
        conversation.setMaxIndexV2(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_MAX_INDEX_V2.getKey()));
        conversation.setReadIndexV2(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_READ_INDEX_V2.getKey()));
        conversation.setBadgeCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_BADGE_COUNT.getKey()));
        conversation.setReadBadgeCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_READ_BADGE_COUNT.getKey()));
        conversation.setDeleted(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_DELETED.getKey()));
        conversation.setDeleteTime(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_DELETE_TIME.getKey()));
        conversation.setLabelListStr(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey())));
        if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
            conversation.setLastHintMessageUuid(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey())));
        }
        conversation.setBizUnreadCount(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.getKey()));
        conversation.setSortOrder(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_SORT_ORDER.getKey()));
        if (C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_IS_FOLDED.getKey()) == 1) {
            z5 = true;
        }
        conversation.setFolded(z5);
        conversation.setRootMessageClientId(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_ROOT_MSG_UUID.getKey())));
        conversation.setRootMessageId(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_ROOT_MSG_ID.getKey()));
        conversation.setRootConversationShortId(C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.getKey()));
        conversation.setTotalThreadImportantBadgeCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT.getKey()));
        conversation.setTotalThreadImportantReadBadgeCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.getKey()));
        conversation.setTotalThreadImportantUnreadBadgeCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey()));
        conversation.setThreadImportantBadgeCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT.getKey()));
        conversation.setThreadImportantReadBadgeCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT.getKey()));
        conversation.setThreadImportantUnreadBadgeCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey()));
        conversation.setThreadMessageCount(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT.getKey()));
        conversation.setThreadSubscribeStatus(C20431614qN.LIZIZ(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS.getKey()));
        Map<String, String> mutableMap = null;
        if (!iMConversationBuildParams.fullInfo && !iMConversationBuildParams.buildNeedMember) {
            memberIdList = null;
            memberList = null;
        } else {
            if (conversation.isSingleChat() && ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                memberIdList = null;
            } else {
                memberIdList = o3().getMemberIdList(string);
            }
            if (conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                memberList = o3().getMemberList(string);
            } else {
                memberList = null;
            }
        }
        if (!iMConversationBuildParams.fullInfo && !iMConversationBuildParams.buildNeedLastMsg) {
            lastShowMsgOpt = null;
            lastHintMessageOpt = null;
        } else {
            lastShowMsgOpt = s3().getLastShowMsgOpt(conversation);
            if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
                lastHintMessageOpt = s3().getLastHintMessageOpt(conversation, lastShowMsgOpt);
            } else {
                lastHintMessageOpt = null;
            }
            logi("lastMsg Opt");
        }
        if (!iMConversationBuildParams.fullInfo && !iMConversationBuildParams.buildNeedCore) {
            conversationCoreInfo = null;
        } else {
            conversationCoreInfo = getIMConversationCoreDaoDelegate().get(string);
        }
        if (!iMConversationBuildParams.fullInfo && !iMConversationBuildParams.buildNeedSetting) {
            conversationSettingInfo = null;
        } else {
            conversationSettingInfo = getIMConversationSettingDaoDelegate().get(string);
        }
        if (!iMConversationBuildParams.fullInfo && !iMConversationBuildParams.buildNeedUnreadSelfMentionedMsg) {
            unreadSelfMentionedMsg = null;
        } else if (!conversation.isGroupChat() && ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
            unreadSelfMentionedMsg = null;
        } else {
            unreadSelfMentionedMsg = getIMMentionDaoDelegate().getUnreadSelfMentionedMsg(string, conversation.getReadIndex());
        }
        if (!iMConversationBuildParams.fullInfo && !iMConversationBuildParams.buildNeedKv) {
            conversationAllKV = null;
        } else {
            conversationAllKV = getIMConversationKvDaoDelegate().getConversationAllKV(string);
        }
        getIMConversationDaoUtil().updateConversationInfo(conversation, lastShowMsgOpt, conversationCoreInfo, conversationSettingInfo, unreadSelfMentionedMsg);
        IMConversationDaoUtil iMConversationDaoUtil = getIMConversationDaoUtil();
        if (conversationAllKV != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(conversationAllKV);
        }
        iMConversationDaoUtil.fillConversationWithFullInfo(conversation, iMConversationBuildParams, memberIdList, memberList, mutableMap, lastHintMessageOpt);
        if (consumer != null) {
            consumer.accept(conversation);
        }
        return conversation;
    }

    public final void H3(Conversation conversation, ICursor iCursor, int i, int i2) {
        long jLIZLLL;
        String string;
        String conversationId = conversation.getConversationId();
        SPUtils sPUtils = getSPUtils();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conv_draft_content_");
        sb.append(conversationId);
        if (sPUtils.a.contains(sPUtils.f4(StringBuilderCache.release(sb)))) {
            SPUtils sPUtils2 = getSPUtils();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("conv_draft_time_");
            sb2.append(conversationId);
            Object objP3 = sPUtils2.P3(StringBuilderCache.release(sb2), 0L);
            Intrinsics.checkNotNullExpressionValue(objP3, "getValue(...)");
            jLIZLLL = ((Number) objP3).longValue();
            SPUtils sPUtils3 = getSPUtils();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("conv_draft_content_");
            sb3.append(conversationId);
            string = (String) sPUtils3.P3(StringBuilderCache.release(sb3), "");
        } else {
            if (i > 0) {
                jLIZLLL = C20431614qN.LIZJ(iCursor, this.imSdkContext, i, DBConversationColumn.COLUMN_DRAFTED_TIME.getKey());
            } else {
                jLIZLLL = C20431614qN.LIZLLL(iCursor, this.imSdkContext, DBConversationColumn.COLUMN_DRAFTED_TIME.getKey());
            }
            if (i2 > 0) {
                string = iCursor.getString(i);
            } else {
                string = iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_DRAFT_CONTENT.getKey()));
            }
        }
        conversation.setDraftTime(jLIZLLL);
        conversation.setDraftContent(string);
    }

    public final void c4(Map<String, String> map, Map<String, Message> map2, Map<String, String> map3, Map<String, Message> map4) {
        ArrayList arrayList;
        if (map.isEmpty() && map3.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.putAll(map3);
        SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
        splitDbIMMsgDaoS3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (linkedHashMap.isEmpty()) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : ((LinkedHashMap) splitDbIMMsgDaoS3.L3(linkedHashMap)).entrySet()) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                Map map5 = (Map) entry.getValue();
                try {
                    StringsKt.clear(sb);
                    int i = 0;
                    for (Map.Entry entry2 : map5.entrySet()) {
                        int iIntValue2 = ((Number) entry2.getKey()).intValue();
                        splitDbIMMsgDaoS3.getIMMessageDBProxy().getClass();
                        String strB3 = IMMessageDBProxy.B3(iIntValue, iIntValue2);
                        List list = (List) entry2.getValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SELECT rowid, * FROM ");
                        sb2.append(strB3);
                        sb.append(StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" WHERE ");
                        sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey());
                        sb3.append(" IN (");
                        sb.append(StringBuilderCache.release(sb3));
                        sb.append(splitDbIMMsgDaoS3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(") AND ");
                        sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey());
                        sb4.append("=0");
                        sb.append(StringBuilderCache.release(sb4));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(" AND ");
                        sb5.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey());
                        sb5.append("=0");
                        sb.append(StringBuilderCache.release(sb5));
                        if (i < map5.size() - 1) {
                            sb.append(" UNION ");
                        }
                        i++;
                    }
                    IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgDaoS3.getIMMessageDBProxy();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ICursor iCursorG3 = iMMessageDBProxy.G3(iIntValue, string, null);
                    if (iCursorG3 != null) {
                        SplitDbIMMsgDao.C3(splitDbIMMsgDaoS3, iCursorG3, arrayList, false, null, 124);
                    } else {
                        iCursorG3 = null;
                    }
                    splitDbIMMsgDaoS3.getIMMessageDBProxy().close(iCursorG3);
                } finally {
                    try {
                    } finally {
                    }
                }
            }
            splitDbIMMsgDaoS3.getReportManager().reportDBCost("SplitDbIMMsgDao.batchGetMsgByUuid(Map)", jCurrentTimeMillis);
            splitDbIMMsgDaoS3.H3(arrayList);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Message message = (Message) it.next();
            map2.put(message.getUuid(), message);
        }
        map4.putAll(map2);
    }

    public final String N3(int[] iArr, long j, long j2, int i, boolean z) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            sb.append(V3());
            str = "conv";
        } else {
            sb.append("SELECT * FROM conversation_list");
            str = "";
            D3("", sb);
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" AND ");
            sb2.append(E3(DBConversationColumn.COLUMN_UNREAD_COUNT.getKey(), str));
            sb2.append(">0");
            sb.append(StringBuilderCache.release(sb2));
        }
        if (iArr != null) {
            int i2 = 0;
            if (iArr.length != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" AND ");
                sb3.append(E3(DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey(), str));
                sb3.append(" IN (");
                sb.append(StringBuilderCache.release(sb3));
                int length = iArr.length;
                int i3 = 0;
                while (i2 < length) {
                    int i4 = i3 + 1;
                    sb.append(iArr[i2]);
                    if (i3 < iArr.length - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    i2++;
                    i3 = i4;
                }
                sb.append(")");
            }
        }
        sb.append(" AND ");
        sb.append(E3(DBConversationColumn.COLUMN_SORT_ORDER.getKey(), str));
        sb.append(" BETWEEN ");
        sb.append(j2);
        sb.append(" AND ");
        sb.append(j);
        sb.append(T3(str));
        sb.append(" LIMIT ");
        sb.append(i);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final List<Conversation> getConversationBelowSortOrder(int[] iArr, long j, long j2, int i, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (getIMClient().getOptions().paginationLoad && getIMClient().isPagination()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("maxSortOrder: ");
            sb.append(j);
            sb.append(", minSortOrder: ");
            sb.append(j2);
            sb.append(", limit: ");
            sb.append(i);
            logDbFlow(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            ICursor iCursor = null;
            try {
                ICursor iCursorX3 = h3().x3(N3(iArr, j, j2, i, z), false, null);
                if (iCursorX3 != null) {
                    if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
                        b4(iCursorX3, arrayList, null);
                    } else {
                        a4(iCursorX3, arrayList, null);
                    }
                    iCursor = iCursorX3;
                }
            } finally {
                try {
                    h3().close(iCursor);
                    getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationBelowSortOrder(IntArray,Long,Long,Int,Boolean)", jCurrentTimeMillis);
                    return arrayList;
                } catch (Throwable th) {
                }
            }
            h3().close(iCursor);
            getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationBelowSortOrder(IntArray,Long,Long,Int,Boolean)", jCurrentTimeMillis);
            return arrayList;
        }
        return new ArrayList();
    }

    public final List X3(int i, int i2, long j, long j2, long j3, boolean z, boolean z2) {
        String key;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inbox: ");
        sb.append(0);
        sb.append(", limit: ");
        sb.append(i2);
        sb.append(", maxUpdatedTime: ");
        sb.append(j);
        sb.append(", minUpdatedTime: ");
        sb.append(j3);
        sb.append(", minVersion: ");
        sb.append(j2);
        logDbFlow(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb2 = new StringBuilder("SELECT * FROM conversation_list");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ((");
            sb3.append(DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb3.append("=1");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(DBConversationColumn.COLUMN_INBOX_TYPE.getKey());
            sb4.append('=');
            sb4.append(0);
            sb2.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
            sb5.append('=');
            sb5.append(IMEnum.ConversationType.SINGLE_CHAT);
            sb2.append(StringBuilderCache.release(sb5));
            if (j2 > 0) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                sb6.append(DBConversationColumn.COLUMN_STRANGER_VERSION.getKey());
                sb6.append('>');
                sb6.append(j2);
                sb2.append(StringBuilderCache.release(sb6));
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(") OR (");
            sb7.append(DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
            sb7.append("=1");
            sb2.append(StringBuilderCache.release(sb7));
            if (getCommonUtil().l3()) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" AND ");
                sb8.append(DBConversationColumn.COLUMN_DELETED.getKey());
                sb8.append("=0");
                sb2.append(StringBuilderCache.release(sb8));
            }
            sb2.append("))");
            if (j != -1) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" AND ");
                sb9.append(DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
                sb9.append('<');
                sb9.append(j);
                sb2.append(StringBuilderCache.release(sb9));
            }
            if (j3 != -1) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(" AND ");
                sb10.append(DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
                sb10.append('>');
                sb10.append(j3);
                sb2.append(StringBuilderCache.release(sb10));
            }
            if (z) {
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(" AND ");
                sb11.append(DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
                sb11.append(">0");
                sb2.append(StringBuilderCache.release(sb11));
            }
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append(" AND ");
            DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_SORT_ORDER;
            sb12.append(dBConversationColumn.getKey());
            sb12.append(">0");
            sb2.append(StringBuilderCache.release(sb12));
            if (!z2) {
                key = DBConversationColumn.COLUMN_UPDATED_TIME.getKey();
            } else {
                key = dBConversationColumn.getKey();
            }
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(" ORDER BY ");
            sb13.append(key);
            sb13.append(" DESC");
            sb2.append(StringBuilderCache.release(sb13));
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(" LIMIT ");
            sb14.append(i2);
            sb2.append(StringBuilderCache.release(sb14));
            IMConvDBProxy iMConvDBProxyH3 = h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                a4(iCursorX3, arrayList, null);
            } else {
                iCursorX3 = null;
            }
            h3().close(iCursorX3);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "gstr6con16", "java/lang/Throwable", ProfileManager.VERSION);
                loge("getStrangerConversations");
                IMMonitor.LIZLLL(this.imSdkContext, th);
            } finally {
                h3().close((ICursor) null);
            }
        }
        getReportManager().reportDBCost("SplitDbIMConversationDao.getStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
        return arrayList;
    }
}
