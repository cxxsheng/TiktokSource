package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import O.O;
import X.C20449114tC;
import X.C20449814tJ;
import android.content.ContentValues;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMMsgDao;
import com.bytedance.im.core.dependency.dao.IIMMsgKvDao;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.label.ConversationLabelCalculator2;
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
import com.bytedance.im.core.report.IReportManager;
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
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* loaded from: classes37.dex */
public final class IMMsgDao extends AbsDaoProvider implements IIMMsgDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final /* synthetic */ Map C1(List list, boolean z) {
        return IIMMsgDao.CC.$default$getMsgListMapForConversationList(this, list, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final /* synthetic */ List LJI(String str, long j, long j2, int[] iArr) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long LJIILLIIL(String str) {
        return 0L;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int LJIL(long j, String str) {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean LJJIZ(Message message, DbUpdateMessageParam dbUpdateMessageParam) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean LJJJI(int i, long j, String str) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean LJJJZ(long j, String str) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final /* synthetic */ Message LLIIIILZ(Conversation conversation, Message message, boolean z) {
        return IIMMsgDao.CC.$default$getLastHintMessageForConversationList(this, conversation, message, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final /* synthetic */ Message LLLZIL(Conversation conversation, boolean z) {
        return IIMMsgDao.CC.$default$getLastShowMsgForConversationList(this, conversation, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final /* synthetic */ List LLZZ(List list, boolean z) {
        return IIMMsgDao.CC.$default$batchGetMsgByUuidForConversationList(this, list, z);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean deleteMsgByTime(String str, long j) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxOrderIndex(String str, long j) {
        return 0L;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxRowid() {
        return 0L;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMinIndexV1(String str) {
        return 0L;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int getMsgCountByRowids(String str, List<Integer> list) {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Map<String, List<Message>> getMsgListMap(List<String> list) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMMsgDao.CC.$default$getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message p1(String str, DbQueryMessageParam dbQueryMessageParam) {
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final /* synthetic */ List queryOlderMessageListForClean(String str, long j, long j2, int i, int[] iArr) {
        return IIMMsgDao.CC.$default$queryOlderMessageListForClean(this, str, j, j2, i, iArr);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final void resetMsgFtsIndex() {
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMessageSendStatus(String str, int i) {
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final void updateMsgFtsIndex(List<String> list) {
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int getAllMsgCount() {
        ICursor iCursorRawQuery = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery("SELECT COUNT(*) FROM msg", null);
                if (iCursorRawQuery == null || !iCursorRawQuery.moveToFirst()) {
                    return 0;
                }
                return iCursorRawQuery.getInt(0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "galmscou", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getAllMsgCount", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                getIMDBHelper().close(iCursorRawQuery);
                loge("IMMsgDao getAllMsgCount 0");
                return 0;
            }
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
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
        sb3.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb3.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
        sb3.append(")");
        return new String[]{StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3)};
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLastMsgByCreateTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_CREATE_TIME;
                iCursorRawQuery = iMDBProxy.rawQuery(O.C("select ", dBMsgColumn.key, " from msg order by ", dBMsgColumn.key, " desc limit 1"), null);
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    long j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                    getReportManager().reportDBCost("getLastMsgByCreateTime", jCurrentTimeMillis);
                    return j;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glasmsbcti", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLastMsgByCreateTime", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            return 0L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean markUnSendFail() {
        logi("markUnSendFail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update msg set ");
        DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_STATUS;
        sb.append(dBMsgColumn.key);
        sb.append("=");
        sb.append(3);
        sb.append(" where ");
        sb.append(DBMsgColumn.COLUMN_SENDER.key);
        sb.append("='");
        sb.append(getUid());
        sb.append("' AND ");
        sb.append(dBMsgColumn.key);
        sb.append("<'");
        sb.append(2);
        sb.append("'");
        return getIMDBProxy().execSQL(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<String> getSendingUuidList() {
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_SENDER.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_STATUS.key);
                sb.append("<?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(getUid()), String.valueOf(2)});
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gsen3uuli", "java/lang/Exception", ProfileManager.VERSION);
                loge("getSendingUuidList", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0170 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0171  */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.bytedance.im.core.dependency.IIMSdkDBHelper] */
    /* JADX WARN: Type inference failed for: r0v34, types: [com.bytedance.im.core.dependency.IIMSdkDBHelper] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.im.core.dependency.IIMSdkDBHelper] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.im.core.internal.db.base.IIMDBProxy] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r4v2 */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean updateTableFlag() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao.updateTableFlag():boolean");
    }

    public IMMsgDao(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Long> LJIIIIZZ(String str) {
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMessage(Message message) {
        return updateMessage(message, true, true);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean deleteMsgByType(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
        sb.append("=?");
        boolean zDelete = iMDBProxy.delete("msg", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("deleteMsgByType", jCurrentTimeMillis);
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastShowMsgOpt(Conversation conversation) {
        Message lastShowMsg;
        if (conversation == null) {
            return null;
        }
        String lastShowMessageUuid = conversation.getLastShowMessageUuid();
        String conversationId = conversation.getConversationId();
        if ((TextUtils.isEmpty(lastShowMessageUuid) || TextUtils.isEmpty(conversationId) || (lastShowMsg = getLastShowMsgByUuid(lastShowMessageUuid, conversationId)) == null) && (lastShowMsg = getLastShowMsg(conversationId)) != null && !lastShowMsg.getUuid().equals(lastShowMessageUuid)) {
            ((IMConversationDao) this.b.getValue()).updateConversationLastShowMsgUuid(conversation, lastShowMsg);
        }
        return lastShowMsg;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean testRealDeleteMsg(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb.append("=?");
        return iMDBProxy.delete("msg", StringBuilderCache.release(sb), new String[]{str});
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean batchDeleteMsg(List<String> list) {
        if (list != null && list.size() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE msg set ");
            sb.append(DBMsgColumn.COLUMN_DELETED.key);
            sb.append(" = 1 WHERE ");
            sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb.append(" IN (");
            for (String str : list) {
                sb.append("\"");
                sb.append(str);
                sb.append("\",");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(")");
            boolean zExecSQL = getIMDBProxy().execSQL(sb.toString());
            if (zExecSQL) {
                ((C20449114tC) n3()).deleteAllMessage(list);
            }
            return zExecSQL;
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean deleteMsg(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update msg set ");
        sb.append(DBMsgColumn.COLUMN_DELETED.key);
        sb.append("=");
        sb.append(1);
        sb.append(" where ");
        sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb.append("=\"");
        sb.append(str);
        sb.append("\"");
        boolean zExecSQL = iMDBProxy.execSQL(StringBuilderCache.release(sb));
        if (zExecSQL) {
            ((C20449114tC) n3()).delete(str);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMMsgDao deleteMsg, uuid:");
        sb2.append(str);
        sb2.append(", result:");
        sb2.append(zExecSQL);
        logDbFlow(StringBuilderCache.release(sb2));
        return zExecSQL;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean forceDeleteAllMsg(String str) {
        getLeakMsgRepairedRangeStore().update(str, new RangeList(new ArrayList()));
        getCheckRangeListStore().update(str, new RangeList(new ArrayList()));
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=?");
        boolean zDelete = iMDBProxy.delete("msg", StringBuilderCache.release(sb), new String[]{str});
        if (zDelete) {
            ((C20449114tC) n3()).deleteAll(str);
            ((IMMsgPropertyDao) q3()).deleteConversation(str);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMMsgDao forceDeleteAllMsg, cid:");
        sb2.append(str);
        sb2.append(", result:");
        sb2.append(zDelete);
        logDbFlow(StringBuilderCache.release(sb2));
        return zDelete;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getConversationAllMessage(String str) {
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid,* from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? order by ");
                sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb.append(" desc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" desc");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null) {
                    u3(iCursorRawQuery, arrayList);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gcon3alme", "java/lang/Exception", ProfileManager.VERSION);
                loge("getAllMsgCount", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMinContinueMsgIndex(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        ICursor iCursorRawQuery = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
            ArrayList arrayList = new ArrayList();
            u3(iCursorRawQuery, arrayList);
            return getLeakMsgRepairManager().findMinContinueIndexV2(str, arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmincon20msind", "java/lang/Exception", ProfileManager.VERSION);
            loge("getMinContinueMsgIndex", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return -1L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getMsgListByRowids(List<Integer> list) {
        ICursor iCursorRawQuery = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C("select rowid,* from msg where rowid in ('", getCommonUtil().LLLLIIL(list, "','"), "') "), null);
                if (getOptions().queryOnlyOnceWhenBuildMsgList) {
                    u3(iCursorRawQuery, arrayList);
                } else {
                    while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                        arrayList.add(t3(iCursorRawQuery));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmslibrow1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao getMsgList", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close((ICursor) null);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean hasLocalMsg(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        ICursor iCursorRawQuery = null;
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select * from msg where ");
            sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb.append("=?");
            iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
            if (iCursorRawQuery != null) {
                if (iCursorRawQuery.getCount() > 0) {
                    z = true;
                }
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "halocms", "java/lang/Exception", ProfileManager.VERSION);
            loge("IMMsgDao hasLocalMsg", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return false;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean markLocalMsgRead(List<String> list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append('\"');
            sb.append(str);
            sb.append("\",");
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update msg set ");
        sb2.append(DBMsgColumn.COLUMN_READ_STATUS.key);
        sb2.append("=");
        sb2.append(1);
        sb2.append(" where ");
        sb2.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb2.append(" in (");
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(")");
        return getIMDBProxy().execSQL(StringBuilderCache.release(sb2));
    }

    public final void w3(Message message) {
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

    public final long x3(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select rowid from msg where ");
                sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
                sb.append("=?");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    return iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex("rowid"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "grow", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getRowid", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return -1L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> batchGetMsgByUuid(List<String> list) {
        if (list != null && !list.isEmpty()) {
            ICursor iCursorRawQuery = null;
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append("(");
                    for (int i = 0; i < list.size(); i++) {
                        sb.append("\"");
                        sb.append(list.get(i));
                        sb.append("\"");
                        if (i < list.size() - 1) {
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb.append(")");
                    iCursorRawQuery = getIMDBProxy().rawQuery("select rowid,* from msg where " + DBMsgColumn.COLUMN_MSG_ID.key + " IN " + sb.toString() + " and " + DBMsgColumn.COLUMN_DELETED.key + " = " + String.valueOf(0) + " and " + DBMsgColumn.COLUMN_NET_STATUS.key + " = " + String.valueOf(0), null);
                    ArrayList arrayList = new ArrayList();
                    u3(iCursorRawQuery, arrayList);
                    return arrayList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "batgmsbuu", "java/lang/Exception", ProfileManager.VERSION);
                    loge("batchGetMsgByUuid", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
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
    public final List<Long> batchGetMsgServerId(List<String> list) {
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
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
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "batgmsser1id", "java/lang/Exception", ProfileManager.VERSION);
                    loge("batchGetMsgServerId", e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("batchGetMsgServerId", jCurrentTimeMillis);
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
        if (collection != null && !collection.isEmpty()) {
            logDbFlow("filterExists");
            long jCurrentTimeMillis = System.currentTimeMillis();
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
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "filexi2", "java/lang/Exception", ProfileManager.VERSION);
                    loge("filterExists", e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                getReportManager().reportDBCost("filterExists", jCurrentTimeMillis);
                return hashSet;
            } catch (Throwable th) {
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        }
        return new HashSet();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getFirstShowMsgIndex(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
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
                sb.append("=? order by ");
                sb.append(dBMsgColumn.key);
                sb.append(" asc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" asc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(10000000), String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gfirsmsind", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getFirstShowMsgIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("IMMsgDao getFirstShowMsgIndex, cid:" + str + ", index:" + j);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<String> getIndexV2InvalidMessageList(String str) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gindv2inv4meli", "java/lang/Exception", ProfileManager.VERSION);
                loge("getIndexV2InvalidMessageList");
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLastMsgIndex(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? order by ");
                sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb.append(" desc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" desc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_INNER_INDEX.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glasmsind", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getLastMsgIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("IMMsgDao getLastMsgIndex, cid:" + str + ", index:" + j);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastMsgInfo(String str) {
        Message message;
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
            ICursor iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str});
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
                                CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glasmsi", "java/lang/Throwable", ProfileManager.VERSION);
                                loge("getLastMsgInfo");
                                getIMMonitor().monitorException2(getSdkContext(), th);
                                return message;
                            } finally {
                                getIMDBHelper().close(iCursor);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    message = null;
                }
            }
            getIMDBHelper().close(iCursorRawQuery);
            return message2;
        } catch (Throwable th3) {
            th = th3;
            message = null;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLastMsgOrderIndex(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? order by ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb.append(dBMsgColumn.key);
                sb.append(" desc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" desc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glasmsordind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLastMsgIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("cid:" + str + ", index:" + j);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastShowMsg(String str) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_DELETED.key);
            sb.append("=? AND ");
            sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
            sb.append("=? order by ");
            sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb.append(" desc, ");
            sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
            sb.append(" desc limit 1");
            iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(0), String.valueOf(0)});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageT3 = t3(iCursorRawQuery);
                            getReportManager().reportDBCost("getLastShowMsg", jCurrentTimeMillis);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageT3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glassms", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMMsgDao getLastShowMsg", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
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
    public final long getLastShowMsgIndex(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? AND ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=? order by ");
                sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb.append(" desc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" desc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_INNER_INDEX.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glassmsind", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getLastShowMsgIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("IMMsgDao getLastShowMsgIndex, cid:" + str + ", index:" + j);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLegalOldestIndex(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glegoldind", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getLegalOldestIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("IMMsgDao getLegalOldestIndex, cid:" + str + ", index:" + j);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLegalOldestIndexHasIndexV2(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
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
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glegoldindhaindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getLegalOldestIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("IMMsgDao getLegalOldestIndex, cid:" + str + ", index:" + j);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLegalOldestOrderIndex(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glegoldordind", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLegalOldestOrderIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("cid:" + str + ", orderIndex:" + j);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxIndexV1(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmaxindv1", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMaxIndexV1", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("getMaxIndexV1", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxIndexV2(String str) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmaxindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getMaxIndexV2", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMMsgDao getMaxIndexV2, cid:");
            sb2.append(str);
            sb2.append(", indexV2:");
            sb2.append(j);
            logDbFlow(StringBuilderCache.release(sb2));
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMaxMsgCreatedTime(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmaxmscrti", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMaxMsgCreatedTime", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            getReportManager().reportDBCost("getMaxMsgCreatedTime", jCurrentTimeMillis);
            return j;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMinIndexV2(String str) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gminindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMinIndexV2", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return j;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getMinOrderIndex(String str) {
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
                    return iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gminordind", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getMinOrderIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return 0L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getMsgByServerIdList(List<Long> list) throws Throwable {
        ArrayList arrayList;
        ICursor iCursor = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                StringBuilder sb = new StringBuilder("(");
                int i = 0;
                for (Long l : list) {
                    if (l != null) {
                        sb.append(l);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        i++;
                    }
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
                ICursor iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb3), null);
                try {
                    try {
                        arrayList = new ArrayList();
                        if (iCursorRawQuery != null) {
                            while (iCursorRawQuery.moveToNext()) {
                                try {
                                    Message messageT3 = t3(iCursorRawQuery);
                                    if (messageT3 != null) {
                                        arrayList.add(messageT3);
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    iCursor = iCursorRawQuery;
                                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmsbser1idli", "java/lang/Exception", ProfileManager.VERSION);
                                    loge("getMsg", e);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    getIMMonitor().monitorException2(getSdkContext(), e);
                                    getIMDBHelper().close(iCursor);
                                    return arrayList;
                                }
                            }
                        }
                        getReportManager().reportDBCost("getMsgByServerIdList", jCurrentTimeMillis);
                        getIMDBHelper().close(iCursorRawQuery);
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        iCursor = iCursorRawQuery;
                        getIMDBHelper().close(iCursor);
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    arrayList = null;
                    iCursor = iCursorRawQuery;
                }
            } catch (Exception e3) {
                e = e3;
                arrayList = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean hasLocalMsg(long j) {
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
            return z;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "halocms", "java/lang/Throwable", ProfileManager.VERSION);
                loge("hasLocalMsg", th);
                getIMMonitor().monitorException2(getSdkContext(), th);
                return false;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean hasMsgByConversation(String str) {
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
                sb.append("=? limit 1");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null) {
                    if (iCursorRawQuery.moveToFirst()) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "hamsbcon3", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao hasMsgByConversation", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return false;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean insertMessage(Message message) {
        boolean zAddAttachments = false;
        if (message != null && !message.invalid()) {
            getSendMsgCache().checkUpdate(message);
            long jCurrentTimeMillis = System.currentTimeMillis();
            w3(message);
            long jInsert = getIMDBProxy().insert("msg", null, v3(message));
            message.setRowId(jInsert);
            ((C20449114tC) n3()).upsert(message);
            if (jInsert >= 0) {
                zAddAttachments = true;
                new ArrayList().add(message);
                message.getDeleted();
            }
            Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
            if (propertyItemListMap != null && !propertyItemListMap.isEmpty()) {
                ((IMMsgPropertyDao) q3()).updateMessageProperty(message);
            }
            if (zAddAttachments && message.getAttachments() != null) {
                zAddAttachments = ((IMAttachmentDao) g3()).addAttachments(message.getAttachments());
            }
            getReportManager().reportDBCost("insertMessage", jCurrentTimeMillis);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMMsgDao insertMessage, svrId:");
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
        if (conversation != null && !conversation.isGroupChat() && conversation.getLastMessage() != null && conversation.getLastMessage().getIndex() > conversation.getReadIndex() && conversation.getCoreInfo() != null && conversation.getCoreInfo().getOwner() > 0 && (conversationLabelCalculator2 = getConversationLabelCalculator2()) != null && conversationLabelCalculator2.supportB2cEnterpriseMode()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ICursor iCursorRawQuery = null;
            try {
                try {
                    iCursorRawQuery = getIMDBProxy().rawQuery(O.C("select rowid,* from msg where ", DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key, ">", Long.valueOf(conversation.getReadIndexV2()), " and ", DBMsgColumn.COLUMN_CONVERSATION_ID.key, "='", conversation.getConversationId(), "' and ", DBMsgColumn.COLUMN_READ_STATUS.key, "=0 and ", DBMsgColumn.COLUMN_DELETED.key, "=0 and ", DBMsgColumn.COLUMN_NET_STATUS.key, "=0 order by ", DBMsgColumn.COLUMN_ORDER_INDEX.key, " desc limit 1"), null);
                    if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                        conversation.setB2cInfoMessage(t3(iCursorRawQuery));
                    }
                    getReportManager().reportDBCost("makeB2cInfoMsg", jCurrentTimeMillis);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "makb2ims", "java/lang/Exception", ProfileManager.VERSION);
                    loge("makeB2cInfoMsg", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean markUnSendFail(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMsgDao markUnSendFail, user_id:");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update msg set ");
        DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_STATUS;
        sb2.append(dBMsgColumn.key);
        sb2.append("=");
        sb2.append(3);
        sb2.append(" where ");
        sb2.append(DBMsgColumn.COLUMN_SENDER.key);
        sb2.append("='");
        sb2.append(j);
        sb2.append("' AND ");
        sb2.append(dBMsgColumn.key);
        sb2.append("<'");
        sb2.append(2);
        sb2.append("'");
        return getIMDBProxy().execSQL(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastHintMessage(String str) throws Throwable {
        ICursor iCursorRawQuery;
        int columnIndex;
        int columnIndex2;
        int columnIndex3;
        StringBuilder sb;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("conversationId=");
        sb2.append(str);
        logi(StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("SELECT ");
        sb3.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb3.append(", ");
        sb3.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
        sb3.append(", ");
        sb3.append(DBMsgColumn.COLUMN_CONTENT.key);
        sb3.append(" FROM ");
        sb3.append("msg");
        sb3.append(" WHERE ");
        sb3.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb3.append("=? AND ");
        sb3.append(DBMsgColumn.COLUMN_DELETED.key);
        sb3.append("=? AND ");
        sb3.append(DBMsgColumn.COLUMN_NET_STATUS.key);
        sb3.append("=? ORDER BY ");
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
        boolean z = true;
        while (z) {
            try {
                strArr[c] = String.valueOf(i2 * 10);
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, strArr);
                if (iCursorRawQuery != null) {
                    try {
                        try {
                            columnIndex = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_MSG_ID.key);
                            columnIndex2 = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_MSG_TYPE.key);
                            columnIndex3 = iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_CONTENT.key);
                            if (iCursorRawQuery.getCount() == i) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sb = StringBuilderCache.get();
                            sb.append("conversationId=");
                            sb.append(str);
                            sb.append(", currentPage=");
                            sb.append(i2);
                            sb.append(", pageSize=");
                        } catch (Exception e) {
                            e = e;
                        }
                        try {
                            sb.append(strArr[3]);
                            sb.append(", offset=");
                            sb.append(strArr[4]);
                            sb.append(", hasMore=");
                            sb.append(z);
                            logi(StringBuilderCache.release(sb));
                            while (iCursorRawQuery.moveToNext()) {
                                Message message = new Message(getModuleDepend());
                                message.setUuid(iCursorRawQuery.getString(columnIndex));
                                message.setMsgType(getCommonUtil().getCursorIntValue(iCursorRawQuery, columnIndex2, DBMsgColumn.COLUMN_MSG_TYPE.key));
                                message.setContent(iCursorRawQuery.getString(columnIndex3));
                                if (getAspectWrapper().w2(message, "IMMsgDao.getLastHintMessage")) {
                                    Message lastHintMessageByUuid = getLastHintMessageByUuid(str, message.getUuid());
                                    IReportManager reportManager = getReportManager();
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("getLastHintMessage_");
                                    sb4.append(i2);
                                    reportManager.reportDBCost(StringBuilderCache.release(sb4), jCurrentTimeMillis);
                                    getIMDBHelper().close(iCursorRawQuery);
                                    return lastHintMessageByUuid;
                                }
                            }
                            i2++;
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glashinme", "java/lang/Exception", ProfileManager.VERSION);
                            loge("getLastHintMessage", e);
                            getIMMonitor().monitorException2(getSdkContext(), e);
                            getIMDBHelper().close(iCursorRawQuery);
                            i = 10;
                            c = 4;
                        }
                    } catch (Throwable th) {
                        th = th;
                        getIMDBHelper().close(iCursorRawQuery);
                        throw th;
                    }
                } else {
                    continue;
                }
            } catch (Exception e3) {
                e = e3;
                iCursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
                iCursorRawQuery = null;
            }
            getIMDBHelper().close(iCursorRawQuery);
            i = 10;
            c = 4;
        }
        IReportManager reportManager2 = getReportManager();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("getLastHintMessage_");
        sb5.append(i2);
        reportManager2.reportDBCost(StringBuilderCache.release(sb5), jCurrentTimeMillis);
        return null;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final void makeUnreadGroupOwnerMsg(Conversation conversation) throws Throwable {
        ICursor iCursorRawQuery;
        if (conversation != null && conversation.isGroupChat() && conversation.getLastMessage() != null && conversation.getLastMessage().getIndex() > conversation.getReadIndex() && conversation.getCoreInfo() != null && conversation.getCoreInfo().getOwner() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ICursor iCursor = null;
            ArrayList arrayList = null;
            iCursor = null;
            try {
                try {
                    IIMDBProxy iMDBProxy = getIMDBProxy();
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
                    sb.append("=? order by ");
                    sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb.append(" desc, ");
                    sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb.append(" desc");
                    iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{conversation.getConversationId(), String.valueOf(conversation.getCoreInfo().getOwner()), String.valueOf(0), String.valueOf(conversation.getReadIndex()), String.valueOf(0), String.valueOf(0)});
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                conversation.setUnreadGroupOwnerMessages(null);
                List<IMessageFilter> groupOwnerMsgFilters = getConversationListModel().getGroupOwnerMsgFilters();
                ArrayList arrayList2 = new ArrayList();
                if (groupOwnerMsgFilters != null && !groupOwnerMsgFilters.isEmpty()) {
                    arrayList2.addAll(groupOwnerMsgFilters);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext() && !C20449814tJ.LIZ(arrayList2)) {
                        Message messageT3 = t3(iCursorRawQuery);
                        ListIterator listIterator = arrayList2.listIterator();
                        while (listIterator.hasNext()) {
                            if (((IMessageFilter) listIterator.next()).filter(messageT3)) {
                                linkedHashSet.add(messageT3);
                                listIterator.remove();
                            }
                        }
                    }
                }
                getReportManager().reportDBCost("makeUnreadGroupOwnerMsg", jCurrentTimeMillis);
                if (!C20449814tJ.LIZ(linkedHashSet)) {
                    arrayList = new ArrayList(linkedHashSet);
                }
                conversation.setUnreadGroupOwnerMessages(arrayList);
                getIMDBHelper().close(iCursorRawQuery);
            } catch (Exception e2) {
                e = e2;
                iCursor = iCursorRawQuery;
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "makunrgrowms", "java/lang/Exception", ProfileManager.VERSION);
                loge("makeUnreadGroupOwnerMsg", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                getIMDBHelper().close(iCursor);
            } catch (Throwable th2) {
                th = th2;
                iCursor = iCursorRawQuery;
                getIMDBHelper().close(iCursor);
                throw th;
            }
        }
    }

    public final Message t3(ICursor iCursor) {
        Message message = new Message(getModuleDepend());
        message.setRowId(iCursor.getLong(iCursor.getColumnIndex("rowid")));
        message.setUuid(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_MSG_ID.key)));
        message.setMsgId(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_SERVER_ID.key)));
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
        message.setExtStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_EXT.key)));
        message.setLocalExtStr(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_LOCAL_INFO.key)));
        message.setReadStatus(iCursor.getInt(iCursor.getColumnIndex(DBMsgColumn.COLUMN_READ_STATUS.key)));
        message.setSecSender(iCursor.getString(iCursor.getColumnIndex(DBMsgColumn.COLUMN_SEC_SENDER.key)));
        message.setIndexInConversationV2(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key)));
        message.setSubConversationShortId(iCursor.getLong(iCursor.getColumnIndex(DBMsgColumn.COLUMN_SUB_CONVERSATION_SHORT_ID.key)));
        message.setAttachments(((IMAttachmentDao) g3()).getAttachments(message.getUuid()));
        ((IMMsgPropertyDao) q3()).injectMessageProperties(message);
        if (message.getRefMsgId() > 0) {
            IIMMsgKvDao iIMMsgKvDaoP3 = p3();
            String uuid = message.getUuid();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ref_");
            sb.append(message.getRefMsgId());
            message.setRefMsg((ReferenceInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), ((IMMsgKvDao) iIMMsgKvDaoP3).get(uuid, StringBuilderCache.release(sb)), ReferenceInfo.class));
        }
        return message;
    }

    public final ContentValues v3(Message message) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgColumn.COLUMN_MSG_ID.key, message.getUuid());
        contentValues.put(DBMsgColumn.COLUMN_SERVER_ID.key, Long.valueOf(message.getMsgId()));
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
        contentValues.put(DBMsgColumn.COLUMN_EXT.key, message.getExtStr());
        contentValues.put(DBMsgColumn.COLUMN_LOCAL_INFO.key, message.getLocalExtStr());
        contentValues.put(DBMsgColumn.COLUMN_READ_STATUS.key, Integer.valueOf(message.getReadStatus()));
        contentValues.put(DBMsgColumn.COLUMN_SEC_SENDER.key, message.getSecSender());
        contentValues.put(DBMsgColumn.COLUMN_PROPERTY_LIST.key, "");
        contentValues.put(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key, Long.valueOf(message.getIndexInConversationV2()));
        contentValues.put(DBMsgColumn.COLUMN_SUB_CONVERSATION_SHORT_ID.key, Long.valueOf(message.getSubConversationShortId()));
        contentValues.put(DBMsgColumn.COLUMN_TABLE_FLAG.key, Long.valueOf(message.getTableFlag()));
        return contentValues;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getUnSendMsgList(long j, int i) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> initMessageList(String str, int i) {
        return initMessageList(str, i, null);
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
    public final boolean forceDeleteMsgByMinIndex(String str, long j) {
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
        sb.append("=? AND ");
        sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
        sb.append("<=?");
        boolean zDelete = iMDBProxy.delete("msg", StringBuilderCache.release(sb), new String[]{str, String.valueOf(1000 * j)});
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMMsgDao forceDeleteMsgByMinIndex, cid:");
        sb2.append(str);
        sb2.append(", minIndex:");
        sb2.append(j);
        sb2.append(", ret:");
        sb2.append(zDelete);
        logi(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("IMMsgDao forceDeleteMsgByMinIndex, cid:");
        sb3.append(str);
        sb3.append(", result:");
        sb3.append(zDelete);
        logDbFlow(StringBuilderCache.release(sb3));
        return zDelete;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0074: MOVE (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:33882228), block:B:19:0x0074 */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getConMessagesDesc(String str, int i) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor;
        ICursor iCursor2 = null;
        if (str == null || str.isEmpty()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C("select rowid,* from msg where ", DBMsgColumn.COLUMN_CONVERSATION_ID.key, "='", str, "' order by ", DBMsgColumn.COLUMN_CREATE_TIME.key, " desc limit ", Integer.valueOf(i)), null);
                try {
                    ArrayList arrayList = new ArrayList();
                    u3(iCursorRawQuery, arrayList);
                    getReportManager().reportDBCost("getConMessagesDesc", jCurrentTimeMillis);
                    getIMDBHelper().close(iCursorRawQuery);
                    return arrayList;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gcon37mesdes1", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getConMessagesDesc", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                    getIMDBHelper().close(iCursorRawQuery);
                    return null;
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
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastHintMessageOpt(Conversation conversation, Message message) {
        if (conversation == null) {
            return null;
        }
        String conversationId = conversation.getConversationId();
        String lastHintMessageUuid = conversation.getLastHintMessageUuid();
        if (!TextUtils.isEmpty(lastHintMessageUuid)) {
            if ((message != null && TextUtils.equals(lastHintMessageUuid, message.getUuid())) || (message = getLastHintMessageByUuid(conversationId, lastHintMessageUuid)) != null || (message = getLastHintMessage(conversationId)) == null) {
                return message;
            }
            Object value = this.b.getValue();
            message.getUuid();
            value.getClass();
            return message;
        }
        if (message == null || !getAspectWrapper().w2(message, "IMMsgDao.getLastHintMessageOpt")) {
            return null;
        }
        return message;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMessageLocalExt(String str, Map<String, String> map) {
        Message messageP0;
        if (TextUtils.isEmpty(str) || (messageP0 = p0(str, true)) == null || messageP0.invalid()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMsgDao updateMessageLocalExt, uuid:");
        sb.append(messageP0.getUuid());
        sb.append(", localExtStr:");
        sb.append(messageP0.getLocalExtStr());
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgColumn.COLUMN_LOCAL_INFO.key, getCommonUtil().getSafeString(GsonUtil.convertMap(map)));
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb2.append("=?");
        if (iMDBProxy.update("msg", contentValues, StringBuilderCache.release(sb2), new String[]{messageP0.getUuid()}) < 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMsgLocalExt(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uuid:");
        sb.append(str);
        logDbFlow(StringBuilderCache.release(sb));
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgColumn.COLUMN_LOCAL_INFO.key, convertMap2(map));
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
        sb2.append("=?");
        if (iMDBProxy.update("msg", contentValues, StringBuilderCache.release(sb2), new String[]{str}) == -1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMsgVersion(String str, long j) {
        if (!TextUtils.isEmpty(str) && j > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMMsgDao updateMsgVersion, uuid:");
            sb.append(str);
            sb.append(", version:");
            sb.append(j);
            logDbFlow(StringBuilderCache.release(sb));
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update msg set ");
            sb2.append(DBMsgColumn.COLUMN_VERSION.key);
            sb2.append("=");
            sb2.append(j);
            sb2.append(" where ");
            sb2.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb2.append("='");
            sb2.append(str);
            sb2.append("'");
            return iMDBProxy.execSQL(StringBuilderCache.release(sb2));
        }
        return false;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message LLLLLZ(long j, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_SERVER_ID.key);
            sb.append("=?");
            iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{String.valueOf(j)});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageT3 = t3(iCursorRawQuery);
                            getReportManager().reportDBCost("getMsg", jCurrentTimeMillis);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageT3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gms", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMMsgDao getMsg", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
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
    public final void checkMissedMsgIndexV2List(String str, List<Long> list) {
        if (C20449814tJ.LIZ(list)) {
            return;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from msg where ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "chmis3msindv2li", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao checkMissedMsgIndexV2List", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long computeUnreadMsgCount(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from msg where ");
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
                int count = 0;
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(0), String.valueOf(j), String.valueOf(getUid()), String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null) {
                    count = iCursorRawQuery.getCount();
                }
                getReportManager().reportDBCost("computeUnreadMsgCount", jCurrentTimeMillis);
                return count;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "com8unrmscou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao computeUnreadMsgCount error");
                getIMMonitor().monitorException2(getSdkContext(), e);
                getIMDBHelper().close(iCursorRawQuery);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMMsgDao computeUnreadMsgCount:0, cid:");
                sb2.append(str);
                logDbFlow(StringBuilderCache.release(sb2));
                return 0L;
            }
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getIndexByIndexV2(String str, long j) {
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
                    return iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gindbindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getIndexByIndexV2", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return 0L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Long> getIndexV2ListByRange(String str, Range range) {
        ICursor iCursorRawQuery = null;
        if (!TextUtils.isEmpty(str) && range.isValid()) {
            ArrayList arrayList = new ArrayList();
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("select * from msg where ");
                    sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                    sb.append("=? AND ");
                    DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2;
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
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gindv2libran", "java/lang/Exception", ProfileManager.VERSION);
                    loge("IMMsgDao getIndexV2ListByRange", e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
                return arrayList;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMMsgDao getIndexV2ListByRange, invalid cid:");
        sb2.append(str);
        sb2.append(", range:");
        sb2.append(range);
        loge(StringBuilderCache.release(sb2));
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00dd: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:33947869), block:B:23:0x00dd */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastSendMsg(String str, long j) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor;
        ICursor iCursor2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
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
                sb.append("=? order by ");
                sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb.append(" desc, ");
                sb.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb.append(" desc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(j), String.valueOf(getUid()), String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageT3 = t3(iCursorRawQuery);
                            getReportManager().reportDBCost("getLastShowMsg", jCurrentTimeMillis);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageT3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glassenms", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getLastShowMsg", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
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

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00ac: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:33947820), block:B:23:0x00ac */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getLastShowMsgByUuid(String str, String str2) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor;
        ICursor iCursor2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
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
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, str2, String.valueOf(0), String.valueOf(0)});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageT3 = t3(iCursorRawQuery);
                            getReportManager().reportDBCost("getLastShowMsgByUuid", jCurrentTimeMillis);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageT3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glassmsbuu", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getLastShowMsgByUuid", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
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

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getLegalOldestIndexByMinOrder(String str, long j) {
        long j2 = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "glegoldindbminord", "java/lang/Exception", ProfileManager.VERSION);
                loge("getLegalOldestIndexByOrder", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            logDbFlow("getLegalOldestIndexByOrder, cid:" + str + ", index:" + j2);
            return j2;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getMsgByIndex(String str, long j) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (j <= 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
            sb.append("=? and ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append(" =?  and ");
            sb.append(DBMsgColumn.COLUMN_SERVER_ID.key);
            sb.append(" >0 ");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j);
            sb2.append("");
            iCursorRawQuery = iMDBProxy.rawQuery(strRelease, new String[]{StringBuilderCache.release(sb2), str});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageT3 = t3(iCursorRawQuery);
                            getReportManager().reportDBCost("getMsg", jCurrentTimeMillis);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageT3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmsbind", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMMsgDao getMsg", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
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
    public final List<Message> getMsgList(List<String> list, long j) {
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
                if (getOptions().queryOnlyOnceWhenBuildMsgList) {
                    u3(iCursorRawQuery, arrayList);
                } else {
                    while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                        arrayList.add(t3(iCursorRawQuery));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmsli", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao getMsgList", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return arrayList;
        } finally {
            getIMDBHelper().close((ICursor) null);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getOrderIndex(String str, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMsgDao getOrderIndex, convId:");
        sb.append(str);
        sb.append(", mgsIndex:");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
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
                sb2.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                sb2.append("=? order by ");
                sb2.append(dBMsgColumn.key);
                sb2.append(" desc, ");
                sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb2.append(" desc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    return iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gordind", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getOrderIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return 0L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getOrderIndexByIndexV2(String str, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convId:");
        sb.append(str);
        sb.append(", msgIndexV2:");
        sb.append(j);
        logDbFlow(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        ICursor iCursorRawQuery = null;
        try {
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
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
                sb2.append("=? order by ");
                sb2.append(dBMsgColumn.key);
                sb2.append(" desc, ");
                sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb2.append(" desc limit 1");
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    return iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gordindbindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("getOrderIndex", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return 0L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message getTargetMsgByIndex(String str, long j) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (j <= 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
            sb.append("=? and ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append(" =? ");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j);
            sb2.append("");
            iCursorRawQuery = iMDBProxy.rawQuery(strRelease, new String[]{StringBuilderCache.release(sb2), str});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageT3 = t3(iCursorRawQuery);
                            getReportManager().reportDBCost("getMsg", jCurrentTimeMillis);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageT3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "getTargetMsgByIndex", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMMsgDao getMsg", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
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
    public final Message getTargetMsgByOrderIndex(String str, long j) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (j <= 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
            sb.append("=? and ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append(" =? ");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j);
            sb2.append("");
            iCursorRawQuery = iMDBProxy.rawQuery(strRelease, new String[]{StringBuilderCache.release(sb2), str});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageT3 = t3(iCursorRawQuery);
                            getReportManager().reportDBCost("getMsg", jCurrentTimeMillis);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageT3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gtarmsbordind", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getMsg", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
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
    public final boolean hasMsgWhenOrderLessMinIndex(String str, long j) {
        long j2 = j * 1000;
        boolean z = false;
        ICursor iCursorRawQuery = null;
        try {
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
                sb.append("<=?");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(j2)});
                if (iCursorRawQuery == null) {
                    return false;
                }
                if (iCursorRawQuery.getCount() > 0) {
                    z = true;
                }
                iCursorRawQuery.close();
                return z;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "hamswhordlesminind", "java/lang/Exception", ProfileManager.VERSION);
                loge(e.toString());
                if (iCursorRawQuery != null) {
                    iCursorRawQuery.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (iCursorRawQuery != null) {
                iCursorRawQuery.close();
            }
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Message p0(String str, boolean z) throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select rowid,* from msg where ");
            sb.append(DBMsgColumn.COLUMN_MSG_ID.key);
            sb.append("=?");
            iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str});
            if (iCursorRawQuery != null) {
                try {
                    try {
                        if (iCursorRawQuery.moveToFirst()) {
                            Message messageT3 = t3(iCursorRawQuery);
                            getReportManager().reportDBCost("getMsg", jCurrentTimeMillis);
                            getIMDBHelper().close(iCursorRawQuery);
                            return messageT3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gms", "java/lang/Exception", ProfileManager.VERSION);
                        loge("IMMsgDao getMsg", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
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

    public final String y3(long j, String str) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (j > 0) {
            sb.append(" update msg set ");
            for (DBMsgColumn dBMsgColumn : DBMsgColumn.values()) {
                if (!"msg_uuid".equals(dBMsgColumn.key)) {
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
        sb.append(" insert into msg(");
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
    public final List<Message> getCheckMsgListByIndexV2Range(String str, Range range) throws Throwable {
        if (!TextUtils.isEmpty(str) && range != null && range.isValid()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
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
                    getIMDBHelper().close(iCursorRawQuery);
                } catch (Throwable th) {
                    th = th;
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gchmslibindv2ran", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    loge("getLocalMsgMapByIndexV2Range", e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                    getIMDBHelper().close(iCursorRawQuery);
                } catch (Throwable th2) {
                    th = th2;
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            }
            getReportManager().reportDBCost("getLocalMsgMapByIndexV2Range", jCurrentTimeMillis);
            return arrayList;
        }
        return new ArrayList();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean markLocalMsgRead(String str, long j) {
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
        return getIMDBProxy().execSQL(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> querySpecialMessageList(String str, int[] iArr) {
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
                    sb2.append(sb.toString());
                    sb2.append(" order by ");
                    sb2.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb2.append(" desc, ");
                    sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb2.append(" desc");
                    iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0)});
                    if (getOptions().queryOnlyOnceWhenBuildMsgList) {
                        u3(iCursorRawQuery, arrayList);
                    } else {
                        while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                            arrayList.add(t3(iCursorRawQuery));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "qspemeli", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    loge("IMMsgDao querySpecialMessageList", e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                }
                getIMDBHelper().close(iCursorRawQuery);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("IMMsgDao querySpecialMessageList, cid:");
                sb3.append(str);
                sb3.append(", count:");
                sb3.append(arrayList.size());
                logDbFlow(StringBuilderCache.release(sb3));
                return arrayList;
            } catch (Throwable th) {
                getIMDBHelper().close((ICursor) null);
                throw th;
            }
        }
        return Collections.emptyList();
    }

    public final void r3(ISQLiteStatement iSQLiteStatement, Message message) {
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
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_EXT.ordinal() + 1, getCommonUtil().getSafeString(message.getExtStr()));
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_LOCAL_INFO.ordinal() + 1, getCommonUtil().getSafeString(message.getLocalExtStr()));
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_READ_STATUS.ordinal() + 1, message.getReadStatus());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_SEC_SENDER.ordinal() + 1, message.getSecSender());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_PROPERTY_LIST.ordinal() + 1, "");
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.ordinal() + 1, message.getIndexInConversationV2());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_TABLE_FLAG.ordinal() + 1, message.getTableFlag());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_SUB_CONVERSATION_SHORT_ID.ordinal() + 1, message.getSubConversationShortId());
        }
    }

    public final void u3(ICursor iCursor, List<Message> list) {
        Map<String, Map<String, List<LocalPropertyItem>>> messagePropertiesMap;
        if (iCursor != null) {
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
            int columnIndex17 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_EXT.key);
            int columnIndex18 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_LOCAL_INFO.key);
            int columnIndex19 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_READ_STATUS.key);
            int columnIndex20 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_SEC_SENDER.key);
            int columnIndex21 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.key);
            int columnIndex22 = iCursor.getColumnIndex(DBMsgColumn.COLUMN_SUB_CONVERSATION_SHORT_ID.key);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            while (iCursor.moveToNext()) {
                Message message = new Message(getModuleDepend());
                message.setRowId(iCursor.getLong(columnIndex));
                message.setUuid(iCursor.getString(columnIndex2));
                message.setMsgId(iCursor.getLong(columnIndex3));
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
                message.setExtStr(iCursor.getString(columnIndex17));
                message.setLocalExtStr(iCursor.getString(columnIndex18));
                message.setReadStatus(iCursor.getInt(columnIndex19));
                message.setSecSender(iCursor.getString(columnIndex20));
                message.setIndexInConversationV2(iCursor.getLong(columnIndex21));
                message.setSubConversationShortId(iCursor.getLong(columnIndex22));
                arrayList.add(message.getUuid());
                arrayList2.add(message.getUuid());
                if (message.getRefMsgId() > 0) {
                    IIMMsgKvDao iIMMsgKvDaoP3 = p3();
                    String uuid = message.getUuid();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ref_");
                    sb.append(message.getRefMsgId());
                    message.setRefMsg((ReferenceInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), ((IMMsgKvDao) iIMMsgKvDaoP3).get(uuid, StringBuilderCache.release(sb)), ReferenceInfo.class));
                }
                ((ArrayList) list).add(message);
            }
            if (!arrayList.isEmpty()) {
                HashMap map = (HashMap) ((IMAttachmentDao) g3()).getAttachmentsMap(arrayList);
                if (!map.isEmpty()) {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        Message message2 = (Message) it.next();
                        List<Attachment> list2 = (List) map.get(message2.getUuid());
                        if (list2 != null && !list2.isEmpty()) {
                            message2.setAttachments(list2);
                        }
                    }
                }
            }
            if (!arrayList2.isEmpty() && (messagePropertiesMap = ((IMMsgPropertyDao) q3()).getMessagePropertiesMap(arrayList2)) != null) {
                HashMap map2 = (HashMap) messagePropertiesMap;
                if (!map2.isEmpty()) {
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        Message message3 = (Message) it2.next();
                        Map<String, List<LocalPropertyItem>> map3 = (Map) map2.get(message3.getUuid());
                        if (map3 != null) {
                            message3.setPropertyItemListMap(map3);
                        }
                    }
                }
            }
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
    public final List LLJJJJLIIL(int i, long j, String str) {
        return Collections.emptyList();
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

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean addOrderIndex(String str, long j, long j2) {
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
        return getIMDBProxy().execSQL(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int computeMsgCount(String str, long j, long j2) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        ICursor iCursorRawQuery = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("select * from msg where ");
            sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=? AND ");
            DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_INNER_INDEX;
            sb.append(dBMsgColumn.key);
            sb.append("<=? AND ");
            sb.append(dBMsgColumn.key);
            sb.append(">=?");
            iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{str, String.valueOf(j2), String.valueOf(j)});
            if (iCursorRawQuery == null) {
                return 0;
            }
            return iCursorRawQuery.getCount();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "com8mscou", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            loge("IMMsgDao computeMsgCount", e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return -1;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final Pair<Integer, Range> getMsgListByTime(Long l, long j, long j2) {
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
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmslibti", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMsgListByTime", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            loge("getMsgListByTime 0");
            return new Pair<>(Integer.valueOf(count), range);
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final int getRecentMessageCountInConversations(List<String> list, long j, int i) {
        int i2;
        if (C20449814tJ.LIZ(list)) {
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        String str = "select count(rowid) from msg where ";
        if (j > 0) {
            try {
                str = "select count(rowid) from msg where " + DBMsgColumn.COLUMN_CREATE_TIME.key + ">=" + j;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "grec5mecouincon16", "java/lang/Exception", ProfileManager.VERSION);
                loge("getRecentMessageCountInConversations", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                return 0;
            } finally {
                getIMDBHelper().close(iCursorRawQuery);
            }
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
        getReportManager().reportDBCost("getRecentMessageCountInConversations", jCurrentTimeMillis);
        return i2;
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
        getReportManager().reportDBCost("markLocalMsgRead(String, Long, Long)", jCurrentTimeMillis);
        return zExecSQL;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long computeUnreadMsgCount(String str, long j, long j2) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursorRawQuery = null;
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from msg where ");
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
                IIMDBProxy iMDBProxy = getIMDBProxy();
                String[] strArr = new String[7];
                int count = 0;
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
                if (iCursorRawQuery != null) {
                    count = iCursorRawQuery.getCount();
                }
                getReportManager().reportDBCost("computeUnreadMsgCount2", jCurrentTimeMillis);
                return count;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "com8unrmscou", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao computeUnreadMsgCount2 error");
                getIMMonitor().monitorException2(getSdkContext(), e);
                getIMDBHelper().close(iCursorRawQuery);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMMsgDao computeUnreadMsgCount2:0, cid:");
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
                sb.append("select * from msg where ");
                sb.append(DBMsgColumn.COLUMN_CONVERSATION_ID.key);
                sb.append("=? and ");
                sb.append(DBMsgColumn.COLUMN_DELETED.key);
                sb.append("=? and ");
                sb.append(DBMsgColumn.COLUMN_NET_STATUS.key);
                sb.append("=? and ");
                String strRelease2 = StringBuilderCache.release(sb);
                if (i > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                    sb2.append("<? order by ");
                    sb2.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb2.append(" asc, ");
                    sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb2.append(" asc limit ");
                    sb2.append(i);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                    sb3.append(">? order by ");
                    sb3.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb3.append(" desc, ");
                    sb3.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb3.append(" desc limit ");
                    sb3.append(-i);
                    strRelease = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease2);
                sb4.append(strRelease);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb4), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    return iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(DBMsgColumn.COLUMN_INNER_INDEX.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gmsindboff1", "java/lang/Exception", ProfileManager.VERSION);
                loge("IMMsgDao getMsgIndexByOffset", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("IMMsgDao getMsgIndexByOffset, cid:");
            sb5.append(str);
            sb5.append(", startIndex:");
            sb5.append(j);
            sb5.append(", offset:");
            sb5.append(i);
            logDbFlow(StringBuilderCache.release(sb5));
            return 0L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final long getOrderIndexByIndexV2(String str, Range range, boolean z) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convId: ");
        sb.append(str);
        sb.append(", range: ");
        sb.append(range.toString());
        logDbFlow(StringBuilderCache.release(sb));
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
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(range.start), String.valueOf(range.end)});
                if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                    return iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(dBMsgColumn.key));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gordindbindv2", "java/lang/Exception", ProfileManager.VERSION);
                loge("getOrderIndexByIndexV2", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            return 0L;
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }

    public final void s3(ISQLiteStatement iSQLiteStatement, Message message, long j) {
        if (iSQLiteStatement != null && message != null) {
            int i = 0;
            if (isPigeon()) {
                iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_SERVER_ID.ordinal(), message.getMsgId());
            } else if (j > 0) {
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
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_EXT.ordinal() + i, getCommonUtil().getSafeString(message.getExtStr()));
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_LOCAL_INFO.ordinal() + i, getCommonUtil().getSafeString(message.getLocalExtStr()));
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_READ_STATUS.ordinal() + i, message.getReadStatus());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_SEC_SENDER.ordinal() + i, message.getSecSender());
            iSQLiteStatement.bindString(DBMsgColumn.COLUMN_PROPERTY_LIST.ordinal() + i, "");
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_INDEX_IN_CONVERSATION_V2.ordinal() + i, message.getIndexInConversationV2());
            iSQLiteStatement.bindLong(DBMsgColumn.COLUMN_TABLE_FLAG.ordinal() + i, message.getTableFlag());
            iSQLiteStatement.bindLong(i + DBMsgColumn.COLUMN_SUB_CONVERSATION_SHORT_ID.ordinal(), message.getSubConversationShortId());
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final boolean updateMessage(Message message, boolean z, boolean z2) throws Throwable {
        ISQLiteStatement iSQLiteStatement;
        boolean zUpdateAttachments;
        if (message == null || message.invalid()) {
            return false;
        }
        getSendMsgCache().checkUpdate(message);
        long jCurrentTimeMillis = System.currentTimeMillis();
        w3(message);
        ISQLiteDatabase iSQLiteDatabase = null;
        iSQLiteStatementCompileStatement = null;
        ISQLiteStatement iSQLiteStatementCompileStatement = null;
        iSQLiteDatabase = null;
        try {
            ISQLiteDatabase iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMMsgDao.updateMessage");
            try {
                if (getOptions().optOfflineMsgPullCost) {
                    long jReplace = getIMDBProxy().replace("msg", null, v3(message));
                    message.setRowId(jReplace);
                    if (jReplace > 0) {
                        zUpdateAttachments = true;
                    }
                    zUpdateAttachments = false;
                } else {
                    long jX3 = x3(message.getUuid());
                    if (message.getRowId() <= 0) {
                        message.setRowId(jX3);
                    }
                    iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(y3(jX3, message.getUuid()));
                    if (jX3 > 0) {
                        s3(iSQLiteStatementCompileStatement, message, message.getMsgId());
                        if (iSQLiteStatementCompileStatement.executeUpdateDelete() > 0) {
                            zUpdateAttachments = true;
                        }
                        zUpdateAttachments = false;
                    } else {
                        r3(iSQLiteStatementCompileStatement, message);
                        long jExecuteInsert = iSQLiteStatementCompileStatement.executeInsert();
                        message.setRowId(jExecuteInsert);
                        if (jExecuteInsert > 0) {
                            zUpdateAttachments = true;
                        } else {
                            zUpdateAttachments = false;
                        }
                    }
                }
                iSQLiteStatement = iSQLiteStatementCompileStatement;
                if (zUpdateAttachments) {
                    try {
                        new ArrayList().add(message);
                        message.getDeleted();
                        ((C20449114tC) n3()).upsert(message);
                        if (z) {
                            ((IMMsgPropertyDao) q3()).updateMessageProperty(message);
                        }
                    } catch (Exception e) {
                        e = e;
                        iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                        try {
                            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "ume", "java/lang/Exception", ProfileManager.VERSION);
                            loge("IMMsgDao updateMessage", e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            getIMMonitor().monitorException2(getSdkContext(), e);
                            getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMMsgDao.updateMessage", false);
                            getIMDBHelper().close(iSQLiteStatement);
                            logDbFlow("IMMsgDao updateMessage end, svrId:" + message.getMsgId() + ", uuid:" + message.getUuid() + ", result:" + zUpdateAttachments);
                            return zUpdateAttachments;
                        } catch (Throwable th) {
                            th = th;
                            getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMMsgDao.updateMessage", false);
                            getIMDBHelper().close(iSQLiteStatement);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                        getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMMsgDao.updateMessage", false);
                        getIMDBHelper().close(iSQLiteStatement);
                        throw th;
                    }
                }
                if (zUpdateAttachments && z2 && message.getAttachments() != null) {
                    zUpdateAttachments = ((IMAttachmentDao) g3()).updateAttachments(message.getAttachments());
                }
                getReportManager().reportDBCost("updateMessage", jCurrentTimeMillis);
                getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgDao.updateMessage", true);
                getIMDBHelper().close(iSQLiteStatement);
            } catch (Exception e2) {
                e = e2;
                zUpdateAttachments = false;
                iSQLiteStatement = null;
            } catch (Throwable th3) {
                th = th3;
                iSQLiteStatement = null;
            }
        } catch (Exception e3) {
            e = e3;
            zUpdateAttachments = false;
            iSQLiteStatement = null;
        } catch (Throwable th4) {
            th = th4;
            iSQLiteStatement = null;
        }
        logDbFlow("IMMsgDao updateMessage end, svrId:" + message.getMsgId() + ", uuid:" + message.getUuid() + ", result:" + zUpdateAttachments);
        return zUpdateAttachments;
    }

    public enum DBMsgColumn {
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
        COLUMN_SUB_CONVERSATION_SHORT_ID("sub_conversation_short_id", "BIGINT");

        public String key;
        public String type;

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
    public final List LJJIIZI(long j, int i, String str, int[] iArr) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        if (i <= 0) {
            i = 20;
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
                String strRelease = StringBuilderCache.release(sb);
                if (iArr != null && iArr.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("(");
                    for (int i2 = 0; i2 < iArr.length; i2++) {
                        sb2.append(iArr[i2]);
                        if (i2 < iArr.length - 1) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb2.append(")");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" AND ");
                    sb3.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb3.append(" IN ");
                    sb3.append(sb2.toString());
                    strRelease = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(" order by ");
                sb4.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb4.append(" desc, ");
                sb4.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb4.append(" desc limit ");
                sb4.append(i);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb4), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j)});
                if (getOptions().queryOnlyOnceWhenBuildMsgList) {
                    u3(iCursorRawQuery, arrayList);
                } else {
                    while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                        arrayList.add(t3(iCursorRawQuery));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "qold1melis8", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao queryOlderMessageList", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("IMMsgDao queryOlderMessageList, cid:");
            sb5.append(str);
            sb5.append(", minCreateTime:");
            sb5.append(j);
            sb5.append(", limit:");
            sb5.append(i);
            sb5.append(", count:");
            sb5.append(arrayList.size());
            logDbFlow(StringBuilderCache.release(sb5));
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> initMessageList(String str, int i, int[] iArr, long j) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        if (i <= 0) {
            i = 20;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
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
                sb.append("=?");
                String strRelease = StringBuilderCache.release(sb);
                if (iArr != null && iArr.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("(");
                    for (int i2 = 0; i2 < iArr.length; i2++) {
                        sb2.append(iArr[i2]);
                        if (i2 < iArr.length - 1) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb2.append(")");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" AND ");
                    sb3.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb3.append(" IN ");
                    sb3.append(sb2.toString());
                    strRelease = StringBuilderCache.release(sb3);
                }
                if (j > 10000000) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append("AND ");
                    sb4.append(DBMsgColumn.COLUMN_INNER_INDEX.key);
                    sb4.append(">=");
                    sb4.append(j);
                    strRelease = StringBuilderCache.release(sb4);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append(" order by ");
                sb5.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb5.append(" desc, ");
                sb5.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb5.append(" desc limit ");
                sb5.append(i);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb5), new String[]{str, String.valueOf(0), String.valueOf(0)});
                if (getOptions().queryOnlyOnceWhenBuildMsgList) {
                    u3(iCursorRawQuery, arrayList);
                } else {
                    while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                        arrayList.add(t3(iCursorRawQuery));
                    }
                }
                getReportManager().reportDBCost("initMessageList", jCurrentTimeMillis);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "inmeli", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao initMessageList", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("IMMsgDao initMessageList, cid:");
            sb6.append(str);
            sb6.append(", limit:");
            sb6.append(i);
            sb6.append(", count:");
            sb6.append(arrayList.size());
            logDbFlow(StringBuilderCache.release(sb6));
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryByOrderRange(String str, Range range, int i, int[] iArr) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMsgDao queryByOrderRange start, cid:");
        sb.append(str);
        sb.append(", range:");
        sb.append(range);
        sb.append(", direction:");
        sb.append(i);
        logi(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            loge("IMMsgDao queryByOrderRange, invalid cid");
            return Collections.emptyList();
        }
        if (!range.isValid()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMMsgDao queryByOrderRange, invalid range:");
            sb2.append(range);
            loge(StringBuilderCache.release(sb2));
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ICursor iCursorRawQuery = null;
        try {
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
                String strRelease2 = StringBuilderCache.release(sb3);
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
                    sb5.append(strRelease2);
                    sb5.append(" AND ");
                    sb5.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb5.append(" IN ");
                    sb5.append(sb4.toString());
                    strRelease2 = StringBuilderCache.release(sb5);
                }
                if (i == 2) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease2);
                    sb6.append(" order by ");
                    sb6.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb6.append(" asc, ");
                    sb6.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb6.append(" asc");
                    strRelease = StringBuilderCache.release(sb6);
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strRelease2);
                    sb7.append(" order by ");
                    sb7.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                    sb7.append(" desc, ");
                    sb7.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb7.append(" desc");
                    strRelease = StringBuilderCache.release(sb7);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(range.start), String.valueOf(range.end)});
                while (iCursorRawQuery != null) {
                    if (!iCursorRawQuery.moveToNext()) {
                        break;
                    }
                    arrayList.add(t3(iCursorRawQuery));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "qbordran", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao queryByOrderRange", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("IMMsgDao queryByOrderRange, cid:");
            sb8.append(str);
            sb8.append(", range:");
            sb8.append(range);
            sb8.append(", direction:");
            sb8.append(i);
            sb8.append(", count:");
            sb8.append(arrayList.size());
            logDbFlow(StringBuilderCache.release(sb8));
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close(iCursorRawQuery);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.im.core.dependency.IIMSdkDBHelper] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.im.core.dependency.IIMSdkDBHelper] */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.bytedance.im.core.client.mi.AbstractMultiInstanceObject, com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryTargetMessageList(String str, long j, Range range, int i) throws Throwable {
        int i2;
        String strRelease;
        ?? RawQuery = "=? AND ";
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            try {
                i2 = i / 2;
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
                strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" AND ");
                sb2.append(dBMsgColumn.key);
                sb2.append(">? order by ");
                sb2.append(dBMsgColumn.key);
                sb2.append(" asc, ");
                sb2.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb2.append(" asc limit ");
                sb2.append(i2);
                RawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb2), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(range.start), String.valueOf(range.end), String.valueOf(j)});
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            RawQuery = 0;
        } catch (Throwable th2) {
            th = th2;
            RawQuery = 0;
        }
        try {
            if (getOptions().queryOnlyOnceWhenBuildMsgList) {
                u3(RawQuery, arrayList);
            } else {
                while (RawQuery != 0 && RawQuery.moveToNext()) {
                    arrayList.add(t3(RawQuery));
                }
            }
            Collections.reverse(arrayList);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(" AND ");
            DBMsgColumn dBMsgColumn2 = DBMsgColumn.COLUMN_ORDER_INDEX;
            sb3.append(dBMsgColumn2.key);
            sb3.append("<=? order by ");
            sb3.append(dBMsgColumn2.key);
            sb3.append(" desc, ");
            sb3.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
            sb3.append(" desc limit ");
            sb3.append(i2);
            RawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb3), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(range.start), String.valueOf(range.end), String.valueOf(j)});
            try {
                if (getOptions().queryOnlyOnceWhenBuildMsgList) {
                    u3(RawQuery, arrayList);
                } else {
                    while (RawQuery != 0 && RawQuery.moveToNext()) {
                        arrayList.add(t3(RawQuery));
                    }
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "qtarmeli", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao queryTargetMessageList", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
                getIMDBHelper().close(RawQuery);
                logDbFlow("IMMsgDao queryTargetMessageList, cid:" + str + ", startIndex:" + j + ", count:" + arrayList.size());
                return arrayList;
            }
        } catch (Exception e3) {
            e = e3;
        } catch (Throwable th3) {
            th = th3;
            getIMDBHelper().close(RawQuery);
            throw th;
        }
        getIMDBHelper().close(RawQuery);
        logDbFlow("IMMsgDao queryTargetMessageList, cid:" + str + ", startIndex:" + j + ", count:" + arrayList.size());
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryOlderMessageList(String str, long j, long j2, int i, int[] iArr) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        if (i <= 0) {
            i = 20;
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
                sb.append("<? AND ");
                sb.append(dBMsgColumn.key);
                sb.append(">=?");
                String strRelease = StringBuilderCache.release(sb);
                if (iArr != null && iArr.length > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("(");
                    for (int i2 = 0; i2 < iArr.length; i2++) {
                        sb2.append(iArr[i2]);
                        if (i2 < iArr.length - 1) {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb2.append(")");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" AND ");
                    sb3.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb3.append(" IN ");
                    sb3.append(sb2.toString());
                    strRelease = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append(" order by ");
                sb4.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb4.append(" desc, ");
                sb4.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb4.append(" desc limit ");
                sb4.append(i);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb4), new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j), String.valueOf(j2)});
                if (getOptions().queryOnlyOnceWhenBuildMsgList) {
                    u3(iCursorRawQuery, arrayList);
                } else {
                    while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                        arrayList.add(t3(iCursorRawQuery));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "qold1meli", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao queryOlderMessageList", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("IMMsgDao queryOlderMessageList, cid:");
            sb5.append(str);
            sb5.append(", index:");
            sb5.append(j);
            sb5.append(", minIndex:");
            sb5.append(j2);
            sb5.append(", limit:");
            sb5.append(i);
            sb5.append(", count:");
            sb5.append(arrayList.size());
            logDbFlow(StringBuilderCache.release(sb5));
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> queryNewerMessageList(String str, long j, long j2, int i, int[] iArr, boolean z) {
        int i2 = i;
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
                sb.append("=?");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" AND ");
                DBMsgColumn dBMsgColumn = DBMsgColumn.COLUMN_ORDER_INDEX;
                sb2.append(dBMsgColumn.key);
                sb2.append(">?");
                String strRelease2 = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease2);
                sb3.append(" AND ");
                sb3.append(dBMsgColumn.key);
                sb3.append("<=?");
                String strRelease3 = StringBuilderCache.release(sb3);
                int i3 = 0;
                if (iArr != null && iArr.length > 0) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("(");
                    for (int i4 = 0; i4 < iArr.length; i4++) {
                        sb4.append(iArr[i4]);
                        if (i4 < iArr.length - 1) {
                            sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    sb4.append(")");
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease3);
                    sb5.append(" AND ");
                    sb5.append(DBMsgColumn.COLUMN_MSG_TYPE.key);
                    sb5.append(" IN ");
                    sb5.append(sb4.toString());
                    strRelease3 = StringBuilderCache.release(sb5);
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease3);
                sb6.append(" order by ");
                sb6.append(DBMsgColumn.COLUMN_ORDER_INDEX.key);
                sb6.append(" asc, ");
                sb6.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                sb6.append(" asc");
                String strRelease4 = StringBuilderCache.release(sb6);
                if (z) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strRelease4);
                    sb7.append(" limit ");
                    sb7.append(i2);
                    strRelease4 = StringBuilderCache.release(sb7);
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease4, new String[]{str, String.valueOf(0), String.valueOf(0), String.valueOf(j), String.valueOf(j2)});
                if (getOptions().queryOnlyOnceWhenBuildMsgList) {
                    u3(iCursorRawQuery, arrayList);
                    Collections.reverse(arrayList);
                } else if (iCursorRawQuery != null) {
                    Message[] messageArr = new Message[iCursorRawQuery.getCount()];
                    while (iCursorRawQuery.moveToNext()) {
                        messageArr[(iCursorRawQuery.getCount() - 1) - i3] = t3(iCursorRawQuery);
                        i3++;
                    }
                    arrayList.addAll(Arrays.asList(messageArr));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "qnew3meli", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                loge("IMMsgDao queryNewerMessageList", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("IMMsgDao queryNewerMessageList, cid:");
            sb8.append(str);
            sb8.append(", startIndex:");
            sb8.append(j);
            sb8.append(", limit:");
            sb8.append(i2);
            sb8.append(", count:");
            sb8.append(arrayList.size());
            logDbFlow(StringBuilderCache.release(sb8));
            return arrayList;
        } catch (Throwable th) {
            getIMDBHelper().close((ICursor) null);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgDao
    public final List<Message> getSatisfiedMessage(String str, long j, int[] iArr, int i, boolean z, long j2, long j3, long j4) throws Throwable {
        ICursor iCursorRawQuery;
        String str2;
        if (str != null && !str.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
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
                String strRelease = StringBuilderCache.release(sb);
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(" and ");
                    sb2.append(DBMsgColumn.COLUMN_READ_STATUS.key);
                    sb2.append("=");
                    sb2.append(0);
                    strRelease = StringBuilderCache.release(sb2);
                }
                if (j4 > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(" and ");
                    sb3.append(DBMsgColumn.COLUMN_CREATE_TIME.key);
                    sb3.append(">=");
                    sb3.append(System.currentTimeMillis() - j4);
                    strRelease = StringBuilderCache.release(sb3);
                }
                if (j > 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(" and ");
                    sb4.append(DBMsgColumn.COLUMN_SENDER.key);
                    sb4.append("=");
                    sb4.append(j);
                    strRelease = StringBuilderCache.release(sb4);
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
                        sb6.append(strRelease);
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
                        strRelease = StringBuilderCache.release(sb6);
                    }
                }
                iCursorRawQuery = getIMDBProxy().rawQuery(strRelease, new String[]{str, String.valueOf(j2), String.valueOf(j3)});
            } catch (Exception e) {
                e = e;
                iCursorRawQuery = null;
            } catch (Throwable th) {
                th = th;
                iCursorRawQuery = null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                u3(iCursorRawQuery, arrayList);
                getReportManager().reportDBCost("getSatisfiedMessage", jCurrentTimeMillis);
                getIMDBHelper().close(iCursorRawQuery);
                return arrayList;
            } catch (Exception e2) {
                e = e2;
                try {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm", "gsatme", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getSatisfiedMessage", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                    getIMDBHelper().close(iCursorRawQuery);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    getIMDBHelper().close(iCursorRawQuery);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                getIMDBHelper().close(iCursorRawQuery);
                throw th;
            }
        }
        return null;
    }
}
