package com.bytedance.im.core.internal.db;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMMsgDao;
import com.bytedance.im.core.dependency.dao.IIMMsgKvDao;
import com.bytedance.im.core.internal.db.IMMsgDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.db.extensions.QuerySQLExtensionsForCleanPage;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DbQueryMessageParam;
import com.bytedance.im.core.model.DbUpdateMessageParam;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.Range;
import com.bytedance.im.core.model.RangeList;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class IMMsgDao extends SingleDaoProvider implements IIMMsgDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Map<String, List<Message>> getMsgListMap(List<String> list) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getTargetMsgByIndex(String str, long j) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMessageLocalExt(String str, Map<String, String> map) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final void resetMsgFtsIndex() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, (Integer) 1);
        getIMDBProxy().update("msg", contentValues, null, null);
        getReportManager().reportDBCost("IMMsgDao.resetMsgFtsIndex()", jCurrentTimeMillis);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int getAllMsgCount() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int count = 0;
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery("SELECT count(*) FROM msg", null);
                if (iCursorRawQuery != null) {
                    if (iCursorRawQuery.moveToFirst()) {
                        count = iCursorRawQuery.getInt(0);
                    } else {
                        count = iCursorRawQuery.getCount();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "galmscou", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllMsgCount", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getAllMsgCount()", jCurrentTimeMillis);
            return count;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS msg(");
        for (DBMsgColumn dBMsgColumn : DBMsgColumn.values()) {
            sb.append(dBMsgColumn.key);
            sb.append(" ");
            sb.append(dBMsgColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLastMsgByCreateTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_CREATE_TIME;
                iCursorRawQuery = iMDBProxy.rawQuery(O.C("select ", dBMsgColumn.key, " from msg order by ", dBMsgColumn.key, " desc limit 1"), null);
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    long j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                    getReportManager().reportDBCost("IMMsgDao.getLastMsgByCreateTime()", jCurrentTimeMillis);
                    return j;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "glasmsbcti", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLastMsgByCreateTime", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            return 0L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxRowid() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        ICursor iCursorRawQuery = null;
        try {
            iCursorRawQuery = getIMDBProxy().rawQuery("SELECT MAX(rowid) AS rowid FROM msg", null);
            if (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex("rowid"));
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.getMaxRowid()", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.getMaxRowid()", jCurrentTimeMillis);
        return j;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final String[] getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE INDEX IF NOT EXISTS UID_INDEX ON msg(");
        sb.append(DBMsgColumn.COLUMN_SERVER_ID.key);
        sb.append(")");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE INDEX IF NOT EXISTS MSG_UUID_INDEX ON msg(");
        sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb2.append(")");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CREATE INDEX IF NOT EXISTS CONVERSATION_INDEX ON msg(");
        DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_CONVERSATION_ID;
        sb3.append(dBMsgColumn.key);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb3.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
        sb3.append(")");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("CREATE INDEX IF NOT EXISTS msg_conversation_index_v2_index ON msg(");
        sb4.append(dBMsgColumn.key);
        sb4.append(", ");
        sb4.append(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
        sb4.append(")");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("CREATE INDEX IF NOT EXISTS msg_conversation_sort_order_create_time ON msg(");
        sb5.append(dBMsgColumn.key);
        sb5.append(", ");
        sb5.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
        sb5.append(", ");
        sb5.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
        sb5.append(")");
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4), StringBuilderCache.release(sb5)};
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<String> getSendingUuidList() {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT ");
                sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
                sb.append(" FROM ");
                sb.append("msg");
                sb.append(" WHERE ");
                sb.append(DBMsgColumn.COLUMN_SERVER_ID.key);
                sb.append("<=? AND ");
                sb.append(DBMsgColumn.COLUMN_SENDER.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_STATUS.key);
                sb.append("<?");
                String strRelease = StringBuilderCache.release(sb);
                if (getSPUtils().V3()) {
                    j = -1;
                } else {
                    j = 0;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{String.valueOf(j), String.valueOf(getUid()), String.valueOf(2)});
                while (iCursorRawQuery != null) {
                    if (!iCursorRawQuery.moveToNext()) {
                        break;
                    }
                    String string = iCursorRawQuery.getString(iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_MSG_ID.key));
                    if (!TextUtils.isEmpty(string)) {
                        arrayList.add(string);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gsen3uuli", "java/lang/Exception", ProfileManager.VERSION);
                loge("getSendingUuidList", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getSendingUuidList()", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final TableSchema getTableSchema() {
        HashMap map = new HashMap();
        for (DBMsgColumn dBMsgColumn : DBMsgColumn.values()) {
            String str = dBMsgColumn.key;
            map.put(str, new ColumnSchema(str, "msg", dBMsgColumn.type));
        }
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        DBMsgColumn dBMsgColumn2 = DBMsgColumn.COLUMN_CONVERSATION_ID;
        arrayList.add(dBMsgColumn2.key);
        arrayList.add(DBMsgColumn.COLUMN_INNER_INDEX.key);
        map2.put("CONVERSATION_INDEX", new IndexSchema("CONVERSATION_INDEX", "msg", arrayList));
        map2.put("MSG_UUID_INDEX", new IndexSchema("MSG_UUID_INDEX", "msg", Collections.singletonList(DBMsgColumn.COLUMN_MSG_ID.key)));
        map2.put("UID_INDEX", new IndexSchema("UID_INDEX", "msg", Collections.singletonList(DBMsgColumn.COLUMN_SERVER_ID.key)));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(dBMsgColumn2.key);
        arrayList2.add(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
        map2.put("msg_conversation_index_v2_index", new IndexSchema("msg_conversation_index_v2_index", "msg", arrayList2));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(dBMsgColumn2.key);
        arrayList3.add(DBMsgColumn.COLUMN_ORDER_INDEX.key);
        arrayList3.add(DBMsgColumn.COLUMN_CREATE_TIME.key);
        map2.put("msg_conversation_sort_order_create_time", new IndexSchema("msg_conversation_sort_order_create_time", "msg", arrayList3));
        return new TableSchema("msg", map, map2, new HashMap(), getCreator());
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean markUnSendFail() {
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logi("markUnSendFail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UPDATE msg SET ");
        DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_STATUS;
        sb.append(dBMsgColumn.key);
        sb.append("=? WHERE ");
        sb.append(DBMsgColumn.COLUMN_SERVER_ID.key);
        sb.append("<=? AND ");
        sb.append(DBMsgColumn.COLUMN_SENDER.key);
        sb.append("=? AND ");
        sb.append(dBMsgColumn.key);
        sb.append("<?");
        String strRelease = StringBuilderCache.release(sb);
        if (getSPUtils().V3()) {
            j = -1;
        } else {
            j = 0;
        }
        boolean zExecSQL = getIMDBProxy().execSQL(strRelease, new String[]{String.valueOf(3), String.valueOf(j), String.valueOf(getUid()), String.valueOf(2)});
        getReportManager().reportDBCost("IMMsgDao.markUnSendFail()", jCurrentTimeMillis);
        return zExecSQL;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x016e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x016f  */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateTableFlag() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.IMMsgDao.updateTableFlag():boolean");
    }

    public IMMsgDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastShowMsgOpt(Conversation conversation) {
        return Q3(conversation, true);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMessage(Message message) {
        return updateMessage(message, true, true);
    }

    public final void H3(Message message) {
        if ("40".equals(message.getExtValue("a:hint_type"))) {
            message.getLabelSet().add("留资");
        }
    }

    public final Message J3(Message message) {
        if (message != null) {
            long jB3 = getSPUtils().B3(message.getConversationId());
            if (jB3 > 0 && message.getOrderIndex() <= jB3) {
                return null;
            }
            return message;
        }
        return message;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> batchGetMsgByUuid(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Message> listY3 = y3(list, true);
        getReportManager().reportDBCost("IMMsgDao.batchGetMsgByUuid(List)", jCurrentTimeMillis);
        return listY3;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastHintMessage(String str) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Message messageM3 = M3(str, true);
        getReportManager().reportDBCost("IMMsgDao.getLastHintMessage(String)", jCurrentTimeMillis);
        return messageM3;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastShowMsg(String str) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Message messageP3 = P3(str, true);
        getReportManager().reportDBCost("IMMsgDao.getLastShowMsg(String)", jCurrentTimeMillis);
        return messageP3;
    }

    public final List<String> F3(DbQueryMessageParam dbQueryMessageParam) {
        ArrayList arrayList = new ArrayList();
        if (dbQueryMessageParam.LIZ) {
            arrayList.add(DBMsgColumn.COLUMN_EXT.key);
        }
        if (dbQueryMessageParam.LIZIZ) {
            arrayList.add(DBMsgColumn.COLUMN_NET_STATUS.key);
        }
        if (dbQueryMessageParam.LIZJ) {
            arrayList.add(DBMsgColumn.COLUMN_DELETED.key);
        }
        if (dbQueryMessageParam.LIZLLL) {
            arrayList.add(DBMsgColumn.COLUMN_VERSION.key);
        }
        return arrayList;
    }

    public final void K3(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Message message = (Message) it.next();
                if (message != null) {
                    long jB3 = getSPUtils().B3(message.getConversationId());
                    if (jB3 > 0 && message.getOrderIndex() <= jB3) {
                        it.remove();
                    }
                }
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean deleteMsgByType(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
        sb.append("=?");
        boolean zDelete = iMDBProxy.delete("msg", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("IMMsgDao.deleteMsgByType(String)", jCurrentTimeMillis);
        return zDelete;
    }

    public final void I3(Message message) {
        if (message == null) {
            return;
        }
        long jAddProperty = 0;
        if (message.getAttachments() != null && !message.getAttachments().isEmpty()) {
            jAddProperty = getCommonUtil().addProperty(0L, TableFlagEnum.FLAG_ATTACHMENT.value);
        }
        if (message.getPropertyItemListMap() != null && !message.getPropertyItemListMap().isEmpty()) {
            jAddProperty = getCommonUtil().addProperty(jAddProperty, TableFlagEnum.FLAG_MSG_PROPERTY.value);
        }
        message.setTableFlag(jAddProperty);
    }

    public final int L3(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        int i = 0;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT COUNT(*) FROM msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    i = iCursorRawQuery.getInt(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "galmscoubcon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllMsgCountByConversationId", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getAllMsgCountByConversation(String)", jCurrentTimeMillis);
            return i;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long LJIILLIIL(String str) throws Throwable {
        long jLIZLLL = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                QuerySQLExtensionsForCleanPage.LIZ.getClass();
                iCursorRawQuery = iMDBProxy.rawQuery(QuerySQLExtensionsForCleanPage.LIZJ("msg", false), new String[]{str});
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            try {
                if (iCursorRawQuery.moveToFirst()) {
                    long j = iCursorRawQuery.getLong(0);
                    jLIZLLL = iCursorRawQuery.getLong(1);
                    try {
                        jLIZLLL = QuerySQLExtensionsForCleanPage.LIZLLL(jLIZLLL, j, getUid(), str);
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "getMsgDiskSize", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getMsgDiskSize", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        logd("getMsgDiskSize, cid:" + str + ", size:" + jLIZLLL);
                        return jLIZLLL;
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
            getIMDBHelper().close(iCursorRawQuery);
            logd("getMsgDiskSize, cid:" + str + ", size:" + jLIZLLL);
            return jLIZLLL;
        } catch (Throwable th2) {
            th = th2;
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    public final long R3(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid from msg where ");
                sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
                sb.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    return iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex("rowid"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "grow", "java/lang/Exception", ProfileManager.VERSION);
                loge("getRowid", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return -1L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    public final void T3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uuid:");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update msg set ");
        sb2.append(DBMsgColumn.COLUMN_STATUS.key);
        sb2.append("=");
        sb2.append(3);
        sb2.append(" where ");
        sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb2.append("='");
        sb2.append(str);
        sb2.append("'");
        getIMDBProxy().execSQL(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean deleteMsg(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArr = {String.valueOf(1), str};
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update msg set ");
        sb.append(DBMsgColumn.COLUMN_DELETED.key);
        sb.append("=? where ");
        sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb.append("=?");
        boolean zExecSQL = iMDBProxy.execSQL(StringBuilderCache.release(sb), strArr);
        if (zExecSQL) {
            r3().delete(str);
            getFTSSearchMsgBizDaoDelegate().q2(str);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("uuid:");
        sb2.append(str);
        sb2.append(", result:");
        sb2.append(zExecSQL);
        logDbFlow(StringBuilderCache.release(sb2));
        getReportManager().reportDBCost("IMMsgDao.deleteMsg(String)", jCurrentTimeMillis);
        return zExecSQL;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMinContinueMsgIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jFindMinContinueIndexV2 = -1;
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                ArrayList arrayList = new ArrayList();
                D3(iCursorRawQuery, arrayList, true);
                jFindMinContinueIndexV2 = getLeakMsgRepairManager().findMinContinueIndexV2(str, arrayList);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmincon20msind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMinContinueMsgIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getMinContinueMsgIndex(String)", jCurrentTimeMillis);
            return jFindMinContinueIndexV2;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean testRealDeleteMsg(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb.append("=?");
        boolean zDelete = iMDBProxy.delete("msg", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("IMMsgDao.testRealDeleteMsg(String)", jCurrentTimeMillis);
        if (zDelete) {
            getFTSSearchMsgBizDaoDelegate().q2(str);
        }
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final void updateMsgFtsIndex(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            try {
                getIMDBProxy().execSQL(O.C("update msg set ", DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, "=0 where ", DBMsgColumn.COLUMN_MSG_ID.key, " in ('", getCommonUtil().LLLLIIL(list, "','"), "') "));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "umsftind", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getReportManager().reportDBCost("IMMsgDao.updateMsgFtsIndex(List)", jCurrentTimeMillis);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Long> LJIIIIZZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null) {
            return new ArrayList();
        }
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT DISTINCT(");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.key);
                sb.append(") FROM ");
                sb.append("msg");
                sb.append(" WHERE ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=?");
                ICursor iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    ArrayList arrayList = new ArrayList();
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(Long.valueOf(iCursorRawQuery.getLong(0)));
                    }
                    getReportManager().reportDBCost("IMMsgDao.hasDuplicateShortId(String)", jCurrentTimeMillis);
                    getIMDBHelper().close(iCursorRawQuery);
                    return arrayList;
                }
                ArrayList arrayList2 = new ArrayList();
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "getDuplicateShortIdList", "java/lang/Exception", ProfileManager.VERSION);
                ArrayList arrayList3 = new ArrayList();
                getIMDBHelper().close((ICursor) null);
                return arrayList3;
            }
        } catch (Throwable th) {
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean batchDeleteMsg(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && list.size() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE msg set ");
            sb.append(DBMsgColumn.COLUMN_DELETED.key);
            sb.append(" = 1 WHERE ");
            sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb.append(" IN (");
            for (String str : list) {
                sb.append("'");
                sb.append(str);
                sb.append("',");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(")");
            boolean zExecSQL = getIMDBProxy().execSQL(sb.toString());
            if (zExecSQL) {
                r3().deleteAllMessage(list);
                getFTSSearchMsgBizDaoDelegate().batchDeleteMsg(list);
            }
            getReportManager().reportDBCost("IMMsgDao.batchDeleteMsg(List)", jCurrentTimeMillis);
            return zExecSQL;
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Long> batchGetMsgServerId(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ICursor iCursorRawQuery = null;
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("(");
                    for (String str : list) {
                        sb.append("'");
                        sb.append(str);
                        sb.append("'");
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    sb.append(")");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SELECT ");
                    DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_SERVER_ID;
                    sb2.append(dBMsgColumn.key);
                    sb2.append(" FROM ");
                    sb2.append("msg");
                    sb2.append(" WHERE ");
                    sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
                    sb2.append(" IN ");
                    sb2.append((Object) sb);
                    iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), null);
                    if (iCursorRawQuery != null) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBMsgColumn.key);
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(Long.valueOf(getCommonUtil().getCursorLongValue(iCursorRawQuery, columnIndex, DBMsgColumn.COLUMN_SERVER_ID.key)));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "batgmsser1id", "java/lang/Exception", ProfileManager.VERSION);
                    loge("batchGetMsgServerId", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.batchGetMsgServerId(List)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        }
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Collection<String> filterExists(Collection<String> collection) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (collection != null && !collection.isEmpty()) {
            logDbFlow("filterExists");
            System.currentTimeMillis();
            HashSet hashSet = new HashSet();
            ICursor iCursorRawQuery = null;
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("(");
                    for (String str : collection) {
                        sb.append("'");
                        sb.append(str);
                        sb.append("',");
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    sb.append(")");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SELECT ");
                    DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_MSG_ID;
                    sb2.append(dBMsgColumn.key);
                    sb2.append(" FROM ");
                    sb2.append("msg");
                    sb2.append(" WHERE ");
                    sb2.append(DBMsgColumn.COLUMN_DELETED.key);
                    sb2.append("=? AND ");
                    sb2.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                    sb2.append("=? AND ");
                    sb2.append(dBMsgColumn.key);
                    sb2.append(" IN ");
                    sb2.append((Object) sb);
                    iCursorRawQuery = getIMDBProxy().rawQuery(sb2.toString(), new String[]{String.valueOf(0), String.valueOf(0)});
                    if (iCursorRawQuery != null) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBMsgColumn.key);
                        while (iCursorRawQuery.moveToNext()) {
                            hashSet.add(iCursorRawQuery.getString(columnIndex));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "filexi2", "java/lang/Exception", ProfileManager.VERSION);
                    loge("filterExists", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.filterExists(Collection)", jCurrentTimeMillis);
                return hashSet;
            } catch (Throwable th) {
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        }
        return new HashSet();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean forceDeleteAllMsg(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        getLeakMsgRepairedRangeStore().update(str, new RangeList(new ArrayList()));
        getCheckRangeListStore().update(str, new RangeList(new ArrayList()));
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=?");
        boolean zDelete = iMDBProxy.delete("msg", StringBuilderCache.release(sb), new String[]{str});
        if (zDelete) {
            r3().deleteAll(str);
            u3().deleteConversation(str);
            getFTSSearchMsgBizDaoDelegate().H(str);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cid:");
        sb2.append(str);
        sb2.append(", result:");
        sb2.append(zDelete);
        logDbFlow(StringBuilderCache.release(sb2));
        getReportManager().reportDBCost("IMMsgDao.forceDeleteAllMsg(String)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getConversationAllMessage(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strX3);
                sb2.append(" order by ");
                sb2.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb2.append(" desc, ");
                sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb2.append(" desc");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str});
                if (iCursorRawQuery != null) {
                    D3(iCursorRawQuery, arrayList, true);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gcon3alme", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllMsgCount", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getConversationAllMessage(String)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<String> getIndexV2InvalidMessageList(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_MSG_ID;
                sb.append(dBMsgColumn.key);
                sb.append(" FROM ");
                sb.append("msg");
                sb.append(" WHERE ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
                sb.append("<?;");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(getSPUtils().getBaseMsgIndexV2())});
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(dBMsgColumn.key);
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(getCommonUtil().getSafeString(iCursorRawQuery.getString(columnIndex)));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gindv2inv4meli", "java/lang/Exception", ProfileManager.VERSION);
                loge("getIndexV2InvalidMessageList");
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getIndexV2InvalidMessageList(String)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLastMsgIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" FROM ");
                sb.append("msg");
                sb.append(" WHERE ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? ORDER BY ");
                sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb.append(" DESC, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" DESC LIMIT 1");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "glasmsind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLastMsgIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cid:");
            sb2.append(str);
            sb2.append(", index:");
            sb2.append(j);
            logDbFlow(StringBuilderCache.release(sb2));
            getReportManager().reportDBCost("IMMsgDao.getLastMsgIndex(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastMsgInfo(String str) {
        Message message;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        message = null;
        Message message2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT ");
            DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
            sb.append(dBMsgColumn.key);
            sb.append(", ");
            DBMsgColumn dBMsgColumn2 = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
            sb.append(dBMsgColumn2.key);
            sb.append(", ");
            DBMsgColumn dBMsgColumn3 = DBMsgColumn.COLUMN_ORDER_INDEX;
            sb.append(dBMsgColumn3.key);
            sb.append(" FROM ");
            sb.append("msg");
            sb.append(" WHERE ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? ORDER BY ");
            sb.append(dBMsgColumn3.key);
            sb.append(" DESC, ");
            sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
            sb.append(" DESC");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(" LIMIT 1");
            ICursor iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str});
            if (iCursorRawQuery != null) {
                try {
                    if (iCursorRawQuery.moveToFirst()) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBMsgColumn.key);
                        int columnIndex2 = iCursorRawQuery.getColumnIndex(dBMsgColumn2.key);
                        int columnIndex3 = iCursorRawQuery.getColumnIndex(dBMsgColumn3.key);
                        message = new Message(getModuleDepend());
                        try {
                            message.setIndex(iCursorRawQuery.getLong(columnIndex));
                            message.setIndexInConversationV2(iCursorRawQuery.getLong(columnIndex2));
                            message.setOrderIndex(iCursorRawQuery.getLong(columnIndex3));
                            message2 = message;
                        } catch (Throwable th) {
                            th = th;
                            iCursor = iCursorRawQuery;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.imm", "glasmsi", "java/lang/Throwable", ProfileManager.VERSION);
                                loge("getLastMsgInfo");
                                IMMonitor.LIZLLL(this.imSdkContext, th);
                                getIMDBHelper().close(iCursor);
                                message2 = message;
                                getReportManager().reportDBCost("IMMsgDao.getLastMsgInfo(String)", jCurrentTimeMillis);
                                return message2;
                            } catch (Throwable th2) {
                                getIMDBHelper().close(iCursor);
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    message = null;
                }
            }
            getIMDBHelper().close(iCursorRawQuery);
        } catch (Throwable th4) {
            th = th4;
            message = null;
        }
        getReportManager().reportDBCost("IMMsgDao.getLastMsgInfo(String)", jCurrentTimeMillis);
        return message2;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLastMsgOrderIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" FROM ");
                sb.append("msg");
                sb.append(" WHERE ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? ORDER BY ");
                sb.append(dBMsgColumn.key);
                sb.append(" DESC, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" DESC LIMIT 1");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "glasmsordind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLastMsgIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cid:");
            sb2.append(str);
            sb2.append(", index:");
            sb2.append(j);
            logDbFlow(StringBuilderCache.release(sb2));
            getReportManager().reportDBCost("IMMsgDao.getLastMsgOrderIndex(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLastShowMsgIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strX3);
                sb2.append(" order by ");
                sb2.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb2.append(" desc, ");
                sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb2.append(" desc limit 1");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "glassmsind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLastShowMsgIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cid:");
            sb3.append(str);
            sb3.append(", index:");
            sb3.append(j);
            logDbFlow(StringBuilderCache.release(sb3));
            getReportManager().reportDBCost("IMMsgDao.getLastShowMsgIndex(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLegalOldestIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(dBMsgColumn.key);
                sb.append(">? order by ");
                sb.append(dBMsgColumn.key);
                sb.append(" asc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" asc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(10000000)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "glegoldind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLegalOldestIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("cid:" + str + ", index:" + j);
            getReportManager().reportDBCost("IMMsgDao.getLegalOldestIndex(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLegalOldestIndexHasIndexV2(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(dBMsgColumn.key);
                sb.append(">? AND ");
                sb.append(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
                sb.append(">0 order by ");
                sb.append(dBMsgColumn.key);
                sb.append(" asc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" asc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(10000000)});
                if (iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "glegoldindhaindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getLegalOldestIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("IMMsgDao getLegalOldestIndex, cid:" + str + ", index:" + j);
            getReportManager().reportDBCost("IMMsgDao.getLegalOldestIndexHasIndexV2(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLegalOldestOrderIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                sb.append(">? order by ");
                sb.append(dBMsgColumn.key);
                sb.append(" asc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" asc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(10000000)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "glegoldordind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLegalOldestOrderIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("cid:" + str + ", orderIndex:" + j);
            getReportManager().reportDBCost("IMMsgDao.getLegalOldestOrderIndex(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxIndexV1(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" FROM ");
                sb.append("msg");
                sb.append(" WHERE ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? ORDER BY ");
                sb.append(dBMsgColumn.key);
                sb.append(" DESC LIMIT 1");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmaxindv1", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMaxIndexV1", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getMaxIndexV1(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxIndexV2(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select max(");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
                sb.append(dBMsgColumn.key);
                sb.append(") as ");
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmaxindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMaxIndexV2", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cid:");
            sb2.append(str);
            sb2.append(", indexV2:");
            sb2.append(j);
            logDbFlow(StringBuilderCache.release(sb2));
            getReportManager().reportDBCost("IMMsgDao.getMaxIndexV2(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxMsgCreatedTime(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SELECT ");
        DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_CREATE_TIME;
        sb.append(dBMsgColumn.key);
        sb.append(" FROM ");
        sb.append("msg");
        sb.append(" WHERE ");
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=? AND ");
        sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
        sb.append("=? ORDER BY ");
        sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
        sb.append(" DESC, ");
        sb.append(dBMsgColumn.key);
        sb.append(" DESC LIMIT 1");
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(0)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmaxmscrti", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMaxMsgCreatedTime", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getMaxMsgCreatedTime(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMinIndexV1(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
            iCursorRawQuery = getIMDBProxy().rawQuery(O.C("SELECT MIN(", dBMsgColumn.key, ") AS ", dBMsgColumn.key, " FROM msg WHERE ", DBMsgColumn.COLUMN_CONVERSATION_ID.key, "=? AND ", dBMsgColumn.key, ">?"), new String[]{str, String.valueOf(10000000)});
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.getMinIndexV1(String)", jCurrentTimeMillis);
                return j;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.getMinIndexV1(String)", jCurrentTimeMillis);
        return j;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMinIndexV2(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT MIN(");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
                sb.append(dBMsgColumn.key);
                sb.append(") AS ");
                sb.append(dBMsgColumn.key);
                sb.append(" FROM ");
                sb.append("msg");
                sb.append(" WHERE ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(dBMsgColumn.key);
                sb.append(">=?;");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(str), String.valueOf(getSPUtils().getBaseMsgIndexV2())});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gminindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMinIndexV2", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getMinIndexV2(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMinOrderIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? order by ");
                sb.append(dBMsgColumn.key);
                sb.append(" asc limit 1");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gminordind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMinOrderIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getMinOrderIndex(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getMsgByServerIdList(List<Long> list) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor;
        List list2;
        StringBuilder sb;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor2 = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        try {
            try {
                sb = new StringBuilder("(");
                i = 0;
                for (Long l : list) {
                    if (l != null) {
                        sb.append(l);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        i++;
                    }
                }
            } catch (Exception e) {
                e = e;
                iCursor = null;
            }
            if (i < 1) {
                getIMDBHelper().close((ICursor) null);
                return null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(sb.substring(0, sb.length() - 1));
            sb2.append(")");
            String strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("select rowid,* from msg where ");
            sb3.append(DBMsgColumn.COLUMN_SERVER_ID.key);
            sb3.append(" in ");
            sb3.append(strRelease);
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb3), null);
            try {
                try {
                    ArrayList arrayList = new ArrayList();
                    if (iCursorRawQuery != null) {
                        while (iCursorRawQuery.moveToNext()) {
                            try {
                                arrayList.add(C3(iCursorRawQuery, true, true));
                            } catch (Exception e2) {
                                e = e2;
                                iCursor2 = arrayList;
                                iCursor = iCursor2;
                                iCursor2 = iCursorRawQuery;
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmsbser1idli", "java/lang/Exception", ProfileManager.VERSION);
                                loge("getMsg", e);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                IMMonitor.LIZLLL(this.imSdkContext, e);
                                getIMDBHelper().close(iCursor2);
                                list2 = iCursor;
                                K3(list2);
                                return list2;
                            }
                        }
                    }
                    getReportManager().reportDBCost("IMMsgDao.getMsgByServerIdList(List)", jCurrentTimeMillis);
                    getIMDBHelper().close(iCursorRawQuery);
                    list2 = arrayList;
                } catch (Throwable th) {
                    th = th;
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
            K3(list2);
            return list2;
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = iCursor2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getMsgListByRowids(List<Integer> list) {
        ICursor iCursorRawQuery = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C("select rowid,* from msg where rowid in ('", getCommonUtil().LLLLIIL(list, "','"), "') and ", DBMsgColumn.COLUMN_DELETED.key, "=0 and ", DBMsgColumn.COLUMN_NET_STATUS.key, "=0"), null);
                if (iCursorRawQuery != null) {
                    if (getIMClient().getOptions().queryOnlyOnceWhenBuildMsgList) {
                        D3(iCursorRawQuery, arrayList, true);
                    } else {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(C3(iCursorRawQuery, true, true));
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmslibrow1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("getMsgListByRowids", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getMsgListByRowids(List)", jCurrentTimeMillis);
            K3(arrayList);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean hasLocalMsg(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (j <= 0) {
            return false;
        }
        ICursor iCursorRawQuery = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT ");
            DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_SERVER_ID;
            sb.append(dBMsgColumn.key);
            sb.append(" FROM ");
            sb.append("msg");
            sb.append(" WHERE ");
            sb.append(dBMsgColumn.key);
            sb.append("=?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(j)});
            if (iCursorRawQuery != null) {
                if (iCursorRawQuery.getCount() > 0) {
                    z = true;
                }
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.hasLocalMsg(Long)", jCurrentTimeMillis);
                return z;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.hasLocalMsg(Long)", jCurrentTimeMillis);
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean hasMsgByConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strX3);
                sb2.append(" limit 1");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    getReportManager().reportDBCost("IMMsgDao.hasMsgByConversation(String)", jCurrentTimeMillis);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "hamsbcon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("hasMsgByConversation", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            return false;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean insertMessage(Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zAddAttachments = false;
        if (message != null && !message.invalid()) {
            getAspectWrapper().LLLZIIL(message, "IMMsgDao.insertMessage");
            getSendMsgCache().checkUpdate(message);
            I3(message);
            H3(message);
            long jInsert = getIMDBProxy().insert("msg", null, G3(message));
            message.setRowId(jInsert);
            r3().upsert(message);
            if (jInsert >= 0) {
                zAddAttachments = true;
                if (message.getDeleted() == 1) {
                    getFTSSearchMsgBizDaoDelegate().q2(message.getUuid());
                }
            }
            Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
            if (propertyItemListMap != null && !propertyItemListMap.isEmpty()) {
                u3().updateMessageProperty(message);
            }
            if (zAddAttachments && message.getAttachments() != null) {
                zAddAttachments = j3().addAttachments(message.getAttachments());
            }
            getReportManager().reportDBCost("IMMsgDao.insertMessage(Message)", jCurrentTimeMillis);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("svrId:");
            sb.append(message.getMsgId());
            sb.append(", uuid:");
            sb.append(message.getUuid());
            sb.append(", result:");
            sb.append(zAddAttachments);
            logDbFlow(StringBuilderCache.release(sb));
        }
        return zAddAttachments;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final void makeB2cInfoMsg(Conversation conversation) {
        ConversationLabelCalculator2 conversationLabelCalculator2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversation != null && !conversation.isGroupChat() && conversation.getLastMessage() != null && conversation.getLastMessage().getIndex() > conversation.getReadIndex() && conversation.getCoreInfo() != null && conversation.getCoreInfo().getOwner() > 0 && (conversationLabelCalculator2 = getIMClient().getConversationLabelCalculator2()) != null && conversationLabelCalculator2.supportB2cEnterpriseMode()) {
            ICursor iCursorRawQuery = null;
            try {
                try {
                    String str = DBMsgColumn.COLUMN_LABEL_LIST_STR.key;
                    DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
                    iCursorRawQuery = getIMDBProxy().rawQuery(O.C("select rowid,* from msg where ", str, " like '% 留资 %' and ", dBMsgColumn.key, ">", Long.valueOf(conversation.getReadIndexV2()), " and ", DBMsgColumn.COLUMN_CONVERSATION_ID.key, "='", conversation.getConversationId(), "' and ", DBMsgColumn.COLUMN_READ_STATUS.key, "=0 and ", DBMsgColumn.COLUMN_DELETED.key, "=0 and ", DBMsgColumn.COLUMN_NET_STATUS.key, "=0 ORDER BY ", dBMsgColumn.key, " DESC LIMIT 1"), null);
                    if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                        conversation.setB2cInfoMessage(C3(iCursorRawQuery, true, true));
                    }
                    getReportManager().reportDBCost("IMMsgDao.makeB2cInfoMsg(Conversation)", jCurrentTimeMillis);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "makb2ims", "java/lang/Exception", ProfileManager.VERSION);
                    loge("makeB2cInfoMsg", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean markUnSendFail(long j) {
        long j2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timeout:");
        sb.append(j);
        sb.append(", minCreateAt:");
        sb.append(jCurrentTimeMillis2);
        logi(StringBuilderCache.release(sb));
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT rowid, * FROM msg WHERE ");
                sb2.append(DBMsgColumn.COLUMN_SERVER_ID.key);
                sb2.append("<=? AND ");
                sb2.append(DBMsgColumn.COLUMN_SENDER.key);
                sb2.append("=? AND ");
                sb2.append(DBMsgColumn.COLUMN_STATUS.key);
                sb2.append("<?");
                String strRelease = StringBuilderCache.release(sb2);
                if (getSPUtils().V3()) {
                    j2 = -1;
                } else {
                    j2 = 0;
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{String.valueOf(j2), String.valueOf(getUid()), String.valueOf(2)});
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        Message messageC3 = C3(iCursorRawQuery, true, true);
                        if (messageC3.getCreatedAt() < jCurrentTimeMillis2 || !TextUtils.equals(ProfileManager.VERSION, messageC3.getLocalExtValue("s:wait_for_send"))) {
                            T3(messageC3.getUuid());
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "marunsenfa", "java/lang/Exception", ProfileManager.VERSION);
                loge("markUnSendFail error", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.markUnSendFail(Long)", jCurrentTimeMillis);
            return true;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    public final ContentValues G3(Message message) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgColumn.COLUMN_MSG_ID.key, message.getUuid());
        long jMax = Math.max(message.getMsgId(), 0L);
        if (getSPUtils().V3() && message.getMsgStatus() == 1 && jMax <= 0) {
            jMax = -1;
        }
        contentValues.put(DBMsgColumn.COLUMN_SERVER_ID.key, Long.valueOf(jMax));
        contentValues.put(DBMsgColumn.COLUMN_CONVERSATION_ID.key, message.getConversationId());
        contentValues.put(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.key, Long.valueOf(message.getConversationShortId()));
        contentValues.put(DBMsgColumn.COLUMN_CONVERSATION_TYPE.key, Integer.valueOf(message.getConversationType()));
        contentValues.put(DBMsgColumn.COLUMN_MSG_TYPE.key, Integer.valueOf(message.getMsgType()));
        contentValues.put(DBMsgColumn.COLUMN_INNER_INDEX.key, Long.valueOf(message.getIndex()));
        contentValues.put(DBMsgColumn.COLUMN_ORDER_INDEX.key, Long.valueOf(message.getOrderIndex()));
        contentValues.put(DBMsgColumn.COLUMN_STATUS.key, Integer.valueOf(message.getMsgStatus()));
        contentValues.put(DBMsgColumn.COLUMN_NET_STATUS.key, Integer.valueOf(message.getSvrStatus()));
        contentValues.put(DBMsgColumn.COLUMN_VERSION.key, Long.valueOf(message.getVersion()));
        contentValues.put(DBMsgColumn.COLUMN_DELETED.key, Integer.valueOf(message.getDeleted()));
        contentValues.put(DBMsgColumn.COLUMN_CREATE_TIME.key, Long.valueOf(message.getCreatedAt()));
        contentValues.put(DBMsgColumn.COLUMN_SENDER.key, Long.valueOf(message.getSender()));
        contentValues.put(DBMsgColumn.COLUMN_CONTENT.key, message.getContent());
        contentValues.put(DBMsgColumn.COLUMN_CONTENT_BYTE.key, message.getContentByte());
        contentValues.put(DBMsgColumn.COLUMN_EXT.key, message.getExtStr());
        contentValues.put(DBMsgColumn.COLUMN_LOCAL_INFO.key, message.getLocalExtStr());
        contentValues.put(DBMsgColumn.COLUMN_READ_STATUS.key, Integer.valueOf(message.getReadStatus()));
        contentValues.put(DBMsgColumn.COLUMN_SEC_SENDER.key, message.getSecSender());
        contentValues.put(DBMsgColumn.COLUMN_PROPERTY_LIST.key, "");
        contentValues.put(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key, Long.valueOf(message.getIndexInConversationV2()));
        contentValues.put(DBMsgColumn.COLUMN_TABLE_FLAG.key, Long.valueOf(message.getTableFlag()));
        contentValues.put(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, Integer.valueOf(message.isNeedBuildFtsIndex()));
        contentValues.put(DBMsgColumn.COLUMN_LABEL_LIST_STR.key, message.getLabelListStr());
        contentValues.put(DBMsgColumn.COLUMN_THREAD_ID.key, message.getThreadId());
        return contentValues;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getFirstShowMsgIndex(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(dBMsgColumn.key);
                sb.append(">? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strX3);
                sb2.append(" order by ");
                sb2.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb2.append(" asc, ");
                sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb2.append(" asc limit 1");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(10000000), String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gfirsmsind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getFirstShowMsgIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cid:");
            sb3.append(str);
            sb3.append(", index:");
            sb3.append(j);
            logDbFlow(StringBuilderCache.release(sb3));
            getReportManager().reportDBCost("IMMsgDao.getFirstShowMsgIndex(String)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean hasLocalMsg(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SELECT ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_MSG_ID;
                sb.append(dBMsgColumn.key);
                sb.append(" FROM ");
                sb.append("msg");
                sb.append(" WHERE ");
                sb.append(dBMsgColumn.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    if (iCursorRawQuery.getCount() > 0) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "halocms", "java/lang/Exception", ProfileManager.VERSION);
                loge("hasLocalMsg", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.hasLocalMsg(String)", jCurrentTimeMillis);
            return z;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final void makeUnreadGroupOwnerMsg(Conversation conversation) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversation != null && conversation.isGroupChat() && conversation.getLastMessage() != null && conversation.getLastMessage().getIndex() > conversation.getReadIndex() && conversation.getCoreInfo() != null && conversation.getCoreInfo().getOwner() > 0) {
            if (conversation != null) {
                if (getAspectWrapper().LJJLIIIJJI(conversation, "IMMsgDao.checkCanSkipWithOpt")) {
                    Map<String, String> localExt = conversation.getLocalExt();
                    if (localExt != null) {
                        String str = localExt.get("a:s_history_unread_group_owner_msg_status");
                        if (!TextUtils.isEmpty(str) && !conversation.isRestoring && ProfileManager.VERSION.equals(str)) {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            ICursor iCursor = null;
            ArrayList arrayList = null;
            iCursor = null;
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("select rowid,* from msg where ");
                    sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                    sb.append("=? AND ");
                    sb.append(DBMsgColumn.COLUMN_SENDER.key);
                    sb.append("=? AND ");
                    sb.append(DBMsgColumn.COLUMN_READ_STATUS.key);
                    sb.append("=? AND ");
                    sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                    sb.append(">? AND ");
                    sb.append(DBMsgColumn.COLUMN_DELETED.key);
                    sb.append("=? AND ");
                    sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                    sb.append("=?");
                    String strX3 = x3(conversation.getConversationId(), StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strX3);
                    sb2.append(" order by ");
                    sb2.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb2.append(" desc, ");
                    sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb2.append(" desc");
                    iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{conversation.getConversationId(), String.valueOf(conversation.getCoreInfo().getOwner()), String.valueOf(0), String.valueOf(conversation.getReadIndex()), String.valueOf(0), String.valueOf(0)});
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                conversation.setUnreadGroupOwnerMessages(null);
                List<IMessageFilter> list = getConversationListModel().c;
                ArrayList arrayList2 = new ArrayList();
                if (list != null && !list.isEmpty()) {
                    arrayList2.addAll(list);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (iCursorRawQuery.moveToNext() && !CollectionUtils.LIZ(arrayList2)) {
                    getAspectWrapper().J0(arrayList2, C3(iCursorRawQuery, true, true), linkedHashSet, "IMMsgDao.makeUnreadGroupOwnerMsg");
                }
                getReportManager().reportDBCost("IMMsgDao.makeUnreadGroupOwnerMsg(Conversation)", jCurrentTimeMillis);
                if (!CollectionUtils.LIZ(linkedHashSet)) {
                    arrayList = new ArrayList(linkedHashSet);
                }
                conversation.setUnreadGroupOwnerMessages(arrayList);
                getIMDBHelper().close(iCursorRawQuery);
            } catch (Exception e2) {
                e = e2;
                iCursor = iCursorRawQuery;
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "makunrgrowms", "java/lang/Exception", ProfileManager.VERSION);
                loge("makeUnreadGroupOwnerMsg", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                getIMDBHelper().close(iCursor);
            } catch (Throwable th2) {
                th = th2;
                iCursor = iCursorRawQuery;
                getIMDBHelper().close(iCursor);
                throw th;
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean markLocalMsgRead(List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (list != null && !list.isEmpty()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBMsgColumn.COLUMN_READ_STATUS.key, (Integer) 1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append(" IN (");
            sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
            sb.append(")");
            if (getIMDBProxy().update("msg", contentValues, StringBuilderCache.release(sb), null) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("IMMsgDao.markLocalMsgRead(List)", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message LLLZIL(Conversation conversation, boolean z) {
        return Q3(conversation, !z);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastHintMessageOpt(Conversation conversation, Message message) {
        return N3(conversation, message, true);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean hasMsgWhenOrderLessMinIndex(String str, long j) {
        return LJJJZ(j * 1000, str);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> initMessageList(String str, int i) {
        return initMessageList(str, i, null);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> LLZZ(List<String> list, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<Message> listY3 = y3(list, !z);
        getReportManager().reportDBCost("IMMsgDao.batchGetMsgByUuidForBuildConversationList", jCurrentTimeMillis);
        return listY3;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastHintMessageByUuid(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId=");
        sb.append(str);
        sb.append(", uuid=");
        sb.append(str2);
        logi(StringBuilderCache.release(sb));
        return getLastShowMsgByUuid(str2, str);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastShowMsgByUuid(String str, String str2) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Message messageO3 = O3(str, str2, true);
        getReportManager().reportDBCost("IMMsgDao.getLastShowMsgByUuid(String,String)", jCurrentTimeMillis);
        return messageO3;
    }

    public final String x3(String str, String str2) {
        long jB3 = getSPUtils().B3(str);
        if (jB3 > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(" AND ");
            sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb.append(">");
            sb.append(jB3);
            sb.append(" ");
            return StringBuilderCache.release(sb);
        }
        return str2;
    }

    public final Message B3(ICursor iCursor, DbQueryMessageParam dbQueryMessageParam) {
        Message message = new Message(getModuleDepend());
        if (dbQueryMessageParam.LIZ) {
            message.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_EXT.key)));
        }
        if (dbQueryMessageParam.LIZIZ) {
            message.setSvrStatus(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_NET_STATUS.key)));
        }
        if (dbQueryMessageParam.LIZJ) {
            message.setDeleted(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_DELETED.key)));
        }
        if (dbQueryMessageParam.LIZLLL) {
            message.setVersion(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_VERSION.key)));
        }
        return message;
    }

    public final Message Q3(final Conversation conversation, boolean z) {
        final Message messageP3;
        if (conversation == null) {
            return null;
        }
        String lastShowMessageUuid = conversation.getLastShowMessageUuid();
        String conversationId = conversation.getConversationId();
        if ((TextUtils.isEmpty(lastShowMessageUuid) || TextUtils.isEmpty(conversationId) || (messageP3 = O3(lastShowMessageUuid, conversationId, z)) == null) && (messageP3 = P3(conversationId, z)) != null && !messageP3.getUuid().equals(lastShowMessageUuid)) {
            IMSdkContext iMSdkContext = this.imSdkContext;
            DbType dbType = DbType.CONV;
            if (iMSdkContext.LIZIZ(dbType)) {
                executeDB(new DbTaskParams("updateConversationLastShowMsgUuid", dbType, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14tH
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        IMMsgDao iMMsgDao = this.a;
                        iMMsgDao.l3().updateConversationLastShowMsgUuid(conversation, messageP3);
                        return null;
                    }
                }));
            } else {
                l3().updateConversationLastShowMsgUuid(conversation, messageP3);
                return messageP3;
            }
        }
        return messageP3;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message p1(String str, DbQueryMessageParam dbQueryMessageParam) {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Message messageB3 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            iCursorRawQuery = getIMDBProxy().rawQuery(O.C("SELECT ", getCommonUtil().LLLLIIL(F3(dbQueryMessageParam), Constants.ACCEPT_TIME_SEPARATOR_SP), " FROM msg WHERE ", DBMsgColumn.COLUMN_MSG_ID.key, "=?"), new String[]{str});
            if (iCursorRawQuery != null) {
                try {
                    if (iCursorRawQuery.moveToFirst()) {
                        messageB3 = B3(iCursorRawQuery, dbQueryMessageParam);
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.imm", "gms", "java/lang/Throwable", ProfileManager.VERSION);
                        loge("getMsg", th);
                        IMMonitor.LIZLLL(this.imSdkContext, th);
                        getIMDBHelper().close(iCursorRawQuery);
                        getReportManager().reportDBCost("IMMsgDao.getMsg(String,QueryMessageParam)", jCurrentTimeMillis);
                        return messageB3;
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
        getReportManager().reportDBCost("IMMsgDao.getMsg(String,QueryMessageParam)", jCurrentTimeMillis);
        return messageB3;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMessageSendStatus(String str, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgColumn.COLUMN_STATUS.key, String.valueOf(i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb.append("=?");
        if (getIMDBProxy().update("msg", contentValues, StringBuilderCache.release(sb), new String[]{str}) > 0) {
            z = true;
        }
        getReportManager().reportDBCost("IMMsgDao.updateMessageSendStatus(String,Int)", jCurrentTimeMillis);
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMsgLocalExt(String str, Map<String, String> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uuid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        String str2 = DBMsgColumn.COLUMN_LOCAL_INFO.key;
        getConvertUtils().getClass();
        contentValues.put(str2, ConvertUtils.s3(map));
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb2.append("=?");
        if (iMDBProxy.update("msg", contentValues, StringBuilderCache.release(sb2), new String[]{str}) != -1) {
            z = true;
        }
        getReportManager().reportDBCost("IMMsgDao.updateMsgLocalExt(String,Map)", jCurrentTimeMillis);
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMsgVersion(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (!TextUtils.isEmpty(str) && j > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uuid:");
            sb.append(str);
            sb.append(", version:");
            sb.append(j);
            logDbFlow(StringBuilderCache.release(sb));
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBMsgColumn.COLUMN_VERSION.key, Long.valueOf(j));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb2.append("=?");
            if (getIMDBProxy().update("msg", contentValues, StringBuilderCache.release(sb2), new String[]{str}) > 0) {
                z = true;
            }
            getReportManager().reportDBCost("IMMsgDao.updateMsgVersion(String,Long)", jCurrentTimeMillis);
        }
        return z;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int LJIL(long j, String str) {
        int i = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT COUNT(*) FROM msg WHERE ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb.append("<=?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(j)});
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                i = iCursorRawQuery.getInt(0);
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.getMsgCountByOrderIndex(String,Long)", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.getMsgCountByOrderIndex(String,Long)", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean LJJJZ(long j, String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT ");
            sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb.append(" FROM ");
            sb.append("msg");
            sb.append(" WHERE ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb.append("<=? LIMIT ?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(j), ProfileManager.VERSION});
            if (iCursorRawQuery != null) {
                if (iCursorRawQuery.getCount() > 0) {
                    z = true;
                }
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.hasMsgByOrderIndex(String,Long)", jCurrentTimeMillis);
                return z;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.hasMsgByOrderIndex(String,Long)", jCurrentTimeMillis);
        return z;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0078: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:33947768), block:B:20:0x0078 */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message LLLLLZ(long j, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor2 = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_SERVER_ID.key);
                sb.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(j)});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageC3 = C3(iCursorRawQuery, z, true);
                            getReportManager().reportDBCost("IMMsgDao.getMsg(Long,Boolean)", jCurrentTimeMillis);
                            Message messageJ3 = J3(messageC3);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageJ3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gms", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getMsg", e);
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

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00b7: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:33947831), block:B:22:0x00b7 */
    public final Message P3(String str, boolean z) throws Throwable {
        ICursor iCursor;
        ICursor iCursorRawQuery;
        ICursor iCursor2 = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strX3);
                sb2.append(" order by ");
                sb2.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb2.append(" desc, ");
                sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb2.append(" desc limit 1");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageC3 = C3(iCursorRawQuery, true, z);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageC3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "getLastShowMsgInner", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getLastShowMsg", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                iCursorRawQuery = null;
            } catch (Throwable th) {
                th = th;
                getIMDBHelper().close(iCursor2);
                throw th;
            }
            getIMDBHelper().close(iCursorRawQuery);
            return null;
        } catch (Throwable th2) {
            th = th2;
            iCursor2 = iCursor;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final void checkMissedMsgIndexV2List(String str, List<Long> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (CollectionUtils.LIZ(list)) {
            return;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(dBMsgColumn.key);
                sb.append(" in('");
                sb.append(getCommonUtil().LLLLIIL(list, "','"));
                sb.append("') AND ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    int columnIndex = iCursorRawQuery.getColumnIndex(dBMsgColumn.key);
                    while (iCursorRawQuery.moveToNext()) {
                        list.remove(Long.valueOf(iCursorRawQuery.getLong(columnIndex)));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "chmis3msindv2li", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("checkMissedMsgIndexV2List", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.checkMissedMsgIndexV2List(String,List)", jCurrentTimeMillis);
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long computeUnreadMsgCount(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select count(*) from ");
                sb.append("msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                sb.append(">? AND ");
                sb.append(DBMsgColumn.COLUMN_SENDER.key);
                sb.append("!=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_READ_STATUS.key);
                sb.append("=?");
                int i = 0;
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(0), String.valueOf(j), String.valueOf(getUid()), String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    i = iCursorRawQuery.getInt(0);
                }
                getReportManager().reportDBCost("IMMsgDao.computeUnreadMsgCount(String,Long)", jCurrentTimeMillis);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "com8unrmscou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("computeUnreadMsgCount error");
                IMMonitor.LIZLLL(this.imSdkContext, e);
                getIMDBHelper().close(iCursorRawQuery);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("computeUnreadMsgCount:0, cid:");
                sb2.append(str);
                logDbFlow(StringBuilderCache.release(sb2));
                return 0L;
            }
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean deleteMsgByTime(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=? AND ");
        sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
        sb.append("<?");
        boolean zDelete = iMDBProxy.delete("msg", StringBuilderCache.release(sb), new String[]{str, String.valueOf(j)});
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMMsgDao deleteMsgByTime, cid:");
        sb2.append(str);
        sb2.append(", limitTime:");
        sb2.append(j);
        sb2.append(", ret:");
        sb2.append(zDelete);
        logi(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("IMMsgDao deleteMsgByTime, cid:");
        sb3.append(str);
        sb3.append(", result:");
        sb3.append(zDelete);
        logDbFlow(StringBuilderCache.release(sb3));
        if (zDelete) {
            getFTSSearchMsgBizDaoDelegate().LLLLIIIILLL(j, str);
        }
        getReportManager().reportDBCost("IMMsgDao.deleteMsgByTime(String,Long)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean forceDeleteMsgByMinIndex(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = 1000 * j;
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=? AND ");
        sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
        sb.append("<=?");
        boolean zDelete = iMDBProxy.delete("msg", StringBuilderCache.release(sb), new String[]{str, String.valueOf(j2)});
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cid:");
        sb2.append(str);
        sb2.append(", minIndex:");
        sb2.append(j);
        sb2.append(", ret:");
        sb2.append(zDelete);
        logi(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("cid:");
        sb3.append(str);
        sb3.append(", result:");
        sb3.append(zDelete);
        logDbFlow(StringBuilderCache.release(sb3));
        if (zDelete) {
            getFTSSearchMsgBizDaoDelegate().d(j2, str);
        }
        getReportManager().reportDBCost("IMMsgDao.forceDeleteMsgByMinIndex(String,Long)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getConMessagesDesc(String str, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        if (str == null || str.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                String strX3 = x3(str, O.C("SELECT rowid, * FROM msg WHERE ", DBMsgColumn.COLUMN_CONVERSATION_ID.key, "=?  AND ", DBMsgColumn.COLUMN_NET_STATUS.key, "=? "));
                new StringBuilder();
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C(strX3, " ORDER BY ", DBMsgColumn.COLUMN_ORDER_INDEX.key, " DESC, ", DBMsgColumn.COLUMN_CREATE_TIME.key, " DESC LIMIT ?"), new String[]{str, String.valueOf(0), String.valueOf(i)});
                D3(iCursorRawQuery, arrayList, true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gcon37mesdes1", "java/lang/Exception", ProfileManager.VERSION);
                loge("getConMessagesDesc", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getConMessagesDesc(String,Int)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getIndexByIndexV2(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
                sb.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(j)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j2 = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gindbindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("getIndexByIndexV2", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getIndexByIndexV2(String,Long)", jCurrentTimeMillis);
            return j2;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Long> getIndexV2ListByRange(String str, Range range) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        if (!TextUtils.isEmpty(str) && range.isValid()) {
            ArrayList arrayList = new ArrayList();
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("select ");
                    DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
                    sb.append(dBMsgColumn.key);
                    sb.append(" from ");
                    sb.append("msg");
                    sb.append(" where ");
                    sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                    sb.append("=? AND ");
                    sb.append(dBMsgColumn.key);
                    sb.append(">=? AND ");
                    sb.append(dBMsgColumn.key);
                    sb.append("<=? order by ");
                    sb.append(dBMsgColumn.key);
                    sb.append(" asc");
                    iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(range.start), String.valueOf(range.end)});
                    if (iCursorRawQuery != null) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBMsgColumn.key);
                        while (iCursorRawQuery.moveToNext()) {
                            long j = iCursorRawQuery.getLong(columnIndex);
                            if (j >= range.start && j <= range.end) {
                                arrayList.add(Long.valueOf(j));
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gindv2libran", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getIndexV2ListByRange", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.getIndexV2ListByRange(String,Range)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getIndexV2ListByRange, invalid cid:");
        sb2.append(str);
        sb2.append(", range:");
        sb2.append(range);
        loge(StringBuilderCache.release(sb2));
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastSendMsg(String str, long j) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_SENDER.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_DELETED.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
            sb.append("=?");
            String strX3 = x3(str, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strX3);
            sb2.append(" order by ");
            sb2.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb2.append(" desc, ");
            sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
            sb2.append(" desc limit 1");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(j), String.valueOf(getUid()), String.valueOf(0), String.valueOf(0)});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageC3 = C3(iCursorRawQuery, true, true);
                            getReportManager().reportDBCost("IMMsgDao.getLastSendMsg(String,Long)", jCurrentTimeMillis);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageC3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "glassenms", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getLastShowMsg", e);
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

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLegalOldestIndexByMinOrder(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(dBMsgColumn.key);
                sb.append(">? AND ");
                sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb.append(">=? order by ");
                sb.append(dBMsgColumn.key);
                sb.append(" asc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" asc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(10000000), String.valueOf(j)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j2 = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "glegoldindbminord", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLegalOldestIndexByOrder", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("getLegalOldestIndexByOrder, cid:" + str + ", index:" + j2);
            getReportManager().reportDBCost("IMMsgDao.getLegalOldestIndexByMinOrder(String,Long)", jCurrentTimeMillis);
            return j2;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxOrderIndex(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT max(");
            sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb.append(") FROM ");
            sb.append("msg");
            sb.append(" WHERE ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
            sb.append("<=? LIMIT ?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(j), String.valueOf(50)});
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                j2 = iCursorRawQuery.getLong(0);
            }
            getReportManager().reportDBCost("IMMsgDao.getMaxOrderIndex(String,Long)", jCurrentTimeMillis);
        } finally {
            try {
                return j2;
            } finally {
            }
        }
        return j2;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getMsgByIndex(String str, long j) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        if (j <= 0) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
            sb.append("=? and ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append(" =?  and ");
            sb.append(DBMsgColumn.COLUMN_SERVER_ID.key);
            sb.append(" >0 ");
            String strRelease = StringBuilderCache.release(sb);
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j);
            sb2.append("");
            iCursorRawQuery = iMDBProxy.rawQuery(strRelease, new String[]{StringBuilderCache.release(sb2), str});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageC3 = C3(iCursorRawQuery, true, true);
                            getReportManager().reportDBCost("IMMsgDao.getMsgByIndex(String,Long)", jCurrentTimeMillis);
                            Message messageJ3 = J3(messageC3);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageJ3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmsbind", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getMsg", e);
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

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int getMsgCountByRowids(String str, List<Integer> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return 0;
        }
        if (getSPUtils().B3(str) <= 0) {
            return list.size();
        }
        ICursor iCursorRawQuery = null;
        try {
            iCursorRawQuery = getIMDBProxy().rawQuery(x3(str, O.C("SELECT count(*) FROM msg WHERE rowid IN (", getCommonUtil().LLLLIIL(list, Constants.ACCEPT_TIME_SEPARATOR_SP), ")")), null);
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                i = iCursorRawQuery.getInt(0);
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.getMsgCountByRowids(String,List)", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.getMsgCountByRowids(String,List)", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getMsgList(List<String> list, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
                sb.append(" in ('");
                sb.append(getCommonUtil().LLLLIIL(list, "','"));
                sb.append("')  AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                sb.append(">? order by ");
                sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb.append(" desc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" desc");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(0), String.valueOf(0), String.valueOf(j)});
                if (iCursorRawQuery != null) {
                    if (getIMClient().getOptions().queryOnlyOnceWhenBuildMsgList) {
                        D3(iCursorRawQuery, arrayList, true);
                    } else {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(C3(iCursorRawQuery, true, true));
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmsli", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("getMsgList", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getMsgList(List,Long)", jCurrentTimeMillis);
            K3(arrayList);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getOrderIndex(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convId:");
        sb.append(str);
        sb.append(", mgsIndex:");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        long j2 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb2.append(dBMsgColumn.key);
                sb2.append(" FROM ");
                sb2.append("msg");
                sb2.append(" WHERE ");
                sb2.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb2.append("=? AND ");
                sb2.append(DBMsgColumn.COLUMN_DELETED.key);
                sb2.append("=? AND ");
                sb2.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb2.append("=? AND ");
                sb2.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                sb2.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j2 = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gordind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getOrderIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getOrderIndex(String,Long)", jCurrentTimeMillis);
            return j2;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getOrderIndexByIndexV2(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convId:");
        sb.append(str);
        sb.append(", msgIndexV2:");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        long j2 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb2.append(dBMsgColumn.key);
                sb2.append(" from ");
                sb2.append("msg");
                sb2.append(" where ");
                sb2.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb2.append("=? AND ");
                sb2.append(DBMsgColumn.COLUMN_DELETED.key);
                sb2.append("=? AND ");
                sb2.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb2.append("=? AND ");
                sb2.append(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
                sb2.append("=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j2 = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gordindbindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("getOrderIndex", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getOrderIndexByIndexV2(String,Long)", jCurrentTimeMillis);
            return j2;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x009a: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:33947802), block:B:22:0x009a */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getTargetMsgByOrderIndex(String str, long j) throws Throwable {
        ICursor iCursor;
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor2 = null;
        try {
            if (j <= 0) {
                return null;
            }
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb.append("=? and ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append(" =? ");
                String strRelease = StringBuilderCache.release(sb);
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(j);
                sb2.append("");
                iCursorRawQuery = iMDBProxy.rawQuery(strRelease, new String[]{StringBuilderCache.release(sb2), str});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageC3 = C3(iCursorRawQuery, true, true);
                            getReportManager().reportDBCost("IMMsgDao.getTargetMsgByOrderIndex(String,Long)", jCurrentTimeMillis);
                            Message messageJ3 = J3(messageC3);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageJ3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gtarmsbordind", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getMsg", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                iCursorRawQuery = null;
            } catch (Throwable th) {
                th = th;
                getIMDBHelper().close(iCursor2);
                throw th;
            }
            getIMDBHelper().close(iCursorRawQuery);
            return null;
        } catch (Throwable th2) {
            th = th2;
            iCursor2 = iCursor;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean markLocalMsgRead(String str, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update msg set ");
        sb.append(DBMsgColumn.COLUMN_READ_STATUS.key);
        sb.append("=");
        sb.append(1);
        sb.append(" where ");
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("='");
        sb.append(str);
        sb.append("' and ");
        sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
        sb.append("<");
        sb.append(j);
        boolean zExecSQL = getIMDBProxy().execSQL(StringBuilderCache.release(sb));
        getReportManager().reportDBCost("IMMsgDao.markLocalMsgRead(String,Long)", jCurrentTimeMillis);
        return zExecSQL;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x007b: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:33947771), block:B:22:0x007b */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message p0(String str, boolean z) throws Throwable {
        ICursor iCursor;
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor2 = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
                sb.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageC3 = C3(iCursorRawQuery, z, true);
                            getReportManager().reportDBCost("IMMsgDao.getMsg(String,Boolean)", jCurrentTimeMillis);
                            Message messageJ3 = J3(messageC3);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageJ3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gms", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getMsg", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                iCursorRawQuery = null;
            } catch (Throwable th) {
                th = th;
                getIMDBHelper().close(iCursor2);
                throw th;
            }
            getIMDBHelper().close(iCursorRawQuery);
            return null;
        } catch (Throwable th2) {
            th = th2;
            iCursor2 = iCursor;
        }
    }

    public final List<Message> y3(List<String> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            ICursor iCursorRawQuery = null;
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("(");
                    for (int i = 0; i < list.size(); i++) {
                        sb.append("'");
                        sb.append(list.get(i));
                        sb.append("'");
                        if (i < list.size() - 1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb.append(")");
                    IMDBProxy iMDBProxy = getIMDBProxy();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("select rowid,* from msg where ");
                    sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
                    sb2.append(" IN ");
                    sb2.append(sb.toString());
                    sb2.append(" and ");
                    sb2.append(DBMsgColumn.COLUMN_DELETED.key);
                    sb2.append(" = ");
                    sb2.append(String.valueOf(0));
                    sb2.append(" and ");
                    sb2.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                    sb2.append(" = ");
                    sb2.append(String.valueOf(0));
                    iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), null);
                    ArrayList arrayList = new ArrayList();
                    E3(iCursorRawQuery, arrayList, true, true, true, z);
                    K3(arrayList);
                    return arrayList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "batchGetMsgByUuidInner", "java/lang/Exception", ProfileManager.VERSION);
                    loge("batchGetMsgByUuidInner", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDBHelper().close(iCursorRawQuery);
                    return new ArrayList();
                }
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Map<String, List<Message>> C1(List<String> list, boolean z) {
        ICursor iCursorRawQuery;
        boolean z2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (CollectionUtils.LIZ(list)) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT rowid, * FROM msg WHERE ");
            sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb.append(" IN (");
            sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
            sb.append(") AND ");
            sb.append(DBMsgColumn.COLUMN_DELETED.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_READ_STATUS.key);
            sb.append("=? ORDER BY ");
            sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb.append(" DESC, ");
            sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
            sb.append(" DESC");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(0), String.valueOf(0), String.valueOf(0)});
            try {
                ArrayList arrayList = new ArrayList();
                if (iCursorRawQuery != null) {
                    if (!z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    E3(iCursorRawQuery, arrayList, true, true, true, z2);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Message message = (Message) it.next();
                    List arrayList2 = (List) map.get(message.getConversationId());
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(message);
                    map.put(message.getConversationId(), arrayList2);
                }
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.imm", "getMsgListMapForConversationList", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("getMsgListMap", th);
                    IMMonitor.LIZLLL(this.imSdkContext, th);
                    getIMDBHelper().close(iCursorRawQuery);
                    getReportManager().reportDBCost("IMMsgDao.getMentionMsgMapForConversationList", jCurrentTimeMillis);
                    return map;
                } catch (Throwable th2) {
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            iCursorRawQuery = null;
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.getMentionMsgMapForConversationList", jCurrentTimeMillis);
        return map;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean LJJIZ(Message message, DbUpdateMessageParam dbUpdateMessageParam) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zUpdateAttachments = false;
        if (message == null || message.invalid()) {
            return false;
        }
        getAspectWrapper().LLLZIIL(message, "IMMsgDao.updateMessage");
        getSendMsgCache().checkUpdate(message);
        I3(message);
        H3(message);
        ContentValues contentValues = new ContentValues();
        DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_MSG_ID;
        contentValues.put(dBMsgColumn.key, message.getUuid());
        if (dbUpdateMessageParam.LIZ) {
            contentValues.put(DBMsgColumn.COLUMN_STATUS.key, Integer.valueOf(message.getMsgStatus()));
        }
        if (dbUpdateMessageParam.LIZIZ) {
            contentValues.put(DBMsgColumn.COLUMN_CONTENT.key, message.getContent());
            contentValues.put(DBMsgColumn.COLUMN_CONTENT_BYTE.key, message.getContentByte());
        }
        if (dbUpdateMessageParam.LIZJ) {
            contentValues.put(DBMsgColumn.COLUMN_LOCAL_INFO.key, message.getLocalExtStr());
        }
        if (dbUpdateMessageParam.LIZLLL) {
            contentValues.put(DBMsgColumn.COLUMN_TABLE_FLAG.key, Long.valueOf(message.getTableFlag()));
        }
        if (dbUpdateMessageParam.LJFF) {
            contentValues.put(DBMsgColumn.COLUMN_VERSION.key, Long.valueOf(message.getVersion()));
        }
        if (dbUpdateMessageParam.LJI) {
            contentValues.put(DBMsgColumn.COLUMN_EXT.key, message.getExtStr());
        }
        if (dbUpdateMessageParam.LJII) {
            contentValues.put(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.key, Integer.valueOf(message.isNeedBuildFtsIndex()));
        }
        if (dbUpdateMessageParam.LJIIIIZZ) {
            contentValues.put(DBMsgColumn.COLUMN_THREAD_ID.key, message.getThreadId());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dBMsgColumn.key);
        sb.append("=?");
        String strRelease = StringBuilderCache.release(sb);
        String[] strArr = {message.getUuid()};
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMMsgDao.updateMessage");
            if (getIMDBProxy().update("msg", contentValues, strRelease, strArr) > 0) {
                zUpdateAttachments = true;
                if (dbUpdateMessageParam.LIZLLL) {
                    u3().updateMessageProperty(message);
                }
                if (dbUpdateMessageParam.LJ && message.getAttachments() != null) {
                    zUpdateAttachments = j3().updateAttachments(message.getAttachments());
                }
                if (message.isRecalled()) {
                    getFTSSearchMsgBizDaoDelegate().q2(message.getUuid());
                }
            }
        } finally {
            try {
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgDao.updateMessage", zUpdateAttachments);
                getReportManager().reportDBCost("IMMsgDao.updateMessage(Message,UpdateMessageParam)", jCurrentTimeMillis);
                return zUpdateAttachments;
            } catch (Throwable th) {
            }
        }
        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgDao.updateMessage", zUpdateAttachments);
        getReportManager().reportDBCost("IMMsgDao.updateMessage(Message,UpdateMessageParam)", jCurrentTimeMillis);
        return zUpdateAttachments;
    }

    public final Message M3(String str, boolean z) throws Throwable {
        ICursor iCursorRawQuery = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationId=");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SELECT ");
        sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb2.append(", ");
        sb2.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
        sb2.append(", ");
        sb2.append(DBMsgColumn.COLUMN_CONTENT.key);
        sb2.append(", ");
        sb2.append(DBMsgColumn.COLUMN_CONTENT_BYTE.key);
        sb2.append(", ");
        sb2.append(DBMsgColumn.COLUMN_EXT.key);
        sb2.append(" FROM ");
        sb2.append("msg");
        sb2.append(" WHERE ");
        sb2.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb2.append("=? AND ");
        sb2.append(DBMsgColumn.COLUMN_DELETED.key);
        sb2.append("=? AND ");
        sb2.append(DBMsgColumn.COLUMN_NET_STATUS.key);
        sb2.append("=?");
        String strX3 = x3(str, StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strX3);
        sb3.append(" ORDER BY ");
        sb3.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
        sb3.append(" DESC, ");
        sb3.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
        sb3.append(" DESC LIMIT ? OFFSET ?");
        String strRelease = StringBuilderCache.release(sb3);
        String[] strArr = new String[5];
        strArr[0] = str;
        strArr[1] = String.valueOf(0);
        strArr[2] = String.valueOf(0);
        int i = 10;
        strArr[3] = String.valueOf(10);
        char c = 4;
        strArr[4] = String.valueOf(0);
        int i2 = 0;
        boolean z2 = true;
        do {
            try {
                strArr[c] = String.valueOf(i2 * 10);
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, strArr);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            int columnIndex = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_MSG_ID.key);
                            int columnIndex2 = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_MSG_TYPE.key);
                            int columnIndex3 = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_CONTENT.key);
                            int columnIndex4 = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_CONTENT_BYTE.key);
                            int columnIndex5 = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_EXT.key);
                            if (iCursorRawQuery.getCount() == i) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("conversationId=");
                            sb4.append(str);
                            sb4.append(", currentPage=");
                            sb4.append(i2);
                            sb4.append(", pageSize=");
                            try {
                                sb4.append(strArr[3]);
                                sb4.append(", offset=");
                                sb4.append(strArr[4]);
                                sb4.append(", hasMore=");
                                sb4.append(z2);
                                logi(StringBuilderCache.release(sb4));
                                while (iCursorRawQuery.moveToNext()) {
                                    Message message = new Message(getModuleDepend());
                                    message.setUuid(iCursorRawQuery.getString(columnIndex));
                                    message.setMsgType(getCommonUtil().getCursorIntValue(iCursorRawQuery, columnIndex2, DBMsgColumn.COLUMN_MSG_TYPE.key));
                                    message.setContent(iCursorRawQuery.getString(columnIndex3));
                                    message.setContentByte(iCursorRawQuery.getBlob(columnIndex4));
                                    message.setExtStr(iCursorRawQuery.getString(columnIndex5));
                                    if (getAspectWrapper().w2(message, "IMMsgDao.getLastHintMessageInner")) {
                                        try {
                                            Message messageO3 = O3(message.getUuid(), str, z);
                                            getIMDBHelper().close(iCursorRawQuery);
                                            return messageO3;
                                        } catch (Exception e) {
                                            e = e;
                                            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "getLastHintMessageInner", "java/lang/Exception", ProfileManager.VERSION);
                                            loge("getLastHintMessageInner", e);
                                            IMMonitor.LIZLLL(this.imSdkContext, e);
                                            getIMDBHelper().close(iCursorRawQuery);
                                            iCursorRawQuery = null;
                                            i = 10;
                                            c = 4;
                                        }
                                    }
                                }
                                i2++;
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            getIMDBHelper().close(iCursorRawQuery);
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                }
            } catch (Exception e4) {
                e = e4;
                iCursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
            }
            getIMDBHelper().close(iCursorRawQuery);
            iCursorRawQuery = null;
            i = 10;
            c = 4;
        } while (z2);
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getCheckMsgListByIndexV2Range(String str, Range range) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str) && range != null && range.isValid()) {
            ArrayList arrayList = new ArrayList();
            ICursor iCursorRawQuery = null;
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SELECT ");
                    DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_MSG_ID;
                    sb.append(dBMsgColumn.key);
                    sb.append(", ");
                    DBMsgColumn dBMsgColumn2 = DBMsgColumn.COLUMN_INNER_INDEX;
                    sb.append(dBMsgColumn2.key);
                    sb.append(", ");
                    DBMsgColumn dBMsgColumn3 = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
                    sb.append(dBMsgColumn3.key);
                    sb.append(", ");
                    DBMsgColumn dBMsgColumn4 = DBMsgColumn.COLUMN_NET_STATUS;
                    sb.append(dBMsgColumn4.key);
                    sb.append(", ");
                    DBMsgColumn dBMsgColumn5 = DBMsgColumn.COLUMN_DELETED;
                    sb.append(dBMsgColumn5.key);
                    sb.append(" FROM ");
                    sb.append("msg");
                    sb.append(" WHERE ");
                    sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                    sb.append("=? AND ");
                    sb.append(dBMsgColumn3.key);
                    sb.append(">=? AND ");
                    sb.append(dBMsgColumn3.key);
                    sb.append("<=?;");
                    iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(range.start), String.valueOf(range.end)});
                    if (iCursorRawQuery != null) {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBMsgColumn.key);
                        int columnIndex2 = iCursorRawQuery.getColumnIndex(dBMsgColumn2.key);
                        int columnIndex3 = iCursorRawQuery.getColumnIndex(dBMsgColumn3.key);
                        int columnIndex4 = iCursorRawQuery.getColumnIndex(dBMsgColumn4.key);
                        int columnIndex5 = iCursorRawQuery.getColumnIndex(dBMsgColumn5.key);
                        while (iCursorRawQuery.moveToNext()) {
                            Message message = new Message(getModuleDepend());
                            message.setUuid(getCommonUtil().getSafeString(iCursorRawQuery.getString(columnIndex)));
                            message.setIndex(getCommonUtil().getCursorLongValue(iCursorRawQuery, columnIndex2, DBMsgColumn.COLUMN_INNER_INDEX.key));
                            message.setIndexInConversationV2(getCommonUtil().getCursorLongValue(iCursorRawQuery, columnIndex3, DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key));
                            message.setSvrStatus(getCommonUtil().getCursorIntValue(iCursorRawQuery, columnIndex4, DBMsgColumn.COLUMN_NET_STATUS.key));
                            message.setDeleted(getCommonUtil().getCursorIntValue(iCursorRawQuery, columnIndex5, DBMsgColumn.COLUMN_DELETED.key));
                            arrayList.add(message);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gchmslibindv2ran", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getLocalMsgMapByIndexV2Range", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.getCheckMsgListByIndexV2Range(String,Range)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        }
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getUnSendMsgList(long j, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(2);
            arrayList2.add(5);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SELECT rowid, ");
            DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_CONVERSATION_ID;
            sb.append(dBMsgColumn.key);
            sb.append(", ");
            DBMsgColumn dBMsgColumn2 = DBMsgColumn.COLUMN_SERVER_ID;
            sb.append(dBMsgColumn2.key);
            sb.append(", ");
            DBMsgColumn dBMsgColumn3 = DBMsgColumn.COLUMN_MSG_ID;
            sb.append(dBMsgColumn3.key);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            DBMsgColumn dBMsgColumn4 = DBMsgColumn.COLUMN_CREATE_TIME;
            sb.append(dBMsgColumn4.key);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            DBMsgColumn dBMsgColumn5 = DBMsgColumn.COLUMN_STATUS;
            sb.append(dBMsgColumn5.key);
            sb.append(" FROM ");
            sb.append("msg");
            sb.append(" WHERE ");
            sb.append(dBMsgColumn5.key);
            sb.append(" NOT IN (");
            sb.append(getCommonUtil().LLLLIIL(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP));
            sb.append(") AND ");
            sb.append(dBMsgColumn2.key);
            sb.append(">0 AND rowid>? ORDER BY rowid ASC LIMIT ?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(j), String.valueOf(i)});
            if (iCursorRawQuery != null) {
                int columnIndex = iCursorRawQuery.getColumnIndex("rowid");
                int columnIndex2 = iCursorRawQuery.getColumnIndex(dBMsgColumn.key);
                int columnIndex3 = iCursorRawQuery.getColumnIndex(dBMsgColumn2.key);
                int columnIndex4 = iCursorRawQuery.getColumnIndex(dBMsgColumn3.key);
                int columnIndex5 = iCursorRawQuery.getColumnIndex(dBMsgColumn4.key);
                int columnIndex6 = iCursorRawQuery.getColumnIndex(dBMsgColumn5.key);
                while (iCursorRawQuery.moveToNext()) {
                    long j2 = iCursorRawQuery.getLong(columnIndex);
                    String string = iCursorRawQuery.getString(columnIndex2);
                    long j3 = iCursorRawQuery.getLong(columnIndex3);
                    String string2 = iCursorRawQuery.getString(columnIndex4);
                    long j4 = iCursorRawQuery.getLong(columnIndex5);
                    int i2 = iCursorRawQuery.getInt(columnIndex6);
                    Message message = new Message(getModuleDepend());
                    message.setRowId(j2);
                    message.setConversationId(string);
                    message.setMsgId(j3);
                    message.setUuid(string2);
                    message.setCreatedAt(j4);
                    message.setMsgStatus(i2);
                    arrayList.add(message);
                }
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.getUnSendMsgList(Long,Int)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.getUnSendMsgList(Long,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> querySpecialMessageList(String str, int[] iArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str) && iArr != null && iArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder("(");
            for (int i = 0; i < iArr.length; i++) {
                sb.append(iArr[i]);
                if (i < iArr.length - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            sb.append(")");
            ICursor iCursorRawQuery = null;
            try {
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("select rowid,* from msg where ");
                    sb2.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                    sb2.append("=? AND ");
                    sb2.append(DBMsgColumn.COLUMN_DELETED.key);
                    sb2.append("=? AND ");
                    sb2.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                    sb2.append("=? AND ");
                    sb2.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb2.append(" IN ");
                    sb2.append((Object) sb);
                    String strX3 = x3(str, StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strX3);
                    sb3.append(" order by ");
                    sb3.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb3.append(" desc, ");
                    sb3.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb3.append(" desc");
                    iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb3), new String[]{str, String.valueOf(0), String.valueOf(0)});
                    if (iCursorRawQuery != null) {
                        if (getIMClient().getOptions().queryOnlyOnceWhenBuildMsgList) {
                            D3(iCursorRawQuery, arrayList, true);
                        } else {
                            while (iCursorRawQuery.moveToNext()) {
                                arrayList.add(C3(iCursorRawQuery, true, true));
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "qspemeli", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    loge("querySpecialMessageList", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("cid:");
                sb4.append(str);
                sb4.append(", count:");
                sb4.append(arrayList.size());
                logDbFlow(StringBuilderCache.release(sb4));
                getReportManager().reportDBCost("IMMsgDao.querySpecialMessageList(String,int[])", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
                getIMDBHelper().close((ICursor) null);
                throw th;
            }
        }
        return Collections.emptyList();
    }

    public final void z3(ISQLiteStatement iSQLiteStatement, Message message) {
        if (iSQLiteStatement != null && message != null) {
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_MSG_ID.ordinal() + 1, getCommonUtil().getSafeString(message.getUuid()));
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_SERVER_ID.ordinal() + 1, message.getMsgId());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_CONVERSATION_ID.ordinal() + 1, getCommonUtil().getSafeString(message.getConversationId()));
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.ordinal() + 1, message.getConversationShortId());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_CONVERSATION_TYPE.ordinal() + 1, message.getConversationType());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_MSG_TYPE.ordinal() + 1, message.getMsgType());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_INNER_INDEX.ordinal() + 1, message.getIndex());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_ORDER_INDEX.ordinal() + 1, message.getOrderIndex());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_STATUS.ordinal() + 1, message.getMsgStatus());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_NET_STATUS.ordinal() + 1, message.getSvrStatus());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_VERSION.ordinal() + 1, message.getVersion());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_DELETED.ordinal() + 1, message.getDeleted());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_CREATE_TIME.ordinal() + 1, message.getCreatedAt());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_SENDER.ordinal() + 1, message.getSender());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_CONTENT.ordinal() + 1, getCommonUtil().getSafeString(message.getContent()));
            if (message.getContentByte() != null) {
                iSQLiteStatement.bindBlob(DBMsgColumn.COLUMN_CONTENT_BYTE.ordinal() + 1, message.getContentByte());
            }
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(message.getExtStr()));
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_LOCAL_INFO.ordinal() + 1, getCommonUtil().getSafeString(message.getLocalExtStr()));
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_READ_STATUS.ordinal() + 1, message.getReadStatus());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_SEC_SENDER.ordinal() + 1, message.getSecSender());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_PROPERTY_LIST.ordinal() + 1, "");
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.ordinal() + 1, message.getIndexInConversationV2());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_TABLE_FLAG.ordinal() + 1, message.getTableFlag());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.ordinal() + 1, message.isNeedBuildFtsIndex());
            iSQLiteStatement.bindString(1 + DBMsgColumn.COLUMN_LABEL_LIST_STR.ordinal(), message.getLabelListStr());
        }
    }

    public enum TableFlagEnum {
        FLAG_ATTACHMENT(1),
        FLAG_MSG_PROPERTY(2);

        public long value;

        TableFlagEnum(long j) {
            this.value = j;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message LLIIIILZ(Conversation conversation, Message message, boolean z) {
        return N3(conversation, message, !z);
    }

    public final void D3(ICursor iCursor, List<Message> list, boolean z) {
        E3(iCursor, list, z, true, true, true);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> initMessageList(String str, int i, int[] iArr) {
        return initMessageList(str, i, iArr, -1L);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryNewerMessageList(String str, long j, long j2) {
        return queryNewerMessageList(str, j, j2, 0, null, false);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryTargetMessageList(String str, long j, int i) {
        return queryTargetMessageList(str, j, new Range(Long.MIN_VALUE, Long.MAX_VALUE), i);
    }

    public final Message N3(Conversation conversation, final Message message, boolean z) {
        if (conversation == null) {
            return null;
        }
        final String conversationId = conversation.getConversationId();
        String lastHintMessageUuid = conversation.getLastHintMessageUuid();
        if (!TextUtils.isEmpty(lastHintMessageUuid)) {
            if ((message != null && TextUtils.equals(lastHintMessageUuid, message.getUuid())) || (message = O3(lastHintMessageUuid, conversationId, z)) != null || (message = M3(conversationId, z)) == null) {
                return message;
            }
            IMSdkContext iMSdkContext = this.imSdkContext;
            DbType dbType = DbType.CONV;
            if (iMSdkContext.LIZIZ(dbType)) {
                executeDB(new DbTaskParams("updateConversationLastHintMsgUuid", dbType, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14tI
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        IMMsgDao iMMsgDao = this.a;
                        iMMsgDao.l3().updateConversationLastHintMsgUuid(conversationId, message.getUuid());
                        return null;
                    }
                }));
                return message;
            }
            l3().updateConversationLastHintMsgUuid(conversationId, message.getUuid());
            return message;
        }
        if (message == null || !getAspectWrapper().w2(message, "IMMsgDao.getLastHintMessageOptInner")) {
            return null;
        }
        return message;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean addOrderIndex(String str, long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update msg set ");
        DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_VERSION;
        sb.append(dBMsgColumn.key);
        sb.append("=");
        sb.append(dBMsgColumn.key);
        sb.append("+");
        sb.append(j2);
        sb.append(" where ");
        sb.append(dBMsgColumn.key);
        sb.append("<");
        sb.append(j);
        boolean zExecSQL = getIMDBProxy().execSQL(StringBuilderCache.release(sb));
        getReportManager().reportDBCost("IMMsgDao.addOrderIndex(String,Long,Long)", jCurrentTimeMillis);
        return zExecSQL;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean markLocalMsgRead(String str, long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UPDATE msg SET ");
        sb.append(DBMsgColumn.COLUMN_READ_STATUS.key);
        sb.append("=? WHERE ");
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=? AND ");
        DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
        sb.append(dBMsgColumn.key);
        sb.append(">=? AND ");
        sb.append(dBMsgColumn.key);
        sb.append("<=?");
        boolean zExecSQL = getIMDBProxy().execSQL(StringBuilderCache.release(sb), new String[]{String.valueOf(1), str, String.valueOf(j), String.valueOf(j2)});
        getReportManager().reportDBCost("IMMsgDao.markLocalMsgRead(String,Long,Long)", jCurrentTimeMillis);
        return zExecSQL;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean LJJJI(int i, long j, String str) {
        boolean zDelete = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=? AND ");
        sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
        sb.append("<=? LIMIT ?");
        String strRelease = StringBuilderCache.release(sb);
        String[] strArr = {str, String.valueOf(j), String.valueOf(i)};
        ISQLiteDatabase iSQLiteDatabaseStartTransaction = null;
        try {
            iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMMsgDao.forceDeleteMsgByMinOrderIndex");
            zDelete = getIMDBProxy().delete("msg", strRelease, strArr);
        } finally {
            try {
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgDao.forceDeleteMsgByMinOrderIndex", zDelete);
                getReportManager().reportDBCost("IMMsgDao.forceDeleteMsgByMinOrderIndex(String,Long,Int)", jCurrentTimeMillis);
                return zDelete;
            } catch (Throwable th) {
            }
        }
        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgDao.forceDeleteMsgByMinOrderIndex", zDelete);
        getReportManager().reportDBCost("IMMsgDao.forceDeleteMsgByMinOrderIndex(String,Long,Int)", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List LLJJJJLIIL(int i, long j, String str) {
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            if (TextUtils.isEmpty(str)) {
                str2 = "SELECT rowid, * FROM msg WHERE rowId > " + j;
            } else {
                str2 = ("SELECT rowid, * FROM msg WHERE " + DBMsgColumn.COLUMN_CONVERSATION_ID.key + "='" + str + "'") + " AND " + DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.key + "=1";
            }
            String str3 = str2 + " AND " + DBMsgColumn.COLUMN_MSG_TYPE.key + " IN (" + getCommonUtil().LLLLIIL(getBridge().getSearchBridge().LIZLLL(), Constants.ACCEPT_TIME_SEPARATOR_SP) + ") ORDER BY rowid ASC LIMIT " + i;
            logd("getMsgListNeedFtsIndex :" + str3);
            iCursorRawQuery = getIMDBProxy().rawQuery(str3, null);
            if (iCursorRawQuery != null) {
                D3(iCursorRawQuery, arrayList, false);
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.getMsgListNeedFtsIndex(Long,Int)", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.getMsgListNeedFtsIndex(Long,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    public final Message O3(String str, String str2, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_DELETED.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
            sb.append("=?");
            iCursorRawQuery = getIMDBProxy().rawQuery(x3(str2, StringBuilderCache.release(sb)), new String[]{str, str2, String.valueOf(0), String.valueOf(0)});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageC3 = C3(iCursorRawQuery, true, z);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageC3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "getLastShowMsgByUuidInner", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getLastShowMsgByUuidInner", e);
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

    public final String S3(long j, long j2, String str) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (j > 0) {
            sb.append("update msg set ");
            for (DBMsgColumn dBMsgColumn : DBMsgColumn.values()) {
                if (!"msg_uuid".equals(dBMsgColumn.key) && (!"msg_server_id".equals(dBMsgColumn.key) || j2 > 0)) {
                    sb.append(dBMsgColumn.key);
                    sb.append("=?,");
                }
            }
            String string = sb.toString();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(string.substring(0, string.length() - 1));
            sb3.append(" where msg_uuid='");
            sb3.append(getCommonUtil().getSafeString(str));
            sb3.append("'");
            return StringBuilderCache.release(sb3);
        }
        sb.append("insert into msg(");
        for (DBMsgColumn dBMsgColumn2 : DBMsgColumn.values()) {
            sb.append(dBMsgColumn2.key);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append("?,");
        }
        String string2 = sb.toString();
        String string3 = sb2.toString();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(string2.substring(0, string2.length() - 1));
        sb4.append(") values (");
        sb4.append(string3.substring(0, string3.length() - 1));
        sb4.append(");");
        return StringBuilderCache.release(sb4);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int computeMsgCount(String str, long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = -1;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select count(*) from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append("<=? AND ");
                sb.append(dBMsgColumn.key);
                sb.append(">=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(j2), String.valueOf(j)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    i = iCursorRawQuery.getInt(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "com8mscou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("computeMsgCount", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.computeMsgCount(String,Long,Long)", jCurrentTimeMillis);
            return i;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Pair<Integer, Range> getMsgListByTime(Long l, long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Range range = new Range(Long.MAX_VALUE, Long.MIN_VALUE);
        ICursor iCursorRawQuery = null;
        int count = 0;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery("select index_in_conversation_v2 from msg where created_time>? and created_time<? and conversation_short_id=?", new String[]{String.valueOf(j), String.valueOf(j2), String.valueOf(l)});
                if (iCursorRawQuery != null) {
                    count = iCursorRawQuery.getCount();
                    int columnIndex = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
                    while (iCursorRawQuery.moveToNext()) {
                        long j3 = iCursorRawQuery.getLong(columnIndex);
                        if (j3 > -1) {
                            range.start = Math.min(j3, range.start);
                            range.end = Math.max(j3, range.end);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmslibti", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMsgListByTime", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            loge("getMsgListByTime 0");
            getReportManager().reportDBCost("IMMsgDao.getMsgListByTime(Long,Long,Long)", jCurrentTimeMillis);
            return new Pair<>(Integer.valueOf(count), range);
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int getRecentMessageCountInConversations(List<String> list, long j, int i) {
        int i2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (CollectionUtils.LIZ(list)) {
            return 0;
        }
        ICursor iCursorRawQuery = null;
        String str = "select count(rowid) from msg where ";
        try {
            if (j > 0) {
                str = "select count(rowid) from msg where " + DBMsgColumn.COLUMN_CREATE_TIME.key + ">=" + j;
            }
            String str2 = str + " and " + DBMsgColumn.COLUMN_CONVERSATION_ID.key + " in (" + getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list) + ")";
            if (i > 0) {
                str2 = str2 + " limit " + i;
            }
            iCursorRawQuery = getIMDBProxy().rawQuery(str2, null);
            if (iCursorRawQuery != null) {
                iCursorRawQuery.moveToFirst();
                i2 = iCursorRawQuery.getInt(0);
            } else {
                i2 = 0;
            }
            getReportManager().reportDBCost("IMMsgDao.getRecentMessageCountInConversations(List,Long,Int)", jCurrentTimeMillis);
            return i2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "grec5mecouincon16", "java/lang/Exception", ProfileManager.VERSION);
            loge("getRecentMessageCountInConversations", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return 0;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    public final void A3(ISQLiteStatement iSQLiteStatement, Message message, long j) {
        int i;
        if (iSQLiteStatement != null && message != null) {
            if (j > 0) {
                i = 0;
                iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_SERVER_ID.ordinal(), j);
            } else {
                i = -1;
            }
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_CONVERSATION_ID.ordinal() + i, getCommonUtil().getSafeString(message.getConversationId()));
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.ordinal() + i, message.getConversationShortId());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_CONVERSATION_TYPE.ordinal() + i, message.getConversationType());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_MSG_TYPE.ordinal() + i, message.getMsgType());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_INNER_INDEX.ordinal() + i, message.getIndex());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_ORDER_INDEX.ordinal() + i, message.getOrderIndex());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_STATUS.ordinal() + i, message.getMsgStatus());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_NET_STATUS.ordinal() + i, message.getSvrStatus());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_VERSION.ordinal() + i, message.getVersion());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_DELETED.ordinal() + i, message.getDeleted());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_CREATE_TIME.ordinal() + i, message.getCreatedAt());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_SENDER.ordinal() + i, message.getSender());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_CONTENT.ordinal() + i, getCommonUtil().getSafeString(message.getContent()));
            if (message.getContentByte() != null) {
                iSQLiteStatement.bindBlob(DBMsgColumn.COLUMN_CONTENT_BYTE.ordinal() + i, message.getContentByte());
            }
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_EXT.ordinal() + i, getCommonUtil().getSafeString(message.getExtStr()));
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_LOCAL_INFO.ordinal() + i, getCommonUtil().getSafeString(message.getLocalExtStr()));
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_READ_STATUS.ordinal() + i, message.getReadStatus());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_SEC_SENDER.ordinal() + i, message.getSecSender());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_PROPERTY_LIST.ordinal() + i, "");
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.ordinal() + i, message.getIndexInConversationV2());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_TABLE_FLAG.ordinal() + i, message.getTableFlag());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.ordinal() + i, message.isNeedBuildFtsIndex());
            iSQLiteStatement.bindString(i + DBMsgColumn.COLUMN_LABEL_LIST_STR.ordinal(), message.getLabelListStr());
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long computeUnreadMsgCount(String str, long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select count(*) from ");
                sb.append("msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                sb.append(">? AND ");
                sb.append(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
                sb.append("<? AND ");
                sb.append(DBMsgColumn.COLUMN_SENDER.key);
                sb.append("!=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_READ_STATUS.key);
                sb.append("=?");
                String strRelease = StringBuilderCache.release(sb);
                IMDBProxy iMDBProxy = getIMDBProxy();
                String[] strArr = new String[7];
                int i = 0;
                strArr[0] = str;
                strArr[1] = String.valueOf(0);
                strArr[2] = String.valueOf(j);
                if (j2 <= 0) {
                    j2 = Long.MAX_VALUE;
                }
                strArr[3] = String.valueOf(j2);
                strArr[4] = String.valueOf(getUid());
                strArr[5] = String.valueOf(0);
                strArr[6] = String.valueOf(0);
                iCursorRawQuery = iMDBProxy.rawQuery(strRelease, strArr);
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    i = iCursorRawQuery.getInt(0);
                }
                getReportManager().reportDBCost("IMMsgDao.computeUnreadMsgCount(String,Long,Long)", jCurrentTimeMillis);
                return i;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "com8unrmscou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("computeUnreadMsgCount2 error");
                IMMonitor.LIZLLL(this.imSdkContext, e);
                getIMDBHelper().close(iCursorRawQuery);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("computeUnreadMsgCount2:0, cid:");
                sb2.append(str);
                logDbFlow(StringBuilderCache.release(sb2));
                return 0L;
            }
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMsgIndexByOffset(String str, long j, int i) {
        String strRelease;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = 0;
        if (TextUtils.isEmpty(str) || j <= 0) {
            return 0L;
        }
        if (i == 0) {
            return j;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" from ");
                sb.append("msg");
                sb.append(" where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? and ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? and ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strX3);
                sb2.append(" AND ");
                String strRelease2 = StringBuilderCache.release(sb2);
                if (i > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(dBMsgColumn.key);
                    sb3.append("<? order by ");
                    sb3.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb3.append(" asc, ");
                    sb3.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb3.append(" asc limit ");
                    sb3.append(i);
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(dBMsgColumn.key);
                    sb4.append(">? order by ");
                    sb4.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb4.append(" desc, ");
                    sb4.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb4.append(" desc limit ");
                    sb4.append(-i);
                    strRelease = StringBuilderCache.release(sb4);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease2);
                sb5.append(strRelease);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb5), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j2 = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gmsindboff1", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMsgIndexByOffset", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("cid:");
            sb6.append(str);
            sb6.append(", startIndex:");
            sb6.append(j);
            sb6.append(", offset:");
            sb6.append(i);
            logDbFlow(StringBuilderCache.release(sb6));
            getReportManager().reportDBCost("IMMsgDao.getMsgIndexByOffset(String,Long,Int)", jCurrentTimeMillis);
            return j2;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getOrderIndexByIndexV2(String str, Range range, boolean z) {
        String strRelease;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convId: ");
        sb.append(str);
        sb.append(", range: ");
        sb.append(range.toString());
        logDbFlow(StringBuilderCache.release(sb));
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SELECT ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb2.append(dBMsgColumn.key);
                sb2.append(" FROM ");
                sb2.append("msg");
                sb2.append(" WHERE ");
                sb2.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb2.append("=? AND ");
                DBMsgColumn dBMsgColumn2 = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
                sb2.append(dBMsgColumn2.key);
                sb2.append(">=? AND ");
                sb2.append(dBMsgColumn2.key);
                sb2.append("<=?");
                String strRelease2 = StringBuilderCache.release(sb2);
                if (z) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append(" ORDER BY ");
                    sb3.append(dBMsgColumn.key);
                    sb3.append(" DESC, ");
                    sb3.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb3.append(" DESC LIMIT 1");
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease2);
                    sb4.append(" ORDER BY ");
                    sb4.append(dBMsgColumn.key);
                    sb4.append(" ASC, ");
                    sb4.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb4.append(" ASC LIMIT 1");
                    strRelease = StringBuilderCache.release(sb4);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{str, String.valueOf(range.start), String.valueOf(range.end)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gordindbindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("getOrderIndexByIndexV2", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgDao.getOrderIndexByIndexV2(String,Range,Boolean)", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ec A[Catch: Exception -> 0x0140, all -> 0x019d, TryCatch #0 {Exception -> 0x0140, blocks: (B:35:0x00e6, B:37:0x00ec, B:38:0x00f7, B:40:0x0100, B:41:0x0107, B:43:0x010d, B:47:0x011d, B:49:0x0123, B:50:0x012f), top: B:73:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0100 A[Catch: Exception -> 0x0140, all -> 0x019d, TryCatch #0 {Exception -> 0x0140, blocks: (B:35:0x00e6, B:37:0x00ec, B:38:0x00f7, B:40:0x0100, B:41:0x0107, B:43:0x010d, B:47:0x011d, B:49:0x0123, B:50:0x012f), top: B:73:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010d A[Catch: Exception -> 0x0140, all -> 0x019d, TryCatch #0 {Exception -> 0x0140, blocks: (B:35:0x00e6, B:37:0x00ec, B:38:0x00f7, B:40:0x0100, B:41:0x0107, B:43:0x010d, B:47:0x011d, B:49:0x0123, B:50:0x012f), top: B:73:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011a  */
    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.im.core.internal.db.base.AbsDBProxy, com.bytedance.im.core.internal.db.base.IMDBProxy] */
    /* JADX WARN: Type inference failed for: r0v27, types: [com.bytedance.im.core.internal.db.base.AbsDBProxy, com.bytedance.im.core.internal.db.base.IMDBProxy] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.bytedance.im.core.internal.db.IMMsgDao$TableFlagEnum] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r9v4, types: [com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase] */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateMessage(com.bytedance.im.core.model.Message r25, boolean r26, boolean r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.IMMsgDao.updateMessage(com.bytedance.im.core.model.Message, boolean, boolean):boolean");
    }

    public final Message C3(ICursor iCursor, boolean z, boolean z2) {
        boolean zIsMsgTableFlagUpdated = getSPUtils().isMsgTableFlagUpdated();
        final Message message = new Message(getModuleDepend());
        message.setRowId(iCursor.getLong(iCursor.getColumnIndex("rowid")));
        message.setUuid(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_MSG_ID.key)));
        message.setMsgId(Math.max(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_SERVER_ID.key)), 0L));
        message.setConversationId(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_ID.key)));
        message.setConversationShortId(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.key)));
        message.setConversationType(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_TYPE.key)));
        message.setMsgType(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_MSG_TYPE.key)));
        message.setIndex(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_INNER_INDEX.key)));
        message.setOrderIndex(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_ORDER_INDEX.key)));
        message.setMsgStatus(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_STATUS.key)));
        message.setSvrStatus(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_NET_STATUS.key)));
        message.setVersion(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_VERSION.key)));
        message.setDeleted(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_DELETED.key)));
        message.setCreatedAt(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CREATE_TIME.key)));
        message.setSender(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_SENDER.key)));
        message.setContent(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONTENT.key)));
        message.setContentByte(iCursor.getBlob(iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONTENT_BYTE.key)));
        message.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_EXT.key)));
        message.setLocalExtStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_LOCAL_INFO.key)));
        message.setReadStatus(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_READ_STATUS.key)));
        message.setSecSender(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_SEC_SENDER.key)));
        message.setIndexInConversationV2(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key)));
        message.setNeedBuildFtsIndex(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.key)));
        message.setLabelListStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_LABEL_LIST_STR.key)));
        message.setThreadId(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_THREAD_ID.key)));
        if (zIsMsgTableFlagUpdated) {
            long j = iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_TABLE_FLAG.key));
            if (getCommonUtil().hasProperty(j, TableFlagEnum.FLAG_ATTACHMENT.value)) {
                message.setAttachments(j3().getAttachments(message.getUuid()));
            }
            if (getCommonUtil().hasProperty(j, TableFlagEnum.FLAG_MSG_PROPERTY.value)) {
                u3().injectMessageProperties(message);
            }
        } else {
            message.setAttachments(j3().getAttachments(message.getUuid()));
            u3().injectMessageProperties(message);
        }
        if (message.getRefMsgId() > 0 && z2) {
            message.setRefMsg((ReferenceInfo) queryKvDBSync("buildChatMessage", DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: X.14sM
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMMsgDao iMMsgDao = this.a;
                    Message message2 = message;
                    IIMMsgKvDao iIMMsgKvDaoT3 = iMMsgDao.t3();
                    String uuid = message2.getUuid();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ref_");
                    sb.append(message2.getRefMsgId());
                    return GsonProtectorUtils.fromJson(GsonUtil.getGson(), iIMMsgKvDaoT3.get(uuid, StringBuilderCache.release(sb)), ReferenceInfo.class);
                }
            }));
        }
        if (z) {
            getIMClient().getBridge().attachMessageContent(message, true);
        }
        return message;
    }

    public enum DBMsgColumn implements MarkDb {
        COLUMN_MSG_ID("msg_uuid", "TEXT PRIMARY KEY"),
        COLUMN_SERVER_ID("msg_server_id", "BIGINT"),
        COLUMN_CONVERSATION_ID("conversation_id", "TEXT NOT NULL"),
        COLUMN_CONVERSATION_SHORT_ID("conversation_short_id", "BIGINT"),
        COLUMN_CONVERSATION_TYPE("conversation_type", "INTEGER"),
        COLUMN_MSG_TYPE("type", "INTEGER"),
        COLUMN_INNER_INDEX("index_in_conversation", "BIGINT"),
        COLUMN_ORDER_INDEX("order_index", "BIGINT"),
        COLUMN_STATUS("status", "INTEGER"),
        COLUMN_NET_STATUS("net_status", "INTEGER"),
        COLUMN_VERSION("version", "INTEGER"),
        COLUMN_DELETED("deleted", "INTEGER"),
        COLUMN_CREATE_TIME("created_time", "INTEGER"),
        COLUMN_SENDER("sender", "BIGINT"),
        COLUMN_CONTENT(MiPushMessage.KEY_CONTENT, "TEXT"),
        COLUMN_EXT("ext", "TEXT"),
        COLUMN_LOCAL_INFO("local_info", "TEXT"),
        COLUMN_READ_STATUS("read_status", "INTEGER"),
        COLUMN_SEC_SENDER("sec_sender", "TEXT"),
        COLUMN_PROPERTY_LIST("property_list", "TEXT"),
        COLUMN_INDEX_IN_CONVERSATION_V2("index_in_conversation_v2", "BIGINT default -1"),
        COLUMN_TABLE_FLAG("table_flag", "BIGINT default 0"),
        COLUMN_NEED_BUILD_FTS_INDEX("need_build_fts_index", "INTEGER default 1"),
        COLUMN_LABEL_LIST_STR("label_str_list", "TEXT"),
        COLUMN_CONTENT_BYTE("content_byte", "BLOB"),
        COLUMN_THREAD_ID("thread_id", "TEXT"),
        COLUMN_SUB_MSG_TYPE("sub_type", "INTEGER DEFAULT -1");

        public final String key;
        public final String type;

        DBMsgColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryOlderMessageList(String str, long j, long j2, int i) {
        return queryOlderMessageList(str, j, j2, i, null);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryNewerMessageList(String str, long j, long j2, int i) {
        return queryNewerMessageList(str, j, j2, i, null, true);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<String> LJI(String str, long j, long j2, int[] iArr) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb.append(" FROM ");
            sb.append("msg");
            sb.append(" WHERE ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=?");
            sb.append(" AND ");
            sb.append(DBMsgColumn.COLUMN_DELETED.key);
            sb.append("=?");
            sb.append(" AND ");
            sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
            sb.append("=?");
            sb.append(" AND ");
            DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
            sb.append(dBMsgColumn.key);
            sb.append("<?");
            sb.append(" AND ");
            sb.append(dBMsgColumn.key);
            sb.append(">=?");
            sb.append(x3(str, ""));
            if (iArr != null && iArr.length > 0) {
                sb.append(" AND ");
                sb.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                sb.append(" IN (");
                for (int i = 0; i < iArr.length; i++) {
                    sb.append(iArr[i]);
                    if (i < iArr.length - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                sb.append(")");
            }
            iCursorRawQuery = getIMDBProxy().rawQuery(sb.toString(), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j), String.valueOf(j2)});
            if (iCursorRawQuery != null) {
                int columnIndex = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_MSG_ID.key);
                while (iCursorRawQuery.moveToNext()) {
                    arrayList.add(iCursorRawQuery.getString(columnIndex));
                }
            }
        } finally {
            try {
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgDao.queryOlderMsgUuidList(String,Long,Long,int[])", jCurrentTimeMillis);
                return arrayList;
            } catch (Throwable th) {
            }
        }
        getIMDBHelper().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgDao.queryOlderMsgUuidList(String,Long,Long,int[])", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List LJJIIZI(long j, int i, String str, int[] iArr) {
        int i2 = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        logi("queryOlderMessageList");
        if (i2 <= 0) {
            i2 = 20;
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(">?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                if (iArr != null && iArr.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("(");
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        sb2.append(iArr[i3]);
                        if (i3 < iArr.length - 1) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb2.append(")");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strX3);
                    sb3.append(" AND ");
                    sb3.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb3.append(" IN ");
                    sb3.append(sb2.toString());
                    strX3 = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strX3);
                sb4.append(" order by ");
                sb4.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb4.append(" desc, ");
                sb4.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb4.append(" desc limit ");
                sb4.append(i2);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb4), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j)});
                if (iCursorRawQuery != null) {
                    if (getIMClient().getOptions().queryOnlyOnceWhenBuildMsgList) {
                        D3(iCursorRawQuery, arrayList, true);
                    } else {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(C3(iCursorRawQuery, true, true));
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "qold1melis8", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("queryOlderMessageList", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("cid:");
            sb5.append(str);
            sb5.append(", minCreateTime:");
            sb5.append(j);
            sb5.append(", limit:");
            sb5.append(i2);
            sb5.append(", count:");
            sb5.append(arrayList.size());
            logDbFlow(StringBuilderCache.release(sb5));
            getReportManager().reportDBCost("IMMsgDao.queryOlderMessageList2(String,Long,Int,int[])", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryByOrderRange(String str, Range range, int i, int[] iArr) throws Throwable {
        ICursor iCursorRawQuery;
        String strRelease;
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start, cid:");
        sb.append(str);
        sb.append(", range:");
        sb.append(range);
        sb.append(", direction:");
        sb.append(i);
        logi(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            loge("queryByOrderRange, invalid cid");
            return Collections.emptyList();
        }
        if (!range.isValid()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("queryByOrderRange, invalid range:");
            sb2.append(range);
            loge(StringBuilderCache.release(sb2));
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("select rowid,* from msg where ");
            sb3.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb3.append("=? AND ");
            sb3.append(DBMsgColumn.COLUMN_DELETED.key);
            sb3.append("=? AND ");
            sb3.append(DBMsgColumn.COLUMN_NET_STATUS.key);
            sb3.append("=? AND ");
            DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
            sb3.append(dBMsgColumn.key);
            sb3.append(">=? AND ");
            sb3.append(dBMsgColumn.key);
            sb3.append("<=?");
            String strX3 = x3(str, StringBuilderCache.release(sb3));
            if (iArr != null && iArr.length > 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("(");
                for (int i2 = 0; i2 < iArr.length; i2++) {
                    sb4.append(iArr[i2]);
                    if (i2 < iArr.length - 1) {
                        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                sb4.append(")");
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strX3);
                sb5.append(" AND ");
                sb5.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                sb5.append(" IN ");
                sb5.append(sb4.toString());
                strX3 = StringBuilderCache.release(sb5);
            }
            if (i == 2) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strX3);
                sb6.append(" order by ");
                sb6.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb6.append(" asc, ");
                sb6.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb6.append(" asc");
                strRelease = StringBuilderCache.release(sb6);
            } else {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(strX3);
                sb7.append(" order by ");
                sb7.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb7.append(" desc, ");
                sb7.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb7.append(" desc");
                strRelease = StringBuilderCache.release(sb7);
            }
            iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(range.start), String.valueOf(range.end)});
            while (iCursorRawQuery.moveToNext()) {
                try {
                    try {
                        arrayList.add(C3(iCursorRawQuery, true, true));
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "qbordran", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        loge("queryByOrderRange", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("cid:");
                        sb8.append(str);
                        sb8.append(", range:");
                        sb8.append(range);
                        sb8.append(", direction:");
                        sb8.append(i);
                        sb8.append(", count:");
                        sb8.append(arrayList.size());
                        logDbFlow(StringBuilderCache.release(sb8));
                        getReportManager().reportDBCost("IMMsgDao.queryByOrderRange(String,Range,Int,int[])", jCurrentTimeMillis);
                        return arrayList;
                    }
                } catch (Throwable th) {
                    th = th;
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = null;
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
        getIMDBHelper().close(iCursorRawQuery);
        StringBuilder sb82 = StringBuilderCache.get();
        sb82.append("cid:");
        sb82.append(str);
        sb82.append(", range:");
        sb82.append(range);
        sb82.append(", direction:");
        sb82.append(i);
        sb82.append(", count:");
        sb82.append(arrayList.size());
        logDbFlow(StringBuilderCache.release(sb82));
        getReportManager().reportDBCost("IMMsgDao.queryByOrderRange(String,Range,Int,int[])", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryTargetMessageList(String str, long j, Range range, int i) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            int i2 = i / 2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_DELETED.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
            sb.append("=? AND ");
            DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
            sb.append(dBMsgColumn.key);
            sb.append(">=? AND ");
            sb.append(dBMsgColumn.key);
            sb.append("<=?");
            String strX3 = x3(str, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strX3);
            sb2.append(" AND ");
            sb2.append(dBMsgColumn.key);
            sb2.append(">? order by ");
            sb2.append(dBMsgColumn.key);
            sb2.append(" asc, ");
            sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
            sb2.append(" asc limit ");
            sb2.append(i2);
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(range.start), String.valueOf(range.end), String.valueOf(j)});
            if (iCursorRawQuery != null) {
                try {
                    if (getIMClient().getOptions().queryOnlyOnceWhenBuildMsgList) {
                        D3(iCursorRawQuery, arrayList, true);
                    } else {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(C3(iCursorRawQuery, true, true));
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "qtarmeli", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        loge("queryTargetMessageList", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        logDbFlow("cid:" + str + ", startOrderIndex:" + j + ", count:" + arrayList.size());
                        getReportManager().reportDBCost("IMMsgDao.queryTargetMessageList(String,Long,Range,Int)", jCurrentTimeMillis);
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            }
            Collections.reverse(arrayList);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strX3);
            sb3.append(" AND ");
            DBMsgColumn dBMsgColumn2 = DBMsgColumn.COLUMN_ORDER_INDEX;
            sb3.append(dBMsgColumn2.key);
            sb3.append("<=? order by ");
            sb3.append(dBMsgColumn2.key);
            sb3.append(" desc, ");
            sb3.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
            sb3.append(" desc limit ");
            sb3.append(i2);
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb3), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(range.start), String.valueOf(range.end), String.valueOf(j)});
            if (iCursorRawQuery != null) {
                try {
                    if (getIMClient().getOptions().queryOnlyOnceWhenBuildMsgList) {
                        D3(iCursorRawQuery, arrayList, true);
                    } else {
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(C3(iCursorRawQuery, true, true));
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "qtarmeli", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    loge("queryTargetMessageList", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDBHelper().close(iCursorRawQuery);
                    logDbFlow("cid:" + str + ", startOrderIndex:" + j + ", count:" + arrayList.size());
                    getReportManager().reportDBCost("IMMsgDao.queryTargetMessageList(String,Long,Range,Int)", jCurrentTimeMillis);
                    return arrayList;
                } catch (Throwable th3) {
                    th = th3;
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            }
            getIMDBHelper().close(iCursorRawQuery);
        } catch (Exception e3) {
            e = e3;
            iCursorRawQuery = null;
        } catch (Throwable th4) {
            th = th4;
            iCursorRawQuery = null;
        }
        logDbFlow("cid:" + str + ", startOrderIndex:" + j + ", count:" + arrayList.size());
        getReportManager().reportDBCost("IMMsgDao.queryTargetMessageList(String,Long,Range,Int)", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> initMessageList(String str, int i, int[] iArr, long j) throws Throwable {
        ICursor iCursorRawQuery;
        int count;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            logi("conversationId is empty");
            return Collections.emptyList();
        }
        if (i <= 0) {
            i = 20;
        }
        ArrayList arrayList = new ArrayList();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_DELETED.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
            sb.append("=?");
            String strX3 = x3(str, StringBuilderCache.release(sb));
            if (getDebugConfigUtils().isDebug()) {
                long jB3 = getSPUtils().B3(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initMessageList localVisibleMinOrderIndexLimit: ");
                sb2.append(jB3);
                logd(StringBuilderCache.release(sb2));
            }
            if (iArr != null && iArr.length > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("(");
                for (int i2 = 0; i2 < iArr.length; i2++) {
                    sb3.append(iArr[i2]);
                    if (i2 < iArr.length - 1) {
                        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
                sb3.append(")");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strX3);
                sb4.append(" AND ");
                sb4.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                sb4.append(" IN ");
                sb4.append(sb3.toString());
                strX3 = StringBuilderCache.release(sb4);
            }
            if (j > 10000000) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strX3);
                sb5.append("AND ");
                sb5.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                sb5.append(">=");
                sb5.append(j);
                strX3 = StringBuilderCache.release(sb5);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strX3);
            sb6.append(" order by ");
            sb6.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb6.append(" desc, ");
            sb6.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
            sb6.append(" desc limit ");
            sb6.append(i);
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb6), new String[]{str, String.valueOf(0), String.valueOf(0)});
            try {
                try {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("initMessageList before-buildChatMessageList cId=");
                    sb7.append(str);
                    sb7.append(" rowCount=");
                    int count2 = -1;
                    if (iCursorRawQuery == null) {
                        count = -1;
                    } else {
                        count = iCursorRawQuery.getCount();
                    }
                    sb7.append(count);
                    logi(StringBuilderCache.release(sb7));
                    if (iCursorRawQuery != null) {
                        if (getIMClient().getOptions().queryOnlyOnceWhenBuildMsgList) {
                            D3(iCursorRawQuery, arrayList, true);
                        } else {
                            while (iCursorRawQuery.moveToNext()) {
                                arrayList.add(C3(iCursorRawQuery, true, true));
                            }
                        }
                    }
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("initMessageList after-buildChatMessageList cId=");
                    sb8.append(str);
                    sb8.append(" rowCount=");
                    if (iCursorRawQuery != null) {
                        count2 = iCursorRawQuery.getCount();
                    }
                    sb8.append(count2);
                    sb8.append(" resultLen=");
                    sb8.append(arrayList.size());
                    logi(StringBuilderCache.release(sb8));
                    linkedHashMap.put("duration_build_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
                    linkedHashMap.put("duration_db_cost", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                    linkedHashMap.put("conversation_id", str);
                    getReportManager().k3(jCurrentTimeMillis, "IMMsgDao.initMessageList(String,Int,int[],Long)", linkedHashMap);
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "inmeli", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    loge("initMessageList", e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDBHelper().close(iCursorRawQuery);
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("cid:");
                    sb9.append(str);
                    sb9.append(", limit:");
                    sb9.append(i);
                    sb9.append(", count:");
                    sb9.append(arrayList.size());
                    logDbFlow(StringBuilderCache.release(sb9));
                    return arrayList;
                }
            } catch (Throwable th) {
                th = th;
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            iCursorRawQuery = null;
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
        getIMDBHelper().close(iCursorRawQuery);
        StringBuilder sb92 = StringBuilderCache.get();
        sb92.append("cid:");
        sb92.append(str);
        sb92.append(", limit:");
        sb92.append(i);
        sb92.append(", count:");
        sb92.append(arrayList.size());
        logDbFlow(StringBuilderCache.release(sb92));
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryOlderMessageList(String str, long j, long j2, int i, int[] iArr) throws Throwable {
        boolean z;
        ICursor iCursorRawQuery;
        int i2 = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMSdkContext context = this.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        ABSettingsManager.LIZ.getClass();
        if (ABSettingsManager.LIZIZ(context, "im_cell_refresh_time_opt", 0, false) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && j2 >= j) {
            return Collections.emptyList();
        }
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        logi("queryOlderMessageList");
        if (i2 <= 0) {
            i2 = 20;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=? AND ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append("<? AND ");
                sb.append(dBMsgColumn.key);
                sb.append(">=?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                if (iArr != null && iArr.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("(");
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        sb2.append(iArr[i3]);
                        if (i3 < iArr.length - 1) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb2.append(")");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strX3);
                    sb3.append(" AND ");
                    sb3.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb3.append(" IN ");
                    sb3.append(sb2.toString());
                    strX3 = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strX3);
                sb4.append(" order by ");
                sb4.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb4.append(" desc, ");
                sb4.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb4.append(" desc limit ");
                sb4.append(i2);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb4), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j), String.valueOf(j2)});
                if (iCursorRawQuery != null) {
                    try {
                        if (getIMClient().getOptions().queryOnlyOnceWhenBuildMsgList) {
                            D3(iCursorRawQuery, arrayList, true);
                        } else {
                            while (iCursorRawQuery.moveToNext()) {
                                arrayList.add(C3(iCursorRawQuery, true, true));
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "qold1meli", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        loge("queryOlderMessageList", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("cid:");
                        sb5.append(str);
                        sb5.append(", orderIndex:");
                        sb5.append(j);
                        sb5.append(", minOrderIndex:");
                        sb5.append(j2);
                        sb5.append(", limit:");
                        sb5.append(i2);
                        sb5.append(", count:");
                        sb5.append(arrayList.size());
                        logDbFlow(StringBuilderCache.release(sb5));
                        getReportManager().reportDBCost("IMMsgDao.queryOlderMessageList(String,Long,Long,Int,int[])", jCurrentTimeMillis);
                        return arrayList;
                    }
                }
                getIMDBHelper().close(iCursorRawQuery);
            } catch (Throwable th) {
                th = th;
                getIMDBHelper().close((ICursor) null);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
        StringBuilder sb52 = StringBuilderCache.get();
        sb52.append("cid:");
        sb52.append(str);
        sb52.append(", orderIndex:");
        sb52.append(j);
        sb52.append(", minOrderIndex:");
        sb52.append(j2);
        sb52.append(", limit:");
        sb52.append(i2);
        sb52.append(", count:");
        sb52.append(arrayList.size());
        logDbFlow(StringBuilderCache.release(sb52));
        getReportManager().reportDBCost("IMMsgDao.queryOlderMessageList(String,Long,Long,Int,int[])", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryOlderMessageListForClean(String str, long j, long j2, int i, int[] iArr) throws Throwable {
        int i2 = i;
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        logi("queryOlderMessageListForClean");
        if (i2 <= 0) {
            i2 = 20;
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append("<? AND ");
                sb.append(dBMsgColumn.key);
                sb.append(">?");
                String strRelease = StringBuilderCache.release(sb);
                if (iArr != null && iArr.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("(");
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        sb2.append(iArr[i3]);
                        if (i3 < iArr.length - 1) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb2.append(")");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" AND ");
                    sb3.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb3.append(" IN ");
                    sb3.append((Object) sb2);
                    strRelease = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(" order by ");
                sb4.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb4.append(" desc, ");
                sb4.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb4.append(" desc limit ");
                sb4.append(i2);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb4), new String[]{str, String.valueOf(j), String.valueOf(j2)});
                if (iCursorRawQuery != null) {
                    try {
                        E3(iCursorRawQuery, arrayList, true, false, false, false);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "queryOlderMessageListForClean", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        loge("queryOlderMessageListForClean", e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("cid:");
                        sb5.append(str);
                        sb5.append(", orderIndex:");
                        sb5.append(j);
                        sb5.append(", minOrderIndex:");
                        sb5.append(j2);
                        sb5.append(", limit:");
                        sb5.append(i2);
                        sb5.append(", count:");
                        sb5.append(arrayList.size());
                        logDbFlow(StringBuilderCache.release(sb5));
                        getReportManager().reportDBCost("queryOlderMessageListForClean", jCurrentTimeMillis);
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
            }
        } catch (Exception e2) {
            e = e2;
        }
        StringBuilder sb52 = StringBuilderCache.get();
        sb52.append("cid:");
        sb52.append(str);
        sb52.append(", orderIndex:");
        sb52.append(j);
        sb52.append(", minOrderIndex:");
        sb52.append(j2);
        sb52.append(", limit:");
        sb52.append(i2);
        sb52.append(", count:");
        sb52.append(arrayList.size());
        logDbFlow(StringBuilderCache.release(sb52));
        getReportManager().reportDBCost("queryOlderMessageListForClean", jCurrentTimeMillis);
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryNewerMessageList(String str, long j, long j2, int i, int[] iArr, boolean z) {
        int i2 = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        if (i2 <= 0) {
            i2 = 20;
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=? AND ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(">? AND ");
                sb.append(dBMsgColumn.key);
                sb.append("<=?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                int i3 = 0;
                if (iArr != null && iArr.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("(");
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        sb2.append(iArr[i4]);
                        if (i4 < iArr.length - 1) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb2.append(")");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strX3);
                    sb3.append(" AND ");
                    sb3.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb3.append(" IN ");
                    sb3.append(sb2.toString());
                    strX3 = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strX3);
                sb4.append(" order by ");
                sb4.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb4.append(" asc, ");
                sb4.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb4.append(" asc");
                String strRelease = StringBuilderCache.release(sb4);
                if (z) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease);
                    sb5.append(" limit ");
                    sb5.append(i2);
                    strRelease = StringBuilderCache.release(sb5);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j), String.valueOf(j2)});
                if (iCursorRawQuery != null) {
                    if (getIMClient().getOptions().queryOnlyOnceWhenBuildMsgList) {
                        D3(iCursorRawQuery, arrayList, true);
                        Collections.reverse(arrayList);
                    } else {
                        Message[] messageArr = new Message[iCursorRawQuery.getCount()];
                        while (iCursorRawQuery.moveToNext()) {
                            messageArr[(iCursorRawQuery.getCount() - 1) - i3] = C3(iCursorRawQuery, true, true);
                            i3++;
                        }
                        arrayList.addAll(Arrays.asList(messageArr));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "qnew3meli", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("queryNewerMessageList", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("cid:");
            sb6.append(str);
            sb6.append(", startOrderIndex:");
            sb6.append(j);
            sb6.append(", limit:");
            sb6.append(i2);
            sb6.append(", count:");
            sb6.append(arrayList.size());
            logDbFlow(StringBuilderCache.release(sb6));
            getReportManager().reportDBCost("IMMsgDao.queryNewerMessageList(String,Long,Long,Int,int[],Boolean)", jCurrentTimeMillis);
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
    }

    public final void E3(ICursor iCursor, List<Message> list, boolean z, boolean z2, boolean z3, boolean z4) {
        Map map;
        Map<String, Map<String, List<LocalPropertyItem>>> messagePropertiesMap;
        if (iCursor == null) {
            return;
        }
        boolean zIsMsgTableFlagUpdated = getSPUtils().isMsgTableFlagUpdated();
        int columnIndex = iCursor.getColumnIndex("rowid");
        int columnIndex2 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_MSG_ID.key);
        int columnIndex3 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_SERVER_ID.key);
        int columnIndex4 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        int columnIndex5 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_SHORT_ID.key);
        int columnIndex6 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONVERSATION_TYPE.key);
        int columnIndex7 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_MSG_TYPE.key);
        int columnIndex8 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_INNER_INDEX.key);
        int columnIndex9 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_ORDER_INDEX.key);
        int columnIndex10 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_STATUS.key);
        int columnIndex11 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_NET_STATUS.key);
        int columnIndex12 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_VERSION.key);
        int columnIndex13 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_DELETED.key);
        int columnIndex14 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CREATE_TIME.key);
        int columnIndex15 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_SENDER.key);
        int columnIndex16 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONTENT.key);
        int columnIndex17 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_CONTENT_BYTE.key);
        int columnIndex18 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_EXT.key);
        int columnIndex19 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_LOCAL_INFO.key);
        int columnIndex20 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_READ_STATUS.key);
        int columnIndex21 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_SEC_SENDER.key);
        int columnIndex22 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
        int columnIndex23 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_TABLE_FLAG.key);
        int columnIndex24 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_NEED_BUILD_FTS_INDEX.key);
        int columnIndex25 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_LABEL_LIST_STR.key);
        int columnIndex26 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_THREAD_ID.key);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        final HashMap map2 = new HashMap();
        while (iCursor.moveToNext()) {
            Message message = new Message(getModuleDepend());
            message.setRowId(iCursor.getLong(columnIndex));
            message.setUuid(iCursor.getString(columnIndex2));
            message.setMsgId(Math.max(iCursor.getLong(columnIndex3), 0L));
            message.setConversationId(iCursor.getString(columnIndex4));
            message.setConversationShortId(iCursor.getLong(columnIndex5));
            message.setConversationType(iCursor.getInt(columnIndex6));
            message.setMsgType(iCursor.getInt(columnIndex7));
            message.setIndex(iCursor.getLong(columnIndex8));
            message.setOrderIndex(iCursor.getLong(columnIndex9));
            message.setMsgStatus(iCursor.getInt(columnIndex10));
            message.setSvrStatus(iCursor.getInt(columnIndex11));
            message.setVersion(iCursor.getLong(columnIndex12));
            message.setDeleted(iCursor.getInt(columnIndex13));
            message.setCreatedAt(iCursor.getLong(columnIndex14));
            message.setSender(iCursor.getLong(columnIndex15));
            message.setContent(iCursor.getString(columnIndex16));
            message.setContentByte(iCursor.getBlob(columnIndex17));
            message.setExtStr(iCursor.getString(columnIndex18));
            message.setLocalExtStr(iCursor.getString(columnIndex19));
            message.setReadStatus(iCursor.getInt(columnIndex20));
            message.setSecSender(iCursor.getString(columnIndex21));
            message.setIndexInConversationV2(iCursor.getLong(columnIndex22));
            message.setNeedBuildFtsIndex(iCursor.getInt(columnIndex24));
            message.setLabelListStr(iCursor.getString(columnIndex25));
            message.setThreadId(iCursor.getString(columnIndex26));
            if (z) {
                if (zIsMsgTableFlagUpdated) {
                    long j = iCursor.getLong(columnIndex23);
                    if (getCommonUtil().hasProperty(j, TableFlagEnum.FLAG_ATTACHMENT.value)) {
                        arrayList.add(message.getUuid());
                    }
                    if (z3 && getCommonUtil().hasProperty(j, TableFlagEnum.FLAG_MSG_PROPERTY.value)) {
                        arrayList2.add(message.getUuid());
                    }
                } else {
                    arrayList.add(message.getUuid());
                    if (z3) {
                        arrayList2.add(message.getUuid());
                    }
                }
                long refMsgId = message.getRefMsgId();
                if (z4 && refMsgId > 0) {
                    String uuid = message.getUuid();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ref_");
                    sb.append(refMsgId);
                    map2.put(uuid, StringBuilderCache.release(sb));
                }
            }
            if (z2) {
                getIMClient().getBridge().attachMessageContent(message, true);
            }
            ((ArrayList) list).add(message);
        }
        if (!arrayList.isEmpty()) {
            Map<String, List<Attachment>> attachmentsMap = j3().getAttachmentsMap(arrayList);
            if (!attachmentsMap.isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Message message2 = (Message) it.next();
                    List<Attachment> list2 = attachmentsMap.get(message2.getUuid());
                    if (list2 != null) {
                        message2.setAttachments(list2);
                    }
                }
            }
        }
        if (z3 && !arrayList2.isEmpty() && (messagePropertiesMap = u3().getMessagePropertiesMap(arrayList2)) != null && !messagePropertiesMap.isEmpty()) {
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                Message message3 = (Message) it2.next();
                Map<String, List<LocalPropertyItem>> map3 = messagePropertiesMap.get(message3.getUuid());
                if (map3 != null) {
                    message3.setPropertyItemListMap(map3);
                }
            }
        }
        if (z4 && !map2.isEmpty() && (map = (Map) queryKvDBSync("buildChatMsgListRef", DbExePriority.HIGH, null, new ITaskRunnable() { // from class: X.14sN
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                IMMsgDao iMMsgDao = this.a;
                return iMMsgDao.t3().batchGet(map2);
            }
        })) != null) {
            Iterator it3 = ((ArrayList) list).iterator();
            while (it3.hasNext()) {
                Message message4 = (Message) it3.next();
                String str = (String) map.get(message4.getUuid());
                if (!TextUtils.isEmpty(str)) {
                    message4.setRefMsg((ReferenceInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, ReferenceInfo.class));
                }
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getSatisfiedMessage(String str, long j, int[] iArr, int i, boolean z, long j2, long j3, long j4) throws Throwable {
        ICursor iCursorRawQuery;
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && !str.isEmpty()) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? and ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(">=? and ");
                sb.append(dBMsgColumn.key);
                sb.append("<=?");
                String strX3 = x3(str, StringBuilderCache.release(sb));
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strX3);
                    sb2.append(" and ");
                    sb2.append(DBMsgColumn.COLUMN_READ_STATUS.key);
                    sb2.append("=");
                    sb2.append(0);
                    strX3 = StringBuilderCache.release(sb2);
                }
                if (j4 > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strX3);
                    sb3.append(" and ");
                    sb3.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb3.append(">=");
                    sb3.append(System.currentTimeMillis() - j4);
                    strX3 = StringBuilderCache.release(sb3);
                }
                if (j > 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strX3);
                    sb4.append(" and ");
                    sb4.append(DBMsgColumn.COLUMN_SENDER.key);
                    sb4.append("=");
                    sb4.append(j);
                    strX3 = StringBuilderCache.release(sb4);
                }
                if (i != -1 && iArr != null && iArr.length > 0) {
                    StringBuilder sb5 = new StringBuilder();
                    for (int i2 : iArr) {
                        if (i2 > 0) {
                            sb5.append(i2);
                            sb5.append(',');
                        }
                    }
                    int length = sb5.length();
                    if (length > 0) {
                        sb5.deleteCharAt(length - 1);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strX3);
                        sb6.append(" and ");
                        sb6.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                        if (i == 1) {
                            str2 = " in (";
                        } else {
                            str2 = " not in (";
                        }
                        sb6.append(str2);
                        sb6.append(sb5.toString());
                        sb6.append(")");
                        strX3 = StringBuilderCache.release(sb6);
                    }
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strX3, new String[]{str, String.valueOf(j2), String.valueOf(j3)});
                try {
                    ArrayList arrayList = new ArrayList();
                    D3(iCursorRawQuery, arrayList, true);
                    getReportManager().reportDBCost("IMMsgDao.getSatisfiedMessage(String,Long,int[],Int,Boolean,Long,Long,Long)", jCurrentTimeMillis);
                    getIMDBHelper().close(iCursorRawQuery);
                    return arrayList;
                } catch (Exception e) {
                    e = e;
                    try {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm", "gsatme", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getSatisfiedMessage", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBHelper().close(iCursorRawQuery);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                iCursorRawQuery = null;
            } catch (Throwable th3) {
                th = th3;
                iCursorRawQuery = null;
            }
        } else {
            return null;
        }
    }
}
