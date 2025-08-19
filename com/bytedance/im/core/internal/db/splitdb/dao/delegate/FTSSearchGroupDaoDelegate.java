package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import X.InterfaceC20410714n0;
import X.InterfaceC20431714qO;
import android.database.sqlite.SQLiteException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.search.FTSDBAB;
import com.bytedance.im.core.search.split.FtsSplitSearchGroupDao;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FTSSearchGroupDaoDelegate extends BaseDaoDelegate implements InterfaceC20410714n0 {
    @Override // X.InterfaceC20410714n0
    public final int LJLZ() {
        Object objExecuteReadBlock = executeReadBlock("getGroupFtsCount", DbType.SPLIT_FTS, DbExePriority.LOW, 0, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchGroupDaoDelegate$getGroupFtsCount$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                FtsSplitSearchGroupDao ftsSplitSearchGroupDaoW3 = this.a.w3();
                ftsSplitSearchGroupDaoW3.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = 0;
                ICursor iCursorX3 = null;
                try {
                    iCursorX3 = ftsSplitSearchGroupDaoW3.g3().x3("SELECT COUNT(*) FROM fts_group_index_table_content", true, null);
                    if (iCursorX3 != null && iCursorX3.moveToFirst()) {
                        i = iCursorX3.getInt(0);
                    }
                } finally {
                    try {
                        ftsSplitSearchGroupDaoW3.g3().close(iCursorX3);
                        ftsSplitSearchGroupDaoW3.getIMPerfMonitor().A3(System.currentTimeMillis() - jCurrentTimeMillis, "getGroupFtsCount");
                        return Integer.valueOf(i);
                    } catch (Throwable th) {
                    }
                }
                ftsSplitSearchGroupDaoW3.g3().close(iCursorX3);
                ftsSplitSearchGroupDaoW3.getIMPerfMonitor().A3(System.currentTimeMillis() - jCurrentTimeMillis, "getGroupFtsCount");
                return Integer.valueOf(i);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objExecuteReadBlock, "executeReadBlock(...)");
        return ((Number) objExecuteReadBlock).intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTSSearchGroupDaoDelegate(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20410714n0
    public final List<ConversationCoreInfo> LLL(final String str) {
        DbType dbType = DbType.SPLIT_FTS;
        DbExePriority dbExePriority = DbExePriority.NORMAL;
        final List list = (List) executeReadBlock("queryGroupFTS", dbType, dbExePriority, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchGroupDaoDelegate$queryGroup$ids$1
            /* JADX WARN: Not initialized variable reg: 7, insn: 0x00d1: MOVE (r5 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:393425), block:B:41:0x00d1 */
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() throws Throwable {
                boolean z;
                String[] strArrLJ;
                ICursor iCursorX3;
                ICursor iCursor;
                FtsSplitSearchGroupDao ftsSplitSearchGroupDaoW3 = this.a.w3();
                String str2 = str;
                ftsSplitSearchGroupDaoW3.getClass();
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                InterfaceC20431714qO searchBridge = ftsSplitSearchGroupDaoW3.getIMClient().getBridge().getSearchBridge();
                if (searchBridge == null || (strArrLJ = searchBridge.LJ(str2, FTSDBAB.LIZIZ(ftsSplitSearchGroupDaoW3.imSdkContext))) == null) {
                    strArrLJ = new String[]{str2};
                }
                StringBuilder sb = new StringBuilder();
                int length = strArrLJ.length;
                for (int i = 0; i < length; i++) {
                    sb.append(strArrLJ[i]);
                    if (i != strArrLJ.length - 1) {
                        sb.append(" AND ");
                    }
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String str3 = "SELECT rowid FROM fts_group_index_table WHERE fts_name MATCH '" + string + "'";
                Intrinsics.checkNotNullExpressionValue(str3, "toString(...)");
                ArrayList arrayList = new ArrayList();
                ICursor iCursor2 = null;
                try {
                    try {
                        ftsSplitSearchGroupDaoW3.logd("queryGroup", str3);
                        iCursorX3 = ftsSplitSearchGroupDaoW3.g3().x3(str3, false, null);
                        if (iCursorX3 != null) {
                            while (iCursorX3.moveToNext()) {
                                try {
                                    String string2 = iCursorX3.getString(0);
                                    if (string2 == null) {
                                        string2 = "";
                                    }
                                    arrayList.add(string2);
                                } catch (SQLiteException e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.sea.spl15.FtsSplitSearchGroupDao", "qgr", "android/database/sqlite/SQLiteException", ProfileManager.VERSION);
                                    ftsSplitSearchGroupDaoW3.loge("queryGroup", e);
                                    IMMonitor.LIZLLL(ftsSplitSearchGroupDaoW3.imSdkContext, e);
                                    ftsSplitSearchGroupDaoW3.g3().close(iCursorX3);
                                    ftsSplitSearchGroupDaoW3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "queryGroupFTS", null);
                                    return arrayList;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        iCursor2 = iCursor;
                        ftsSplitSearchGroupDaoW3.g3().close(iCursor2);
                        throw th;
                    }
                } catch (SQLiteException e2) {
                    e = e2;
                    iCursorX3 = null;
                } catch (Throwable th2) {
                    th = th2;
                    ftsSplitSearchGroupDaoW3.g3().close(iCursor2);
                    throw th;
                }
                ftsSplitSearchGroupDaoW3.g3().close(iCursorX3);
                ftsSplitSearchGroupDaoW3.getIMPerfMonitor().B3(System.currentTimeMillis() - jCurrentTimeMillis, "queryGroupFTS", null);
                return arrayList;
            }
        });
        return (List) executeReadBlock("afterQueryGroup", DbType.CONV, dbExePriority, CollectionsKt__CollectionsKt.emptyList(), new ITaskRunnable() { // from class: com.bytedance.im.core.internal.db.splitdb.dao.delegate.FTSSearchGroupDaoDelegate$queryGroup$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                FTSSearchGroupDaoDelegate fTSSearchGroupDaoDelegate = this.a;
                List<String> list2 = list;
                Intrinsics.checkNotNull(list2);
                List<ConversationCoreInfo> all = fTSSearchGroupDaoDelegate.k3().getAll(list2);
                Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                return all;
            }
        });
    }
}
