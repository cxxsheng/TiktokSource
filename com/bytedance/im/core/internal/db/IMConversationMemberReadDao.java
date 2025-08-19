package com.bytedance.im.core.internal.db;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao;
import com.bytedance.im.core.internal.db.IMBaseConversationDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.read.NeedUpdateReadStateItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMConversationMemberReadDao extends SingleDaoProvider implements IIMConversationMemberReadDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final TableSchema getTableSchema() {
        HashMap map = new HashMap();
        for (DBParticipantReadColumn dBParticipantReadColumn : DBParticipantReadColumn.values()) {
            String str = dBParticipantReadColumn.key;
            map.put(str, new ColumnSchema(str, "participant_read", dBParticipantReadColumn.type));
        }
        return new TableSchema("participant_read", map, Collections.emptyMap(), Collections.emptyMap(), getCreator());
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS participant_read(");
        for (DBParticipantReadColumn dBParticipantReadColumn : DBParticipantReadColumn.values()) {
            sb.append(dBParticipantReadColumn.key);
            sb.append(" ");
            sb.append(dBParticipantReadColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    public IMConversationMemberReadDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final List<ParticipantIndexInfo> getMemberList(String str) {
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
                sb.append("select * from participant_read where ");
                sb.append(DBParticipantReadColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? ");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                y3(iCursorRawQuery, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc11", "gmem1li", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMemberList", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationMemberReadDao.getMemberList(String)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    public final ParticipantIndexInfo x3(ICursor iCursor) {
        ParticipantIndexInfo participantIndexInfo = new ParticipantIndexInfo();
        participantIndexInfo.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_CONVERSATION_ID.key)));
        participantIndexInfo.setUid(iCursor.getLong(iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_USER_ID.key)));
        participantIndexInfo.setMinIndex(iCursor.getLong(iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_MIN_INDEX.key)));
        participantIndexInfo.setReadIndex(iCursor.getLong(iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_READ_INDEX.key)));
        participantIndexInfo.setReadOrder(iCursor.getLong(iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_READ_ORDER.key)));
        return participantIndexInfo;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final List<Long> getMemberIdList(String str) {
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
                sb.append("select * from participant_read where ");
                sb.append(DBParticipantReadColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? ");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    int columnIndex = -1;
                    while (iCursorRawQuery.moveToNext()) {
                        if (columnIndex < 0) {
                            columnIndex = iCursorRawQuery.getColumnIndex(DBParticipantReadColumn.COLUMN_USER_ID.key);
                        }
                        arrayList.add(Long.valueOf(iCursorRawQuery.getLong(columnIndex)));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc11", "gmem1idli", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMemberIdList", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationMemberReadDao.getMemberIdList(String)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final HashMap<String, HashMap<Long, ParticipantIndexInfo>> loadConList(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, HashMap<Long, ParticipantIndexInfo>> map = new HashMap<>();
        ICursor iCursorRawQuery = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("select * from participant_read where " + DBParticipantReadColumn.COLUMN_CONVERSATION_ID.key + " in ( ");
            for (int i = 0; i < list.size(); i++) {
                if (i == list.size() - 1) {
                    sb.append("? )");
                } else {
                    sb.append("? ,");
                }
            }
            iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), (String[]) list.toArray(new String[list.size()]));
            ArrayList arrayList = new ArrayList();
            while (iCursorRawQuery.moveToNext()) {
                arrayList.add(x3(iCursorRawQuery));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ParticipantIndexInfo participantIndexInfo = (ParticipantIndexInfo) it.next();
                String conversationId = participantIndexInfo.getConversationId();
                if (!map.containsKey(conversationId)) {
                    HashMap<Long, ParticipantIndexInfo> map2 = new HashMap<>();
                    map2.put(Long.valueOf(participantIndexInfo.getUid()), participantIndexInfo);
                    map.put(conversationId, map2);
                } else {
                    map.get(conversationId).put(Long.valueOf(participantIndexInfo.getUid()), participantIndexInfo);
                }
            }
            getReportManager().reportDBCost("IMConversationMemberReadDao.loadConList(List)", jCurrentTimeMillis);
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc11", "locon37li", "java/lang/Exception", ProfileManager.VERSION);
            loge("IMConversationMemberReadDao getMemberList", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return map;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map<java.lang.Long, com.bytedance.im.core.model.ParticipantIndexInfo>] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.Map<java.lang.Long, com.bytedance.im.core.model.ParticipantIndexInfo>] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final Map<Long, ParticipantIndexInfo> loadIndexInfoToMap(String str, Map<Long, ParticipantIndexInfo> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return map;
        }
        List<ParticipantIndexInfo> memberList = getMemberList(str);
        if (memberList != null && !memberList.isEmpty()) {
            int size = memberList.size();
            int i = 0;
            map = map;
            while (i < size) {
                ParticipantIndexInfo participantIndexInfo = memberList.get(i);
                if (participantIndexInfo != null) {
                    long uid = participantIndexInfo.getUid();
                    if (map == 0) {
                        map = new HashMap<>();
                        map.put(Long.valueOf(uid), participantIndexInfo.m590clone());
                    } else {
                        ParticipantIndexInfo participantIndexInfo2 = (ParticipantIndexInfo) map.get(Long.valueOf(uid));
                        if (participantIndexInfo2 == null) {
                            participantIndexInfo2 = new ParticipantIndexInfo();
                        }
                        participantIndexInfo2.updateIndexInfo(participantIndexInfo);
                        map.put(Long.valueOf(uid), participantIndexInfo2);
                    }
                }
                i++;
                map = map;
            }
        }
        getReportManager().reportDBCost("IMConversationMemberReadDao.loadIndexInfoToMap(String,Map)", jCurrentTimeMillis);
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final int removeMemberNoTrans(String str, List<Long> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return 0;
        }
        int i = 0;
        for (Long l : list) {
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DBParticipantReadColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBParticipantReadColumn.COLUMN_USER_ID.key);
            sb.append("=?");
            if (iMDBProxy.delete("participant_read", StringBuilderCache.release(sb), new String[]{str, String.valueOf(l)})) {
                i++;
            }
        }
        getReportManager().reportDBCost("IMConversationMemberReadDao.removeMemberNoTrans(String,List)", jCurrentTimeMillis);
        return i;
    }

    public final void y3(ICursor iCursor, List<ParticipantIndexInfo> list) {
        if (iCursor == null) {
            return;
        }
        int columnIndex = iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_CONVERSATION_ID.key);
        int columnIndex2 = iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_USER_ID.key);
        int columnIndex3 = iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_MIN_INDEX.key);
        int columnIndex4 = iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_READ_INDEX.key);
        int columnIndex5 = iCursor.getColumnIndex(DBParticipantReadColumn.COLUMN_READ_ORDER.key);
        while (iCursor.moveToNext()) {
            ParticipantIndexInfo participantIndexInfo = new ParticipantIndexInfo();
            participantIndexInfo.setConversationId(iCursor.getString(columnIndex));
            participantIndexInfo.setUid(iCursor.getLong(columnIndex2));
            participantIndexInfo.setMinIndex(iCursor.getLong(columnIndex3));
            participantIndexInfo.setReadIndex(iCursor.getLong(columnIndex4));
            participantIndexInfo.setReadOrder(iCursor.getLong(columnIndex5));
            ((ArrayList) list).add(participantIndexInfo);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final int removeMember(String str, List<Long> list) {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return 0;
        }
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            try {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationMemberReadDao.removeMember(String, List)");
                i = 0;
                for (Long l : list) {
                    try {
                        IMDBProxy iMDBProxy = getIMDBProxy();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(DBParticipantReadColumn.COLUMN_CONVERSATION_ID.key);
                        sb.append("=? AND ");
                        sb.append(DBParticipantReadColumn.COLUMN_USER_ID.key);
                        sb.append("=?");
                        if (iMDBProxy.delete("participant_read", StringBuilderCache.release(sb), new String[]{str, String.valueOf(l)})) {
                            i++;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc11", "remmem1", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMConversationMemberReadDao removeMember", e);
                        getReportManager().reportDBCost("IMConversationMemberReadDao.removeMember(String,List)", jCurrentTimeMillis);
                        return i;
                    }
                }
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.removeMember(String, List)", true);
            } finally {
                getIMDBProxy().endTransaction2(null, "IMConversationMemberReadDao.removeMember(String, List)", false);
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        getReportManager().reportDBCost("IMConversationMemberReadDao.removeMember(String,List)", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final boolean insertOrUpdateMemberReadIndex(String str, Map<Long, ParticipantIndexInfo> map) throws Throwable {
        ISQLiteStatement iSQLiteStatementCompileStatement;
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str) || map == null || map.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(map.values());
        HashSet hashSet = new HashSet();
        try {
            iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationMemberReadDao.insertOrUpdateMemberRead(String)");
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append("=?");
                iMDBProxy.delete("participant_read", StringBuilderCache.release(sb), new String[]{str});
                if (!arrayList.isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("update participant_read set ");
                    sb2.append(DBParticipantReadColumn.COLUMN_READ_INDEX.key);
                    sb2.append("=?,");
                    sb2.append(DBParticipantReadColumn.COLUMN_READ_ORDER.key);
                    sb2.append("=?,");
                    sb2.append(DBParticipantReadColumn.COLUMN_MIN_INDEX.key);
                    sb2.append("=? where ");
                    sb2.append(DBParticipantReadColumn.COLUMN_USER_ID.key);
                    sb2.append("=? and ");
                    sb2.append(DBParticipantReadColumn.COLUMN_CONVERSATION_ID.key);
                    sb2.append("=?");
                    iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(StringBuilderCache.release(sb2));
                    try {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ParticipantIndexInfo participantIndexInfo = (ParticipantIndexInfo) it.next();
                            if (participantIndexInfo != null) {
                                iSQLiteStatementCompileStatement.clearBindings();
                                iSQLiteStatementCompileStatement.bindLong(1, participantIndexInfo.getReadIndex());
                                iSQLiteStatementCompileStatement.bindLong(2, participantIndexInfo.getReadOrder());
                                iSQLiteStatementCompileStatement.bindLong(3, participantIndexInfo.getMinIndex());
                                iSQLiteStatementCompileStatement.bindLong(4, participantIndexInfo.getUid());
                                iSQLiteStatementCompileStatement.bindString(5, str);
                                if (iSQLiteStatementCompileStatement.executeUpdateDelete() <= 0) {
                                    hashSet.add(participantIndexInfo);
                                }
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        z = false;
                        try {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc11", "insorumem1reaind", "java/lang/Exception", ProfileManager.VERSION);
                            loge("IMConversationMemberReadDao insertOrUpdateMemberRead", e);
                            getIMDBHelper().close(iSQLiteStatementCompileStatement);
                            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                            return true;
                        } catch (Throwable th) {
                            th = th;
                            getIMDBHelper().close(iSQLiteStatementCompileStatement);
                            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z = false;
                        getIMDBHelper().close(iSQLiteStatementCompileStatement);
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                        throw th;
                    }
                } else {
                    iSQLiteStatementCompileStatement = null;
                }
                if (!hashSet.isEmpty()) {
                    if (iSQLiteStatementCompileStatement != null) {
                        iSQLiteStatementCompileStatement.close();
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("insert or ignore into participant_read values(");
                    sb3.append(getIMDBHelper().getBinderContent(DBParticipantReadColumn.values().length));
                    sb3.append(")");
                    iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(StringBuilderCache.release(sb3));
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        ParticipantIndexInfo participantIndexInfo2 = (ParticipantIndexInfo) it2.next();
                        iSQLiteStatementCompileStatement.clearBindings();
                        iSQLiteStatementCompileStatement.bindLong(1, participantIndexInfo2.getUid());
                        iSQLiteStatementCompileStatement.bindString(2, participantIndexInfo2.getConversationId());
                        iSQLiteStatementCompileStatement.bindLong(3, participantIndexInfo2.getMinIndex());
                        iSQLiteStatementCompileStatement.bindLong(4, participantIndexInfo2.getReadIndex());
                        iSQLiteStatementCompileStatement.bindLong(5, participantIndexInfo2.getReadOrder());
                        iSQLiteStatementCompileStatement.executeInsert();
                    }
                }
            } catch (Exception e2) {
                e = e2;
                z = false;
                iSQLiteStatementCompileStatement = null;
            } catch (Throwable th3) {
                th = th3;
                z = false;
                iSQLiteStatementCompileStatement = null;
            }
            try {
                logDbFlow("IMConversationMemberReadDao insertOrUpdateMemberRead end");
                getReportManager().reportDBCost("IMConversationMemberReadDao.insertOrUpdateMemberReadIndex(String,Map)", jCurrentTimeMillis);
                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", true);
                return true;
            } catch (Exception e3) {
                e = e3;
                z = true;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc11", "insorumem1reaind", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationMemberReadDao insertOrUpdateMemberRead", e);
                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                return true;
            } catch (Throwable th4) {
                th = th4;
                z = true;
                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            iSQLiteStatementCompileStatement = null;
            iSQLiteDatabaseStartTransaction = null;
        } catch (Throwable th5) {
            th = th5;
            iSQLiteStatementCompileStatement = null;
            iSQLiteDatabaseStartTransaction = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMConversationMemberReadDao
    public final boolean insertOrUpdateMemberRead(String str, Map<Long, ParticipantIndexInfo> map, NeedUpdateReadStateItem needUpdateReadStateItem) throws Throwable {
        ISQLiteStatement iSQLiteStatementCompileStatement;
        boolean z;
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        ParticipantIndexInfo participantIndexInfo;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str) && map != null && !map.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            HashSet hashSet = new HashSet();
            Iterator<Long> it = needUpdateReadStateItem.getNeedUpdateSet().iterator();
            while (it.hasNext()) {
                Long next = it.next();
                if (next != null && (participantIndexInfo = map.get(next)) != null) {
                    arrayList2.add(participantIndexInfo);
                }
            }
            Iterator<Long> it2 = needUpdateReadStateItem.getNeedDeleteSet().iterator();
            while (it2.hasNext()) {
                Long next2 = it2.next();
                if (next2 != null && map.get(next2) == null) {
                    arrayList.add(next2);
                }
            }
            try {
                iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMConversationMemberReadDao.insertOrUpdateMemberRead(String)");
                try {
                    if (!arrayList2.isEmpty()) {
                        new StringBuilder();
                        iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(O.C("update participant_read set ", DBParticipantReadColumn.COLUMN_MIN_INDEX.key, "=?,", DBParticipantReadColumn.COLUMN_READ_INDEX.key, "=?,", DBParticipantReadColumn.COLUMN_READ_ORDER.key, "=? where ", DBParticipantReadColumn.COLUMN_USER_ID.key, "=? and ", DBParticipantReadColumn.COLUMN_CONVERSATION_ID.key, "=?"));
                        try {
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                ParticipantIndexInfo participantIndexInfo2 = (ParticipantIndexInfo) it3.next();
                                if (participantIndexInfo2 != null) {
                                    iSQLiteStatementCompileStatement.clearBindings();
                                    iSQLiteStatementCompileStatement.bindLong(1, participantIndexInfo2.getMinIndex());
                                    iSQLiteStatementCompileStatement.bindLong(2, participantIndexInfo2.getReadIndex());
                                    iSQLiteStatementCompileStatement.bindLong(3, participantIndexInfo2.getReadOrder());
                                    iSQLiteStatementCompileStatement.bindLong(4, participantIndexInfo2.getUid());
                                    iSQLiteStatementCompileStatement.bindString(5, str);
                                    if (iSQLiteStatementCompileStatement.executeUpdateDelete() <= 0) {
                                        hashSet.add(participantIndexInfo2);
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            z = false;
                            try {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc11", "insorumem1rea", "java/lang/Exception", ProfileManager.VERSION);
                                loge("insertOrUpdateMemberRead", e);
                                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                                return true;
                            } catch (Throwable th) {
                                th = th;
                                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z = false;
                            getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                            getIMDBHelper().close(iSQLiteStatementCompileStatement);
                            throw th;
                        }
                    } else {
                        iSQLiteStatementCompileStatement = null;
                    }
                    if (!hashSet.isEmpty()) {
                        if (iSQLiteStatementCompileStatement != null) {
                            iSQLiteStatementCompileStatement.close();
                        }
                        new StringBuilder();
                        iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(O.C("insert or ignore into participant_read values(", getIMDBHelper().getBinderContent(DBParticipantReadColumn.values().length), ")"));
                        Iterator it4 = hashSet.iterator();
                        while (it4.hasNext()) {
                            ParticipantIndexInfo participantIndexInfo3 = (ParticipantIndexInfo) it4.next();
                            iSQLiteStatementCompileStatement.clearBindings();
                            iSQLiteStatementCompileStatement.bindLong(1, participantIndexInfo3.getUid());
                            iSQLiteStatementCompileStatement.bindString(2, participantIndexInfo3.getConversationId());
                            iSQLiteStatementCompileStatement.bindLong(3, participantIndexInfo3.getMinIndex());
                            iSQLiteStatementCompileStatement.bindLong(4, participantIndexInfo3.getReadIndex());
                            iSQLiteStatementCompileStatement.bindLong(5, participantIndexInfo3.getReadOrder());
                            iSQLiteStatementCompileStatement.executeInsert();
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    iSQLiteStatementCompileStatement = null;
                } catch (Throwable th3) {
                    th = th3;
                    iSQLiteStatementCompileStatement = null;
                }
            } catch (Exception e3) {
                e = e3;
                iSQLiteStatementCompileStatement = null;
                z = false;
                iSQLiteDatabaseStartTransaction = null;
            } catch (Throwable th4) {
                th = th4;
                iSQLiteStatementCompileStatement = null;
                z = false;
                iSQLiteDatabaseStartTransaction = null;
            }
            try {
                removeMemberNoTrans(str, arrayList);
            } catch (Exception e4) {
                e = e4;
                z = false;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc11", "insorumem1rea", "java/lang/Exception", ProfileManager.VERSION);
                loge("insertOrUpdateMemberRead", e);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                return true;
            } catch (Throwable th5) {
                th = th5;
                z = false;
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                throw th;
            }
            try {
                logDbFlow("end");
                getReportManager().reportDBCost("IMConversationMemberReadDao.insertOrUpdateMemberRead(String,Map,NeedUpdateReadStateItem)", jCurrentTimeMillis);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", true);
                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                return true;
            } catch (Exception e5) {
                e = e5;
                z = true;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imc11", "insorumem1rea", "java/lang/Exception", ProfileManager.VERSION);
                loge("insertOrUpdateMemberRead", e);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                return true;
            } catch (Throwable th6) {
                th = th6;
                z = true;
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                getIMDBHelper().close(iSQLiteStatementCompileStatement);
                throw th;
            }
        }
        return false;
    }

    public enum DBParticipantReadColumn implements MarkDb {
        COLUMN_USER_ID("user_id", "INTEGER NOT NULL"),
        COLUMN_CONVERSATION_ID("conversation_id", "TEXT"),
        COLUMN_MIN_INDEX("min_index", "INTEGER"),
        COLUMN_READ_INDEX("read_index", "INTEGER"),
        COLUMN_READ_ORDER("read_order", "INTEGER");

        public final String key;
        public final String type;

        DBParticipantReadColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }
}
