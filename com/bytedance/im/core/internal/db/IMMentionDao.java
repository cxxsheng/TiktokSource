package com.bytedance.im.core.internal.db;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMMentionDao;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class IMMentionDao extends SingleDaoProvider implements IIMMentionDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final TableSchema getTableSchema() {
        HashMap map = new HashMap();
        for (IIMMentionDao.DBMentionColumn dBMentionColumn : IIMMentionDao.DBMentionColumn.values()) {
            String str = dBMentionColumn.key;
            map.put(str, new ColumnSchema(str, "mention", dBMentionColumn.type));
        }
        return new TableSchema("mention", map, Collections.emptyMap(), Collections.emptyMap(), getCreator());
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final int LJIIL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        ICursor iCursorRawQuery = null;
        try {
            iCursorRawQuery = getIMDBProxy().rawQuery("SELECT COUNT(*) FROM mention", null);
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                i = iCursorRawQuery.getInt(0);
            }
        } finally {
            try {
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMentionDao.getMentionCount()", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMentionDao.getMentionCount()", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS mention(");
        for (IIMMentionDao.DBMentionColumn dBMentionColumn : IIMMentionDao.DBMentionColumn.values()) {
            sb.append(dBMentionColumn.key);
            sb.append(" ");
            sb.append(dBMentionColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    public IMMentionDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final boolean delete(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key);
        sb.append("=?");
        boolean zDelete = iMDBProxy.delete("mention", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("IMMentionDao.delete(String)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final boolean deleteAll(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=?");
        boolean zDelete = iMDBProxy.delete("mention", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("IMMentionDao.deleteAll(String)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final boolean deleteAll(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key);
            sb.append(" IN (");
            sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
            sb.append(")");
            boolean zDelete = getIMDBProxy().delete("mention", StringBuilderCache.release(sb), null);
            getReportManager().reportDBCost("IMMentionDao.deleteAll(List)", jCurrentTimeMillis);
            return zDelete;
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final boolean deleteAllMessage(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key);
            sb.append(" IN (");
            sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
            sb.append(")");
            boolean zDelete = getIMDBProxy().delete("mention", StringBuilderCache.release(sb), null);
            getReportManager().reportDBCost("IMMentionDao.deleteAllMessage(List)", jCurrentTimeMillis);
            return zDelete;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d2 A[PHI: r7
      0x00d2: PHI (r7v3 com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement) = 
      (r7v2 com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement)
      (r7v0 com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement)
     binds: [B:20:0x00b5, B:12:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean upsert(com.bytedance.im.core.model.Message r13) {
        /*
            r12 = this;
            long r2 = java.lang.System.currentTimeMillis()
            boolean r0 = r13.isSelf()
            r11 = 1
            if (r0 == 0) goto Lc
            return r11
        Lc:
            boolean r0 = r13.isBeenMentionedAnyway()
            if (r0 != 0) goto L13
            return r11
        L13:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            long r0 = r12.getUid()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.add(r0)
            r7 = 0
            r8 = 0
            com.bytedance.im.core.client.IMClient r0 = r12.getIMClient()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            com.bytedance.im.core.client.IMOptions r0 = r0.getOptions()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            boolean r0 = r0.optOfflineMsgPullCost     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            if (r0 == 0) goto L47
            android.content.ContentValues r4 = r12.y3(r4, r13)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            com.bytedance.im.core.internal.db.base.IMDBProxy r1 = r12.getIMDBProxy()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.String r0 = "mention"
            long r8 = r1.replace(r0, r7, r4)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            r4 = 0
            int r0 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r0 <= 0) goto Ld2
            goto Ld3
        L47:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            r10.<init>()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            r9.<init>()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.String r0 = "replace into mention("
            r10.append(r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            com.bytedance.im.core.dependency.dao.IIMMentionDao$DBMentionColumn[] r6 = com.bytedance.im.core.dependency.dao.IIMMentionDao.DBMentionColumn.values()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            int r5 = r6.length     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            r1 = 0
        L5c:
            if (r1 >= r5) goto L72
            r0 = r6[r1]     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.String r0 = r0.key     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            r10.append(r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.String r0 = ","
            r10.append(r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.String r0 = "?,"
            r9.append(r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            int r1 = r1 + 1
            goto L5c
        L72:
            java.lang.String r6 = r10.toString()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.String r5 = r9.toString()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            int r0 = r6.length()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            int r0 = r0 - r11
            java.lang.String r0 = r6.substring(r8, r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            r1.append(r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.String r0 = ") values ("
            r1.append(r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            int r0 = r5.length()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            int r0 = r0 - r11
            java.lang.String r0 = r5.substring(r8, r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            r1.append(r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.String r0 = ");"
            r1.append(r0)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            com.bytedance.im.core.internal.db.base.IMDBProxy r0 = r12.getIMDBProxy()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement r7 = r0.compileStatement(r1)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            r12.x3(r7, r13, r4)     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            if (r7 == 0) goto Ld4
            int r0 = r7.executeUpdateDelete()     // Catch: java.lang.Exception -> Lb8 java.lang.Throwable -> Le5
            if (r0 <= 0) goto Ld2
            goto Ld3
        Lb8:
            r6 = move-exception
            java.lang.String r5 = "c.b.i.co.in.db.imm2"
            java.lang.String r4 = "ups"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r4, r1, r0)     // Catch: java.lang.Throwable -> Le5
            java.lang.String r0 = "upsert"
            r12.loge(r0, r6)     // Catch: java.lang.Throwable -> Le5
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)     // Catch: java.lang.Throwable -> Le5
            com.bytedance.im.core.mi.IMSdkContext r0 = r12.imSdkContext     // Catch: java.lang.Throwable -> Le5
            com.bytedance.im.core.metric.IMMonitor.LIZLLL(r0, r6)     // Catch: java.lang.Throwable -> Le5
            goto Ld4
        Ld2:
            r11 = 0
        Ld3:
            r8 = r11
        Ld4:
            com.bytedance.im.core.internal.db.base.IMDbHelperMultiInstanceExt r0 = r12.getIMDbHelperMultiInstanceExt()
            r0.close(r7)
            com.bytedance.im.core.report.ReportManager r1 = r12.getReportManager()
            java.lang.String r0 = "IMMentionDao.upsert(Message)"
            r1.reportDBCost(r0, r2)
            return r8
        Le5:
            r1 = move-exception
            com.bytedance.im.core.internal.db.base.IMDbHelperMultiInstanceExt r0 = r12.getIMDbHelperMultiInstanceExt()
            r0.close(r7)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.IMMentionDao.upsert(com.bytedance.im.core.model.Message):boolean");
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final Map<String, List<Message>> getUnreadSelfMentionedMsgMap(List<String> list, Map<String, Long> map) {
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            return A3(list, map, false);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, List<Message>> mapZ3 = z3(list, map, false);
        getReportManager().reportDBCost("IMMentionDao.getUnreadSelfMentionedMsgMap(List,Map)", jCurrentTimeMillis);
        return mapZ3;
    }

    public final ContentValues y3(List list, Message message) {
        if (message == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key, getCommonUtil().getSafeString(message.getUuid()));
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.key, getCommonUtil().getSafeString(message.getConversationId()));
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_IDS_STR.key, getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_SENDER_ID.key, Long.valueOf(message.getSender()));
        contentValues.put(IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.key, Long.valueOf(message.getCreatedAt()));
        return contentValues;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00b2: MOVE (r4 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:33947826), block:B:25:0x00b2 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.bytedance.im.core.model.Message> getUnreadSelfMentionedMsg(java.lang.String r11, long r12) throws java.lang.Throwable {
        /*
            r10 = this;
            long r1 = java.lang.System.currentTimeMillis()
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            r4 = 0
            if (r0 == 0) goto Lc
            return r4
        Lc:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SELECT "
            r3.append(r0)
            com.bytedance.im.core.dependency.dao.IIMMentionDao$DBMentionColumn r9 = com.bytedance.im.core.dependency.dao.IIMMentionDao.DBMentionColumn.COLUMN_UUID
            java.lang.String r0 = r9.key
            r3.append(r0)
            java.lang.String r0 = " FROM "
            r3.append(r0)
            java.lang.String r0 = "mention"
            r3.append(r0)
            java.lang.String r0 = " WHERE "
            r3.append(r0)
            com.bytedance.im.core.dependency.dao.IIMMentionDao$DBMentionColumn r0 = com.bytedance.im.core.dependency.dao.IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID
            java.lang.String r0 = r0.key
            r3.append(r0)
            java.lang.String r0 = "=? ORDER BY "
            r3.append(r0)
            com.bytedance.im.core.dependency.dao.IIMMentionDao$DBMentionColumn r0 = com.bytedance.im.core.dependency.dao.IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME
            java.lang.String r0 = r0.key
            r3.append(r0)
            java.lang.String r0 = " DESC LIMIT "
            r3.append(r0)
            r0 = 5
            r3.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.bytedance.im.core.internal.db.base.IMDBProxy r5 = r10.getIMDBProxy()     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r0 = 1
            java.lang.String[] r3 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            r0 = 0
            r3[r0] = r11     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            com.bytedance.im.core.db.wrapper.ICursor r8 = r5.rawQuery(r7, r3)     // Catch: java.lang.Throwable -> L76 java.lang.Exception -> L78
            if (r8 == 0) goto L92
            java.lang.String r0 = r9.key     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> Lb1
            int r3 = r8.getColumnIndex(r0)     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> Lb1
        L66:
            boolean r0 = r8.moveToNext()     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> Lb1
            if (r0 == 0) goto L92
            java.lang.String r0 = r8.getString(r3)     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> Lb1
            r6.add(r0)     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> Lb1
            goto L66
        L74:
            r9 = move-exception
            goto L7a
        L76:
            r1 = move-exception
            goto Lb3
        L78:
            r9 = move-exception
            r8 = r4
        L7a:
            java.lang.String r7 = "c.b.i.co.in.db.imm2"
            java.lang.String r5 = "gunrsel2men2ms"
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, r7, r5, r3, r0)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r0 = "getMentionMsg"
            r10.loge(r0, r9)     // Catch: java.lang.Throwable -> Lb1
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r9)     // Catch: java.lang.Throwable -> Lb1
            com.bytedance.im.core.mi.IMSdkContext r0 = r10.imSdkContext     // Catch: java.lang.Throwable -> Lb1
            com.bytedance.im.core.metric.IMMonitor.LIZLLL(r0, r9)     // Catch: java.lang.Throwable -> Lb1
        L92:
            com.bytedance.im.core.internal.db.base.IMDbHelperMultiInstanceExt r0 = r10.getIMDbHelperMultiInstanceExt()
            r0.close(r8)
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto La7
            com.bytedance.im.core.dependency.dao.IIMMsgDao r0 = r10.s3()
            java.util.List r4 = r0.getMsgList(r6, r12)
        La7:
            com.bytedance.im.core.report.ReportManager r3 = r10.getReportManager()
            java.lang.String r0 = "IMMentionDao.getUnreadSelfMentionedMsgV2(String,Long)"
            r3.reportDBCost(r0, r1)
            return r4
        Lb1:
            r1 = move-exception
            r4 = r8
        Lb3:
            com.bytedance.im.core.internal.db.base.IMDbHelperMultiInstanceExt r0 = r10.getIMDbHelperMultiInstanceExt()
            r0.close(r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.IMMentionDao.getUnreadSelfMentionedMsg(java.lang.String, long):java.util.List");
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMentionDao
    public final Map<String, List<Message>> LLILZ(List<String> list, Map<String, Long> map, boolean z) {
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            return A3(list, map, z);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map<String, List<Message>> mapZ3 = z3(list, map, z);
        getReportManager().reportDBCost("getUnreadSelfMentionedMsgForConversationList", jCurrentTimeMillis);
        return mapZ3;
    }

    public final void x3(ISQLiteStatement iSQLiteStatement, Message message, List<Long> list) {
        if (iSQLiteStatement != null && message != null) {
            iSQLiteStatement.bindString(IIMMentionDao.DBMentionColumn.COLUMN_UUID.ordinal() + 1, getCommonUtil().getSafeString(message.getUuid()));
            iSQLiteStatement.bindString(IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.ordinal() + 1, getCommonUtil().getSafeString(message.getConversationId()));
            iSQLiteStatement.bindString(IIMMentionDao.DBMentionColumn.COLUMN_IDS_STR.ordinal() + 1, getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
            iSQLiteStatement.bindLong(IIMMentionDao.DBMentionColumn.COLUMN_SENDER_ID.ordinal() + 1, message.getSender());
            iSQLiteStatement.bindLong(IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.ordinal() + 1, message.getCreatedAt());
        }
    }

    public final Map<String, List<Message>> A3(List<String> list, Map<String, Long> map, boolean z) {
        if (CollectionUtils.LIZ(list)) {
            return Collections.emptyMap();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map2 = new HashMap();
        for (List<String> list2 : getIMDBHelper().splitSqlParamList(list, getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit)) {
            IIMMentionDao.DBMentionColumn dBMentionColumn = IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID;
            String str = dBMentionColumn.key;
            IIMMentionDao.DBMentionColumn dBMentionColumn2 = IIMMentionDao.DBMentionColumn.COLUMN_UUID;
            String strC = O.C("SELECT ", str, ", ", dBMentionColumn2.key, " FROM (SELECT ", dBMentionColumn.key, ", ", dBMentionColumn2.key, ", ROW_NUMBER() OVER (PARTITION BY ", dBMentionColumn.key, " ORDER BY ", IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.key, " DESC) AS row_num FROM mention WHERE ", dBMentionColumn.key, " IN (", getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2), ")) WHERE row_num <= 5");
            ICursor iCursorRawQuery = null;
            try {
                try {
                    iCursorRawQuery = getIMDBProxy().rawQuery(strC, null);
                    if (iCursorRawQuery != null) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBMentionColumn.key);
                        int columnIndex2 = iCursorRawQuery.getColumnIndex(dBMentionColumn2.key);
                        ArrayList arrayList = new ArrayList();
                        while (iCursorRawQuery.moveToNext()) {
                            if (!TextUtils.isEmpty(iCursorRawQuery.getString(columnIndex))) {
                                arrayList.add(iCursorRawQuery.getString(columnIndex2));
                            }
                        }
                        Map<String, List<Message>> mapC1 = s3().C1(arrayList, z);
                        if (mapC1 != null && !mapC1.isEmpty()) {
                            map2.putAll(mapC1);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm2", "getUnreadSelfMentionedMsgMapV4Inner", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getUnreadSelfMentionedMsgMapV3", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
            } finally {
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            List<Message> list3 = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            Long l = map.get(key);
            if (l == null) {
                l = 0L;
            }
            for (Message message : list3) {
                if (message.getIndex() > l.longValue()) {
                    arrayList2.add(message);
                }
            }
            map2.put(key, arrayList2);
        }
        getReportManager().reportDBCost("IMMentionDao.getUnreadSelfMentionedMsgMapV4(List,Map)", jCurrentTimeMillis);
        return map2;
    }

    public final Map<String, List<Message>> z3(List<String> list, Map<String, Long> map, boolean z) {
        if (CollectionUtils.LIZ(list)) {
            return Collections.emptyMap();
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT ");
        IIMMentionDao.DBMentionColumn dBMentionColumn = IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID;
        sb.append(dBMentionColumn.key);
        sb.append(", ");
        sb.append(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key);
        sb.append(" FROM ");
        sb.append("mention");
        sb.append(" WHERE ");
        sb.append(dBMentionColumn.key);
        sb.append(" IN (");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = new StringBuilder(strRelease);
        Iterator<List<String>> it = getIMDBHelper().splitSqlParamList(list, getOptions().optimizeConvListPullConfig.batchQueryEnableAndQueryLimit).iterator();
        while (it.hasNext()) {
            sb2.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, it.next()));
            sb2.append(") ORDER BY ");
            IIMMentionDao.DBMentionColumn dBMentionColumn2 = IIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID;
            sb2.append(dBMentionColumn2.key);
            sb2.append(" DESC, ");
            sb2.append(IIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.key);
            sb2.append(" DESC");
            ICursor iCursorRawQuery = null;
            try {
                try {
                    iCursorRawQuery = getIMDBProxy().rawQuery(sb2.toString(), null);
                    if (iCursorRawQuery != null) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBMentionColumn2.key);
                        int columnIndex2 = iCursorRawQuery.getColumnIndex(IIMMentionDao.DBMentionColumn.COLUMN_UUID.key);
                        while (iCursorRawQuery.moveToNext()) {
                            String string = iCursorRawQuery.getString(columnIndex);
                            if (!TextUtils.isEmpty(string)) {
                                List arrayList = (List) map3.get(string);
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                    map3.put(string, arrayList);
                                }
                                if (arrayList.size() < 5) {
                                    arrayList.add(iCursorRawQuery.getString(columnIndex2));
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm2", "queryUnreadSelfMention", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getUnreadSelfMentionedMsgMapV3", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = map3.values().iterator();
                while (it2.hasNext()) {
                    arrayList2.addAll((Collection) it2.next());
                }
                Map<String, List<Message>> mapC1 = s3().C1(arrayList2, z);
                if (mapC1 != null && !mapC1.isEmpty()) {
                    map2.putAll(mapC1);
                }
                sb2 = new StringBuilder(strRelease);
            } catch (Throwable th) {
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                throw th;
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            List<Message> list2 = (List) entry.getValue();
            ArrayList arrayList3 = new ArrayList();
            Long l = map.get(key);
            if (l == null) {
                l = 0L;
            }
            for (Message message : list2) {
                if (message.getIndex() > l.longValue()) {
                    arrayList3.add(message);
                }
            }
            map2.put(key, arrayList3);
        }
        return map2;
    }
}
