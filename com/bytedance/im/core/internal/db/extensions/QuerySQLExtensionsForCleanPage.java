package com.bytedance.im.core.internal.db.extensions;

import com.bytedance.im.core.dependency.dao.IIMConversationKvDao;
import com.bytedance.im.core.internal.db.IMAttachmentDao;
import com.bytedance.im.core.internal.db.IMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes37.dex */
public final class QuerySQLExtensionsForCleanPage {
    public static final QuerySQLExtensionsForCleanPage LIZ = new QuerySQLExtensionsForCleanPage();

    public static String LIZ() {
        StringBuilder sb = new StringBuilder("SELECT sum(");
        String str = IIMConversationKvDao.DBConversationKvColumn.COLUMN_CONV_ID.key;
        int i = 0;
        Iterator it = CollectionsKt__CollectionsKt.arrayListOf(str, IIMConversationKvDao.DBConversationKvColumn.COLUMN_KEY.key, IIMConversationKvDao.DBConversationKvColumn.COLUMN_VALUE.key).iterator();
        while (it.hasNext()) {
            int i2 = i + 1;
            String str2 = (String) it.next();
            if (i > 0) {
                sb.append("+");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("length(");
            sb2.append(str2);
            sb2.append(')');
            sb.append(StringBuilderCache.release(sb2));
            i = i2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(") from ");
        sb3.append("conversation_kv");
        sb3.append(" where ");
        sb3.append(str);
        sb3.append("=?");
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZIZ(String convIdListStr) {
        Intrinsics.checkNotNullParameter(convIdListStr, "convIdListStr");
        StringBuilder sb = new StringBuilder("DELETE FROM attchment");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" WHERE ");
        IMAttachmentDao.DBAttachmentColumn dBAttachmentColumn = IMAttachmentDao.DBAttachmentColumn.COLUMN_UUID;
        sb2.append(dBAttachmentColumn.key);
        sb2.append(" IN (");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" SELECT a.");
        sb3.append(dBAttachmentColumn.key);
        sb3.append(' ');
        sb.append(StringBuilderCache.release(sb3));
        sb.append(" FROM attchment a ");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" JOIN msg m ON a.");
        sb4.append(dBAttachmentColumn.key);
        sb4.append(" = m.");
        sb4.append(IMMsgDao.DBMsgColumn.COLUMN_MSG_ID.key);
        sb4.append(' ');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(" WHERE m.");
        sb5.append(IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb5.append(" in (");
        sb.append(StringBuilderCache.release(sb5));
        sb.append(convIdListStr);
        sb.append("))");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZJ(String msgTableName, boolean z) {
        String key;
        ArrayList arrayListArrayListOf;
        Intrinsics.checkNotNullParameter(msgTableName, "msgTableName");
        StringBuilder sb = new StringBuilder("SELECT COUNT(*),sum(");
        if (z) {
            key = SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.getKey();
        } else {
            key = IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.key;
        }
        int i = 0;
        if (z) {
            arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONTENT.getKey(), SplitDbIMMsgDao.DBMsgColumn.COLUMN_EXT.getKey(), SplitDbIMMsgDao.DBMsgColumn.COLUMN_LOCAL_INFO.getKey(), SplitDbIMMsgDao.DBMsgColumn.COLUMN_MSG_UUID.getKey(), SplitDbIMMsgDao.DBMsgColumn.COLUMN_SEC_SENDER.getKey(), SplitDbIMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR.getKey());
        } else {
            arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(IMMsgDao.DBMsgColumn.COLUMN_CONTENT.key, IMMsgDao.DBMsgColumn.COLUMN_EXT.key, IMMsgDao.DBMsgColumn.COLUMN_LOCAL_INFO.key, IMMsgDao.DBMsgColumn.COLUMN_MSG_ID.key, IMMsgDao.DBMsgColumn.COLUMN_SEC_SENDER.key, IMMsgDao.DBMsgColumn.COLUMN_LABEL_LIST_STR.key);
        }
        Iterator it = arrayListArrayListOf.iterator();
        while (it.hasNext()) {
            int i2 = i + 1;
            String str = (String) it.next();
            if (i > 0) {
                sb.append("+");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("length(");
            sb2.append(str);
            sb2.append(')');
            sb.append(StringBuilderCache.release(sb2));
            i = i2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(") from ");
        sb3.append(msgTableName);
        sb3.append(" where ");
        sb3.append(key);
        sb3.append("=?");
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static long LIZLLL(long j, long j2, long j3, String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        int length = String.valueOf(j3).length();
        long j4 = 20 * j2;
        return j + 0 + j4 + (convId.length() * j2) + (RangesKt___RangesKt.coerceAtLeast(convId.length() - length, length) * j2) + (String.valueOf(System.currentTimeMillis()).length() * j2) + j4 + j4 + j4 + (j2 * 8);
    }
}
