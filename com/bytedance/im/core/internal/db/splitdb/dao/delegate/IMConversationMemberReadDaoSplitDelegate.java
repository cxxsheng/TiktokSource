package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20389114jW;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationMemberReadDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.read.NeedUpdateReadStateItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationMemberReadDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC20389114jW {
    @Override // X.InterfaceC20389114jW
    public final void insertOrUpdateMemberReadIndex(String cid, Map<Long, ? extends ParticipantIndexInfo> map) {
        Intrinsics.checkNotNullParameter(cid, "cid");
    }

    @Override // X.InterfaceC20389114jW
    public final void removeMember(String key, List<Long> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationMemberReadDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20389114jW
    public final HashMap<String, HashMap<Long, ParticipantIndexInfo>> loadConList(List<String> conIds) {
        Intrinsics.checkNotNullParameter(conIds, "conIds");
        return new HashMap<>();
    }

    @Override // X.InterfaceC20389114jW
    public final Map<Long, ParticipantIndexInfo> loadIndexInfoToMap(String str, Map<Long, ParticipantIndexInfo> map) {
        Map<Long, ParticipantIndexInfo> linkedHashMap;
        ArrayList arrayList;
        SplitDbIMConversationMemberReadDao splitDbIMConversationMemberReadDaoP3 = p3();
        splitDbIMConversationMemberReadDaoP3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            if (map == null) {
                linkedHashMap = new LinkedHashMap<>();
            } else {
                linkedHashMap = map;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (str != null && str.length() != 0) {
                arrayList = new ArrayList();
                ICursor iCursor = null;
                try {
                    StringBuilder sb = new StringBuilder("SELECT * FROM participant_read");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" WHERE ");
                    sb2.append(SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.COLUMN_CONVERSATION_ID.getKey());
                    sb2.append("=?");
                    sb.append(StringBuilderCache.release(sb2));
                    IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationMemberReadDaoP3.h3();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
                    if (iCursorX3 != null) {
                        SplitDbIMConversationMemberReadDao.z3(iCursorX3, arrayList);
                        iCursor = iCursorX3;
                    }
                } finally {
                    try {
                        splitDbIMConversationMemberReadDaoP3.h3().close(iCursor);
                        splitDbIMConversationMemberReadDaoP3.getReportManager().reportDBCost("SplitDbIMConversationMemberReadDao.getMemberList(String)", jCurrentTimeMillis2);
                    } catch (Throwable th) {
                    }
                }
                splitDbIMConversationMemberReadDaoP3.h3().close(iCursor);
                splitDbIMConversationMemberReadDaoP3.getReportManager().reportDBCost("SplitDbIMConversationMemberReadDao.getMemberList(String)", jCurrentTimeMillis2);
            } else {
                arrayList = new ArrayList();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ParticipantIndexInfo participantIndexInfo = (ParticipantIndexInfo) it.next();
                long uid = participantIndexInfo.getUid();
                ParticipantIndexInfo participantIndexInfo2 = linkedHashMap.get(Long.valueOf(uid));
                if (participantIndexInfo2 == null) {
                    participantIndexInfo2 = new ParticipantIndexInfo();
                }
                participantIndexInfo2.updateIndexInfo(participantIndexInfo);
                linkedHashMap.put(Long.valueOf(uid), participantIndexInfo2);
            }
            splitDbIMConversationMemberReadDaoP3.getReportManager().reportDBCost("SplitDbIMConversationMemberReadDao.loadIndexInfoToMap(String,Map)", jCurrentTimeMillis);
        }
        return map;
    }

    @Override // X.InterfaceC20389114jW
    public final boolean insertOrUpdateMemberRead(String str, Map<Long, ? extends ParticipantIndexInfo> map, NeedUpdateReadStateItem needUpdateReadStateItem) {
        ISQLiteStatement iSQLiteStatementCompileStatement;
        boolean z;
        ISQLiteStatement iSQLiteStatementCompileStatement2;
        ISQLiteDatabase iSQLiteDatabaseT3;
        List listFilterNotNull;
        List listFilterNotNull2;
        SplitDbIMConversationMemberReadDao splitDbIMConversationMemberReadDaoP3 = p3();
        splitDbIMConversationMemberReadDaoP3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0 && map != null && !map.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            HashSet hashSet = new HashSet();
            if (needUpdateReadStateItem != null) {
                HashSet<Long> needUpdateSet = needUpdateReadStateItem.getNeedUpdateSet();
                if (needUpdateSet != null && (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(needUpdateSet)) != null) {
                    Iterator it = listFilterNotNull2.iterator();
                    while (it.hasNext()) {
                        ParticipantIndexInfo participantIndexInfo = map.get(Long.valueOf(((Number) it.next()).longValue()));
                        if (participantIndexInfo != null) {
                            arrayList2.add(participantIndexInfo);
                        }
                    }
                }
                HashSet<Long> needDeleteSet = needUpdateReadStateItem.getNeedDeleteSet();
                if (needDeleteSet != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(needDeleteSet)) != null) {
                    Iterator it2 = listFilterNotNull.iterator();
                    while (it2.hasNext()) {
                        long jLongValue = ((Number) it2.next()).longValue();
                        if (map.get(Long.valueOf(jLongValue)) == null) {
                            arrayList.add(Long.valueOf(jLongValue));
                        }
                    }
                }
            }
            try {
                iSQLiteDatabaseT3 = splitDbIMConversationMemberReadDaoP3.h3().t3("IMConversationMemberReadDao.insertOrUpdateMemberRead(String)");
                try {
                    if (!arrayList2.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("UPDATE participant_read SET");
                        sb.append(' ' + SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.COLUMN_MIN_INDEX_V1.getKey() + "=?,");
                        sb.append(' ' + SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.COLUMN_READ_INDEX_V1.getKey() + "=?,");
                        sb.append(' ' + SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.COLUMN_READ_ORDER_INDEX.getKey() + "=?,");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(' ');
                        SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn dBConversationMemberReadColumn = SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.COLUMN_USER_ID;
                        sb2.append(dBConversationMemberReadColumn.getKey());
                        sb2.append("=?");
                        sb.append(sb2.toString());
                        sb.append(" WHERE " + SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.COLUMN_CONVERSATION_ID.getKey() + "=?");
                        sb.append(" AND " + dBConversationMemberReadColumn.getKey() + "=?");
                        IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationMemberReadDaoP3.h3();
                        String string = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        iSQLiteStatementCompileStatement2 = iMConvDBProxyH3.compileStatement(string);
                        if (iSQLiteStatementCompileStatement2 != null) {
                            try {
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    ParticipantIndexInfo participantIndexInfo2 = (ParticipantIndexInfo) it3.next();
                                    SplitDbIMConversationMemberReadDao.y3(iSQLiteStatementCompileStatement2, participantIndexInfo2);
                                    if (iSQLiteStatementCompileStatement2.executeUpdateDelete() <= 0) {
                                        hashSet.add(participantIndexInfo2);
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                iSQLiteStatementCompileStatement = null;
                                z = false;
                                try {
                                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl35", "insorumem1rea", "java/lang/Throwable", ProfileManager.VERSION);
                                    splitDbIMConversationMemberReadDaoP3.loge("insertOrUpdateMemberRead", th);
                                    IMMonitor.LIZLLL(splitDbIMConversationMemberReadDaoP3.imSdkContext, th);
                                    return z;
                                } finally {
                                    splitDbIMConversationMemberReadDaoP3.h3().j3(iSQLiteDatabaseT3, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", z);
                                    splitDbIMConversationMemberReadDaoP3.h3().close(iSQLiteStatementCompileStatement2);
                                    splitDbIMConversationMemberReadDaoP3.h3().close(iSQLiteStatementCompileStatement);
                                }
                            }
                        }
                    } else {
                        iSQLiteStatementCompileStatement2 = null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    iSQLiteStatementCompileStatement2 = null;
                }
            } catch (Throwable th3) {
                th = th3;
                iSQLiteStatementCompileStatement = null;
                z = false;
                iSQLiteStatementCompileStatement2 = null;
                iSQLiteDatabaseT3 = null;
            }
            if (!hashSet.isEmpty()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("INSERT OR IGNORE INTO participant_read");
                sb3.append(" VALUES(" + splitDbIMConversationMemberReadDaoP3.getBinderContent(SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.values().length) + ')');
                IMConvDBProxy iMConvDBProxyH32 = splitDbIMConversationMemberReadDaoP3.h3();
                String string2 = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                iSQLiteStatementCompileStatement = iMConvDBProxyH32.compileStatement(string2);
                if (iSQLiteStatementCompileStatement != null) {
                    try {
                        Iterator it4 = hashSet.iterator();
                        while (it4.hasNext()) {
                            SplitDbIMConversationMemberReadDao.y3(iSQLiteStatementCompileStatement, (ParticipantIndexInfo) it4.next());
                            iSQLiteStatementCompileStatement.executeInsert();
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z = false;
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl35", "insorumem1rea", "java/lang/Throwable", ProfileManager.VERSION);
                        splitDbIMConversationMemberReadDaoP3.loge("insertOrUpdateMemberRead", th);
                        IMMonitor.LIZLLL(splitDbIMConversationMemberReadDaoP3.imSdkContext, th);
                        return z;
                    }
                }
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl35", "insorumem1rea", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationMemberReadDaoP3.loge("insertOrUpdateMemberRead", th);
                IMMonitor.LIZLLL(splitDbIMConversationMemberReadDaoP3.imSdkContext, th);
                return z;
            }
            iSQLiteStatementCompileStatement = null;
            try {
                splitDbIMConversationMemberReadDaoP3.removeMemberNoTrans(str, arrayList);
                try {
                    splitDbIMConversationMemberReadDaoP3.logDbFlow("end");
                    splitDbIMConversationMemberReadDaoP3.getReportManager().reportDBCost("SplitDbIMConversationMemberReadDao.insertOrUpdateMemberRead(String,Map,NeedUpdateReadStateItem)", jCurrentTimeMillis);
                    splitDbIMConversationMemberReadDaoP3.h3().j3(iSQLiteDatabaseT3, "IMConversationMemberReadDao.insertOrUpdateMemberRead(String)", true);
                    splitDbIMConversationMemberReadDaoP3.h3().close(iSQLiteStatementCompileStatement2);
                    splitDbIMConversationMemberReadDaoP3.h3().close(iSQLiteStatementCompileStatement);
                    return true;
                } catch (Throwable th5) {
                    th = th5;
                    z = true;
                }
            } catch (Throwable th6) {
                th = th6;
                z = false;
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl35", "insorumem1rea", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationMemberReadDaoP3.loge("insertOrUpdateMemberRead", th);
                IMMonitor.LIZLLL(splitDbIMConversationMemberReadDaoP3.imSdkContext, th);
                return z;
            }
        } else {
            return false;
        }
    }
}
