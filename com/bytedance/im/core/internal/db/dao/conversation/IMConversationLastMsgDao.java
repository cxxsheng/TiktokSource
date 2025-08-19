package com.bytedance.im.core.internal.db.dao.conversation;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMConversationLastMsgDao extends IMConversationCommonDao implements IIMConversationLastMsgDao {
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationOrderTimestamp(String str, long j) {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void deleteConversationLastHintMsgUuid() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("deleteConversationLastHintMsgUuid");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.putNull(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key);
            getIMDBProxy().update("conversation_list", contentValues, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc12", "delcon3lashinmsuu", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteConversationLastHintMsgUuid ");
            sb.append(e);
            loge(StringBuilderCache.release(sb));
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        getReportManager().reportDBCost("IMConversationLastMsgDao.deleteConversationLastHintMsgUuid()", jCurrentTimeMillis);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void deleteConversationsLastShowMsgUuid() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("deleteConversationsLastShowMsgUuid");
        try {
            getIMDBProxy().execSQL("UPDATE conversation_list SET " + IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key + " = NULL");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc12", "delcon16lassmsuu", "java/lang/Exception", ProfileManager.VERSION);
            loge("deleteConversationsLastShowMsgUuid " + e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        getReportManager().reportDBCost("IMConversationLastMsgDao.deleteConversationsLastShowMsgUuid()", jCurrentTimeMillis);
    }

    public IMConversationLastMsgDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final boolean updateLastMsgToConversation(Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            String conversationId = message.getConversationId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLastMsgToConversation:");
            sb.append(conversationId);
            logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX.key, Long.valueOf(message.getIndex()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key, Long.valueOf(message.getCreatedAt()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, message.getUuid());
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key, Long.valueOf(message.getOrderIndex()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_STATUS.key, Integer.valueOf(IMEnum.ConversationStatus.Display.set(Q3(conversationId), 0)));
                if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint() && getAspectWrapper().w2(message, "IMConversationLastMsgDao.updateLastMsgToConversation")) {
                    contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key, message.getUuid());
                }
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId}) > 0) {
                    z = true;
                }
                getReportManager().reportDBCost("IMConversationLastMsgDao.updateLastMsgToConversation(Message)", jCurrentTimeMillis);
                return z;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc12", "ulasmstcon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateLastMsgToConversation ", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationLastHintMsgUuid(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        if (str2 == null) {
            contentValues.putNull(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key);
        } else {
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key, str2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb.append("=?");
        getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("IMConversationLastMsgDao.updateConversationLastHintMsgUuid(String,String)", jCurrentTimeMillis);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationLastMsgCreateTime(Conversation conversation, Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversation != null && message != null) {
            try {
                getIMDBProxy().execSQL(O.C("update conversation_list set ", IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key, "=", Long.valueOf(message.getCreatedAt()), " where ", IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key, "='", conversation.getConversationId(), "'"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc12", "ucon3lasmscti", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateConversationLastMsgCreateTime", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getReportManager().reportDBCost("IMConversationLastMsgDao.updateConversationLastMsgCreateTime(Conversation,Message)", jCurrentTimeMillis);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationLastShowMsgUuid(Conversation conversation, Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId()) && message != null) {
            String conversationId = conversation.getConversationId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(conversationId);
            logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, message.getUuid());
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId});
                getReportManager().reportDBCost("IMConversationLastMsgDao.updateConversationLastShowMsgUuid(Conversation,Message)", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc12", "ucon3lassmsuu", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateConversationLastShowMsgUuid ", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final boolean updateConversationWhenRecvMsg(Conversation conversation, boolean z, boolean z2, boolean z3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateConversationWhenRecvMsg:");
        sb.append(conversation.getConversationId());
        logDbFlow(StringBuilderCache.release(sb));
        boolean z4 = false;
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX.key, Long.valueOf(conversation.getLastMessageIndex()));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, conversation.getLastShowMessageUuid());
            if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key, conversation.getLastHintMessageUuid());
            }
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key, Long.valueOf(conversation.getLastMessageOrderIndex()));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key, Long.valueOf(conversation.getUpdatedTime()));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MAX_INDEX_V2.key, Long.valueOf(conversation.getMaxIndexV2()));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_BADGE_COUNT.key, Integer.valueOf(conversation.getBadgeCount()));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key, Long.valueOf(conversation.getUnreadCount()));
            if (ImSupportThreadSettings.LIZ(this.imSdkContext)) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantBadgeCount()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantUnreadBadgeCount()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT.key, Integer.valueOf(conversation.getThreadImportantBadgeCount()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key, Integer.valueOf(conversation.getThreadImportantUnreadBadgeCount()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT.key, Integer.valueOf(conversation.getThreadMessageCount()));
            }
            if (getCommonUtil().h3()) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key, Long.valueOf(conversation.getBizUnreadCount()));
            }
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key, Integer.valueOf(conversation.getDeleted()));
            if (z) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX.key, Long.valueOf(conversation.getReadIndex()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V2.key, Long.valueOf(conversation.getReadIndexV2()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getReadBadgeCount()));
                if (ImSupportThreadSettings.LIZ(this.imSdkContext)) {
                    contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()));
                    contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getThreadImportantReadBadgeCount()));
                }
            }
            if (z2) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key, (Integer) 1);
            }
            if (z3) {
                String str = IMBaseConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.key;
                ConvertUtils convertUtils = getConvertUtils();
                Map<String, String> localExt = conversation.getLocalExt();
                convertUtils.getClass();
                contentValues.put(str, ConvertUtils.s3(localExt));
            }
            if (getIMClient().getOptions().enableNotDisplayConversation) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_STATUS.key, Integer.valueOf(conversation.getStatus()));
            }
            if (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext)) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key, Long.valueOf(conversation.getSortOrder()));
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key, Long.valueOf(conversation.getUnreadDemoteTime()));
            }
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversation.getConversationId()}) > 0) {
                z4 = true;
            }
            getReportManager().reportDBCost("IMConversationLastMsgDao.updateConversationWhenRecvMsg(Conversation,Boolean,Boolean,Boolean)", jCurrentTimeMillis);
            return z4;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc12", "ucon3whrec29ms", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateConversationWhenRecvMsg ", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return z4;
        }
    }
}
