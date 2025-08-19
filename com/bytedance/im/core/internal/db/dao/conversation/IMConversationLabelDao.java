package com.bytedance.im.core.internal.db.dao.conversation;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes37.dex */
public class IMConversationLabelDao extends IMConversationCommonDao implements IIMConversationLabelDao {
    public IMConversationLabelDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final void batchUpdateConversationLabel(ArrayList<Conversation> arrayList) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (arrayList != null) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc6", "batucon3lab", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateConversationBizUnreadCount", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            if (!arrayList.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                sb.append("UPDATE ");
                sb.append("conversation_list");
                sb.append(" SET ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
                sb.append(" = ");
                sb.append(" CASE ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                Iterator<Conversation> it = arrayList.iterator();
                while (it.hasNext()) {
                    Conversation next = it.next();
                    sb.append(" WHEN '");
                    sb.append(next.getConversationId());
                    sb.append("' THEN '");
                    sb.append(next.getLabelListStr());
                    sb.append("'");
                    sb2.append("'");
                    sb2.append(next.getConversationId());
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
                getReportManager().reportDBCost("IMConversationLabelDao.batchUpdateConversationLabel(ArrayList)", jCurrentTimeMillis);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final int getLabeledConversationCount(ArrayList<HashSet<String>> arrayList) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int count = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT " + IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key + " FROM conversation_list WHERE ");
                for (int i = 0; i < arrayList.size(); i++) {
                    HashSet<String> hashSet = arrayList.get(i);
                    if (!hashSet.isEmpty()) {
                        sb.append("(");
                        Iterator<String> it = hashSet.iterator();
                        int i2 = 0;
                        while (it.hasNext()) {
                            String next = it.next();
                            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
                            sb.append(" like ");
                            sb.append("'% ");
                            sb.append(next);
                            sb.append(" %'");
                            if (i2 != hashSet.size() - 1) {
                                sb.append(" or ");
                            }
                            i2++;
                        }
                        sb.append(")");
                    }
                    if (i != arrayList.size() - 1) {
                        sb.append(" and ");
                    }
                }
                IMBaseConversationDao.y3(sb);
                if (getCommonUtil().l3()) {
                    sb.append(" AND " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0");
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    count = iCursorRawQuery.getCount();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc6", "glab1con3cou", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllUnlabeledConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationLabelDao.getLabeledConversationCount(ArrayList)", jCurrentTimeMillis);
            return count;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.im.core.dependency.IIMSdkDBHelper] */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.bytedance.im.core.client.mi.AbstractMultiInstanceObject, com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao, com.bytedance.im.core.internal.db.dao.conversation.IMConversationLabelDao, com.bytedance.im.core.mi.MultiInstanceBaseForIMClient, com.bytedance.im.core.mi.MultiInstanceBaseObject] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final Conversation getLastUnreadConversationByTargetLabel(List<String> list) throws Throwable {
        ?? RawQuery = " AND CONV.";
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        conversationB3 = null;
        conversationB3 = null;
        conversationB3 = null;
        Conversation conversationB3 = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT CONV.* FROM ");
                sb.append("conversation_list");
                sb.append(" AS CONV INNER JOIN ");
                sb.append("conversation_setting");
                sb.append(" AS SETTING ON CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append(" = SETTING.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" WHERE ");
                if (!list.isEmpty()) {
                    sb.append("(");
                    int i = 0;
                    for (String str : list) {
                        sb.append("CONV.");
                        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
                        sb.append(" like ");
                        sb.append("'% ");
                        sb.append(str);
                        sb.append(" %'");
                        if (i != list.size() - 1) {
                            sb.append(" or ");
                        }
                        i++;
                    }
                    sb.append(")");
                    sb.append(" AND ");
                }
                sb.append("CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=");
                sb.append(0);
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
                sb.append("=");
                sb.append(0);
                if (getCommonUtil().l3()) {
                    sb.append(" AND CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb.append("=");
                    sb.append(0);
                }
                if (getFoldGroupBoxManager().g3()) {
                    sb.append(" AND CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key);
                    sb.append("=");
                    sb.append(0);
                }
                if (getOptions().enableNotDisplayConversation) {
                    sb.append(" AND " + H3(null));
                }
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key);
                sb.append(">0");
                sb.append(" ORDER BY CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key);
                sb.append(" DESC, ");
                sb.append("CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key);
                sb.append(" DESC");
                sb.append(" LIMIT ");
                sb.append(1);
                RawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
            } catch (Throwable th) {
                th = th;
                iCursor = RawQuery;
                getIMDBHelper().close(iCursor);
                throw th;
            }
        } catch (Exception e) {
            e = e;
            RawQuery = 0;
        } catch (Throwable th2) {
            th = th2;
            getIMDBHelper().close(iCursor);
            throw th;
        }
        if (RawQuery != 0) {
            try {
                boolean zMoveToNext = RawQuery.moveToNext();
                RawQuery = RawQuery;
                if (zMoveToNext) {
                    conversationB3 = B3(RawQuery);
                    RawQuery = RawQuery;
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc6", "glasunrcon3btarlab", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLastUnreadConversationByTargetLabel " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                RawQuery = RawQuery;
                getIMDBHelper().close(RawQuery);
                getReportManager().reportDBCost("IMConversationLabelDao.getLastUnreadConversationByTargetLabel(List)", jCurrentTimeMillis);
                return conversationB3;
            }
        }
        getIMDBHelper().close(RawQuery);
        getReportManager().reportDBCost("IMConversationLabelDao.getLastUnreadConversationByTargetLabel(List)", jCurrentTimeMillis);
        return conversationB3;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> getAllUnlabeledConversations2(ArrayList<HashSet<String>> arrayList, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        ArrayList<Conversation> arrayList2 = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT * FROM conversation_list WHERE ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
                sb.append(" is null or ");
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    HashSet<String> hashSet = arrayList.get(i2);
                    if (!hashSet.isEmpty()) {
                        sb.append("(");
                        Iterator<String> it = hashSet.iterator();
                        int i3 = 0;
                        while (it.hasNext()) {
                            String next = it.next();
                            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
                            sb.append(" not like ");
                            sb.append("'% ");
                            sb.append(next);
                            sb.append(" %'");
                            if (i3 != hashSet.size() - 1) {
                                sb.append(" and ");
                            }
                            i3++;
                        }
                        sb.append(")");
                    }
                    if (i2 != arrayList.size() - 1) {
                        sb.append(" or ");
                    }
                }
                if (getCommonUtil().l3()) {
                    sb.append(" AND " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0");
                }
                IMBaseConversationDao.y3(sb);
                sb.append(J3() + " LIMIT " + i + ";");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                E3(iCursorRawQuery, arrayList2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc6", "galunl2con64", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllUnlabeledConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationLabelDao.getAllUnlabeledConversations2(ArrayList,Int)", jCurrentTimeMillis);
            return arrayList2;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> getNewestConversationByLabels(List<String> list, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT CONV.* FROM ");
                sb.append("conversation_list");
                sb.append(" AS CONV INNER JOIN ");
                sb.append("conversation_setting");
                sb.append(" AS SETTING ON CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append(" = SETTING.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" WHERE ");
                sb.append("(");
                int i2 = 0;
                for (String str : list) {
                    sb.append("CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
                    sb.append(" like ");
                    sb.append("'% ");
                    sb.append(str);
                    sb.append(" %'");
                    if (i2 != list.size() - 1) {
                        sb.append(" or ");
                    }
                    i2++;
                }
                sb.append(")");
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=");
                sb.append(0);
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
                sb.append("=");
                sb.append(0);
                if (getCommonUtil().l3()) {
                    sb.append(" AND CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb.append("=");
                    sb.append(0);
                }
                if (getFoldGroupBoxManager().g3()) {
                    sb.append(" AND CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key);
                    sb.append("=");
                    sb.append(0);
                }
                if (getIMClient().getOptions().enableNotDisplayConversation) {
                    sb.append(" AND " + H3(null));
                }
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_MEMBER_COUNT.key);
                sb.append("<21");
                sb.append(" ORDER BY CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key);
                sb.append(" DESC, ");
                sb.append("CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key);
                sb.append(" DESC");
                sb.append(" LIMIT ");
                sb.append(i);
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                E3(iCursorRawQuery, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc6", "gnew1con3blab2", "java/lang/Exception", ProfileManager.VERSION);
                loge("getTargetLabeledConvs " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationLabelDao.getNewestConversationByLabels(List,Int)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final int getTargetLabeledConvsUnreadCount(List<String> list, boolean z, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = 0;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT SUM(CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key);
                sb.append(") FROM ");
                sb.append("conversation_list");
                sb.append(" AS CONV INNER JOIN ");
                sb.append("conversation_setting");
                sb.append(" AS SETTING ON CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append(" = SETTING.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" WHERE ");
                sb.append("(");
                int i3 = 0;
                for (String str : list) {
                    sb.append("CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
                    sb.append(" like ");
                    sb.append("'% ");
                    sb.append(str);
                    sb.append(" %'");
                    if (i3 != list.size() - 1) {
                        sb.append(" or ");
                    }
                    i3++;
                }
                sb.append(")");
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=");
                sb.append(0);
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
                sb.append("=");
                sb.append(0);
                if (getCommonUtil().l3()) {
                    sb.append(" AND CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb.append("=");
                    sb.append(0);
                }
                if (getFoldGroupBoxManager().g3()) {
                    sb.append(" AND CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key);
                    sb.append("=");
                    sb.append(0);
                }
                if (z) {
                    sb.append(" AND SETTING.");
                    sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
                    sb.append("=");
                    sb.append(1);
                }
                if (getIMClient().getOptions().enableNotDisplayConversation) {
                    sb.append(" AND " + H3(null));
                }
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key);
                sb.append(" > 0");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    i2 = iCursorRawQuery.getInt(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc6", "gtarlab1con38unrcou", "java/lang/Exception", ProfileManager.VERSION);
                loge("getTargetLabeledConvsUnreadCount " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationLabelDao.getTargetLabeledConvsUnreadCount(List,Boolean,Int)", jCurrentTimeMillis);
            return i2;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> batchGetUnreadConversationListSync(List<String> list, int[] iArr, int i, int i2) {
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
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc6", "batgunrcon3lisy", "java/lang/Exception", ProfileManager.VERSION);
                loge("batchGetConversationIdFromUidSync " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationLabelDao.batchGetUnreadConversationListSync(List,int[],Int,Int)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> getTargetLabeledConvs(List<String> list, boolean z, long j, long j2, int i, int i2) throws Throwable {
        ICursor iCursorRawQuery;
        IMDBProxy iMDBProxy;
        String string;
        long j3 = j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j3 <= 0) {
            j3 = Long.MAX_VALUE;
        }
        if (list != null && list.size() > 0 && j2 <= j3) {
            ArrayList<Conversation> arrayList = new ArrayList<>();
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT CONV.* FROM ");
                sb.append("conversation_list");
                sb.append(" AS CONV INNER JOIN ");
                sb.append("conversation_setting");
                sb.append(" AS SETTING ON CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append(" = SETTING.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" WHERE ");
                sb.append("(");
                int i3 = 0;
                for (String str : list) {
                    try {
                        sb.append("CONV.");
                        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
                        sb.append(" like ");
                        sb.append("'% ");
                        sb.append(str);
                        sb.append(" %'");
                        if (i3 != list.size() - 1) {
                            sb.append(" or ");
                        }
                        i3++;
                    } catch (Exception e) {
                        e = e;
                        iCursorRawQuery = null;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc6", "gtarlab1con38", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getTargetLabeledConvs " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationLabelDao.getTargetLabeledConvs(List,Boolean,Long,Long,Int,Int)", jCurrentTimeMillis);
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        iCursorRawQuery = null;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                sb.append(")");
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=");
                sb.append(0);
                sb.append(" AND CONV.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
                sb.append("=");
                sb.append(0);
                if (getCommonUtil().l3()) {
                    sb.append(" AND CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb.append("=");
                    sb.append(0);
                }
                if (getFoldGroupBoxManager().g3()) {
                    sb.append(" AND CONV.");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key);
                    sb.append("=");
                    sb.append(0);
                }
                if (z) {
                    sb.append(" AND SETTING.");
                    sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
                    sb.append("=");
                    sb.append(1);
                }
                if (getIMClient().getOptions().enableNotDisplayConversation) {
                    sb.append(" AND " + H3(null));
                }
                sb.append(" AND CONV.");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
                sb.append(dBConversationColumn.key);
                sb.append(" >= ");
                sb.append(j2);
                sb.append(" AND CONV.");
                sb.append(dBConversationColumn.key);
                sb.append(" < ");
                sb.append(j3);
                sb.append(K3("CONV"));
                if (i > 0) {
                    sb.append(" LIMIT ");
                    sb.append(i);
                }
                iMDBProxy = getIMDBProxy();
                string = sb.toString();
                iCursorRawQuery = null;
            } catch (Exception e2) {
                e = e2;
                iCursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
                iCursorRawQuery = null;
            }
            try {
                iCursorRawQuery = iMDBProxy.rawQuery(string, null);
                try {
                    try {
                        E3(iCursorRawQuery, arrayList);
                    } catch (Exception e3) {
                        e = e3;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc6", "gtarlab1con38", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getTargetLabeledConvs " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationLabelDao.getTargetLabeledConvs(List,Boolean,Long,Long,Int,Int)", jCurrentTimeMillis);
                        return arrayList;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
            } catch (Throwable th4) {
                th = th4;
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationLabelDao.getTargetLabeledConvs(List,Boolean,Long,Long,Int,Int)", jCurrentTimeMillis);
            return arrayList;
        }
        return new ArrayList();
    }
}
