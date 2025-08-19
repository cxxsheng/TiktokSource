package com.bytedance.im.core.internal.db.dao.conversation;

import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMConversationUnreadDao extends IMConversationCommonDao implements IIMConversationUnreadDao {
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> batchGetUnreadConversationListSync() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT * FROM conversation_list AS A INNER JOIN conversation_setting AS B WHERE A.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append(" = B.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" AND A.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                sb.append(" = ");
                sb.append(IMEnum.ConversationType.SINGLE_CHAT);
                sb.append(" AND B.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
                sb.append(" = 0 AND A.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append(" = 0 AND A.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
                sb.append(" = 0 AND A.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key);
                sb.append(" != 0");
                if (getCommonUtil().l3()) {
                    sb.append(" AND A.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb.append("=0");
                }
                if (getFoldGroupBoxManager().g3()) {
                    sb.append(" AND A.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key);
                    sb.append("=0");
                }
                sb.append(" ORDER BY ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key);
                sb.append(" DESC LIMIT 100");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                E3(iCursorRawQuery, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "batgunrcon3lisy", "java/lang/Exception", ProfileManager.VERSION);
                loge("batchGetConversationIdFromUidSync " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationUnreadDao.batchGetUnreadConversationListSync()", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> getUnReadConversationList() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getUnReadConversationList");
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                String strX3 = IMBaseConversationDao.x3("select * from conversation_list where " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key + "=0 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=0 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key + " > 0");
                if (getCommonUtil().l3()) {
                    strX3 = strX3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strX3, null);
                if (iCursorRawQuery != null) {
                    E3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "gunreacon3li", "java/lang/Exception", ProfileManager.VERSION);
                loge("getUnReadConversationList " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationUnreadDao.getUnReadConversationList()", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00f6 A[Catch: Exception -> 0x0152, all -> 0x0178, TryCatch #3 {all -> 0x0178, blocks: (B:16:0x00ea, B:18:0x00f6, B:19:0x0114, B:21:0x011a, B:22:0x0145, B:23:0x0148, B:32:0x015b), top: B:40:0x0028 }] */
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, com.bytedance.im.core.label.UnReadCountInfo> getBizUnreadCount() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.dao.conversation.IMConversationUnreadDao.getBizUnreadCount():java.util.Map");
    }

    public IMConversationUnreadDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long computeUnreadCount(String str) {
        return computeUnreadCount(getConversation(str));
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List LJJJLIIL(IMConversationBuildParams iMConversationBuildParams) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            try {
                String strZ3 = z3("select * from conversation_list");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strZ3);
                sb.append(" and ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key);
                sb.append("!=0");
                String strRelease = StringBuilderCache.release(sb);
                if (iMConversationBuildParams.queryConversationType != -1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(" and ");
                    sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                    sb2.append("!=");
                    sb2.append(iMConversationBuildParams.queryConversationType);
                    strRelease = StringBuilderCache.release(sb2);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        try {
                            arrayList.add(C3(iCursorRawQuery, iMConversationBuildParams, null));
                        } catch (Exception e) {
                            e = e;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "con15alunrcon3", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getAllUnreadConversation ");
                            sb3.append(e);
                            loge(StringBuilderCache.release(sb3));
                            IMMonitor.LIZLLL(this.imSdkContext, e);
                            iCursorRawQuery = iCursor;
                            getIMDBHelper().close(iCursorRawQuery);
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            iCursor = iCursorRawQuery;
                            getIMDBHelper().close(iCursor);
                            throw th;
                        }
                    }
                }
                getReportManager().reportDBCost("IMConversationUnreadDao.consumeAllUnreadConversation(IMConversationBuildParams,Consumer)", jCurrentTimeMillis);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        getIMDBHelper().close(iCursorRawQuery);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final void batchUpdateConversationBizUnreadCount(Map<String, UnReadCountInfo> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (map != null) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "batucon3bizunrcou", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateConversationBizUnreadCount", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            if (!map.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                sb.append("UPDATE ");
                sb.append("conversation_list");
                sb.append(" SET ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key);
                sb.append(" = ");
                sb.append(" CASE ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                for (Map.Entry<String, UnReadCountInfo> entry : map.entrySet()) {
                    sb.append(" WHEN '");
                    sb.append(entry.getKey());
                    sb.append("' THEN '");
                    if (entry.getValue() != null) {
                        sb.append(entry.getValue().LIZ);
                        sb.append("'");
                    }
                    sb2.append("'");
                    sb2.append(entry.getKey());
                    sb2.append("',");
                }
                if (sb2.length() > 0) {
                    sb2.deleteCharAt(sb2.length() - 1);
                }
                sb.append(" END WHERE ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append(" IN (");
                sb.append((CharSequence) sb2);
                sb.append(")");
                getIMDBProxy().execSQL(sb.toString());
                getReportManager().reportDBCost("IMConversationUnreadDao.batchUpdateConversationBizUnreadCount(Map)", jCurrentTimeMillis);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long getConversationUnreadCount(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long cursorLongValue = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConversationUnread, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT;
                sb2.append(dBConversationColumn.key);
                sb2.append(" from ");
                sb2.append("conversation_list");
                sb2.append(" where ");
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    cursorLongValue = getCommonUtil().getCursorLongValue(iCursorRawQuery, dBConversationColumn.key);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "gcon3unrcou", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationUnread ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationUnreadDao.getConversationUnreadCount(String)", jCurrentTimeMillis);
            return cursorLongValue;
        } catch (Throwable th) {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long computeUnreadCount(Conversation conversation) {
        if (conversation == null) {
            loge("computeUnreadCount conversation invalid");
            return 0L;
        }
        String conversationId = conversation.getConversationId();
        long readIndex = conversation.getReadIndex();
        long maxIndexV2 = conversation.getMaxIndexV2();
        int readBadgeCount = conversation.getReadBadgeCount();
        int badgeCount = conversation.getBadgeCount();
        if (TextUtils.isEmpty(conversationId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("computeUnreadCount cid invalid:");
            sb.append(conversationId);
            loge(StringBuilderCache.release(sb));
            return 0L;
        }
        SPUtils sPUtils = getSPUtils();
        if (!sPUtils.a.getBoolean(sPUtils.f4("ever_user_init_v2"), false) && !getSPUtils().isEverUseRecentLink()) {
            long jComputeUnreadMsgCount = s3().computeUnreadMsgCount(conversationId, readIndex);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cid: +");
            sb2.append(conversationId);
            sb2.append(", no recent messages, use readIndex, count:");
            sb2.append(jComputeUnreadMsgCount);
            logi(StringBuilderCache.release(sb2));
            return jComputeUnreadMsgCount;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("computeUnreadCount start, cid:");
        sb3.append(conversationId);
        sb3.append(", readBadgeCount:");
        sb3.append(readBadgeCount);
        sb3.append(", lastMsgBadgeCount:");
        sb3.append(badgeCount);
        logi("IMConversationUnreadDao", StringBuilderCache.release(sb3));
        if (readBadgeCount > 0 && badgeCount >= readBadgeCount) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("use badge, count:");
            int i = badgeCount - readBadgeCount;
            sb4.append(i);
            logi(StringBuilderCache.release(sb4));
            return i;
        }
        long j = getIMClient().getOptions().recentLinkConfig.baseIndexV2;
        long jComputeUnreadMsgCount2 = s3().computeUnreadMsgCount(conversationId, readIndex, getIMClient().getOptions().recentLinkConfig.baseIndexV2);
        if (j > 0 && maxIndexV2 >= j) {
            if (readBadgeCount < 0) {
                readBadgeCount = 0;
            }
            if (badgeCount < readBadgeCount) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("computeUnreadCount badge count invalid, readBadgeCount:");
                sb5.append(readBadgeCount);
                sb5.append(", lastMsgBadgeCount:");
                sb5.append(badgeCount);
                sb5.append(", count:");
                sb5.append(jComputeUnreadMsgCount2);
                loge(StringBuilderCache.release(sb5));
                getIMPerfMonitor().monitorBadgeCountInvalid(conversation);
                return jComputeUnreadMsgCount2;
            }
            long j2 = (badgeCount - readBadgeCount) + jComputeUnreadMsgCount2;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("use mix, continuous:");
            sb6.append(jComputeUnreadMsgCount2);
            sb6.append(", readBadgeCount:");
            sb6.append(readBadgeCount);
            sb6.append(", lastMsgBadgeCount:");
            sb6.append(badgeCount);
            sb6.append(", count:");
            sb6.append(j2);
            logi(StringBuilderCache.release(sb6));
            return j2;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("use old continue, maxIndexV2:");
        sb7.append(maxIndexV2);
        sb7.append(", baseIndexV2:");
        sb7.append(j);
        sb7.append(", count:");
        sb7.append(jComputeUnreadMsgCount2);
        logi(StringBuilderCache.release(sb7));
        return jComputeUnreadMsgCount2;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long getTotalUnreadCount(int i) {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        if (getUnReadCountHelper().d != null) {
            long totalUnreadCount = getUnReadCountHelper().getTotalUnreadCount(null);
            logDbFlow("calculate by inject calculator, count:" + totalUnreadCount + ", inbox:" + i);
            return totalUnreadCount;
        }
        try {
            try {
                StringBuilder sb = new StringBuilder("select sum(");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key);
                sb.append(") as total_unread_count from conversation_list left join conversation_setting on conversation_list.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append("=conversation_setting.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" where conversation_setting.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
                sb.append("=0");
                if (i != -1) {
                    sb.append(" and conversation_list.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_INBOX.key);
                    sb.append("=");
                    sb.append(i);
                }
                sb.append(" and conversation_list.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0 and conversation_list.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
                sb.append("=0");
                if (getFoldGroupBoxManager().g3()) {
                    sb.append(" and conversation_list.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key);
                    sb.append("=0");
                }
                if (getCommonUtil().l3()) {
                    sb.append(" and conversation_list.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb.append("=0");
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(IMBaseConversationDao.x3(sb.toString()), null);
                if (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    j = iCursorRawQuery.getInt(iCursorRawQuery.getColumnIndex("total_unread_count"));
                } else {
                    j = -1;
                }
            } catch (Exception e) {
                e = e;
                j = -1;
            }
            try {
                getReportManager().reportDBCost("IMConversationUnreadDao.getTotalUnreadCount(Int)", jCurrentTimeMillis);
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "gtotunrcou", "java/lang/Exception", ProfileManager.VERSION);
                loge("getTotalUnreadCount " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                getIMDBHelper().close(iCursorRawQuery);
                logDbFlow("count:" + j + ", inbox:" + i);
                return j;
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("count:" + j + ", inbox:" + i);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final void updateConversationUnreadDemoteTime(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId=");
        sb.append(str);
        sb.append(", unreadDemoteTime=");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key, Long.valueOf(j));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str});
        getReportManager().reportDBCost("IMConversationUnreadDao.updateConversationUnreadDemoteTime(String,Long)", jCurrentTimeMillis);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final void updateConversationBizUnreadCount(String str, long j) {
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key, Long.valueOf(j));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append("=?");
                getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{str});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.da.con3.imc4", "updateConversationUnreadCountV2", "java/lang/Throwable", ProfileManager.VERSION);
                loge("updateConversationUnreadCountV2", th);
                IMMonitor.LIZLLL(this.imSdkContext, th);
            }
            getReportManager().reportDBCost("IMConversationUnreadDao.updateConversationUnreadCountV2(String,Long)", jCurrentTimeMillis);
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            getIMDBProxy().execSQL("UPDATE conversation_list SET " + IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key + " = '" + j + "' WHERE " + IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key + " = '" + str + "'");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "ucon3bizunrcou", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateConversationBizUnreadCount", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
        }
        getReportManager().reportDBCost("IMConversationUnreadDao.updateConversationBizUnreadCount(String,Long)", jCurrentTimeMillis2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> getUnreadConversations(long j, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_list where " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key + "=0");
                sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=0");
                IMBaseConversationDao.y3(sb);
                if (getFoldGroupBoxManager().g3()) {
                    sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key + "=0");
                }
                if (getCommonUtil().l3()) {
                    sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0");
                }
                if (getIMClient().getOptions().enableNotDisplayConversation) {
                    sb.append(" AND " + H3(null));
                }
                sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0");
                sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key + " < " + j);
                sb.append(J3() + " limit " + i + ";");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    E3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "gunrcon16", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationBelowSortOrder " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationUnreadDao.getUnreadConversations(Long,Int)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> LJJIFFI(IMConversationBuildParams iMConversationBuildParams, boolean z, Consumer<Conversation> consumer) {
        String strRelease;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT CONV.* FROM conversation_list AS CONV INNER JOIN conversation_setting AS SETTING  WHERE CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append(" = SETTING.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                sb.append("=");
                sb.append(IMEnum.ConversationType.CONSULT_CHAT);
                sb.append(" AND SETTING.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
                sb.append("= 0 AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key);
                sb.append("> 0");
                String strRelease2 = StringBuilderCache.release(sb);
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease2);
                    sb2.append(" AND CONV.");
                    sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_ROLE.key);
                    sb2.append("=");
                    sb2.append(IMEnum.ConversationRole.USER);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append(" AND CONV.");
                    sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_ROLE.key);
                    sb3.append("=");
                    sb3.append(IMEnum.ConversationRole.CUSTOMER_SERVICE);
                    strRelease = StringBuilderCache.release(sb3);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(C3(iCursorRawQuery, iMConversationBuildParams, consumer));
                    }
                }
                getReportManager().reportDBCost("IMConversationUnreadDao.consumeAllUnreadConsultConversation(IMConversationBuildParams,Boolean,Consumer)", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "con15alunrcon24con3", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("consumeAllUnreadConsultConversation ");
                sb4.append(e);
                loge(StringBuilderCache.release(sb4));
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return arrayList;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        }
    }

    public final void U3(Map<String, UnReadCountInfo> map, Map<String, String> map2, Map<String, String> map3) {
        HashMap map4 = new HashMap();
        HashMap map5 = (HashMap) map;
        for (Object obj : map5.keySet()) {
            Object obj2 = ((HashMap) map2).get(obj);
            Object obj3 = ((HashMap) map3).get(obj);
            if (getIMClient().getBridge().isEnableMessageNotFloatAndNotHint() && obj3 != null) {
                map4.put(obj, obj3);
            } else {
                map4.put(obj, obj2);
            }
        }
        Collection<String> collectionFilterExists = s3().filterExists(map4.values());
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : map5.keySet()) {
            if (!collectionFilterExists.contains(map4.get(obj4))) {
                arrayList.add(obj4);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            map5.remove(it.next());
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List LLLLIILLL(int i, long j, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_list where " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key + "=0");
                sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=0");
                IMBaseConversationDao.y3(sb);
                if (getFoldGroupBoxManager().g3()) {
                    sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key + "=0");
                }
                if (getCommonUtil().l3()) {
                    sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0");
                }
                if (getIMClient().getOptions().enableNotDisplayConversation) {
                    sb.append(" AND " + H3(null));
                }
                sb.append(" AND " + IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
                sb.append(" not like ");
                sb.append("'% ");
                sb.append(str);
                sb.append(" %'");
                sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0");
                sb.append(" and " + IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key + " < " + j);
                sb.append(J3() + " limit " + i + ";");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    E3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc4", "getUnreadConversationsWithout", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationBelowSortOrder " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationUnreadDao.getUnreadConversations(Long,Int)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }
}
