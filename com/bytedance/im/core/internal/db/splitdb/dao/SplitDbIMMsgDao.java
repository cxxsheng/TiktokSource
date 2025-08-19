package com.bytedance.im.core.internal.db.splitdb.dao;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.splitdb.IMMessageDBHelper;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMAttachmentDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMentionDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgKvDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgPropertyDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbQueryMessageParam;
import com.bytedance.im.core.model.DbUpdateMessageParam;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.RangeList;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes37.dex */
public final class SplitDbIMMsgDao extends SplitDbBaseDao {
    public static final /* synthetic */ int a = 0;

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBMsgColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBMsgColumn[] $VALUES;
        public static final DBMsgColumn COLUMN_CONTENT;
        public static final DBMsgColumn COLUMN_CONTENT_BYTE;
        public static final DBMsgColumn COLUMN_CONVERSATION_ID;
        public static final DBMsgColumn COLUMN_CONVERSATION_SHORT_ID;
        public static final DBMsgColumn COLUMN_CONVERSATION_TYPE;
        public static final DBMsgColumn COLUMN_CREATED_TIME;
        public static final DBMsgColumn COLUMN_DELETED;
        public static final DBMsgColumn COLUMN_EXT;
        public static final DBMsgColumn COLUMN_INDEX_V1;
        public static final DBMsgColumn COLUMN_INDEX_V2;
        public static final DBMsgColumn COLUMN_LABEL_LIST_STR;
        public static final DBMsgColumn COLUMN_LOCAL_INFO;
        public static final DBMsgColumn COLUMN_MSG_TYPE;
        public static final DBMsgColumn COLUMN_MSG_UUID;
        public static final DBMsgColumn COLUMN_NEED_BUILD_FTS_INDEX;
        public static final DBMsgColumn COLUMN_NET_STATUS;
        public static final DBMsgColumn COLUMN_ORDER_INDEX;
        public static final DBMsgColumn COLUMN_READ_STATUS;
        public static final DBMsgColumn COLUMN_SEC_SENDER;
        public static final DBMsgColumn COLUMN_SENDER;
        public static final DBMsgColumn COLUMN_SERVER_ID;
        public static final DBMsgColumn COLUMN_STATUS;
        public static final DBMsgColumn COLUMN_SUB_MSG_TYPE;
        public static final DBMsgColumn COLUMN_TABLE_FLAG;
        public static final DBMsgColumn COLUMN_THREAD_ID;
        public static final DBMsgColumn COLUMN_VERSION;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBMsgColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBMsgColumn[] values() {
            return (DBMsgColumn[]) $VALUES.clone();
        }

