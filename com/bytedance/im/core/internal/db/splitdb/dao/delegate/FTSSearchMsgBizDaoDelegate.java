package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import O.O;
import X.InterfaceC20411514n8;
import X.InterfaceC20431714qO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.splitdb.proxy.BaseSingleDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.search.FTSDBAB;
import com.bytedance.im.core.search.QueryConversationByMsgResultBuilder;
import com.bytedance.im.core.search.model.SearchResultByMsg;
import com.bytedance.im.core.search.split.FtsSplitDBProxy;
import com.bytedance.im.core.search.split.FtsSplitSearchMsgBizDao;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FTSSearchMsgBizDaoDelegate extends BaseDaoDelegate implements InterfaceC20411514n8 {
    public final FtsSplitSearchMsgBizDao x3() {
        return (FtsSplitSearchMsgBizDao) getInstance(FtsSplitSearchMsgBizDao.class);
    }

    @Override // X.InterfaceC20411514n8
    public final int X0() {
        Object objExecuteReadBlock = executeReadBlock("getMsgFtsCount", DbType.SPLIT_FTS, DbExePriority.LOW, 0, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$getMsgFtsCount$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDaoX3 = this.a.x3();
                ftsSplitSearchMsgBizDaoX3.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = 0;
                try {
                    ICursor iCursorX3 = ftsSplitSearchMsgBizDaoX3.g3().x3("SELECT COUNT(*) FROM fts_search_msg_biz", false, null);
                    if (iCursorX3 != null) {
                        if (iCursorX3.moveToFirst()) {
                            i = iCursorX3.getInt(0);
                        }
                    } else {
                        iCursorX3 = null;
                    }
                    ftsSplitSearchMsgBizDaoX3.getIMDbHelperMultiInstanceExt().close(iCursorX3);
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchMsgBizDao", "gmsftcou", "java/lang/Throwable", ProfileManager.VERSION);
                        ftsSplitSearchMsgBizDaoX3.loge("getMsgFtsCount", th);
                        IMMonitor.LIZLLL(ftsSplitSearchMsgBizDaoX3.imSdkContext, th);
                    } finally {
                        ftsSplitSearchMsgBizDaoX3.getIMDbHelperMultiInstanceExt().getClass();
                    }
                }
                ftsSplitSearchMsgBizDaoX3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "getMsgFtsCount", null);
                return Integer.valueOf(i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objExecuteReadBlock, "executeReadBlock(...)");
        return ((Number) objExecuteReadBlock).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTSSearchMsgBizDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20411514n8
    public final boolean LLZLLLL(List<Message> list) {
        return x3().i3(list);
    }

    @Override // X.InterfaceC20411514n8
    public final void H(final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        executeWrite("deleteAllMsgFts", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$deleteAllMsg$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDaoX3 = this.a.x3();
                String conversationId2 = conversationId;
                ftsSplitSearchMsgBizDaoX3.getClass();
                Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                boolean zDelete = false;
                try {
                    FtsSplitDBProxy ftsSplitDBProxyG3 = ftsSplitSearchMsgBizDaoX3.g3();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CONVERSATION_ID.getKey());
                    sb.append("=?");
                    zDelete = ftsSplitDBProxyG3.delete("fts_search_msg_biz", StringBuilderCache.release(sb), new String[]{conversationId2});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchMsgBizDao", "deleteAllMsg", "java/lang/Throwable", ProfileManager.VERSION);
                    ftsSplitSearchMsgBizDaoX3.loge("deleteAllMsgFts", th);
                }
                return Boolean.valueOf(zDelete);
            }
        });
    }

    @Override // X.InterfaceC20411514n8
    public final void batchDeleteMsg(final List<String> uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        executeWrite("batchDeleteMsgFts", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate.batchDeleteMsg.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean zV3;
                FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDaoX3 = FTSSearchMsgBizDaoDelegate.this.x3();
                List<String> uuids2 = uuids;
                ftsSplitSearchMsgBizDaoX3.getClass();
                Intrinsics.checkNotNullParameter(uuids2, "uuids");
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delete from fts_search_msg_biz where ");
                    sb.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_MSG_UUID.getKey());
                    sb.append(" in (");
                    sb.append(ftsSplitSearchMsgBizDaoX3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, uuids2));
                    sb.append(')');
                    zV3 = BaseSingleDBProxy.v3(ftsSplitSearchMsgBizDaoX3.g3(), StringBuilderCache.release(sb));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchMsgBizDao", "batchDeleteMsg", "java/lang/Throwable", ProfileManager.VERSION);
                    ftsSplitSearchMsgBizDaoX3.loge("batchDeleteMsgFts", th);
                    zV3 = false;
                }
                return Boolean.valueOf(zV3);
            }
        });
    }

    @Override // X.InterfaceC20411514n8
    public final void insertOrUpdate(final Message message) {
        if (message == null) {
            return;
        }
        executeWrite("insertOrUpdateMsgFts", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate.insertOrUpdate.1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return Boolean.valueOf(FTSSearchMsgBizDaoDelegate.this.x3().i3(CollectionsKt__CollectionsJVMKt.listOf(message)));
            }
        });
    }

    @Override // X.InterfaceC20411514n8
    public final void q2(final String str) {
        if (str != null && str.length() != 0) {
            executeWrite("deleteByMsgFtsUuid", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$deleteByMsgUuid$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return Boolean.valueOf(this.a.x3().h3(str));
                }
            });
        }
    }

    @Override // X.InterfaceC20411514n8
    public final void LLLLIIIILLL(final long j, final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        executeWrite("deleteAllMsgFtsByTime", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$deleteAllMsgByTime$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDaoX3 = this.a.x3();
                String conversationId2 = conversationId;
                long j2 = j;
                ftsSplitSearchMsgBizDaoX3.getClass();
                Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append("=? AND ");
                sb.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CREATED_TIME.getKey());
                sb.append("<?");
                boolean zDelete = false;
                try {
                    zDelete = ftsSplitSearchMsgBizDaoX3.g3().delete("fts_search_msg_biz", StringBuilderCache.release(sb), new String[]{conversationId2, String.valueOf(j2)});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchMsgBizDao", "deleteAllMsgByTime", "java/lang/Throwable", ProfileManager.VERSION);
                    ftsSplitSearchMsgBizDaoX3.loge("deleteMsgFtsByTime", th);
                }
                return Boolean.valueOf(zDelete);
            }
        });
    }

    @Override // X.InterfaceC20411514n8
    public final void d(final long j, final String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        executeWrite("deleteAllMsgByMinIndex", DbType.SPLIT_FTS, DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$deleteAllMsgByMinIndex$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDaoX3 = this.a.x3();
                String conversationId2 = conversationId;
                long j2 = j;
                ftsSplitSearchMsgBizDaoX3.getClass();
                Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CONVERSATION_ID.getKey());
                sb.append("=? AND ");
                sb.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_ORDER_INDEX.getKey());
                sb.append("<=?");
                boolean zDelete = false;
                try {
                    zDelete = ftsSplitSearchMsgBizDaoX3.g3().delete("fts_search_msg_biz", StringBuilderCache.release(sb), new String[]{conversationId2, String.valueOf(j2)});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.sea.spl15.FtsSplitSearchMsgBizDao", "deleteAllMsgByMinIndex", "java/lang/Throwable", ProfileManager.VERSION);
                    ftsSplitSearchMsgBizDaoX3.loge("deleteMsgFtsByTime", th);
                }
                return Boolean.valueOf(zDelete);
            }
        });
    }

    @Override // X.InterfaceC20411514n8
    public final void LLJILJIL(final int i, final long j, final String str) {
        executeWrite("deleteAllMsgByMinOrderIndex", DbType.SPLIT_FTS, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$deleteAllMsgByMinOrderIndex$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean z;
                FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDaoX3 = this.a.x3();
                String str2 = str;
                long j2 = j;
                int i2 = i;
                boolean zDelete = false;
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    new StringBuilder();
                    String strC = O.C(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CONVERSATION_ID.getKey(), "=? AND ", FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_ORDER_INDEX.getKey(), "<=? LIMIT ?");
                    String[] strArr = {str2, String.valueOf(j2), String.valueOf(i2)};
                    ISQLiteDatabase iSQLiteDatabaseT3 = null;
                    try {
                        iSQLiteDatabaseT3 = ftsSplitSearchMsgBizDaoX3.g3().t3("FtsSplitSearchMsgBizDao.deleteAllMsgByMinOrderIndex");
                        zDelete = ftsSplitSearchMsgBizDaoX3.g3().delete("fts_search_msg_biz", strC, strArr);
                    } finally {
                        try {
                            ftsSplitSearchMsgBizDaoX3.g3().j3(iSQLiteDatabaseT3, "FtsSplitSearchMsgBizDao.deleteAllMsgByMinOrderIndex", zDelete);
                            ftsSplitSearchMsgBizDaoX3.getReportManager().reportDBCost("FtsSplitSearchMsgBizDao.deleteAllMsgByMinOrderIndex(String,Long,Int)", jCurrentTimeMillis);
                        } catch (Throwable th) {
                        }
                    }
                    ftsSplitSearchMsgBizDaoX3.g3().j3(iSQLiteDatabaseT3, "FtsSplitSearchMsgBizDao.deleteAllMsgByMinOrderIndex", zDelete);
                    ftsSplitSearchMsgBizDaoX3.getReportManager().reportDBCost("FtsSplitSearchMsgBizDao.deleteAllMsgByMinOrderIndex(String,Long,Int)", jCurrentTimeMillis);
                }
                return Boolean.valueOf(zDelete);
            }
        });
    }

    @Override // X.InterfaceC20411514n8
    public final List LJJJJZI(final int i, final String str, final List list) {
        final List list2 = null;
        final List list3 = (List) executeReadBlock("queryConversationByMsg", DbType.SPLIT_FTS, DbExePriority.HIGH, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$queryConversationByMsg$ftsResult$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean z;
                List listListOf;
                boolean z2;
                boolean z3;
                ICursor iCursorX3;
                String[] strArrLJ;
                FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDaoX3 = this.a.x3();
                String str2 = str;
                List<Integer> list4 = list;
                List<Integer> list5 = list2;
                ftsSplitSearchMsgBizDaoX3.getClass();
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC20431714qO searchBridge = ftsSplitSearchMsgBizDaoX3.getBridge().getSearchBridge();
                if (searchBridge == null || (strArrLJ = searchBridge.LJ(str2, FTSDBAB.LIZIZ(ftsSplitSearchMsgBizDaoX3.imSdkContext))) == null || (listListOf = ArraysKt___ArraysKt.toList(strArrLJ)) == null) {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(str2);
                }
                StringBuilder sb = new StringBuilder("SELECT f.rowid,");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" fb.");
                FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn = FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CONVERSATION_ID;
                sb2.append(dBFTSSearchMsgBizColumn.getKey());
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" fb.");
                FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn2 = FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CREATED_TIME;
                sb3.append(dBFTSSearchMsgBizColumn2.getKey());
                sb3.append(',');
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" fb.");
                FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn3 = FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_ORDER_INDEX;
                sb4.append(dBFTSSearchMsgBizColumn3.getKey());
                sb4.append(" FROM fts_msg_index_table_new AS f");
                sb.append(StringBuilderCache.release(sb4));
                sb.append(" INNER JOIN fts_search_msg_biz AS fb WHERE f.rowid=fb.rowid AND f.search_content MATCH '");
                sb.append(ftsSplitSearchMsgBizDaoX3.getCommonUtil().LLLLIIL(listListOf, " AND "));
                sb.append("'");
                if (list4 != null && !list4.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(" AND fb.");
                    sb5.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_TYPE.getKey());
                    sb5.append(" IN (");
                    sb.append(StringBuilderCache.release(sb5));
                    sb.append(ftsSplitSearchMsgBizDaoX3.getCommonUtil().LLLLIIL(list4, Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb.append(")");
                }
                if (list5 != null && !list5.isEmpty()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(" AND fb.");
                    sb6.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_AWEME_TYPE.getKey());
                    sb6.append(" IN (");
                    sb.append(StringBuilderCache.release(sb6));
                    sb.append(ftsSplitSearchMsgBizDaoX3.getCommonUtil().LLLLIIL(list5, Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb.append(")");
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" ORDER BY fb.");
                sb7.append(dBFTSSearchMsgBizColumn2.getKey());
                sb7.append(" DESC");
                sb.append(StringBuilderCache.release(sb7));
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ftsSplitSearchMsgBizDaoX3.logd("queryConversationByMsg", string);
                ArrayList arrayList = new ArrayList();
                try {
                    iCursorX3 = ftsSplitSearchMsgBizDaoX3.g3().x3(string, false, null);
                } finally {
                    try {
                        iCursorX3 = null;
                        ftsSplitSearchMsgBizDaoX3.g3().close(iCursorX3);
                        ftsSplitSearchMsgBizDaoX3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "queryConversationByMsg", null);
                        return arrayList;
                    } catch (Throwable th) {
                    }
                }
                if (iCursorX3 != null) {
                    int columnIndex = iCursorX3.getColumnIndex("rowid");
                    int columnIndex2 = iCursorX3.getColumnIndex(dBFTSSearchMsgBizColumn.getKey());
                    int columnIndex3 = iCursorX3.getColumnIndex(dBFTSSearchMsgBizColumn2.getKey());
                    int columnIndex4 = iCursorX3.getColumnIndex(dBFTSSearchMsgBizColumn3.getKey());
                    while (iCursorX3.moveToNext()) {
                        int i2 = iCursorX3.getInt(columnIndex);
                        String string2 = iCursorX3.getString(columnIndex2);
                        if (string2 == null) {
                            string2 = "";
                        }
                        arrayList.add(new ConversationMsgFTSResult(i2, string2, iCursorX3.getLong(columnIndex4), iCursorX3.getLong(columnIndex3)));
                    }
                } else {
                    iCursorX3 = null;
                }
                ftsSplitSearchMsgBizDaoX3.g3().close(iCursorX3);
                ftsSplitSearchMsgBizDaoX3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "queryConversationByMsg", null);
                return arrayList;
            }
        });
        return (List) executeReadBlock("afterSearchConversationMsg", DbType.CONV, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$queryConversationByMsg$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                QueryConversationByMsgResultBuilder queryConversationByMsgResultBuilder = new QueryConversationByMsgResultBuilder(this.a.imSdkContext);
                List<ConversationMsgFTSResult> ftsResult = list3;
                Intrinsics.checkNotNull(ftsResult);
                int i2 = i;
                Intrinsics.checkNotNullParameter(ftsResult, "ftsResult");
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayList2 = new ArrayList();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (ConversationMsgFTSResult conversationMsgFTSResult : ftsResult) {
                    String str2 = conversationMsgFTSResult.LIZIZ;
                    int i3 = conversationMsgFTSResult.LIZ;
                    if (!linkedHashMap2.containsKey(str2)) {
                        linkedHashMap2.put(str2, Integer.valueOf(i3));
                    }
                    if (linkedHashMap.get(str2) == null) {
                        SearchResultByMsg searchResultByMsg = new SearchResultByMsg();
                        searchResultByMsg.a = str2;
                        long uidFromConversationId = queryConversationByMsgResultBuilder.getConversationModelMultiInstanceExt().getUidFromConversationId(str2);
                        if (uidFromConversationId > 0) {
                            searchResultByMsg.c = String.valueOf(uidFromConversationId);
                            searchResultByMsg.b = IMEnum.ConversationType.SINGLE_CHAT;
                        } else {
                            searchResultByMsg.b = IMEnum.ConversationType.GROUP_CHAT;
                            arrayList2.add(str2);
                        }
                        searchResultByMsg.h = conversationMsgFTSResult.LIZLLL;
                        arrayList.add(searchResultByMsg);
                        linkedHashMap.put(str2, searchResultByMsg);
                    }
                    List arrayList3 = (List) linkedHashMap3.get(str2);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(Long.valueOf(conversationMsgFTSResult.LIZJ));
                    linkedHashMap3.put(str2, arrayList3);
                }
                Triple triple = new Triple(linkedHashMap3, linkedHashMap2, arrayList2);
                Map map = (Map) triple.getFirst();
                Map map2 = (Map) triple.getSecond();
                List<String> list4 = (List) triple.getThird();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = map.entrySet().iterator();
                while (true) {
                    int size = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    String str3 = (String) entry.getKey();
                    List list5 = (List) entry.getValue();
                    SearchResultByMsg searchResultByMsg2 = (SearchResultByMsg) linkedHashMap.get(str3);
                    if (searchResultByMsg2 != null) {
                        if (list5 != null) {
                            size = list5.size();
                        }
                        long jB3 = queryConversationByMsgResultBuilder.getSPUtils().B3(str3);
                        if (jB3 > 0 && list5 != null) {
                            Iterator<T> it2 = list5.iterator();
                            while (it2.hasNext()) {
                                if (((Number) it2.next()).longValue() <= jB3) {
                                    size--;
                                }
                            }
                        }
                        searchResultByMsg2.d = size;
                        if (size == 1) {
                            Integer num = (Integer) map2.get(str3);
                            if (num != null) {
                                arrayList4.add(Integer.valueOf(num.intValue()));
                            }
                        } else if (size == 0) {
                            arrayList.remove(searchResultByMsg2);
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    for (Message message : queryConversationByMsgResultBuilder.s3().getMsgListByRowids(arrayList4)) {
                        SearchResultByMsg searchResultByMsg3 = (SearchResultByMsg) linkedHashMap.get(message.getConversationId());
                        if (searchResultByMsg3 != null) {
                            searchResultByMsg3.f = message;
                        }
                    }
                }
                if (!list4.isEmpty()) {
                    for (ConversationCoreInfo conversationCoreInfo : queryConversationByMsgResultBuilder.k3().getAll(list4)) {
                        SearchResultByMsg searchResultByMsg4 = (SearchResultByMsg) linkedHashMap.get(conversationCoreInfo.getConversationId());
                        if (searchResultByMsg4 != null) {
                            searchResultByMsg4.e = conversationCoreInfo;
                        }
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    SearchResultByMsg searchResultByMsg5 = (SearchResultByMsg) it3.next();
                    if (searchResultByMsg5.b == IMEnum.ConversationType.SINGLE_CHAT) {
                        Message message2 = searchResultByMsg5.f;
                        if (message2 != null && !message2.isSelf()) {
                            searchResultByMsg5.g = searchResultByMsg5.f.getSecSender();
                        } else {
                            Member memberQueryMember = queryConversationByMsgResultBuilder.n3().queryMember(searchResultByMsg5.a, searchResultByMsg5.c);
                            if (memberQueryMember != null) {
                                searchResultByMsg5.g = memberQueryMember.getSecUid();
                            }
                        }
                    }
                }
                if (i2 > 0 && arrayList.size() > i2) {
                    return arrayList.subList(0, i2);
                }
                return arrayList;
            }
        });
    }

    @Override // X.InterfaceC20411514n8
    public final List LJFF(final int i, final long j, final String str, final String str2, final List list) {
        final List list2 = null;
        final List list3 = (List) executeReadBlock("queryMsgByConversationId", DbType.SPLIT_FTS, DbExePriority.HIGH, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$queryMsgByConversationId$msgRowIdList$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                boolean z;
                List listListOf;
                boolean z2;
                boolean z3;
                ICursor iCursorX3;
                String[] strArrLJ;
                FtsSplitSearchMsgBizDao ftsSplitSearchMsgBizDaoX3 = this.a.x3();
                String str3 = str;
                String str4 = str2;
                List<Integer> list4 = list;
                List<Integer> list5 = list2;
                int i2 = i;
                long j2 = j;
                ftsSplitSearchMsgBizDaoX3.getClass();
                if (str4 != null && str4.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC20431714qO searchBridge = ftsSplitSearchMsgBizDaoX3.getIMClient().getBridge().getSearchBridge();
                if (searchBridge == null || (strArrLJ = searchBridge.LJ(str4, FTSDBAB.LIZIZ(ftsSplitSearchMsgBizDaoX3.imSdkContext))) == null || (listListOf = ArraysKt___ArraysKt.toList(strArrLJ)) == null) {
                    listListOf = CollectionsKt__CollectionsJVMKt.listOf(str4);
                }
                StringBuilder sb = new StringBuilder("SELECT f.rowid FROM fts_msg_index_table_new AS f INNER JOIN fts_search_msg_biz AS fb WHERE f.rowid=fb.rowid AND f.search_content MATCH '");
                sb.append(ftsSplitSearchMsgBizDaoX3.getCommonUtil().LLLLIIL(listListOf, " AND "));
                sb.append("'");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" AND fb.");
                sb2.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CONVERSATION_ID.getKey());
                sb2.append("='");
                sb2.append(str3);
                sb2.append('\'');
                sb.append(StringBuilderCache.release(sb2));
                if (list4 != null && !list4.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" AND fb.");
                    sb3.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_TYPE.getKey());
                    sb3.append(" IN (");
                    sb.append(StringBuilderCache.release(sb3));
                    sb.append(ftsSplitSearchMsgBizDaoX3.getCommonUtil().LLLLIIL(list4, Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb.append(")");
                }
                if (list5 != null && !list5.isEmpty()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" AND fb.");
                    sb4.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_AWEME_TYPE.getKey());
                    sb4.append(" IN (");
                    sb.append(StringBuilderCache.release(sb4));
                    sb.append(ftsSplitSearchMsgBizDaoX3.getCommonUtil().LLLLIIL(list5, Constants.ACCEPT_TIME_SEPARATOR_SP));
                    sb.append(")");
                }
                if (j2 > 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(" AND fb.");
                    sb5.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CREATED_TIME.getKey());
                    sb5.append('<');
                    sb5.append(j2);
                    sb.append(StringBuilderCache.release(sb5));
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" ORDER BY fb.");
                sb6.append(FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CREATED_TIME.getKey());
                sb6.append(" DESC");
                sb.append(StringBuilderCache.release(sb6));
                if (i2 > 0) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(" LIMIT ");
                    sb7.append(i2);
                    sb.append(StringBuilderCache.release(sb7));
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ftsSplitSearchMsgBizDaoX3.logd("queryMsgByConversationId", string);
                ArrayList arrayList = new ArrayList();
                try {
                    iCursorX3 = ftsSplitSearchMsgBizDaoX3.g3().x3(string, false, null);
                } finally {
                    try {
                        iCursorX3 = null;
                        ftsSplitSearchMsgBizDaoX3.getIMDBHelper().close(iCursorX3);
                        ftsSplitSearchMsgBizDaoX3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "SplitFTSSearchMsgBizDao.queryMsgByConversationId", null);
                        return arrayList;
                    } catch (Throwable th) {
                    }
                }
                if (iCursorX3 != null) {
                    int columnIndex = iCursorX3.getColumnIndex("rowid");
                    while (iCursorX3.moveToNext()) {
                        arrayList.add(Integer.valueOf(iCursorX3.getInt(columnIndex)));
                    }
                } else {
                    iCursorX3 = null;
                }
                ftsSplitSearchMsgBizDaoX3.getIMDBHelper().close(iCursorX3);
                ftsSplitSearchMsgBizDaoX3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "SplitFTSSearchMsgBizDao.queryMsgByConversationId", null);
                return arrayList;
            }
        });
        return (List) executeReadBlock("queryMsgByConversationId", DbType.MSG, DbExePriority.NORMAL, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$queryMsgByConversationId$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                FTSSearchMsgBizDaoDelegate fTSSearchMsgBizDaoDelegate = this.a;
                List<Integer> list4 = list3;
                Intrinsics.checkNotNull(list4);
                fTSSearchMsgBizDaoDelegate.getClass();
                ArrayList arrayList = new ArrayList();
                if (!list4.isEmpty()) {
                    List<Message> msgListByRowids = fTSSearchMsgBizDaoDelegate.s3().getMsgListByRowids(list4);
                    if (msgListByRowids == null) {
                        msgListByRowids = CollectionsKt__CollectionsKt.emptyList();
                    }
                    arrayList.addAll(msgListByRowids);
                }
                final AFLambdaS449S0000000_36 aFLambdaS449S0000000_36 = AFLambdaS449S0000000_36.get$arr$(3);
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator(aFLambdaS449S0000000_36) { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchMsgBizDaoDelegate$sam$java_util_Comparator$0
                    public final /* synthetic */ Function2 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS449S0000000_36, "function");
                        this.a = aFLambdaS449S0000000_36;
                    }

                    @Override // java.util.Comparator
                    public final /* synthetic */ int compare(Object obj, Object obj2) {
                        return ((Number) this.a.invoke(obj, obj2)).intValue();
                    }
                });
                return arrayList;
            }
        });
    }
}
