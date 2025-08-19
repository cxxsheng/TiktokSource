package com.bytedance.im.core.internal.db.splitdb.migrate;

import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.internal.db.IMAttachmentDao;
import com.bytedance.im.core.internal.db.IMMsgDao;
import com.bytedance.im.core.internal.db.IMMsgKvDao;
import com.bytedance.im.core.internal.db.IMMsgPropertyDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMAttachmentDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMentionDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgKvDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgPropertyDao;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMMsgDBMigrateTask extends BaseMigrateTask {
    public static final Companion g = new Companion();
    public static final LinkedHashMap<String, String> h;
    public static final LinkedHashMap<String, String> i;
    public static final LinkedHashMap<String, String> j;
    public static final LinkedHashMap<String, String> k;
    public static final LinkedHashMap<String, String> l;
    public final List<String> e;
    public final String f;

    public static final class Companion {
    }

    static {
        IMMsgDao.DBMsgColumn dBMsgColumn = IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID;
        h = MapsKt__MapsKt.linkedMapOf(TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_MSG_ID.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.getKey()), TuplesKt.to(dBMsgColumn.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_TYPE.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_TYPE.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_MSG_TYPE.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_TYPE.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_INNER_INDEX.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_STATUS.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_STATUS.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_NET_STATUS.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_VERSION.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_VERSION.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_DELETED.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_DELETED.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_CREATE_TIME.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_SENDER.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_SENDER.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_CONTENT.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONTENT.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_EXT.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_EXT.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_LOCAL_INFO.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_LOCAL_INFO.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_READ_STATUS.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_READ_STATUS.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_SEC_SENDER.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_SEC_SENDER.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_TABLE_FLAG.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_TABLE_FLAG.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_CONTENT_BYTE.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONTENT_BYTE.getKey()), TuplesKt.to(IMMsgDao.DBMsgColumn.COLUMN_THREAD_ID.key, SplitDbIMMsgDao.DBMsgColumn.COLUMN_THREAD_ID.getKey()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message_kv.");
        sb.append(IMMsgKvDao.DBConversationKvColumn.COLUMN_MSG_ID.key);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("message_kv.");
        sb2.append(IMMsgKvDao.DBConversationKvColumn.COLUMN_KEY.key);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("message_kv.");
        sb3.append(IMMsgKvDao.DBConversationKvColumn.COLUMN_VALUE.key);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("msg.");
        sb4.append(dBMsgColumn.key);
        i = MapsKt__MapsKt.linkedMapOf(TuplesKt.to(StringBuilderCache.release(sb), SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_MSG_UUID.getKey()), TuplesKt.to(StringBuilderCache.release(sb2), SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_KEY.getKey()), TuplesKt.to(StringBuilderCache.release(sb3), SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_VALUE.getKey()), TuplesKt.to(StringBuilderCache.release(sb4), SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_CONVERSATION_ID.getKey()));
        j = MapsKt__MapsKt.linkedMapOf(TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_KEY.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_KEY.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_SENDER.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_SENDER.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_SENDER_SEC.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_SENDER_SEC.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CREATE_TIME.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CREATE_TIME.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_VALUE.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_VALUE.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_DELETED.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_DELETED.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_VERSION.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_VERSION.getKey()), TuplesKt.to(IMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_STATUS.key, SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_STATUS.getKey()));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("attchment.");
        sb5.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_UUID.key);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("attchment.");
        sb6.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_LOCAL_URI.key);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("attchment.");
        sb7.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_REMOTE_URI.key);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("attchment.");
        sb8.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_SIZE.key);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("attchment.");
        sb9.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_TYPE.key);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("attchment.");
        sb10.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_HASH.key);
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("attchment.");
        sb11.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_INDEX.key);
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("attchment.");
        sb12.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_STATUS.key);
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("attchment.");
        sb13.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_EXT.key);
        StringBuilder sb14 = StringBuilderCache.get();
        sb14.append("attchment.");
        sb14.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_DISPLAY_TYPE.key);
        StringBuilder sb15 = StringBuilderCache.get();
        sb15.append("attchment.");
        sb15.append(IMAttachmentDao.DBAttachmentColumn.COLUMN_MIME_TYPE.key);
        StringBuilder sb16 = StringBuilderCache.get();
        sb16.append("msg.");
        sb16.append(dBMsgColumn.key);
        k = MapsKt__MapsKt.linkedMapOf(TuplesKt.to(StringBuilderCache.release(sb5), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_UUID.getKey()), TuplesKt.to(StringBuilderCache.release(sb6), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_LOCAL_URI.getKey()), TuplesKt.to(StringBuilderCache.release(sb7), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_REMOTE_URI.getKey()), TuplesKt.to(StringBuilderCache.release(sb8), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_SIZE.getKey()), TuplesKt.to(StringBuilderCache.release(sb9), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_TYPE.getKey()), TuplesKt.to(StringBuilderCache.release(sb10), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_HASH.getKey()), TuplesKt.to(StringBuilderCache.release(sb11), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_INDEX.getKey()), TuplesKt.to(StringBuilderCache.release(sb12), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_STATUS.getKey()), TuplesKt.to(StringBuilderCache.release(sb13), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_EXT.getKey()), TuplesKt.to(StringBuilderCache.release(sb14), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_DISPLAY_TYPE.getKey()), TuplesKt.to(StringBuilderCache.release(sb15), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_MIME_TYPE.getKey()), TuplesKt.to(StringBuilderCache.release(sb16), SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_CONVERSATION_ID.getKey()));
        l = MapsKt__MapsKt.linkedMapOf(TuplesKt.to(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key, SplitDbIMMentionDao.DBMentionColumn.COLUMN_MSG_UUID.getKey()), TuplesKt.to(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key, SplitDbIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.getKey()), TuplesKt.to(IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.key, SplitDbIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.getKey()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMMsgDBMigrateTask(IMSdkContext imSdkContext, List<String> conversationIdList, String tableName, ISQLiteDatabase newDb) {
        super(imSdkContext, newDb);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(conversationIdList, "conversationIdList");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(newDb, "newDb");
        this.e = conversationIdList;
        this.f = tableName;
    }
}