        static {
            DBMsgColumn dBMsgColumn = new DBMsgColumn("COLUMN_MSG_UUID", 0, "msg_uuid", "TEXT PRIMARY KEY");
            COLUMN_MSG_UUID = dBMsgColumn;
            DBMsgColumn dBMsgColumn2 = new DBMsgColumn("COLUMN_SERVER_ID", 1, "msg_server_id", "BIGINT");
            COLUMN_SERVER_ID = dBMsgColumn2;
            DBMsgColumn dBMsgColumn3 = new DBMsgColumn("COLUMN_CONVERSATION_ID", 2, "conversation_id", "TEXT NOT NULL");
            COLUMN_CONVERSATION_ID = dBMsgColumn3;
            DBMsgColumn dBMsgColumn4 = new DBMsgColumn("COLUMN_CONVERSATION_SHORT_ID", 3, "conversation_short_id", "BIGINT");
            COLUMN_CONVERSATION_SHORT_ID = dBMsgColumn4;
            DBMsgColumn dBMsgColumn5 = new DBMsgColumn("COLUMN_CONVERSATION_TYPE", 4, "conversation_type", "INTEGER");
            COLUMN_CONVERSATION_TYPE = dBMsgColumn5;
            DBMsgColumn dBMsgColumn6 = new DBMsgColumn("COLUMN_MSG_TYPE", 5, "type", "INTEGER");
            COLUMN_MSG_TYPE = dBMsgColumn6;
            DBMsgColumn dBMsgColumn7 = new DBMsgColumn("COLUMN_INDEX_V1", 6, "index_in_conversation", "BIGINT");
            COLUMN_INDEX_V1 = dBMsgColumn7;
            DBMsgColumn dBMsgColumn8 = new DBMsgColumn("COLUMN_ORDER_INDEX", 7, "order_index", "BIGINT");
            COLUMN_ORDER_INDEX = dBMsgColumn8;
            DBMsgColumn dBMsgColumn9 = new DBMsgColumn("COLUMN_STATUS", 8, "status", "INTEGER");
            COLUMN_STATUS = dBMsgColumn9;
            DBMsgColumn dBMsgColumn10 = new DBMsgColumn("COLUMN_NET_STATUS", 9, "net_status", "INTEGER");
            COLUMN_NET_STATUS = dBMsgColumn10;
            DBMsgColumn dBMsgColumn11 = new DBMsgColumn("COLUMN_VERSION", 10, "version", "INTEGER");
            COLUMN_VERSION = dBMsgColumn11;
            DBMsgColumn dBMsgColumn12 = new DBMsgColumn("COLUMN_DELETED", 11, "deleted", "INTEGER");
            COLUMN_DELETED = dBMsgColumn12;
            DBMsgColumn dBMsgColumn13 = new DBMsgColumn("COLUMN_CREATED_TIME", 12, "created_time", "INTEGER");
            COLUMN_CREATED_TIME = dBMsgColumn13;
            DBMsgColumn dBMsgColumn14 = new DBMsgColumn("COLUMN_SENDER", 13, "sender", "BIGINT");
            COLUMN_SENDER = dBMsgColumn14;
            DBMsgColumn dBMsgColumn15 = new DBMsgColumn("COLUMN_CONTENT", 14, MiPushMessage.KEY_CONTENT, "TEXT");
            COLUMN_CONTENT = dBMsgColumn15;
            DBMsgColumn dBMsgColumn16 = new DBMsgColumn("COLUMN_EXT", 15, "ext", "TEXT");
            COLUMN_EXT = dBMsgColumn16;
            DBMsgColumn dBMsgColumn17 = new DBMsgColumn("COLUMN_LOCAL_INFO", 16, "local_info", "TEXT");
            COLUMN_LOCAL_INFO = dBMsgColumn17;
            DBMsgColumn dBMsgColumn18 = new DBMsgColumn("COLUMN_READ_STATUS", 17, "read_status", "INTEGER");
            COLUMN_READ_STATUS = dBMsgColumn18;
            DBMsgColumn dBMsgColumn19 = new DBMsgColumn("COLUMN_SEC_SENDER", 18, "sec_sender", "TEXT");
            COLUMN_SEC_SENDER = dBMsgColumn19;
            DBMsgColumn dBMsgColumn20 = new DBMsgColumn("COLUMN_INDEX_V2", 19, "index_in_conversation_v2", "BIGINT default -1");
            COLUMN_INDEX_V2 = dBMsgColumn20;
            DBMsgColumn dBMsgColumn21 = new DBMsgColumn("COLUMN_TABLE_FLAG", 20, "table_flag", "BIGINT default 0");
            COLUMN_TABLE_FLAG = dBMsgColumn21;
            DBMsgColumn dBMsgColumn22 = new DBMsgColumn("COLUMN_NEED_BUILD_FTS_INDEX", 21, "need_build_fts_index", "INTEGER default 1");
            COLUMN_NEED_BUILD_FTS_INDEX = dBMsgColumn22;
            DBMsgColumn dBMsgColumn23 = new DBMsgColumn("COLUMN_LABEL_LIST_STR", 22, "label_list_str", "TEXT");
            COLUMN_LABEL_LIST_STR = dBMsgColumn23;
            DBMsgColumn dBMsgColumn24 = new DBMsgColumn("COLUMN_CONTENT_BYTE", 23, "content_byte", "BLOB");
            COLUMN_CONTENT_BYTE = dBMsgColumn24;
            DBMsgColumn dBMsgColumn25 = new DBMsgColumn("COLUMN_THREAD_ID", 24, "thread_id", "TEXT");
            COLUMN_THREAD_ID = dBMsgColumn25;
            DBMsgColumn dBMsgColumn26 = new DBMsgColumn("COLUMN_SUB_MSG_TYPE", 25, "sub_type", "INTEGER DEFAULT -1");
            COLUMN_SUB_MSG_TYPE = dBMsgColumn26;
            DBMsgColumn[] dBMsgColumnArr = {dBMsgColumn, dBMsgColumn2, dBMsgColumn3, dBMsgColumn4, dBMsgColumn5, dBMsgColumn6, dBMsgColumn7, dBMsgColumn8, dBMsgColumn9, dBMsgColumn10, dBMsgColumn11, dBMsgColumn12, dBMsgColumn13, dBMsgColumn14, dBMsgColumn15, dBMsgColumn16, dBMsgColumn17, dBMsgColumn18, dBMsgColumn19, dBMsgColumn20, dBMsgColumn21, dBMsgColumn22, dBMsgColumn23, dBMsgColumn24, dBMsgColumn25, dBMsgColumn26};
            $VALUES = dBMsgColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBMsgColumnArr);
        }

        public static DBMsgColumn valueOf(String str) {
            return (DBMsgColumn) Enum.valueOf(DBMsgColumn.class, str);
        }

        public DBMsgColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TableFlagEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TableFlagEnum[] $VALUES;
        public static final TableFlagEnum FLAG_ATTACHMENT;
        public static final TableFlagEnum FLAG_MSG_PROPERTY;
        public final long value;

        public static EnumEntries<TableFlagEnum> getEntries() {
            return $ENTRIES;
        }

        public final long getValue() {
            return this.value;
        }

        public static TableFlagEnum[] values() {
            return (TableFlagEnum[]) $VALUES.clone();
        }

        static {
            TableFlagEnum tableFlagEnum = new TableFlagEnum("FLAG_ATTACHMENT", 0, 1L);
            FLAG_ATTACHMENT = tableFlagEnum;
            TableFlagEnum tableFlagEnum2 = new TableFlagEnum("FLAG_MSG_PROPERTY", 1, 2L);
            FLAG_MSG_PROPERTY = tableFlagEnum2;
            TableFlagEnum[] tableFlagEnumArr = {tableFlagEnum, tableFlagEnum2};
            $VALUES = tableFlagEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tableFlagEnumArr);
        }

        public static TableFlagEnum valueOf(String str) {
            return (TableFlagEnum) Enum.valueOf(TableFlagEnum.class, str);
        }

        public TableFlagEnum(String str, int i, long j) {
            this.value = j;
        }
    }

    public static void C3(SplitDbIMMsgDao splitDbIMMsgDao, ICursor iCursor, List list, boolean z, Map map, int i) {
        Map mapEmptyMap;
        ICursor iCursorH3;
        SplitDbIMMsgKvDao.DBMsgKvColumn dBMsgKvColumn;
        SplitDbIMMsgKvDao.DBMsgKvColumn dBMsgKvColumn2;
        LinkedHashMap linkedHashMap;
        ICursor iCursorG3;
        LinkedHashMap linkedHashMap2;
        IMMessageDBProxy iMMessageDBProxy;
        ICursor iCursorG32;
        Map map2 = map;
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        boolean z2 = (i & 16) != 0;
        boolean z3 = (i & 32) != 0;
        boolean z4 = (i & 64) != 0;
        boolean zIsMsgTableFlagUpdated = splitDbIMMsgDao.getSPUtils().isMsgTableFlagUpdated();
        int columnIndex = iCursor.getColumnIndex("rowid");
        int columnIndex2 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_MSG_UUID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_SERVER_ID.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_TYPE.getKey());
        int columnIndex7 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_MSG_TYPE.getKey());
        int columnIndex8 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_INDEX_V1.getKey());
        int columnIndex9 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
        int columnIndex10 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_STATUS.getKey());
        int columnIndex11 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_NET_STATUS.getKey());
        int columnIndex12 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_VERSION.getKey());
        int columnIndex13 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_DELETED.getKey());
        int columnIndex14 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CREATED_TIME.getKey());
        int columnIndex15 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_SENDER.getKey());
        int columnIndex16 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONTENT.getKey());
        int columnIndex17 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONTENT_BYTE.getKey());
        int columnIndex18 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_EXT.getKey());
        int columnIndex19 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_LOCAL_INFO.getKey());
        int columnIndex20 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_READ_STATUS.getKey());
        int columnIndex21 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_SEC_SENDER.getKey());
        int columnIndex22 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_INDEX_V2.getKey());
        int columnIndex23 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_TABLE_FLAG.getKey());
        int columnIndex24 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.getKey());
        int columnIndex25 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_LABEL_LIST_STR.getKey());
        int columnIndex26 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_THREAD_ID.getKey());
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        String conversationId = "";
        while (iCursor.moveToNext()) {
            Message message = new Message(splitDbIMMsgDao.getModuleDepend());
            message.setRowId(iCursor.getLong(columnIndex));
            message.setUuid(iCursor.getString(columnIndex2));
            message.setMsgId(Math.max(iCursor.getLong(columnIndex3), 0L));
            message.setConversationId(iCursor.getString(columnIndex4));
            conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            message.setConversationShortId(iCursor.getLong(columnIndex5));
            message.setConversationType(iCursor.getInt(columnIndex6));
            message.setMsgType(iCursor.getInt(columnIndex7));
            message.setIndex(iCursor.getLong(columnIndex8));
            message.setOrderIndex(iCursor.getLong(columnIndex9));
            message.setMsgStatus(iCursor.getInt(columnIndex10));
            message.setSvrStatus(iCursor.getInt(columnIndex11));
            message.setVersion(iCursor.getLong(columnIndex12));
            message.setDeleted(iCursor.getInt(columnIndex13));
            message.setCreatedAt(iCursor.getLong(columnIndex14));
            message.setSender(iCursor.getLong(columnIndex15));
            message.setContent(iCursor.getString(columnIndex16));
            message.setContentByte(iCursor.getBlob(columnIndex17));
            message.setExtStr(iCursor.getString(columnIndex18));
            message.setLocalExtStr(iCursor.getString(columnIndex19));
            message.setReadStatus(iCursor.getInt(columnIndex20));
            message.setSecSender(iCursor.getString(columnIndex21));
            message.setIndexInConversationV2(iCursor.getLong(columnIndex22));
            message.setNeedBuildFtsIndex(iCursor.getInt(columnIndex24));
            message.setLabelListStr(iCursor.getString(columnIndex25));
            message.setThreadId(iCursor.getString(columnIndex26));
            message.setTableFlag(iCursor.getLong(columnIndex23));
            if (z) {
                if (zIsMsgTableFlagUpdated) {
                    if (splitDbIMMsgDao.getCommonUtil().hasProperty(message.getTableFlag(), TableFlagEnum.FLAG_ATTACHMENT.getValue())) {
                        linkedHashMap3.put(message.getUuid(), message.getConversationId());
                    }
                    if (z4 && splitDbIMMsgDao.getCommonUtil().hasProperty(message.getTableFlag(), TableFlagEnum.FLAG_MSG_PROPERTY.getValue())) {
                        linkedHashMap4.put(message.getUuid(), message.getConversationId());
                    }
                } else {
                    linkedHashMap3.put(message.getUuid(), message.getConversationId());
                    if (z4) {
                        linkedHashMap4.put(message.getUuid(), message.getConversationId());
                    }
                }
                long refMsgId = message.getRefMsgId();
                if (z3 && refMsgId > 0) {
                    String uuid = message.getUuid();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ref_");
                    sb.append(refMsgId);
                    linkedHashMap5.put(uuid, StringBuilderCache.release(sb));
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z2) {
                splitDbIMMsgDao.getIMClient().getBridge().attachMessageContent(message, true);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > PageSessionHandleDelay.DEFAULT) {
                if (map2 != null) {
                    map2.put("rd_msg_id", Long.valueOf(message.getMsgId()));
                    map2.put("rd_msg_type", Integer.valueOf(message.getMsgType()));
                    map2.put("rd_attach_msg_cost", Long.valueOf(jCurrentTimeMillis2));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("attachMessageContent too long, duration=");
                sb2.append(jCurrentTimeMillis2);
                sb2.append(" msgId=");
                sb2.append(message.getMsgId());
                sb2.append(" msgType=");
                sb2.append(message.getMsgType());
                sb2.append(" cid=");
                sb2.append(conversationId);
                splitDbIMMsgDao.loge(StringBuilderCache.release(sb2));
            }
            ((ArrayList) list).add(message);
        }
        if (!linkedHashMap3.isEmpty()) {
            SplitDbIMAttachmentDao splitDbIMAttachmentDaoL3 = splitDbIMMsgDao.l3();
            splitDbIMAttachmentDaoL3.getClass();
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (linkedHashMap3.isEmpty()) {
                linkedHashMap2 = new LinkedHashMap();
            } else {
                linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap3.entrySet()) {
                    String str = (String) entry.getValue();
                    String str2 = (String) entry.getKey();
                    if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                        int iZ3 = splitDbIMAttachmentDaoL3.getIMMessageDBProxy().z3(str);
                        List arrayList = (List) linkedHashMap6.get(Integer.valueOf(iZ3));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(str2);
                        linkedHashMap6.put(Integer.valueOf(iZ3), arrayList);
                    }
                }
                for (Map.Entry entry2 : linkedHashMap6.entrySet()) {
                    int iIntValue = ((Number) entry2.getKey()).intValue();
                    for (List list2 : SplitDbBaseDao.x3(LivePhotoEditExperiments.DEFAULT, (List) entry2.getValue())) {
                        try {
                            StringBuilder sb3 = new StringBuilder();
                            try {
                                sb3.append("SELECT * FROM attachment");
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(" WHERE ");
                                try {
                                    sb4.append(SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_UUID.getKey());
                                    sb4.append(" IN (");
                                    sb3.append(StringBuilderCache.release(sb4));
                                    sb3.append(splitDbIMAttachmentDaoL3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2));
                                    sb3.append(")");
                                    ArrayList arrayList2 = new ArrayList();
                                    IMMessageDBProxy iMMessageDBProxy2 = splitDbIMAttachmentDaoL3.getIMMessageDBProxy();
                                    String string = sb3.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                    iCursorG32 = iMMessageDBProxy2.G3(iIntValue, string, null);
                                    if (iCursorG32 != null) {
                                        SplitDbIMAttachmentDao.z3(iCursorG32, arrayList2);
                                        Iterator it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            Attachment attachment = (Attachment) it.next();
                                            String msgUuid = attachment.getMsgUuid();
                                            if (msgUuid == null) {
                                                msgUuid = "";
                                            }
                                            List arrayList3 = (List) linkedHashMap2.get(msgUuid);
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(attachment);
                                            linkedHashMap2.put(msgUuid, arrayList3);
                                        }
                                    } else {
                                        iCursorG32 = null;
                                    }
                                    iMMessageDBProxy = splitDbIMAttachmentDaoL3.getIMMessageDBProxy();
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl20", "gatt2ma", "java/lang/Throwable", ProfileManager.VERSION);
                                        splitDbIMAttachmentDaoL3.loge("getAttachmentsMap", th);
                                        IMMonitor.LIZLLL(splitDbIMAttachmentDaoL3.imSdkContext, th);
                                        iMMessageDBProxy = splitDbIMAttachmentDaoL3.getIMMessageDBProxy();
                                        iCursorG32 = null;
                                        iMMessageDBProxy.close(iCursorG32);
                                    } catch (Throwable th2) {
                                        splitDbIMAttachmentDaoL3.getIMMessageDBProxy().close((ICursor) null);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        iMMessageDBProxy.close(iCursorG32);
                    }
                }
                splitDbIMAttachmentDaoL3.getReportManager().reportDBCost("SplitDbIMAttachmentDao.getAttachmentsMap(Map)", jCurrentTimeMillis3);
            }
            if (!linkedHashMap2.isEmpty()) {
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    Message message2 = (Message) it2.next();
                    List<Attachment> list3 = (List) linkedHashMap2.get(message2.getUuid());
                    if (list3 != null) {
                        message2.setAttachments(list3);
                    }
                }
            }
        }
        if (z4 && (!linkedHashMap4.isEmpty())) {
            SplitDbIMMsgPropertyDao splitDbIMMsgPropertyDaoU3 = splitDbIMMsgDao.u3();
            splitDbIMMsgPropertyDaoU3.getClass();
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            if (linkedHashMap4.isEmpty()) {
                linkedHashMap = new LinkedHashMap();
            } else {
                linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                for (Map.Entry entry3 : linkedHashMap4.entrySet()) {
                    String str3 = (String) entry3.getValue();
                    String str4 = (String) entry3.getKey();
                    if (str3 != null && str3.length() != 0 && str4 != null && str4.length() != 0) {
                        int iZ32 = splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().z3(str3);
                        List arrayList4 = (List) linkedHashMap7.get(Integer.valueOf(iZ32));
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(str4);
                        linkedHashMap7.put(Integer.valueOf(iZ32), arrayList4);
                    }
                }
                for (Map.Entry entry4 : linkedHashMap7.entrySet()) {
                    int iIntValue2 = ((Number) entry4.getKey()).intValue();
                    for (List list4 : SplitDbBaseDao.x3(LivePhotoEditExperiments.DEFAULT, (List) entry4.getValue())) {
                        try {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append("SELECT * FROM msg_property_new");
                            StringBuilder sb6 = StringBuilderCache.get();
                            try {
                                sb6.append(" WHERE ");
                                SplitDbIMMsgPropertyDao.DBMsgPropertyColumn dBMsgPropertyColumn = SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID;
                                try {
                                    sb6.append(dBMsgPropertyColumn.getKey());
                                    sb6.append(" IN (");
                                    sb5.append(StringBuilderCache.release(sb6));
                                    sb5.append(splitDbIMMsgPropertyDaoU3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list4));
                                    sb5.append(")");
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(" ORDER BY ");
                                    sb7.append(dBMsgPropertyColumn.getKey());
                                    sb7.append(" ASC, ");
                                    sb5.append(StringBuilderCache.release(sb7));
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append(' ');
                                    sb8.append(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CREATE_TIME.getKey());
                                    sb8.append(" ASC");
                                    sb5.append(StringBuilderCache.release(sb8));
                                    ArrayList arrayList5 = new ArrayList();
                                    IMMessageDBProxy iMMessageDBProxy3 = splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy();
                                    String string2 = sb5.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    iCursorG3 = iMMessageDBProxy3.G3(iIntValue2, string2, null);
                                    if (iCursorG3 != null) {
                                        SplitDbIMMsgPropertyDao.B3(iCursorG3, arrayList5);
                                    } else {
                                        iCursorG3 = null;
                                    }
                                    try {
                                        Iterator it3 = arrayList5.iterator();
                                        while (it3.hasNext()) {
                                            LocalPropertyItem localPropertyItem = (LocalPropertyItem) it3.next();
                                            String str5 = localPropertyItem.msgUuid;
                                            String str6 = localPropertyItem.key;
                                            try {
                                                if (localPropertyItem.deleted != 1 && str5 != null && str6 != null) {
                                                    try {
                                                        Map linkedHashMap8 = (Map) linkedHashMap.get(str5);
                                                        if (linkedHashMap8 == null) {
                                                            linkedHashMap8 = new LinkedHashMap();
                                                        }
                                                        List arrayList6 = (List) linkedHashMap8.get(str6);
                                                        if (arrayList6 == null) {
                                                            arrayList6 = new ArrayList();
                                                        }
                                                        arrayList6.add(localPropertyItem);
                                                        linkedHashMap8.put(str6, arrayList6);
                                                        linkedHashMap.put(str5, linkedHashMap8);
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        try {
                                                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl11", "gmepro10ma", "java/lang/Throwable", ProfileManager.VERSION);
                                                            splitDbIMMsgPropertyDaoU3.loge("getMessagePropertiesMap", th);
                                                            IMMonitor.LIZLLL(splitDbIMMsgPropertyDaoU3.imSdkContext, th);
                                                        } finally {
                                                            splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().close(iCursorG3);
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                            }
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    iCursorG3 = null;
                                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl11", "gmepro10ma", "java/lang/Throwable", ProfileManager.VERSION);
                                    splitDbIMMsgPropertyDaoU3.loge("getMessagePropertiesMap", th);
                                    IMMonitor.LIZLLL(splitDbIMMsgPropertyDaoU3.imSdkContext, th);
                                }
                            } catch (Throwable th9) {
                                th = th9;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                        }
                    }
                }
                splitDbIMMsgPropertyDaoU3.getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.getMessagePropertiesMap(Map,Map)", jCurrentTimeMillis4);
            }
            if (!linkedHashMap.isEmpty()) {
                Iterator it4 = ((ArrayList) list).iterator();
                while (it4.hasNext()) {
                    Message message3 = (Message) it4.next();
                    Map<String, List<LocalPropertyItem>> map3 = (Map) linkedHashMap.get(message3.getUuid());
                    if (map3 != null) {
                        message3.setPropertyItemListMap(map3);
                    }
                }
            }
        }
        if (z3 && (!linkedHashMap5.isEmpty())) {
            SplitDbIMMsgKvDao splitDbIMMsgKvDaoT3 = splitDbIMMsgDao.t3();
            splitDbIMMsgKvDaoT3.getClass();
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            if (conversationId.length() == 0 || linkedHashMap5.isEmpty()) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            } else {
                LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                try {
                    StringBuilder sb9 = new StringBuilder();
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("SELECT ");
                    dBMsgKvColumn = SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_MSG_UUID;
                    sb10.append(dBMsgKvColumn.getKey());
                    sb10.append(", ");
                    dBMsgKvColumn2 = SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_VALUE;
                    sb10.append(dBMsgKvColumn2.getKey());
                    sb9.append(StringBuilderCache.release(sb10));
                    sb9.append(" FROM message_kv");
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(" WHERE ");
                    sb11.append(dBMsgKvColumn.getKey());
                    sb11.append(" IN (");
                    sb11.append(splitDbIMMsgKvDaoT3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, CollectionsKt___CollectionsKt.toList(linkedHashMap5.keySet())));
                    sb11.append(')');
                    sb9.append(StringBuilderCache.release(sb11));
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append(" AND ");
                    sb12.append(SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_KEY.getKey());
                    sb12.append(" IN (");
                    sb12.append(splitDbIMMsgKvDaoT3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, CollectionsKt___CollectionsKt.toList(linkedHashMap5.values())));
                    sb12.append(')');
                    sb9.append(StringBuilderCache.release(sb12));
                    IMMessageDBProxy iMMessageDBProxy4 = splitDbIMMsgKvDaoT3.getIMMessageDBProxy();
                    String string3 = sb9.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    iCursorH3 = iMMessageDBProxy4.H3(conversationId, string3, null);
                } finally {
                    try {
                        iCursorH3 = null;
                        splitDbIMMsgKvDaoT3.getIMMessageDBProxy().close(iCursorH3);
                        splitDbIMMsgKvDaoT3.getReportManager().reportDBCost("SplitDbIMMsgKvDao.batchGet(String,Map)", jCurrentTimeMillis5);
                        mapEmptyMap = linkedHashMap9;
                    } catch (Throwable th11) {
                    }
                }
                if (iCursorH3 != null) {
                    int columnIndex27 = iCursorH3.getColumnIndex(dBMsgKvColumn.getKey());
                    int columnIndex28 = iCursorH3.getColumnIndex(dBMsgKvColumn2.getKey());
                    while (iCursorH3.moveToNext()) {
                        String string4 = iCursorH3.getString(columnIndex27);
                        String string5 = iCursorH3.getString(columnIndex28);
                        if (string4 != null && string4.length() != 0 && string5 != null && string5.length() != 0) {
                            linkedHashMap9.put(string4, string5);
                        }
                    }
                } else {
                    iCursorH3 = null;
                }
                splitDbIMMsgKvDaoT3.getIMMessageDBProxy().close(iCursorH3);
                splitDbIMMsgKvDaoT3.getReportManager().reportDBCost("SplitDbIMMsgKvDao.batchGet(String,Map)", jCurrentTimeMillis5);
                mapEmptyMap = linkedHashMap9;
            }
            if (!mapEmptyMap.isEmpty()) {
                Iterator it5 = ((ArrayList) list).iterator();
                while (it5.hasNext()) {
                    Message message4 = (Message) it5.next();
                    String str7 = (String) mapEmptyMap.get(message4.getUuid());
                    if (str7 != null && str7.length() != 0) {
                        message4.setRefMsg((ReferenceInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str7, ReferenceInfo.class));
                    }
                }
            }
        }
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMMsgDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void E3(Message message) {
        if (TextUtils.equals("40", message.getExtValue("a:hint_type"))) {
            message.getLabelSet().add("留资");
        }
    }

    public final Message G3(Message message) {
        if (message != null) {
            long jB3 = getSPUtils().B3(message.getConversationId());
            if (jB3 > 0 && message.getOrderIndex() <= jB3) {
                return null;
            }
            return message;
        }
        return message;
    }

    public final void H3(List list) {
        if (!list.isEmpty()) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Message message = (Message) it.next();
                long jB3 = getSPUtils().B3(message.getConversationId());
                if (jB3 > 0 && message.getOrderIndex() <= jB3) {
                    it.remove();
                }
            }
        }
    }

    public final Message getLastShowMsgOpt(Conversation conversation) {
        Message lastShowMsg;
        if (conversation == null) {
            return null;
        }
        String lastShowMessageUuid = conversation.getLastShowMessageUuid();
        String conversationId = conversation.getConversationId();
        if ((lastShowMessageUuid == null || lastShowMessageUuid.length() == 0 || conversationId == null || conversationId.length() == 0 || (lastShowMsg = getLastShowMsgByUuid(conversationId, lastShowMessageUuid)) == null) && (lastShowMsg = getLastShowMsg(conversationId)) != null && !Intrinsics.areEqual(lastShowMsg.getUuid(), lastShowMessageUuid)) {
            n3().updateConversationLastShowMsgUuid(conversation, lastShowMsg);
        }
        return lastShowMsg;
    }

    public final void F3(Message message) {
        long jAddProperty = 0;
        if (message.getAttachments() != null) {
            Intrinsics.checkNotNullExpressionValue(message.getAttachments(), "getAttachments(...)");
            if (!r1.isEmpty()) {
                jAddProperty = getCommonUtil().addProperty(0L, TableFlagEnum.FLAG_ATTACHMENT.getValue());
            }
        }
        if (message.getPropertyItemListMap() != null) {
            Intrinsics.checkNotNullExpressionValue(message.getPropertyItemListMap(), "getPropertyItemListMap(...)");
            if (!r1.isEmpty()) {
                jAddProperty = getCommonUtil().addProperty(jAddProperty, TableFlagEnum.FLAG_MSG_PROPERTY.getValue());
            }
        }
        message.setTableFlag(jAddProperty);
    }

    public final String I3(String tableName) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE TABLE IF NOT EXISTS ");
        sb2.append(tableName);
        sb2.append(" (");
        sb.append(StringBuilderCache.release(sb2));
        DBMsgColumn[] dBMsgColumnArrValues = DBMsgColumn.values();
        int length = dBMsgColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBMsgColumn dBMsgColumn = dBMsgColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(dBMsgColumn.getKey());
            sb3.append(' ');
            sb3.append(dBMsgColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb3));
            if (i2 < dBMsgColumnArrValues.length - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append(")");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean forceDeleteAllMsg(final String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        getLeakMsgRepairedRangeStore().update(str, new RangeList(new ArrayList()));
        getCheckRangeListStore().update(str, new RangeList(new ArrayList()));
        final String strC3 = getIMMessageDBProxy().C3(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
        sb.append("=?");
        final String strRelease = StringBuilderCache.release(sb);
        final String[] strArr = {str};
        boolean zBooleanValue = ((Boolean) getIMMessageDBProxy().v3(str, "forceDeleteAllMsg", new Function0<Boolean>() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao$forceDeleteAllMsg$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                boolean zU3 = this.this$0.getIMMessageDBProxy().u3(str, strC3, strRelease, strArr);
                if (zU3) {
                    this.this$0.r3().deleteAll(str);
                    SplitDbIMMsgPropertyDao splitDbIMMsgPropertyDaoU3 = this.this$0.u3();
                    String str2 = str;
                    splitDbIMMsgPropertyDaoU3.getClass();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (str2 != null && str2.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.getKey());
                        sb2.append("=?");
                        splitDbIMMsgPropertyDaoU3.getIMMessageDBProxy().u3(str2, "msg_property_new", StringBuilderCache.release(sb2), new String[]{str2});
                        splitDbIMMsgPropertyDaoU3.getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.deleteConversation(String)", jCurrentTimeMillis2);
                    }
                    this.this$0.l3().deleteConversation(str);
                    SplitDbIMMsgKvDao splitDbIMMsgKvDaoT3 = this.this$0.t3();
                    String str3 = str;
                    splitDbIMMsgKvDaoT3.getClass();
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (str3 != null && str3.length() != 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_CONVERSATION_ID.getKey());
                        sb3.append("=?");
                        splitDbIMMsgKvDaoT3.getIMMessageDBProxy().u3(str3, "message_kv", StringBuilderCache.release(sb3), new String[]{str3});
                        splitDbIMMsgKvDaoT3.getReportManager().reportDBCost("SplitDbIMMsgKvDao.deleteConversation(String)", jCurrentTimeMillis3);
                    }
                }
                return Boolean.valueOf(zU3);
            }
        })).booleanValue();
        getReportManager().reportDBCost("SplitDbIMMsgDao.forceDeleteAllMsg(String)", jCurrentTimeMillis);
        return zBooleanValue;
    }

    public final boolean updateMessage(Message message) {
        String conversationId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        boolean z = true;
        if (conversationId == null || conversationId.length() == 0) {
            return false;
        }
        getAspectWrapper().LLLZIIL(message, "SplitDbIMMsgDao.updateMessage");
        getSendMsgCache().checkUpdate(message);
        F3(message);
        E3(message);
        if (IMMessageDBProxy.I3(getIMMessageDBProxy(), conversationId, getIMMessageDBProxy().C3(conversationId), D3(message)) <= 0) {
            z = false;
        }
        getReportManager().reportDBCost("SplitDbIMMsgDao.updateMessage(Message)", jCurrentTimeMillis);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end, svrId:");
        sb.append(message.getMsgId());
        sb.append(", uuid:");
        sb.append(message.getUuid());
        sb.append(", result:");
        sb.append(z);
        logDbFlow(StringBuilderCache.release(sb));
        return z;
    }

    public final Map<Integer, Map<Integer, List<String>>> L3(Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            String conversationId = (String) entry.getValue();
            String str = (String) entry.getKey();
            if (conversationId != null && conversationId.length() != 0 && str != null && str.length() != 0) {
                int iZ3 = getIMMessageDBProxy().z3(conversationId);
                Map linkedHashMap2 = (Map) linkedHashMap.get(Integer.valueOf(iZ3));
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                getIMMessageDBProxy().getClass();
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                IMMessageDBHelper.h.getClass();
                int iAbs = Math.abs(conversationId.hashCode()) % 1;
                List arrayList = (List) linkedHashMap2.get(Integer.valueOf(iAbs));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(str);
                linkedHashMap2.put(Integer.valueOf(iAbs), arrayList);
                linkedHashMap.put(Integer.valueOf(iZ3), linkedHashMap2);
            }
        }
        return linkedHashMap;
    }

    public final ContentValues D3(Message message) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgColumn.COLUMN_MSG_UUID.getKey(), message.getUuid());
        long jMax = Math.max(message.getMsgId(), 0L);
        if (getSPUtils().V3() && message.getMsgStatus() == 1 && message.getMsgId() <= 0) {
            jMax = -1;
        }
        contentValues.put(DBMsgColumn.COLUMN_SERVER_ID.getKey(), Long.valueOf(jMax));
        contentValues.put(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey(), message.getConversationId());
        contentValues.put(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.getKey(), Long.valueOf(message.getConversationShortId()));
        contentValues.put(DBMsgColumn.COLUMN_CONVERSATION_TYPE.getKey(), Integer.valueOf(message.getConversationType()));
        contentValues.put(DBMsgColumn.COLUMN_MSG_TYPE.getKey(), Integer.valueOf(message.getMsgType()));
        contentValues.put(DBMsgColumn.COLUMN_INDEX_V1.getKey(), Long.valueOf(message.getIndex()));
        contentValues.put(DBMsgColumn.COLUMN_ORDER_INDEX.getKey(), Long.valueOf(message.getOrderIndex()));
        contentValues.put(DBMsgColumn.COLUMN_STATUS.getKey(), Integer.valueOf(message.getMsgStatus()));
        contentValues.put(DBMsgColumn.COLUMN_NET_STATUS.getKey(), Integer.valueOf(message.getSvrStatus()));
        contentValues.put(DBMsgColumn.COLUMN_VERSION.getKey(), Long.valueOf(message.getVersion()));
        contentValues.put(DBMsgColumn.COLUMN_DELETED.getKey(), Integer.valueOf(message.getDeleted()));
        contentValues.put(DBMsgColumn.COLUMN_CREATED_TIME.getKey(), Long.valueOf(message.getCreatedAt()));
        contentValues.put(DBMsgColumn.COLUMN_SENDER.getKey(), Long.valueOf(message.getSender()));
        contentValues.put(DBMsgColumn.COLUMN_CONTENT.getKey(), message.getContent());
        contentValues.put(DBMsgColumn.COLUMN_CONTENT_BYTE.getKey(), message.getContentByte());
        contentValues.put(DBMsgColumn.COLUMN_EXT.getKey(), message.getExtStr());
        contentValues.put(DBMsgColumn.COLUMN_LOCAL_INFO.getKey(), message.getLocalExtStr());
        contentValues.put(DBMsgColumn.COLUMN_READ_STATUS.getKey(), Integer.valueOf(message.getReadStatus()));
        contentValues.put(DBMsgColumn.COLUMN_SEC_SENDER.getKey(), message.getSecSender());
        contentValues.put(DBMsgColumn.COLUMN_INDEX_V2.getKey(), Long.valueOf(message.getIndexInConversationV2()));
        contentValues.put(DBMsgColumn.COLUMN_TABLE_FLAG.getKey(), Long.valueOf(message.getTableFlag()));
        contentValues.put(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.getKey(), Integer.valueOf(message.isNeedBuildFtsIndex()));
        contentValues.put(DBMsgColumn.COLUMN_LABEL_LIST_STR.getKey(), message.getLabelListStr());
        contentValues.put(DBMsgColumn.COLUMN_THREAD_ID.getKey(), message.getThreadId());
        return contentValues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final Message getLastShowMsg(String str) {
        boolean z;
        Message message;
        ICursor iCursor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? B3 = 0;
        Message message2 = null;
        B3 = 0;
        if (z) {
            return null;
        }
        try {
            String strC3 = getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(DBMsgColumn.COLUMN_DELETED.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(DBMsgColumn.COLUMN_NET_STATUS.getKey());
            sb5.append("=?");
            sb.append(StringBuilderCache.release(sb5));
            Intrinsics.checkNotNull(sb);
            y3(str, sb);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" ORDER BY ");
            sb6.append(DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb6.append(" DESC,");
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(' ');
            sb7.append(DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb7.append(" DESC");
            sb.append(StringBuilderCache.release(sb7));
            sb.append(" LIMIT ?");
            String[] strArr = {str, "0", "0", ProfileManager.VERSION};
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    B3 = B3(iCursorH3, true);
                    message2 = B3;
                }
                message = message2;
                B3 = iCursorH3;
            } else {
                message = null;
            }
            try {
                getReportManager().reportDBCost("SplitDbIMMsgDao.getLastShowMsg(String)", jCurrentTimeMillis);
                iCursor = B3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "glassms", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("getLastShowMsg", th);
                    IMMonitor.LIZLLL(this.imSdkContext, th);
                    iCursor = B3;
                    return message;
                } finally {
                    getIMMessageDBProxy().close(B3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            message = B3;
        }
        return message;
    }

    public final List<Message> getMsgByServerIdList(List<Long> list) {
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
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) getIMMessageDBProxy().A3()).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            StringBuilder sb = new StringBuilder();
            getIMMessageDBProxy().getClass();
            Iterator it2 = ((ArrayList) IMMessageDBProxy.D3()).iterator();
            int i = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int iIntValue2 = ((Number) next).intValue();
                getIMMessageDBProxy().getClass();
                String strB3 = IMMessageDBProxy.B3(iIntValue, iIntValue2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT rowid, * FROM ");
                sb2.append(strB3);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE ");
                sb3.append(DBMsgColumn.COLUMN_SERVER_ID.getKey());
                sb3.append(" IN (");
                sb.append(StringBuilderCache.release(sb3));
                sb.append(getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
                sb.append(")");
                if (i < r5.size() - 1) {
                    sb.append(" UNION ");
                }
                i = i2;
            }
            ICursor iCursor = null;
            try {
                IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorG3 = iMMessageDBProxy.G3(iIntValue, string, null);
                if (iCursorG3 != null) {
                    C3(this, iCursorG3, arrayList, false, null, 124);
                    iCursor = iCursorG3;
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        getReportManager().reportDBCost("SplitDbIMMsgDao.getMsgByServerIdList(List)", jCurrentTimeMillis);
        H3(arrayList);
        return arrayList;
    }

    public final boolean markLocalMsgRead(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list.isEmpty()) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String conversationId : list) {
            if (conversationId != null && conversationId.length() != 0) {
                int iZ3 = getIMMessageDBProxy().z3(conversationId);
                Map linkedHashMap2 = (Map) linkedHashMap.get(Integer.valueOf(iZ3));
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                }
                getIMMessageDBProxy().getClass();
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                IMMessageDBHelper.h.getClass();
                int iAbs = Math.abs(conversationId.hashCode()) % 1;
                List arrayList = (List) linkedHashMap2.get(Integer.valueOf(iAbs));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(conversationId);
                linkedHashMap2.put(Integer.valueOf(iAbs), arrayList);
                linkedHashMap.put(Integer.valueOf(iZ3), linkedHashMap2);
            }
        }
        boolean z = true;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                int iIntValue2 = ((Number) entry2.getKey()).intValue();
                getIMMessageDBProxy().getClass();
                String strB3 = IMMessageDBProxy.B3(iIntValue, iIntValue2);
                List list2 = (List) entry2.getValue();
                StringsKt.clear(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UPDATE ");
                sb2.append(strB3);
                sb2.append(" SET ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_READ_STATUS;
                sb2.append(dBMsgColumn.getKey());
                sb2.append("=1");
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE ");
                sb3.append(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb3.append(" IN (");
                sb.append(StringBuilderCache.release(sb3));
                sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(") AND ");
                sb4.append(dBMsgColumn.getKey());
                sb4.append("=0");
                sb.append(StringBuilderCache.release(sb4));
                if (z) {
                    IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    iMMessageDBProxy.getClass();
                    if (iMMessageDBProxy.k3(iMMessageDBProxy.x3(iIntValue, true), string, null)) {
                        z = true;
                    }
                }
                z = false;
            }
        }
        getReportManager().reportDBCost("SplitDbIMMsgDao.markLocalMsgRead(List)", jCurrentTimeMillis);
        return z;
    }

    public final Message getLastHintMessage(String str) {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Message message = null;
        if (z) {
            return null;
        }
        String strC3 = getIMMessageDBProxy().C3(str);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SELECT ");
        sb2.append(DBMsgColumn.COLUMN_MSG_UUID.getKey());
        sb2.append(',');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(' ');
        sb3.append(DBMsgColumn.COLUMN_MSG_TYPE.getKey());
        sb3.append(',');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(' ');
        sb4.append(DBMsgColumn.COLUMN_CONTENT.getKey());
        sb4.append(',');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(' ');
        sb5.append(DBMsgColumn.COLUMN_CONTENT_BYTE.getKey());
        sb5.append(" FROM ");
        sb5.append(strC3);
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(" WHERE ");
        sb6.append(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
        sb6.append("=?");
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(" AND ");
        sb7.append(DBMsgColumn.COLUMN_DELETED.getKey());
        sb7.append("=?");
        sb.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(" AND ");
        sb8.append(DBMsgColumn.COLUMN_NET_STATUS.getKey());
        sb8.append("=?");
        sb.append(StringBuilderCache.release(sb8));
        Intrinsics.checkNotNull(sb);
        y3(str, sb);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(" ORDER BY ");
        sb9.append(DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
        sb9.append(" DESC,");
        sb.append(StringBuilderCache.release(sb9));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(' ');
        sb10.append(DBMsgColumn.COLUMN_CREATED_TIME.getKey());
        sb10.append(" DESC");
        sb.append(StringBuilderCache.release(sb10));
        sb.append(" LIMIT ? OFFSET ?");
        String[] strArr = new String[5];
        strArr[0] = str;
        strArr[1] = "0";
        strArr[2] = "0";
        int i = 10;
        strArr[3] = String.valueOf(10);
        char c = 4;
        strArr[4] = "0";
        int i2 = 0;
        boolean z2 = true;
        while (z2) {
            try {
                strArr[c] = String.valueOf(i2 * 10);
                IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
                if (iCursorH3 != null) {
                    int columnIndex = iCursorH3.getColumnIndex(DBMsgColumn.COLUMN_MSG_UUID.getKey());
                    int columnIndex2 = iCursorH3.getColumnIndex(DBMsgColumn.COLUMN_MSG_TYPE.getKey());
                    int columnIndex3 = iCursorH3.getColumnIndex(DBMsgColumn.COLUMN_CONTENT.getKey());
                    int columnIndex4 = iCursorH3.getColumnIndex(DBMsgColumn.COLUMN_CONTENT_BYTE.getKey());
                    if (iCursorH3.getCount() == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    StringBuilder sb11 = StringBuilderCache.get();
                    try {
                        sb11.append("conversationId=");
                        sb11.append(str);
                        sb11.append(", currentPage=");
                        sb11.append(i2);
                        sb11.append(", pageSize=");
                        sb11.append(10);
                        sb11.append(", offset=");
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        sb11.append(strArr[4]);
                        sb11.append(", hashMore=");
                        sb11.append(z2);
                        logi(StringBuilderCache.release(sb11));
                        while (iCursorH3.moveToNext()) {
                            Message message2 = new Message(getModuleDepend());
                            message2.setUuid(getCommonUtil().getSafeString(iCursorH3.getString(columnIndex)));
                            message2.setMsgType(iCursorH3.getInt(columnIndex2));
                            message2.setContent(getCommonUtil().getSafeString(iCursorH3.getString(columnIndex3)));
                            message2.setContentByte(iCursorH3.getBlob(columnIndex4));
                            if (getAspectWrapper().w2(message2, "SplitDbIMMsgDao.getLastHintMessage")) {
                                Message lastHintMessageByUuid = getLastHintMessageByUuid(str, message2.getUuid());
                                StringBuilder sb12 = StringBuilderCache.get();
                                sb12.append("cid: ");
                                sb12.append(str);
                                sb12.append(", lastHintMessage: ");
                                sb12.append(message2.getUuid());
                                logDbFlow(StringBuilderCache.release(sb12));
                                getReportManager().reportDBCost("SplitDbIMMsgDao.getLastHintMessage(String)", jCurrentTimeMillis);
                                return lastHintMessageByUuid;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "glashinme", "java/lang/Throwable", ProfileManager.VERSION);
                            loge("getLastHintMessage", th);
                            IMMonitor.LIZLLL(this.imSdkContext, th);
                            c = 4;
                            i = 10;
                        } finally {
                            getIMMessageDBProxy().close((ICursor) null);
                        }
                    }
                } else {
                    iCursorH3 = null;
                }
                i2++;
                getIMMessageDBProxy().close(iCursorH3);
                message = null;
            } catch (Throwable th3) {
                th = th3;
            }
            c = 4;
            i = 10;
        }
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("cid: ");
        sb13.append(str);
        sb13.append(", lastHintMessage: null");
        logDbFlow(StringBuilderCache.release(sb13));
        getReportManager().reportDBCost("SplitDbIMMsgDao.getLastHintMessage(String)", jCurrentTimeMillis);
        return message;
    }

    public final Message getLastHintMessageByUuid(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            return getLastShowMsgByUuid(str, str2);
        }
        return null;
    }

    public final void y3(String str, StringBuilder sb) {
        long jB3 = getSPUtils().B3(str);
        if (jB3 > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" AND ");
            sb2.append(DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
            sb2.append('>');
            sb2.append(jB3);
            sb2.append(' ');
            sb.append(StringBuilderCache.release(sb2));
        }
    }

    public final Message A3(ICursor iCursor, DbQueryMessageParam dbQueryMessageParam) {
        Message message = new Message(getModuleDepend());
        if (dbQueryMessageParam.LIZ) {
            message.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_EXT.getKey())));
        }
        if (dbQueryMessageParam.LIZIZ) {
            message.setSvrStatus(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_NET_STATUS.getKey())));
        }
        if (dbQueryMessageParam.LIZJ) {
            message.setDeleted(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_DELETED.getKey())));
        }
        return message;
    }

    public final void M3(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            logDbFlow("markUnSendFail");
            String strC3 = getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UPDATE ");
            sb2.append(strC3);
            sb2.append(" SET ");
            sb2.append(DBMsgColumn.COLUMN_STATUS.getKey());
            sb2.append("=?");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBMsgColumn.COLUMN_MSG_UUID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iMMessageDBProxy.w3(str, string, new String[]{"3", str2});
        }
    }

    public final Message getLastHintMessageOpt(Conversation conversation, Message message) {
        String conversationId = conversation.getConversationId();
        String lastHintMessageUuid = conversation.getLastHintMessageUuid();
        if (!TextUtils.isEmpty(lastHintMessageUuid)) {
            if ((message != null && TextUtils.equals(lastHintMessageUuid, message.getUuid())) || (message = getLastHintMessageByUuid(conversationId, lastHintMessageUuid)) != null || (message = getLastHintMessage(conversationId)) == null) {
                return message;
            }
            n3().updateConversationLastHintMsgUuid(conversation.getConversationId(), message.getUuid());
            return message;
        }
        if (message != null && getAspectWrapper().w2(message, "SplitDbIMMsgDao.getLastHintMessageOpt")) {
            return message;
        }
        return null;
    }

    public final boolean t1(final String str, final String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        final String strC3 = getIMMessageDBProxy().C3(str);
        final ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgColumn.COLUMN_DELETED.getKey(), (Integer) 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_MSG_UUID.getKey());
        sb.append("=?");
        final String strRelease = StringBuilderCache.release(sb);
        final String[] strArr = {str2};
        boolean zBooleanValue = ((Boolean) getIMMessageDBProxy().v3(str, "deleteMsg", new Function0<Boolean>() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao$deleteMsg$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if (this.this$0.getIMMessageDBProxy().J3(contentValues, str, strC3, strRelease, strArr) > 0) {
                    z = true;
                    this.this$0.r3().delete(str, str2);
                    this.this$0.u3().delete(str, str2);
                    this.this$0.l3().delete(str, str2);
                    this.this$0.t3().delete(str, str2);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        })).booleanValue();
        getReportManager().reportDBCost("SplitDbIMMsgDao.deleteMsg(String,String)", jCurrentTimeMillis);
        return zBooleanValue;
    }

    public final boolean LJJJZ(long j, String str) {
        boolean z = true;
        boolean z2 = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        try {
            ICursor iCursorH3 = getIMMessageDBProxy().H3(str, O.C("SELECT ", DBMsgColumn.COLUMN_MSG_UUID.getKey(), " FROM ", getIMMessageDBProxy().C3(str), " WHERE ", DBMsgColumn.COLUMN_CONVERSATION_ID.getKey(), "=? AND ", DBMsgColumn.COLUMN_ORDER_INDEX.getKey(), "<=? LIMIT ?"), new String[]{str, String.valueOf(j), ProfileManager.VERSION});
            if (iCursorH3 != null) {
                if (iCursorH3.getCount() <= 0) {
                    z = false;
                }
                iCursor = iCursorH3;
                z2 = z;
            }
        } finally {
            try {
                getIMMessageDBProxy().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMMsgDao.hasMsgByOrderIndex(String,Long)", jCurrentTimeMillis);
                return z2;
            } catch (Throwable th) {
            }
        }
        getIMMessageDBProxy().close(iCursor);
        getReportManager().reportDBCost("SplitDbIMMsgDao.hasMsgByOrderIndex(String,Long)", jCurrentTimeMillis);
        return z2;
    }

    public final boolean LJJIZ(Message message, DbUpdateMessageParam dbUpdateMessageParam) {
        String conversationId;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        boolean zC3 = true;
        boolean z = false;
        if (conversationId == null || conversationId.length() == 0) {
            return false;
        }
        getAspectWrapper().LLLZIIL(message, "SplitDbIMMsgDao.updateMessage");
        getSendMsgCache().checkUpdate(message);
        F3(message);
        E3(message);
        ContentValues contentValues = new ContentValues();
        DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_MSG_UUID;
        contentValues.put(dBMsgColumn.getKey(), message.getUuid());
        if (dbUpdateMessageParam.LIZ) {
            contentValues.put(DBMsgColumn.COLUMN_STATUS.getKey(), Integer.valueOf(message.getMsgStatus()));
        }
        if (dbUpdateMessageParam.LIZIZ) {
            contentValues.put(DBMsgColumn.COLUMN_CONTENT.getKey(), message.getContent());
            contentValues.put(DBMsgColumn.COLUMN_CONTENT_BYTE.getKey(), message.getContentByte());
        }
        if (dbUpdateMessageParam.LIZJ) {
            contentValues.put(DBMsgColumn.COLUMN_LOCAL_INFO.getKey(), message.getLocalExtStr());
        }
        if (dbUpdateMessageParam.LJFF) {
            contentValues.put(DBMsgColumn.COLUMN_VERSION.getKey(), Long.valueOf(message.getVersion()));
        }
        if (dbUpdateMessageParam.LJI) {
            contentValues.put(DBMsgColumn.COLUMN_EXT.getKey(), message.getExtStr());
        }
        if (dbUpdateMessageParam.LJII) {
            contentValues.put(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.getKey(), Integer.valueOf(message.isNeedBuildFtsIndex()));
        }
        if (dbUpdateMessageParam.LJIIIIZZ) {
            contentValues.put(DBMsgColumn.COLUMN_THREAD_ID.getKey(), message.getThreadId());
        }
        String strC3 = getIMMessageDBProxy().C3(conversationId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dBMsgColumn.getKey());
        sb.append("=?");
        String strRelease = StringBuilderCache.release(sb);
        String[] strArr = {message.getUuid()};
        try {
            iSQLiteDatabaseT3 = getIMMessageDBProxy().t3(conversationId, "SplitDbIMMsgDao.updateMessage");
            if (getIMMessageDBProxy().J3(contentValues, conversationId, strC3, strRelease, strArr) > 0) {
                try {
                    if (dbUpdateMessageParam.LIZLLL) {
                        u3().updateMessageProperty(message);
                    }
                    if (dbUpdateMessageParam.LJ) {
                        zC3 = l3().C3(conversationId, message.getAttachments());
                    }
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "ume", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("updateMessage", th);
                        IMMonitor.LIZLLL(this.imSdkContext, th);
                        getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "SplitDbIMMsgDao.updateMessage", z);
                        zC3 = z;
                        getReportManager().reportDBCost("SplitDbIMMsgDao.updateMessage(Message,UpdateMessageParam)", jCurrentTimeMillis);
                        return zC3;
                    } catch (Throwable th2) {
                        getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "SplitDbIMMsgDao.updateMessage", z);
                        throw th2;
                    }
                }
            } else {
                zC3 = false;
            }
            getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "SplitDbIMMsgDao.updateMessage", zC3);
        } catch (Throwable th3) {
            th = th3;
        }
        getReportManager().reportDBCost("SplitDbIMMsgDao.updateMessage(Message,UpdateMessageParam)", jCurrentTimeMillis);
        return zC3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [long] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final Message LLLLLZ(long j, boolean z) {
        ICursor iCursorG3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) getIMMessageDBProxy().A3()).iterator();
        String[] strArr = null;
        Message messageB3 = null;
        ?? G3 = jCurrentTimeMillis;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            StringsKt.clear(sb);
            try {
                getIMMessageDBProxy().getClass();
                Iterator it2 = ((ArrayList) IMMessageDBProxy.D3()).iterator();
                int i = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    int iIntValue2 = ((Number) next).intValue();
                    getIMMessageDBProxy().getClass();
                    String strB3 = IMMessageDBProxy.B3(iIntValue, iIntValue2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SELECT $rowid, * FROM ");
                    sb2.append(strB3);
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" WHERE ");
                    sb3.append(DBMsgColumn.COLUMN_SERVER_ID.getKey());
                    sb3.append('=');
                    try {
                        sb3.append(j);
                        sb.append(StringBuilderCache.release(sb3));
                        if (i < ((ArrayList) r15).size() - 1) {
                            sb.append(" UNION ");
                        }
                        i = i2;
                    } catch (Throwable th) {
                        th = th;
                        iCursorG3 = strArr;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                            loge("getMsg", th);
                            IMMonitor.LIZLLL(this.imSdkContext, th);
                            getIMMessageDBProxy().close(iCursorG3);
                            strArr = null;
                            G3 = G3;
                        } finally {
                            getIMMessageDBProxy().close(iCursorG3);
                        }
                    }
                }
                IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iCursorG3 = iMMessageDBProxy.G3(iIntValue, string, strArr);
                if (iCursorG3 != null) {
                    if (iCursorG3.moveToFirst()) {
                        try {
                            messageB3 = B3(iCursorG3, z);
                        } catch (Throwable th2) {
                            th = th2;
                            iCursorG3 = strArr;
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                            loge("getMsg", th);
                            IMMonitor.LIZLLL(this.imSdkContext, th);
                            getIMMessageDBProxy().close(iCursorG3);
                            strArr = null;
                            G3 = G3;
                        }
                    }
                } else {
                    iCursorG3 = strArr;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (messageB3 != null) {
                try {
                    getReportManager().reportDBCost("SplitDbIMMsgDao.getMsg(Long,Boolean)", G3);
                    G3 = G3(messageB3);
                    return G3;
                } catch (Throwable th4) {
                    th = th4;
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("getMsg", th);
                    IMMonitor.LIZLLL(this.imSdkContext, th);
                    getIMMessageDBProxy().close(iCursorG3);
                    strArr = null;
                    G3 = G3;
                }
            } else {
                continue;
                getIMMessageDBProxy().close(iCursorG3);
                strArr = null;
                G3 = G3;
            }
        }
        return G3(messageB3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final Message getLastShowMsgByUuid(String str, String str2) {
        boolean z;
        Message message;
        ICursor iCursor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? B3 = 0;
        Message message2 = null;
        B3 = 0;
        if (z || str2 == null || str2.length() == 0) {
            return null;
        }
        try {
            String strC3 = getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(DBMsgColumn.COLUMN_MSG_UUID.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(DBMsgColumn.COLUMN_DELETED.getKey());
            sb5.append("=?");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" AND ");
            sb6.append(DBMsgColumn.COLUMN_NET_STATUS.getKey());
            sb6.append("=?");
            sb.append(StringBuilderCache.release(sb6));
            Intrinsics.checkNotNull(sb);
            y3(str, sb);
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str, str2, "0", "0"});
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    B3 = B3(iCursorH3, true);
                    message2 = B3;
                }
                message = message2;
                B3 = iCursorH3;
            } else {
                message = null;
            }
            try {
                getReportManager().reportDBCost("SplitDbIMMsgDao.getLastShowMsgByUuid(String,String)", jCurrentTimeMillis);
                iCursor = B3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "glassmsbuu", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("getLastShowMsgByUuid", th);
                    IMMonitor.LIZLLL(this.imSdkContext, th);
                    iCursor = B3;
                    return message;
                } finally {
                    getIMMessageDBProxy().close(B3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            message = B3;
        }
        return message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [long] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public final Message p0(String str, boolean z) {
        boolean z2;
        ICursor iCursor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 1;
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ICursor iCursorG3 = null;
        if (z2) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) getIMMessageDBProxy().A3()).iterator();
        Message messageB3 = null;
        ?? G3 = jCurrentTimeMillis;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            StringsKt.clear(sb);
            try {
                getIMMessageDBProxy().getClass();
                List listD3 = IMMessageDBProxy.D3();
                Iterator it2 = ((ArrayList) listD3).iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        try {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        } catch (Throwable th) {
                            th = th;
                            iCursor = iCursorG3;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                                loge("getMsg", th);
                                IMMonitor.LIZLLL(this.imSdkContext, th);
                                getIMMessageDBProxy().close(iCursorG3);
                                iCursorG3 = iCursor;
                                i = 1;
                                G3 = G3;
                            } finally {
                                getIMMessageDBProxy().close(iCursorG3);
                            }
                        }
                    }
                    int iIntValue2 = ((Number) next).intValue();
                    try {
                        getIMMessageDBProxy().getClass();
                        String strB3 = IMMessageDBProxy.B3(iIntValue, iIntValue2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SELECT rowid, * FROM ");
                        sb2.append(strB3);
                        sb.append(StringBuilderCache.release(sb2));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(" WHERE ");
                        sb3.append(DBMsgColumn.COLUMN_MSG_UUID.getKey());
                        sb3.append("='");
                        sb3.append(str);
                        sb3.append('\'');
                        sb.append(StringBuilderCache.release(sb3));
                        if (i2 < ((ArrayList) listD3).size() - i) {
                            sb.append(" UNION ");
                        }
                        i2 = i3;
                        iCursorG3 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        iCursor = null;
                        iCursorG3 = iCursor;
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("getMsg", th);
                        IMMonitor.LIZLLL(this.imSdkContext, th);
                        getIMMessageDBProxy().close(iCursorG3);
                        iCursorG3 = iCursor;
                        i = 1;
                        G3 = G3;
                    }
                }
                IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iCursor = null;
                try {
                    iCursorG3 = iMMessageDBProxy.G3(iIntValue, string, null);
                    if (iCursorG3 != null) {
                        if (iCursorG3.moveToFirst()) {
                            try {
                                messageB3 = B3(iCursorG3, z);
                            } catch (Throwable th3) {
                                th = th3;
                                iCursorG3 = iCursor;
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                                loge("getMsg", th);
                                IMMonitor.LIZLLL(this.imSdkContext, th);
                                getIMMessageDBProxy().close(iCursorG3);
                                iCursorG3 = iCursor;
                                i = 1;
                                G3 = G3;
                            }
                        }
                    } else {
                        iCursorG3 = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                iCursor = iCursorG3;
            }
            if (messageB3 != null) {
                try {
                    getReportManager().reportDBCost("SplitDbIMMsgDao.getMsg(String,Boolean)", G3);
                    G3 = G3(messageB3);
                    return G3;
                } catch (Throwable th6) {
                    th = th6;
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("getMsg", th);
                    IMMonitor.LIZLLL(this.imSdkContext, th);
                    getIMMessageDBProxy().close(iCursorG3);
                    iCursorG3 = iCursor;
                    i = 1;
                    G3 = G3;
                }
            } else {
                continue;
                getIMMessageDBProxy().close(iCursorG3);
                iCursorG3 = iCursor;
                i = 1;
                G3 = G3;
            }
        }
        return G3(messageB3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v108, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r0v112, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r6v11, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v23 */
    public final Message B3(ICursor iCursor, boolean z) {
        boolean z2;
        String str;
        String str2;
        boolean zIsMsgTableFlagUpdated = getSPUtils().isMsgTableFlagUpdated();
        Message message = new Message(getModuleDepend());
        message.setRowId(iCursor.getLong(iCursor.getColumnIndex("rowid")));
        message.setUuid(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_MSG_UUID.getKey())));
        message.setMsgId(Math.max(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_SERVER_ID.getKey())), 0L));
        message.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey())));
        message.setConversationShortId(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.getKey())));
        message.setConversationType(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_TYPE.getKey())));
        message.setMsgType(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_MSG_TYPE.getKey())));
        message.setIndex(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_INDEX_V1.getKey())));
        message.setOrderIndex(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_ORDER_INDEX.getKey())));
        message.setMsgStatus(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_STATUS.getKey())));
        message.setSvrStatus(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_NET_STATUS.getKey())));
        message.setVersion(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_VERSION.getKey())));
        message.setDeleted(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_DELETED.getKey())));
        message.setCreatedAt(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CREATED_TIME.getKey())));
        message.setSender(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_SENDER.getKey())));
        message.setContent(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONTENT.getKey())));
        message.setContentByte(iCursor.getBlob(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONTENT_BYTE.getKey())));
        message.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_EXT.getKey())));
        message.setLocalExtStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_LOCAL_INFO.getKey())));
        message.setReadStatus(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_READ_STATUS.getKey())));
        message.setSecSender(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_SEC_SENDER.getKey())));
        message.setIndexInConversationV2(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_INDEX_V2.getKey())));
        message.setNeedBuildFtsIndex(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.getKey())));
        message.setLabelListStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_LABEL_LIST_STR.getKey())));
        message.setThreadId(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_THREAD_ID.getKey())));
        if (zIsMsgTableFlagUpdated) {
            long j = iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_TABLE_FLAG.getKey()));
            if (getCommonUtil().hasProperty(j, TableFlagEnum.FLAG_ATTACHMENT.getValue())) {
                message.setAttachments(l3().B3(message.getConversationId(), message.getUuid()));
            }
            if (getCommonUtil().hasProperty(j, TableFlagEnum.FLAG_MSG_PROPERTY.getValue())) {
                u3().injectMessageProperties(message);
            }
        } else {
            message.setAttachments(l3().B3(message.getConversationId(), message.getUuid()));
            u3().injectMessageProperties(message);
        }
        if (message.getRefMsgId() > 0) {
            SplitDbIMMsgKvDao splitDbIMMsgKvDaoT3 = t3();
            String conversationId = message.getConversationId();
            String uuid = message.getUuid();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ref_");
            sb.append(message.getRefMsgId());
            String strRelease = StringBuilderCache.release(sb);
            splitDbIMMsgKvDaoT3.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (conversationId != null && conversationId.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            String str3 = null;
            String str4 = null;
            ICursor iCursor2 = null;
            ?? string = 0;
            str3 = null;
            str3 = null;
            str3 = null;
            str3 = null;
            if (!z2 && uuid != null && uuid.length() != 0 && strRelease != null && strRelease.length() != 0) {
                try {
                    StringBuilder sb2 = new StringBuilder();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("SELECT ");
                    SplitDbIMMsgKvDao.DBMsgKvColumn dBMsgKvColumn = SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_VALUE;
                    sb3.append(dBMsgKvColumn.getKey());
                    sb3.append(" FROM message_kv");
                    sb2.append(StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" WHERE ");
                    sb4.append(SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_MSG_UUID.getKey());
                    sb4.append("=?");
                    sb2.append(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(" AND ");
                    sb5.append(SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_KEY.getKey());
                    sb5.append("=?");
                    sb2.append(StringBuilderCache.release(sb5));
                    IMMessageDBProxy iMMessageDBProxy = splitDbIMMsgKvDaoT3.getIMMessageDBProxy();
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    ICursor iCursorH3 = iMMessageDBProxy.H3(conversationId, string2, new String[]{uuid, strRelease});
                    if (iCursorH3 != null) {
                        if (iCursorH3.moveToFirst()) {
                            string = iCursorH3.getString(iCursorH3.getColumnIndex(dBMsgKvColumn.getKey()));
                            str4 = string;
                        }
                        str2 = str4;
                        iCursor2 = iCursorH3;
                    } else {
                        str2 = null;
                    }
                    splitDbIMMsgKvDaoT3.getIMMessageDBProxy().close(iCursor2);
                    str = str2;
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl25", "g", "java/lang/Throwable", ProfileManager.VERSION);
                        splitDbIMMsgKvDaoT3.loge(FetchV3Method.METHOD_GET, th);
                        IMMonitor.LIZLLL(splitDbIMMsgKvDaoT3.imSdkContext, th);
                    } finally {
                        splitDbIMMsgKvDaoT3.getIMMessageDBProxy().close(string);
                    }
                }
                splitDbIMMsgKvDaoT3.getReportManager().reportDBCost("SplitDbIMMsgKvDao.get(String,String,String)", jCurrentTimeMillis);
                str3 = str;
            }
            message.setRefMsg((ReferenceInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str3, ReferenceInfo.class));
        }
        if (z) {
            getIMClient().getBridge().attachMessageContent(message, true);
        }
        return message;
    }

    public static boolean z3(final SplitDbIMMsgDao splitDbIMMsgDao, final String str, final List list) {
        final boolean z = true;
        splitDbIMMsgDao.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || list.isEmpty()) {
            return false;
        }
        final String strC3 = splitDbIMMsgDao.getIMMessageDBProxy().C3(str);
        final ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgColumn.COLUMN_DELETED.getKey(), (Integer) 1);
        final StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBMsgColumn.COLUMN_MSG_UUID.getKey());
        sb2.append(" IN (");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(splitDbIMMsgDao.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
        sb.append(")");
        boolean zBooleanValue = ((Boolean) splitDbIMMsgDao.getIMMessageDBProxy().v3(str, "batchDeleteMsg", new Function0<Boolean>() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao$batchDeleteMsg$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean zU3;
                SplitDbIMMentionDao splitDbIMMentionDaoR3;
                String str2;
                List<String> list2;
                long jCurrentTimeMillis2;
                if (z) {
                    if (splitDbIMMsgDao.getIMMessageDBProxy().J3(contentValues, str, strC3, sb.toString(), null) > 0) {
                        zU3 = true;
                        splitDbIMMentionDaoR3 = splitDbIMMsgDao.r3();
                        str2 = str;
                        list2 = list;
                        splitDbIMMentionDaoR3.getClass();
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (str2 != null && str2.length() != 0 && list2 != null && !list2.isEmpty()) {
                            StringBuilder sb3 = new StringBuilder();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(SplitDbIMMentionDao.DBMentionColumn.COLUMN_MSG_UUID.getKey());
                            sb4.append(" IN (");
                            sb3.append(StringBuilderCache.release(sb4));
                            sb3.append(splitDbIMMentionDaoR3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2));
                            sb3.append(")");
                            splitDbIMMentionDaoR3.getIMMessageDBProxy().u3(str2, "mention", sb3.toString(), null);
                            splitDbIMMentionDaoR3.getReportManager().reportDBCost("SplitDbIMMentionDao.deleteAllMessage(String,List)", jCurrentTimeMillis2);
                        }
                        splitDbIMMsgDao.u3().D3(str, list);
                        splitDbIMMsgDao.l3().A3(str, list);
                        splitDbIMMsgDao.t3().y3(str, list);
                    } else {
                        zU3 = false;
                    }
                } else {
                    zU3 = splitDbIMMsgDao.getIMMessageDBProxy().u3(str, strC3, sb.toString(), null);
                    if (zU3) {
                        splitDbIMMentionDaoR3 = splitDbIMMsgDao.r3();
                        str2 = str;
                        list2 = list;
                        splitDbIMMentionDaoR3.getClass();
                        jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (str2 != null) {
                            StringBuilder sb32 = new StringBuilder();
                            StringBuilder sb42 = StringBuilderCache.get();
                            sb42.append(SplitDbIMMentionDao.DBMentionColumn.COLUMN_MSG_UUID.getKey());
                            sb42.append(" IN (");
                            sb32.append(StringBuilderCache.release(sb42));
                            sb32.append(splitDbIMMentionDaoR3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2));
                            sb32.append(")");
                            splitDbIMMentionDaoR3.getIMMessageDBProxy().u3(str2, "mention", sb32.toString(), null);
                            splitDbIMMentionDaoR3.getReportManager().reportDBCost("SplitDbIMMentionDao.deleteAllMessage(String,List)", jCurrentTimeMillis2);
                        }
                        splitDbIMMsgDao.u3().D3(str, list);
                        splitDbIMMsgDao.l3().A3(str, list);
                        splitDbIMMsgDao.t3().y3(str, list);
                    }
                }
                return Boolean.valueOf(zU3);
            }
        })).booleanValue();
        splitDbIMMsgDao.getReportManager().reportDBCost("SplitDbIMMsgDao.batchDeleteMsg(String,List,Boolean)", jCurrentTimeMillis);
        return zBooleanValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final Message J3(long j, String str, boolean z) {
        boolean z2;
        Message message;
        ICursor iCursor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ?? B3 = 0;
        Message message2 = null;
        B3 = 0;
        if (z2) {
            return null;
        }
        try {
            String strC3 = getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBMsgColumn.COLUMN_SERVER_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            Intrinsics.checkNotNull(sb);
            y3(str, sb);
            String[] strArr = {String.valueOf(j)};
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    B3 = B3(iCursorH3, z);
                    message2 = B3;
                }
                message = message2;
                B3 = iCursorH3;
            } else {
                message = null;
            }
            try {
                getReportManager().reportDBCost("SplitDbIMMsgDao.getMsg(String,Long,Boolean)", jCurrentTimeMillis);
                iCursor = B3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("getMsg", th);
                    IMMonitor.LIZLLL(this.imSdkContext, th);
                    iCursor = B3;
                    return message;
                } finally {
                    getIMMessageDBProxy().close(B3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            message = B3;
        }
        return message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.Message] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final Message K3(String str, String str2, boolean z) {
        boolean z2;
        Message message;
        ICursor iCursor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ?? B3 = 0;
        Message message2 = null;
        B3 = 0;
        if (z2 || str2 == null || str2.length() == 0) {
            return null;
        }
        try {
            String strC3 = getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBMsgColumn.COLUMN_MSG_UUID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            Intrinsics.checkNotNull(sb);
            y3(str, sb);
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str2});
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    B3 = B3(iCursorH3, z);
                    message2 = B3;
                }
                message = message2;
                B3 = iCursorH3;
            } else {
                message = null;
            }
            try {
                getReportManager().reportDBCost("SplitDbIMMsgDao.getMsg(String,String,Boolean)", jCurrentTimeMillis);
                iCursor = B3;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("getMsg", th);
                    IMMonitor.LIZLLL(this.imSdkContext, th);
                    iCursor = B3;
                    return message;
                } finally {
                    getIMMessageDBProxy().close(B3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            message = B3;
        }
        return message;
    }

    public final List<Message> queryTargetMessageList(String str, long j, Range range, int i) {
        boolean z;
        ICursor iCursorH3;
        ICursor iCursorH32;
        StringBuilder sb;
        StringBuilder sb2;
        String[] strArr;
        String[] strArr2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && range.isValid()) {
            int i2 = i / 2;
            ArrayList arrayList = new ArrayList();
            try {
                String strC3 = getIMMessageDBProxy().C3(str);
                StringBuilder sb3 = new StringBuilder();
                try {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("SELECT rowid, * FROM ");
                    sb4.append(strC3);
                    sb3.append(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(" WHERE ");
                    sb5.append(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                    sb5.append("=?");
                    sb3.append(StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(" AND ");
                    sb6.append(DBMsgColumn.COLUMN_DELETED.getKey());
                    sb6.append("=?");
                    sb3.append(StringBuilderCache.release(sb6));
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(" AND ");
                    sb7.append(DBMsgColumn.COLUMN_NET_STATUS.getKey());
                    sb7.append("=?");
                    sb3.append(StringBuilderCache.release(sb7));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(" AND ");
                    DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                    sb8.append(dBMsgColumn.getKey());
                    sb8.append(">=?");
                    sb3.append(StringBuilderCache.release(sb8));
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(" AND ");
                    sb9.append(dBMsgColumn.getKey());
                    sb9.append("<=?");
                    sb3.append(StringBuilderCache.release(sb9));
                    Intrinsics.checkNotNull(sb3);
                    y3(str, sb3);
                    sb = new StringBuilder();
                    sb.append((CharSequence) sb3);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(" AND ");
                    sb10.append(dBMsgColumn.getKey());
                    sb10.append(">?");
                    sb.append(StringBuilderCache.release(sb10));
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(" ORDER BY ");
                    sb11.append(dBMsgColumn.getKey());
                    sb11.append(" ASC,");
                    sb.append(StringBuilderCache.release(sb11));
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append(' ');
                    DBMsgColumn dBMsgColumn2 = DBMsgColumn.COLUMN_CREATED_TIME;
                    sb12.append(dBMsgColumn2.getKey());
                    sb12.append(" ASC");
                    sb.append(StringBuilderCache.release(sb12));
                    sb.append(" LIMIT ?");
                    sb2 = new StringBuilder();
                    sb2.append((CharSequence) sb3);
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append(" AND ");
                    sb13.append(dBMsgColumn.getKey());
                    sb13.append("<=?");
                    sb2.append(StringBuilderCache.release(sb13));
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append(" ORDER BY ");
                    sb14.append(dBMsgColumn.getKey());
                    sb14.append(" DESC,");
                    sb2.append(StringBuilderCache.release(sb14));
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append(' ');
                    sb15.append(dBMsgColumn2.getKey());
                    sb15.append(" DESC");
                    sb2.append(StringBuilderCache.release(sb15));
                    sb2.append(" LIMIT ?");
                    strArr = new String[]{str, "0", "0", String.valueOf(range.start), String.valueOf(range.end), String.valueOf(j), String.valueOf(i2)};
                    strArr2 = new String[7];
                    strArr2[0] = str;
                    strArr2[1] = "0";
                    strArr2[2] = "0";
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                strArr2[3] = String.valueOf(range.start);
                strArr2[4] = String.valueOf(range.end);
                strArr2[5] = String.valueOf(j);
                strArr2[6] = String.valueOf(i2);
                IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iCursorH32 = iMMessageDBProxy.H3(str, string, strArr);
                if (iCursorH32 != null) {
                    C3(this, iCursorH32, arrayList, false, null, 124);
                } else {
                    iCursorH32 = null;
                }
                try {
                    IMMessageDBProxy iMMessageDBProxy2 = getIMMessageDBProxy();
                    String string2 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    iCursorH3 = iMMessageDBProxy2.H3(str, string2, strArr2);
                    if (iCursorH3 != null) {
                        C3(this, iCursorH3, arrayList, false, null, 124);
                    } else {
                        iCursorH3 = null;
                    }
                    try {
                        if (arrayList.size() > 1) {
                            try {
                                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao$queryTargetMessageList$$inlined$sortByDescending$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.util.Comparator
                                    public final int compare(T t2, T t3) {
                                        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Message) t3).getOrderIndex()), Long.valueOf(((Message) t2).getOrderIndex()));
                                    }
                                });
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "qtarmeli", "java/lang/Throwable", ProfileManager.VERSION);
                                    loge("queryTargetMessageList", th);
                                    IMMonitor.LIZLLL(this.imSdkContext, th);
                                    getIMMessageDBProxy().close(iCursorH32);
                                    getIMMessageDBProxy().close(iCursorH3);
                                    StringBuilder sb16 = StringBuilderCache.get();
                                    sb16.append("cid: ");
                                    sb16.append(str);
                                    sb16.append(", startOrderIndex: ");
                                    sb16.append(j);
                                    sb16.append(", count: ");
                                    sb16.append(arrayList.size());
                                    logDbFlow(StringBuilderCache.release(sb16));
                                    getReportManager().reportDBCost("SplitDbIMMsgDao.queryTargetMessageList(String,Long,Range,Int)", jCurrentTimeMillis);
                                    return arrayList;
                                } catch (Throwable th4) {
                                    getIMMessageDBProxy().close(iCursorH32);
                                    getIMMessageDBProxy().close(iCursorH3);
                                    throw th4;
                                }
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    iCursorH3 = null;
                }
            } catch (Throwable th7) {
                th = th7;
                iCursorH3 = null;
                iCursorH32 = null;
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "qtarmeli", "java/lang/Throwable", ProfileManager.VERSION);
                loge("queryTargetMessageList", th);
                IMMonitor.LIZLLL(this.imSdkContext, th);
                getIMMessageDBProxy().close(iCursorH32);
                getIMMessageDBProxy().close(iCursorH3);
                StringBuilder sb162 = StringBuilderCache.get();
                sb162.append("cid: ");
                sb162.append(str);
                sb162.append(", startOrderIndex: ");
                sb162.append(j);
                sb162.append(", count: ");
                sb162.append(arrayList.size());
                logDbFlow(StringBuilderCache.release(sb162));
                getReportManager().reportDBCost("SplitDbIMMsgDao.queryTargetMessageList(String,Long,Range,Int)", jCurrentTimeMillis);
                return arrayList;
            }
            getIMMessageDBProxy().close(iCursorH32);
            getIMMessageDBProxy().close(iCursorH3);
            StringBuilder sb1622 = StringBuilderCache.get();
            sb1622.append("cid: ");
            sb1622.append(str);
            sb1622.append(", startOrderIndex: ");
            sb1622.append(j);
            sb1622.append(", count: ");
            sb1622.append(arrayList.size());
            logDbFlow(StringBuilderCache.release(sb1622));
            getReportManager().reportDBCost("SplitDbIMMsgDao.queryTargetMessageList(String,Long,Range,Int)", jCurrentTimeMillis);
            return arrayList;
        }
        return new ArrayList();
    }

    public final List<Message> queryOlderMessageList(String str, long j, long j2, int i, int[] iArr) {
        boolean z;
        boolean z2;
        int i2;
        ICursor iCursor;
        boolean z3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZIZ(context, "im_cell_refresh_time_opt", 0, false) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && j2 >= j) {
            return new ArrayList();
        }
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return new ArrayList();
        }
        if (i <= 0) {
            i2 = 20;
        } else {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList();
        try {
            String strC3 = getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT rowid, * FROM ");
                sb2.append(strC3);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" WHERE ");
                sb3.append(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
                sb3.append("=?");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(DBMsgColumn.COLUMN_DELETED.getKey());
                sb4.append("=?");
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND ");
                sb5.append(DBMsgColumn.COLUMN_NET_STATUS.getKey());
                sb5.append("=?");
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb6.append(dBMsgColumn.getKey());
                sb6.append("<?");
                sb.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" AND ");
                sb7.append(dBMsgColumn.getKey());
                sb7.append(">=?");
                sb.append(StringBuilderCache.release(sb7));
                Intrinsics.checkNotNull(sb);
                y3(str, sb);
                if (iArr != null) {
                    if (iArr.length == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(" AND ");
                        sb8.append(DBMsgColumn.COLUMN_MSG_TYPE.getKey());
                        sb8.append(" IN (");
                        sb.append(StringBuilderCache.release(sb8));
                        sb.append(getCommonUtil().LLLLIIL(ArraysKt___ArraysKt.toList(iArr), Constants.ACCEPT_TIME_SEPARATOR_SP));
                        sb.append(")");
                    }
                }
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" ORDER BY ");
                sb9.append(dBMsgColumn.getKey());
                sb9.append(" DESC,");
                sb.append(StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(' ');
                sb10.append(DBMsgColumn.COLUMN_CREATED_TIME.getKey());
                sb10.append(" DESC");
                sb.append(StringBuilderCache.release(sb10));
                sb.append(" LIMIT ?");
                String[] strArr = {str, "0", "0", String.valueOf(j), String.valueOf(j2), String.valueOf(i2)};
                IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
                if (iCursorH3 != null) {
                    iCursor = null;
                    try {
                        C3(this, iCursorH3, arrayList, false, null, 124);
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "qold1meli", "java/lang/Throwable", ProfileManager.VERSION);
                            loge("queryOlderMessageList", th);
                            IMMonitor.LIZLLL(this.imSdkContext, th);
                            getIMMessageDBProxy().close(iCursor);
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("cid: ");
                            sb11.append(str);
                            sb11.append(", startOrderIndex: ");
                            sb11.append(j);
                            sb11.append(", minOrderIndex: ");
                            sb11.append(j2);
                            sb11.append(", limit: ");
                            sb11.append(i);
                            sb11.append(", count: ");
                            sb11.append(arrayList.size());
                            logDbFlow(StringBuilderCache.release(sb11));
                            getReportManager().reportDBCost("SplitDbIMMsgDao.queryOlderMessageList(String,Long,Long,Int,IntArray)", jCurrentTimeMillis);
                            return arrayList;
                        } finally {
                            getIMMessageDBProxy().close(iCursor);
                        }
                    }
                } else {
                    iCursorH3 = null;
                }
            } catch (Throwable th2) {
                th = th2;
                iCursor = null;
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "qold1meli", "java/lang/Throwable", ProfileManager.VERSION);
                loge("queryOlderMessageList", th);
                IMMonitor.LIZLLL(this.imSdkContext, th);
                getIMMessageDBProxy().close(iCursor);
                StringBuilder sb112 = StringBuilderCache.get();
                sb112.append("cid: ");
                sb112.append(str);
                sb112.append(", startOrderIndex: ");
                sb112.append(j);
                sb112.append(", minOrderIndex: ");
                sb112.append(j2);
                sb112.append(", limit: ");
                sb112.append(i);
                sb112.append(", count: ");
                sb112.append(arrayList.size());
                logDbFlow(StringBuilderCache.release(sb112));
                getReportManager().reportDBCost("SplitDbIMMsgDao.queryOlderMessageList(String,Long,Long,Int,IntArray)", jCurrentTimeMillis);
                return arrayList;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        StringBuilder sb1122 = StringBuilderCache.get();
        sb1122.append("cid: ");
        sb1122.append(str);
        sb1122.append(", startOrderIndex: ");
        sb1122.append(j);
        sb1122.append(", minOrderIndex: ");
        sb1122.append(j2);
        sb1122.append(", limit: ");
        sb1122.append(i);
        sb1122.append(", count: ");
        sb1122.append(arrayList.size());
        logDbFlow(StringBuilderCache.release(sb1122));
        getReportManager().reportDBCost("SplitDbIMMsgDao.queryOlderMessageList(String,Long,Long,Int,IntArray)", jCurrentTimeMillis);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [long] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final List<Message> queryNewerMessageList(String str, long j, long j2, int i, int[] iArr, boolean z) {
        ?? r2;
        int i2;
        long j3;
        boolean z2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            r2 = 0;
        } else {
            r2 = 1;
        }
        if (r2 != 0) {
            return new ArrayList();
        }
        if (i <= 0) {
            i2 = 20;
        } else {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList();
        try {
            r2 = j2;
            String strC3 = getIMMessageDBProxy().C3(str);
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT rowid, * FROM ");
            sb2.append(strC3);
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(DBMsgColumn.COLUMN_CONVERSATION_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(DBMsgColumn.COLUMN_DELETED.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(DBMsgColumn.COLUMN_NET_STATUS.getKey());
            sb5.append("=?");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" AND ");
            DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
            sb6.append(dBMsgColumn.getKey());
            sb6.append(">?");
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" AND ");
            sb7.append(dBMsgColumn.getKey());
            sb7.append("<=?");
            sb.append(StringBuilderCache.release(sb7));
            Intrinsics.checkNotNull(sb);
            y3(str, sb);
            if (iArr != null) {
                if (iArr.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(" AND ");
                    sb8.append(DBMsgColumn.COLUMN_MSG_TYPE.getKey());
                    sb8.append(" IN (");
                    sb.append(StringBuilderCache.release(sb8));
                    sb.append(getCommonUtil().LLLLIIL(ArraysKt___ArraysKt.toList(iArr), Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb.append(")");
                }
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(" ORDER BY ");
            sb9.append(dBMsgColumn.getKey());
            sb9.append(" ASC,");
            sb.append(StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(' ');
            sb10.append(DBMsgColumn.COLUMN_CREATED_TIME.getKey());
            sb10.append(" ASC");
            sb.append(StringBuilderCache.release(sb10));
            if (z) {
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(" LIMIT ");
                sb11.append(i2);
                sb.append(StringBuilderCache.release(sb11));
            }
            String[] strArr = {str, "0", "0", String.valueOf(j), String.valueOf((long) r2)};
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, strArr);
            if (iCursorH3 != null) {
                C3(this, iCursorH3, arrayList, false, null, 124);
                CollectionsKt___CollectionsJvmKt.reverse(arrayList);
            } else {
                iCursorH3 = null;
            }
            getIMMessageDBProxy().close(iCursorH3);
            j3 = r2;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl2", "qnew3meli", "java/lang/Throwable", ProfileManager.VERSION);
                loge("queryNewerMessageList", th);
                IMMonitor.LIZLLL(this.imSdkContext, th);
            } finally {
                getIMMessageDBProxy().close((ICursor) null);
            }
        }
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("cid: ");
        sb12.append(str);
        sb12.append(", startOrderIndex: ");
        sb12.append(j);
        sb12.append(", maxOrderIndex: ");
        sb12.append(j3);
        sb12.append(", limit: ");
        sb12.append(i);
        sb12.append(", count: ");
        sb12.append(arrayList.size());
        logDbFlow(StringBuilderCache.release(sb12));
        getReportManager().reportDBCost("SplitDbIMMsgDao.queryNewerMessageList(String,Long,Long,Int,IntArray,Boolean)", jCurrentTimeMillis);
        return arrayList;
    }
}
