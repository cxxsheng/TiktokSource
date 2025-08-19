package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import X.C20448014t1;
import X.C20448114t2;
import X.C20449114tC;
import X.C20449314tE;
import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.exp.ImSdkMaxStrangerCountPerRefreshSettings;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.ConversationUnreadCountInfo;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.QueryConversationResultBean;
import com.bytedance.im.core.report.IReportManager;
import com.bytedance.im.core.stranger.StrangerBox;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationMemberDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationSubInfoDao;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes37.dex */
public final class IMConversationDao extends AbsDaoProvider implements IIMConversationDao {
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean LJJ(boolean z) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean LJJIJIL(Conversation conversation, DbUpdateConversationParam dbUpdateConversationParam) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final boolean LJJJJJ(int i, String str) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean LJJJJLI(Conversation conversation) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final int LJJJLZIJ() {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean addOrRemoveConversationFromFoldBox(String str, int i) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final void batchUpdateConversationBizUnreadCount(Map<String, UnReadCountInfo> map) {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final void batchUpdateConversationLabel(ArrayList<Conversation> arrayList) {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void deleteConversationLastHintMsgUuid() {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final QueryConversationResultBean getGroupListByCoreExtAsync(String str, String str2, long j, int i) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationDao
    public final String[] getIndexCreator() {
        return new String[0];
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final int getLabeledConversationCount(ArrayList<HashSet<String>> arrayList) {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final Conversation getLastUnreadConversationByTargetLabel(List<String> list) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final Conversation getLatestConsultBoxConversation() {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final Conversation getLatestUserBoxConversation() {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMConversationDao.CC.$default$getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final int getTargetLabeledConvsUnreadCount(List<String> list, boolean z, int i) {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean markDeleteConversation(String str) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean markSoftDeleteConversation(Conversation conversation) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final long mayTrimStranger() {
        return -1L;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean moveOutConversationFromStrangerBox(String str, int i) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean softDeleteConversation(String str) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationDao
    public final void test() {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final void updateConversationBizUnreadCount(String str, long j) {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationLastHintMsgUuid(String str, String str2) {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationLastMsgCreateTime(Conversation conversation, Message message) {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final void updateConversationUnreadDemoteTime(String str, long j) {
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> batchGetUnreadConversationListSync() {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllFoldConversations() {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllRemainConversation() {
        return getAllRemainConversation(true);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final Map<String, UnReadCountInfo> getBizUnreadCount() {
        return new HashMap();
    }

    public final String w3() {
        String string;
        int[] iArr = {2};
        Integer num = 0;
        String str = DBConversationColumn.COLUMN_STATUS.key;
        if (num != null) {
            string = num.toString();
        } else {
            string = "?";
        }
        int i = iArr[0];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(");
        sb.append(str);
        sb.append(" & ");
        sb.append(i);
        sb.append(")=");
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final int LIZLLL() {
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery("SELECT COUNT(*) FROM conversation_list", null);
                if (iCursorRawQuery == null || !iCursorRawQuery.moveToFirst()) {
                    return 0;
                }
                return iCursorRawQuery.getInt(0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "getAllConversationCount", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao getAllConversationCount", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                getIMDBHelper().close(iCursorRawQuery);
                loge("PigeonIMConversationDao getAllConversationCount 0");
                return 0;
            }
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void deleteConversationsLastShowMsgUuid() {
        logDbFlow("deleteConversationsLastShowMsgUuid");
        try {
            getIMDBProxy().execSQL("UPDATE conversation_list SET " + DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key + " = NULL");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "delcon16lassmsuu", "java/lang/Exception", ProfileManager.VERSION);
            loge("deleteConversationsLastShowMsgUuid " + e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            getIMMonitor().monitorException2(getSdkContext(), e);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists conversation_list (");
        for (DBConversationColumn dBConversationColumn : DBConversationColumn.values()) {
            sb.append(dBConversationColumn.key);
            sb.append(" ");
            sb.append(dBConversationColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        String strRelease = StringBuilderCache.release(sb2);
        getSPUtils().setAllowPagination();
        return strRelease;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getUnReadStrangerBoxConversationList() {
        logDbFlow("getUnReadStrangerBoxConversationList");
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0 and " + DBConversationColumn.COLUMN_UNREAD_COUNT.key + " > 0", null);
                t3(iCursorRawQuery, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gunreastr6boxcon3li", "java/lang/Exception", ProfileManager.VERSION);
                loge("getUnReadConversationList " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    public final String z3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select * from conversation_list");
        sb.append(" where ");
        sb.append(DBConversationColumn.COLUMN_STRANGER.key);
        sb.append("=");
        sb.append(0);
        String strRelease = StringBuilderCache.release(sb);
        if (enableNotDisplayConversation()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(" AND ");
            sb2.append(w3());
            strRelease = StringBuilderCache.release(sb2);
        }
        if (enableFilterSortOrder()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(" AND ");
            sb3.append(DBConversationColumn.COLUMN_SORT_ORDER.key);
            sb3.append(">0");
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final List<String> getAllConversationId() throws Throwable {
        ArrayList arrayList;
        logDbFlow("PigeonIMConversationDao getAllConversationId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        arrayList = null;
        ArrayList arrayList2 = null;
        iCursor = null;
        try {
            try {
                ICursor iCursorRawQuery = getIMDBProxy().rawQuery("select " + DBConversationColumn.COLUMN_ID.key + " from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0", null);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            arrayList = new ArrayList();
                            while (iCursorRawQuery.moveToNext()) {
                                try {
                                    arrayList.add(iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBConversationColumn.COLUMN_ID.key)));
                                } catch (Exception e) {
                                    e = e;
                                    iCursor = iCursorRawQuery;
                                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "galcon3id", "java/lang/Exception", ProfileManager.VERSION);
                                    loge("PigeonIMConversationDao getAllConversationId " + e);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    getIMMonitor().monitorException2(getSdkContext(), e);
                                    getIMDBHelper().close(iCursor);
                                    return arrayList;
                                }
                            }
                            arrayList2 = arrayList;
                        } catch (Exception e2) {
                            e = e2;
                            arrayList = arrayList2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        iCursor = iCursorRawQuery;
                        getIMDBHelper().close(iCursor);
                        throw th;
                    }
                }
                getReportManager().reportDBCost("getAllConversationId", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList2;
            } catch (Exception e3) {
                e = e3;
                arrayList = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final Map<String, Integer> getAllConversationIdMap() throws Throwable {
        HashMap map;
        logDbFlow("getAllConversationIdMap");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        map = null;
        HashMap map2 = null;
        iCursor = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(" from conversation_list where ");
                sb.append(DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0");
                ICursor iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            map = new HashMap();
                        } catch (Exception e) {
                            e = e;
                            map = map2;
                        }
                        try {
                            int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                            while (iCursorRawQuery.moveToNext()) {
                                map.put(iCursorRawQuery.getString(columnIndex), 0);
                            }
                            map2 = map;
                        } catch (Exception e2) {
                            e = e2;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "galcon3idma", "java/lang/Exception", ProfileManager.VERSION);
                            loge("getAllConversationIdMap " + e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            getIMMonitor().monitorException2(getSdkContext(), e);
                            getIMDBHelper().close(iCursor);
                            return map;
                        }
                    } catch (Throwable th) {
                        th = th;
                        iCursor = iCursorRawQuery;
                        getIMDBHelper().close(iCursor);
                        throw th;
                    }
                }
                getReportManager().reportDBCost("getAllConversationIdMap", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return map2;
            } catch (Exception e3) {
                e = e3;
                map = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getLatestSingleConversation() throws Throwable {
        Conversation conversation;
        ICursor iCursor = null;
        conversationR3 = null;
        Conversation conversationR3 = null;
        iCursor = null;
        try {
            try {
                ICursor iCursorRawQuery = getIMDBProxy().rawQuery(("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0 and " + DBConversationColumn.COLUMN_CONVERSATION_TYPE.key + "=" + IMEnum.ConversationType.SINGLE_CHAT + " and " + DBConversationColumn.COLUMN_IS_IN_BOX.key + "=0") + " order by " + DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc limit 1;", null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        try {
                            conversationR3 = r3(iCursorRawQuery, true);
                        } catch (Exception e) {
                            e = e;
                            conversation = conversationR3;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "glatsincon3", "java/lang/Exception", ProfileManager.VERSION);
                            loge("getConversationLimit " + e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            getIMMonitor().monitorException2(getSdkContext(), e);
                            getIMDBHelper().close(iCursor);
                            return conversation;
                        } catch (Throwable th) {
                            th = th;
                            iCursor = iCursorRawQuery;
                            getIMDBHelper().close(iCursor);
                            throw th;
                        }
                    }
                }
                getIMDBHelper().close(iCursorRawQuery);
                return conversationR3;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            conversation = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> getUnReadConversationList() {
        logDbFlow("PigeonIMConversationDao getUnReadConversationList");
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0 and " + DBConversationColumn.COLUMN_UNREAD_COUNT.key + " > 0", null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(r3(iCursorRawQuery, true));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gunreacon3li", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao getUnReadConversationList " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a A[Catch: Exception -> 0x005d, all -> 0x005f, PHI: r12
      0x004a: PHI (r12v12 boolean) = (r12v6 boolean), (r12v7 boolean) binds: [B:7:0x002a, B:15:0x0048] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x005d, blocks: (B:8:0x002c, B:10:0x0032, B:12:0x0040, B:16:0x004a), top: B:40:0x002c }] */
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateConversationSortOrder() throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.String r0 = "PigeonIMConversationDao updateConversationSortOrder"
            r13.logDbFlow(r0)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r5 = "IMConversationDao.updateConversationSortOrder()"
            r4 = 1
            r3 = 0
            com.bytedance.im.core.internal.db.base.IIMDBProxy r2 = r13.getIMDBProxy()     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> Lad
            com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r6 = r2.startTransaction(r5)     // Catch: java.lang.Exception -> L63 java.lang.Throwable -> Lad
            com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility r2 = r13.getSPUtils()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L67
            boolean r2 = r2.isAllowPagination()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L67
            if (r2 != 0) goto L98
            java.lang.String r7 = "select * from conversation_list"
            com.bytedance.im.core.internal.db.base.IIMDBProxy r2 = r13.getIMDBProxy()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L67
            com.bytedance.im.core.db.wrapper.ICursor r3 = r2.rawQuery(r7, r3)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L67
            r12 = 1
            if (r3 == 0) goto L4a
        L2c:
            boolean r2 = r3.moveToNext()     // Catch: java.lang.Exception -> L5d java.lang.Throwable -> L5f
            if (r2 == 0) goto L48
            com.bytedance.im.core.model.Conversation r11 = r13.r3(r3, r4)     // Catch: java.lang.Exception -> L5d java.lang.Throwable -> L5f
            long r9 = r11.getSortOrder()     // Catch: java.lang.Exception -> L5d java.lang.Throwable -> L5f
            r7 = 0
            int r2 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r2 >= 0) goto L2c
            boolean r2 = r13.updateConversationSortOrder(r11)     // Catch: java.lang.Exception -> L5d java.lang.Throwable -> L5f
            if (r2 != 0) goto L2c
            r12 = 0
            goto L2c
        L48:
            if (r12 == 0) goto L51
        L4a:
            com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility r2 = r13.getSPUtils()     // Catch: java.lang.Exception -> L5d java.lang.Throwable -> L5f
            r2.setAllowPagination()     // Catch: java.lang.Exception -> L5d java.lang.Throwable -> L5f
        L51:
            com.bytedance.im.core.report.IReportManager r7 = r13.getReportManager()     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> La9
            java.lang.String r2 = "updateConversationSortOrder"
            r7.reportDBCost(r2, r0)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> La9
            goto L9a
        L5b:
            r8 = move-exception
            goto L6a
        L5d:
            r8 = move-exception
            goto L69
        L5f:
            r2 = move-exception
            r1 = r3
            r4 = 0
            goto Lab
        L63:
            r8 = move-exception
            r12 = 1
            r6 = r3
            goto L69
        L67:
            r8 = move-exception
            r12 = 1
        L69:
            r4 = 0
        L6a:
            java.lang.String r7 = "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao"
            java.lang.String r2 = "ucon3sorord"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r8, r7, r2, r1, r0)     // Catch: java.lang.Throwable -> La9
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La9
            r1.<init>()     // Catch: java.lang.Throwable -> La9
            java.lang.String r0 = "PigeonIMConversationDao updateConversationSortOrder "
            r1.append(r0)     // Catch: java.lang.Throwable -> La9
            r1.append(r8)     // Catch: java.lang.Throwable -> La9
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> La9
            r13.loge(r0)     // Catch: java.lang.Throwable -> La9
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r8)     // Catch: java.lang.Throwable -> La9
            com.bytedance.im.core.metric.IIMMonitor r1 = r13.getIMMonitor()     // Catch: java.lang.Throwable -> La9
            com.bytedance.im.core.client.mi.IIMSdkClientInternal r0 = r13.getSdkContext()     // Catch: java.lang.Throwable -> La9
            r1.monitorException2(r0, r8)     // Catch: java.lang.Throwable -> La9
            goto L9a
        L98:
            r12 = 1
            r4 = 0
        L9a:
            com.bytedance.im.core.internal.db.base.IIMDBProxy r0 = r13.getIMDBProxy()
            r0.endTransaction2(r6, r5, r4)
            com.bytedance.im.core.dependency.IIMSdkDBHelper r0 = r13.getIMDBHelper()
            r0.close(r3)
            return r12
        La9:
            r2 = move-exception
            r1 = r3
        Lab:
            r3 = r6
            goto Lb0
        Lad:
            r2 = move-exception
            r1 = r3
            r4 = 0
        Lb0:
            com.bytedance.im.core.internal.db.base.IIMDBProxy r0 = r13.getIMDBProxy()
            r0.endTransaction2(r3, r5, r4)
            com.bytedance.im.core.dependency.IIMSdkDBHelper r0 = r13.getIMDBHelper()
            r0.close(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationDao.updateConversationSortOrder():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int A3() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationDao.A3():int");
    }

    public IMConversationDao(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final List<String> LJIIJ(long j) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> LJIJJLI(Set<Long> set) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final List<Conversation> LJJJJ(long j) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(long j) {
        return v3(j, true);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversationByShortId(long j) {
        return getConversationByShortId(j, true);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBySortOrder(long j) {
        return getConversationBySortOrderByType(null, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<String> getLeakConvIdList(List<String> list) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final Map<String, Pair<Long, Integer>> getTopConversation(int i) {
        return Collections.emptyMap();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationThreadDao
    public final List<String> getUnreadThreadRootMsgUuidList(long j) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean updateConversation(Conversation conversation) {
        return updateConversation(conversation, false);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long computeUnreadCount(String str) {
        return computeUnreadCount(getConversation(str));
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final Conversation getLatestStrangerConversation(int i) {
        ArrayList arrayList = (ArrayList) getStrangerConversations(i, 1);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Conversation) arrayList.get(0);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean regulateSortOrder(Conversation conversation) {
        if (conversation == null || conversation.getSortOrder() == C(conversation)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationSortOrder(Conversation conversation) {
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            return updateConversationSortOrder(conversation.getConversationId(), C(conversation));
        }
        return false;
    }

    public final long C(Conversation conversation) {
        long jMax = Math.max(conversation.getUpdatedTime(), conversation.getDraftTime());
        if (conversation.isStickTop()) {
            jMax = (long) (Math.pow(10.0d, 13.0d) + jMax);
        }
        if (jMax <= 0) {
            logi("PigeonIMConversationDao generateConversationSortOrder, sortOrder abnormal: ", String.valueOf(jMax));
        }
        conversation.setSortOrder(jMax);
        return jMax;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean dissolveConversation(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dissolveConversation:");
            sb.append(str);
            logDbFlow(StringBuilderCache.release(sb));
            return B3(IMEnum.ConversationStatus.Dissolve.set(y3(str), 1), str);
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(String str) {
        return getConversation(str, true, false);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final StrangerBox getStrangerBox(int i) {
        Conversation latestStrangerConversation = getLatestStrangerConversation(i);
        if (latestStrangerConversation == null) {
            loge("getStrangerBox, no conversation");
            return null;
        }
        if (!isPigeon()) {
            return new StrangerBox(A3(), latestStrangerConversation, null, new ArrayList());
        }
        return new StrangerBox(A3(), latestStrangerConversation, null, getStrangerConversations(i, ImSdkMaxStrangerCountPerRefreshSettings.getValue(getSdkContext())));
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean updateConversation(List<Conversation> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PigeonIMConversationDao updateConversation by list:");
            sb.append(list.size());
            logDbFlow(StringBuilderCache.release(sb));
            Iterator<Conversation> it = list.iterator();
            while (it.hasNext()) {
                updateConversation(it.next());
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final void LJIIZILJ(Conversation conversation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationColumn.COLUMN_INBOX.key, Integer.valueOf(conversation.getInboxType()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DBConversationColumn.COLUMN_ID.key);
            sb.append("=?");
            getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{conversation.getConversationId()});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "updateConversationInboxType", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Exception when updateConversationInboxType ");
            sb2.append(Log.getStackTraceString(e));
            loge(StringBuilderCache.release(sb2));
        }
        getReportManager().reportDBCost("IMConversationBoxDao.updateConversationInboxType(Conversation)", jCurrentTimeMillis);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean deleteAllStranger(int i) throws Throwable {
        logi("PigeonIMConversationDao deleteAllStranger, inbox:" + i);
        try {
            List listX3 = x3(i, false);
            if (listX3 != null && !listX3.isEmpty()) {
                Iterator it = listX3.iterator();
                while (it.hasNext()) {
                    deleteConversation((String) it.next());
                }
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "delalstr6", "java/lang/Exception", ProfileManager.VERSION);
            loge("PigeonIMConversationDao deleteAllStranger", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return false;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean leaveConversation(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveConversation:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update conversation_list set ");
        sb2.append(DBConversationColumn.COLUMN_IS_MEMBER.key);
        sb2.append("=0  where ");
        sb2.append(DBConversationColumn.COLUMN_ID.key);
        sb2.append("=\"");
        sb2.append(str);
        sb2.append("\"");
        return iMDBProxy.execSQL(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List LJJJLIIL(IMConversationBuildParams iMConversationBuildParams) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                String str = z3() + " and " + DBConversationColumn.COLUMN_UNREAD_COUNT.key + "!=0";
                if (iMConversationBuildParams.queryConversationType != -1) {
                    str = str + " and " + DBConversationColumn.COLUMN_CONVERSATION_TYPE.key + "!=" + iMConversationBuildParams.queryConversationType;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str, null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(r3(iCursorRawQuery, iMConversationBuildParams.fullInfo));
                    }
                }
                getReportManager().reportDBCost("getAllUnreadConversation", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "con15alunrcon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllUnreadConversation " + e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final List<String> batchGetConversationIdFromUidSync(List<String> list) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (list == null || list.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append(DBConversationColumn.COLUMN_ID.key);
            sb.append(" FROM ");
            sb.append("conversation_list");
            sb.append(" WHERE (");
            for (String str : list) {
                if (str != null && !"0".equals(str)) {
                    sb.append(DBConversationColumn.COLUMN_ID.key);
                    sb.append(" LIKE '%");
                    sb.append(str);
                    sb.append("%' OR )");
                }
            }
            sb.delete(sb.length() - 5, sb.length() - 1);
            iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
            if (iCursorRawQuery != null) {
                try {
                    int columnIndex = iCursorRawQuery.getColumnIndex(DBConversationColumn.COLUMN_ID.key);
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(iCursorRawQuery.getString(columnIndex));
                    }
                    getIMDBHelper().close(iCursorRawQuery);
                    return arrayList;
                } catch (Exception e) {
                    e = e;
                    try {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "batgcon3idfuidsy", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getConversationIdFromUidSync " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        iCursor = iCursorRawQuery;
                        getIMDBHelper().close(iCursor);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            }
            getIMDBHelper().close(iCursorRawQuery);
            return null;
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean deleteConversation(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonIMConversationDao deleteConversation:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        boolean zDelete = iMDBProxy.delete("conversation_list", StringBuilderCache.release(sb2), new String[]{str});
        if (zDelete) {
            ((IMMsgDao) o3()).forceDeleteAllMsg(str);
            ((C20448014t1) k3()).delete(str);
            ((C20448114t2) h3()).delete(str, false);
            ((IMConversationMemberDao) j3()).deleteConversation(str);
            ((IMConversationSubInfoDao) l3()).deleteByParentConversationId(str);
            ((IMConversationUnreadCountDao) m3()).deleteUnreadCount(str);
            getSPUtils().setHasNormalConversationInDB(false);
        }
        getReportManager().reportDBCost("deleteConversation", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final ArrayList<Long> getAllConversaionShortId(int i) {
        boolean z;
        logDbFlow("getAllConversationShortId");
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Long> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_SHORT_ID;
                sb.append(dBConversationColumn.key);
                sb.append(" from conversation_list where ");
                sb.append(DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0");
                String str = sb.toString() + " order by " + DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key + " desc ";
                if (z) {
                    str = str + "limit " + i;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str, null);
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(Long.valueOf(iCursorRawQuery.getLong(columnIndex)));
                    }
                }
                getReportManager().reportDBCost("getAllConversationId", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "galcon65sho2id", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllConversationShortId " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllRemainConversation(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0", null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        if (getConversationListModel().getConversation(iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBConversationColumn.COLUMN_ID.key))) == null) {
                            arrayList.add(r3(iCursorRawQuery, z));
                        }
                    }
                }
                getReportManager().reportDBCost("getAllRemainConversation:" + z, jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "getAllRemainConversation", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllRemainConversation " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("PigeonIMConversationDao getAllRemainConversation, count:" + arrayList.size() + ", fullInfo:" + z);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final String getConversationIdFromUidSync(String str) {
        if (str == null || "0".equals(str)) {
            return "";
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(" FROM conversation_list WHERE ");
                sb.append(dBConversationColumn.key);
                sb.append(" LIKE '%");
                sb.append(str);
                sb.append("%'");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                    String string = "";
                    while (iCursorRawQuery.moveToNext()) {
                        string = iCursorRawQuery.getString(columnIndex);
                    }
                    return string;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3idfuidsy", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationIdFromUidSync " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return "";
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final Map<String, Long> getConversationIds(int i) {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("select ");
            DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
            sb.append(dBConversationColumn.key);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            DBConversationColumn dBConversationColumn2 = DBConversationColumn.COLUMN_SHORT_ID;
            sb.append(dBConversationColumn2.key);
            sb.append(" from conversation_list");
            String string = sb.toString();
            if (i > 0) {
                string = string + " where " + DBConversationColumn.COLUMN_CONVERSATION_TYPE.key + "=" + i;
            }
            iCursorRawQuery = getIMDBProxy().rawQuery(string, null);
            if (iCursorRawQuery != null) {
                try {
                    HashMap map = new HashMap();
                    int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                    int columnIndex2 = iCursorRawQuery.getColumnIndex(dBConversationColumn2.key);
                    while (iCursorRawQuery.moveToNext()) {
                        map.put(iCursorRawQuery.getString(columnIndex), Long.valueOf(iCursorRawQuery.getLong(columnIndex2)));
                    }
                    getIMDBHelper().close(iCursorRawQuery);
                    return map;
                } catch (Exception e) {
                    e = e;
                    try {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3ids", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getAllGroupConversationIds " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        iCursor = iCursorRawQuery;
                        getIMDBHelper().close(iCursor);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            }
            getIMDBHelper().close(iCursorRawQuery);
            return null;
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationLimit(int i) {
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0 order by " + DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc limit " + i + ";", null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(r3(iCursorRawQuery, true));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "getConversationLimit", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao getConversationLimit " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("PigeonIMConversationDao getConversationLimit, limit:" + i + ", count:" + arrayList.size());
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final long getConversationMinIndex(String str) {
        long cursorLongValue = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT ");
        DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_MIN_INDEX;
        sb.append(dBConversationColumn.key);
        sb.append(" FROM ");
        sb.append("conversation_list");
        sb.append(" WHERE ");
        sb.append(DBConversationColumn.COLUMN_ID.key);
        sb.append("=?;");
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    cursorLongValue = getCommonUtil().getCursorLongValue(iCursorRawQuery, iCursorRawQuery.getColumnIndex(dBConversationColumn.key), dBConversationColumn.key);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3minind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationMinIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("getConversationMinIndex", jCurrentTimeMillis);
            return cursorLongValue;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final long getConversationReadIndex(String str) {
        long j = -1;
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonIMConversationDao getConversationReadIndex, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_READ_INDEX;
                sb2.append(dBConversationColumn.key);
                sb2.append(" from ");
                sb2.append("conversation_list");
                sb2.append(" where ");
                sb2.append(DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBConversationColumn.key));
                }
                getReportManager().reportDBCost("getConversationReadIndex", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3reaind", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao getConversationReadIndex ", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return j;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long getConversationUnreadCount(String str) {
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
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_UNREAD_COUNT;
                sb2.append(dBConversationColumn.key);
                sb2.append(" from ");
                sb2.append("conversation_list");
                sb2.append(" where ");
                sb2.append(DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    cursorLongValue = getCommonUtil().getCursorLongValue(iCursorRawQuery, dBConversationColumn.key);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3unrcou", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationUnread ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return cursorLongValue;
        } finally {
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getFriendConversationWithParm(ConversationInitParam conversationInitParam) {
        int limit = conversationInitParam.getLimit();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                String str = ("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0") + " order by " + DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc";
                if (limit > 0) {
                    str = str + " limit " + limit;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str, null);
                if (getOptimizeConvListPullConfig().batchQueryEnableAndQueryLimit == 0) {
                    if (iCursorRawQuery != null) {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(r3(iCursorRawQuery, true));
                        }
                    }
                } else {
                    s3(iCursorRawQuery, arrayList);
                }
                getReportManager().reportDBCost("getAllConversation", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "getAllConversation", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao getAllConversation " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("PigeonIMConversationDao getAllConversation, count:" + arrayList.size());
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean hasLocalConversation(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from conversation_list where ");
                sb.append(DBConversationColumn.COLUMN_ID.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    if (iCursorRawQuery.getCount() > 0) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "haloccon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("hasLocalConversation ", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cid:");
            sb2.append(str);
            sb2.append(", result:");
            sb2.append(z);
            logDbFlow(StringBuilderCache.release(sb2));
            return z;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean insertConversation(Conversation conversation) throws Throwable {
        boolean z = false;
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PigeonIMConversationDao insertConversation:");
            sb.append(conversation.getConversationId());
            logDbFlow(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            ContentValues contentValuesU3 = u3(conversation);
            if (conversation.getCoreInfo() != null) {
                ((C20448114t2) h3()).insertOrUpdate(conversation.getCoreInfo());
            }
            if (conversation.getSettingInfo() != null) {
                ((C20448014t1) k3()).insertOrUpdate(conversation.getSettingInfo());
            }
            if (conversation.getSubInfo() != null) {
                ((IMConversationSubInfoDao) l3()).insertOrUpdate(conversation.getSubInfo());
            }
            if (conversation.getConvUnreadCountInfo() != null) {
                ((IMConversationUnreadCountDao) m3()).LJJJJIZL(conversation);
            }
            if (getIMDBProxy().insert("conversation_list", null, contentValuesU3) >= 0) {
                z = true;
            }
            getReportManager().reportDBCost("insertConversation", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean insertOrUpdateConversation(Conversation conversation) throws Throwable {
        boolean z = false;
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertConversation:");
            sb.append(conversation.getConversationId());
            logDbFlow(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            ContentValues contentValuesU3 = u3(conversation);
            if (conversation.getCoreInfo() != null) {
                ((C20448114t2) h3()).insertOrUpdate(conversation.getCoreInfo());
            }
            if (conversation.getSettingInfo() != null) {
                ((C20448014t1) k3()).insertOrUpdate(conversation.getSettingInfo());
            }
            if (conversation.getSubInfo() != null) {
                ((IMConversationSubInfoDao) l3()).insertOrUpdate(conversation.getSubInfo());
            }
            if (getIMDBProxy().replaceWithCheckUid("conversation_list", null, contentValuesU3, conversation.getLegalUid()) >= 0) {
                z = true;
            }
            getReportManager().reportDBCost("insertConversation", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final void markStrangerRead(int i) throws Throwable {
        logi("PigeonIMConversationDao markStrangerRead, inbox:" + i);
        try {
            List<String> listX3 = x3(i, true);
            ((C20449114tC) n3()).deleteAll(listX3);
            ((IMMsgDao) o3()).markLocalMsgRead(listX3);
            getIMDBProxy().execSQL("update conversation_list set " + DBConversationColumn.COLUMN_UNREAD_COUNT.key + "=0, " + DBConversationColumn.COLUMN_READ_INDEX.key + "=" + DBConversationColumn.COLUMN_LAST_MSG_INDEX.key + " where " + DBConversationColumn.COLUMN_STRANGER.key + "=1 and " + DBConversationColumn.COLUMN_INBOX.key + "=" + i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "marstr6rea", "java/lang/Exception", ProfileManager.VERSION);
            loge("PigeonIMConversationDao markStrangerRead", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean removeAllTargetLocalExt(List<String> list) {
        boolean z = false;
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(", ");
                DBConversationColumn dBConversationColumn2 = DBConversationColumn.COLUMN_LOCAL_INFO;
                sb.append(dBConversationColumn2.key);
                sb.append(" from ");
                sb.append("conversation_list");
                sb.append(" where ");
                sb.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                sb.append("=");
                sb.append(IMEnum.ConversationType.GROUP_CHAT);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), null);
                boolean z2 = true;
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                    int columnIndex2 = iCursorRawQuery.getColumnIndex(dBConversationColumn2.key);
                    while (iCursorRawQuery.moveToNext()) {
                        String string = iCursorRawQuery.getString(columnIndex);
                        Map<String, String> mapConvertMap = GsonUtil.convertMap(iCursorRawQuery.getString(columnIndex2));
                        if (mapConvertMap != null) {
                            Iterator<String> it = list.iterator();
                            while (it.hasNext()) {
                                mapConvertMap.remove(it.next());
                            }
                        }
                        if (!updateLocalExt(string, new HashMap(mapConvertMap))) {
                            z2 = false;
                        }
                    }
                }
                z = z2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "remaltarlocext1", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao updateAllLocalExt ", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return z;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationNoMore(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonIMConversationDao setConversationNoMore, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ContentValues contentValues = new ContentValues();
            DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_HAS_MORE;
            contentValues.put(dBConversationColumn.key, (Integer) 0);
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBConversationColumn.COLUMN_ID.key);
            sb2.append("=? and ");
            sb2.append(dBConversationColumn.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str, ProfileManager.VERSION}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("setConversationNoMore", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "setConversationNoMore", "java/lang/Exception", ProfileManager.VERSION);
            loge("PigeonIMConversationDao setConversationNoMore ", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return z;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final boolean transferStrangerConversation(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonIMConversationDao transferStrangerConversation:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationColumn.COLUMN_STRANGER.key, (Integer) 0);
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PigeonIMConversationDao transferStrangerConversation, result:");
            sb3.append(z);
            logi(StringBuilderCache.release(sb3));
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "tra3str6con3", "java/lang/Exception", ProfileManager.VERSION);
            loge("PigeonIMConversationDao transferStrangerConversation ", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return z;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationLocalExt(Conversation conversation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonIMConversationDao updateConversationLocalExt:");
        sb.append(conversation.getConversationId());
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationColumn.COLUMN_LOCAL_INFO.key, convertMap2(conversation.getLocalExt()));
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversation.getConversationId()}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("updateConversationLocalExt", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "ucon3locext1", "java/lang/Exception", ProfileManager.VERSION);
            loge("PigeonIMConversationDao updateConversationLocalExt ", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return z;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final boolean updateConversationMinIndexAndLocalExt(Conversation conversation) {
        boolean z = false;
        if (conversation == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(conversation.getConversationId());
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX.key, Long.valueOf(conversation.getMinIndex()));
            contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX_V2.key, Long.valueOf(conversation.getMinIndexV2()));
            contentValues.put(DBConversationColumn.COLUMN_LOCAL_INFO.key, convertMap2(conversation.getLocalExt()));
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversation.getConversationId()}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("updateConversationMinIndexAndLocalExt", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "ucon3minindandlocext1", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateConversationMinIndexAndLocalExt", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return z;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final boolean updateConversationRead(Conversation conversation) {
        boolean z = false;
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            String conversationId = conversation.getConversationId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PigeonIMConversationDao updateConversationRead, cid:");
            sb.append(conversationId);
            logDbFlow(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBConversationColumn.COLUMN_UNREAD_COUNT.key, Long.valueOf(conversation.getUnreadCount()));
                contentValues.put(DBConversationColumn.COLUMN_READ_INDEX.key, Long.valueOf(conversation.getReadIndex()));
                contentValues.put(DBConversationColumn.COLUMN_READ_INDEX_V2.key, Long.valueOf(conversation.getReadIndexV2()));
                contentValues.put(DBConversationColumn.COLUMN_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getReadBadgeCount()));
                Map<String, String> localExt = conversation.getLocalExt();
                if (conversation.getReadBadgeCount() > 0 && !TextUtils.equals(localExt.get("s:read_badge_count_update"), ProfileManager.VERSION)) {
                    localExt.put("s:read_badge_count_update", ProfileManager.VERSION);
                    contentValues.put(DBConversationColumn.COLUMN_LOCAL_INFO.key, convertMap2(localExt));
                    logi("PigeonIMConversationDao updateConversationRead, read badge count updated");
                }
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId}) > 0) {
                    z = true;
                }
                getReportManager().reportDBCost("updateConversationRead", jCurrentTimeMillis);
                return z;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "ucon3rea", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao updateConversationRead ", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final boolean updateLastMsgToConversation(Message message) {
        boolean z = false;
        if (message != null && !TextUtils.isEmpty(message.getConversationId())) {
            String conversationId = message.getConversationId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLastMsgToConversation:");
            sb.append(conversationId);
            logDbFlow(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_INDEX.key, Long.valueOf(message.getIndex()));
                contentValues.put(DBConversationColumn.COLUMN_UPDATE_TIME.key, Long.valueOf(message.getCreatedAt()));
                contentValues.put(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, message.getUuid());
                contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key, Long.valueOf(message.getOrderIndex()));
                contentValues.put(DBConversationColumn.COLUMN_STATUS.key, Integer.valueOf(IMEnum.ConversationStatus.Display.set(y3(conversationId), 0)));
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId}) > 0) {
                    z = true;
                }
                getReportManager().reportDBCost("updateLastMsgToConversation", jCurrentTimeMillis);
                return z;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "ulasmstcon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateLastMsgToConversation ", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
        }
        return z;
    }

    public final int y3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT ");
        DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_STATUS;
        sb.append(dBConversationColumn.key);
        sb.append(" FROM ");
        sb.append("conversation_list");
        sb.append(" WHERE ");
        sb.append(DBConversationColumn.COLUMN_ID.key);
        sb.append("=?;");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getConversationStatus:");
        sb2.append(str);
        logDbFlow(StringBuilderCache.release(sb2));
        int i = 0;
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    i = iCursorRawQuery.getInt(iCursorRawQuery.getColumnIndex(dBConversationColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3sta", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationStatus", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return i;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long computeUnreadCount(Conversation conversation) {
        if (conversation == null) {
            loge("PigeonIMConversationDao computeUnreadCount conversation invalid");
            return 0L;
        }
        String conversationId = conversation.getConversationId();
        long readIndex = conversation.getReadIndex();
        long maxIndexV2 = conversation.getMaxIndexV2();
        int readBadgeCount = conversation.getReadBadgeCount();
        int badgeCount = conversation.getBadgeCount();
        if (TextUtils.isEmpty(conversationId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PigeonIMConversationDao computeUnreadCount cid invalid:");
            sb.append(conversationId);
            loge(StringBuilderCache.release(sb));
            return 0L;
        }
        if (!getSPUtils().isEverUseRecentLink() && !useNewUnreadCount()) {
            long jComputeUnreadMsgCount = ((IMMsgDao) o3()).computeUnreadMsgCount(conversationId, readIndex);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PigeonIMConversationDao computeUnreadCount cid: +");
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
        logi("PigeonIMConversationDao ", StringBuilderCache.release(sb3));
        if (readBadgeCount > 0 && badgeCount >= readBadgeCount) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("PigeonIMConversationDao computeUnreadCount use badge, count:");
            int i = badgeCount - readBadgeCount;
            sb4.append(i);
            logi(StringBuilderCache.release(sb4));
            return i;
        }
        long j = getRecentLinkConfig().baseIndexV2;
        long jComputeUnreadMsgCount2 = ((IMMsgDao) o3()).computeUnreadMsgCount(conversationId, readIndex, getRecentLinkConfig().baseIndexV2);
        if (j > 0 && maxIndexV2 >= j) {
            if (readBadgeCount < 0) {
                readBadgeCount = 0;
            }
            if (badgeCount < readBadgeCount) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("PigeonIMConversationDao computeUnreadCount badge count invalid, readBadgeCount:");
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
            sb6.append("PigeonIMConversationDao computeUnreadCount use mix, continuous:");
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
        sb7.append("PigeonIMConversationDao computeUnreadCount use old continue, maxIndexV2:");
        sb7.append(maxIndexV2);
        sb7.append(", baseIndexV2:");
        sb7.append(j);
        sb7.append(", count:");
        sb7.append(jComputeUnreadMsgCount2);
        logi(StringBuilderCache.release(sb7));
        return jComputeUnreadMsgCount2;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean delete(List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append('\"');
            sb.append(str);
            sb.append("\",");
        }
        String string = sb.toString();
        String strSubstring = string.substring(0, string.length() - 1);
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("delete from conversation_list where ");
        sb2.append(DBConversationColumn.COLUMN_ID.key);
        sb2.append(" in (");
        sb2.append(strSubstring);
        sb2.append(")");
        iMDBProxy.execSQL(StringBuilderCache.release(sb2));
        IIMDBProxy iMDBProxy2 = getIMDBProxy();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("delete from conversation_setting where ");
        sb3.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
        sb3.append(" in (");
        sb3.append(strSubstring);
        sb3.append(")");
        iMDBProxy2.execSQL(StringBuilderCache.release(sb3));
        IIMDBProxy iMDBProxy3 = getIMDBProxy();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("delete from conversation_core where ");
        sb4.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
        sb4.append(" in (");
        sb4.append(strSubstring);
        sb4.append(")");
        iMDBProxy3.execSQL(StringBuilderCache.release(sb4));
        IIMDBProxy iMDBProxy4 = getIMDBProxy();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("delete from participant where ");
        sb5.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        sb5.append(" in (");
        sb5.append(strSubstring);
        sb5.append(")");
        iMDBProxy4.execSQL(StringBuilderCache.release(sb5));
        IIMDBProxy iMDBProxy5 = getIMDBProxy();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("delete from conversation_sub_info where ");
        sb6.append(IMConversationSubInfoDao.DBSubConversationColumn.COLUMN_PARENT_CONVERSATION_ID.key);
        sb6.append(" in (");
        sb6.append(strSubstring);
        sb6.append(")");
        iMDBProxy5.execSQL(StringBuilderCache.release(sb6));
        IIMDBProxy iMDBProxy6 = getIMDBProxy();
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("delete from msg where ");
        sb7.append(IMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb7.append(" in (");
        sb7.append(strSubstring);
        sb7.append(")");
        iMDBProxy6.execSQL(StringBuilderCache.release(sb7));
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllConversationBySortOrder(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from conversation_list where ");
                sb.append(DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=");
                sb.append(0);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" and ");
                sb2.append(DBConversationColumn.COLUMN_SORT_ORDER);
                sb2.append(" = ");
                sb2.append(j);
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append(" order by ");
                sb3.append(DBConversationColumn.COLUMN_UPDATE_TIME.key);
                sb3.append(" desc");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb3), null);
                if (getOptimizeConvListPullConfig().batchQueryEnableAndQueryLimit == 0) {
                    if (iCursorRawQuery != null) {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(r3(iCursorRawQuery, true));
                        }
                    }
                } else {
                    s3(iCursorRawQuery, arrayList);
                }
                getReportManager().reportDBCost("getAllConversationBySortOrder", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "getAllConversationBySortOrder", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("PigeonIMConversationDao getAllConversationBySortOrder ");
                sb4.append(e);
                loge(StringBuilderCache.release(sb4));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("PigeonIMConversationDao getAllConversationBySortOrder, count:");
            sb5.append(arrayList.size());
            logDbFlow(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("getAllConversationBySortOrder sortOrder ");
            sb6.append(j);
            sb6.append("  size=");
            sb6.append(arrayList.size());
            logi("PigeonIMConversationDao ", StringBuilderCache.release(sb6));
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final long getTotalUnreadCount(int i) {
        ICursor iCursorRawQuery = null;
        if (getConversationListModel().getUnreadCountCalculator() != null) {
            long totalUnreadCount = getConversationListModel().getTotalUnreadCount(null);
            logDbFlow("PigeonIMConversationDao getTotalUnreadCount, calculate by inject calculator, count:" + totalUnreadCount + ", inbox:" + i);
            return totalUnreadCount;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = -1;
        try {
            try {
                StringBuilder sb = new StringBuilder("select sum(");
                sb.append(DBConversationColumn.COLUMN_UNREAD_COUNT.key);
                sb.append(") as total_unread_count from conversation_list");
                sb.append(" left join conversation_setting on conversation_list.");
                sb.append(DBConversationColumn.COLUMN_ID.key);
                sb.append("=conversation_setting.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" where conversation_setting.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
                sb.append("=0");
                if (i != -1) {
                    sb.append(" and conversation_list.");
                    sb.append(DBConversationColumn.COLUMN_INBOX.key);
                    sb.append("=");
                    sb.append(i);
                }
                sb.append(" and conversation_list.");
                sb.append(DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    j = iCursorRawQuery.getInt(iCursorRawQuery.getColumnIndex("total_unread_count"));
                }
                getReportManager().reportDBCost("getTotalUnreadCount", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gtotunrcou", "java/lang/Exception", ProfileManager.VERSION);
                loge("getTotalUnreadCount " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("IMConversationDao getTotalUnreadCount, count:" + j + ", inbox:" + i);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    public final ContentValues u3(Conversation conversation) {
        long shortId;
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationColumn.COLUMN_ID.key, getCommonUtil().getSafeString(conversation.getConversationId()));
        contentValues.put(DBConversationColumn.COLUMN_SHORT_ID.key, Long.valueOf(conversation.getConversationShortId()));
        contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_INDEX.key, Long.valueOf(conversation.getLastMessageIndex()));
        contentValues.put(DBConversationColumn.COLUMN_UPDATE_TIME.key, Long.valueOf(conversation.getUpdatedTime()));
        contentValues.put(DBConversationColumn.COLUMN_UNREAD_COUNT.key, Long.valueOf(conversation.getUnreadCount()));
        contentValues.put(DBConversationColumn.COLUMN_COLUMN_TICKET.key, getCommonUtil().getSafeString(conversation.getTicket()));
        contentValues.put(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key, Integer.valueOf(conversation.getConversationType()));
        contentValues.put(DBConversationColumn.COLUMN_DRAFT_TIME.key, Long.valueOf(conversation.getDraftTime()));
        contentValues.put(DBConversationColumn.COLUMN_DRAFT_CONTENT.key, getCommonUtil().getSafeString(conversation.getDraftContent()));
        contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX.key, Long.valueOf(conversation.getMinIndex()));
        contentValues.put(DBConversationColumn.COLUMN_LOCAL_INFO.key, getCommonUtil().getSafeString(conversation.getLocalExtStr()));
        contentValues.put(DBConversationColumn.COLUMN_READ_INDEX.key, Long.valueOf(conversation.getReadIndex()));
        contentValues.put(DBConversationColumn.COLUMN_INBOX.key, Integer.valueOf(conversation.getInboxType()));
        contentValues.put(DBConversationColumn.COLUMN_IS_MEMBER.key, Integer.valueOf(conversation.isMember() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_HAS_MORE.key, Integer.valueOf(conversation.hasMore() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_MEMBER_COUNT.key, Integer.valueOf(conversation.getMemberCount()));
        contentValues.put(DBConversationColumn.COLUMN_STATUS.key, Integer.valueOf(conversation.getStatus()));
        contentValues.put(DBConversationColumn.COLUMN_PARTICIPANT.key, getCommonUtil().getSafeString(conversation.getMemberStr()));
        contentValues.put(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, getCommonUtil().getSafeString(conversation.getLastShowMessageUuid()));
        contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key, Long.valueOf(conversation.getLastMessageOrderIndex()));
        contentValues.put(DBConversationColumn.COLUMN_STRANGER.key, Integer.valueOf(conversation.isStranger() ? 1 : 0));
        contentValues.put(DBConversationColumn.COLUMN_SORT_ORDER.key, Long.valueOf(C(conversation)));
        contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX_V2.key, Long.valueOf(conversation.getMinIndexV2()));
        contentValues.put(DBConversationColumn.COLUMN_MAX_INDEX_V2.key, Long.valueOf(conversation.getMaxIndexV2()));
        contentValues.put(DBConversationColumn.COLUMN_READ_INDEX_V2.key, Long.valueOf(conversation.getReadIndexV2()));
        contentValues.put(DBConversationColumn.COLUMN_BADGE_COUNT.key, Integer.valueOf(conversation.getBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getReadBadgeCount()));
        contentValues.put(DBConversationColumn.COLUMN_IS_IN_BOX.key, (Integer) 0);
        String str = DBConversationColumn.COLUMN_SUB_CONVERSATION_SHORT_ID.key;
        if (conversation.getSubInfo() == null) {
            shortId = 0;
        } else {
            shortId = conversation.getSubInfo().getShortId();
        }
        contentValues.put(str, Long.valueOf(shortId));
        contentValues.put(DBConversationColumn.COLUMN_SERVER_MAX_INDEX_V2.key, Long.valueOf(conversation.getMaxIndexV2FromServer()));
        return contentValues;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> getAllUnlabeledConversations2(ArrayList<HashSet<String>> arrayList, int i) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getConsultBoxConversation(int i, long j) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> getNewestConversationByLabels(List<String> list, int i) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2) {
        return getStrangerConversations(i, i2, -1L);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getUserBoxConversation(int i, long j) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(String str, boolean z) {
        return getConversation(str, z, false);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationOrderTimestamp(String str, long j) {
        if (!TextUtils.isEmpty(str) && j > 0) {
            ((C20449314tE) i3()).insertOrUpdateKV(str, "order_timestamp", String.valueOf(j));
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationDisplayed(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setConversationDisplayed:");
            sb.append(str);
            logDbFlow(StringBuilderCache.release(sb));
            return B3(IMEnum.ConversationStatus.Display.set(y3(str), i), str);
        }
        return false;
    }

    public final boolean B3(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setConversationStatus:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationColumn.COLUMN_STATUS.key, Integer.valueOf(i));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        if (getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{String.valueOf(str)}) <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationTime(String str, long j) {
        if (!TextUtils.isEmpty(str) && j > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(str);
            sb.append(", updateTime:");
            sb.append(j);
            logDbFlow(StringBuilderCache.release(sb));
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update conversation_list set ");
            sb2.append(DBConversationColumn.COLUMN_UPDATE_TIME.key);
            sb2.append("=");
            sb2.append(j);
            sb2.append(" where ");
            sb2.append(DBConversationColumn.COLUMN_ID.key);
            sb2.append("=\"");
            sb2.append(str);
            sb2.append("\"");
            return iMDBProxy.execSQL(StringBuilderCache.release(sb2));
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final void updateConversationLastShowMsgUuid(Conversation conversation, Message message) {
        if (conversation == null) {
            return;
        }
        String conversationId = conversation.getConversationId();
        if (!TextUtils.isEmpty(conversationId) && message != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(conversationId);
            logDbFlow(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, message.getUuid());
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId});
                getReportManager().reportDBCost("updateConversationLastShowMsgUuid", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "ucon3lassmsuu", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateConversationLastShowMsgUuid ", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationSortOrder(String str, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setConversationSortOrder cid:");
        sb.append(str);
        sb.append("sortOrder:");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update conversation_list set ");
        sb2.append(DBConversationColumn.COLUMN_SORT_ORDER.key);
        sb2.append("=");
        sb2.append(j);
        sb2.append(" where ");
        sb2.append(DBConversationColumn.COLUMN_ID.key);
        sb2.append("=\"");
        sb2.append(str);
        sb2.append("\"");
        return iMDBProxy.execSQL(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationTicket(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationColumn.COLUMN_COLUMN_TICKET.key, str2);
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) == -1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateLocalExt(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonIMConversationDao updateLocalExt, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBConversationColumn.COLUMN_LOCAL_INFO.key, convertMap2(map));
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversationByShortId(long j, boolean z) throws Throwable {
        Conversation conversation;
        ICursor iCursor = null;
        conversationR3 = null;
        conversationR3 = null;
        Conversation conversationR3 = null;
        iCursor = null;
        if (j <= 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonIMConversationDao getConversation, conShortid:");
        sb.append(j);
        sb.append(", fullInfo:");
        sb.append(z);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select * from conversation_list where ");
                sb2.append(DBConversationColumn.COLUMN_SHORT_ID.key);
                sb2.append("=?");
                ICursor iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), new String[]{String.valueOf(j)});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            conversationR3 = r3(iCursorRawQuery, z);
                        }
                    } catch (Exception e) {
                        e = e;
                        conversation = conversationR3;
                        iCursor = iCursorRawQuery;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "getConversationByShortId", "java/lang/Exception", ProfileManager.VERSION);
                        loge("PigeonIMConversationDao getConversation ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBHelper().close(iCursor);
                        return conversation;
                    } catch (Throwable th) {
                        th = th;
                        iCursor = iCursorRawQuery;
                        getIMDBHelper().close(iCursor);
                        throw th;
                    }
                }
                IReportManager reportManager = getReportManager();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getConversation:");
                sb3.append(z);
                reportManager.reportDBCost(StringBuilderCache.release(sb3), jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return conversationR3;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            conversation = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationRange(int i, int i2) {
        ICursor iCursorRawQuery = null;
        if (isPaginationLoad() && isPagination()) {
            logDbFlow("PigeonIMConversationDao getConversationRange:[" + i + Constants.ACCEPT_TIME_SEPARATOR_SP + (i + i2) + ")");
            ArrayList arrayList = new ArrayList();
            try {
                try {
                    iCursorRawQuery = getIMDBProxy().rawQuery(("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0") + " order by " + DBConversationColumn.COLUMN_SORT_ORDER.key + " desc," + DBConversationColumn.COLUMN_SHORT_ID.key + " desc limit " + i + Constants.ACCEPT_TIME_SEPARATOR_SP + i2 + ";", null);
                    if (iCursorRawQuery != null) {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(r3(iCursorRawQuery, true));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3ran", "java/lang/Exception", ProfileManager.VERSION);
                    loge("PigeonIMConversationDao getConversationRange " + e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
                return arrayList;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        logDbFlow("PigeonIMConversationDao getConversationRange failed");
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerBoxNormalConversations(int i, long j) {
        logi("getStrangerBoxConversations, limit:" + i + ", timeStamp:" + j);
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_list where ");
                sb.append(DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0 and ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_UPDATE_TIME;
                sb.append(dBConversationColumn.key);
                sb.append(">=");
                sb.append(j);
                String str = sb.toString() + " order by " + dBConversationColumn.key + " desc";
                if (i > 0) {
                    str = str + " limit " + i;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str, null);
                if (iCursorRawQuery != null) {
                    t3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gstr6boxnorcon16", "java/lang/Exception", ProfileManager.VERSION);
                loge("getStrangerConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> getUnreadConversations(long j, int i) {
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0");
                if (enableNotDisplayConversation()) {
                    sb.append(" AND " + w3());
                }
                sb.append(" and " + DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0");
                StringBuilder sb2 = new StringBuilder(" and ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_SORT_ORDER;
                sb2.append(dBConversationColumn.key);
                sb2.append(" < ");
                sb2.append(j);
                sb.append(sb2.toString());
                sb.append(" order by " + dBConversationColumn.key + " desc," + DBConversationColumn.COLUMN_SHORT_ID.key + " desc limit " + i + ";");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    t3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gunrcon16", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationBelowSortOrder " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationHasMore(String str, boolean z) {
        int i;
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setConversationNoMore, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ContentValues contentValues = new ContentValues();
            String str2 = DBConversationColumn.COLUMN_HAS_MORE.key;
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            contentValues.put(str2, Integer.valueOf(i));
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            if (getIMDBProxy().update("conversation_list", contentValues, DBConversationColumn.COLUMN_ID.key + "=?", (String[]) arrayList.toArray(new String[0])) > 0) {
                z2 = true;
            }
            getReportManager().reportDBCost("setConversationNoMore", jCurrentTimeMillis);
            return z2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "secon3hamor", "java/lang/Exception", ProfileManager.VERSION);
            loge("setConversationNoMore ", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return z2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean updateConversation(Conversation conversation, boolean z) throws Throwable {
        boolean z2 = false;
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PigeonIMConversationDao updateConversation:");
            sb.append(conversation.getConversationId());
            logDbFlow(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                ContentValues contentValuesU3 = u3(conversation);
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
                contentValuesU3.remove(dBConversationColumn.key);
                if (TextUtils.isEmpty(conversation.getTicket())) {
                    contentValuesU3.remove(DBConversationColumn.COLUMN_COLUMN_TICKET.key);
                }
                if (conversation.getConversationShortId() <= 0) {
                    contentValuesU3.remove(DBConversationColumn.COLUMN_SHORT_ID.key);
                }
                if (!z) {
                    contentValuesU3.remove(DBConversationColumn.COLUMN_STRANGER.key);
                }
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(dBConversationColumn.key);
                sb2.append("=?");
                if (iMDBProxy.update("conversation_list", contentValuesU3, StringBuilderCache.release(sb2), new String[]{conversation.getConversationId()}) > 0) {
                    z2 = true;
                }
                if (conversation.getCoreInfo() != null) {
                    ((C20448114t2) h3()).insertOrUpdate(conversation.getCoreInfo());
                }
                if (conversation.getSettingInfo() != null) {
                    ((C20448014t1) k3()).insertOrUpdate(conversation.getSettingInfo());
                }
                if (conversation.getSubInfo() != null) {
                    ((IMConversationSubInfoDao) l3()).insertOrUpdate(conversation.getSubInfo());
                }
                if (conversation.getConvUnreadCountInfo() != null) {
                    ((IMConversationUnreadCountDao) m3()).LJJJJIZL(conversation);
                }
                getReportManager().reportDBCost("updateConversation", jCurrentTimeMillis);
                return z2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "ucon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao updateConversation ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
        }
        return z2;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateSubConversationShortId(String str, long j) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonIMConversationDao updateSubConversationShortId, cid:");
        sb.append(str);
        sb.append(" subConShortId: ");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationColumn.COLUMN_SUB_CONVERSATION_SHORT_ID.key, Long.valueOf(j));
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("updateSubConversationShortId", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "updateSubConversationShortId", "java/lang/Exception", ProfileManager.VERSION);
            loge("PigeonIMConversationDao updateSubConversationShortId ", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return z;
        }
    }

    public final Conversation v3(long j, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        Conversation conversation;
        ICursor iCursor = null;
        conversationR3 = null;
        conversationR3 = null;
        Conversation conversationR3 = null;
        iCursor = null;
        if (j < 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("short id:");
        sb.append(j);
        sb.append(", fullInfo:");
        sb.append(z);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select * from conversation_list where ");
                sb2.append(DBConversationColumn.COLUMN_SHORT_ID.key);
                sb2.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{String.valueOf(j)});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                            iMConversationBuildParams.LIZIZ(z);
                            conversationR3 = r3(iCursorRawQuery, iMConversationBuildParams.fullInfo);
                        }
                    } catch (Exception e) {
                        e = e;
                        conversation = conversationR3;
                        iCursor = iCursorRawQuery;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getConversation ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBHelper().close(iCursor);
                        return conversation;
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                IReportManager reportManager = getReportManager();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getConversation:");
                sb3.append(z);
                reportManager.reportDBCost(StringBuilderCache.release(sb3), jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return conversationR3;
            } catch (Exception e2) {
                e = e2;
                conversation = null;
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = iCursor;
        }
    }

    public final List x3(int i, boolean z) throws Throwable {
        ArrayList arrayList;
        ICursor iCursorRawQuery;
        logi("PigeonIMConversationDao getConversationIds, inbox:" + i + ", stranger:true");
        ICursor iCursor = null;
        ArrayList arrayList2 = null;
        try {
            try {
                String str = "select " + DBConversationColumn.COLUMN_ID.key + " from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=1 and " + DBConversationColumn.COLUMN_INBOX.key + "=" + i;
                if (z) {
                    str = str + " and " + DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str, null);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            arrayList = new ArrayList();
                            while (iCursorRawQuery.moveToNext()) {
                                try {
                                    arrayList.add(iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBConversationColumn.COLUMN_ID.key)));
                                } catch (Exception e) {
                                    e = e;
                                    iCursor = iCursorRawQuery;
                                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3ids", "java/lang/Exception", ProfileManager.VERSION);
                                    loge("PigeonIMConversationDao getConversationIds " + e);
                                    getIMMonitor().monitorException2(getSdkContext(), e);
                                    getIMDBHelper().close(iCursor);
                                    return arrayList;
                                }
                            }
                            arrayList2 = arrayList;
                        } catch (Throwable th) {
                            th = th;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        arrayList = null;
                    }
                }
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList2;
            } catch (Throwable th2) {
                th = th2;
                iCursorRawQuery = null;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllConversationByInboxType(int i, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                String str = ("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0") + " and " + DBConversationColumn.COLUMN_INBOX.key + " = " + i;
                if (z) {
                    str = str + " order by " + DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str, null);
                if (getOptimizeConvListPullConfig().batchQueryEnableAndQueryLimit == 0) {
                    if (iCursorRawQuery != null) {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(r3(iCursorRawQuery, true));
                        }
                    }
                } else {
                    s3(iCursorRawQuery, arrayList);
                }
                getReportManager().reportDBCost("getAllConversationWithInboxTypes", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "getAllConversationByInboxType", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao getAllConversationWithInboxTypes " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("PigeonIMConversationDao getAllConversationWithInboxTypes, count:" + arrayList.size());
            logi("PigeonIMConversationDao ", "getAllConversationWithInboxTypes inboxType " + i + "  size=" + arrayList.size());
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIntegrityDao
    public final List<String> getAllConversationId(boolean z, int i) throws Throwable {
        ArrayList arrayList;
        int i2;
        logi("getAllConversationIds, stranger:" + z);
        ICursor iCursor = null;
        ArrayList arrayList2 = null;
        iCursor = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(" from conversation_list where ");
                sb.append(DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=");
                if (z) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                sb.append(i2);
                ICursor iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            arrayList = new ArrayList();
                            try {
                                int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                                while (iCursorRawQuery.moveToNext()) {
                                    arrayList.add(iCursorRawQuery.getString(columnIndex));
                                }
                                arrayList2 = arrayList;
                            } catch (Exception e) {
                                e = e;
                                iCursor = iCursorRawQuery;
                                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "galcon3id", "java/lang/Exception", ProfileManager.VERSION);
                                loge("getAllConversationIds " + e);
                                getIMMonitor().monitorException2(getSdkContext(), e);
                                getIMDBHelper().close(iCursor);
                                return arrayList;
                            }
                        } catch (Throwable th) {
                            th = th;
                            iCursor = iCursorRawQuery;
                            getIMDBHelper().close(iCursor);
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        arrayList = null;
                    }
                }
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList2;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBySortOrderByType(int[] iArr, long j) {
        ICursor iCursorRawQuery = null;
        if (isPaginationLoad() && isPagination()) {
            logDbFlow("sortOrder:" + j);
            ArrayList arrayList = new ArrayList();
            try {
                try {
                    String str = "select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0";
                    if (enableNotDisplayConversation()) {
                        str = str + " AND " + w3();
                    }
                    if (iArr != null && iArr.length > 0) {
                        str = str + " and " + DBConversationColumn.COLUMN_CONVERSATION_TYPE.key + " IN (";
                        for (int i = 0; i < iArr.length; i++) {
                            if (i == iArr.length - 1) {
                                str = str + iArr[i] + ")";
                            } else {
                                str = str + iArr[i] + Constants.ACCEPT_TIME_SEPARATOR_SP;
                            }
                        }
                    }
                    iCursorRawQuery = getIMDBProxy().rawQuery(str + " and " + DBConversationColumn.COLUMN_SORT_ORDER.key + "=" + j + " order by " + DBConversationColumn.COLUMN_SHORT_ID.key + " desc", null);
                    if (iCursorRawQuery != null) {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(r3(iCursorRawQuery, true));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3bsorordbty", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getConversationBySortOrderByType " + e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
                return arrayList;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        logDbFlow("failed");
        return null;
    }

    public final Conversation r3(ICursor iCursor, boolean z) {
        boolean z2;
        boolean z3;
        Conversation conversation = new Conversation(getModuleDepend());
        boolean z4 = true;
        conversation.setFromDB(true);
        conversation.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_ID.key)));
        conversation.setConversationShortId(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_SHORT_ID.key)));
        conversation.setUpdatedTime(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_UPDATE_TIME.key)));
        conversation.setUnreadCount(iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_UNREAD_COUNT.key)));
        conversation.setTicket(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_COLUMN_TICKET.key)));
        conversation.setConversationType(iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key)));
        conversation.setDraftTime(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_DRAFT_TIME.key)));
        conversation.setDraftContent(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_DRAFT_CONTENT.key)));
        conversation.setMinIndex(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_MIN_INDEX.key)));
        conversation.setLocalExtStr(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LOCAL_INFO.key)));
        conversation.setReadIndex(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_READ_INDEX.key)));
        conversation.setLastMessageIndex(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LAST_MSG_INDEX.key)));
        conversation.setInboxType(iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_INBOX.key)));
        if (iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_IS_MEMBER.key)) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        conversation.setIsMember(z2);
        if (iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_HAS_MORE.key)) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        conversation.setHasMore(z3);
        conversation.setMemberCount(iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_MEMBER_COUNT.key)));
        conversation.setStatus(iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_STATUS.key)));
        conversation.setMemberStr(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_PARTICIPANT.key)));
        conversation.setLastShowMessageUuid(iCursor.getString(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key)));
        conversation.setLastMessageOrderIndex(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key)));
        if (iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_STRANGER.key)) != 1) {
            z4 = false;
        }
        conversation.setStranger(z4);
        conversation.setSortOrder(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_SORT_ORDER.key)));
        conversation.setMinIndexV2(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_MIN_INDEX_V2.key)));
        conversation.setMaxIndexV2(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_MAX_INDEX_V2.key)));
        conversation.setReadIndexV2(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_READ_INDEX_V2.key)));
        conversation.setBadgeCount(iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_BADGE_COUNT.key)));
        conversation.setReadBadgeCount(iCursor.getInt(iCursor.getColumnIndex(DBConversationColumn.COLUMN_READ_BADGE_COUNT.key)));
        conversation.setMaxIndexV2FromServer(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_SERVER_MAX_INDEX_V2.key)));
        conversation.setConvUnreadCountInfo(((IMConversationUnreadCountDao) m3()).queryUnreadCountInfoByCid(conversation.getConversationId()));
        if (z) {
            conversation.setMemberIds(((IMConversationMemberDao) j3()).getMemberId(conversation.getConversationId()));
            if (conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                conversation.setSingleChatMembers(((IMConversationMemberDao) j3()).getMemberList(conversation.getConversationId()));
            } else if (loadFullMemberInfoIntoConversation()) {
                conversation.setMembers(((IMConversationMemberDao) j3()).getMemberList(conversation.getConversationId()));
            }
            conversation.setLastMessage(((IMMsgDao) o3()).getLastShowMsgOpt(conversation));
            conversation.setCoreInfo(((C20448114t2) h3()).get(conversation.getConversationId()));
            conversation.setSettingInfo(((C20448014t1) k3()).get(conversation.getConversationId()));
            conversation.setUnreadSelfMentionedMessages(((C20449114tC) n3()).getUnreadSelfMentionedMsg(conversation.getConversationId(), conversation.getReadIndex()));
            conversation.setSubInfo(((IMConversationSubInfoDao) l3()).get(iCursor.getLong(iCursor.getColumnIndex(DBConversationColumn.COLUMN_SUB_CONVERSATION_SHORT_ID.key))));
        }
        return conversation;
    }

    public final void s3(ICursor iCursor, ArrayList<Conversation> arrayList) {
        boolean z;
        ConversationSubInfo conversationSubInfo;
        boolean z2;
        boolean z3;
        boolean z4;
        if (iCursor != null) {
            int columnIndex = iCursor.getColumnIndex(DBConversationColumn.COLUMN_ID.key);
            int columnIndex2 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_SHORT_ID.key);
            int columnIndex3 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_UPDATE_TIME.key);
            int columnIndex4 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_UNREAD_COUNT.key);
            int columnIndex5 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_COLUMN_TICKET.key);
            int columnIndex6 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
            int columnIndex7 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_DRAFT_TIME.key);
            int columnIndex8 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_DRAFT_CONTENT.key);
            int columnIndex9 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_MIN_INDEX.key);
            int columnIndex10 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_LOCAL_INFO.key);
            int columnIndex11 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_READ_INDEX.key);
            int columnIndex12 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_LAST_MSG_INDEX.key);
            int columnIndex13 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_INBOX.key);
            int columnIndex14 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_IS_MEMBER.key);
            int columnIndex15 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_HAS_MORE.key);
            int columnIndex16 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_MEMBER_COUNT.key);
            int columnIndex17 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_STATUS.key);
            int columnIndex18 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_PARTICIPANT.key);
            int columnIndex19 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key);
            int columnIndex20 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key);
            int columnIndex21 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_STRANGER.key);
            int columnIndex22 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_SORT_ORDER.key);
            int columnIndex23 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_MIN_INDEX_V2.key);
            int columnIndex24 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_MAX_INDEX_V2.key);
            int columnIndex25 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_READ_INDEX_V2.key);
            int columnIndex26 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_BADGE_COUNT.key);
            int columnIndex27 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_READ_BADGE_COUNT.key);
            iCursor.getColumnIndex(DBConversationColumn.COLUMN_IS_IN_BOX.key);
            int columnIndex28 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_SUB_CONVERSATION_SHORT_ID.key);
            int columnIndex29 = iCursor.getColumnIndex(DBConversationColumn.COLUMN_SERVER_MAX_INDEX_V2.key);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            HashMap map = new HashMap();
            if (getOptimizeConvListPullConfig().fullInfoOptimizeEnable == 1) {
                z = true;
            } else {
                z = false;
            }
            while (iCursor.moveToNext()) {
                Conversation conversation = new Conversation(getModuleDepend());
                conversation.setFromDB(true);
                String string = iCursor.getString(columnIndex);
                long j = iCursor.getLong(columnIndex28);
                conversation.setConversationId(string);
                conversation.setConversationShortId(iCursor.getLong(columnIndex2));
                conversation.setUpdatedTime(iCursor.getLong(columnIndex3));
                conversation.setUnreadCount(iCursor.getInt(columnIndex4));
                conversation.setTicket(iCursor.getString(columnIndex5));
                conversation.setConversationType(iCursor.getInt(columnIndex6));
                conversation.setDraftTime(iCursor.getLong(columnIndex7));
                conversation.setDraftContent(iCursor.getString(columnIndex8));
                conversation.setMinIndex(iCursor.getLong(columnIndex9));
                try {
                    conversation.setLocalExtStr(iCursor.getString(columnIndex10));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "bucon3li", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("IMConversationDao setLocalExtStr error", th);
                    getIMPerfMonitor().monitorLocalExtError(iCursor.getString(columnIndex10), th);
                }
                conversation.setReadIndex(iCursor.getLong(columnIndex11));
                conversation.setLastMessageIndex(iCursor.getLong(columnIndex12));
                conversation.setInboxType(iCursor.getInt(columnIndex13));
                if (iCursor.getInt(columnIndex14) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                conversation.setIsMember(z2);
                if (iCursor.getInt(columnIndex15) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                conversation.setHasMore(z3);
                conversation.setMemberCount(iCursor.getInt(columnIndex16));
                conversation.setStatus(iCursor.getInt(columnIndex17));
                conversation.setMemberStr(iCursor.getString(columnIndex18));
                conversation.setLastShowMessageUuid(iCursor.getString(columnIndex19));
                conversation.setLastMessageOrderIndex(iCursor.getLong(columnIndex20));
                if (iCursor.getInt(columnIndex21) == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                conversation.setStranger(z4);
                conversation.setSortOrder(iCursor.getLong(columnIndex22));
                conversation.setMinIndexV2(iCursor.getLong(columnIndex23));
                conversation.setMaxIndexV2(iCursor.getLong(columnIndex24));
                conversation.setReadIndexV2(iCursor.getLong(columnIndex25));
                conversation.setBadgeCount(iCursor.getInt(columnIndex26));
                conversation.setReadBadgeCount(iCursor.getInt(columnIndex27));
                conversation.setMaxIndexV2FromServer(iCursor.getLong(columnIndex29));
                if (!z) {
                    conversation.setMemberIds(((IMConversationMemberDao) j3()).getMemberId(string));
                    if (conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                        conversation.setSingleChatMembers(((IMConversationMemberDao) j3()).getMemberList(string));
                    } else if (loadFullMemberInfoIntoConversation()) {
                        conversation.setMembers(((IMConversationMemberDao) j3()).getMemberList(string));
                    }
                    conversation.setSubInfo(((IMConversationSubInfoDao) l3()).get(j));
                    conversation.setLastMessage(((IMMsgDao) o3()).getLastShowMsg(string));
                    conversation.setCoreInfo(((C20448114t2) h3()).get(string));
                    conversation.setSettingInfo(((C20448014t1) k3()).get(string));
                    conversation.setUnreadSelfMentionedMessages(((C20449114tC) n3()).getUnreadSelfMentionedMsg(string, conversation.getReadIndex()));
                }
                arrayList2.add(string);
                if (j != 0) {
                    arrayList4.add(Long.valueOf(j));
                }
                if (conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT || loadFullMemberInfoIntoConversation()) {
                    arrayList3.add(string);
                }
                map.put(string, Long.valueOf(conversation.getReadIndex()));
                arrayList.add(conversation);
            }
            if (!arrayList2.isEmpty() && z) {
                Map<String, List<Long>> memberIdMap = ((IMConversationMemberDao) j3()).getMemberIdMap(arrayList2);
                Map<String, List<Member>> membersMap = ((IMConversationMemberDao) j3()).getMembersMap(arrayList3);
                Map<String, ConversationCoreInfo> coreInfoMap = ((C20448114t2) h3()).getCoreInfoMap(arrayList2);
                Map<String, ConversationSubInfo> subInfoMap = ((IMConversationSubInfoDao) l3()).getSubInfoMap(arrayList4);
                ArrayList arrayList5 = new ArrayList();
                if (subInfoMap != null) {
                    HashMap map2 = (HashMap) subInfoMap;
                    if (!map2.isEmpty()) {
                        Iterator it = map2.values().iterator();
                        while (it.hasNext()) {
                            arrayList5.add(((ConversationSubInfo) it.next()).getConversationId());
                        }
                    }
                }
                Map<String, List<Member>> membersMap2 = ((IMConversationMemberDao) j3()).getMembersMap(arrayList5);
                Map<String, ConversationSettingInfo> settingInfoMap = ((C20448014t1) k3()).getSettingInfoMap(arrayList2);
                Map<String, List<Message>> unreadSelfMentionedMsgMap = ((C20449114tC) n3()).getUnreadSelfMentionedMsgMap(arrayList2, map);
                Map<String, ConversationUnreadCountInfo> mapQueryUnreadCountInfoByCidList = ((IMConversationUnreadCountDao) m3()).queryUnreadCountInfoByCidList(arrayList2);
                Iterator<Conversation> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Conversation next = it2.next();
                    String conversationId = next.getConversationId();
                    if (memberIdMap != null) {
                        HashMap map3 = (HashMap) memberIdMap;
                        if (!map3.isEmpty()) {
                            next.setMemberIds((List) map3.get(conversationId));
                        }
                    }
                    if (membersMap != null) {
                        HashMap map4 = (HashMap) membersMap;
                        if (!map4.isEmpty()) {
                            List<Member> list = (List) map4.get(conversationId);
                            if (next.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                                next.setSingleChatMembers(list);
                            } else if (loadFullMemberInfoIntoConversation()) {
                                next.setMembers(list);
                            }
                        }
                    }
                    next.setLastMessage(((IMMsgDao) o3()).getLastShowMsg(next.getConversationId()));
                    if (coreInfoMap != null) {
                        HashMap map5 = (HashMap) coreInfoMap;
                        if (!map5.isEmpty()) {
                            next.setCoreInfo((ConversationCoreInfo) map5.get(conversationId));
                        }
                    }
                    if (settingInfoMap != null) {
                        HashMap map6 = (HashMap) settingInfoMap;
                        if (!map6.isEmpty()) {
                            next.setSettingInfo((ConversationSettingInfo) map6.get(conversationId));
                        }
                    }
                    if (subInfoMap != null) {
                        HashMap map7 = (HashMap) subInfoMap;
                        if (!map7.isEmpty() && (conversationSubInfo = (ConversationSubInfo) map7.get(conversationId)) != null) {
                            next.setSubInfo(conversationSubInfo);
                            conversationSubInfo.setMemberList((List) ((HashMap) membersMap2).get(conversationSubInfo.getConversationId()));
                        }
                    }
                    if (unreadSelfMentionedMsgMap != null) {
                        HashMap map8 = (HashMap) unreadSelfMentionedMsgMap;
                        if (!map8.isEmpty()) {
                            next.setUnreadSelfMentionedMessages((List) map8.get(conversationId));
                        }
                    }
                    if (mapQueryUnreadCountInfoByCidList != null) {
                        HashMap map9 = (HashMap) mapQueryUnreadCountInfoByCidList;
                        if (!map9.isEmpty()) {
                            next.setConvUnreadCountInfo((ConversationUnreadCountInfo) map9.get(conversationId));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0533  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t3(com.bytedance.im.core.db.wrapper.ICursor r43, java.util.ArrayList<com.bytedance.im.core.model.Conversation> r44) {
        /*
            Method dump skipped, instructions count: 1405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationDao.t3(com.bytedance.im.core.db.wrapper.ICursor, java.util.ArrayList):void");
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Pair<List<Conversation>, Boolean> LJIJ(int[] iArr, long j, int i) {
        return new Pair<>(Collections.emptyList(), Boolean.FALSE);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(long j, boolean z, boolean z2) {
        return v3(j, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List<Conversation> LJJIFFI(IMConversationBuildParams iMConversationBuildParams, boolean z, Consumer<Conversation> consumer) {
        consumer.accept(new Conversation(getModuleDepend()));
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final QueryConversationResultBean getConversationFromIdListAsync(List<String> list, long j, int i) {
        return new QueryConversationResultBean(new ArrayList(), false, Long.MAX_VALUE);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationUnreadDao
    public final List LLLLIILLL(int i, long j, String str) {
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0");
                if (enableNotDisplayConversation()) {
                    sb.append(" AND " + w3());
                }
                sb.append(" and " + DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0");
                StringBuilder sb2 = new StringBuilder(" and ");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_SORT_ORDER;
                sb2.append(dBConversationColumn.key);
                sb2.append(" < ");
                sb2.append(j);
                sb.append(sb2.toString());
                sb.append(" order by " + dBConversationColumn.key + " desc," + DBConversationColumn.COLUMN_SHORT_ID.key + " desc limit " + i + ";");
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                if (iCursorRawQuery != null) {
                    t3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "getUnreadConversationsWithout", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationBelowSortOrder " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(String str, boolean z, boolean z2) throws Throwable {
        Conversation conversation;
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        conversationR3 = null;
        conversationR3 = null;
        Conversation conversationR3 = null;
        iCursor = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConversation, cid:");
        sb.append(str);
        sb.append(", fullInfo:");
        sb.append(z);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select * from conversation_list where ");
                sb2.append(DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                            iMConversationBuildParams.LIZIZ(z);
                            conversationR3 = r3(iCursorRawQuery, iMConversationBuildParams.fullInfo);
                        }
                    } catch (Exception e) {
                        e = e;
                        conversation = conversationR3;
                        iCursor = iCursorRawQuery;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getConversation ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBHelper().close(iCursor);
                        return conversation;
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                IReportManager reportManager = getReportManager();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("getConversation:");
                sb3.append(z);
                reportManager.reportDBCost(StringBuilderCache.release(sb3), jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return conversationR3;
            } catch (Throwable th2) {
                th = th2;
                iCursorRawQuery = iCursor;
            }
        } catch (Exception e2) {
            e = e2;
            conversation = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBelowSortOrder(long j, long j2, int i) {
        ICursor iCursorRawQuery = null;
        if (isPaginationLoad() && isPagination()) {
            logDbFlow("PigeonIMConversationDao getConversationBelowSortOrder maxSortOrder:" + j + ", minSortOrder:" + j2 + ", limit:" + i);
            ArrayList arrayList = new ArrayList();
            try {
                try {
                    String str = "select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0";
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(" and ");
                    DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_SORT_ORDER;
                    sb.append(dBConversationColumn.key);
                    sb.append(" between ");
                    sb.append(j2);
                    sb.append(" and ");
                    sb.append(j);
                    sb.append(" order by ");
                    sb.append(dBConversationColumn.key);
                    sb.append(" desc,");
                    sb.append(DBConversationColumn.COLUMN_SHORT_ID.key);
                    sb.append(" desc limit ");
                    sb.append(i);
                    sb.append(";");
                    iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                    if (iCursorRawQuery != null) {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(r3(iCursorRawQuery, true));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3belsorord", "java/lang/Exception", ProfileManager.VERSION);
                    loge("PigeonIMConversationDao getConversationBelowSortOrder " + e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
                return arrayList;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        logDbFlow("PigeonIMConversationDao getConversationBelowSortOrder failed");
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getMuteConversations(long j, long j2, int i) {
        if (j <= 0) {
            j = Long.MAX_VALUE;
        }
        if (j2 > j) {
            return new ArrayList();
        }
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT * FROM conversation_list AS A INNER JOIN conversation_setting AS B WHERE A.");
                sb.append(DBConversationColumn.COLUMN_ID.key);
                sb.append(" = B.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" AND B.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
                sb.append(" = 1 AND A.");
                sb.append(DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0 AND A.");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_SORT_ORDER;
                sb.append(dBConversationColumn.key);
                sb.append(" >= ");
                sb.append(j2);
                sb.append(" AND A.");
                sb.append(dBConversationColumn.key);
                sb.append(" < ");
                sb.append(j);
                sb.append(" ORDER BY ");
                sb.append(dBConversationColumn.key);
                sb.append(" DESC, ");
                sb.append(DBConversationColumn.COLUMN_UPDATE_TIME.key);
                sb.append(" DESC");
                if (i > 0) {
                    sb.append(" LIMIT ");
                    sb.append(i);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                t3(iCursorRawQuery, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gmutcon16", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMuteConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2, long j) {
        logi("PigeonIMConversationDao getStrangerConversations, inbox:" + i + ", limit:" + i2 + ", maxUpdateTime:" + j);
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                String str = "select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=1 and " + DBConversationColumn.COLUMN_INBOX.key + "=" + i;
                if (j != -1) {
                    str = str + " and " + DBConversationColumn.COLUMN_UPDATE_TIME.key + "<" + j;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str + " order by " + DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc limit " + i2, null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(r3(iCursorRawQuery, true));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gstr6con16", "java/lang/Exception", ProfileManager.VERSION);
                loge("PigeonIMConversationDao getStrangerConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationIndexDao
    public final boolean updateConversationMinIndex(String str, long j, long j2) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX.key, Long.valueOf(j));
            contentValues.put(DBConversationColumn.COLUMN_MIN_INDEX_V2.key, Long.valueOf(j2));
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("updateConversationMinIndex", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "ucon3minind", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateConversationMinIndex ", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return z;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateDraft(String str, String str2, long j) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j < 0) {
            j = 0;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationColumn.COLUMN_DRAFT_TIME.key, Long.valueOf(j));
            contentValues.put(DBConversationColumn.COLUMN_DRAFT_CONTENT.key, getCommonUtil().getSafeString(str2));
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("updateDraft", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "udr", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateDraft ", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return z;
        }
    }

    public enum DBConversationColumn {
        COLUMN_ID("conversation_id", "TEXT PRIMARY KEY"),
        COLUMN_SHORT_ID("short_id", "BIGINT"),
        COLUMN_CONVERSATION_TYPE("type", "INTEGER"),
        COLUMN_LAST_MSG_INDEX("last_msg_index", "BIGINT"),
        COLUMN_UPDATE_TIME("updated_time", "INTEGER"),
        COLUMN_UNREAD_COUNT("unread_count", "INTEGER"),
        COLUMN_READ_INDEX("read_index", "BIGINT"),
        COLUMN_INBOX("inbox", "INTEGER"),
        COLUMN_MIN_INDEX("min_index", "BIGINT"),
        COLUMN_DRAFT_TIME("drafted_time", "INTEGER"),
        COLUMN_COLUMN_TICKET("ticket", "TEXT"),
        COLUMN_DRAFT_CONTENT("draft_content", "TEXT"),
        COLUMN_LOCAL_INFO("local_info", "TEXT"),
        COLUMN_IS_MEMBER("is_member", "INTEGER"),
        COLUMN_HAS_MORE("has_more", "INTEGER"),
        COLUMN_MEMBER_COUNT("member_count", "INTEGER"),
        COLUMN_STATUS("status", "INTEGER"),
        COLUMN_PARTICIPANT("participant", "TEXT"),
        COLUMN_LAST_MSG_ORDER_INDEX("last_msg_order_index", "BIGINT"),
        COLUMN_STRANGER("stranger", "INTEGER default 0"),
        COLUMN_SORT_ORDER("sort_order", "INTEGER"),
        COLUMN_MIN_INDEX_V2("min_index_v2", "BIGINT"),
        COLUMN_MAX_INDEX_V2("max_index_v2", "BIGINT"),
        COLUMN_READ_INDEX_V2("read_index_v2", "BIGINT"),
        COLUMN_BADGE_COUNT("badge_count", "INTEGER"),
        COLUMN_READ_BADGE_COUNT("read_badge_count", "INTEGER"),
        COLUMN_IS_IN_BOX("is_in_box", "INTEGER DEFAULT 0"),
        COLUMN_SUB_CONVERSATION_SHORT_ID("sub_conversation_short_id", "BIGINT"),
        COLUMN_SERVER_MAX_INDEX_V2("server_max_index_v2", "BIGINT DEFAULT -1"),
        COLUMN_LAST_SHOW_MSG_UUID("last_show_msg_uuid", "TEXT");

        public String key;
        public String type;

        DBConversationColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> batchGetUnreadConversationListSync(List<String> list, int[] iArr, int i, int i2) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getGroupListByCoreExt(String str, String str2, int i, int i2) {
        logDbFlow("getGroupListByCoreExt");
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT conversation.*, core.");
                IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT;
                sb.append(dBConversationCoreColumn.key);
                sb.append(" FROM conversation_list AS conversation INNER JOIN conversation_core AS core WHERE conversation.");
                sb.append(DBConversationColumn.COLUMN_ID.key);
                sb.append("=core.");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
                sb.append(" AND conversation.");
                sb.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                sb.append("=");
                sb.append(IMEnum.ConversationType.GROUP_CHAT);
                iCursorRawQuery = getIMDBProxy().rawQuery("SELECT * FROM (" + (sb.toString() + " ORDER BY conversation." + DBConversationColumn.COLUMN_SORT_ORDER.key + " DESC,conversation." + DBConversationColumn.COLUMN_UPDATE_TIME.key + " DESC LIMIT " + i) + ") WHERE " + dBConversationCoreColumn.key + " LIKE '%\"" + str + "\":\"" + str2 + "\"%' LIMIT " + i2, null);
                if (iCursorRawQuery != null) {
                    t3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "ggrlibcorext1", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationList " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLastMsgDao
    public final boolean updateConversationWhenRecvMsg(Conversation conversation, boolean z, boolean z2, boolean z3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateConversationWhenRecvMsg:");
        sb.append(conversation.getConversationId());
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z4 = false;
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_INDEX.key, Long.valueOf(conversation.getLastMessageIndex()));
            contentValues.put(DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, conversation.getLastShowMessageUuid());
            contentValues.put(DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key, Long.valueOf(conversation.getLastMessageOrderIndex()));
            contentValues.put(DBConversationColumn.COLUMN_UPDATE_TIME.key, Long.valueOf(conversation.getUpdatedTime()));
            contentValues.put(DBConversationColumn.COLUMN_MAX_INDEX_V2.key, Long.valueOf(conversation.getMaxIndexV2()));
            contentValues.put(DBConversationColumn.COLUMN_BADGE_COUNT.key, Integer.valueOf(conversation.getBadgeCount()));
            contentValues.put(DBConversationColumn.COLUMN_UNREAD_COUNT.key, Long.valueOf(conversation.getUnreadCount()));
            if (z) {
                contentValues.put(DBConversationColumn.COLUMN_READ_INDEX.key, Long.valueOf(conversation.getReadIndex()));
                contentValues.put(DBConversationColumn.COLUMN_READ_INDEX_V2.key, Long.valueOf(conversation.getReadIndexV2()));
                contentValues.put(DBConversationColumn.COLUMN_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getReadBadgeCount()));
            }
            if (z2) {
                contentValues.put(DBConversationColumn.COLUMN_STRANGER.key, (Integer) 1);
            }
            if (z3) {
                contentValues.put(DBConversationColumn.COLUMN_LOCAL_INFO.key, convertMap2(conversation.getLocalExt()));
            }
            if (enableNotDisplayConversation()) {
                contentValues.put(DBConversationColumn.COLUMN_STATUS.key, Integer.valueOf(conversation.getStatus()));
            }
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversation.getConversationId()}) > 0) {
                z4 = true;
            }
            getReportManager().reportDBCost("updateConversationWhenRecvMsg", jCurrentTimeMillis);
            return z4;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "ucon3whrec29ms", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateConversationWhenRecvMsg ", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return z4;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List LJIIJJI(int i, long j, long j2, long j3, boolean z) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List LLLILZ(int i, long j, long j2, long j3, boolean z) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final List<Conversation> getGroupConversationList(long j, long j2, long j3, int i, int i2) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z) {
        return getStrangerConversations(i, i2, j, j2, z, -1L);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBelowSortOrder(int[] iArr, long j, long j2, int i, boolean z) {
        ICursor iCursorRawQuery = null;
        if (isPaginationLoad() && isPagination()) {
            logDbFlow("maxSortOrder:" + j + ", minSortOrder:" + j2 + ", limit:" + i);
            ArrayList<Conversation> arrayList = new ArrayList<>();
            try {
                try {
                    String str = "select * from conversation_list where " + DBConversationColumn.COLUMN_STRANGER.key + "=0";
                    if (z) {
                        str = str + " and " + DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0";
                    }
                    if (enableNotDisplayConversation()) {
                        str = str + " AND " + w3();
                    }
                    if (iArr != null && iArr.length > 0) {
                        str = str + " and " + DBConversationColumn.COLUMN_CONVERSATION_TYPE.key + " IN (";
                        for (int i2 = 0; i2 < iArr.length; i2++) {
                            if (i2 == iArr.length - 1) {
                                str = str + iArr[i2] + ")";
                            } else {
                                str = str + iArr[i2] + Constants.ACCEPT_TIME_SEPARATOR_SP;
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(" and ");
                    DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_SORT_ORDER;
                    sb.append(dBConversationColumn.key);
                    sb.append(" between ");
                    sb.append(j2);
                    sb.append(" and ");
                    sb.append(j);
                    sb.append(" order by ");
                    sb.append(dBConversationColumn.key);
                    sb.append(" desc,");
                    sb.append(DBConversationColumn.COLUMN_SHORT_ID.key);
                    sb.append(" desc limit ");
                    sb.append(i);
                    sb.append(";");
                    iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                    if (iCursorRawQuery != null) {
                        t3(iCursorRawQuery, arrayList);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gcon3belsorord", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getConversationBelowSortOrder " + e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
                return arrayList;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        logDbFlow("failed");
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationLabelDao
    public final List<Conversation> getTargetLabeledConvs(List<String> list, boolean z, long j, long j2, int i, int i2) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationBoxDao
    public final List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z, long j3) {
        logi("inbox:" + i + ", limit:" + i2 + ", maxUpdateTime:" + j + ", minUpdateTime:" + j3 + ", minVersion:" + j2);
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("select * from conversation_list where ((");
                DBConversationColumn dBConversationColumn = DBConversationColumn.COLUMN_STRANGER;
                sb.append(dBConversationColumn.key);
                sb.append("=1 and ");
                sb.append(DBConversationColumn.COLUMN_INBOX.key);
                sb.append("=");
                sb.append(i);
                sb.append(" and ");
                sb.append(DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                sb.append("=");
                sb.append(IMEnum.ConversationType.SINGLE_CHAT);
                sb.append(")");
                String str = (sb.toString() + " or (" + dBConversationColumn.key + "=0") + "))";
                if (j != -1) {
                    str = str + " and " + DBConversationColumn.COLUMN_UPDATE_TIME.key + "<" + j;
                }
                if (j3 != -1) {
                    str = str + " and " + DBConversationColumn.COLUMN_UPDATE_TIME.key + ">" + j3;
                }
                if (z) {
                    str = str + " and " + DBConversationColumn.COLUMN_UNREAD_COUNT.key + ">0";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(str + " order by " + DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc limit " + i2, null);
                if (iCursorRawQuery != null) {
                    if (getCommonUtil().isStrangerSyncOptimization()) {
                        t3(iCursorRawQuery, arrayList);
                    } else {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(r3(iCursorRawQuery, true));
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.IMConversationDao", "gstr6con16", "java/lang/Exception", ProfileManager.VERSION);
                loge("getStrangerConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close((ICursor) null);
        }
    }
}
