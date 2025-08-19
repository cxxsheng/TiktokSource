package com.bytedance.im.core.internal.db.dao.conversation;

import O.O;
import X.C491901p4;
import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.db.model.ConversationLoadMetrics;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.IIMConversationSettingDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.db.IMConversationMemberDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.conversation.BuildConvListWithFullJoinUtil;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.internal.db.dao.conversation.IMConversationCommonDao;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.QueryConversationResultBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes37.dex */
public class IMConversationCommonDao extends IMBaseConversationDao implements IIMConversationCommonDao {
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final int LIZLLL() {
        throw null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean delete(List<String> list) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversationByShortId(long j) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversationByShortId(long j, boolean z) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllRemainConversation() {
        return new ArrayList();
    }

    public final List<String> N3() throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        try {
            IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
            iCursorRawQuery = getIMDBProxy().rawQuery(O.C("select ", dBConversationColumn.key, " from conversation_list"), null);
            if (iCursorRawQuery != null) {
                try {
                    try {
                        ArrayList arrayList = new ArrayList();
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(iCursorRawQuery.getString(columnIndex));
                        }
                        getIMDBHelper().close(iCursorRawQuery);
                        return arrayList;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "galcon3ids", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getAllConversationIds error", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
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
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllFoldConversations() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logi("getConversationBoxConversations");
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                String strX3 = IMBaseConversationDao.x3("select * from conversation_list where " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key + "=1");
                if (getCommonUtil().l3()) {
                    strX3 = strX3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                if (getIMClient().getOptions().enableNotDisplayConversation) {
                    strX3 = strX3 + " and " + H3(null);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strX3 + J3(), null);
                E3(iCursorRawQuery, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "galfol1con16", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationBoxConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationCommonDao.getAllFoldConversations()", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getLatestSingleConversation() throws Throwable {
        ICursor iCursorRawQuery;
        Conversation conversation;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        conversationB3 = null;
        Conversation conversationB3 = null;
        iCursor = null;
        try {
            try {
                String strX3 = IMBaseConversationDao.x3("select * from conversation_list where " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key + "=0 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key + "=" + IMEnum.ConversationType.SINGLE_CHAT + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_BOX.key + "=0 and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=0");
                if (getCommonUtil().l3()) {
                    strX3 = strX3 + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strX3 + " order by " + IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key + " desc limit 1;", null);
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        try {
                            conversationB3 = B3(iCursorRawQuery);
                        } catch (Exception e) {
                            e = e;
                            conversation = conversationB3;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "glatsincon3", "java/lang/Exception", ProfileManager.VERSION);
                            loge("getConversationLimit " + e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            IMMonitor.LIZLLL(this.imSdkContext, e);
                            getIMDBHelper().close(iCursor);
                            conversationB3 = conversation;
                            getReportManager().reportDBCost("IMConversationCommonDao.getLatestSingleConversation()", jCurrentTimeMillis);
                            return conversationB3;
                        } catch (Throwable th) {
                            th = th;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    }
                }
                getIMDBHelper().close(iCursorRawQuery);
            } catch (Exception e2) {
                e = e2;
                conversation = null;
            }
            getReportManager().reportDBCost("IMConversationCommonDao.getLatestSingleConversation()", jCurrentTimeMillis);
            return conversationB3;
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = iCursor;
        }
    }

    public IMConversationCommonDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllConversationBySortOrder(long j) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllRemainConversation(boolean z) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(String str) {
        return getConversation(str, true);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBySortOrder(long j) {
        return getConversationBySortOrderByType(null, j);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationLimit(int i) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean updateConversation(Conversation conversation) {
        return updateConversation(conversation, false);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(long j) {
        return getConversation(j, true, false);
    }

    public final long C(Conversation conversation) {
        long jL = getAspectWrapper().l(conversation, "IMConversationCommonDao.generateConversationSortOrder");
        if (jL <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sortOrder abnormal: ");
            sb.append(jL);
            logi(StringBuilderCache.release(sb));
        }
        conversation.setSortOrder(jL);
        return jL;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> LJIJJLI(Set<Long> set) {
        ICursor iCursorRawQuery;
        if (CollectionUtils.LIZ(set)) {
            return Collections.emptyList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        try {
            iCursorRawQuery = getIMDBProxy().rawQuery(S3(set), null);
            if (iCursorRawQuery != null) {
                try {
                    M3(iCursorRawQuery, arrayList, null);
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.da.con3.imc", "getGroupByUidOnlyInclude", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("getCommonGroupList", th);
                        IMMonitor.LIZLLL(this.imSdkContext, th);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationCommonDao.getCommonGroupList(Set)", jCurrentTimeMillis);
                        return arrayList;
                    } catch (Throwable th2) {
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            iCursorRawQuery = null;
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMConversationCommonDao.getCommonGroupList(Set)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean LJJJJLI(Conversation conversation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(conversation.getConversationId())) {
            return false;
        }
        boolean zIsMember = conversation.isMember();
        int memberCount = conversation.getMemberCount();
        String memberStr = conversation.getMemberStr();
        ContentValues contentValues = new ContentValues();
        contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.key, Integer.valueOf(zIsMember ? 1 : 0));
        contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MEMBER_COUNT.key, Integer.valueOf(memberCount));
        contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_PARTICIPANT.key, memberStr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb.append("=?");
        int iUpdate = getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{conversation.getConversationId()});
        getReportManager().reportDBCost("IMConversationCommonDao.updateConversationMemberInfo(Conversation)", jCurrentTimeMillis);
        if (iUpdate <= 0) {
            return false;
        }
        return true;
    }

    public final String R3(ConversationInitParam conversationInitParam) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            sb.append(L3());
            str = "conv";
        } else {
            sb.append(z3("select * from conversation_list"));
            str = "";
        }
        if (conversationInitParam.LIZ) {
            sb.append(K3(str));
            if (conversationInitParam.LIZ && conversationInitParam.LIZJ > 0) {
                sb.append(" LIMIT ");
                sb.append(conversationInitParam.getLimit());
            }
        } else {
            sb.append(" ORDER BY ");
            sb.append(A3(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key, str));
            sb.append(" DESC");
        }
        return sb.toString();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<String> getLeakConvIdList(List<String> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            try {
                List<String> listN3 = N3();
                if (listN3 != null && ((ArrayList) listN3).size() != 0) {
                    HashSet hashSet = new HashSet(listN3);
                    for (String str : list) {
                        if (!hashSet.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                    return arrayList;
                }
                return list;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.da.con3.imc", "gleacon8idli", "java/lang/Throwable", ProfileManager.VERSION);
                new StringBuilder();
                loge(O.C("Exception when getLeakConvIdList ", Log.getStackTraceString(th)));
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean insertOrUpdateConversation(Conversation conversation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertConversation:");
            sb.append(conversation.getConversationId());
            logDbFlow(StringBuilderCache.release(sb));
            ContentValues contentValuesG3 = G3(C(conversation), conversation);
            if (conversation.getCoreInfo() != null) {
                k3().insertOrUpdate(conversation.getCoreInfo());
            }
            if (conversation.getSettingInfo() != null) {
                p3().insertOrUpdate(conversation.getSettingInfo());
            }
            if (getIMDBProxy().replaceWithCheckUid("conversation_list", null, contentValuesG3, conversation.getLegalUid()) >= 0) {
                z = true;
            }
            getReportManager().reportDBCost("IMConversationCommonDao.insertOrUpdateConversation(Conversation)", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean softDeleteConversation(final String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("softDeleteConversation:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        boolean zDelete = iMDBProxy.delete("conversation_list", StringBuilderCache.release(sb2), new String[]{str});
        if (zDelete) {
            p3().delete(str);
            k3().delete(str, false);
            n3().deleteConversation(str);
            getGroupMemberHelper().i3(str);
            executeWrite("softDeleteConversationFts", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14tM
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationCommonDao iMConversationCommonDao = this.a;
                    return Boolean.valueOf(iMConversationCommonDao.w3().delete(str));
                }
            });
        }
        getReportManager().reportDBCost("IMConversationCommonDao.softDeleteConversation(String)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean updateConversation(List<Conversation> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("list:");
            sb.append(list.size());
            logDbFlow(StringBuilderCache.release(sb));
            Iterator<Conversation> it = list.iterator();
            while (it.hasNext()) {
                updateConversation(it.next());
            }
            getReportManager().reportDBCost("IMConversationCommonDao.updateConversation(List)", jCurrentTimeMillis);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean LJJ(boolean z) {
        String str = "IMConversationCommonDao.deleteAllMarkedConversation_" + z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logi("deleteAllMarkedConversation");
        ICursor iCursorRawQuery = null;
        boolean zDelete = false;
        try {
            try {
                if (!z) {
                    StringBuilder sb = new StringBuilder("select ");
                    IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
                    sb.append(dBConversationColumn.key);
                    sb.append(" from conversation_list where ");
                    sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb.append("=1");
                    iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                    if (iCursorRawQuery != null) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBConversationColumn.key);
                        int count = iCursorRawQuery.getCount();
                        while (iCursorRawQuery.moveToNext()) {
                            if (deleteConversation(iCursorRawQuery.getString(columnIndex))) {
                                count--;
                            }
                        }
                        if (count == 0) {
                            zDelete = true;
                        }
                    }
                } else {
                    zDelete = getIMDBProxy().delete("conversation_list", IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=1", null);
                }
                getReportManager().reportDBCost(str, jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "delalmar12con3", "java/lang/Exception", ProfileManager.VERSION);
                loge("deleteAllMarkedConversation " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return zDelete;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    public final int Q3(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT ");
        IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_STATUS;
        sb.append(dBConversationColumn.key);
        sb.append(" FROM ");
        sb.append("conversation_list");
        sb.append(" WHERE ");
        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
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
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gcon3sta", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationStatus", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationCommonDao.getConversationStatus(String)", jCurrentTimeMillis);
            return i;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    public final String S3(Set<Long> set) {
        String strLLLLIIL = getCommonUtil().LLLLIIL(set, Constants.ACCEPT_TIME_SEPARATOR_SP);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT ");
        IMConversationMemberDao.DBParticipantColumn dBParticipantColumn = IMConversationMemberDao.DBParticipantColumn.COLUMN_CONVERSATION_ID;
        sb.append(dBParticipantColumn.key);
        sb.append(" FROM ");
        sb.append("participant");
        sb.append(" GROUP BY ");
        sb.append(dBParticipantColumn.key);
        sb.append(" HAVING COUNT(*)=");
        sb.append(((HashSet) set).size());
        sb.append(" AND SUM(CASE WHEN ");
        sb.append(IMConversationMemberDao.DBParticipantColumn.COLUMN_USER_ID.key);
        sb.append(" NOT IN (");
        sb.append(strLLLLIIL);
        sb.append(") THEN 1 ELSE 0 END)=0");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SELECT * FROM conversation_list WHERE ");
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb2.append(" IN (");
        sb2.append(strRelease);
        sb2.append(") AND ");
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
        sb2.append("=");
        sb2.append(IMEnum.ConversationType.GROUP_CHAT);
        sb2.append(" AND ");
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.key);
        sb2.append("=");
        sb2.append(1);
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean deleteConversation(final String str) {
        boolean zDelete;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteConversation:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationDao.deleteConversation");
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            zDelete = iMDBProxy.delete("conversation_list", StringBuilderCache.release(sb2), new String[]{str});
            if (zDelete) {
                try {
                    s3().forceDeleteAllMsg(str);
                    p3().delete(str);
                    k3().delete(str, false);
                    n3().deleteConversation(str);
                    getGroupMemberHelper().i3(str);
                    executeWrite("deleteConversationFts", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14tP
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            IMConversationCommonDao iMConversationCommonDao = this.a;
                            return Boolean.valueOf(iMConversationCommonDao.w3().delete(str));
                        }
                    });
                } catch (Throwable th) {
                    th = th;
                    z = zDelete;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.da.con3.imc", "delcon3", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("deleteConversation", th);
                        IMMonitor.LIZLLL(this.imSdkContext, th);
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationDao.deleteConversation", z);
                        zDelete = z;
                        getReportManager().reportDBCost("IMConversationCommonDao.deleteConversation(String)", jCurrentTimeMillis);
                        return zDelete;
                    } catch (Throwable th2) {
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationDao.deleteConversation", z);
                        throw th2;
                    }
                }
            }
            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationDao.deleteConversation", zDelete);
        } catch (Throwable th3) {
            th = th3;
        }
        getReportManager().reportDBCost("IMConversationCommonDao.deleteConversation(String)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean hasLocalConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from conversation_list where ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    if (iCursorRawQuery.getCount() > 0) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "haloccon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("hasLocalConversation ", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cid:");
            sb2.append(str);
            sb2.append(", result:");
            sb2.append(z);
            logDbFlow(StringBuilderCache.release(sb2));
            getReportManager().reportDBCost("IMConversationCommonDao.hasLocalConversation(String)", jCurrentTimeMillis);
            return z;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean insertConversation(com.bytedance.im.core.model.Conversation r15) {
        /*
            r14 = this;
            java.lang.String r6 = "insert"
            java.lang.String r10 = "1"
            java.lang.String r9 = "c.b.i.co.in.db.ba.AbsDBProxy"
            long r2 = java.lang.System.currentTimeMillis()
            if (r15 == 0) goto Lde
            java.lang.String r0 = r15.getConversationId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lde
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "insertConversation:"
            r1.append(r0)
            java.lang.String r0 = r15.getConversationId()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r14.logDbFlow(r0)
            long r0 = r14.C(r15)
            android.content.ContentValues r8 = r14.G3(r0, r15)
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r15.getCoreInfo()
            if (r0 == 0) goto L46
            com.bytedance.im.core.dependency.dao.IIMConversationCoreDao r1 = r14.k3()
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r15.getCoreInfo()
            r1.insertOrUpdate(r0)
        L46:
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r15.getSettingInfo()
            if (r0 == 0) goto L57
            com.bytedance.im.core.dependency.dao.IIMConversationSettingDao r1 = r14.p3()
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r15.getSettingInfo()
            r1.insertOrUpdate(r0)
        L57:
            com.bytedance.im.core.internal.db.base.IMDBProxy r7 = r14.getIMDBProxy()
            r15.getLegalUid()
            r7.getClass()
            java.lang.String r11 = "conversation_list"
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 != 0) goto Lcb
            com.bytedance.im.core.report.ReportManager r0 = r7.getReportManager()
            r0.m3()
            com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r1 = r7.getDatabase()
            if (r1 == 0) goto Lcb
            boolean r0 = r1.isOpen()
            if (r0 == 0) goto Lcb
            r4 = 0
            long r12 = r1.S1(r11, r4, r8)     // Catch: android.database.SQLException -> L82 com.tencent.wcdb.base.WCDBException -> L84 java.lang.Exception -> L98
            goto L8e
        L82:
            r5 = move-exception
            goto L85
        L84:
            r5 = move-exception
        L85:
            java.lang.String r1 = "insinn"
            java.lang.String r0 = "com/tencent/wcdb/base/WCDBException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r9, r1, r0, r10)     // Catch: java.lang.Exception -> L98
            r12 = -1
        L8e:
            com.bytedance.im.core.report.ReportManager r1 = r7.getReportManager()     // Catch: java.lang.Exception -> L98
            com.bytedance.im.core.db.thread.DbType r0 = com.bytedance.im.core.db.thread.DbType.SINGLE     // Catch: java.lang.Exception -> L98
            r1.n3(r0, r6)     // Catch: java.lang.Exception -> L98
            goto Lcd
        L98:
            r5 = move-exception
            java.lang.String r1 = "inswchuid"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r9, r1, r0, r10)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "IMDBProxy insert, table:"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = ", nullColumnHack:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.loge(r0, r5)
            r7.i3(r5)
            com.bytedance.im.core.report.ReportManager r4 = r7.getReportManager()
            java.lang.String r1 = r7.g3(r8, r5)
            com.bytedance.im.core.db.thread.DbType r0 = com.bytedance.im.core.db.thread.DbType.SINGLE
            r4.l3(r6, r5, r1, r0)
        Lcb:
            r4 = 0
            goto Ld4
        Lcd:
            r4 = 0
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r0 < 0) goto Lcb
            r4 = 1
        Ld4:
            com.bytedance.im.core.report.ReportManager r1 = r14.getReportManager()
            java.lang.String r0 = "IMConversationCommonDao.insertConversation(Conversation)"
            r1.reportDBCost(r0, r2)
            return r4
        Lde:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.dao.conversation.IMConversationCommonDao.insertConversation(com.bytedance.im.core.model.Conversation):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.bytedance.im.core.dependency.IIMSdkDBHelper] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean] */
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getFriendConversationWithParm(ConversationInitParam conversationInitParam) throws Throwable {
        Throwable th;
        ?? LIZ;
        int count;
        int count2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ConversationLoadMetrics metrics = conversationInitParam.getMetrics();
        ICursor iCursorJ3 = null;
        if (metrics != null) {
            try {
                try {
                    metrics.begin("query_cost");
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gfri1con3wpar31", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getAllConversation ");
                    sb.append(e);
                    loge(StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDBHelper().close(iCursorJ3);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getAllConversation, count:");
                    sb2.append(arrayList.size());
                    logDbFlow(StringBuilderCache.release(sb2));
                    getDBRepairModel().i = arrayList.size();
                    return arrayList;
                }
            } catch (Throwable th2) {
                th = th2;
                getIMDBHelper().close(iCursorJ3);
                throw th;
            }
        }
        try {
            iCursorJ3 = getIMDBProxy().j3(R3(conversationInitParam), true, null);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.i.co.in.db.da.con3.imc", "gfri1con3wpar31", "java/lang/Throwable", ProfileManager.VERSION);
            if (metrics != null) {
                metrics.LIZJ = th3;
            }
        }
        try {
            StringBuilder sb3 = new StringBuilder("getAllConversation before buildConvList rowCount=");
            if (iCursorJ3 == null) {
                count = -1;
            } else {
                count = iCursorJ3.getCount();
            }
            sb3.append(count);
            logi(sb3.toString());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (metrics != null) {
                metrics.end("query_cost");
            }
            LIZ = ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext);
            try {
                if (LIZ != 0) {
                    LIZ = iCursorJ3;
                    ((BuildConvListWithFullJoinUtil) getInstance(BuildConvListWithFullJoinUtil.class)).x3(iCursorJ3, new IMConversationBuildParams(), arrayList, conversationInitParam, enableKVSplit());
                } else {
                    LIZ = iCursorJ3;
                    M3(iCursorJ3, arrayList, conversationInitParam);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StringBuilder sb4 = new StringBuilder("getAllConversation after buildConvList rowCount=");
                if (LIZ == 0) {
                    count2 = -1;
                } else {
                    count2 = LIZ.getCount();
                }
                sb4.append(count2);
                sb4.append(" resultLen=");
                sb4.append(arrayList.size());
                logi(sb4.toString());
                linkedHashMap.put("duration_build_cost", Long.valueOf(jCurrentTimeMillis3));
                linkedHashMap.put("duration_db_cost", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                getReportManager().k3(jCurrentTimeMillis, "IMConversationCommonDao.getFriendConversationWithParm(ConversationInitParam)", linkedHashMap);
                getIMDBHelper().close(LIZ);
            } catch (Exception e2) {
                e = e2;
                iCursorJ3 = LIZ;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gfri1con3wpar31", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("getAllConversation ");
                sb5.append(e);
                loge(StringBuilderCache.release(sb5));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                getIMDBHelper().close(iCursorJ3);
                StringBuilder sb22 = StringBuilderCache.get();
                sb22.append("getAllConversation, count:");
                sb22.append(arrayList.size());
                logDbFlow(StringBuilderCache.release(sb22));
                getDBRepairModel().i = arrayList.size();
                return arrayList;
            } catch (Throwable th4) {
                th = th4;
                iCursorJ3 = LIZ;
                getIMDBHelper().close(iCursorJ3);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            LIZ = iCursorJ3;
        } catch (Throwable th5) {
            th = th5;
            LIZ = iCursorJ3;
        }
        StringBuilder sb222 = StringBuilderCache.get();
        sb222.append("getAllConversation, count:");
        sb222.append(arrayList.size());
        logDbFlow(StringBuilderCache.release(sb222));
        getDBRepairModel().i = arrayList.size();
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean markDeleteConversation(final String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zExecSQL = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markDeleteConversation:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationCommonDao.markDeleteConversation");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UPDATE conversation_list SET ");
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key);
            sb2.append("='', ");
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
            sb2.append("=");
            sb2.append(1);
            sb2.append(", ");
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETE_TIME.key);
            sb2.append("=");
            sb2.append(System.currentTimeMillis());
            sb2.append(", ");
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_HAS_MORE.key);
            sb2.append("=1, ");
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_VERSION.key);
            sb2.append("=0, ");
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key);
            sb2.append("=NULL, ");
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key);
            sb2.append("=0, ");
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key);
            sb2.append("=0");
            String strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", ");
            sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX.key);
            sb3.append("=");
            sb3.append(getSPUtils().F3(str));
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(", ");
            sb4.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key);
            sb4.append("=0, ");
            sb4.append(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.key);
            sb4.append("=");
            sb4.append(IMBaseConversationDao.DBConversationColumn.COLUMN_BADGE_COUNT.key);
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease3);
            sb5.append(" WHERE ");
            sb5.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb5.append("='");
            sb5.append(str);
            sb5.append("'");
            zExecSQL = getIMDBProxy().execSQL(StringBuilderCache.release(sb5));
            if (zExecSQL) {
                s3().forceDeleteAllMsg(str);
                n3().deleteConversation(str);
                getGroupMemberHelper().i3(str);
                executeWrite("markDeleteConversationFts", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14tN
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        IMConversationCommonDao iMConversationCommonDao = this.a;
                        return Boolean.valueOf(iMConversationCommonDao.w3().delete(str));
                    }
                });
            }
        } finally {
            try {
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationCommonDao.markDeleteConversation", zExecSQL);
                getReportManager().reportDBCost("IMConversationCommonDao.markDeleteConversation(String)", jCurrentTimeMillis);
                return zExecSQL;
            } catch (Throwable th) {
            }
        }
        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationCommonDao.markDeleteConversation", zExecSQL);
        getReportManager().reportDBCost("IMConversationCommonDao.markDeleteConversation(String)", jCurrentTimeMillis);
        return zExecSQL;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean markSoftDeleteConversation(Conversation conversation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (conversation == null) {
            return false;
        }
        final String conversationId = conversation.getConversationId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markDeleteConversation:");
        sb.append(conversationId);
        logDbFlow(StringBuilderCache.release(sb));
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationCommonDao.markSoftDeleteConversation");
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, "");
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key, (Integer) 1);
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETE_TIME.key, Long.valueOf(System.currentTimeMillis()));
            String str = IMBaseConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.key;
            ConvertUtils convertUtils = getConvertUtils();
            Map<String, String> localExt = conversation.getLocalExt();
            convertUtils.getClass();
            contentValues.put(str, ConvertUtils.s3(localExt));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_HAS_MORE.key, (Integer) 1);
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_VERSION.key, (Integer) 0);
            contentValues.putNull(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key);
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX.key, Long.valueOf(conversation.getMinIndex()));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V2.key, Long.valueOf(conversation.getMinIndexV2()));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key, (Integer) 0);
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key, (Integer) 0);
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key, (Integer) 0);
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getBadgeCount()));
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId}) != -1) {
                z = true;
                p3().delete(conversationId);
                n3().deleteConversation(conversationId);
                getGroupMemberHelper().i3(conversationId);
                executeWrite("markSoftDeleteConversationFts", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14tO
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        IMConversationCommonDao iMConversationCommonDao = this.a;
                        return Boolean.valueOf(iMConversationCommonDao.w3().delete(conversationId));
                    }
                });
            }
        } finally {
            try {
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationCommonDao.markSoftDeleteConversation", z);
                getReportManager().reportDBCost("IMConversationCommonDao.markSoftDeleteConversation(Conversation)", jCurrentTimeMillis);
                return z;
            } catch (Throwable th) {
            }
        }
        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationCommonDao.markSoftDeleteConversation", z);
        getReportManager().reportDBCost("IMConversationCommonDao.markSoftDeleteConversation(Conversation)", jCurrentTimeMillis);
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getAllConversationByInboxType(int i, boolean z) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(String str, boolean z) {
        return getConversation(str, z, false);
    }

    public final boolean T3(int i, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setConversationStatus:");
            sb.append(str);
            logDbFlow(StringBuilderCache.release(sb));
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_STATUS.key, Integer.valueOf(i));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{String.valueOf(str)}) > 0) {
                z = true;
            }
        }
        getReportManager().reportDBCost("IMConversationCommonDao.setConversationStatus(String,Int)", jCurrentTimeMillis);
        return z;
    }

    public final String P3(int i, int i2) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            sb.append(L3());
            str = "conv";
        } else {
            sb.append("SELECT * FROM conversation_list WHERE ");
            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
            sb.append("=0 AND ");
            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
            sb.append("=0");
            IMBaseConversationDao.y3(sb);
            if (getFoldGroupBoxManager().g3()) {
                sb.append(" AND ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key);
                sb.append("=");
                sb.append(0);
            }
            if (getCommonUtil().l3()) {
                sb.append(" AND ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                sb.append("=");
                sb.append(0);
            }
            if (getIMClient().getOptions().enableNotDisplayConversation) {
                sb.append(" AND ");
                sb.append(H3(null));
            }
            str = "";
        }
        sb.append(K3(str));
        sb.append(" LIMIT ");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationRange(int i, int i2) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        if (getIMClient().getOptions().paginationLoad && getIMClient().isPagination()) {
            ArrayList<Conversation> arrayList = new ArrayList<>();
            try {
                try {
                    iCursorRawQuery = getIMDBProxy().rawQuery(P3(i, i2), null);
                    if (iCursorRawQuery != null) {
                        try {
                            if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
                                ((BuildConvListWithFullJoinUtil) getInstance(BuildConvListWithFullJoinUtil.class)).x3(iCursorRawQuery, new IMConversationBuildParams(), arrayList, null, enableKVSplit());
                            } else {
                                M3(iCursorRawQuery, arrayList, null);
                            }
                        } catch (Exception e) {
                            e = e;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gcon3ran", "java/lang/Exception", ProfileManager.VERSION);
                            loge("getConversationRange " + e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            IMMonitor.LIZLLL(this.imSdkContext, e);
                            getIMDBHelper().close(iCursor);
                            getReportManager().reportDBCost("IMConversationCommonDao.getConversationRange(Int,Int)", jCurrentTimeMillis);
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    }
                    getIMDBHelper().close(iCursorRawQuery);
                } catch (Throwable th2) {
                    th = th2;
                    iCursorRawQuery = iCursor;
                }
            } catch (Exception e2) {
                e = e2;
            }
            getReportManager().reportDBCost("IMConversationCommonDao.getConversationRange(Int,Int)", jCurrentTimeMillis);
            return arrayList;
        }
        logDbFlow("failed");
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean updateConversation(Conversation conversation, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        if (conversation != null && !TextUtils.isEmpty(conversation.getConversationId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateConversation:");
            sb.append(conversation.getConversationId());
            logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValuesG3 = G3(C(conversation), conversation);
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
                contentValuesG3.remove(dBConversationColumn.key);
                if (TextUtils.isEmpty(conversation.getTicket())) {
                    contentValuesG3.remove(IMBaseConversationDao.DBConversationColumn.COLUMN_COLUMN_TICKET.key);
                }
                if (conversation.getConversationShortId() <= 0) {
                    contentValuesG3.remove(IMBaseConversationDao.DBConversationColumn.COLUMN_SHORT_ID.key);
                }
                if (!z) {
                    contentValuesG3.remove(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                }
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(dBConversationColumn.key);
                sb2.append("=?");
                String strRelease = StringBuilderCache.release(sb2);
                String[] strArr = {conversation.getConversationId()};
                conversation.getLegalUid();
                if (iMDBProxy.k3(contentValuesG3, strRelease, strArr) > 0) {
                    z2 = true;
                }
                if (conversation.getCoreInfo() != null) {
                    k3().insertOrUpdate(conversation.getCoreInfo());
                }
                if (conversation.getSettingInfo() != null) {
                    p3().insertOrUpdate(conversation.getSettingInfo());
                }
                getReportManager().reportDBCost("IMConversationCommonDao.updateConversation(Conversation,Boolean)", jCurrentTimeMillis);
                return z2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "ucon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("updateConversation ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
        }
        return z2;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final boolean LJJIJIL(Conversation conversation, DbUpdateConversationParam dbUpdateConversationParam) {
        boolean z = false;
        if (conversation != null && dbUpdateConversationParam != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ContentValues contentValues = new ContentValues();
            IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
            contentValues.put(dBConversationColumn.key, conversation.getConversationId());
            if (dbUpdateConversationParam.LIZ) {
                String str = IMBaseConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.key;
                ConvertUtils convertUtils = getConvertUtils();
                Map<String, String> localExt = conversation.getLocalExt();
                convertUtils.getClass();
                contentValues.put(str, ConvertUtils.s3(localExt));
            }
            if (dbUpdateConversationParam.LIZIZ) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key, Long.valueOf(conversation.getSortOrder()));
            }
            if (dbUpdateConversationParam.LIZJ) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX.key, Long.valueOf(conversation.getLastMessageIndex()));
            }
            if (dbUpdateConversationParam.LIZLLL) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key, Long.valueOf(conversation.getUpdatedTime()));
            }
            if (dbUpdateConversationParam.LJ) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.key, conversation.getLastShowMessageUuid());
            }
            if (dbUpdateConversationParam.LJFF) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.key, Long.valueOf(conversation.getLastMessageOrderIndex()));
            }
            if (dbUpdateConversationParam.LJI) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_STATUS.key, Integer.valueOf(conversation.getStatus()));
            }
            if (dbUpdateConversationParam.LJII) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.key, conversation.getLastHintMessageUuid());
            }
            if (dbUpdateConversationParam.LJIIIIZZ) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_LAST_MSG_CREATE_TIME.key, Long.valueOf(conversation.getOrderTimestamp()));
            }
            if (dbUpdateConversationParam.LJIIIZ) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MIN_INDEX.key, Long.valueOf(conversation.getMinIndex()));
            }
            if (dbUpdateConversationParam.LJIIJ) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key, Integer.valueOf(conversation.getDeleted()));
            }
            if (dbUpdateConversationParam.LJIIJJI) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantBadgeCount()));
            }
            if (dbUpdateConversationParam.LJIIL) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()));
            }
            if (dbUpdateConversationParam.LJIILIIL) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.key, Integer.valueOf(conversation.getTotalThreadImportantUnreadBadgeCount()));
            }
            if (dbUpdateConversationParam.LJIILJJIL) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key, Long.valueOf(conversation.getUnreadCount()));
            }
            if (dbUpdateConversationParam.LJIILL) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.key, Long.valueOf(conversation.getBizUnreadCount()));
            }
            if (dbUpdateConversationParam.LJIILLIIL) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_MEMBER_COUNT.key, Integer.valueOf(conversation.getMemberCount()));
            }
            if (dbUpdateConversationParam.LJIIZILJ) {
                contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.key, Integer.valueOf(conversation.isMember() ? 1 : 0));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dBConversationColumn.key);
            sb.append("=?");
            if (getIMDBProxy().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{conversation.getConversationId()}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("IMConversationCommonDao.updateConversation(Conversation,DbUpdateConversationParam)", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBySortOrderByType(int[] iArr, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        if (getIMClient().getOptions().paginationLoad && getIMClient().isPagination()) {
            logDbFlow("sortOrder:" + j);
            ArrayList arrayList = new ArrayList();
            try {
                try {
                    String str = ("select * from conversation_list where " + IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key + "=0") + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key + "=0";
                    if (getFoldGroupBoxManager().g3()) {
                        str = str + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key + "=0";
                    }
                    if (getCommonUtil().l3()) {
                        str = str + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                    }
                    if (getIMClient().getOptions().enableNotDisplayConversation) {
                        str = str + " AND " + H3(null);
                    }
                    if (iArr != null && iArr.length > 0) {
                        str = str + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key + " IN (";
                        for (int i = 0; i < iArr.length; i++) {
                            if (i == iArr.length - 1) {
                                str = str + iArr[i] + ")";
                            } else {
                                str = str + iArr[i] + Constants.ACCEPT_TIME_SEPARATOR_SP;
                            }
                        }
                    }
                    iCursorRawQuery = getIMDBProxy().rawQuery(str + " and " + IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key + "=" + j + " order by " + IMBaseConversationDao.DBConversationColumn.COLUMN_SHORT_ID.key + " desc", null);
                    if (iCursorRawQuery != null) {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(B3(iCursorRawQuery));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gcon3bsorordbty", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getConversationBySortOrderByType " + e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMConversationCommonDao.getConversationBySortOrderByType(int[],Long)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        }
        logDbFlow("failed");
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBelowSortOrder(long j, long j2, int i) {
        return getConversationBelowSortOrder(null, j, j2, i, false);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(long j, boolean z, boolean z2) throws Throwable {
        ICursor iCursorRawQuery;
        Conversation conversation;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        conversationC3 = null;
        conversationC3 = null;
        Conversation conversationC3 = null;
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
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select * from conversation_list where ");
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_SHORT_ID.key);
                sb2.append("=?");
                String strRelease = StringBuilderCache.release(sb2);
                if (getCommonUtil().m3() && !z2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" and ");
                    sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb3.append("=");
                    sb3.append(0);
                    strRelease = StringBuilderCache.release(sb3);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{String.valueOf(j)});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                            iMConversationBuildParams.LIZIZ(z);
                            conversationC3 = C3(iCursorRawQuery, iMConversationBuildParams, null);
                        }
                    } catch (Exception e) {
                        e = e;
                        conversation = conversationC3;
                        iCursor = iCursorRawQuery;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gcon3", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getConversation ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursor);
                        return conversation;
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                getReportManager().reportDBCost("IMConversationCommonDao.getConversation(Long,Boolean,Boolean)", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return conversationC3;
            } catch (Exception e2) {
                e = e2;
                conversation = null;
            }
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = iCursor;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Pair<List<Conversation>, Boolean> LJIJ(int[] iArr, long j, int i) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAllConversationBelowSortOrder start. maxSortOrder:");
        sb.append(j);
        sb.append(", limit:");
        sb.append(i);
        logDbFlow(StringBuilderCache.release(sb));
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        boolean z = false;
        try {
            try {
                StringBuilder sb2 = new StringBuilder("select * from conversation_list");
                sb2.append(" where ");
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                sb2.append("=");
                sb2.append(0);
                if (iArr != null && iArr.length > 0) {
                    sb2.append(" and ");
                    sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                    sb2.append(" IN (");
                    for (int i2 = 0; i2 < iArr.length; i2++) {
                        if (i2 == iArr.length - 1) {
                            sb2.append(iArr[i2]);
                            sb2.append(")");
                        } else {
                            sb2.append(iArr[i2]);
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                }
                sb2.append(" and ");
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key);
                sb2.append(" < ");
                sb2.append(j);
                sb2.append(J3());
                sb2.append(" limit ");
                sb2.append(i);
                iCursorRawQuery = getIMDBProxy().rawQuery(sb2.toString(), null);
                if (iCursorRawQuery != null) {
                    try {
                        IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                        iMConversationBuildParams.fullInfo = false;
                        iMConversationBuildParams.buildNeedMember = false;
                        iMConversationBuildParams.buildNeedLastMsg = false;
                        iMConversationBuildParams.buildNeedSortOrderMsg = false;
                        iMConversationBuildParams.buildNeedCore = true;
                        iMConversationBuildParams.buildNeedSetting = false;
                        iMConversationBuildParams.buildNeedUnreadSelfMentionedMsg = false;
                        iMConversationBuildParams.buildNeedKv = false;
                        iMConversationBuildParams.LIZ = false;
                        iMConversationBuildParams.LIZIZ = false;
                        D3(iCursorRawQuery, iMConversationBuildParams, arrayList, null, false);
                        z = true;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "getAllConversationBelowSortOrder", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getAllConversationBelowSortOrder ");
                        sb3.append(e);
                        loge(StringBuilderCache.release(sb3));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        logd("getAllConversationBelowSortOrder end. resultLen=" + arrayList.size() + " costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                        getReportManager().reportDBCost("getAllConversationBelowSortOrder", jCurrentTimeMillis);
                        return new Pair<>(arrayList, Boolean.valueOf(z));
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                getIMDBHelper().close(iCursorRawQuery);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        logd("getAllConversationBelowSortOrder end. resultLen=" + arrayList.size() + " costTime=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        getReportManager().reportDBCost("getAllConversationBelowSortOrder", jCurrentTimeMillis);
        return new Pair<>(arrayList, Boolean.valueOf(z));
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final Conversation getConversation(String str, boolean z, boolean z2) throws Throwable {
        Conversation conversation;
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        conversationC3 = null;
        conversationC3 = null;
        Conversation conversationC3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConversation, cid:");
        sb.append(str);
        sb.append(", fullInfo:");
        sb.append(z);
        logDbFlow(StringBuilderCache.release(sb));
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select * from conversation_list where ");
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb2.append("=?");
                String strRelease = StringBuilderCache.release(sb2);
                if (getCommonUtil().l3() && !z2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" and ");
                    sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb3.append("=");
                    sb3.append(0);
                    strRelease = StringBuilderCache.release(sb3);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{str});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                            iMConversationBuildParams.LIZIZ(z);
                            conversationC3 = C3(iCursorRawQuery, iMConversationBuildParams, null);
                        }
                    } catch (Exception e) {
                        e = e;
                        conversation = conversationC3;
                        iCursor = iCursorRawQuery;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gcon3", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getConversation ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursor);
                        return conversation;
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                getReportManager().reportDBCost("IMConversationCommonDao.getConversation(String,Boolean,Boolean)", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return conversationC3;
            } catch (Throwable th2) {
                th = th2;
                iCursorRawQuery = null;
            }
        } catch (Exception e2) {
            e = e2;
            conversation = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final QueryConversationResultBean getConversationFromIdListAsync(List<String> list, long j, int i) throws Throwable {
        ICursor iCursorRawQuery;
        Conversation conversation;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long sortOrder = Long.MAX_VALUE;
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            ArrayList<Conversation> arrayList = new ArrayList<>();
            ArrayList arrayList2 = new ArrayList();
            for (String str : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("'");
                sb.append(str);
                sb.append("'");
                arrayList2.add(StringBuilderCache.release(sb));
                if (arrayList2.size() > 100) {
                    break;
                }
            }
            ICursor iCursor = null;
            try {
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("select * from conversation_list where ");
                    sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                    sb2.append(" in (");
                    sb2.append(C491901p4.LIZ(arrayList2));
                    sb2.append(")");
                    String strRelease = StringBuilderCache.release(sb2);
                    if (getCommonUtil().l3()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append(" and ");
                        sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                        sb3.append("=");
                        sb3.append(0);
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(" and ");
                    IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
                    sb4.append(dBConversationColumn.key);
                    sb4.append(" < ");
                    sb4.append(j);
                    String strRelease2 = StringBuilderCache.release(sb4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease2);
                    sb5.append(" order by ");
                    sb5.append(dBConversationColumn.key);
                    sb5.append(" desc ");
                    String strRelease3 = StringBuilderCache.release(sb5);
                    if (i > 0) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strRelease3);
                        sb6.append(" limit ");
                        sb6.append(i);
                        strRelease3 = StringBuilderCache.release(sb6);
                    }
                    iCursorRawQuery = getIMDBProxy().rawQuery(strRelease3, new String[0]);
                    if (iCursorRawQuery != null) {
                        try {
                            IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                            iMConversationBuildParams.LIZIZ(true);
                            D3(iCursorRawQuery, iMConversationBuildParams, arrayList, new ConversationInitParam(true, null, 0), false);
                        } catch (Exception e) {
                            e = e;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gcon3fidlias", "java/lang/Exception", ProfileManager.VERSION);
                            loge("getConversation ", e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            IMMonitor.LIZLLL(this.imSdkContext, e);
                            getIMDBHelper().close(iCursor);
                            return new QueryConversationResultBean(arrayList, z, sortOrder);
                        } catch (Throwable th) {
                            th = th;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    }
                    if (arrayList.size() == i) {
                        z = true;
                    }
                    if (!arrayList.isEmpty() && (conversation = arrayList.get(arrayList.size() - 1)) != null) {
                        sortOrder = conversation.getSortOrder();
                    }
                    getReportManager().reportDBCost("IMConversationCommonDao.getConversationFromIdListAsync(List,Long,Int)", jCurrentTimeMillis);
                    getIMDBHelper().close(iCursorRawQuery);
                } catch (Throwable th2) {
                    th = th2;
                    iCursorRawQuery = null;
                }
            } catch (Exception e2) {
                e = e2;
            }
            return new QueryConversationResultBean(arrayList, z, sortOrder);
        }
        return new QueryConversationResultBean(new ArrayList(), false, Long.MAX_VALUE);
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getMuteConversations(long j, long j2, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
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
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append(" = B.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.key);
                sb.append(" AND B.");
                sb.append(IIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.key);
                sb.append(" = 1 AND A.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=0 AND A.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
                sb.append("=0");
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
                sb.append(" AND A.");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
                sb.append(dBConversationColumn.key);
                sb.append(" >= ");
                sb.append(j2);
                sb.append(" AND A.");
                sb.append(dBConversationColumn.key);
                sb.append(" < ");
                sb.append(j);
                sb.append(K3("A"));
                if (i > 0) {
                    sb.append(" LIMIT ");
                    sb.append(i);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                E3(iCursorRawQuery, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gmutcon16", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMuteConversations " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationCommonDao.getMuteConversations(Long,Long,Int)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getGroupListByCoreExt(String str, String str2, int i, int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getGroupListByCoreExt");
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT conversation.*, core.");
                IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT;
                sb.append(dBConversationCoreColumn.key);
                sb.append(" FROM conversation_list AS conversation INNER JOIN conversation_core AS core WHERE conversation.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append("=core.");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
                sb.append(" AND conversation.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                sb.append("=");
                sb.append(IMEnum.ConversationType.GROUP_CHAT);
                String string = sb.toString();
                if (getCommonUtil().l3()) {
                    string = string + " AND " + IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key + "=0";
                }
                iCursorRawQuery = getIMDBProxy().rawQuery("SELECT * FROM (" + (string + J3() + " LIMIT " + i) + ") WHERE " + dBConversationCoreColumn.key + " LIKE '%\"" + str + "\":\"" + str2 + "\"%' LIMIT " + i2, null);
                if (iCursorRawQuery != null) {
                    E3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "ggrlibcorext1", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConversationList " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationCommonDao.getGroupListByCoreExt(String,String,Int,Int)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final QueryConversationResultBean getGroupListByCoreExtAsync(String str, String str2, long j, int i) throws Throwable {
        ICursor iCursorRawQuery;
        long sortOrder;
        Conversation conversation;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("getGroupListByCoreExt");
        ArrayList<Conversation> arrayList = new ArrayList<>();
        ICursor iCursor = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT conversation.*, core.");
            IIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT;
            sb.append(dBConversationCoreColumn.key);
            sb.append(" FROM ");
            sb.append("conversation_list");
            sb.append(" AS conversation INNER JOIN ");
            sb.append("conversation_core");
            sb.append(" AS core ON conversation.");
            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb.append("=core.");
            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
            sb.append(" WHERE conversation.");
            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
            sb.append("=");
            sb.append(IMEnum.ConversationType.GROUP_CHAT);
            String strRelease = StringBuilderCache.release(sb);
            boolean z = false;
            if (getCommonUtil().l3()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" AND conversation.");
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                sb2.append("=");
                sb2.append(0);
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(" AND conversation.");
            sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key);
            sb3.append(" < ");
            sb3.append(j);
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(" AND core.");
            sb4.append(dBConversationCoreColumn.key);
            sb4.append(" LIKE '%\"");
            sb4.append(str);
            sb4.append("\":\"");
            sb4.append(str2);
            sb4.append("%\"%'");
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease3);
            sb5.append(K3("conversation"));
            sb5.append(" LIMIT ");
            sb5.append(i);
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb5), null);
            if (iCursorRawQuery != null) {
                try {
                    try {
                        E3(iCursorRawQuery, arrayList);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "ggrlibcorext1as", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("getConversationList ");
                        sb6.append(e);
                        loge(StringBuilderCache.release(sb6));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDBHelper().close(iCursor);
                    throw th;
                }
            }
            if (arrayList.size() == i) {
                z = true;
            }
            if (arrayList.size() > 0 && (conversation = arrayList.get(arrayList.size() - 1)) != null) {
                sortOrder = conversation.getSortOrder();
            } else {
                sortOrder = Long.MAX_VALUE;
            }
            QueryConversationResultBean queryConversationResultBean = new QueryConversationResultBean(arrayList, z, sortOrder);
            getReportManager().reportDBCost("IMConversationCommonDao.getGroupListByCoreExtAsync(String,String,Long,Int)", jCurrentTimeMillis);
            getIMDBHelper().close(iCursorRawQuery);
            return queryConversationResultBean;
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDBHelper().close(iCursor);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationCommonDao
    public final List<Conversation> getConversationBelowSortOrder(int[] iArr, long j, long j2, int i, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        if (getIMClient().getOptions().paginationLoad && getIMClient().isPagination()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("maxSortOrder:");
            sb.append(j);
            sb.append(", minSortOrder:");
            sb.append(j2);
            sb.append(", limit:");
            sb.append(i);
            logDbFlow(StringBuilderCache.release(sb));
            ArrayList<Conversation> arrayList = new ArrayList<>();
            try {
                try {
                    iCursorRawQuery = getIMDBProxy().rawQuery(O3(iArr, j, j2, i, z), null);
                    if (iCursorRawQuery != null) {
                        try {
                            if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
                                ((BuildConvListWithFullJoinUtil) getInstance(BuildConvListWithFullJoinUtil.class)).x3(iCursorRawQuery, new IMConversationBuildParams(), arrayList, null, enableKVSplit());
                            } else {
                                M3(iCursorRawQuery, arrayList, null);
                            }
                        } catch (Exception e) {
                            e = e;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc", "gcon3belsorord", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("getConversationBelowSortOrder ");
                            sb2.append(e);
                            loge(StringBuilderCache.release(sb2));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            IMMonitor.LIZLLL(this.imSdkContext, e);
                            getIMDBHelper().close(iCursor);
                            getReportManager().reportDBCost("IMConversationCommonDao.getConversationBelowSortOrder(int[],Long,Long,Int,Boolean)", jCurrentTimeMillis);
                            return arrayList;
                        } catch (Throwable th) {
                            th = th;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    }
                    getIMDBHelper().close(iCursorRawQuery);
                } catch (Exception e2) {
                    e = e2;
                }
                getReportManager().reportDBCost("IMConversationCommonDao.getConversationBelowSortOrder(int[],Long,Long,Int,Boolean)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                iCursorRawQuery = iCursor;
            }
        } else {
            logDbFlow("failed");
            return null;
        }
    }

    public final String O3(int[] iArr, long j, long j2, int i, boolean z) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            sb.append(L3());
            str = "conv";
        } else {
            sb.append("SELECT * FROM conversation_list WHERE ");
            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
            sb.append("=0 AND ");
            sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.key);
            sb.append("=0");
            IMBaseConversationDao.y3(sb);
            if (getFoldGroupBoxManager().g3()) {
                sb.append(" AND ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.key);
                sb.append("=");
                sb.append(0);
            }
            if (getCommonUtil().l3()) {
                sb.append(" AND ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                sb.append("=");
                sb.append(0);
            }
            if (z) {
                sb.append(" AND ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key);
                sb.append(">0");
            }
            if (getIMClient().getOptions().enableNotDisplayConversation) {
                sb.append(" AND ");
                sb.append(H3(null));
            }
            str = "";
        }
        if (z) {
            sb.append(" AND ");
            sb.append(A3(IMBaseConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.key, str));
            sb.append(">0");
        }
        if (iArr != null && iArr.length > 0) {
            sb.append(" AND ");
            sb.append(A3(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key, str));
            sb.append(" IN (");
            for (int i2 = 0; i2 < iArr.length; i2++) {
                if (i2 == iArr.length - 1) {
                    sb.append(iArr[i2]);
                    sb.append(")");
                } else {
                    sb.append(iArr[i2]);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        sb.append(" AND ");
        sb.append(A3(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key, str));
        sb.append(" BETWEEN ");
        sb.append(j2);
        sb.append(" AND ");
        sb.append(j);
        sb.append(K3(str));
        sb.append(" LIMIT ");
        sb.append(i);
        return sb.toString();
    }
}
