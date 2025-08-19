package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import X.C20450614tR;
import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.ICondition;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberDao;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.Participant;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMConversationSubInfoDao;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes37.dex */
public final class IMConversationMemberDao extends AbsDaoProvider implements IIMConversationMemberDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final Map<String, Map<String, Member>> LJIIIZ(Map<String, List<String>> map) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final int getConversationMemberCount(String str) {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final int getMemberCount() {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMConversationMemberDao.CC.$default$getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final String[] getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create index MEMBER_CONVERSATION_INDEX on participant(");
        sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        sb.append(")");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create index USER_ID_INDEX on participant(");
        sb2.append(DBParticipantColumn.COLUMN_USER_ID.key);
        sb2.append(")");
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2)};
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final void deleteClosedSubConvMembers() {
        logDbFlow("IMConversationMemberDao deleteClosedSubConvMembers ");
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DELETE FROM participant WHERE ");
        sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        sb.append(" IN (SELECT ");
        sb.append(IMConversationSubInfoDao.DBSubConversationColumn.COLUMN_CONVERSATION_ID.key);
        sb.append(" FROM ");
        sb.append("conversation_sub_info");
        sb.append(" WHERE ");
        sb.append(IMConversationSubInfoDao.DBSubConversationColumn.COLUMN_STATUS.key);
        sb.append("=");
        sb.append(1);
        sb.append(")");
        iMDBProxy.execSQL(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS participant(");
        for (DBParticipantColumn dBParticipantColumn : DBParticipantColumn.values()) {
            sb.append(dBParticipantColumn.key);
            sb.append(" ");
            sb.append(dBParticipantColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    public IMConversationMemberDao(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final boolean deleteConversation(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMConversationMemberDao deleteConversation, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        sb2.append("=?");
        return iMDBProxy.delete("participant", StringBuilderCache.release(sb2), new String[]{str});
    }

    public final ContentValues r3(Member member) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBParticipantColumn.COLUMN_USER_ID.key, Long.valueOf(member.getUid()));
        contentValues.put(DBParticipantColumn.COLUMN_ALIAS.key, member.getAlias());
        contentValues.put(DBParticipantColumn.COLUMN_CONVERSATION_ID.key, member.getConversationId());
        contentValues.put(DBParticipantColumn.COLUMN_ROLE.key, Integer.valueOf(member.getRole()));
        contentValues.put(DBParticipantColumn.COLUMN_SORT_ORDER.key, Long.valueOf(member.getSortOrder()));
        contentValues.put(DBParticipantColumn.COLUMN_SEC_UID.key, member.getSecUid());
        contentValues.put(DBParticipantColumn.COLUMN_SILENT.key, Integer.valueOf(member.getSilent()));
        contentValues.put(DBParticipantColumn.COLUMN_SILENT_TIME.key, Long.valueOf(member.getSilentUtilTime()));
        contentValues.put(DBParticipantColumn.COLUMN_BIZ_ROLE.key, member.getBizRole());
        return contentValues;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Member> getGroupManagerList(String str) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        logDbFlow("IMConversationMemberDao getGroupManagerList");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from participant where ");
                sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? and ");
                sb.append(DBParticipantColumn.COLUMN_ROLE.key);
                sb.append(" in (");
                sb.append(GroupRole.OWNER.getValue());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(GroupRole.MANAGER.getValue());
                sb.append(") order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    arrayList.add(s3(iCursorRawQuery));
                }
                getReportManager().reportDBCost("getGroupManagerList", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "ggrmanli", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationMemberDao getGroupManagerList", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final long getLargestOrder(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMConversationMemberDao getLargestOrder, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("select * from participant where ");
        sb2.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        sb2.append("=? order by ");
        DBParticipantColumn dBParticipantColumn = DBParticipantColumn.COLUMN_SORT_ORDER;
        sb2.append(dBParticipantColumn.key);
        sb2.append(" desc limit 1");
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    return iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBParticipantColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "glar2ord", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMConversationMemberDao getLargestOrder", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            return 0L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Long> getMemberId(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from participant where ");
                sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                int columnIndex = -1;
                while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    if (columnIndex < 0) {
                        columnIndex = iCursorRawQuery.getColumnIndex(DBParticipantColumn.COLUMN_USER_ID.key);
                    }
                    arrayList.add(Long.valueOf(iCursorRawQuery.getLong(columnIndex)));
                }
                getReportManager().reportDBCost("getMemberId", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "gmem1id", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationMemberDao getMemberId", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final Pair<HashMap<Long, Member>, List<Member>> getMemberMap(String str) {
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(Collections.emptyMap(), new ArrayList());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from participant where ");
                sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        Member memberS3 = s3(iCursorRawQuery);
                        arrayList.add(memberS3);
                        map.put(Long.valueOf(memberS3.getUid()), memberS3);
                    }
                }
                getReportManager().reportDBCost("getMemberMap", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "gmem1ma", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMemberMap", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            return new Pair<>(map, arrayList);
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final Map<String, List<Member>> getMembersMap(List<String> list) {
        if (list.size() <= 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        int i = getOptimizeConvListPullConfig().batchQueryEnableAndQueryLimit;
        String str = "select * from participant where " + DBParticipantColumn.COLUMN_CONVERSATION_ID.key + " in (";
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
                sb.append("') order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                try {
                    try {
                        iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                        u3(iCursorRawQuery, map);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "gmem4ma", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationMemberDao getMembersMap", e);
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
        getReportManager().reportDBCost("getMembersMap", jCurrentTimeMillis);
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Member> queryGroupMembersByUid(List<String> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryMembersByUid, uidList:");
            sb.append(list);
            logDbFlow(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<Member> listEmptyList = Collections.emptyList();
            ICursor iCursorRawQuery = null;
            try {
                try {
                    IIMDBProxy iMDBProxy = getIMDBProxy();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("select * from participant where ");
                    sb2.append(DBParticipantColumn.COLUMN_USER_ID.key);
                    sb2.append(" in (");
                    sb2.append(getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb2.append(')');
                    iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), null);
                    if (iCursorRawQuery != null) {
                        listEmptyList = t3(iCursorRawQuery, new C20450614tR(iCursorRawQuery.getColumnIndex(DBParticipantColumn.COLUMN_CONVERSATION_ID.key)));
                    }
                    getReportManager().reportDBCost("queryMembersByUid", jCurrentTimeMillis);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "qgrmem4buid", "java/lang/Exception", ProfileManager.VERSION);
                    loge("queryMembersByUid", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
                return listEmptyList;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        return Collections.emptyList();
    }

    public final Member s3(ICursor iCursor) {
        Member member = new Member();
        member.setAlias(iCursor.getString(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ALIAS.key)));
        member.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_CONVERSATION_ID.key)));
        member.setRole(iCursor.getInt(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ROLE.key)));
        member.setSortOrder(iCursor.getInt(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SORT_ORDER.key)));
        member.setUid(iCursor.getLong(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_USER_ID.key)));
        member.setSecUid(iCursor.getString(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SEC_UID.key)));
        member.setSilent(iCursor.getInt(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT.key)));
        member.setSilentUtilTime(iCursor.getLong(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT_TIME.key)));
        member.setBizRole(iCursor.getString(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_BIZ_ROLE.key)));
        return member;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final Map<String, List<Long>> getMemberIdMap(List<String> list) {
        if (list.size() <= 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        int i = getOptimizeConvListPullConfig().batchQueryEnableAndQueryLimit;
        String str = "select * from participant where " + DBParticipantColumn.COLUMN_CONVERSATION_ID.key + " in (";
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
                sb.append("') order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                try {
                    try {
                        iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                        if (iCursorRawQuery != null) {
                            int columnIndex = iCursorRawQuery.getColumnIndex(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                            int columnIndex2 = iCursorRawQuery.getColumnIndex(DBParticipantColumn.COLUMN_USER_ID.key);
                            while (iCursorRawQuery.moveToNext()) {
                                String string = iCursorRawQuery.getString(columnIndex);
                                List arrayList = (List) map.get(string);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    map.put(string, arrayList);
                                }
                                arrayList.add(Long.valueOf(iCursorRawQuery.getLong(columnIndex2)));
                            }
                        }
                        getIMDBHelper().close(iCursorRawQuery);
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "gmem1idma", "java/lang/Exception", ProfileManager.VERSION);
                    try {
                        loge("IMConversationMemberDao getMemberIdMap", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBHelper().close(iCursorRawQuery);
                    } catch (Throwable th2) {
                        th = th2;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                }
                sb = new StringBuilder(str);
                i2 = 0;
            }
        }
        getReportManager().reportDBCost("getMemberIdMap", jCurrentTimeMillis);
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Member> getMemberList(String str) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from participant where ");
                sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    arrayList.add(s3(iCursorRawQuery));
                }
                getReportManager().reportDBCost("getMemberList", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "gmem1li", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationMemberDao getMemberList", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Long> getNeedDeleteMemberList(List<Long> list, List<Member> list2) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list2.size(); i++) {
            hashSet.add(Long.valueOf(list2.get(i).getUid()));
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!hashSet.contains(list.get(i2))) {
                arrayList.add(list.get(i2));
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final int removeMemberNoTrans(String str, List<Long> list) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return 0;
        }
        int i = 0;
        for (Long l : list) {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBParticipantColumn.COLUMN_USER_ID.key);
            sb.append("=?");
            if (iMDBProxy.delete("participant", StringBuilderCache.release(sb), new String[]{str, String.valueOf(l)})) {
                i++;
            }
        }
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Member> getMemberList(String str, List<Long> list) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from participant where ");
                sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? and ");
                sb.append(DBParticipantColumn.COLUMN_USER_ID.key);
                sb.append(" in (");
                sb.append(getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
                sb.append(") order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    arrayList.add(s3(iCursorRawQuery));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMConversationMemberDao getMemberList by ids, result:");
                sb2.append(arrayList.size());
                logDbFlow(StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "gmem1li", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationMemberDao getMemberList", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final Member queryMember(String str, String str2) throws Throwable {
        Member member;
        ICursor iCursor = null;
        memberS3 = null;
        Member memberS3 = null;
        iCursor = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMConversationMemberDao queryMember, cid:");
        sb.append(str);
        sb.append(", uid:");
        sb.append(str2);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select * from participant where ");
                sb2.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb2.append("=?  and ");
                sb2.append(DBParticipantColumn.COLUMN_USER_ID.key);
                sb2.append("=?");
                ICursor iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), new String[]{str, str2});
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        try {
                            memberS3 = s3(iCursorRawQuery);
                        } catch (Exception e) {
                            e = e;
                            member = memberS3;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "qmem1", "java/lang/Exception", ProfileManager.VERSION);
                            loge("IMConversationMemberDao queryMember", e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            getIMMonitor().monitorException2(getSdkContext(), e);
                            getIMDBHelper().close(iCursor);
                            return member;
                        } catch (Throwable th) {
                            th = th;
                            iCursor = iCursorRawQuery;
                            getIMDBHelper().close(iCursor);
                            throw th;
                        }
                    }
                }
                getReportManager().reportDBCost("queryMember", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return memberS3;
            } catch (Exception e2) {
                e = e2;
                member = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final int removeMember(String str, List<Long> list) {
        int i;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return 0;
        }
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            try {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationMemberDao.removeMember(String,List)");
                i = 0;
                for (Long l : list) {
                    try {
                        IIMDBProxy iMDBProxy = getIMDBProxy();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                        sb.append("=? AND ");
                        sb.append(DBParticipantColumn.COLUMN_USER_ID.key);
                        sb.append("=?");
                        if (iMDBProxy.delete("participant", StringBuilderCache.release(sb), new String[]{str, String.valueOf(l)})) {
                            i++;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "remmem1", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationMemberDao removeMember", e);
                        return i;
                    }
                }
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.removeMember(String,List)", true);
                return i;
            } catch (Exception e2) {
                e = e2;
                i = 0;
            }
        } finally {
            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.removeMember(String,List)", false);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final int removeMemberOpt(String str, List<Participant> list) {
        int i;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return 0;
        }
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            try {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationMemberDao.removeMemberOpt(String,List)");
                i = 0;
                for (Participant participant : list) {
                    try {
                        IIMDBProxy iMDBProxy = getIMDBProxy();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                        sb.append("=? AND ");
                        sb.append(DBParticipantColumn.COLUMN_USER_ID.key);
                        sb.append("=?");
                        if (iMDBProxy.delete("participant", StringBuilderCache.release(sb), new String[]{str, String.valueOf(participant.user_id)})) {
                            i++;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "remmem1opt", "java/lang/Exception", ProfileManager.VERSION);
                        loge("removeMember", e);
                        return i;
                    }
                }
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.removeMemberOpt(String,List)", true);
                return i;
            } finally {
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.removeMemberOpt(String,List)", false);
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
    }

    public final List<Member> t3(ICursor iCursor, ICondition iCondition) {
        int columnIndex = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ALIAS.key);
        int columnIndex2 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        int columnIndex3 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ROLE.key);
        int columnIndex4 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SORT_ORDER.key);
        int columnIndex5 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_USER_ID.key);
        int columnIndex6 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SEC_UID.key);
        int columnIndex7 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT.key);
        int columnIndex8 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT_TIME.key);
        ArrayList arrayList = new ArrayList();
        while (iCursor.moveToNext()) {
            if (((C20450614tR) iCondition).check(iCursor)) {
                Member member = new Member();
                String string = iCursor.getString(columnIndex2);
                member.setAlias(iCursor.getString(columnIndex));
                member.setConversationId(string);
                member.setRole(iCursor.getInt(columnIndex3));
                member.setSortOrder(iCursor.getInt(columnIndex4));
                member.setUid(iCursor.getLong(columnIndex5));
                member.setSecUid(iCursor.getString(columnIndex6));
                member.setSilent(iCursor.getInt(columnIndex7));
                member.setSilentUtilTime(iCursor.getLong(columnIndex8));
                arrayList.add(member);
            }
        }
        return arrayList;
    }

    public final void u3(ICursor iCursor, Map<String, List<Member>> map) {
        if (iCursor == null) {
            return;
        }
        int columnIndex = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ALIAS.key);
        int columnIndex2 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        int columnIndex3 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ROLE.key);
        int columnIndex4 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SORT_ORDER.key);
        int columnIndex5 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_USER_ID.key);
        int columnIndex6 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SEC_UID.key);
        int columnIndex7 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT.key);
        int columnIndex8 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT_TIME.key);
        int columnIndex9 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_BIZ_ROLE.key);
        while (iCursor.moveToNext()) {
            Member member = new Member();
            String string = iCursor.getString(columnIndex2);
            member.setAlias(iCursor.getString(columnIndex));
            member.setConversationId(string);
            member.setRole(iCursor.getInt(columnIndex3));
            member.setSortOrder(iCursor.getInt(columnIndex4));
            member.setUid(iCursor.getLong(columnIndex5));
            member.setSecUid(iCursor.getString(columnIndex6));
            member.setSilent(iCursor.getInt(columnIndex7));
            member.setSilentUtilTime(iCursor.getLong(columnIndex8));
            member.setBizRole(iCursor.getString(columnIndex9));
            HashMap map2 = (HashMap) map;
            List arrayList = (List) map2.get(string);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map2.put(string, arrayList);
            }
            arrayList.add(member);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final LongSparseArray<Member> getMemberMap(String str, List<Long> list) {
        if (TextUtils.isEmpty(str)) {
            return new LongSparseArray<>();
        }
        LongSparseArray<Member> longSparseArray = new LongSparseArray<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from participant where ");
                sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? and ");
                sb.append(DBParticipantColumn.COLUMN_USER_ID.key);
                sb.append(" in (");
                sb.append(getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
                sb.append(") order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                    Member memberS3 = s3(iCursorRawQuery);
                    longSparseArray.put(memberS3.getUid(), memberS3);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("result:");
                sb2.append(longSparseArray.size());
                logDbFlow(StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "gmem1ma", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMemberMap", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return longSparseArray;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final boolean insertOrUpdateMemberNoTrans(String str, int i, List<Member> list) {
        if (TextUtils.isEmpty(str) || list == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMConversationMemberDao insertOrUpdateMemberNoTrans, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (Member member : list) {
            if (member != null) {
                ContentValues contentValues = new ContentValues();
                contentValues.put(DBParticipantColumn.COLUMN_SORT_ORDER.key, Long.valueOf(member.getSortOrder()));
                contentValues.put(DBParticipantColumn.COLUMN_ROLE.key, Integer.valueOf(member.getRole()));
                contentValues.put(DBParticipantColumn.COLUMN_ALIAS.key, member.getAlias());
                contentValues.put(DBParticipantColumn.COLUMN_SEC_UID.key, member.getSecUid());
                contentValues.put(DBParticipantColumn.COLUMN_SILENT.key, Integer.valueOf(member.getSilent()));
                contentValues.put(DBParticipantColumn.COLUMN_SILENT_TIME.key, Long.valueOf(member.getSilentUtilTime()));
                contentValues.put(DBParticipantColumn.COLUMN_BIZ_ROLE.key, member.getBizRole());
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(DBParticipantColumn.COLUMN_USER_ID.key);
                sb2.append("=? AND ");
                sb2.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb2.append("=?");
                if (iMDBProxy.update("participant", contentValues, StringBuilderCache.release(sb2), new String[]{String.valueOf(member.getUid()), str}) <= 0) {
                    member.setConversationType(i);
                    arrayList.add(member);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            getIMDBProxy().insert("participant", null, r3((Member) it.next()));
        }
        getReportManager().reportDBCost("insertOrUpdateMemberNoTrans", jCurrentTimeMillis);
        getObserverUtils().onInsertOrUpdate(list, i);
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final boolean insertOrUpdateMember(String str, int i, List<Member> list) throws Throwable {
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        boolean z;
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMConversationMemberDao insertOrUpdateMember, cid:");
            sb.append(str);
            logDbFlow(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            try {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationMemberDao.insertOrUpdateMember(String,List)");
            } catch (Exception e) {
                e = e;
                iSQLiteDatabaseStartTransaction = null;
            } catch (Throwable th) {
                th = th;
                iSQLiteDatabaseStartTransaction = null;
            }
            try {
                for (Member member : list) {
                    if (member != null) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(DBParticipantColumn.COLUMN_SORT_ORDER.key, Long.valueOf(member.getSortOrder()));
                        contentValues.put(DBParticipantColumn.COLUMN_ROLE.key, Integer.valueOf(member.getRole()));
                        contentValues.put(DBParticipantColumn.COLUMN_ALIAS.key, member.getAlias());
                        contentValues.put(DBParticipantColumn.COLUMN_SEC_UID.key, member.getSecUid());
                        contentValues.put(DBParticipantColumn.COLUMN_SILENT.key, Integer.valueOf(member.getSilent()));
                        contentValues.put(DBParticipantColumn.COLUMN_SILENT_TIME.key, Long.valueOf(member.getSilentUtilTime()));
                        contentValues.put(DBParticipantColumn.COLUMN_BIZ_ROLE.key, member.getBizRole());
                        IIMDBProxy iMDBProxy = getIMDBProxy();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(DBParticipantColumn.COLUMN_USER_ID.key);
                        sb2.append("=? AND ");
                        sb2.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                        sb2.append("=?");
                        if (iMDBProxy.update("participant", contentValues, StringBuilderCache.release(sb2), new String[]{String.valueOf(member.getUid()), str}) <= 0) {
                            member.setConversationType(i);
                            arrayList.add(member);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    getIMDBProxy().insert("participant", null, r3((Member) it.next()));
                }
                try {
                    getReportManager().reportDBCost("insertOrUpdateMember", jCurrentTimeMillis);
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", true);
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    try {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "insorumem1", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationMemberDao", e);
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                        getObserverUtils().onInsertOrUpdate(list, i);
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                z = false;
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "insorumem1", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationMemberDao", e);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                getObserverUtils().onInsertOrUpdate(list, i);
                return true;
            } catch (Throwable th4) {
                th = th4;
                z = false;
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                throw th;
            }
            getObserverUtils().onInsertOrUpdate(list, i);
            return true;
        }
        return false;
    }

    public enum DBParticipantColumn {
        COLUMN_USER_ID("user_id", "INTEGER NOT NULL"),
        COLUMN_SORT_ORDER("sort_order", "INTEGER"),
        COLUMN_ROLE("role", "INTEGER"),
        COLUMN_CONVERSATION_ID("conversation_id", "TEXT"),
        COLUMN_ALIAS(MiPushMessage.KEY_ALIAS, "TEXT"),
        COLUMN_SEC_UID("sec_uid", "TEXT"),
        COLUMN_SILENT("silent", "INTEGER"),
        COLUMN_SILENT_TIME("silent_time", "INTEGER"),
        COLUMN_BIZ_ROLE("biz_role", "TEXT");

        public String key;
        public String type;

        DBParticipantColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final boolean insertOrUpdateMember(String str, int i, List<Member> list, Map<Long, Member> map) throws Throwable {
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        boolean z;
        Member member;
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(str);
            logDbFlow(StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            try {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationMemberDao.insertOrUpdateMember(String,List)");
                try {
                    for (Member member2 : list) {
                        if (member2 != null) {
                            ContentValues contentValues = new ContentValues();
                            if (groupMemberOpt()) {
                                if (map == null) {
                                    member = null;
                                } else {
                                    member = map.get(Long.valueOf(member2.getUid()));
                                }
                                if (member2.absolutelyEqual(member)) {
                                }
                            }
                            contentValues.put(DBParticipantColumn.COLUMN_SORT_ORDER.key, Long.valueOf(member2.getSortOrder()));
                            contentValues.put(DBParticipantColumn.COLUMN_ROLE.key, Integer.valueOf(member2.getRole()));
                            contentValues.put(DBParticipantColumn.COLUMN_ALIAS.key, member2.getAlias());
                            contentValues.put(DBParticipantColumn.COLUMN_SEC_UID.key, member2.getSecUid());
                            contentValues.put(DBParticipantColumn.COLUMN_SILENT.key, Integer.valueOf(member2.getSilent()));
                            contentValues.put(DBParticipantColumn.COLUMN_SILENT_TIME.key, Long.valueOf(member2.getSilentUtilTime()));
                            IIMDBProxy iMDBProxy = getIMDBProxy();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(DBParticipantColumn.COLUMN_USER_ID.key);
                            sb2.append("=? AND ");
                            sb2.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                            sb2.append("=?");
                            if (iMDBProxy.update("participant", contentValues, StringBuilderCache.release(sb2), new String[]{String.valueOf(member2.getUid()), str}) <= 0) {
                                member2.setConversationType(i);
                                arrayList.add(member2);
                            }
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        getIMDBProxy().insert("participant", null, r3((Member) it.next()));
                    }
                } catch (Exception e) {
                    e = e;
                    z = false;
                    try {
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "insorumem1", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationMemberDao", e);
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                        getObserverUtils().onInsertOrUpdate(list, i);
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                    throw th;
                }
                try {
                    getReportManager().reportDBCost("insertOrUpdateMember", jCurrentTimeMillis);
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", true);
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imc1", "insorumem1", "java/lang/Exception", ProfileManager.VERSION);
                    loge("IMConversationMemberDao", e);
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                    getObserverUtils().onInsertOrUpdate(list, i);
                    return true;
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                iSQLiteDatabaseStartTransaction = null;
            } catch (Throwable th4) {
                th = th4;
                iSQLiteDatabaseStartTransaction = null;
            }
            getObserverUtils().onInsertOrUpdate(list, i);
            return true;
        }
        return false;
    }
}
