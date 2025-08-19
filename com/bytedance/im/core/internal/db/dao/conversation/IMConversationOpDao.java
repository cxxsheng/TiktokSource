package com.bytedance.im.core.internal.db.dao.conversation;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMConversationCoreDao;
import com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMConversationOpDao extends IMConversationCommonDao implements IIMConversationOpDao {
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationNoMore(String str) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateSubConversationShortId(String str, long j) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c A[Catch: Exception -> 0x007d, all -> 0x0090, PHI: r13
      0x006c: PHI (r13v8 boolean) = (r13v2 boolean), (r13v3 boolean) binds: [B:10:0x004c, B:18:0x006a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0090, blocks: (B:4:0x001a, B:6:0x0024, B:8:0x0030, B:9:0x0043, B:11:0x004e, B:13:0x0054, B:15:0x0062, B:20:0x0073, B:19:0x006c), top: B:41:0x001a }] */
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateConversationSortOrder() throws java.lang.Throwable {
        /*
            r14 = this;
            java.lang.String r9 = "=0"
            java.lang.String r10 = "select * from conversation_list where "
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = "updateConversationSortOrder"
            r14.logDbFlow(r2)
            java.lang.String r5 = "updateConversationSortOrder()"
            r4 = 1
            r3 = 0
            r6 = 0
            com.bytedance.im.core.internal.db.base.IMDBProxy r2 = r14.getIMDBProxy()     // Catch: java.lang.Exception -> L98 java.lang.Throwable -> Lcf
            com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r8 = r2.startTransaction(r5)     // Catch: java.lang.Exception -> L98 java.lang.Throwable -> Lcf
            com.bytedance.im.core.internal.utils.SPUtils r2 = r14.getSPUtils()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            boolean r2 = r2.isAllowPagination()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            if (r2 != 0) goto L80
            java.lang.String r7 = "select * from conversation_list"
            com.bytedance.im.core.internal.utils.CommonUtil r2 = r14.getCommonUtil()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            boolean r2 = r2.l3()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            if (r2 == 0) goto L43
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            r7.<init>(r10)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao$DBConversationColumn r2 = com.bytedance.im.core.internal.db.dao.conversation.IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            java.lang.String r2 = r2.key     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            r7.append(r2)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            r7.append(r9)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
        L43:
            com.bytedance.im.core.internal.db.base.IMDBProxy r2 = r14.getIMDBProxy()     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            com.bytedance.im.core.db.wrapper.ICursor r3 = r2.rawQuery(r7, r3)     // Catch: java.lang.Throwable -> L90 java.lang.Exception -> L94
            r13 = 1
            if (r3 == 0) goto L6c
        L4e:
            boolean r2 = r3.moveToNext()     // Catch: java.lang.Exception -> L7d java.lang.Throwable -> L90
            if (r2 == 0) goto L6a
            com.bytedance.im.core.model.Conversation r7 = r14.B3(r3)     // Catch: java.lang.Exception -> L7d java.lang.Throwable -> L90
            long r11 = r7.getSortOrder()     // Catch: java.lang.Exception -> L7d java.lang.Throwable -> L90
            r9 = 0
            int r2 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r2 >= 0) goto L4e
            boolean r2 = r14.updateConversationSortOrder(r7)     // Catch: java.lang.Exception -> L7d java.lang.Throwable -> L90
            if (r2 != 0) goto L4e
            r13 = 0
            goto L4e
        L6a:
            if (r13 == 0) goto L73
        L6c:
            com.bytedance.im.core.internal.utils.SPUtils r2 = r14.getSPUtils()     // Catch: java.lang.Exception -> L7d java.lang.Throwable -> L90
            r2.setAllowPagination()     // Catch: java.lang.Exception -> L7d java.lang.Throwable -> L90
        L73:
            com.bytedance.im.core.report.ReportManager r7 = r14.getReportManager()     // Catch: java.lang.Exception -> L7d java.lang.Throwable -> L90
            java.lang.String r2 = "IMConversationOpDao.updateConversationSortOrder()"
            r7.reportDBCost(r2, r0)     // Catch: java.lang.Exception -> L7d java.lang.Throwable -> L90
            goto L81
        L7d:
            r9 = move-exception
            r4 = r13
            goto L95
        L80:
            r13 = 1
        L81:
            com.bytedance.im.core.internal.db.base.IMDBProxy r0 = r14.getIMDBProxy()
            r0.endTransaction2(r8, r5, r4)
            com.bytedance.im.core.dependency.IIMSdkDBHelper r0 = r14.getIMDBHelper()
            r0.close(r3)
            return r13
        L90:
            r1 = move-exception
            r2 = r3
            r3 = r8
            goto Ld1
        L94:
            r9 = move-exception
        L95:
            r2 = r3
            r3 = r8
            goto L9a
        L98:
            r9 = move-exception
            r2 = r3
        L9a:
            java.lang.String r8 = "c.b.i.co.in.db.da.con3.imc9"
            java.lang.String r7 = "ucon3sorord"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r8, r7, r1, r0)     // Catch: java.lang.Throwable -> Lcd
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcd
            r1.<init>()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "updateConversationSortOrder "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lcd
            r1.append(r9)     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> Lcd
            r14.loge(r0)     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.im.core.mi.IMSdkContext r0 = r14.imSdkContext     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.im.core.metric.IMMonitor.LIZLLL(r0, r9)     // Catch: java.lang.Throwable -> Lcd
            com.bytedance.im.core.internal.db.base.IMDBProxy r0 = r14.getIMDBProxy()
            r0.endTransaction2(r3, r5, r6)
            com.bytedance.im.core.dependency.IIMSdkDBHelper r0 = r14.getIMDBHelper()
            r0.close(r2)
            return r4
        Lcd:
            r1 = move-exception
            goto Ld1
        Lcf:
            r1 = move-exception
            r2 = r3
        Ld1:
            com.bytedance.im.core.internal.db.base.IMDBProxy r0 = r14.getIMDBProxy()
            r0.endTransaction2(r3, r5, r6)
            com.bytedance.im.core.dependency.IIMSdkDBHelper r0 = r14.getIMDBHelper()
            r0.close(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.dao.conversation.IMConversationOpDao.updateConversationSortOrder():boolean");
    }

    public IMConversationOpDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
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

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean dissolveConversation(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dissolveConversation:");
            sb.append(str);
            logDbFlow(StringBuilderCache.release(sb));
            return T3(IMEnum.ConversationStatus.Dissolve.set(Q3(str), 1), str);
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean leaveConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveConversation:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        String[] strArr = {String.valueOf(0), str};
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update conversation_list set ");
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.key);
        sb2.append("=? where ");
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        boolean zExecSQL = getIMDBProxy().execSQL(StringBuilderCache.release(sb2), strArr);
        getReportManager().reportDBCost("IMConversationOpDao.leaveConversation(String)", jCurrentTimeMillis);
        return zExecSQL;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean removeAllTargetLocalExt(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_ID;
                sb.append(dBConversationColumn.key);
                sb.append(", ");
                IMBaseConversationDao.DBConversationColumn dBConversationColumn2 = IMBaseConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO;
                sb.append(dBConversationColumn2.key);
                sb.append(" from ");
                sb.append("conversation_list");
                sb.append(" where ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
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
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc9", "remaltarlocext1", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMConversationOpDaoupdateAllLocalExt ", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMConversationOpDao.removeAllTargetLocalExt(List)", jCurrentTimeMillis);
            return z;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationLocalExt(Conversation conversation) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMConversationOpDaoupdateConversationLocalExt:");
        sb.append(conversation.getConversationId());
        logDbFlow(StringBuilderCache.release(sb));
        boolean z = false;
        try {
            ContentValues contentValues = new ContentValues();
            String str = IMBaseConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.key;
            ConvertUtils convertUtils = getConvertUtils();
            Map<String, String> localExt = conversation.getLocalExt();
            convertUtils.getClass();
            contentValues.put(str, ConvertUtils.s3(localExt));
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversation.getConversationId()}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("IMConversationOpDao.updateConversationLocalExt(Conversation)", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc9", "ucon3locext1", "java/lang/Exception", ProfileManager.VERSION);
            loge("IMConversationOpDaoupdateConversationLocalExt ", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return z;
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0101: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:17236225), block:B:25:0x0101 */
    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final Map<String, Pair<Long, Integer>> getTopConversation(int i) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor2 = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from conversation_list where ");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_STRANGER.key);
                sb.append("=");
                sb.append(0);
                String strX3 = IMBaseConversationDao.x3(StringBuilderCache.release(sb));
                if (getCommonUtil().l3()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strX3);
                    sb2.append(" and ");
                    sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                    sb2.append("=");
                    sb2.append(0);
                    strX3 = StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strX3);
                sb3.append(" order by ");
                sb3.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key);
                sb3.append(" desc limit ");
                sb3.append(i);
                sb3.append(";");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb3), null);
                if (iCursorRawQuery != null) {
                    try {
                        int columnIndex = iCursorRawQuery.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                        int columnIndex2 = iCursorRawQuery.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_SHORT_ID.key);
                        int columnIndex3 = iCursorRawQuery.getColumnIndex(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                        HashMap map = new HashMap();
                        while (iCursorRawQuery.moveToNext()) {
                            map.put(iCursorRawQuery.getString(columnIndex), new Pair(Long.valueOf(iCursorRawQuery.getLong(columnIndex2)), Integer.valueOf(iCursorRawQuery.getInt(columnIndex3))));
                        }
                        getReportManager().reportDBCost("IMConversationOpDao.getTopConversation(Int)", jCurrentTimeMillis);
                        getIMDBHelper().close(iCursorRawQuery);
                        return map;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc9", "gtopcon3", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("IMConversationDao getCreatorInvalidConIds ");
                        sb4.append(e);
                        loge(StringBuilderCache.release(sb4));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    }
                }
            } catch (Throwable th) {
                th = th;
                iCursor2 = iCursor;
                getIMDBHelper().close(iCursor2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDBHelper().close(iCursor2);
            throw th;
        }
        getIMDBHelper().close(iCursorRawQuery);
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationDisplayed(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setConversationDisplayed:");
            sb.append(str);
            logDbFlow(StringBuilderCache.release(sb));
            return T3(IMEnum.ConversationStatus.Display.set(Q3(str), i), str);
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationTime(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str) || j <= 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        sb.append(", updateTime:");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        String[] strArr = {String.valueOf(j), str};
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update conversation_list set ");
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_UPDATE_TIME.key);
        sb2.append("=? where ");
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        boolean zExecSQL = iMDBProxy.execSQL(StringBuilderCache.release(sb2), strArr);
        getReportManager().reportDBCost("IMConversationOpDao.setConversationTime(String,Long)", jCurrentTimeMillis);
        return zExecSQL;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationSortOrder(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setConversationSortOrder cid:");
        sb.append(str);
        sb.append("sortOrder:");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        String[] strArr = {String.valueOf(j), str};
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update conversation_list set ");
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.key);
        sb2.append("=?  where ");
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        boolean zExecSQL = iMDBProxy.execSQL(StringBuilderCache.release(sb2), strArr);
        getReportManager().reportDBCost("IMConversationOpDao.updateConversationSortOrder(String,Long)", jCurrentTimeMillis);
        return zExecSQL;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateConversationTicket(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid:");
            sb.append(str);
            logDbFlow(StringBuilderCache.release(sb));
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_COLUMN_TICKET.key, str2);
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) != -1) {
                z = true;
            }
            getReportManager().reportDBCost("IMConversationOpDao.updateConversationTicket(String,String)", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateLocalExt(String str, Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        String str2 = IMBaseConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.key;
        getConvertUtils().getClass();
        contentValues.put(str2, ConvertUtils.s3(map));
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
        sb2.append("=?");
        if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) != -1) {
            z = true;
        }
        getReportManager().reportDBCost("IMConversationOpDao.updateLocalExt(String,Map)", jCurrentTimeMillis);
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean setConversationHasMore(String str, boolean z) {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setConversationNoMore, cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        try {
            ContentValues contentValues = new ContentValues();
            String str2 = IMBaseConversationDao.DBConversationColumn.COLUMN_HAS_MORE.key;
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            contentValues.put(str2, Integer.valueOf(i));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (getCommonUtil().l3()) {
                sb2.append(" AND ");
                sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_DELETED.key);
                sb2.append("=?");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            if (getCommonUtil().l3()) {
                arrayList.add(String.valueOf(0));
            }
            if (getIMDBProxy().update("conversation_list", contentValues, sb2.toString(), (String[]) arrayList.toArray(new String[0])) > 0) {
                z2 = true;
            }
            getReportManager().reportDBCost("IMConversationOpDao.setConversationHasMore(String,Boolean)", jCurrentTimeMillis);
            return z2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc9", "secon3hamor", "java/lang/Exception", ProfileManager.VERSION);
            loge("setConversationNoMore ", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return z2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final boolean updateDraft(String str, String str2, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        if (j < 0) {
            j = 0;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_DRAFT_TIME.key, Long.valueOf(j));
            contentValues.put(IMBaseConversationDao.DBConversationColumn.COLUMN_DRAFT_CONTENT.key, getCommonUtil().getSafeString(str2));
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
            sb2.append("=?");
            if (iMDBProxy.update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("IMConversationOpDao.updateDraft(String,String,Long)", jCurrentTimeMillis);
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc9", "udr", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateDraft ", e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return z;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.conversation.IIMConversationOpDao
    public final List<Conversation> getGroupConversationList(long j, long j2, long j3, int i, int i2) throws Throwable {
        ICursor iCursorRawQuery;
        long j4 = j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j4 <= 0) {
            j4 = Long.MAX_VALUE;
        }
        if (j2 > j4) {
            return new ArrayList();
        }
        ArrayList<Conversation> arrayList = new ArrayList<>();
        try {
            try {
                StringBuilder sb = new StringBuilder("SELECT * FROM conversation_list AS A INNER JOIN conversation_core AS B WHERE A.");
                sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_ID.key);
                sb.append(" = B.");
                sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_ID.key);
                try {
                    if (i > 0 && j3 > 0) {
                        if (i == 1) {
                            sb.append(" AND B.");
                            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key);
                            sb.append(" = ");
                            sb.append(j3);
                        } else if (i == 2) {
                            sb.append(" AND B.");
                            sb.append(IIMConversationCoreDao.DBConversationCoreColumn.COLUMN_OWNER_ID.key);
                            sb.append(" != ");
                            sb.append(j3);
                        }
                    }
                    try {
                        sb.append(" AND A.");
                        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_CONVERSATION_TYPE.key);
                        sb.append("=");
                        sb.append(IMEnum.ConversationType.GROUP_CHAT);
                        sb.append(" AND A.");
                        sb.append(IMBaseConversationDao.DBConversationColumn.COLUMN_IS_MEMBER.key);
                        sb.append("=1 AND ");
                    } catch (Exception e) {
                        e = e;
                    }
                    try {
                        sb.append(I3(new int[]{1}, "A", 0));
                        sb.append(" AND A.");
                        IMBaseConversationDao.DBConversationColumn dBConversationColumn = IMBaseConversationDao.DBConversationColumn.COLUMN_SORT_ORDER;
                        sb.append(dBConversationColumn.key);
                        sb.append(" >= ");
                        sb.append(j2);
                        sb.append(" AND A.");
                        sb.append(dBConversationColumn.key);
                        sb.append(" < ");
                        sb.append(j4);
                        sb.append(K3("A"));
                        if (i2 > 0) {
                            sb.append(" LIMIT ");
                            sb.append(i2);
                        }
                        iCursorRawQuery = null;
                        try {
                            iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), null);
                            try {
                                try {
                                    E3(iCursorRawQuery, arrayList);
                                } catch (Exception e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc9", "ggrcon3li", "java/lang/Exception", ProfileManager.VERSION);
                                    loge("getGroupConversationList " + e);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    IMMonitor.LIZLLL(this.imSdkContext, e);
                                    getIMDBHelper().close(iCursorRawQuery);
                                    getReportManager().reportDBCost("IMConversationOpDao.getGroupConversationList(Long,Long,Long,Int,Int)", jCurrentTimeMillis);
                                    return arrayList;
                                }
                            } catch (Throwable th) {
                                th = th;
                                getIMDBHelper().close(iCursorRawQuery);
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        } catch (Throwable th2) {
                            th = th2;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        iCursorRawQuery = null;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.da.con3.imc9", "ggrcon3li", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getGroupConversationList " + e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMConversationOpDao.getGroupConversationList(Long,Long,Long,Int,Int)", jCurrentTimeMillis);
                        return arrayList;
                    }
                } catch (Exception e5) {
                    e = e5;
                    iCursorRawQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    iCursorRawQuery = null;
                }
            } catch (Throwable th4) {
                th = th4;
                iCursorRawQuery = null;
            }
        } catch (Exception e6) {
            e = e6;
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMConversationOpDao.getGroupConversationList(Long,Long,Long,Int,Int)", jCurrentTimeMillis);
        return arrayList;
    }
}
