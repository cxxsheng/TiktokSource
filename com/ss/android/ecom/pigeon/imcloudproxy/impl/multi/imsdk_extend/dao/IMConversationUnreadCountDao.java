package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao;
import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class IMConversationUnreadCountDao extends AbsDaoProvider implements IIMConversationUnreadCountDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final boolean clearTableData() {
        return getIMDBProxy().delete("conversation_unreadcount", null, null);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_unreadcount (");
        for (DBConversationUnreadCountColumn dBConversationUnreadCountColumn : DBConversationUnreadCountColumn.values()) {
            sb.append(dBConversationUnreadCountColumn.key);
            sb.append(" ");
            sb.append(dBConversationUnreadCountColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final String[] getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE INDEX UNREADCOUNT_CONV_ID_INDEX ON conversation_unreadcount(");
        DBConversationUnreadCountColumn dBConversationUnreadCountColumn = DBConversationUnreadCountColumn.COLUMN_CONVERSATION_ID;
        sb.append(dBConversationUnreadCountColumn.key);
        sb.append(")");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE INDEX UNREADCOUNT_CONV_ID_UNION_INDEX ON conversation_unreadcount(");
        sb2.append(dBConversationUnreadCountColumn.key);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_UNREAD_COUNT_TYPE.key);
        sb2.append(")");
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2)};
    }

    public IMConversationUnreadCountDao(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final boolean deleteUnreadCount(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=?");
        return iMDBProxy.delete("conversation_unreadcount", StringBuilderCache.release(sb), new String[]{str});
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final ConversationUnreadCountInfo queryUnreadCountInfoByCid(String str) {
        ICursor iCursorRawQuery = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConversationUnreadCountInfo conversationUnreadCountInfo = new ConversationUnreadCountInfo();
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from conversation_unreadcount where ");
                sb.append(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                buildSingleConvUnreadCountInfo(iCursorRawQuery, conversationUnreadCountInfo);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationUnreadCountDao", "queryUnreadCountInfoByCid", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMConversationUnreadCountDaoqueryUnreadCountInfoByCid", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMConversationUnreadCountDaoqueryUnreadCountInfoByCid, cid:");
            sb2.append(str);
            logDbFlow(StringBuilderCache.release(sb2));
            return conversationUnreadCountInfo;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final Map<String, ConversationUnreadCountInfo> queryUnreadCountInfoByCidList(List<String> list) {
        if (list.isEmpty()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit;
        String str = "select * from conversation_unreadcount where " + IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key + " in (";
        StringBuilder sb = new StringBuilder(str);
        HashMap map = new HashMap();
        ICursor iCursorRawQuery = null;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i2 != i - 1 && i3 != list.size() - 1) {
                i2++;
                sb.append("'");
                sb.append(list.get(i3));
                sb.append("',");
            } else {
                sb.append("'");
                sb.append(list.get(i3));
                sb.append("')");
                try {
                    try {
                        iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                        buildBatchConvUnreadCountInfo(iCursorRawQuery, map);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationUnreadCountDao", "queryUnreadCountInfoByCidList", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationUnreadCountDaogetMembersMap", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                    }
                    getIMDBHelper().close(iCursorRawQuery);
                    sb = new StringBuilder(str);
                    i2 = 0;
                } catch (Throwable th) {
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            }
        }
        getReportManager().reportDBCost("queryUnreadCountInfoByCidList", jCurrentTimeMillis);
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final boolean LJJJJIZL(Conversation conversation) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        boolean z;
        if (conversation == null) {
            return false;
        }
        ConversationUnreadCountInfo convUnreadCountInfo = conversation.getConvUnreadCountInfo();
        if (convUnreadCountInfo == null || !(!convUnreadCountInfo.LIZ.isEmpty())) {
            return true;
        }
        try {
            for (ConversationUnreadCountInfo.ConversationUnreadCount conversationUnreadCount : convUnreadCountInfo.getUnreadCountList()) {
                if (conversationUnreadCount != null) {
                    ConversationUnreadCountInfo.ConversationUnreadCountType unreadCountType = conversationUnreadCount.getUnreadCountType();
                    String conversationId = conversationUnreadCount.getConversationId();
                    ConversationUnreadCountInfo.ConversationUnreadCount conversationUnreadCountQueryUnreadCountByCidAndType = queryUnreadCountByCidAndType(conversationId, unreadCountType);
                    int iIntValue4 = -1;
                    if (conversationUnreadCount.getReadBadgeCount() == null) {
                        iIntValue = -1;
                    } else {
                        iIntValue = conversationUnreadCount.getReadBadgeCount().intValue();
                    }
                    if (conversationUnreadCount.getBadgeCount() != null) {
                        iIntValue2 = conversationUnreadCount.getBadgeCount().intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    if (conversationUnreadCountQueryUnreadCountByCidAndType == null) {
                        if (!r3(conversationId, conversationUnreadCount.getUnreadCountType(), iIntValue, iIntValue2)) {
                            loge("insertOrUpdateConversationUnReadCount, insert failed.");
                            return false;
                        }
                    } else {
                        if (conversationUnreadCountQueryUnreadCountByCidAndType.getReadBadgeCount() == null) {
                            iIntValue3 = -1;
                        } else {
                            iIntValue3 = conversationUnreadCountQueryUnreadCountByCidAndType.getReadBadgeCount().intValue();
                        }
                        if (conversationUnreadCountQueryUnreadCountByCidAndType.getBadgeCount() != null) {
                            iIntValue4 = conversationUnreadCountQueryUnreadCountByCidAndType.getBadgeCount().intValue();
                        }
                        ContentValues contentValues = new ContentValues();
                        if (iIntValue3 < iIntValue) {
                            contentValues.put(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_READ_BADGE_COUNT.key, Integer.valueOf(iIntValue));
                            z = true;
                        } else {
                            z = false;
                        }
                        if (iIntValue4 >= iIntValue2) {
                            if (z) {
                            }
                        } else {
                            contentValues.put(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_BADGE_COUNT.key, Integer.valueOf(iIntValue2));
                        }
                        IIMDBProxy iMDBProxy = getIMDBProxy();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_ID.key);
                        sb.append("=? and ");
                        sb.append(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_UNREAD_COUNT_TYPE.key);
                        sb.append("=?");
                        iMDBProxy.update("conversation_unreadcount", contentValues, StringBuilderCache.release(sb), new String[]{conversationId, String.valueOf(unreadCountType.getType())});
                    }
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationUnreadCountDao", "insertOrUpdateConversationUnReadCount", "java/lang/Exception", ProfileManager.VERSION);
            loge("insertOrUpdateConversationUnReadCount ", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return false;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final void buildBatchConvUnreadCountInfo(ICursor iCursor, Map<String, ConversationUnreadCountInfo> map) {
        if (iCursor == null) {
            return;
        }
        int columnIndex = iCursor.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_UNREAD_COUNT_TYPE.key);
        int columnIndex3 = iCursor.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_READ_BADGE_COUNT.key);
        int columnIndex4 = iCursor.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_BADGE_COUNT.key);
        while (iCursor.moveToNext()) {
            ConversationUnreadCountInfo.ConversationUnreadCount conversationUnreadCount = new ConversationUnreadCountInfo.ConversationUnreadCount();
            conversationUnreadCount.setConversationId(iCursor.getString(columnIndex));
            conversationUnreadCount.setUnreadCountType(ConversationUnreadCountInfo.ConversationUnreadCountType.Companion.getType(iCursor.getInt(columnIndex2)));
            conversationUnreadCount.setReadBadgeCount(Integer.valueOf(iCursor.getInt(columnIndex3)));
            conversationUnreadCount.setBadgeCount(Integer.valueOf(iCursor.getInt(columnIndex4)));
            ConversationUnreadCountInfo conversationUnreadCountInfo = map.get(conversationUnreadCount.getConversationId());
            if (conversationUnreadCountInfo != null) {
                conversationUnreadCountInfo.addUnreadCount(conversationUnreadCount);
            } else {
                ConversationUnreadCountInfo conversationUnreadCountInfo2 = new ConversationUnreadCountInfo();
                conversationUnreadCountInfo2.addUnreadCount(conversationUnreadCount);
                map.put(conversationUnreadCount.getConversationId(), conversationUnreadCountInfo2);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final void buildSingleConvUnreadCountInfo(ICursor iCursor, ConversationUnreadCountInfo conversationUnreadCountInfo) {
        if (iCursor == null) {
            return;
        }
        int columnIndex = iCursor.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_UNREAD_COUNT_TYPE.key);
        int columnIndex3 = iCursor.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_READ_BADGE_COUNT.key);
        int columnIndex4 = iCursor.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_BADGE_COUNT.key);
        while (iCursor.moveToNext()) {
            ConversationUnreadCountInfo.ConversationUnreadCount conversationUnreadCount = new ConversationUnreadCountInfo.ConversationUnreadCount();
            conversationUnreadCount.setConversationId(iCursor.getString(columnIndex));
            conversationUnreadCount.setUnreadCountType(ConversationUnreadCountInfo.ConversationUnreadCountType.Companion.getType(iCursor.getInt(columnIndex2)));
            conversationUnreadCount.setReadBadgeCount(Integer.valueOf(iCursor.getInt(columnIndex3)));
            conversationUnreadCount.setBadgeCount(Integer.valueOf(iCursor.getInt(columnIndex4)));
            conversationUnreadCountInfo.addUnreadCount(conversationUnreadCount);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationUnreadCountDao
    public final ConversationUnreadCountInfo.ConversationUnreadCount queryUnreadCountByCidAndType(String str, ConversationUnreadCountInfo.ConversationUnreadCountType conversationUnreadCountType) {
        ConversationUnreadCountInfo.ConversationUnreadCount conversationUnreadCount;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from conversation_unreadcount where ");
                DBConversationUnreadCountColumn dBConversationUnreadCountColumn = DBConversationUnreadCountColumn.COLUMN_CONVERSATION_ID;
                sb.append(dBConversationUnreadCountColumn.key);
                sb.append("=? and ");
                DBConversationUnreadCountColumn dBConversationUnreadCountColumn2 = DBConversationUnreadCountColumn.COLUMN_CONVERSATION_UNREAD_COUNT_TYPE;
                sb.append(dBConversationUnreadCountColumn2.key);
                sb.append("=?");
                ICursor iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(conversationUnreadCountType.getType())});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    conversationUnreadCount = new ConversationUnreadCountInfo.ConversationUnreadCount();
                    try {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationUnreadCountColumn.key);
                        int columnIndex2 = iCursorRawQuery.getColumnIndex(dBConversationUnreadCountColumn2.key);
                        int columnIndex3 = iCursorRawQuery.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_READ_BADGE_COUNT.key);
                        int columnIndex4 = iCursorRawQuery.getColumnIndex(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_BADGE_COUNT.key);
                        conversationUnreadCount.setConversationId(iCursorRawQuery.getString(columnIndex));
                        conversationUnreadCount.setUnreadCountType(ConversationUnreadCountInfo.ConversationUnreadCountType.Companion.getType(iCursorRawQuery.getInt(columnIndex2)));
                        conversationUnreadCount.setReadBadgeCount(Integer.valueOf(iCursorRawQuery.getInt(columnIndex3)));
                        conversationUnreadCount.setBadgeCount(Integer.valueOf(iCursorRawQuery.getInt(columnIndex4)));
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationUnreadCountDao", "queryUnreadCountByCidAndType", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        loge("IMConversationUnreadCountDaoqueryUnreadCountByCidAndType", e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBHelper().close((ICursor) null);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("IMConversationUnreadCountDaoqueryUnreadCountByCidAndType, cid:");
                        sb2.append(str);
                        logDbFlow(StringBuilderCache.release(sb2));
                        return conversationUnreadCount;
                    }
                } else {
                    conversationUnreadCount = null;
                }
            } catch (Exception e2) {
                e = e2;
                conversationUnreadCount = null;
            }
            getIMDBHelper().close((ICursor) null);
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("IMConversationUnreadCountDaoqueryUnreadCountByCidAndType, cid:");
            sb22.append(str);
            logDbFlow(StringBuilderCache.release(sb22));
            return conversationUnreadCount;
        } catch (Throwable th) {
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
    }

    public enum DBConversationUnreadCountColumn {
        COLUMN_CONVERSATION_ID("conversation_id", "TEXT"),
        COLUMN_CONVERSATION_UNREAD_COUNT_TYPE("type", "INTEGER"),
        COLUMN_CONVERSATION_READ_BADGE_COUNT("read_badge_count", "INTEGER"),
        COLUMN_CONVERSATION_BADGE_COUNT("badge_count", "INTEGER");

        public String key;
        public String type;

        DBConversationUnreadCountColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }

    public final boolean r3(String str, ConversationUnreadCountInfo.ConversationUnreadCountType conversationUnreadCountType, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMConversationUnreadCountDaoinsertUnreadCountInfo:");
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(conversationUnreadCountType);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        int type = conversationUnreadCountType.getType();
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_ID.key, str);
        contentValues.put(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_UNREAD_COUNT_TYPE.key, Integer.valueOf(type));
        contentValues.put(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_READ_BADGE_COUNT.key, Integer.valueOf(i));
        contentValues.put(DBConversationUnreadCountColumn.COLUMN_CONVERSATION_BADGE_COUNT.key, Integer.valueOf(i2));
        boolean z = false;
        try {
            if (getIMDBProxy().insert("conversation_unreadcount", null, contentValues) >= 0) {
                z = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationUnreadCountDao", "insertUnreadCountInfo", "java/lang/Exception", ProfileManager.VERSION);
            loge("IMConversationUnreadCountDaoinsertUnreadCountInfo", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
        }
        getReportManager().reportDBCost("insertOrUpdateUnreadCountInfo", jCurrentTimeMillis);
        return z;
    }
}
