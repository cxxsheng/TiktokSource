package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class IMConversationSubInfoDao extends AbsDaoProvider implements IIMConversationSubInfoDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final void deleteAll() {
        getIMDBProxy().delete("conversation_sub_info", null, null);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final void deleteClosedSubConv() {
        logDbFlow("IMConversationSubInfoDao trimBCConv ");
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBSubConversationColumn.COLUMN_STATUS.key);
        sb.append("=?");
        iMDBProxy.delete("conversation_sub_info", StringBuilderCache.release(sb), new String[]{String.valueOf(1)});
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_sub_info (");
        for (DBSubConversationColumn dBSubConversationColumn : DBSubConversationColumn.values()) {
            sb.append(dBSubConversationColumn.key);
            sb.append(" ");
            sb.append(dBSubConversationColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    public IMConversationSubInfoDao(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final boolean delete(long j) {
        if (j == 0) {
            return false;
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBSubConversationColumn.COLUMN_SHORT_ID.key);
        sb.append("=?");
        return iMDBProxy.delete("conversation_sub_info", StringBuilderCache.release(sb), new String[]{String.valueOf(j)});
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final boolean deleteByParentConversationId(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        List<ConversationSubInfo> conversationSubInfoByParentConversationId = getConversationSubInfoByParentConversationId(str);
        if (!conversationSubInfoByParentConversationId.isEmpty()) {
            Iterator<ConversationSubInfo> it = conversationSubInfoByParentConversationId.iterator();
            while (it.hasNext()) {
                ((IMConversationMemberDao) j3()).deleteConversation(String.valueOf(it.next().getShortId()));
            }
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBSubConversationColumn.COLUMN_PARENT_CONVERSATION_ID.key);
        sb.append("=?");
        return iMDBProxy.delete("conversation_sub_info", StringBuilderCache.release(sb), new String[]{str});
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final ConversationSubInfo get(long j) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        conversationSubInfoS3 = null;
        conversationSubInfoS3 = null;
        conversationSubInfoS3 = null;
        ConversationSubInfo conversationSubInfoS3 = null;
        if (j == 0) {
            return null;
        }
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select * from conversation_sub_info where ");
            sb.append(DBSubConversationColumn.COLUMN_SHORT_ID.key);
            sb.append("=?");
            iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(j)});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            conversationSubInfoS3 = s3(iCursorRawQuery);
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationSubInfoDao", "g", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationSubInfoDAO getByMessage ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return conversationSubInfoS3;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDBHelper().close(iCursor);
            throw th;
        }
        getIMDBHelper().close(iCursorRawQuery);
        return conversationSubInfoS3;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final List<ConversationSubInfo> getConversationSubInfoByParentConversationId(String str) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        logDbFlow("IMConversationSubInfoDao getConversationSubInfoByParentConversationId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from conversation_sub_info where ");
                sb.append(DBSubConversationColumn.COLUMN_PARENT_CONVERSATION_ID.key);
                sb.append("=? ");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    arrayList.add(s3(iCursorRawQuery));
                }
                getReportManager().reportDBCost("IMConversationSubInfoDao getConversationSubInfoByParentConversationId", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationSubInfoDao", "getConversationSubInfoByParentConversationId", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationSubInfoDao getConversationSubInfoByParentConversationId", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    public final Map<String, ConversationSubInfo> getSubInfoMap(List<Long> list) {
        if (list.size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        int i = getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit;
        String str = "select * from conversation_sub_info where " + DBSubConversationColumn.COLUMN_SHORT_ID.key + " in (";
        StringBuilder sb = new StringBuilder(str);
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
                        t3(iCursorRawQuery, map);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationSubInfoDao", "getSubInfoMap", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationSubInfoDao getSubInfoMap ", e);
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
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f1  */
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationSubInfoDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean insertOrUpdate(com.bytedance.im.core.db.model.ConversationSubInfo r11) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationSubInfoDao.insertOrUpdate(com.bytedance.im.core.db.model.ConversationSubInfo):boolean");
    }

    public final ConversationSubInfo s3(ICursor iCursor) {
        ConversationSubInfo conversationSubInfo = new ConversationSubInfo();
        conversationSubInfo.setShortId(iCursor.getLong(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_SHORT_ID.key)));
        conversationSubInfo.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_CONVERSATION_ID.key)));
        conversationSubInfo.setParentConversationShortId(iCursor.getLong(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_PARENT_SHORT_ID.key)));
        conversationSubInfo.setParentConversationId(iCursor.getString(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_PARENT_CONVERSATION_ID.key)));
        conversationSubInfo.setConversationType(iCursor.getInt(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_CONVERSATION_TYPE.key)));
        conversationSubInfo.setStatus(iCursor.getInt(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_STATUS.key)));
        conversationSubInfo.setBizStatus(iCursor.getString(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_BIZ_STATUS.key)));
        conversationSubInfo.setCreateTime(iCursor.getLong(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_CREATE_TIME.key)));
        conversationSubInfo.setModifyTime(iCursor.getLong(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_MODIFY_TIME.key)));
        conversationSubInfo.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_EXTRA.key)));
        conversationSubInfo.setInbox(iCursor.getInt(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_INBOX_TYPE.key)));
        conversationSubInfo.setVersion(iCursor.getLong(iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_VERSION.key)));
        conversationSubInfo.setMemberList(((IMConversationMemberDao) j3()).getMemberList(conversationSubInfo.getConversationId()));
        return conversationSubInfo;
    }

    public final void r3(ISQLiteStatement iSQLiteStatement, ConversationSubInfo conversationSubInfo) {
        if (iSQLiteStatement != null && conversationSubInfo != null) {
            iSQLiteStatement.clearBindings();
            iSQLiteStatement.bindLong(DBSubConversationColumn.COLUMN_SHORT_ID.ordinal() + 1, conversationSubInfo.getShortId());
            iSQLiteStatement.bindString(DBSubConversationColumn.COLUMN_CONVERSATION_ID.ordinal() + 1, getCommonUtil().getSafeString(conversationSubInfo.getConversationId()));
            iSQLiteStatement.bindString(DBSubConversationColumn.COLUMN_PARENT_CONVERSATION_ID.ordinal() + 1, getCommonUtil().getSafeString(conversationSubInfo.getParentConversationId()));
            iSQLiteStatement.bindLong(DBSubConversationColumn.COLUMN_PARENT_SHORT_ID.ordinal() + 1, conversationSubInfo.getParentConversationShortId());
            iSQLiteStatement.bindLong(DBSubConversationColumn.COLUMN_CONVERSATION_TYPE.ordinal() + 1, conversationSubInfo.getConversationType());
            iSQLiteStatement.bindLong(DBSubConversationColumn.COLUMN_STATUS.ordinal() + 1, conversationSubInfo.getStatus());
            iSQLiteStatement.bindString(DBSubConversationColumn.COLUMN_BIZ_STATUS.ordinal() + 1, getCommonUtil().getSafeString(conversationSubInfo.getBizStatus()));
            iSQLiteStatement.bindLong(DBSubConversationColumn.COLUMN_CREATE_TIME.ordinal() + 1, conversationSubInfo.getCreateTime());
            iSQLiteStatement.bindLong(DBSubConversationColumn.COLUMN_MODIFY_TIME.ordinal() + 1, conversationSubInfo.getModifyTime());
            iSQLiteStatement.bindString(DBSubConversationColumn.COLUMN_EXTRA.ordinal() + 1, getCommonUtil().getSafeString(conversationSubInfo.getExtStr()));
            iSQLiteStatement.bindLong(DBSubConversationColumn.COLUMN_INBOX_TYPE.ordinal() + 1, conversationSubInfo.getInbox());
            iSQLiteStatement.bindLong(DBSubConversationColumn.COLUMN_VERSION.ordinal() + 1, conversationSubInfo.getVersion());
        }
    }

    public final void t3(ICursor iCursor, Map<String, ConversationSubInfo> map) {
        if (iCursor == null) {
            return;
        }
        int columnIndex = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_SHORT_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_CONVERSATION_ID.key);
        int columnIndex3 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_PARENT_SHORT_ID.key);
        int columnIndex4 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_PARENT_CONVERSATION_ID.key);
        int columnIndex5 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_CONVERSATION_TYPE.key);
        int columnIndex6 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_STATUS.key);
        int columnIndex7 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_BIZ_STATUS.key);
        int columnIndex8 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_CREATE_TIME.key);
        int columnIndex9 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_MODIFY_TIME.key);
        int columnIndex10 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_EXTRA.key);
        int columnIndex11 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_INBOX_TYPE.key);
        int columnIndex12 = iCursor.getColumnIndex(DBSubConversationColumn.COLUMN_VERSION.key);
        while (iCursor.moveToNext()) {
            ConversationSubInfo conversationSubInfo = new ConversationSubInfo();
            conversationSubInfo.setShortId(iCursor.getLong(columnIndex));
            conversationSubInfo.setConversationId(iCursor.getString(columnIndex2));
            conversationSubInfo.setParentConversationShortId(iCursor.getLong(columnIndex3));
            conversationSubInfo.setParentConversationId(iCursor.getString(columnIndex4));
            conversationSubInfo.setConversationType(iCursor.getInt(columnIndex5));
            conversationSubInfo.setStatus(iCursor.getInt(columnIndex6));
            conversationSubInfo.setBizStatus(iCursor.getString(columnIndex7));
            conversationSubInfo.setCreateTime(iCursor.getLong(columnIndex8));
            conversationSubInfo.setModifyTime(iCursor.getLong(columnIndex9));
            conversationSubInfo.setExtStr(iCursor.getString(columnIndex10));
            conversationSubInfo.setInbox(iCursor.getInt(columnIndex11));
            conversationSubInfo.setVersion(iCursor.getLong(columnIndex12));
            conversationSubInfo.setMemberList(((IMConversationMemberDao) j3()).getMemberList(conversationSubInfo.getConversationId()));
            ((HashMap) map).put(conversationSubInfo.getParentConversationId(), conversationSubInfo);
        }
    }

    public enum DBSubConversationColumn {
        COLUMN_SHORT_ID("short_id", "BIGINT PRIMARY KEY"),
        COLUMN_CONVERSATION_ID("conversation_id", "TEXT"),
        COLUMN_PARENT_CONVERSATION_ID("parent_conversation_id", "TEXT"),
        COLUMN_PARENT_SHORT_ID("parent_short_id", "BIGINT"),
        COLUMN_CONVERSATION_TYPE("conversation_type", "INTEGER"),
        COLUMN_STATUS("status", "INTEGER"),
        COLUMN_BIZ_STATUS("biz_status", "TEXT"),
        COLUMN_CREATE_TIME("create_time", "BIGINT"),
        COLUMN_MODIFY_TIME("modify_time", " BIGINT"),
        COLUMN_EXTRA("ext", "TEXT"),
        COLUMN_INBOX_TYPE("inbox_type", "INTEGER"),
        COLUMN_VERSION("version", " BIGINT");

        public String key;
        public String type;

        DBSubConversationColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }
}
