package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20391414jt;
import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.ConversationInitParam;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.exp.ImSupportThreadSettings;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationCoreDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationSettingDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.BaseSingleDBProxy;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.utils.CommonUtil;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbUpdateConversationParam;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.QueryConversationResultBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS167S1200000_41;
import kotlin.jvm.internal.ALambdaS217S1100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConversationDaoSplitDelegate extends BaseSplitDaoDelegate implements InterfaceC20391414jt {
    @Override // X.InterfaceC20391414jt
    public final int LIZLLL() {
        return -1;
    }

    @Override // X.InterfaceC20391414jt
    public final void delete(List<String> delConIDList) {
        Intrinsics.checkNotNullParameter(delConIDList, "delConIDList");
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateSubConversationShortId(String str, long j) {
        return false;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getAllRemainConversation() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> getAllConversationId() {
        return n3().getAllConversationId();
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getLatestConsultBoxConversation() {
        return (Conversation) CollectionsKt___CollectionsKt.firstOrNull(n3().M3(1, -1L, true));
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getLatestUserBoxConversation() {
        return (Conversation) CollectionsKt___CollectionsKt.firstOrNull(n3().M3(1, -1L, false));
    }

    @Override // X.InterfaceC20391414jt
    public final void LLLL() {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        splitDbIMConversationDaoN3.logDbFlow("deleteConversationsLastHintMsgUuid");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.putNull(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey());
            splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, null, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "delcon16lashinmsuu", "java/lang/Throwable", ProfileManager.VERSION);
            splitDbIMConversationDaoN3.loge("deleteConversationsLastHintMsgUuid", th);
            IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.deleteConversationsLastHintMsgUuid()", jCurrentTimeMillis);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationSortOrder() {
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        try {
            ArrayList arrayList = (ArrayList) n3().W3();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Conversation conversation = (Conversation) it.next();
                conversation.setSortOrder(C(conversation));
            }
            iSQLiteDatabaseT3 = h3().t3("updateConversationSortOrder");
            Iterator it2 = arrayList.iterator();
            boolean z = true;
            while (it2.hasNext()) {
                Conversation conversation2 = (Conversation) it2.next();
                if (!n3().updateConversationSortOrder(conversation2.getConversationId(), conversation2.getSortOrder())) {
                    z = false;
                }
            }
            h3().j3(iSQLiteDatabaseT3, "updateConversationSortOrder", z);
            return z;
        } catch (Throwable th) {
            h3().j3(iSQLiteDatabaseT3, "updateConversationSortOrder", false);
            throw th;
        }
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJJLI() {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        splitDbIMConversationDaoN3.logi("getAllFoldedConversations");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.getKey());
            sb2.append("=1");
            sb.append(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(sb);
            SplitDbIMConversationDao.z3("", sb);
            splitDbIMConversationDaoN3.A3("", sb);
            splitDbIMConversationDaoN3.y3("", sb);
            sb.append(splitDbIMConversationDaoN3.T3(""));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getAllFoldedConversations()", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getAllFoldedConversations()", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LLZZZIL() {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        splitDbIMConversationDaoN3.logDbFlow("getUnreadConversationList");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
            sb2.append(">0");
            sb.append(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(sb);
            SplitDbIMConversationDao.C3("", sb);
            SplitDbIMConversationDao.z3("", sb);
            splitDbIMConversationDaoN3.A3("", sb);
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadConversationList()", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadConversationList()", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final Map<String, Integer> getAllConversationIdMap() {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        splitDbIMConversationDaoN3.logDbFlow("getAllConversationIdMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("  ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn2 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED;
            sb3.append(dBConversationColumn2.getKey());
            sb3.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{"0"});
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                int columnIndex2 = iCursorX3.getColumnIndex(dBConversationColumn2.getKey());
                while (iCursorX3.moveToNext()) {
                    String string2 = iCursorX3.getString(columnIndex);
                    if (string2 != null) {
                        linkedHashMap.put(string2, Integer.valueOf(iCursorX3.getInt(columnIndex2)));
                    }
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getAllConversationIdMap()", jCurrentTimeMillis);
                return linkedHashMap;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getAllConversationIdMap()", jCurrentTimeMillis);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.bytedance.im.core.model.Conversation] */
    @Override // X.InterfaceC20391414jt
    public final Conversation getLatestSingleConversation() {
        Conversation conversation;
        Conversation conversation2;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ?? F3 = 0;
        Conversation conversation3 = null;
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
            sb2.append('=');
            sb2.append(IMEnum.ConversationType.SINGLE_CHAT);
            sb.append(StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(sb);
            SplitDbIMConversationDao.z3("", sb);
            splitDbIMConversationDaoN3.A3("", sb);
            sb.append(splitDbIMConversationDaoN3.T3(""));
            sb.append(" LIMIT 1");
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    F3 = splitDbIMConversationDaoN3.F3(iCursorX3, new IMConversationBuildParams(), null);
                    conversation3 = F3;
                }
                conversation2 = conversation3;
                iCursor = iCursorX3;
            } else {
                conversation2 = null;
            }
            splitDbIMConversationDaoN3.h3().close(iCursor);
            conversation = conversation2;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "glatsincon3", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("getLatestSingleConversation", th);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
            } finally {
                splitDbIMConversationDaoN3.h3().close(F3);
            }
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getLatestSingleConversation()", jCurrentTimeMillis);
        return conversation;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> l1() {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        splitDbIMConversationDaoN3.logDbFlow("getUnreadStrangerBoxConversationList");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb2.append("=0");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
            sb3.append("=1");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
            sb4.append(">0");
            sb.append(StringBuilderCache.release(sb4));
            if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" AND ");
                sb5.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                sb5.append("=0");
                sb.append(StringBuilderCache.release(sb5));
            }
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadStrangerBoxConversationList()", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadStrangerBoxConversationList()", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final int LLJIJIL() {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorX3 = null;
        int i = 0;
        try {
            StringBuilder sb = new StringBuilder("SELECT COUNT(*) FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" INNER JOIN conversation_setting AS ");
            sb2.append("setting");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" ON conversation_list.");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append('=');
            sb4.append("setting");
            sb4.append('.');
            sb4.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" WHERE (");
            sb5.append("setting");
            sb5.append('.');
            sb5.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.getKey());
            sb.append(StringBuilderCache.release(sb5));
            sb.append(" LIKE '%\"is_garbage_conv\":\"1\"%')");
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" AND ((");
            sb6.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb6.append("=1");
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" AND ");
            sb7.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
            sb7.append('=');
            sb7.append(IMEnum.ConversationType.SINGLE_CHAT);
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(") OR (");
            sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
            sb8.append("=1");
            sb.append(StringBuilderCache.release(sb8));
            if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" AND ");
                sb9.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                sb9.append("=0");
                sb.append(StringBuilderCache.release(sb9));
            }
            sb.append("))");
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(" AND ");
            sb10.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey());
            sb10.append(">0");
            sb.append(StringBuilderCache.release(sb10));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                iCursorX3.moveToFirst();
                i = iCursorX3.getInt(0);
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursorX3);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getGarbageStrangerCount()", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursorX3);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getGarbageStrangerCount()", jCurrentTimeMillis);
        return i;
    }

    @Override // X.InterfaceC20391414jt
    public final Map<String, UnReadCountInfo> getBizUnreadCount() {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (splitDbIMConversationDaoN3.getIMClient().getBridge().imReduction()) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            sb2.append("conversation");
            sb2.append('.');
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID;
            sb2.append(dBConversationColumn.getKey());
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(',');
            sb3.append("conversation");
            sb3.append('.');
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn2 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT;
            sb3.append(dBConversationColumn2.getKey());
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(',');
            sb4.append("conversation");
            sb4.append('.');
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn3 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR;
            sb4.append(dBConversationColumn3.getKey());
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(',');
            sb5.append("conversation");
            sb5.append('.');
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn4 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID;
            sb5.append(dBConversationColumn4.getKey());
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(',');
            sb6.append("conversation");
            sb6.append('.');
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn5 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID;
            sb6.append(dBConversationColumn5.getKey());
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" FROM conversation_list AS ");
            sb7.append("conversation");
            sb.append(StringBuilderCache.release(sb7));
            Intrinsics.checkNotNull(sb);
            splitDbIMConversationDaoN3.D3("", sb);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(" AND ");
            sb8.append("conversation");
            sb8.append('.');
            sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
            sb8.append(">0");
            sb.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(" AND ");
            sb9.append("conversation");
            sb9.append('.');
            sb9.append(dBConversationColumn2.getKey());
            sb9.append(">0");
            sb.append(StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(" AND ");
            sb10.append("conversation");
            sb10.append('.');
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn6 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME;
            sb10.append(dBConversationColumn6.getKey());
            sb10.append(">0");
            sb.append(StringBuilderCache.release(sb10));
            try {
                long expiredTime = splitDbIMConversationDaoN3.getIMClient().getBridge().getExpiredTime();
                if (expiredTime > 0) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(" AND ");
                    sb11.append("conversation");
                    sb11.append('.');
                    sb11.append(dBConversationColumn6.getKey());
                    sb11.append(">=");
                    sb11.append(expiredTime);
                    sb.append(StringBuilderCache.release(sb11));
                }
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(" AND ");
                sb12.append("conversation");
                sb12.append('.');
                sb12.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey());
                sb12.append(">0");
                sb.append(StringBuilderCache.release(sb12));
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                    int columnIndex2 = iCursorX3.getColumnIndex(dBConversationColumn2.getKey());
                    int columnIndex3 = iCursorX3.getColumnIndex(dBConversationColumn3.getKey());
                    int columnIndex4 = iCursorX3.getColumnIndex(dBConversationColumn4.getKey());
                    int columnIndex5 = iCursorX3.getColumnIndex(dBConversationColumn5.getKey());
                    while (iCursorX3.moveToNext()) {
                        String string2 = iCursorX3.getString(columnIndex);
                        if (string2 == null) {
                            string2 = "";
                        }
                        int i = iCursorX3.getInt(columnIndex2);
                        String string3 = iCursorX3.getString(columnIndex3);
                        map.put(string2, iCursorX3.getString(columnIndex4));
                        map2.put(string2, iCursorX3.getString(columnIndex5));
                        UnReadCountInfo unReadCountInfo = new UnReadCountInfo();
                        unReadCountInfo.LIZ = i;
                        unReadCountInfo.LIZIZ(string3);
                        linkedHashMap.put(string2, unReadCountInfo);
                    }
                    splitDbIMConversationDaoN3.J3(linkedHashMap, map, map2);
                } else {
                    iCursorX3 = null;
                }
                splitDbIMConversationDaoN3.h3().close(iCursorX3);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "gbizunrcou", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("getBizUnreadCount", th);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getBizUnreadCount()", jCurrentTimeMillis);
                    return linkedHashMap;
                } finally {
                    splitDbIMConversationDaoN3.h3().close((ICursor) null);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getBizUnreadCount()", jCurrentTimeMillis);
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01de A[LOOP:1: B:41:0x01d8->B:43:0x01de, LOOP_END] */
    @Override // X.InterfaceC20391414jt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long mayTrimStranger() {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationDaoSplitDelegate.mayTrimStranger():long");
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversation(Conversation conversation) {
        return updateConversation(conversation, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConversationDaoSplitDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJIJJLI(Set<Long> uidSet) {
        Intrinsics.checkNotNullParameter(uidSet, "uidSet");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationBySortOrder(long j) {
        return n3().getConversationBySortOrderByType(null, j);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean markDeleteConversation(String str) {
        return n3().markDeleteConversation(str);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean markSoftDeleteConversation(Conversation conversation) {
        String conversationId;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        return ((Boolean) h3().u3("IMConversationDaoSplitDelegate.markSoftDeleteConversation", new ALambdaS167S1200000_41(this, conversation, conversationId, 1))).booleanValue();
    }

    @Override // X.InterfaceC20391414jt
    public final boolean regulateSortOrder(Conversation conversation) {
        if (conversation == null || conversation.getSortOrder() == C(conversation)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationSortOrder(Conversation conversation) {
        if (conversation == null) {
            return true;
        }
        return n3().updateConversationSortOrder(conversation.getConversationId(), C(conversation));
    }

    @Override // X.InterfaceC20391414jt
    public final long C(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        long jL = getAspectWrapper().l(conversation, "IMConversationDaoSplitDelegate.generateConversationSortOrder");
        if (jL <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sortOrder abnormal: ");
            sb.append(jL);
            logi(StringBuilderCache.release(sb));
        }
        conversation.setSortOrder(jL);
        return jL;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean deleteConversation(String str) {
        String str2;
        boolean zBooleanValue = ((Boolean) h3().u3("IMConversationDaoSplitDelegate.deleteConversation", new ALambdaS217S1100000_41(this, str, 4))).booleanValue();
        if (zBooleanValue) {
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            iMMessageDBProxy.v3(str2, "IMConversationDaoSplitDelegate.deleteConversation", new ALambdaS217S1100000_41(this, str, 3));
        }
        return zBooleanValue;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean dissolveConversation(String str) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zD4 = false;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dissolveConversation:");
            sb.append(str);
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            zD4 = splitDbIMConversationDaoN3.d4(IMEnum.ConversationStatus.Dissolve.set(splitDbIMConversationDaoN3.S3(str), 1), str);
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.dissolveConversation(String)", jCurrentTimeMillis);
        return zD4;
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getConversation(String str) {
        return n3().getConversation(str, true, false);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean softDeleteConversation(String str) {
        boolean zDeleteConversation = n3().deleteConversation(str);
        if (zDeleteConversation) {
            getIMConversationMemberDaoDelegate().deleteConversation(str);
            getGroupMemberHelper().i3(str);
            p3().deleteConversation(str);
            q3().delete(str);
            getIMConversationCoreDaoDelegate().delete(str);
        }
        return zDeleteConversation;
    }

    @Override // X.InterfaceC20391414jt
    public final void LJIIZILJ(Conversation conversation) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_INBOX_TYPE.getKey(), Integer.valueOf(conversation.getInboxType()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb.append("=?");
            splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{conversation.getConversationId()});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl1", "updateConversationInboxType", "java/lang/Exception", ProfileManager.VERSION);
            IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, e);
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationInboxType(Conversation)", jCurrentTimeMillis);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJJJJLI(Conversation conversation) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String conversationId = conversation.getConversationId();
        if (conversationId == null || conversationId.length() == 0) {
            return false;
        }
        boolean zIsMember = conversation.isMember();
        int memberCount = conversation.getMemberCount();
        String memberStr = conversation.getMemberStr();
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.getKey(), Integer.valueOf(zIsMember ? 1 : 0));
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MEMBER_COUNT.getKey(), Integer.valueOf(memberCount));
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_PARTICIPANT.getKey(), memberStr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
        sb.append("=?");
        int iUpdate = splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{conversationId});
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationMemberInfo(Conversation)", jCurrentTimeMillis);
        if (iUpdate > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJLJJI(String str) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("transformStrangerConversation: ");
        sb.append(str);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey(), (Integer) 0);
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_STRANGER_VERSION.getKey(), (Integer) 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        int iUpdate = splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str});
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.transformStrangerConversation(String)", jCurrentTimeMillis);
        if (iUpdate <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean deleteAllStranger(int i) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        splitDbIMConversationDaoN3.logDbFlow("inbox: 0");
        try {
            Iterator it = ((ArrayList) splitDbIMConversationDaoN3.Q3(0, false)).iterator();
            while (it.hasNext()) {
                splitDbIMConversationDaoN3.deleteConversation((String) it.next());
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.deleteAllStranger(Int)", jCurrentTimeMillis);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "delalstr6", "java/lang/Throwable", ProfileManager.VERSION);
            splitDbIMConversationDaoN3.loge("deleteAllStranger", th);
            IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
            return false;
        }
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> getLeakConvIdList(List<String> list) {
        boolean z;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            List<String> allConversationId = splitDbIMConversationDaoN3.getAllConversationId();
            if (((ArrayList) allConversationId).isEmpty()) {
                return list;
            }
            Set set = CollectionsKt___CollectionsKt.toSet(allConversationId);
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (!set.contains(str)) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "gleacon8idli", "java/lang/Throwable", ProfileManager.VERSION);
            splitDbIMConversationDaoN3.loge("Exception when getLeakConvIdList " + th);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // X.InterfaceC20391414jt
    public final boolean leaveConversation(String str) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveConversation:");
        sb.append(str);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.getKey(), (Integer) 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
            z = false;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.leaveConversation(String)", jCurrentTimeMillis);
        return z;
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> LJIIJ(long j) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            String[] strArr = {String.valueOf(j)};
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                while (iCursorX3.moveToNext()) {
                    String string2 = iCursorX3.getString(columnIndex);
                    if (string2 != null) {
                        arrayList.add(string2);
                    }
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getThreadIdList(Long)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getThreadIdList(Long)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJJ(boolean z) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ISQLiteDatabase iSQLiteDatabase = null;
        try {
            ISQLiteDatabase iSQLiteDatabaseT3 = h3().t3("deleteAllMarkedConversationWithSplit");
            try {
                if (z) {
                    IMConvDBProxy iMConvDBProxyH3 = h3();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                    sb.append("=1");
                    iMConvDBProxyH3.delete("conversation_list", StringBuilderCache.release(sb), null);
                } else {
                    arrayList.addAll(n3().L3());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (n3().deleteConversation(str)) {
                            q3().delete(str);
                            m3().delete(str);
                            o3().deleteConversation(str);
                            p3().deleteConversation(str);
                        }
                    }
                }
                h3().j3(iSQLiteDatabaseT3, "deleteAllMarkedConversationWithSplit", true);
                if (!z) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        s3().forceDeleteAllMsg((String) it2.next());
                    }
                }
                return true;
            } catch (Throwable th) {
                th = th;
                iSQLiteDatabase = iSQLiteDatabaseT3;
                h3().j3(iSQLiteDatabase, "deleteAllMarkedConversationWithSplit", false);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJJJJ(long j) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        if (j <= 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.getKey());
            sb2.append("=?");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey());
            sb3.append(">?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ORDER BY ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey());
            sb4.append(" DESC");
            sb.append(StringBuilderCache.release(sb4));
            String[] strArr = {String.valueOf(j), "0"};
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List LJJJLIIL(IMConversationBuildParams iMConversationBuildParams) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iMConversationBuildParams == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SELECT * FROM conversation_list");
            splitDbIMConversationDaoN3.D3("", sb2);
            sb.append((CharSequence) sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
            sb3.append(">0");
            sb.append(StringBuilderCache.release(sb3));
            if (iMConversationBuildParams.queryConversationType != -1) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
                sb4.append("!=");
                sb4.append(iMConversationBuildParams.queryConversationType);
                sb.append(StringBuilderCache.release(sb4));
            }
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                while (iCursorX3.moveToNext()) {
                    arrayList.add(splitDbIMConversationDaoN3.F3(iCursorX3, iMConversationBuildParams, null));
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.consumeAllUnreadConversation(IMConversationBuildParams,Consumer)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.consumeAllUnreadConversation(IMConversationBuildParams,Consumer)", jCurrentTimeMillis);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bytedance.im.core.model.Conversation] */
    @Override // X.InterfaceC20391414jt
    public final Conversation getConversation(long j) {
        Conversation conversation;
        Conversation conversation2;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ?? F3 = 0;
        Conversation conversation3 = null;
        ICursor iCursor = null;
        if (j < 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shortId: ");
        sb.append(j);
        sb.append(", fullInfo: ");
        sb.append(true);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        try {
            StringBuilder sb2 = new StringBuilder("SELECT * FROM conversation_list");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SHORT_ID.getKey());
            sb3.append('=');
            sb3.append(j);
            sb2.append(StringBuilderCache.release(sb3));
            if (splitDbIMConversationDaoN3.getCommonUtil().m3()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" AND ");
                sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                sb4.append("=0");
                sb2.append(StringBuilderCache.release(sb4));
            }
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                    iMConversationBuildParams.LIZIZ(true);
                    F3 = splitDbIMConversationDaoN3.F3(iCursorX3, iMConversationBuildParams, null);
                    conversation3 = F3;
                }
                conversation2 = conversation3;
                iCursor = iCursorX3;
            } else {
                conversation2 = null;
            }
            splitDbIMConversationDaoN3.h3().close(iCursor);
            conversation = conversation2;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "gcon3", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("getConversation", th);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
            } finally {
                splitDbIMConversationDaoN3.h3().close(F3);
            }
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getConversation(Long,Boolean,Boolean)", jCurrentTimeMillis);
        return conversation;
    }

    @Override // X.InterfaceC20391414jt
    public final long getConversationMinIndex(String str) {
        boolean z;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V1;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    j = iCursorX3.getLong(iCursorX3.getColumnIndex(dBConversationColumn.getKey()));
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationMinIndex(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationMinIndex(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // X.InterfaceC20391414jt
    public final long getConversationReadIndex(String str) {
        boolean z;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = -1;
        if (z) {
            return -1L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConversationReadIndex, cid:");
        sb.append(str);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ICursor iCursor = null;
        try {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V1;
            sb3.append(dBConversationColumn.getKey());
            sb3.append(" FROM conversation_list");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb4.append("=?");
            sb2.append(StringBuilderCache.release(sb4));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    j = iCursorX3.getLong(iCursorX3.getColumnIndex(dBConversationColumn.getKey()));
                }
                iCursor = iCursorX3;
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationReadIndex(String)", jCurrentTimeMillis);
        } finally {
            try {
                return j;
            } finally {
            }
        }
        return j;
    }

    @Override // X.InterfaceC20391414jt
    public final long getConversationUnreadCount(String str) {
        boolean z;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        long j = 0;
        if (z) {
            return 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConversationUnreadCount, cid: ");
        sb.append(str);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ICursor iCursor = null;
        try {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT;
            sb3.append(dBConversationColumn.getKey());
            sb3.append(" FROM conversation_list");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb4.append("=?");
            sb2.append(StringBuilderCache.release(sb4));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                if (iCursorX3.moveToFirst()) {
                    j = iCursorX3.getLong(iCursorX3.getColumnIndex(dBConversationColumn.getKey()));
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationUnreadCount(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationUnreadCount(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> getUnreadThreadRootMsgUuidList(long j) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j < 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_UUID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey());
            sb4.append(">?");
            sb.append(StringBuilderCache.release(sb4));
            String[] strArr = {String.valueOf(j), "0"};
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                while (iCursorX3.moveToNext()) {
                    String string2 = iCursorX3.getString(columnIndex);
                    if (string2 != null) {
                        arrayList.add(string2);
                    }
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadThreadRootMsgUuidList(Long)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadThreadRootMsgUuidList(Long)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean hasLocalConversation(String str) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        boolean z2 = false;
        if (str == null || str.length() == 0) {
            return false;
        }
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(dBConversationColumn.getKey());
            sb3.append("=?");
            sb.append(StringBuilderCache.release(sb3));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, new String[]{str});
            if (iCursorX3 != null) {
                if (iCursorX3.getCount() <= 0) {
                    z = false;
                }
                iCursor = iCursorX3;
                z2 = z;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.logDbFlow("cid:" + str + ", result:" + z2);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.hasLocalConversation(String,Boolean)", jCurrentTimeMillis);
                return z2;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.logDbFlow("cid:" + str + ", result:" + z2);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.hasLocalConversation(String,Boolean)", jCurrentTimeMillis);
        return z2;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean insertConversation(Conversation conversation) {
        String conversationId;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertConversation:");
            sb.append(conversation.getConversationId());
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            ContentValues contentValues = splitDbIMConversationDaoN3.I3(conversation);
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            conversation.getLegalUid();
            iMConvDBProxyH3.getClass();
            Intrinsics.checkNotNullParameter(contentValues, "contentValues");
            ISQLiteDatabase iSQLiteDatabaseLLJLLL = iMConvDBProxyH3.LLJLLL(true);
            iMConvDBProxyH3.getReportManager().m3();
            if (iSQLiteDatabaseLLJLLL != null && iSQLiteDatabaseLLJLLL.isOpen()) {
                try {
                    long jN3 = iMConvDBProxyH3.n3(contentValues, iSQLiteDatabaseLLJLLL, "conversation_list", null);
                    iMConvDBProxyH3.getReportManager().n3(DbType.CONV, "insert");
                    if (jN3 >= 0) {
                        z = true;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.pro15.bas7", "inswchuid", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("insert, table:");
                    sb2.append("conversation_list");
                    sb2.append(", nullColumnHack:");
                    sb2.append((String) null);
                    iMConvDBProxyH3.loge(StringBuilderCache.release(sb2), th);
                    iMConvDBProxyH3.o3(th);
                    iMConvDBProxyH3.getReportManager().l3("insert", th, null, DbType.CONV);
                }
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.insertConversation(Conversation)", jCurrentTimeMillis);
            if (z && conversation != null) {
                if (conversation.getSettingInfo() != null) {
                    q3().insertOrUpdate(conversation.getSettingInfo());
                } else if (conversation != null) {
                }
                if (conversation.getCoreInfo() != null) {
                    m3().insertOrUpdate(conversation.getCoreInfo());
                    return z;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d0  */
    @Override // X.InterfaceC20391414jt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean insertOrUpdateConversation(com.bytedance.im.core.model.Conversation r15) {
        /*
            r14 = this;
            com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao r8 = r14.n3()
            r8.getClass()
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.String r0 = r15.getConversationId()
            r9 = 1
            r4 = 0
            if (r0 == 0) goto L9c
            int r0 = r0.length()
            if (r0 == 0) goto L9c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "insertConversation:"
            r1.append(r0)
            java.lang.String r0 = r15.getConversationId()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r8.logDbFlow(r0)
            android.content.ContentValues r4 = r8.I3(r15)
            com.bytedance.im.core.internal.db.splitdb.proxy.IMConvDBProxy r10 = r8.h3()
            r15.getLegalUid()
            r10.getClass()
            java.lang.String r11 = "conversation_list"
            java.lang.String r0 = "contentValues"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r1 = r10.LLJLLL(r9)
            java.lang.String r7 = "replace"
            com.bytedance.im.core.report.ReportManager r0 = r10.getReportManager()
            r0.m3()
            if (r1 == 0) goto Ld0
            boolean r0 = r1.isOpen()
            if (r0 == 0) goto Ld0
            r6 = 0
            long r12 = r10.r3(r4, r1, r11, r6)     // Catch: java.lang.Throwable -> L9d
            com.bytedance.im.core.report.ReportManager r1 = r10.getReportManager()     // Catch: java.lang.Throwable -> L9d
            com.bytedance.im.core.db.thread.DbType r0 = com.bytedance.im.core.db.thread.DbType.CONV     // Catch: java.lang.Throwable -> L9d
            r1.n3(r0, r7)     // Catch: java.lang.Throwable -> L9d
            r4 = 0
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r0 < 0) goto Ld0
        L6e:
            com.bytedance.im.core.report.ReportManager r1 = r8.getReportManager()
            java.lang.String r0 = "SplitDbIMConversationDao.insertOrUpdateConversation(Conversation)"
            r1.reportDBCost(r0, r2)
            r4 = r9
            if (r4 == 0) goto L9c
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r15.getCoreInfo()
            if (r0 == 0) goto L8b
            com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationCoreDao r1 = r14.m3()
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r15.getCoreInfo()
            r1.insertOrUpdate(r0)
        L8b:
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r15.getSettingInfo()
            if (r0 == 0) goto L9c
            com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationSettingDao r1 = r14.q3()
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r15.getSettingInfo()
            r1.insertOrUpdate(r0)
        L9c:
            return r4
        L9d:
            r5 = move-exception
            java.lang.String r9 = "c.b.i.co.in.db.sp.pro15.bas7"
            java.lang.String r4 = "repwchuid"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r9, r4, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "replace, table:"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = ", nullColumnHack:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r10.loge(r0, r5)
            r10.o3(r5)
            com.bytedance.im.core.report.ReportManager r1 = r10.getReportManager()
            com.bytedance.im.core.db.thread.DbType r0 = com.bytedance.im.core.db.thread.DbType.CONV
            r1.l3(r7, r5, r6, r0)
        Ld0:
            r9 = 0
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationDaoSplitDelegate.insertOrUpdateConversation(com.bytedance.im.core.model.Conversation):boolean");
    }

    @Override // X.InterfaceC20391414jt
    public final void s(List<? extends Conversation> list) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            try {
                List<Conversation> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UPDATE conversation_list SET ");
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey());
                sb2.append("=CASE");
                sb.append(StringBuilderCache.release(sb2));
                for (Conversation conversation : listFilterNotNull) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" WHEN '");
                    sb3.append(conversation.getConversationId());
                    sb3.append("' THEN '");
                    sb3.append(conversation.getLabelListStr());
                    sb3.append('\'');
                    sb.append(StringBuilderCache.release(sb3));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" END WHERE ");
                sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb4.append(" IN (");
                sb.append(StringBuilderCache.release(sb4));
                CommonUtil commonUtil = splitDbIMConversationDaoN3.getCommonUtil();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                Iterator it = listFilterNotNull.iterator();
                while (it.hasNext()) {
                    String conversationId = ((Conversation) it.next()).getConversationId();
                    if (conversationId == null) {
                        conversationId = "";
                    }
                    arrayList.add(conversationId);
                }
                sb.append(commonUtil.Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
                sb.append(")");
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                BaseSingleDBProxy.v3(iMConvDBProxyH3, string);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.batchUpdateConversationLabel(List)", jCurrentTimeMillis);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "batucon3lab", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("batchUpdateConversationLabel", th);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
            }
        }
    }

    @Override // X.InterfaceC20391414jt
    public final List<Long> s2(int i) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        splitDbIMConversationDaoN3.logDbFlow("getAllConversationShortId");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_SHORT_ID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb3.append("=0");
            sb.append(StringBuilderCache.release(sb3));
            Intrinsics.checkNotNull(sb);
            SplitDbIMConversationDao.z3("", sb);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ORDER BY ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.getKey());
            sb4.append(" DESC");
            sb.append(StringBuilderCache.release(sb4));
            if (i > 0) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" LIMIT ");
                sb5.append(i);
                sb.append(StringBuilderCache.release(sb5));
            }
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                while (iCursorX3.moveToNext()) {
                    arrayList.add(Long.valueOf(iCursorX3.getLong(columnIndex)));
                }
                iCursor = iCursorX3;
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getAllConversationShortId(Int)", jCurrentTimeMillis);
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversation(List<? extends Conversation> list) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list.isEmpty()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("list: ");
        sb.append(list.size());
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        try {
            iSQLiteDatabaseT3 = splitDbIMConversationDaoN3.h3().t3("updateConversation.batch");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                splitDbIMConversationDaoN3.updateConversation((Conversation) it.next(), false);
            }
            splitDbIMConversationDaoN3.h3().j3(iSQLiteDatabaseT3, "updateConversation.batch", true);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ucon3", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("updateConversation.batch", th);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
            } finally {
                splitDbIMConversationDaoN3.h3().j3(iSQLiteDatabaseT3, "updateConversation.batch", false);
            }
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversation(List)", jCurrentTimeMillis);
        return true;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationLocalExt(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String conversationId = conversation.getConversationId();
        boolean z = true;
        boolean z2 = false;
        if (conversationId != null && conversationId.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateConversationLocalExt:");
            sb.append(conversation.getConversationId());
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.getKey();
                ConvertUtils convertUtils = splitDbIMConversationDaoN3.getConvertUtils();
                Map<String, String> localExt = conversation.getLocalExt();
                convertUtils.getClass();
                contentValues.put(key, ConvertUtils.s3(localExt));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb2.append("=?");
                if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversation.getConversationId()}) <= 0) {
                    z = false;
                }
                try {
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationLocalExt(Conversation)", jCurrentTimeMillis);
                    return z;
                } catch (Throwable th) {
                    th = th;
                    z2 = z;
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ucon3locext1", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("updateConversationLocalExt", th);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    return z2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return z2;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationMinIndexAndLocalExt(Conversation conversation) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V1.getKey(), Long.valueOf(conversation.getMinIndex()));
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V2.getKey(), Long.valueOf(conversation.getMinIndexV2()));
            String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.getKey();
            ConvertUtils convertUtils = splitDbIMConversationDaoN3.getConvertUtils();
            Map<String, String> localExt = conversation.getLocalExt();
            convertUtils.getClass();
            contentValues.put(key, ConvertUtils.s3(localExt));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb.append("=?");
            if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{conversation.getConversationId()}) > 0) {
                z = true;
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationMinIndexAndLocalExt(Conversation)", jCurrentTimeMillis);
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ucon3minindandlocext1", "java/lang/Throwable", ProfileManager.VERSION);
            splitDbIMConversationDaoN3.loge("updateConversationMinIndexAndLocalExt", th);
            IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
            return z;
        }
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateLastMsgToConversation(Message message) {
        String conversationId;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        boolean z = true;
        boolean z2 = false;
        if (conversationId != null && conversationId.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLastMsgToConversation:");
            sb.append(conversationId);
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX_V1.getKey(), Long.valueOf(message.getIndex()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey(), Long.valueOf(message.getCreatedAt()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.getKey(), message.getUuid());
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.getKey(), Long.valueOf(message.getOrderIndex()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_STATUS.getKey(), Integer.valueOf(IMEnum.ConversationStatus.Display.set(splitDbIMConversationDaoN3.S3(conversationId), 0)));
                if (splitDbIMConversationDaoN3.getIMClient().getBridge().isEnableMessageNotFloatAndNotHint() && splitDbIMConversationDaoN3.getAspectWrapper().w2(message, "SplitDbIMConversationDao.updateLastMsgToConversation")) {
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey(), message.getUuid());
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb2.append("=?");
                if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId}) <= 0) {
                    z = false;
                }
                try {
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateLastMsgToConversation(Message)", jCurrentTimeMillis);
                    return z;
                } catch (Throwable th) {
                    th = th;
                    z2 = z;
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ulasmstcon3", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("updateLastMsgToConversation", th);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    return z2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[Catch: all -> 0x00d1, TryCatch #1 {all -> 0x00d1, blocks: (B:20:0x0055, B:21:0x0058, B:25:0x0063, B:26:0x0067, B:28:0x0077, B:30:0x007f, B:32:0x0094, B:31:0x0082, B:34:0x009a, B:35:0x009e), top: B:48:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a A[Catch: all -> 0x00d1, TryCatch #1 {all -> 0x00d1, blocks: (B:20:0x0055, B:21:0x0058, B:25:0x0063, B:26:0x0067, B:28:0x0077, B:30:0x007f, B:32:0x0094, B:31:0x0082, B:34:0x009a, B:35:0x009e), top: B:48:0x0055 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC20391414jt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.im.core.model.Conversation> S0(com.bytedance.im.core.db.model.ConversationInitParam r20) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationDaoSplitDelegate.S0(com.bytedance.im.core.db.model.ConversationInitParam):java.util.List");
    }

    @Override // X.InterfaceC20391414jt
    public final int W1(List<? extends Set<String>> list) {
        int i;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT COUNT(*) FROM conversation_list");
                List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listFilterNotNull) {
                    if (!((Set) obj).isEmpty()) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    sb.append(" WHERE");
                }
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Set set = (Set) next;
                    sb.append(" (");
                    int i4 = 0;
                    for (Object obj2 : set) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey());
                        sb2.append(" LIKE '%");
                        sb2.append((String) obj2);
                        sb2.append("%'");
                        sb.append(StringBuilderCache.release(sb2));
                        if (i4 < set.size() - 1) {
                            sb.append(" OR ");
                        }
                        i4 = i5;
                    }
                    sb.append(")");
                    if (i2 < arrayList.size() - 1) {
                        sb.append(" AND ");
                    }
                    i2 = i3;
                }
                Intrinsics.checkNotNull(sb);
                SplitDbIMConversationDao.z3("", sb);
                if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                    sb.append(" AND " + SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey() + "=0");
                }
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    if (iCursorX3.moveToFirst()) {
                        i = iCursorX3.getInt(iCursorX3.getColumnIndex("COUNT(*)"));
                    } else {
                        i = 0;
                    }
                } else {
                    i = 0;
                    iCursorX3 = null;
                }
                splitDbIMConversationDaoN3.h3().close(iCursorX3);
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "glab1con3cou", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("getLabeledConversationCount", th);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    splitDbIMConversationDaoN3.h3().close((ICursor) null);
                    i = 0;
                } catch (Throwable th2) {
                    splitDbIMConversationDaoN3.h3().close((ICursor) null);
                    throw th2;
                }
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getLabeledConversationCount(List)", jCurrentTimeMillis);
            return i;
        }
        return 0;
    }

    @Override // X.InterfaceC20391414jt
    public final void batchUpdateConversationBizUnreadCount(Map<String, UnReadCountInfo> map) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!((HashMap) map).isEmpty()) {
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((HashMap) map).entrySet()) {
                    String str = (String) entry.getKey();
                    UnReadCountInfo unReadCountInfo = (UnReadCountInfo) entry.getValue();
                    if (str != null && unReadCountInfo != null) {
                        linkedHashMap.put(str, unReadCountInfo);
                    }
                }
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UPDATE conversation_list SET ");
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.getKey());
                sb2.append("=CASE");
                sb.append(StringBuilderCache.release(sb2));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    String str2 = (String) entry2.getKey();
                    UnReadCountInfo unReadCountInfo2 = (UnReadCountInfo) entry2.getValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" WHEN '");
                    sb3.append(str2);
                    sb3.append("' THEN ");
                    sb3.append(unReadCountInfo2.LIZ);
                    sb.append(StringBuilderCache.release(sb3));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" END WHERE ");
                sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb4.append(" IN (");
                sb.append(StringBuilderCache.release(sb4));
                sb.append(splitDbIMConversationDaoN3.getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, CollectionsKt___CollectionsKt.toList(linkedHashMap.keySet())));
                sb.append(")");
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                BaseSingleDBProxy.v3(iMConvDBProxyH3, string);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "batucon3bizunrcou", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("batchUpdateConversationBizUnreadCount", th);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.batchUpdateConversationBizUnreadCount(Map)", jCurrentTimeMillis);
        }
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getLastUnreadConversationByTargetLabel(List<String> list) throws Throwable {
        ICursor iCursorX3;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        conversationF3 = null;
        conversationF3 = null;
        conversationF3 = null;
        Conversation conversationF3 = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT CONV.* FROM ");
            sb.append("conversation_list");
            sb.append(" AS CONV INNER JOIN ");
            sb.append("conversation_setting");
            sb.append(" AS SETTING ON CONV.");
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb.append(" = SETTING.");
            sb.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
            sb.append(" WHERE ");
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                sb.append("(");
                int i = 0;
                for (String str : list) {
                    sb.append("CONV.");
                    sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey());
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
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb.append("=");
            sb.append(0);
            sb.append(" AND CONV.");
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
            sb.append("=");
            sb.append(0);
            if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                sb.append(" AND CONV.");
                sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                sb.append("=");
                sb.append(0);
            }
            if (splitDbIMConversationDaoN3.getFoldGroupBoxManager().g3()) {
                sb.append(" AND CONV.");
                sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.getKey());
                sb.append("=");
                sb.append(0);
            }
            if (splitDbIMConversationDaoN3.getIMClient().getOptions().enableNotDisplayConversation) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" AND ");
                sb2.append(splitDbIMConversationDaoN3.O3(""));
                sb.append(StringBuilderCache.release(sb2));
            }
            sb.append(" AND CONV.");
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.getKey());
            sb.append(">0");
            sb.append(" ORDER BY CONV.");
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey());
            sb.append(" DESC, ");
            sb.append("CONV.");
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
            sb.append(" DESC");
            sb.append(" LIMIT ");
            sb.append(1);
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                try {
                    try {
                        if (iCursorX3.moveToNext()) {
                            conversationF3 = splitDbIMConversationDaoN3.F3(iCursorX3, new IMConversationBuildParams(), null);
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl1", "glasunrcon3btarlab", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getLastUnreadConversationByTargetLabel ");
                        sb3.append(e);
                        splitDbIMConversationDaoN3.loge(StringBuilderCache.release(sb3));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, e);
                        splitDbIMConversationDaoN3.h3().close(iCursorX3);
                        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getLastUnreadConversationByTargetLabel(List,Boolean)", jCurrentTimeMillis);
                        return conversationF3;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorX3;
                    splitDbIMConversationDaoN3.h3().close(iCursor);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorX3 = null;
        } catch (Throwable th2) {
            th = th2;
            splitDbIMConversationDaoN3.h3().close(iCursor);
            throw th;
        }
        splitDbIMConversationDaoN3.h3().close(iCursorX3);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getLastUnreadConversationByTargetLabel(List,Boolean)", jCurrentTimeMillis);
        return conversationF3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cd, code lost:
    
        r6 = r5.getLastMessage();
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    @Override // X.InterfaceC20391414jt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.im.core.stranger.StrangerBox getStrangerBox(int r20) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationDaoSplitDelegate.getStrangerBox(int):com.bytedance.im.core.stranger.StrangerBox");
    }

    @Override // X.InterfaceC20391414jt
    public final Map<String, Pair<Long, Integer>> getTopConversation(int i) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(' ');
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn2 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_SHORT_ID;
            sb3.append(dBConversationColumn2.getKey());
            sb3.append(',');
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(' ');
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn3 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE;
            sb4.append(dBConversationColumn3.getKey());
            sb4.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb4));
            Intrinsics.checkNotNull(sb);
            SplitDbIMConversationDao.z3("", sb);
            splitDbIMConversationDaoN3.A3("", sb);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ORDER ");
            sb5.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
            sb5.append(" DESC");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" LIMIT ");
            sb6.append(i);
            sb.append(StringBuilderCache.release(sb6));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                int columnIndex2 = iCursorX3.getColumnIndex(dBConversationColumn2.getKey());
                int columnIndex3 = iCursorX3.getColumnIndex(dBConversationColumn3.getKey());
                while (iCursorX3.moveToNext()) {
                    String string2 = iCursorX3.getString(columnIndex);
                    if (string2 != null) {
                        linkedHashMap.put(string2, new Pair(Long.valueOf(iCursorX3.getLong(columnIndex2)), Integer.valueOf(iCursorX3.getInt(columnIndex3))));
                    }
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getTopConversation(Int)", jCurrentTimeMillis);
                return linkedHashMap;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getTopConversation(Int)", jCurrentTimeMillis);
        return linkedHashMap;
    }

    @Override // X.InterfaceC20391414jt
    public final void markStrangerRead(int i) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inbox: ");
        sb.append(0);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.addAll(splitDbIMConversationDaoN3.Q3(0, true));
            StringBuilder sb2 = new StringBuilder("UPDATE conversation_list SET");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(' ');
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
            sb3.append("=0,");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(' ');
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V1.getKey());
            sb4.append('=');
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX_V1.getKey());
            sb4.append(',');
            sb2.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(' ');
            sb5.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V2.getKey());
            sb5.append('=');
            sb5.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MAX_INDEX_V2.getKey());
            sb5.append(',');
            sb2.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(' ');
            sb6.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.getKey());
            sb6.append('=');
            sb6.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_BADGE_COUNT.getKey());
            sb2.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" WHERE ");
            sb7.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb7.append("=1");
            sb2.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(" AND ");
            sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_INBOX_TYPE.getKey());
            sb8.append('=');
            sb8.append(0);
            sb2.append(StringBuilderCache.release(sb8));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            BaseSingleDBProxy.v3(iMConvDBProxyH3, string);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "marstr6rea", "java/lang/Throwable", ProfileManager.VERSION);
            splitDbIMConversationDaoN3.loge("markStrangerRead", th);
            IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.markStrangerRead(Int)", jCurrentTimeMillis);
        r3().deleteAll(arrayList);
        s3().markLocalMsgRead(arrayList);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean removeAllTargetLocalExt(List<String> list) {
        Map mutableMap;
        List listFilterNotNull;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID;
            sb2.append(dBConversationColumn.getKey());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(' ');
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn2 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO;
            sb3.append(dBConversationColumn2.getKey());
            sb3.append(" FROM conversation_list");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
            sb4.append("=?");
            sb.append(StringBuilderCache.release(sb4));
            boolean z2 = true;
            String[] strArr = {String.valueOf(IMEnum.ConversationType.GROUP_CHAT)};
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                int columnIndex2 = iCursorX3.getColumnIndex(dBConversationColumn2.getKey());
                while (iCursorX3.moveToNext()) {
                    String string2 = iCursorX3.getString(columnIndex);
                    Map<String, String> mapConvertMap = GsonUtil.convertMap(iCursorX3.getString(columnIndex2));
                    if (mapConvertMap != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapConvertMap)) != null) {
                        if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
                            Iterator it = listFilterNotNull.iterator();
                            while (it.hasNext()) {
                                mutableMap.remove((String) it.next());
                            }
                        }
                        if (!splitDbIMConversationDaoN3.updateLocalExt(string2, new HashMap(mutableMap))) {
                            z2 = false;
                        }
                    }
                }
                iCursor = iCursorX3;
            }
            z = z2;
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.removeAllTargetLocalExt(List)", jCurrentTimeMillis);
                return z;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.removeAllTargetLocalExt(List)", jCurrentTimeMillis);
        return z;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationRead(Conversation conversation) {
        String conversationId;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null && conversationId.length() != 0) {
            String conversationId2 = conversation.getConversationId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(conversationId2);
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey(), Long.valueOf(conversation.getUnreadCount()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V1.getKey(), Long.valueOf(conversation.getReadIndex()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V2.getKey(), Long.valueOf(conversation.getReadIndexV2()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getReadBadgeCount()));
                if (splitDbIMConversationDaoN3.getCommonUtil().h3()) {
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.getKey(), Long.valueOf(conversation.getBizUnreadCount()));
                }
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantUnreadBadgeCount()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadImportantBadgeCount()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadImportantUnreadBadgeCount()));
                Map<String, String> localExt = conversation.getLocalExt();
                Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                if (conversation.getReadBadgeCount() > 0 && !TextUtils.equals(localExt.get("s:read_badge_count_update"), ProfileManager.VERSION)) {
                    localExt.put("s:read_badge_count_update", ProfileManager.VERSION);
                    String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.getKey();
                    splitDbIMConversationDaoN3.getConvertUtils().getClass();
                    contentValues.put(key, ConvertUtils.s3(localExt));
                    splitDbIMConversationDaoN3.logi("read badge count updated");
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb2.append("=?");
                if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId2}) > 0) {
                    z = true;
                }
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationRead(Conversation)", jCurrentTimeMillis);
                return z;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ucon3rea", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("updateConversationRead", th);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x03ea  */
    @Override // X.InterfaceC20391414jt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long computeUnreadCount(com.bytedance.im.core.model.Conversation r37) {
        /*
            Method dump skipped, instructions count: 1139
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationDaoSplitDelegate.computeUnreadCount(com.bytedance.im.core.model.Conversation):long");
    }

    @Override // X.InterfaceC20391414jt
    public final void LLZIL(long j, String str) {
        n3().LLZIL(j, str);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getAllConversationByInboxType(int i, boolean z) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC20391414jt
    public final void updateConversationLastHintMsgUuid(String str, String str2) {
        n3().updateConversationLastHintMsgUuid(str, str2);
    }

    @Override // X.InterfaceC20391414jt
    public final void updateConversationLastShowMsgUuid(Conversation conversation, Message message) {
        n3().updateConversationLastShowMsgUuid(conversation, message);
    }

    @Override // X.InterfaceC20391414jt
    public final List getConsultBoxConversation(int i, long j) {
        return n3().M3(20, j, true);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationBySortOrderByType(int[] iArr, long j) {
        return n3().getConversationBySortOrderByType(iArr, j);
    }

    @Override // X.InterfaceC20391414jt
    public final List getUserBoxConversation(int i, long j) {
        return n3().M3(20, j, false);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationSortOrder(String str, long j) {
        return n3().updateConversationSortOrder(str, j);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateLocalExt(String str, Map<String, String> map) {
        return n3().updateLocalExt(str, map);
    }

    @Override // X.InterfaceC20391414jt
    public final void M(Conversation conversation, Message message) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        String conversationId = conversation.getConversationId();
        if (conversationId != null && conversationId.length() != 0 && message != null) {
            splitDbIMConversationDaoN3.LLZIL(message.getCreatedAt(), conversationId);
        }
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getConversation(String str, boolean z) {
        return n3().getConversation(str, z, false);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversation(Conversation conversation, boolean z) {
        if (n3().updateConversation(conversation, z)) {
            if (conversation != null) {
                if (conversation.getSettingInfo() != null) {
                    q3().insertOrUpdate(conversation.getSettingInfo());
                } else if (conversation == null) {
                    return true;
                }
                if (conversation.getCoreInfo() != null) {
                    m3().insertOrUpdate(conversation.getCoreInfo());
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJJJJJ(int i, String str) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        if (str == null || str.length() == 0) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS.getKey(), Integer.valueOf(i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
        sb.append("=?");
        if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{str}) > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean addOrRemoveConversationFromFoldBox(String str, int i) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOrRemoveConversationFromFoldedBox:");
        sb.append(str);
        splitDbIMConversationDaoN3.logi(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_FOLDED.getKey(), Integer.valueOf(i));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        int iUpdate = splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str});
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.addOrRemoveConversationFromFoldBox(String,Int)", jCurrentTimeMillis);
        if (iUpdate > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean moveOutConversationFromStrangerBox(String str, int i) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeConversationFromStrangerBox:");
        sb.append(str);
        splitDbIMConversationDaoN3.logi(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey(), Integer.valueOf(i));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
            z = false;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.moveOutConversationFromStrangerBox(String,Int)", jCurrentTimeMillis);
        return z;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean setConversationDisplayed(String str, int i) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zD4 = false;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setConversationDisplayed conversationId: ");
            sb.append(str);
            sb.append(", displayed: ");
            sb.append(i);
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            zD4 = splitDbIMConversationDaoN3.d4(IMEnum.ConversationStatus.Display.set(splitDbIMConversationDaoN3.S3(str), i), str);
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.setConversationDisplayed(String,Int)", jCurrentTimeMillis);
        return zD4;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean setConversationTime(String str, long j) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str == null || str.length() == 0 || j <= 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        sb.append(", updateTime:");
        sb.append(j);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey(), Long.valueOf(j));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
            z = false;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.setConversationTime(String,Long)", jCurrentTimeMillis);
        return z;
    }

    @Override // X.InterfaceC20391414jt
    public final void updateConversationBizUnreadCount(String str, long j) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.getKey(), Long.valueOf(j));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb.append("=?");
            splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{str});
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationBizUnreadCount(String,Long)", jCurrentTimeMillis);
        }
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationTicket(String str, String str2) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_TICKET.getKey(), str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
        sb2.append("=?");
        if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
            z = false;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationTicket(String,String)", jCurrentTimeMillis);
        return z;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationRange(int i, int i2) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (splitDbIMConversationDaoN3.getIMClient().getOptions().paginationLoad && splitDbIMConversationDaoN3.getIMClient().isPagination()) {
            ArrayList arrayList = new ArrayList();
            ICursor iCursor = null;
            try {
                ICursor iCursorX3 = splitDbIMConversationDaoN3.h3().x3(splitDbIMConversationDaoN3.R3(i, i2), false, null);
                if (iCursorX3 != null) {
                    if (ImSdkHighFreqSqlOpt2AB.LIZ(splitDbIMConversationDaoN3.imSdkContext)) {
                        splitDbIMConversationDaoN3.b4(iCursorX3, arrayList, null);
                    } else {
                        splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                    }
                    iCursor = iCursorX3;
                }
            } finally {
                try {
                    splitDbIMConversationDaoN3.h3().close(iCursor);
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationRange(Int,Int)", jCurrentTimeMillis);
                    return arrayList;
                } catch (Throwable th) {
                }
            }
            splitDbIMConversationDaoN3.h3().close(iCursor);
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationRange(Int,Int)", jCurrentTimeMillis);
            return arrayList;
        }
        splitDbIMConversationDaoN3.logDbFlow("failed");
        return new ArrayList();
    }

    @Override // X.InterfaceC20391414jt
    public final boolean setConversationHasMore(String str, boolean z) {
        int i;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = true;
        boolean z3 = false;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setConversationNoMore, cid:");
            sb.append(str);
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_HAS_MORE.getKey();
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                contentValues.put(key, Integer.valueOf(i));
                StringBuilder sb2 = new StringBuilder();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb3.append("=?");
                sb2.append(StringBuilderCache.release(sb3));
                if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" AND ");
                    sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                    sb4.append("=?");
                    sb2.append(StringBuilderCache.release(sb4));
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(str);
                if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                    arrayList.add("0");
                }
                if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, sb2.toString(), (String[]) arrayList.toArray(new String[0])) <= 0) {
                    z2 = false;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.setConversationHasMore(String,Boolean)", jCurrentTimeMillis);
                return z2;
            } catch (Throwable th2) {
                th = th2;
                z3 = z2;
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "secon3hamor", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("setConversationNoMore", th);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                return z3;
            }
        }
        return z3;
    }

    @Override // X.InterfaceC20391414jt
    public final List LJJIIZ(int i, long j) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb2.append("=0");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
            sb3.append("=0");
            sb.append(StringBuilderCache.release(sb3));
            Intrinsics.checkNotNull(sb);
            SplitDbIMConversationDao.z3("", sb);
            splitDbIMConversationDaoN3.A3("", sb);
            splitDbIMConversationDaoN3.B3("", sb);
            splitDbIMConversationDaoN3.y3("", sb);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
            sb4.append(">0");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
            sb5.append(dBConversationColumn.getKey());
            sb5.append('<');
            sb5.append(j);
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" ORDER BY ");
            sb6.append(dBConversationColumn.getKey());
            sb6.append(" DESC,");
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(' ');
            sb7.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
            sb7.append(" DESC");
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(" LIMIT ");
            sb8.append(i);
            sb.append(StringBuilderCache.release(sb8));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadConversationList(Long,Int,Boolean)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadConversationList(Long,Int,Boolean)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean LJJIJIL(Conversation conversation, DbUpdateConversationParam dbUpdateConversationParam) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        boolean z = false;
        if (conversation != null && dbUpdateConversationParam != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ContentValues contentValues = new ContentValues();
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID;
            contentValues.put(dBConversationColumn.getKey(), conversation.getConversationId());
            if (dbUpdateConversationParam.LIZ) {
                String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.getKey();
                ConvertUtils convertUtils = splitDbIMConversationDaoN3.getConvertUtils();
                Map<String, String> localExt = conversation.getLocalExt();
                convertUtils.getClass();
                contentValues.put(key, ConvertUtils.s3(localExt));
            }
            if (dbUpdateConversationParam.LIZIZ) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey(), Long.valueOf(conversation.getSortOrder()));
            }
            if (dbUpdateConversationParam.LIZJ) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX_V1.getKey(), Long.valueOf(conversation.getLastMessageIndex()));
            }
            if (dbUpdateConversationParam.LIZLLL) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey(), Long.valueOf(conversation.getUpdatedTime()));
            }
            if (dbUpdateConversationParam.LJ) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.getKey(), conversation.getLastShowMessageUuid());
            }
            if (dbUpdateConversationParam.LJFF) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_MSG_ORDER_INDEX.getKey(), Long.valueOf(conversation.getLastMessageOrderIndex()));
            }
            if (dbUpdateConversationParam.LJI) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_STATUS.getKey(), Integer.valueOf(conversation.getStatus()));
            }
            if (dbUpdateConversationParam.LJII) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey(), conversation.getLastHintMessageUuid());
            }
            if (dbUpdateConversationParam.LJIIIIZZ) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey(), Long.valueOf(conversation.getOrderTimestamp()));
            }
            if (dbUpdateConversationParam.LJIIIZ) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V1.getKey(), Long.valueOf(conversation.getMinIndex()));
            }
            if (dbUpdateConversationParam.LJIIJ) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey(), Integer.valueOf(conversation.getDeleted()));
            }
            if (dbUpdateConversationParam.LJIIJJI) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantBadgeCount()));
            }
            if (dbUpdateConversationParam.LJIIL) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()));
            }
            if (dbUpdateConversationParam.LJIILIIL) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantUnreadBadgeCount()));
            }
            if (dbUpdateConversationParam.LJIILJJIL) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey(), Long.valueOf(conversation.getUnreadCount()));
            }
            if (dbUpdateConversationParam.LJIILLIIL) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MEMBER_COUNT.getKey(), Integer.valueOf(conversation.getMemberCount()));
            }
            if (dbUpdateConversationParam.LJIIZILJ) {
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.getKey(), Integer.valueOf(conversation.isMember() ? 1 : 0));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(dBConversationColumn.getKey());
            sb.append("=?");
            if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{conversation.getConversationId()}) > 0) {
                z = true;
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversation(Conversation,DbUpdateConversationParam)", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // X.InterfaceC20391414jt
    public final List Y1(int i, List list) {
        boolean z;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey());
            sb2.append(" IS NULL");
            sb.append(StringBuilderCache.release(sb2));
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listFilterNotNull) {
                if (!((Set) obj).isEmpty()) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Set set = (Set) next;
                sb.append(" OR (");
                int i4 = 0;
                for (Object obj2 : set) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey());
                    sb3.append(" NOT LIKE '%");
                    sb3.append((String) obj2);
                    sb3.append("%'");
                    sb.append(StringBuilderCache.release(sb3));
                    if (i4 < set.size() - 1) {
                        sb.append(" AND ");
                    }
                    i4 = i5;
                }
                sb.append(")");
                i2 = i3;
            }
            if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                sb.append(" AND " + SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey() + "=0");
            }
            Intrinsics.checkNotNull(sb);
            SplitDbIMConversationDao.z3("", sb);
            sb.append(splitDbIMConversationDaoN3.T3(""));
            sb.append(" LIMIT " + i);
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursor = null;
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
            splitDbIMConversationDaoN3.h3().close(iCursor);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "galunl2con16", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("getAllUnlabeledConversations2", th);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
            } finally {
                splitDbIMConversationDaoN3.h3().close((ICursor) null);
            }
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getAllUnlabeledConversations(List,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<String> getAllConversationId(boolean z, int i) {
        int i2;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAllConversationId, stranger: ");
        sb.append(z);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SELECT ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID;
            sb3.append(dBConversationColumn.getKey());
            sb3.append(" FROM conversation_list");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb4.append('=');
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            sb4.append(i2);
            sb2.append(StringBuilderCache.release(sb4));
            Intrinsics.checkNotNull(sb2);
            SplitDbIMConversationDao.z3("", sb2);
            if (splitDbIMConversationDaoN3.getCommonUtil().m3()) {
                if (i != 1) {
                    if (i == 2) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(" AND ");
                        sb5.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                        sb5.append("=1");
                        sb2.append(StringBuilderCache.release(sb5));
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(" AND ");
                    sb6.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                    sb6.append("=0");
                    sb2.append(StringBuilderCache.release(sb6));
                }
            }
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                int columnIndex = iCursorX3.getColumnIndex(dBConversationColumn.getKey());
                while (iCursorX3.moveToNext()) {
                    String string2 = iCursorX3.getString(columnIndex);
                    if (string2 != null) {
                        arrayList.add(string2);
                    }
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getAllConversationId(Boolean,Int)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getAllConversationId(Boolean,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getNewestConversationByLabels(List<String> labels, int i) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            sb2.append("conversation");
            sb2.append(".* FROM conversation_list AS ");
            sb2.append("conversation");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" INNER JOIN conversation_setting AS ");
            sb3.append("setting");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" ON ");
            sb4.append("conversation");
            sb4.append('.');
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb4.append('=');
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("setting");
            sb5.append('.');
            sb5.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
            sb.append(StringBuilderCache.release(sb5));
            sb.append(" WHERE (");
            int i2 = 0;
            for (Object obj : CollectionsKt___CollectionsKt.filterNotNull(labels)) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("conversation");
                sb6.append('.');
                sb6.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey());
                sb6.append(" LIKE '%");
                sb6.append((String) obj);
                sb6.append("%'");
                sb.append(StringBuilderCache.release(sb6));
                if (i2 < r14.size() - 1) {
                    sb.append(" OR ");
                }
                i2 = i3;
            }
            sb.append(")");
            Intrinsics.checkNotNull(sb);
            SplitDbIMConversationDao.C3("conversation", sb);
            splitDbIMConversationDaoN3.A3("conversation", sb);
            splitDbIMConversationDaoN3.B3("conversation", sb);
            splitDbIMConversationDaoN3.y3("conversation", sb);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" AND ");
            sb7.append("conversation");
            sb7.append('.');
            sb7.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MEMBER_COUNT.getKey());
            sb7.append("<21");
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(" ORDER BY ");
            sb8.append("conversation");
            sb8.append('.');
            sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey());
            sb8.append(" DESC,");
            sb.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(' ');
            sb9.append("conversation");
            sb9.append('.');
            sb9.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
            sb9.append(" DESC");
            sb.append(StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(" LIMIT ");
            sb10.append(i);
            sb.append(StringBuilderCache.release(sb10));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getNewestConversationByLabels(List,Int)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getNewestConversationByLabels(List,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getStrangerBoxNormalConversations(int i, long j) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStrangerNormalBoxConversations limit=");
        sb.append(0);
        sb.append(", timestamp=");
        sb.append(0L);
        splitDbIMConversationDaoN3.logi(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb2 = new StringBuilder("SELECT * FROM conversation_list");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb3.append("=0");
            sb2.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
            sb4.append("=1");
            sb2.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME;
            sb5.append(dBConversationColumn.getKey());
            sb5.append(">=");
            sb5.append(0L);
            sb2.append(StringBuilderCache.release(sb5));
            if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                sb6.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                sb6.append("=0");
                sb2.append(StringBuilderCache.release(sb6));
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" ORDER BY ");
            sb7.append(dBConversationColumn.getKey());
            sb7.append(" DESC");
            sb2.append(StringBuilderCache.release(sb7));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getStrangerBoxNormalConversations(Int,Long)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getStrangerBoxNormalConversations(Int,Long)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final int o(List<String> list, boolean z) {
        int i;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            ICursor iCursor = null;
            try {
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT sum(");
                sb2.append("conversation");
                sb2.append('.');
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
                sb2.append(')');
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" AS ");
                sb3.append("count");
                sb3.append(" FROM conversation_list AS ");
                sb3.append("conversation");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" INNER JOIN conversation_setting AS ");
                sb4.append("setting");
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" ON ");
                sb5.append("conversation");
                sb5.append('.');
                sb5.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb5.append('=');
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("setting");
                sb6.append('.');
                sb6.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
                sb.append(StringBuilderCache.release(sb6));
                sb.append(" WHERE (");
                int i2 = 0;
                for (Object obj : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("conversation");
                    sb7.append('.');
                    sb7.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey());
                    sb.append(StringBuilderCache.release(sb7));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(" LIKE '%");
                    sb8.append((String) obj);
                    sb8.append("%'");
                    sb.append(StringBuilderCache.release(sb8));
                    if (i2 < list.size() - 1) {
                        sb.append(" OR ");
                    }
                    i2 = i3;
                }
                sb.append(")");
                Intrinsics.checkNotNull(sb);
                SplitDbIMConversationDao.C3("conversation", sb);
                splitDbIMConversationDaoN3.A3("conversation", sb);
                splitDbIMConversationDaoN3.B3("conversation", sb);
                splitDbIMConversationDaoN3.y3("conversation", sb);
                if (z) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(" AND ");
                    sb9.append("setting");
                    sb9.append('.');
                    sb9.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.getKey());
                    sb9.append("=1");
                    sb.append(StringBuilderCache.release(sb9));
                }
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(" AND ");
                sb10.append("conversation");
                sb10.append('.');
                sb10.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
                sb10.append(">0");
                sb.append(StringBuilderCache.release(sb10));
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    if (iCursorX3.moveToFirst()) {
                        i = iCursorX3.getInt(iCursorX3.getColumnIndex("count"));
                    } else {
                        i = 0;
                    }
                    iCursor = iCursorX3;
                } else {
                    i = 0;
                }
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "gtarlab1con38unrcou", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("getTargetLabeledConvsUnreadCount", th);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    splitDbIMConversationDaoN3.h3().close((ICursor) null);
                    i = 0;
                } finally {
                    splitDbIMConversationDaoN3.h3().close((ICursor) null);
                }
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getTargetLabledConvsUnreadCount(List,Boolean)", jCurrentTimeMillis);
            return i;
        }
        return 0;
    }

    @Override // X.InterfaceC20391414jt
    public final Conversation getConversation(String str, boolean z, boolean z2) {
        return n3().getConversation(str, true, z2);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationBelowSortOrder(long j, long j2, int i) {
        return n3().getConversationBelowSortOrder(null, j, j2, i, false);
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationMinIndex(String str, long j, long j2) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(str);
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V1.getKey(), Long.valueOf(j));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V2.getKey(), Long.valueOf(j2));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb2.append("=?");
                if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
                    z = false;
                }
                try {
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationMinIndex(String,Long,Long)", jCurrentTimeMillis);
                    return z;
                } catch (Throwable th) {
                    th = th;
                    z2 = z;
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ucon3minind", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("updateConversationMinIndex", th);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    return z2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return z2;
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateDraft(String str, String str2, long j) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(str);
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            try {
                ContentValues contentValues = new ContentValues();
                String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_DRAFTED_TIME.getKey();
                if (j < 0) {
                    j = 0;
                }
                contentValues.put(key, Long.valueOf(j));
                String key2 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_DRAFT_CONTENT.getKey();
                if (str2 == null) {
                    str2 = "";
                }
                contentValues.put(key2, str2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb2.append("=?");
                if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) <= 0) {
                    z = false;
                }
                try {
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateDraft(String,String,Long)", jCurrentTimeMillis);
                    return z;
                } catch (Throwable th) {
                    th = th;
                    z2 = z;
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "udr", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("updateDraft", th);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    return z2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return z2;
    }

    @Override // X.InterfaceC20391414jt
    public final Pair<List<Conversation>, Boolean> LJIJ(int[] iArr, long j, int i) {
        boolean z;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAllConversationBelowSortOrder in splitDb start. maxSortOrder: ");
        sb.append(j);
        sb.append(", limit: ");
        sb.append(i);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        boolean z2 = false;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SELECT * FROM conversation_list");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" WHERE ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey());
            sb3.append(" < ");
            sb3.append(j);
            sb2.append(StringBuilderCache.release(sb3));
            if (iArr != null) {
                if (iArr.length != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" AND ");
                    sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
                    sb4.append(" IN (");
                    sb2.append(StringBuilderCache.release(sb4));
                    int length = iArr.length;
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < length) {
                        int i4 = i3 + 1;
                        sb2.append(iArr[i2]);
                        if (i3 < iArr.length - 1) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        i2++;
                        i3 = i4;
                    }
                    sb2.append(")");
                }
            }
            sb2.append(" and ");
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
            sb2.append("=");
            sb2.append(0);
            sb2.append(splitDbIMConversationDaoN3.T3(""));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" LIMIT ");
            sb5.append(i);
            sb2.append(StringBuilderCache.release(sb5));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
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
                Intrinsics.checkNotNull(iMConversationBuildParams);
                splitDbIMConversationDaoN3.G3(iCursorX3, iMConversationBuildParams, arrayList, null);
                iCursor = iCursorX3;
                z2 = true;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.logd("getAllConversationBelowSortOrder in splitDb end. result size: " + arrayList.size());
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("getConversationBelowSortOrder", jCurrentTimeMillis);
                return new Pair<>(arrayList, Boolean.valueOf(z2));
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.logd("getAllConversationBelowSortOrder in splitDb end. result size: " + arrayList.size());
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("getConversationBelowSortOrder", jCurrentTimeMillis);
        return new Pair<>(arrayList, Boolean.valueOf(z2));
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJJIFFI(IMConversationBuildParams iMConversationBuildParams, boolean z, Consumer<Conversation> consumer) {
        String strValueOf;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            sb2.append("conversation");
            sb2.append(".* FROM conversation_list AS ");
            sb2.append("conversation");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" INNER JOIN conversation_setting AS ");
            sb3.append("setting");
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" WHERE ");
            sb4.append("conversation");
            sb4.append('.');
            sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append('=');
            sb5.append("setting");
            sb5.append('.');
            sb5.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" AND ");
            sb6.append("setting");
            sb6.append('.');
            sb6.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.getKey());
            sb6.append("=?");
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" AND ");
            sb7.append("conversation");
            sb7.append('.');
            sb7.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
            sb7.append("=?");
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(" AND ");
            sb8.append("conversation");
            sb8.append('.');
            sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
            sb8.append(">?");
            sb.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(" AND ");
            sb9.append("conversation");
            sb9.append('.');
            sb9.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_ROLE.getKey());
            sb9.append("=?");
            sb.append(StringBuilderCache.release(sb9));
            String[] strArr = new String[4];
            strArr[0] = "0";
            strArr[1] = String.valueOf(IMEnum.ConversationType.CONSULT_CHAT);
            strArr[2] = "0";
            if (!z) {
                strValueOf = String.valueOf(IMEnum.ConversationRole.CUSTOMER_SERVICE);
            } else {
                strValueOf = String.valueOf(IMEnum.ConversationRole.USER);
            }
            strArr[3] = strValueOf;
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, strArr);
            if (iCursorX3 != null) {
                while (iCursorX3.moveToNext()) {
                    arrayList.add(splitDbIMConversationDaoN3.F3(iCursorX3, iMConversationBuildParams, consumer));
                }
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.consumeAllUnreadConsultConversation(IMConversationBuildParams,Boolean,Consumer)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.consumeAllUnreadConsultConversation(IMConversationBuildParams,Boolean,Consumer)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List LJJIJIIJI(int i, long j, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM conversation_list");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" WHERE ");
            sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb2.append("=0");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" AND ");
            sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
            sb3.append("=0");
            sb.append(StringBuilderCache.release(sb3));
            Intrinsics.checkNotNull(sb);
            SplitDbIMConversationDao.z3("", sb);
            splitDbIMConversationDaoN3.A3("", sb);
            splitDbIMConversationDaoN3.B3("", sb);
            splitDbIMConversationDaoN3.y3("", sb);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" AND ");
            sb4.append(IMBaseConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.key);
            sb.append(StringBuilderCache.release(sb4));
            sb.append(" not like ");
            sb.append("'% ");
            sb.append(label);
            sb.append(" %'");
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" AND ");
            sb5.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
            sb5.append(">0");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" AND ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
            sb6.append(dBConversationColumn.getKey());
            sb6.append('<');
            sb6.append(j);
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" ORDER BY ");
            sb7.append(dBConversationColumn.getKey());
            sb7.append(" DESC,");
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(' ');
            sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
            sb8.append(" DESC");
            sb.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(" LIMIT ");
            sb9.append(i);
            sb.append(StringBuilderCache.release(sb9));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadConversationList(Long,Int,Boolean)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getUnreadConversationList(Long,Int,Boolean)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final QueryConversationResultBean getConversationFromIdListAsync(List<String> convIdList, long j, int i) throws Throwable {
        long sortOrder;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(convIdList, "convIdList");
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (convIdList.isEmpty()) {
            return new QueryConversationResultBean(new ArrayList(), false, Long.MAX_VALUE);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : convIdList) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('\'');
            sb2.append(str);
            sb2.append('\'');
            arrayList2.add(StringBuilderCache.release(sb2));
            if (arrayList2.size() > 100) {
                break;
            }
        }
        ICursor iCursorX3 = null;
        try {
            sb = StringBuilderCache.get();
            sb.append("select * from conversation_list where ");
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb.append(" in (");
        } catch (Exception e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        try {
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(" and ");
                sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                sb3.append("=0");
                strRelease = StringBuilderCache.release(sb3);
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(" and ");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
            sb4.append(dBConversationColumn.getKey());
            sb4.append(" < ");
            sb4.append(j);
            String strRelease2 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease2);
            sb5.append(" order by ");
            sb5.append(dBConversationColumn.getKey());
            sb5.append(" desc ");
            String strRelease3 = StringBuilderCache.release(sb5);
            if (i > 0) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease3);
                sb6.append(" limit ");
                sb6.append(i);
                strRelease3 = StringBuilderCache.release(sb6);
            }
            iCursorX3 = splitDbIMConversationDaoN3.h3().x3(strRelease3, false, new String[0]);
            if (iCursorX3 != null) {
                try {
                    try {
                        IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                        iMConversationBuildParams.LIZIZ(true);
                        splitDbIMConversationDaoN3.G3(iCursorX3, iMConversationBuildParams, arrayList, new ConversationInitParam(true, null, 0));
                    } catch (Throwable th2) {
                        th = th2;
                        splitDbIMConversationDaoN3.getIMDBHelper().close(iCursorX3);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sortOrder = Long.MAX_VALUE;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl1", "gcon3fidlias", "java/lang/Exception", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("getConversation ", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, e);
                    splitDbIMConversationDaoN3.getIMDBHelper().close(iCursorX3);
                    return new QueryConversationResultBean(arrayList, z, sortOrder);
                }
            }
            if (arrayList.size() == i) {
                z = true;
            }
            Conversation conversation = (Conversation) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
            if (conversation != null) {
                sortOrder = conversation.getSortOrder();
            } else {
                sortOrder = Long.MAX_VALUE;
            }
            try {
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getConversationFromIdListAsync(List,Long,Int)", jCurrentTimeMillis);
            } catch (Exception e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl1", "gcon3fidlias", "java/lang/Exception", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("getConversation ", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, e);
                splitDbIMConversationDaoN3.getIMDBHelper().close(iCursorX3);
                return new QueryConversationResultBean(arrayList, z, sortOrder);
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th3) {
            th = th3;
            splitDbIMConversationDaoN3.getIMDBHelper().close(iCursorX3);
            throw th;
        }
        splitDbIMConversationDaoN3.getIMDBHelper().close(iCursorX3);
        return new QueryConversationResultBean(arrayList, z, sortOrder);
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getMuteConversations(long j, long j2, int i) {
        long j3;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j <= 0) {
            j3 = Long.MAX_VALUE;
        } else {
            j3 = j;
        }
        if (j2 > j) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            try {
                sb2.append("SELECT * FROM conversation_list AS ");
                sb2.append("conversation");
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" INNER JOIN conversation_setting AS ");
                sb3.append("setting");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" WHERE ");
                sb4.append("conversation");
                sb4.append('.');
                sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb4.append('=');
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("setting");
                sb5.append('.');
                sb5.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" AND ");
                sb6.append("setting");
                sb6.append('.');
                sb6.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.getKey());
                sb6.append("=1");
                sb.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" AND ");
                sb7.append("conversation");
                sb7.append('.');
                sb7.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
                sb7.append("=0");
                sb.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" AND ");
                sb8.append("conversation");
                sb8.append('.');
                sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
                sb8.append("=0");
                sb.append(StringBuilderCache.release(sb8));
                Intrinsics.checkNotNull(sb);
                SplitDbIMConversationDao.C3("", sb);
                splitDbIMConversationDaoN3.A3("", sb);
                splitDbIMConversationDaoN3.B3("", sb);
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" AND ");
                sb9.append("conversation");
                sb9.append('.');
                SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
                sb9.append(dBConversationColumn.getKey());
                sb9.append(">=");
                sb9.append(j2);
                sb.append(StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(" AND ");
                sb10.append("conversation");
                sb10.append('.');
                sb10.append(dBConversationColumn.getKey());
                sb10.append('<');
                sb10.append(j3);
                sb.append(StringBuilderCache.release(sb10));
                sb.append(splitDbIMConversationDaoN3.T3(""));
                if (i > 0) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(" LIMIT ");
                    sb11.append(i);
                    sb.append(StringBuilderCache.release(sb11));
                }
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                } else {
                    iCursorX3 = null;
                }
                splitDbIMConversationDaoN3.h3().close(iCursorX3);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "gmutcon16", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("getMuteConversations", th);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getMuteConversations(Long,Long,Int)", jCurrentTimeMillis);
                    return arrayList;
                } finally {
                    splitDbIMConversationDaoN3.h3().close((ICursor) null);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getMuteConversations(Long,Long,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> batchGetUnreadConversationListSync(List<String> labelInfos, int[] types, int i, int i2) {
        ICursor iCursor;
        ICursor iCursorX3;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(labelInfos, "labelInfos");
        Intrinsics.checkNotNullParameter(types, "types");
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM ");
            sb.append("conversation_list");
            sb.append(" AS A INNER JOIN ");
            sb.append("conversation_setting");
            sb.append(" AS B WHERE A.");
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb.append(" = B.");
            sb.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
            try {
                if (!labelInfos.isEmpty()) {
                    try {
                        sb.append(" AND ");
                        sb.append("(");
                        sb.append("(");
                        int i3 = 0;
                        for (String str : labelInfos) {
                            int i4 = i3 + 1;
                            sb.append("A.");
                            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey());
                            sb.append(" LIKE ");
                            sb.append("'% ");
                            sb.append(str);
                            sb.append(" %'");
                            if (i3 != labelInfos.size() - 1) {
                                sb.append(" OR ");
                            }
                            i3 = i4;
                        }
                        sb.append(")");
                        if (types.length != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            sb.append(" OR ");
                            sb.append("(");
                            int length = types.length;
                            for (int i5 = 0; i5 < length; i5++) {
                                if (i5 != 0) {
                                    sb.append(" OR ");
                                }
                                sb.append("A.");
                                sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
                                sb.append(" = ");
                                sb.append(types[i5]);
                            }
                            sb.append(")");
                        }
                        sb.append(")");
                    } catch (Throwable th) {
                        th = th;
                        iCursorX3 = null;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "batgunrcon3lisy", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMConversationDaoN3.loge("batchGetUnreadConversationListSync", th);
                            IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                            splitDbIMConversationDaoN3.h3().close(iCursorX3);
                            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.batchGetUnreadConversationListSync()", jCurrentTimeMillis);
                            return arrayList;
                        } finally {
                            splitDbIMConversationDaoN3.h3().close(iCursorX3);
                        }
                    }
                } else {
                    try {
                        if (types.length == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            sb.append(" AND (");
                            int length2 = types.length;
                            for (int i6 = 0; i6 < length2; i6++) {
                                if (i6 != 0) {
                                    sb.append(" OR ");
                                }
                                sb.append("A.");
                                sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
                                sb.append(" = ");
                                sb.append(types[i6]);
                            }
                            sb.append(")");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        iCursor = null;
                        iCursorX3 = iCursor;
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "batgunrcon3lisy", "java/lang/Throwable", ProfileManager.VERSION);
                        splitDbIMConversationDaoN3.loge("batchGetUnreadConversationListSync", th);
                        IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                        splitDbIMConversationDaoN3.h3().close(iCursorX3);
                        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.batchGetUnreadConversationListSync()", jCurrentTimeMillis);
                        return arrayList;
                    }
                }
                if (i != 1) {
                    if (i == 2) {
                        sb.append(" AND A.");
                        sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
                        sb.append(" == 0");
                    }
                } else {
                    sb.append(" AND A.");
                    sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
                    sb.append(" != 0");
                }
                SplitDbIMConversationDao.C3("", sb);
                splitDbIMConversationDaoN3.A3("", sb);
                splitDbIMConversationDaoN3.B3("", sb);
                sb.append(splitDbIMConversationDaoN3.T3("A"));
                if (i2 > 0) {
                    sb.append(" LIMIT ");
                    sb.append(i2);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("batchGetUnreadConversationListSync() sql=");
                sb2.append((Object) sb);
                splitDbIMConversationDaoN3.logd("ImPlane", StringBuilderCache.release(sb2));
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                iCursor = null;
                try {
                    iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                    if (iCursorX3 != null) {
                        try {
                            splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                        } catch (Throwable th3) {
                            th = th3;
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "batgunrcon3lisy", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMConversationDaoN3.loge("batchGetUnreadConversationListSync", th);
                            IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                            splitDbIMConversationDaoN3.h3().close(iCursorX3);
                            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.batchGetUnreadConversationListSync()", jCurrentTimeMillis);
                            return arrayList;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    iCursorX3 = iCursor;
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "batgunrcon3lisy", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("batchGetUnreadConversationListSync", th);
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    splitDbIMConversationDaoN3.h3().close(iCursorX3);
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.batchGetUnreadConversationListSync()", jCurrentTimeMillis);
                    return arrayList;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.batchGetUnreadConversationListSync()", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getGroupListByCoreExt(String str, String str2, int i, int i2) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        splitDbIMConversationDaoN3.logDbFlow("getGroupListByCoreExt");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SELECT ");
            sb2.append("conversation");
            sb2.append(".*,");
            sb.append(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(' ');
            sb3.append("core");
            sb3.append('.');
            SplitDbIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT;
            sb3.append(dBConversationCoreColumn.getKey());
            sb.append(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" FROM conversation_list AS ");
            sb4.append("conversation");
            sb.append(StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" INNER JOIN conversation_core AS ");
            sb5.append("core");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" ON ");
            sb6.append("conversation");
            sb6.append('.');
            sb6.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb6.append('=');
            sb.append(StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("core");
            sb7.append('.');
            sb7.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.getKey());
            sb.append(StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(" WHERE ");
            sb8.append("conversation");
            sb8.append('.');
            sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
            sb.append(StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append('=');
            sb9.append(IMEnum.ConversationType.GROUP_CHAT);
            sb.append(StringBuilderCache.release(sb9));
            Intrinsics.checkNotNull(sb);
            splitDbIMConversationDaoN3.A3("conversation", sb);
            sb.append(splitDbIMConversationDaoN3.T3("conversation"));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(" LIMIT ");
            sb10.append(i);
            sb.append(StringBuilderCache.release(sb10));
            StringBuilder sb11 = new StringBuilder();
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("SELECT * FROM (");
            sb12.append((Object) sb);
            sb12.append(')');
            sb11.append(StringBuilderCache.release(sb12));
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(" WHERE ");
            sb13.append(dBConversationCoreColumn.getKey());
            sb13.append(" LIKE '%\"");
            sb13.append(str);
            sb13.append("\":\"");
            sb13.append(str2);
            sb13.append("\"%'");
            sb11.append(StringBuilderCache.release(sb13));
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append(" LIMIT ");
            sb14.append(i2);
            sb11.append(StringBuilderCache.release(sb14));
            IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
            String string = sb11.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
            if (iCursorX3 != null) {
                splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                iCursor = iCursorX3;
            }
        } finally {
            try {
                splitDbIMConversationDaoN3.h3().close(iCursor);
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getGroupListByCoreExt()", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        splitDbIMConversationDaoN3.h3().close(iCursor);
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getGroupListByCoreExt()", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final QueryConversationResultBean getGroupListByCoreExtAsync(String str, String str2, long j, int i) throws Throwable {
        ICursor iCursorX3;
        boolean z;
        long sortOrder;
        Conversation conversation;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        splitDbIMConversationDaoN3.logDbFlow("getGroupListByCoreExt");
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT conversation.*, core.");
            SplitDbIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn = SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_EXT;
            sb.append(dBConversationCoreColumn.getKey());
            sb.append(" FROM conversation_list AS conversation INNER JOIN conversation_core AS core ON conversation.");
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb.append("=core.");
            sb.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.getKey());
            sb.append(" WHERE conversation.");
            sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
            sb.append('=');
            sb.append(IMEnum.ConversationType.GROUP_CHAT);
            String strRelease = StringBuilderCache.release(sb);
            if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" AND conversation.");
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                sb2.append("=0");
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(" AND conversation.");
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
            sb3.append(dBConversationColumn.getKey());
            sb3.append(" < ");
            sb3.append(j);
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease2);
            sb4.append(" AND core.");
            sb4.append(dBConversationCoreColumn.getKey());
            sb4.append(" LIKE '%\"");
            sb4.append(str);
            sb4.append("\":\"");
            sb4.append(str2);
            sb4.append("%\"%'");
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease3);
            sb5.append(" ORDER BY conversation.");
            sb5.append(dBConversationColumn.getKey());
            sb5.append(" DESC LIMIT ");
            sb5.append(i);
            iCursorX3 = splitDbIMConversationDaoN3.h3().x3(StringBuilderCache.release(sb5), false, null);
            if (iCursorX3 != null) {
                try {
                    try {
                        splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.da.spl1", "ggrlibcorext1as", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("getConversationList ");
                        sb6.append(e);
                        splitDbIMConversationDaoN3.loge(StringBuilderCache.release(sb6));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, e);
                        splitDbIMConversationDaoN3.getIMDBHelper().close(iCursorX3);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorX3;
                    splitDbIMConversationDaoN3.getIMDBHelper().close(iCursor);
                    throw th;
                }
            }
            if (arrayList.size() == i) {
                z = true;
            } else {
                z = false;
            }
            if (arrayList.size() > 0 && (conversation = (Conversation) arrayList.get(arrayList.size() - 1)) != null) {
                sortOrder = conversation.getSortOrder();
            } else {
                sortOrder = Long.MAX_VALUE;
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getGroupListByCoreExtAsync()", jCurrentTimeMillis);
            QueryConversationResultBean queryConversationResultBean = new QueryConversationResultBean(arrayList, z, sortOrder);
            splitDbIMConversationDaoN3.getIMDBHelper().close(iCursorX3);
            return queryConversationResultBean;
        } catch (Exception e2) {
            e = e2;
            iCursorX3 = null;
        } catch (Throwable th2) {
            th = th2;
            splitDbIMConversationDaoN3.getIMDBHelper().close(iCursor);
            throw th;
        }
    }

    @Override // X.InterfaceC20391414jt
    public final boolean updateConversationWhenRecvMsg(Conversation conversation, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String conversationId = conversation.getConversationId();
        boolean z4 = true;
        boolean z5 = false;
        if (conversationId != null && conversationId.length() != 0) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_MSG_INDEX_V1.getKey(), Long.valueOf(conversation.getLastMessageIndex()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.getKey(), conversation.getLastShowMessageUuid());
                if (splitDbIMConversationDaoN3.getIMClient().getBridge().isEnableMessageNotFloatAndNotHint()) {
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey(), conversation.getLastHintMessageUuid());
                }
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey(), Long.valueOf(conversation.getUpdatedTime()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MAX_INDEX_V2.getKey(), Long.valueOf(conversation.getMaxIndexV2()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getBadgeCount()));
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey(), Long.valueOf(conversation.getUnreadCount()));
                if (ImSupportThreadSettings.LIZ(splitDbIMConversationDaoN3.imSdkContext)) {
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantBadgeCount()));
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantUnreadBadgeCount()));
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadImportantBadgeCount()));
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadImportantUnreadBadgeCount()));
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadMessageCount()));
                }
                if (splitDbIMConversationDaoN3.getCommonUtil().h3()) {
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.getKey(), Long.valueOf(conversation.getBizUnreadCount()));
                }
                contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey(), Integer.valueOf(conversation.getDeleted()));
                if (z) {
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V1.getKey(), Long.valueOf(conversation.getReadIndex()));
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_INDEX_V2.getKey(), Long.valueOf(conversation.getReadIndexV2()));
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getReadBadgeCount()));
                    if (ImSupportThreadSettings.LIZ(splitDbIMConversationDaoN3.imSdkContext)) {
                        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getTotalThreadImportantReadBadgeCount()));
                        contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getThreadImportantReadBadgeCount()));
                    }
                }
                if (z2) {
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey(), (Integer) 1);
                }
                if (z3) {
                    String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.getKey();
                    ConvertUtils convertUtils = splitDbIMConversationDaoN3.getConvertUtils();
                    Map<String, String> localExt = conversation.getLocalExt();
                    convertUtils.getClass();
                    contentValues.put(key, ConvertUtils.s3(localExt));
                }
                if (splitDbIMConversationDaoN3.getIMClient().getOptions().enableNotDisplayConversation) {
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_STATUS.getKey(), Integer.valueOf(conversation.getStatus()));
                }
                if (ImSdkHighFreqSqlOpt1AB.LIZ(splitDbIMConversationDaoN3.imSdkContext)) {
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey(), Long.valueOf(conversation.getSortOrder()));
                    contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey(), Long.valueOf(conversation.getUnreadDemoteTime()));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb.append("=?");
                if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb), new String[]{conversation.getConversationId()}) <= 0) {
                    z4 = false;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.updateConversationWhenRecvMsg(Conversation,Boolean,Boolean,Boolean)", jCurrentTimeMillis);
                return z4;
            } catch (Throwable th2) {
                th = th2;
                z5 = z4;
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ucon3whrec29ms", "java/lang/Throwable", ProfileManager.VERSION);
                splitDbIMConversationDaoN3.loge("updateConversationWhenRecvMsg", th);
                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                return z5;
            }
        }
        return z5;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getConversationBelowSortOrder(int[] iArr, long j, long j2, int i, boolean z) {
        return n3().getConversationBelowSortOrder(iArr, j, j2, i, z);
    }

    @Override // X.InterfaceC20391414jt
    public final List LJIIJJI(int i, long j, long j2, long j3, boolean z) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inbox: ");
        sb.append(0);
        sb.append(", limit: ");
        sb.append(i);
        sb.append(", maxUpdatedTime: ");
        sb.append(j);
        sb.append(", minUpdatedTime: ");
        sb.append(j3);
        sb.append(", minVersion: ");
        sb.append(j2);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb2 = new StringBuilder();
            try {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("SELECT ");
                sb3.append("conversation");
                sb3.append(".* FROM conversation_list AS ");
                sb3.append("conversation");
                sb2.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" LEFT JOIN conversation_setting AS ");
                sb4.append("setting");
                sb2.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" ON ");
                sb5.append("conversation");
                sb5.append('.');
                sb5.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb2.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append('=');
                sb6.append("setting");
                sb6.append('.');
                sb6.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
                sb2.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" WHERE (");
                sb7.append("setting");
                sb7.append('.');
                SplitDbIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn = SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT;
                sb7.append(dBConversationSettingColumn.getKey());
                sb2.append(StringBuilderCache.release(sb7));
                sb2.append(" NOT LIKE '%\"is_garbage_conv\":\"1\"%'");
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" OR ");
                sb8.append("setting");
                sb8.append('.');
                sb8.append(dBConversationSettingColumn.getKey());
                sb2.append(StringBuilderCache.release(sb8));
                sb2.append(" IS NULL)");
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" AND ((");
                sb9.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
                sb9.append("=1");
                sb2.append(StringBuilderCache.release(sb9));
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(" AND ");
                sb10.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_INBOX_TYPE.getKey());
                sb10.append('=');
                sb10.append(0);
                sb2.append(StringBuilderCache.release(sb10));
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(" AND ");
                sb11.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
                sb11.append('=');
                sb11.append(IMEnum.ConversationType.SINGLE_CHAT);
                sb2.append(StringBuilderCache.release(sb11));
                if (j2 > 0) {
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append(" AND ");
                    sb12.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_STRANGER_VERSION.getKey());
                    sb12.append('>');
                    sb12.append(j2);
                    sb2.append(StringBuilderCache.release(sb12));
                }
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append(") OR (");
                sb13.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
                sb13.append("=1");
                sb2.append(StringBuilderCache.release(sb13));
                if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append(" AND ");
                    sb14.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                    sb14.append("=0");
                    sb2.append(StringBuilderCache.release(sb14));
                }
                sb2.append("))");
                if (j != -1) {
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append(" AND ");
                    sb15.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
                    sb15.append('<');
                    sb15.append(j);
                    sb2.append(StringBuilderCache.release(sb15));
                }
                if (j3 != -1) {
                    StringBuilder sb16 = StringBuilderCache.get();
                    sb16.append(" AND ");
                    sb16.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
                    sb16.append('>');
                    sb16.append(j3);
                    sb2.append(StringBuilderCache.release(sb16));
                }
                if (z) {
                    StringBuilder sb17 = StringBuilderCache.get();
                    sb17.append(" AND ");
                    sb17.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
                    sb17.append(">0");
                    sb2.append(StringBuilderCache.release(sb17));
                }
                StringBuilder sb18 = StringBuilderCache.get();
                sb18.append(" AND ");
                sb18.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey());
                sb18.append(">0");
                sb2.append(StringBuilderCache.release(sb18));
                String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey();
                StringBuilder sb19 = StringBuilderCache.get();
                sb19.append(" ORDER BY ");
                sb19.append(key);
                sb19.append(" DESC");
                sb2.append(StringBuilderCache.release(sb19));
                StringBuilder sb20 = StringBuilderCache.get();
                sb20.append(" LIMIT ");
                sb20.append(i);
                sb2.append(StringBuilderCache.release(sb20));
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                } else {
                    iCursorX3 = null;
                }
                splitDbIMConversationDaoN3.h3().close(iCursorX3);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "getPureStrangerConversations", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("getStrangerConversations");
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getPureStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
                    return arrayList;
                } finally {
                    splitDbIMConversationDaoN3.h3().close((ICursor) null);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getPureStrangerConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> LJJJ(List<String> list, boolean z, long j, long j2, int i) {
        long j3;
        boolean z2;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j <= 0) {
            j3 = Long.MAX_VALUE;
        } else {
            j3 = j;
        }
        if (list != null && !list.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && j2 <= j) {
            ArrayList arrayList = new ArrayList();
            try {
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                sb2.append("conversation");
                sb2.append(".* FROM conversation_list AS ");
                sb2.append("conversation");
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" INNER JOIN conversation_setting AS ");
                sb3.append("setting");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" ON ");
                sb4.append("conversation");
                sb4.append('.');
                sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb4.append('=');
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("setting");
                sb5.append('.');
                sb5.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
                sb.append(StringBuilderCache.release(sb5));
                sb.append(" WHERE (");
                List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                int i2 = 0;
                for (Object obj : listFilterNotNull) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) obj;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("conversation");
                    try {
                        sb6.append('.');
                        sb6.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LABEL_LIST_STR.getKey());
                        sb6.append(" LIKE '%");
                        sb6.append(str);
                        sb6.append("%'");
                        sb.append(StringBuilderCache.release(sb6));
                        if (i2 < listFilterNotNull.size() - 1) {
                            sb.append(" OR ");
                        }
                        i2 = i3;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "gtarlab1con38", "java/lang/Throwable", ProfileManager.VERSION);
                            splitDbIMConversationDaoN3.loge("getTargetLabelConvs", th);
                            IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getTargetLabledConvs(List,Boolean,Long,Long,Int)", jCurrentTimeMillis);
                            return arrayList;
                        } finally {
                            splitDbIMConversationDaoN3.h3().close((ICursor) null);
                        }
                    }
                }
                sb.append(")");
                Intrinsics.checkNotNull(sb);
                SplitDbIMConversationDao.C3("conversation", sb);
                splitDbIMConversationDaoN3.A3("conversation", sb);
                splitDbIMConversationDaoN3.B3("conversation", sb);
                splitDbIMConversationDaoN3.y3("conversation", sb);
                if (z) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(" AND ");
                    sb7.append("setting");
                    sb7.append('.');
                    sb7.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_MUTE.getKey());
                    sb7.append("=1");
                    sb.append(StringBuilderCache.release(sb7));
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" AND ");
                sb8.append("conversation");
                sb8.append('.');
                SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
                sb8.append(dBConversationColumn.getKey());
                sb8.append(">=");
                sb8.append(j2);
                sb.append(StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" AND ");
                sb9.append("conversation");
                sb9.append('.');
                sb9.append(dBConversationColumn.getKey());
                sb9.append('<');
                sb9.append(j3);
                sb.append(StringBuilderCache.release(sb9));
                sb.append(splitDbIMConversationDaoN3.T3(""));
                if (i > 0) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(" LIMIT ");
                    sb10.append(i);
                    sb.append(StringBuilderCache.release(sb10));
                }
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                } else {
                    iCursorX3 = null;
                }
                splitDbIMConversationDaoN3.h3().close(iCursorX3);
            } catch (Throwable th2) {
                th = th2;
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getTargetLabledConvs(List,Boolean,Long,Long,Int)", jCurrentTimeMillis);
            return arrayList;
        }
        return new ArrayList();
    }

    @Override // X.InterfaceC20391414jt
    public final List S(int i, long j, long j2, long j3, boolean z) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inbox: ");
        sb.append(0);
        sb.append(", limit: ");
        sb.append(i);
        sb.append(", maxUpdatedTime: ");
        sb.append(j);
        sb.append(", minUpdatedTime: ");
        sb.append(j3);
        sb.append(", minVersion: ");
        sb.append(j2);
        splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb2 = new StringBuilder("SELECT * FROM conversation_list");
            StringBuilder sb3 = StringBuilderCache.get();
            try {
                sb3.append(" INNER JOIN conversation_setting AS ");
                sb3.append("setting");
                sb2.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" ON conversation_list.");
                sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb2.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append('=');
                sb5.append("setting");
                sb5.append('.');
                sb5.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_ID.getKey());
                sb2.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" WHERE (");
                sb6.append("setting");
                sb6.append('.');
                sb6.append(SplitDbIMConversationSettingDao.DBConversationSettingColumn.COLUMN_EXT.getKey());
                sb2.append(StringBuilderCache.release(sb6));
                sb2.append(" LIKE '%\"is_garbage_conv\":\"1\"%')");
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(" AND ((");
                sb7.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
                sb7.append("=1");
                sb2.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" AND ");
                sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_INBOX_TYPE.getKey());
                sb8.append('=');
                sb8.append(0);
                sb2.append(StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" AND ");
                sb9.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
                sb9.append('=');
                sb9.append(IMEnum.ConversationType.SINGLE_CHAT);
                sb2.append(StringBuilderCache.release(sb9));
                if (j2 > 0) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(" AND ");
                    sb10.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_STRANGER_VERSION.getKey());
                    sb10.append('>');
                    sb10.append(j2);
                    sb2.append(StringBuilderCache.release(sb10));
                }
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append(") OR (");
                sb11.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX.getKey());
                sb11.append("=1");
                sb2.append(StringBuilderCache.release(sb11));
                if (splitDbIMConversationDaoN3.getCommonUtil().l3()) {
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append(" AND ");
                    sb12.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                    sb12.append("=0");
                    sb2.append(StringBuilderCache.release(sb12));
                }
                sb2.append("))");
                if (j != -1) {
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append(" AND ");
                    sb13.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
                    sb13.append('<');
                    sb13.append(j);
                    sb2.append(StringBuilderCache.release(sb13));
                }
                if (j3 != -1) {
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append(" AND ");
                    sb14.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey());
                    sb14.append('>');
                    sb14.append(j3);
                    sb2.append(StringBuilderCache.release(sb14));
                }
                if (z) {
                    StringBuilder sb15 = StringBuilderCache.get();
                    sb15.append(" AND ");
                    sb15.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey());
                    sb15.append(">0");
                    sb2.append(StringBuilderCache.release(sb15));
                }
                StringBuilder sb16 = StringBuilderCache.get();
                sb16.append(" AND ");
                sb16.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey());
                sb16.append(">0");
                sb2.append(StringBuilderCache.release(sb16));
                String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_UPDATED_TIME.getKey();
                StringBuilder sb17 = StringBuilderCache.get();
                sb17.append(" ORDER BY ");
                sb17.append(key);
                sb17.append(" DESC");
                sb2.append(StringBuilderCache.release(sb17));
                StringBuilder sb18 = StringBuilderCache.get();
                sb18.append(" LIMIT ");
                sb18.append(i);
                sb2.append(StringBuilderCache.release(sb18));
                IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                if (iCursorX3 != null) {
                    splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                } else {
                    iCursorX3 = null;
                }
                splitDbIMConversationDaoN3.h3().close(iCursorX3);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "getStrangerGarbageConversations", "java/lang/Throwable", ProfileManager.VERSION);
                    splitDbIMConversationDaoN3.loge("getStrangerConversations");
                    IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                    splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getStrangerGarbageConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
                    return arrayList;
                } finally {
                    splitDbIMConversationDaoN3.h3().close((ICursor) null);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getStrangerGarbageConversations(Int,Int,Long,Long,Boolean,Long,Boolean)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getGroupConversationList(long j, long j2, long j3, int i, int i2) {
        long j4 = j;
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j4 <= 0) {
            j4 = Long.MAX_VALUE;
        }
        if (j2 > j4) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = new StringBuilder();
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                sb2.append("conversation");
                sb2.append(".* FROM conversation_list AS ");
                sb2.append("conversation");
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" INNER JOIN conversation_core AS ");
                sb3.append("core");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(" ON ");
                sb4.append("conversation");
                sb4.append('.');
                sb4.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
                sb4.append('=');
                sb.append(StringBuilderCache.release(sb4));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("core");
                sb5.append('.');
                sb5.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.getKey());
                sb.append(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(" WHERE ");
                sb6.append("conversation");
                sb6.append('.');
                sb6.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.getKey());
                sb.append(StringBuilderCache.release(sb6));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append('=');
                sb7.append(IMEnum.ConversationType.GROUP_CHAT);
                sb.append(StringBuilderCache.release(sb7));
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append(" AND ");
                sb8.append("conversation");
                sb8.append('.');
                sb8.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.getKey());
                sb8.append("=1");
                sb.append(StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append(" AND ");
                sb9.append("conversation");
                sb9.append('.');
                SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
                try {
                    sb9.append(dBConversationColumn.getKey());
                    sb9.append(">=");
                    sb9.append(j2);
                    sb.append(StringBuilderCache.release(sb9));
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(" AND ");
                    sb10.append("conversation");
                    sb10.append('.');
                    sb10.append(dBConversationColumn.getKey());
                    sb10.append('<');
                    sb10.append(j4);
                    sb.append(StringBuilderCache.release(sb10));
                    if (i > 0 && j3 > 0) {
                        if (i != 1) {
                            if (i == 2) {
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append(" AND ");
                                sb11.append("core");
                                sb11.append('.');
                                sb11.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.getKey());
                                sb11.append("!=");
                                sb11.append(j3);
                                sb.append(StringBuilderCache.release(sb11));
                            }
                        } else {
                            StringBuilder sb12 = StringBuilderCache.get();
                            sb12.append(" AND ");
                            sb12.append("core");
                            sb12.append('.');
                            sb12.append(SplitDbIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.getKey());
                            sb12.append('=');
                            sb12.append(j3);
                            sb.append(StringBuilderCache.release(sb12));
                        }
                    }
                    sb.append(splitDbIMConversationDaoN3.T3("conversation"));
                    if (i2 > 0) {
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append(" LIMIT ");
                        sb13.append(i2);
                        sb.append(StringBuilderCache.release(sb13));
                    }
                    IMConvDBProxy iMConvDBProxyH3 = splitDbIMConversationDaoN3.h3();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ICursor iCursorX3 = iMConvDBProxyH3.x3(string, false, null);
                    if (iCursorX3 != null) {
                        try {
                            splitDbIMConversationDaoN3.a4(iCursorX3, arrayList, null);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl1", "ggrcon3li", "java/lang/Throwable", ProfileManager.VERSION);
                                splitDbIMConversationDaoN3.loge("getGroupConversationList", th);
                                IMMonitor.LIZLLL(splitDbIMConversationDaoN3.imSdkContext, th);
                                splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getGroupConversationList()", jCurrentTimeMillis);
                                return arrayList;
                            } finally {
                                splitDbIMConversationDaoN3.h3().close((ICursor) null);
                            }
                        }
                    } else {
                        iCursorX3 = null;
                    }
                    splitDbIMConversationDaoN3.h3().close(iCursorX3);
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.getGroupConversationList()", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // X.InterfaceC20391414jt
    public final List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z, long j3) {
        return n3().X3(0, i2, j, j2, j3, z, false);
    }
}
