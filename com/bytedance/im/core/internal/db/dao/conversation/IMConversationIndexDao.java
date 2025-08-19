package com.bytedance.im.core.internal.db.dao.conversation;

import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMConversationIndexDao extends IMBaseConversationDao implements IIMConversationIndexDao {
    public IMConversationIndexDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final long getConversationMinIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long cursorLongValue = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT ");
        IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX;
        sb.append(dBConversationColumn.key);
        sb.append(" FROM ");
        sb.append("conversation_list");
        sb.append(" WHERE ");
        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb.append("=?;");
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    cursorLongValue = getCommonUtil().getCursorLongValue(iCursorRawQuery, iCursorRawQuery.getColumnIndex(dBConversationColumn.key), dBConversationColumn.key);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc13", "gcon3minind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationMinIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationIndexDao.getConversationMinIndex(String)", jCurrentTimeMillis);
            return cursorLongValue;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final long getConversationReadIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = -1;
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConversationReadIndex, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX;
                sb2.append(dBConversationColumn.key);
                sb2.append(" from ");
                sb2.append("conversation_list");
                sb2.append(" where ");
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBConversationColumn.key));
                }
                getReportManager().reportDBCost("IMConversationIndexDao.getConversationReadIndex(String)", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc13", "gcon3reaind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationReadIndex ", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return j;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final boolean updateConversationMinIndexAndLocalExt(Conversation conversation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (conversation == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(conversation.getConversationId());
        logDbFlow(StringBuilderCache.release(sb));
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX.key, Long.valueOf(conversation.getMinIndex()));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V2.key, Long.valueOf(conversation.getMinIndexV2()));
            String str = IMBaseConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.key;
            ConvertUtils convertUtils = getConvertUtils();
            Map<String, String> localExt = conversation.getLocalExt();
            convertUtils.getClass();
            contentValues.put(str, ConvertUtils.s3(localExt));
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversation.getConversationId()}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("IMConversationIndexDao.updateConversationMinIndexAndLocalExt(Conversation)", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc13", "ucon3minindandlocext1", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateConversationMinIndexAndLocalExt", e);
            getIMMonitor().monitorException2(this.imSdkContext, e);
            return z;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final boolean updateConversationRead(Conversation conversation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            String conversationId = conversation.getConversationId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(conversationId);
            logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key, Long.valueOf(conversation.getUnreadCount()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX.key, Long.valueOf(conversation.getReadIndex()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V2.key, Long.valueOf(conversation.getReadIndexV2()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getReadBadgeCount()));
                if (getCommonUtil().h3()) {
                    contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key, Long.valueOf(conversation.getBizUnreadCount()));
                }
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantUnreadBadgeCount()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getThreadImportantReadBadgeCount()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key, Integer.valueOf(conversation.getThreadImportantUnreadBadgeCount()));
                Map<String, String> localExt = conversation.getLocalExt();
                if (conversation.getReadBadgeCount() > 0 && !TextUtils.equals(localExt.get("s:read_badge_count_update"), ProfileManager.VERSION)) {
                    localExt.put("s:read_badge_count_update", ProfileManager.VERSION);
                    String str = IMBaseConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.key;
                    getConvertUtils().getClass();
                    contentValues.put(str, ConvertUtils.s3(localExt));
                    logi("read badge count updated");
                }
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId}) > 0) {
                    z = true;
                }
                getReportManager().reportDBCost("IMConversationIndexDao.updateConversationRead(Conversation)", jCurrentTimeMillis);
                return z;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc13", "ucon3rea", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateConversationRead ", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final boolean updateConversationMinIndex(String str, long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX.key, Long.valueOf(j));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V2.key, Long.valueOf(j2));
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("IMConversationIndexDao.updateConversationMinIndex(String,Long,Long)", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc13", "ucon3minind", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateConversationMinIndex ", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return z;
        }
    }
}
