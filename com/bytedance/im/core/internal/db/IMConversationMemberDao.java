package com.bytedance.im.core.internal.db;

import O.O;
import X.C20450514tQ;
import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.ICondition;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.im.core.proto.Participant;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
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
public class IMConversationMemberDao extends SingleDaoProvider implements IIMConversationMemberDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final void deleteClosedSubConvMembers() {
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final boolean insertOrUpdateMember(String str, int i, List<Member> list) {
        return false;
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

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final String[] getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create index if not exists MEMBER_CONVERSATION_INDEX on participant(");
        DBParticipantColumn dBParticipantColumn = DBParticipantColumn.COLUMN_CONVERSATION_ID;
        sb.append(dBParticipantColumn.key);
        sb.append(")");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create index if not exists USER_ID_INDEX on participant(");
        sb2.append(DBParticipantColumn.COLUMN_USER_ID.key);
        sb2.append(")");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CREATE INDEX IF NOT EXISTS participant_conversation_sort_order_index ON participant(");
        sb3.append(dBParticipantColumn.key);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb3.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
        sb3.append(")");
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3)};
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final int getMemberCount() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        ICursor iCursorRawQuery = null;
        try {
            iCursorRawQuery = getIMDBProxy().rawQuery("SELECT COUNT(*) FROM participant", null);
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                i = iCursorRawQuery.getInt(0);
            }
        } finally {
            try {
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMConversationMemberDao.getMemberCount()", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMConversationMemberDao.getMemberCount()", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final TableSchema getTableSchema() {
        HashMap map = new HashMap();
        for (DBParticipantColumn dBParticipantColumn : DBParticipantColumn.values()) {
            String str = dBParticipantColumn.key;
            map.put(str, new ColumnSchema(str, "participant", dBParticipantColumn.type));
        }
        HashMap map2 = new HashMap();
        DBParticipantColumn dBParticipantColumn2 = DBParticipantColumn.COLUMN_CONVERSATION_ID;
        map2.put("MEMBER_CONVERSATION_INDEX", new IndexSchema("MEMBER_CONVERSATION_INDEX", "participant", Collections.singletonList(dBParticipantColumn2.key)));
        map2.put("USER_ID_INDEX", new IndexSchema("USER_ID_INDEX", "participant", Collections.singletonList(DBParticipantColumn.COLUMN_USER_ID.key)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(dBParticipantColumn2.key);
        arrayList.add(DBParticipantColumn.COLUMN_SORT_ORDER.key);
        map2.put("participant_conversation_sort_order_index", new IndexSchema("participant_conversation_sort_order_index", "participant", arrayList));
        return new TableSchema("participant", map, map2, Collections.emptyMap(), getCreator());
    }

    public IMConversationMemberDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final boolean deleteConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        sb2.append("=?");
        boolean zDelete = iMDBProxy.delete("participant", StringBuilderCache.release(sb2), new String[]{str});
        getReportManager().reportDBCost("IMConversationMemberDao.deleteConversation(String)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final int getConversationMemberCount(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        ICursor iCursorRawQuery = null;
        try {
            iCursorRawQuery = getIMDBProxy().rawQuery(O.C("SELECT count(DISTINCT ", DBParticipantColumn.COLUMN_USER_ID.key, ") FROM participant WHERE ", DBParticipantColumn.COLUMN_CONVERSATION_ID.key, "=?"), new String[]{str});
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                i = iCursorRawQuery.getInt(0);
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMConversationMemberDao.getConversationMemberCount(String)", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMConversationMemberDao.getConversationMemberCount(String)", jCurrentTimeMillis);
        return i;
    }

    public static Map y3(ICursor iCursor) {
        int columnIndex = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ALIAS.key);
        int columnIndex2 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        int columnIndex3 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ROLE.key);
        int columnIndex4 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SORT_ORDER.key);
        int columnIndex5 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_USER_ID.key);
        int columnIndex6 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SEC_UID.key);
        int columnIndex7 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT.key);
        int columnIndex8 = iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT_TIME.key);
        HashMap map = new HashMap();
        while (iCursor.moveToNext()) {
            Member member = new Member();
            String string = iCursor.getString(columnIndex2);
            long j = iCursor.getLong(columnIndex5);
            member.setAlias(iCursor.getString(columnIndex));
            member.setConversationId(string);
            member.setRole(iCursor.getInt(columnIndex3));
            member.setSortOrder(iCursor.getLong(columnIndex4));
            member.setUid(j);
            member.setSecUid(iCursor.getString(columnIndex6));
            member.setSilent(iCursor.getInt(columnIndex7));
            member.setSilentUtilTime(iCursor.getLong(columnIndex8));
            if (!map.containsKey(string)) {
                map.put(string, new HashMap());
            }
            Map map2 = (Map) map.get(string);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append("");
            map2.put(StringBuilderCache.release(sb), member);
        }
        return map;
    }

    public final Member A3(ICursor iCursor) {
        Member member = new Member();
        member.setAlias(iCursor.getString(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ALIAS.key)));
        member.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_CONVERSATION_ID.key)));
        member.setRole(iCursor.getInt(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_ROLE.key)));
        member.setSortOrder(iCursor.getLong(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SORT_ORDER.key)));
        member.setUid(iCursor.getLong(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_USER_ID.key)));
        member.setSecUid(iCursor.getString(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SEC_UID.key)));
        member.setSilent(iCursor.getInt(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT.key)));
        member.setSilentUtilTime(iCursor.getLong(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_SILENT_TIME.key)));
        member.setLocalCreateDataTime(iCursor.getLong(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_USER_LOCAL_CREATE_TIME.key)));
        member.setMentionTime(iCursor.getLong(iCursor.getColumnIndex(DBParticipantColumn.COLUMN_MENTION_TIME.key)));
        return member;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Member> getGroupManagerList(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        logDbFlow("getGroupManagerList");
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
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
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(A3(iCursorRawQuery));
                    }
                }
                getReportManager().reportDBCost("IMConversationMemberDao.getGroupManagerList(String)", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "ggrmanli", "java/lang/Exception", ProfileManager.VERSION);
                loge("getGroupManagerList", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final long getLargestOrder(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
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
        long j = 0;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBParticipantColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "glar2ord", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("getLargestOrder", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationMemberDao.getLargestOrder(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Long> getMemberId(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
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
                getReportManager().reportDBCost("IMConversationMemberDao.getMemberId(String)", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "gmem1id", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMemberId", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final Map<String, List<Long>> getMemberIdMap(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (CollectionUtils.LIZ(list)) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("SELECT ");
        DBParticipantColumn dBParticipantColumn = DBParticipantColumn.COLUMN_CONVERSATION_ID;
        sb.append(dBParticipantColumn.key);
        sb.append(", ");
        sb.append(DBParticipantColumn.COLUMN_USER_ID.key);
        sb.append(" FROM participant WHERE ");
        sb.append(dBParticipantColumn.key);
        sb.append(" IN (");
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder(string);
        Iterator<List<String>> it = getIMDBHelper().splitSqlParamList(list, getIMClient().getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit).iterator();
        ICursor iCursorRawQuery = null;
        while (it.hasNext()) {
            sb2.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, it.next()));
            sb2.append(")");
            try {
                try {
                    iCursorRawQuery = getIMDBProxy().rawQuery(sb2.toString(), null);
                    if (iCursorRawQuery != null) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                        int columnIndex2 = iCursorRawQuery.getColumnIndex(DBParticipantColumn.COLUMN_USER_ID.key);
                        while (iCursorRawQuery.moveToNext()) {
                            String string2 = iCursorRawQuery.getString(columnIndex);
                            List arrayList = (List) map.get(string2);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                map.put(string2, arrayList);
                            }
                            arrayList.add(Long.valueOf(iCursorRawQuery.getLong(columnIndex2)));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "gmem1idmav2", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getMemberIdMap", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                sb2 = new StringBuilder(string);
            } catch (Throwable th) {
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        }
        getReportManager().reportDBCost("IMConversationMemberDao.getMemberIdMapV2(List)", jCurrentTimeMillis);
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final Pair<HashMap<Long, Member>, List<Member>> getMemberMap(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(Collections.emptyMap(), new ArrayList());
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from participant where ");
                sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        Member memberA3 = A3(iCursorRawQuery);
                        arrayList.add(memberA3);
                        map.put(Long.valueOf(memberA3.getUid()), memberA3);
                    }
                }
                getReportManager().reportDBCost("IMConversationMemberDao.getMemberMap(String)", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "gmem1ma", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMemberMap", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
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
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (CollectionUtils.LIZ(list)) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        List<List<String>> listSplitSqlParamList = getIMDBHelper().splitSqlParamList(list, getIMClient().getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit);
        String strC = O.C("SELECT * FROM participant WHERE ", DBParticipantColumn.COLUMN_CONVERSATION_ID.key, " IN (");
        Iterator<List<String>> it = listSplitSqlParamList.iterator();
        ICursor iCursorRawQuery = null;
        while (it.hasNext()) {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C(strC, getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, it.next()), ") ORDER BY ", DBParticipantColumn.COLUMN_CONVERSATION_ID.key, ", ", DBParticipantColumn.COLUMN_SORT_ORDER.key), null);
                C3(iCursorRawQuery, map);
            } finally {
                try {
                } finally {
                }
            }
        }
        getReportManager().reportDBCost("IMConversationMemberDao.getMembersMapV2(List)", jCurrentTimeMillis);
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Member> queryGroupMembersByUid(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryMembersByUid, uidList:");
            sb.append(list);
            logDbFlow(StringBuilderCache.release(sb));
            List<Member> listEmptyList = Collections.emptyList();
            ICursor iCursorRawQuery = null;
            try {
                try {
                    IMDBProxy iMDBProxy = getIMDBProxy();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("select * from participant where ");
                    sb2.append(DBParticipantColumn.COLUMN_USER_ID.key);
                    sb2.append(" in (");
                    sb2.append(getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb2.append(')');
                    iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), null);
                    listEmptyList = B3(iCursorRawQuery, new C20450514tQ(iCursorRawQuery.getColumnIndex(DBParticipantColumn.COLUMN_CONVERSATION_ID.key)));
                    getReportManager().reportDBCost("IMConversationMemberDao.queryGroupMembersByUid(List)", jCurrentTimeMillis);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "qgrmem4buid", "java/lang/Exception", ProfileManager.VERSION);
                    loge("queryMembersByUid", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
                return listEmptyList;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        return Collections.emptyList();
    }

    public final ContentValues z3(Member member) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBParticipantColumn.COLUMN_USER_ID.key, Long.valueOf(member.getUid()));
        contentValues.put(DBParticipantColumn.COLUMN_ALIAS.key, member.getAlias());
        contentValues.put(DBParticipantColumn.COLUMN_CONVERSATION_ID.key, member.getConversationId());
        contentValues.put(DBParticipantColumn.COLUMN_ROLE.key, Integer.valueOf(member.getRole()));
        contentValues.put(DBParticipantColumn.COLUMN_SORT_ORDER.key, Long.valueOf(member.getSortOrder()));
        contentValues.put(DBParticipantColumn.COLUMN_SEC_UID.key, member.getSecUid());
        contentValues.put(DBParticipantColumn.COLUMN_SILENT.key, Integer.valueOf(member.getSilent()));
        contentValues.put(DBParticipantColumn.COLUMN_SILENT_TIME.key, Long.valueOf(member.getSilentUtilTime()));
        contentValues.put(DBParticipantColumn.COLUMN_USER_LOCAL_CREATE_TIME.key, Long.valueOf(member.getLocalCreateDataTime()));
        contentValues.put(DBParticipantColumn.COLUMN_MENTION_TIME.key, Long.valueOf(member.getMentionTime()));
        return contentValues;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0142: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:17236290), block:B:55:0x0142 */
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final Map<String, Map<String, Member>> LJIIIZ(Map<String, List<String>> map) throws Throwable {
        ICursor iCursor;
        ICursor iCursorRawQuery;
        Map<String, Map<String, Member>> mapY3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map2 = (HashMap) map;
        ICursor iCursor2 = null;
        try {
            if (map2.isEmpty()) {
                return null;
            }
            try {
                StringBuilder sb = new StringBuilder("select * from participant where ");
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Map.Entry entry : map2.entrySet()) {
                    if (entry.getValue() != null && ((List) entry.getValue()).size() != 0) {
                        for (String str : (List) entry.getValue()) {
                            if (i == 0) {
                                x3(sb, (String) entry.getKey(), str, arrayList);
                            } else {
                                sb.append(" or ");
                                x3(sb, (String) entry.getKey(), str, arrayList);
                            }
                            i++;
                        }
                    }
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), (String[]) arrayList.toArray(new String[0]));
                if (iCursorRawQuery != null) {
                    try {
                        mapY3 = y3(iCursorRawQuery);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "gmem1", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getMemberByConvIdList", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    }
                } else {
                    mapY3 = null;
                }
                if (mapY3 == null) {
                    mapY3 = new HashMap<>();
                }
                for (Map.Entry entry2 : map2.entrySet()) {
                    if (entry2.getValue() != null && ((List) entry2.getValue()).size() != 0) {
                        for (String str2 : (List) entry2.getValue()) {
                            if (mapY3.get(entry2.getKey()) == null) {
                                mapY3.put((String) entry2.getKey(), new HashMap());
                            }
                            if (!mapY3.get(entry2.getKey()).containsKey(str2)) {
                                mapY3.get(entry2.getKey()).put(str2, null);
                            }
                        }
                    }
                }
                getReportManager().reportDBCost("IMConversationMemberDao.getMember(Map)", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return mapY3;
            } catch (Exception e2) {
                e = e2;
                iCursorRawQuery = null;
            } catch (Throwable th) {
                th = th;
                getIMDBHelper().close(iCursor2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            iCursor2 = iCursor;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Member> getMemberList(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from participant where ");
                sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? order by ");
                sb.append(DBParticipantColumn.COLUMN_SORT_ORDER.key);
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(A3(iCursorRawQuery));
                    }
                }
                getReportManager().reportDBCost("IMConversationMemberDao.getMemberList(String)", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "gmem1li", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMemberList", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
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
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return 0;
        }
        int i = 0;
        for (Long l : list) {
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBParticipantColumn.COLUMN_USER_ID.key);
            sb.append("=?");
            if (iMDBProxy.delete("participant", StringBuilderCache.release(sb), new String[]{str, String.valueOf(l)})) {
                i++;
            }
        }
        getReportManager().reportDBCost("IMConversationMemberDao.removeMemberNoTrans(String,List)", jCurrentTimeMillis);
        return i;
    }

    public static void C3(ICursor iCursor, Map map) {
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
            HashMap map2 = (HashMap) map;
            List arrayList = (List) map2.get(string);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map2.put(string, arrayList);
            }
            arrayList.add(member);
        }
    }

    public final List<Member> B3(ICursor iCursor, ICondition iCondition) {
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
            if (((C20450514tQ) iCondition).check(iCursor)) {
                Member member = new Member();
                String string = iCursor.getString(columnIndex2);
                member.setAlias(iCursor.getString(columnIndex));
                member.setConversationId(string);
                member.setRole(iCursor.getInt(columnIndex3));
                member.setSortOrder(iCursor.getLong(columnIndex4));
                member.setUid(iCursor.getLong(columnIndex5));
                member.setSecUid(iCursor.getString(columnIndex6));
                member.setSilent(iCursor.getInt(columnIndex7));
                member.setSilentUtilTime(iCursor.getLong(columnIndex8));
                arrayList.add(member);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final List<Member> getMemberList(String str, List<Long> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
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
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(A3(iCursorRawQuery));
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("result:");
                sb2.append(arrayList.size());
                logDbFlow(StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "gmem1li", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMemberList", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationMemberDao.getMemberList(String,List)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final Member queryMember(String str, String str2) throws Throwable {
        Member member;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        memberA3 = null;
        Member memberA3 = null;
        iCursor = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        sb.append(", uid:");
        sb.append(str2);
        logDbFlow(StringBuilderCache.release(sb));
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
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
                            memberA3 = A3(iCursorRawQuery);
                        } catch (Exception e) {
                            e = e;
                            member = memberA3;
                            iCursor = iCursorRawQuery;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "qmem1", "java/lang/Exception", ProfileManager.VERSION);
                            loge("queryMember", e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            IMMonitor.LIZLLL(this.imSdkContext, e);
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
                getReportManager().reportDBCost("IMConversationMemberDao.queryMember(String,String)", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return memberA3;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
            member = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final int removeMember(String str, List<Long> list) {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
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
                        IMDBProxy iMDBProxy = getIMDBProxy();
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
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "remmem1", "java/lang/Exception", ProfileManager.VERSION);
                        loge("removeMember", e);
                        getReportManager().reportDBCost("IMConversationMemberDao.removeMember(String,List)", jCurrentTimeMillis);
                        return i;
                    }
                }
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.removeMember(String,List)", true);
            } finally {
                getIMDBProxy().endTransaction2(null, "IMConversationMemberDao.removeMember(String,List)", false);
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        getReportManager().reportDBCost("IMConversationMemberDao.removeMember(String,List)", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final int removeMemberOpt(String str, List<Participant> list) {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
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
                        IMDBProxy iMDBProxy = getIMDBProxy();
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
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "remmem1opt", "java/lang/Exception", ProfileManager.VERSION);
                        loge("removeMember", e);
                        getReportManager().reportDBCost("IMConversationMemberDao.removeMemberOpt(String,List)", jCurrentTimeMillis);
                        return i;
                    }
                }
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.removeMemberOpt(String,List)", true);
            } finally {
                getIMDBProxy().endTransaction2(null, "IMConversationMemberDao.removeMemberOpt(String,List)", false);
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        getReportManager().reportDBCost("IMConversationMemberDao.removeMemberOpt(String,List)", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final LongSparseArray<Member> getMemberMap(String str, List<Long> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return new LongSparseArray<>();
        }
        LongSparseArray<Member> longSparseArray = new LongSparseArray<>();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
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
                    Member memberA3 = A3(iCursorRawQuery);
                    longSparseArray.put(memberA3.getUid(), memberA3);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("result:");
                sb2.append(longSparseArray.size());
                logDbFlow(StringBuilderCache.release(sb2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "gmem1ma", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMemberMap", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationMemberDao.getMemberMap(String,List)", jCurrentTimeMillis);
            return longSparseArray;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final boolean insertOrUpdateMemberNoTrans(String str, int i, List<Member> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str) || list == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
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
                IMDBProxy iMDBProxy = getIMDBProxy();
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
        while (true) {
            boolean z = true;
            while (it.hasNext()) {
                long jInsert = getIMDBProxy().insert("participant", null, z3((Member) it.next()));
                if (!z || jInsert <= 0) {
                    z = false;
                }
            }
            getReportManager().reportDBCost("IMConversationMemberDao.insertOrUpdateMemberNoTrans(String,Int,List)", jCurrentTimeMillis);
            getObserverUtils().onInsertOrUpdate(list, i);
            return z;
        }
    }

    public enum DBParticipantColumn implements MarkDb {
        COLUMN_USER_ID("user_id", "INTEGER NOT NULL"),
        COLUMN_SORT_ORDER("sort_order", "INTEGER"),
        COLUMN_ROLE("role", "INTEGER"),
        COLUMN_CONVERSATION_ID("conversation_id", "TEXT"),
        COLUMN_ALIAS(MiPushMessage.KEY_ALIAS, "TEXT"),
        COLUMN_SEC_UID("sec_uid", "TEXT"),
        COLUMN_SILENT("silent", "INTEGER"),
        COLUMN_SILENT_TIME("silent_time", "INTEGER"),
        COLUMN_USER_LOCAL_CREATE_TIME("USER_LOCAL_CREATE_TIME", "INTEGER"),
        COLUMN_MENTION_TIME("COLUMN_MENTION_TIME", "INTEGER"),
        COLUMN_USER_INFO_EXT("COLUMN_USER_INFO_EXT", "TEXT");

        public final String key;
        public final String type;

        DBParticipantColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }

    public final void x3(StringBuilder sb, String str, String str2, List<String> list) {
        sb.append(" ");
        sb.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=?");
        sb.append(" and ");
        sb.append(DBParticipantColumn.COLUMN_USER_ID.key);
        sb.append("=? ");
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(str);
        arrayList.add(str2);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberDao
    public final boolean insertOrUpdateMember(String str, int i, List<Member> list, Map<Long, Member> map) throws Throwable {
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        boolean z;
        boolean z2;
        Member member;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(str);
            logDbFlow(StringBuilderCache.release(sb));
            ArrayList arrayList = new ArrayList();
            try {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationMemberDao.insertOrUpdateMember(String,List)");
                try {
                    for (Member member2 : list) {
                        if (member2 != null) {
                            ContentValues contentValues = new ContentValues();
                            if (getIMClient().getOptions().groupMemberOpt) {
                                if (map == null) {
                                    member = null;
                                } else {
                                    try {
                                        member = map.get(Long.valueOf(member2.getUid()));
                                    } catch (Exception e) {
                                        e = e;
                                        z2 = false;
                                        z = true;
                                        try {
                                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "insorumem1", "java/lang/Exception", ProfileManager.VERSION);
                                            loge("IMConversationMemberDao", e);
                                            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                                            getObserverUtils().onInsertOrUpdate(list, i);
                                            return z2;
                                        } catch (Throwable th) {
                                            th = th;
                                            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z = true;
                                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                                        throw th;
                                    }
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
                            contentValues.put(DBParticipantColumn.COLUMN_MENTION_TIME.key, Long.valueOf(member2.getMentionTime()));
                            IMDBProxy iMDBProxy = getIMDBProxy();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(DBParticipantColumn.COLUMN_USER_ID.key);
                            sb2.append("=? AND ");
                            sb2.append(DBParticipantColumn.COLUMN_CONVERSATION_ID.key);
                            sb2.append("=?");
                            String strRelease = StringBuilderCache.release(sb2);
                            String[] strArr = new String[2];
                            strArr[0] = String.valueOf(member2.getUid());
                            try {
                                strArr[1] = str;
                                if (iMDBProxy.update("participant", contentValues, strRelease, strArr) <= 0) {
                                    member2.setConversationType(i);
                                    arrayList.add(member2);
                                }
                            } catch (Exception e2) {
                                e = e2;
                                z = true;
                                z2 = false;
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "insorumem1", "java/lang/Exception", ProfileManager.VERSION);
                                loge("IMConversationMemberDao", e);
                                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                                getObserverUtils().onInsertOrUpdate(list, i);
                                return z2;
                            } catch (Throwable th3) {
                                th = th3;
                                z = true;
                                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                                throw th;
                            }
                        }
                    }
                    Iterator it = arrayList.iterator();
                    loop1: while (true) {
                        z2 = true;
                        while (it.hasNext()) {
                            try {
                                try {
                                    long jInsert = getIMDBProxy().insert("participant", null, z3((Member) it.next()));
                                    if (!z2 || jInsert <= 0) {
                                        z2 = false;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z = z2;
                                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                                    throw th;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                z = z2;
                                z2 = false;
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "insorumem1", "java/lang/Exception", ProfileManager.VERSION);
                                loge("IMConversationMemberDao", e);
                                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                                getObserverUtils().onInsertOrUpdate(list, i);
                                return z2;
                            }
                        }
                        try {
                            break loop1;
                        } catch (Exception e4) {
                            e = e4;
                            z = z2;
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc1", "insorumem1", "java/lang/Exception", ProfileManager.VERSION);
                            loge("IMConversationMemberDao", e);
                            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z);
                            getObserverUtils().onInsertOrUpdate(list, i);
                            return z2;
                        }
                    }
                    getReportManager().reportDBCost("IMConversationMemberDao.insertOrUpdateMember(String,Int,List,Map)", jCurrentTimeMillis);
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberDao.insertOrUpdateMember(String,List)", z2);
                } catch (Exception e5) {
                    e = e5;
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Exception e6) {
                e = e6;
                iSQLiteDatabaseStartTransaction = null;
            } catch (Throwable th6) {
                th = th6;
                iSQLiteDatabaseStartTransaction = null;
            }
            getObserverUtils().onInsertOrUpdate(list, i);
            return z2;
        }
        return false;
    }
}
