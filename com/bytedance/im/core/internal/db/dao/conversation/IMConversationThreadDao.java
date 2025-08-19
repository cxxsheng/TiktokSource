package com.bytedance.im.core.internal.db.dao.conversation;

import O.O;
import android.content.ContentValues;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationThreadDao extends IMBaseConversationDao implements IIMConversationThreadDao {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationThreadDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final List<String> LJIIJ(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            new StringBuilder();
            IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
            ICursor iCursorRawQuery = getIMDBProxy().rawQuery(O.C(O.C("SELECT ", dBConversationColumn.key, " FROM conversation_list"), O.C(" WHERE ", IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.key, "=?")), new String[]{String.valueOf(j)});
            if (iCursorRawQuery != null) {
                int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                while (iCursorRawQuery.moveToNext()) {
                    String string = iCursorRawQuery.getString(columnIndex);
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                iCursor = iCursorRawQuery;
            }
        } finally {
            try {
                getIMDBHelper().close(iCursor);
                getReportManager().reportDBCost("IMConversationThreadDao.getThreadIdList(Long)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursor);
        getReportManager().reportDBCost("IMConversationThreadDao.getThreadIdList(Long)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final List<Conversation> LJJJJ(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursor = null;
        try {
            ICursor iCursorRawQuery = getIMDBProxy().rawQuery(O.C("SELECT * FROM conversation_list", O.C(" WHERE ", IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.key, "=?"), O.C(" AND ", IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key, ">?"), O.C(" ORDER BY ", IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key, " DESC")), new String[]{String.valueOf(j), "0"});
            if (iCursorRawQuery != null) {
                E3(iCursorRawQuery, arrayList);
                iCursor = iCursorRawQuery;
            }
        } finally {
            try {
                getIMDBHelper().close(iCursor);
                getReportManager().reportDBCost("IMConversationThreadDao.getUnreadThreadList(Long)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursor);
        getReportManager().reportDBCost("IMConversationThreadDao.getUnreadThreadList(Long)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final List<String> getUnreadThreadRootMsgUuidList(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j < 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            new StringBuilder();
            IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_UUID;
            ICursor iCursorRawQuery = getIMDBProxy().rawQuery(O.C(O.C("SELECT ", dBConversationColumn.key, " FROM conversation_list"), O.C(" WHERE ", IMBaseConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.key, "=?"), O.C(" AND ", IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key, ">?")), new String[]{String.valueOf(j), "0"});
            if (iCursorRawQuery != null) {
                int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                while (iCursorRawQuery.moveToNext()) {
                    String string = iCursorRawQuery.getString(columnIndex);
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                iCursor = iCursorRawQuery;
            }
        } finally {
            try {
                getIMDBHelper().close(iCursor);
                getReportManager().reportDBCost("IMConversationThreadDao.getUnreadThreadRootMsgUuidList(Long)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursor);
        getReportManager().reportDBCost("IMConversationThreadDao.getUnreadThreadRootMsgUuidList(Long)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final boolean LJJJJJ(int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS.key, Integer.valueOf(i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb.append("=?");
        if (getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{str}) <= 0) {
            z = false;
        }
        getReportManager().reportDBCost("IMConversationThreadDao.updateThreadSubscribeStatus(String,Int)", jCurrentTimeMillis);
        return z;
    }
}
