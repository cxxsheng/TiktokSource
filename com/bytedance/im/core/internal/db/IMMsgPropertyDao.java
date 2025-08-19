package com.bytedance.im.core.internal.db;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao;
import com.bytedance.im.core.internal.db.IMMsgDao;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.db.wcdb.CursorImpl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.report.ReportManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public class IMMsgPropertyDao extends SingleDaoProvider implements IIMMsgPropertyDao {
    public final String C3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.key);
        sb.append("=? and ");
        sb.append(DBMsgPropertyColumn.COLUMN_KEY.key);
        sb.append("=? and ");
        sb.append(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.key);
        sb.append("=?");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final String[] getIndexCreator() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE INDEX IF NOT EXISTS msg_property_new_uuid_create_time ON msg_property_new(");
        sb.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.key);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(DBMsgPropertyColumn.COLUMN_CREATE_TIME.key);
        sb.append(")");
        return new String[]{StringBuilderCache.release(sb)};
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final int LJJIJLIJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = 0;
        ICursor iCursorRawQuery = null;
        try {
            iCursorRawQuery = getIMDBProxy().rawQuery("SELECT COUNT(*) FROM msg_property_new", null);
            if (iCursorRawQuery != null && iCursorRawQuery.moveToFirst()) {
                i = iCursorRawQuery.getInt(0);
            }
        } finally {
            try {
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                getReportManager().reportDBCost("IMMsgPropertyDao.getMsgPropertyCount()", jCurrentTimeMillis);
                return i;
            } catch (Throwable th) {
            }
        }
        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
        getReportManager().reportDBCost("IMMsgPropertyDao.getMsgPropertyCount()", jCurrentTimeMillis);
        return i;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS msg_property_new(");
        for (DBMsgPropertyColumn dBMsgPropertyColumn : DBMsgPropertyColumn.values()) {
            sb.append(dBMsgPropertyColumn.key);
            sb.append(" ");
            sb.append(dBMsgPropertyColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("PRIMARY KEY(");
        sb.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.key);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(DBMsgPropertyColumn.COLUMN_KEY.key);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.key);
        sb.append("));");
        return sb.toString();
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final TableSchema getTableSchema() {
        HashMap map = new HashMap();
        for (DBMsgPropertyColumn dBMsgPropertyColumn : DBMsgPropertyColumn.values()) {
            String str = dBMsgPropertyColumn.key;
            map.put(str, new ColumnSchema(str, "msg_property_new", dBMsgPropertyColumn.type));
        }
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(DBMsgPropertyColumn.COLUMN_MSG_UUID.key);
        arrayList.add(DBMsgPropertyColumn.COLUMN_CREATE_TIME.key);
        map2.put("msg_property_new_uuid_create_time", new IndexSchema("msg_property_new_uuid_create_time", "msg_property_new", arrayList));
        return new TableSchema("msg_property_new", map, map2, Collections.emptyMap(), getCreator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final List<String> getUuidList() throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        CursorImpl cursorImpl = 0;
        try {
            try {
                DBMsgPropertyColumn dBMsgPropertyColumn = DBMsgPropertyColumn.COLUMN_MSG_UUID;
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C("SELECT rowId,", dBMsgPropertyColumn.key, " FROM msg_property_new"), null);
                if (iCursorRawQuery != null) {
                    try {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBMsgPropertyColumn.key);
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(iCursorRawQuery.getString(columnIndex));
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm1", "guuli", "java/lang/Exception", ProfileManager.VERSION);
                        loge(" getUuidList ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        return null;
                    }
                }
                getReportManager().reportDBCost("IMMsgPropertyDao.getUuidList()", jCurrentTimeMillis);
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorImpl = " FROM msg_property_new";
                getIMDbHelperMultiInstanceExt().close(cursorImpl);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDbHelperMultiInstanceExt().close(cursorImpl);
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00e8: MOVE (r2 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:393448), block:B:31:0x00e8 */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final Collection<ModifyMsgPropertyMsg> collectResendProperties() throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor;
        LocalPropertyItem localPropertyItemY3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        logDbFlow("collectResendProperties");
        ICursor iCursor2 = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C("select p.*, m.", IMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.key, " from msg_property_new p left join msg m on p.", DBMsgPropertyColumn.COLUMN_MSG_UUID.key, "=m.", IMMsgDao.DBMsgColumn.COLUMN_MSG_ID.key, " where p.", DBMsgPropertyColumn.COLUMN_STATUS.key, " in (3)"), null);
                try {
                    HashMap map = new HashMap();
                    while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                        long j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(IMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.key));
                        if (j > 0 && (localPropertyItemY3 = y3(iCursorRawQuery)) != null && !TextUtils.isEmpty(localPropertyItemY3.msgUuid)) {
                            ModifyMsgPropertyMsg modifyMsgPropertyMsg = (ModifyMsgPropertyMsg) map.get(localPropertyItemY3.msgUuid);
                            if (modifyMsgPropertyMsg == null) {
                                Conversation conversation = getConversationListModel().getConversation(localPropertyItemY3.conversationId);
                                if (conversation != null) {
                                    modifyMsgPropertyMsg = new ModifyMsgPropertyMsg();
                                    modifyMsgPropertyMsg.setClientMessageId(localPropertyItemY3.msgUuid);
                                    modifyMsgPropertyMsg.setServerMessageId(j);
                                    modifyMsgPropertyMsg.setConversationId(conversation.getConversationId());
                                    modifyMsgPropertyMsg.setConversationShortId(conversation.getConversationShortId());
                                    modifyMsgPropertyMsg.setConversationType(conversation.getConversationType());
                                    modifyMsgPropertyMsg.setTicket(conversation.getTicket());
                                    modifyMsgPropertyMsg.setInboxType(conversation.getInboxType());
                                    map.put(localPropertyItemY3.msgUuid, modifyMsgPropertyMsg);
                                }
                            }
                            modifyMsgPropertyMsg.addPropertyContent(localPropertyItemY3);
                        }
                    }
                    getReportManager().reportDBCost("IMMsgPropertyDao.collectResendProperties()", jCurrentTimeMillis);
                    Collection<ModifyMsgPropertyMsg> collectionValues = map.values();
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    return collectionValues;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm1", "col1res42pro10", "java/lang/Exception", ProfileManager.VERSION);
                    loge("collectResendProperties", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                iCursor2 = iCursor;
                getIMDbHelperMultiInstanceExt().close(iCursor2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDbHelperMultiInstanceExt().close(iCursor2);
            throw th;
        }
    }

    public IMMsgPropertyDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final void deleteConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(str)) {
            IMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=?");
            iMDBProxy.delete("msg_property_new", StringBuilderCache.release(sb), new String[]{str});
            getReportManager().reportDBCost("IMMsgPropertyDao.deleteConversation(String)", jCurrentTimeMillis);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final Map<String, Map<String, List<LocalPropertyItem>>> getMessagePropertiesMap(List<String> list) {
        int i;
        int i2;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            HashMap map = new HashMap();
            int i3 = size / LivePhotoEditExperiments.DEFAULT;
            if (size % LivePhotoEditExperiments.DEFAULT == 0) {
                i = 0;
            } else {
                i = 1;
            }
            int i4 = i3 + i;
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = i5 * LivePhotoEditExperiments.DEFAULT;
                if (i5 == i4 - 1) {
                    i2 = size;
                } else {
                    i2 = (i5 + 1) * LivePhotoEditExperiments.DEFAULT;
                }
                map.putAll(getMessagePropertiesMapInner(list.subList(i6, i2)));
            }
            return map;
        }
        return null;
    }

    public final ContentValues A3(LocalPropertyItem localPropertyItem) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgPropertyColumn.COLUMN_MSG_UUID.key, localPropertyItem.msgUuid);
        contentValues.put(DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.key, localPropertyItem.conversationId);
        contentValues.put(DBMsgPropertyColumn.COLUMN_KEY.key, localPropertyItem.key);
        contentValues.put(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.key, localPropertyItem.idempotent_id);
        contentValues.put(DBMsgPropertyColumn.COLUMN_SENDER.key, localPropertyItem.uid);
        contentValues.put(DBMsgPropertyColumn.COLUMN_SENDER_SEC.key, localPropertyItem.sec_uid);
        contentValues.put(DBMsgPropertyColumn.COLUMN_CREATE_TIME.key, localPropertyItem.create_time);
        contentValues.put(DBMsgPropertyColumn.COLUMN_VALUE.key, localPropertyItem.value);
        contentValues.put(DBMsgPropertyColumn.COLUMN_DELETED.key, Integer.valueOf(localPropertyItem.deleted));
        contentValues.put(DBMsgPropertyColumn.COLUMN_VERSION.key, Long.valueOf(localPropertyItem.version));
        contentValues.put(DBMsgPropertyColumn.COLUMN_STATUS.key, Integer.valueOf(localPropertyItem.status));
        return contentValues;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final Map<String, Map<String, List<LocalPropertyItem>>> getMessagePropertiesMapInner(List<String> list) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        ICursor iCursor = null;
        try {
            String strC = O.C("select * from msg_property_new where ", DBMsgPropertyColumn.COLUMN_MSG_UUID.key, " in (");
            for (int i = 0; i < list.size(); i++) {
                new StringBuilder();
                strC = O.C(strC, "?");
                if (i != list.size() - 1) {
                    new StringBuilder();
                    strC = O.C(strC, Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            new StringBuilder();
            String strC2 = O.C(strC, ")");
            new StringBuilder();
            iCursorRawQuery = getIMDBProxy().rawQuery(O.C(strC2, " order by ", DBMsgPropertyColumn.COLUMN_MSG_UUID.key, " asc, ", DBMsgPropertyColumn.COLUMN_CREATE_TIME.key, " asc"), (String[]) list.toArray(new String[0]));
        } catch (Exception e) {
            e = e;
            iCursorRawQuery = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            List<LocalPropertyItem> listZ3 = z3(iCursorRawQuery);
            if (listZ3 != null) {
                Iterator it = ((ArrayList) listZ3).iterator();
                while (it.hasNext()) {
                    LocalPropertyItem localPropertyItem = (LocalPropertyItem) it.next();
                    if (localPropertyItem != null && localPropertyItem.deleted != 1) {
                        Map map2 = (Map) map.get(localPropertyItem.msgUuid);
                        if (map2 == null) {
                            map2 = new HashMap();
                            map.put(localPropertyItem.msgUuid, map2);
                        }
                        List arrayList = (List) map2.get(localPropertyItem.key);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            map2.put(localPropertyItem.key, arrayList);
                        }
                        arrayList.add(localPropertyItem);
                    }
                }
            }
            getReportManager().reportDBCost("IMMsgPropertyDao.getMessagePropertiesMapInner(List)", jCurrentTimeMillis);
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            return map;
        } catch (Exception e2) {
            e = e2;
            try {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm1", "gmepro10mainn", "java/lang/Exception", ProfileManager.VERSION);
                loge("getMessageProperties", e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                return null;
            } catch (Throwable th2) {
                th = th2;
                iCursor = iCursorRawQuery;
                getIMDbHelperMultiInstanceExt().close(iCursor);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            iCursor = iCursorRawQuery;
            getIMDbHelperMultiInstanceExt().close(iCursor);
            throw th;
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final void injectMessageProperties(Message message) throws Throwable {
        ICursor iCursorRawQuery;
        if (message != null) {
            String uuid = message.getUuid();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ICursor iCursor = null;
            HashMap map = null;
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from msg_property_new where ");
                sb.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.key);
                sb.append("=? order by ");
                sb.append(DBMsgPropertyColumn.COLUMN_CREATE_TIME.key);
                sb.append(" asc");
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[]{uuid});
                HashMap map2 = null;
                if (iCursorRawQuery != null) {
                    while (iCursorRawQuery.moveToNext()) {
                        try {
                            try {
                                LocalPropertyItem localPropertyItemY3 = y3(iCursorRawQuery);
                                if (localPropertyItemY3 != null && localPropertyItemY3.deleted != 1) {
                                    if (map2 == null) {
                                        map2 = new HashMap();
                                    }
                                    List arrayList = (List) map2.get(localPropertyItemY3.key);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        map2.put(localPropertyItemY3.key, arrayList);
                                    }
                                    arrayList.add(localPropertyItemY3);
                                }
                            } catch (Exception e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm1", "gmepro10", "java/lang/Exception", ProfileManager.VERSION);
                                loge("getMessageProperties", e);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                IMMonitor.LIZLLL(this.imSdkContext, e);
                                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                                message.setPropertyItemListMap(map);
                            }
                        } catch (Throwable th) {
                            th = th;
                            iCursor = iCursorRawQuery;
                            getIMDbHelperMultiInstanceExt().close(iCursor);
                            throw th;
                        }
                    }
                }
                getReportManager().reportDBCost("IMMsgPropertyDao.getMessageProperties(String)", jCurrentTimeMillis);
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                map = map2;
            } catch (Exception e2) {
                e = e2;
                iCursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
                getIMDbHelperMultiInstanceExt().close(iCursor);
                throw th;
            }
            message.setPropertyItemListMap(map);
        }
    }

    public final LocalPropertyItem y3(ICursor iCursor) {
        LocalPropertyItem localPropertyItem = new LocalPropertyItem();
        localPropertyItem.msgUuid = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_MSG_UUID.key));
        localPropertyItem.conversationId = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.key));
        localPropertyItem.uid = Long.valueOf(iCursor.getLong(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_SENDER.key)));
        localPropertyItem.sec_uid = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_SENDER_SEC.key));
        localPropertyItem.create_time = Long.valueOf(iCursor.getLong(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_CREATE_TIME.key)));
        localPropertyItem.idempotent_id = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.key));
        localPropertyItem.key = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_KEY.key));
        localPropertyItem.value = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_VALUE.key));
        localPropertyItem.version = iCursor.getLong(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_VERSION.key));
        localPropertyItem.status = iCursor.getInt(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_STATUS.key));
        localPropertyItem.deleted = iCursor.getInt(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_DELETED.key));
        return localPropertyItem;
    }

    public final List<LocalPropertyItem> z3(ICursor iCursor) {
        if (iCursor == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int columnIndex = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_MSG_UUID.key);
        int columnIndex2 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.key);
        int columnIndex3 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_SENDER.key);
        int columnIndex4 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_SENDER_SEC.key);
        int columnIndex5 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_CREATE_TIME.key);
        int columnIndex6 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.key);
        int columnIndex7 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_KEY.key);
        int columnIndex8 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_VALUE.key);
        int columnIndex9 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_VERSION.key);
        int columnIndex10 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_STATUS.key);
        int columnIndex11 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_DELETED.key);
        while (iCursor.moveToNext()) {
            LocalPropertyItem localPropertyItem = new LocalPropertyItem();
            localPropertyItem.msgUuid = iCursor.getString(columnIndex);
            localPropertyItem.conversationId = iCursor.getString(columnIndex2);
            localPropertyItem.uid = Long.valueOf(iCursor.getLong(columnIndex3));
            localPropertyItem.sec_uid = iCursor.getString(columnIndex4);
            localPropertyItem.create_time = Long.valueOf(iCursor.getLong(columnIndex5));
            localPropertyItem.idempotent_id = iCursor.getString(columnIndex6);
            localPropertyItem.key = iCursor.getString(columnIndex7);
            localPropertyItem.value = iCursor.getString(columnIndex8);
            localPropertyItem.version = iCursor.getLong(columnIndex9);
            localPropertyItem.status = iCursor.getInt(columnIndex10);
            localPropertyItem.deleted = iCursor.getInt(columnIndex11);
            arrayList.add(localPropertyItem);
        }
        return arrayList;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final void updateMessageProperty(Message message) throws Throwable {
        ISQLiteStatement iSQLiteStatement;
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        ISQLiteStatement iSQLiteStatementCompileStatement;
        List<LocalPropertyItem> value;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (message != null && !TextUtils.isEmpty(message.getUuid())) {
            ReportManager reportManager = null;
            reportManager = null;
            reportManager = null;
            ISQLiteDatabase iSQLiteDatabase = null;
            boolean z = false;
            try {
                try {
                    iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMMsgPropertyDao .updateMessageProperty");
                    try {
                        String str = DBMsgPropertyColumn.COLUMN_MSG_UUID.key;
                        String uuid = message.getUuid();
                        DBMsgPropertyColumn dBMsgPropertyColumn = DBMsgPropertyColumn.COLUMN_STATUS;
                        getIMDBProxy().execSQL(O.C("delete from msg_property_new where ", str, "='", uuid, "' and ", dBMsgPropertyColumn.key, "<>1 and ", dBMsgPropertyColumn.key, "<>4 and ", dBMsgPropertyColumn.key, "<>3"));
                        iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(O.C("insert or ignore into msg_property_new values(", getIMDbHelperMultiInstanceExt().getBinderContent(DBMsgPropertyColumn.values().length), ")"));
                    } catch (Exception e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
                    if (propertyItemListMap != null && !propertyItemListMap.isEmpty()) {
                        for (Map.Entry<String, List<LocalPropertyItem>> entry : propertyItemListMap.entrySet()) {
                            String key = entry.getKey();
                            if (key != null && (value = entry.getValue()) != null) {
                                for (LocalPropertyItem localPropertyItem : value) {
                                    if (localPropertyItem != null) {
                                        localPropertyItem.msgUuid = message.getUuid();
                                        localPropertyItem.conversationId = message.getConversationId();
                                        localPropertyItem.key = key;
                                        if (getIMClient().getOptions().optOfflineMsgPullCost) {
                                            getIMDBProxy().insert("msg_property_new", null, A3(localPropertyItem));
                                        } else {
                                            x3(iSQLiteStatementCompileStatement, localPropertyItem);
                                            iSQLiteStatementCompileStatement.executeInsert();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    injectMessageProperties(message);
                    z = true;
                    reportManager = getReportManager();
                    reportManager.reportDBCost("IMMsgPropertyDao.updateMessageProperty(Message)", jCurrentTimeMillis);
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgPropertyDao .updateMessageProperty", true);
                } catch (Exception e2) {
                    e = e2;
                    reportManager = iSQLiteStatementCompileStatement;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm1", "umepro1", "java/lang/Exception", ProfileManager.VERSION);
                    loge("updateMessageProperty", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgPropertyDao .updateMessageProperty", z);
                    iSQLiteStatementCompileStatement = reportManager;
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
                } catch (Throwable th2) {
                    th = th2;
                    reportManager = iSQLiteStatementCompileStatement;
                    iSQLiteStatement = reportManager;
                    iSQLiteDatabase = iSQLiteDatabaseStartTransaction;
                    getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMMsgPropertyDao .updateMessageProperty", z);
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                iSQLiteDatabaseStartTransaction = null;
            } catch (Throwable th3) {
                th = th3;
                iSQLiteStatement = null;
                getIMDBProxy().endTransaction2(iSQLiteDatabase, "IMMsgPropertyDao .updateMessageProperty", z);
                getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                throw th;
            }
            getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
        }
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x010f: MOVE (r5 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:17236239), block:B:28:0x010e */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final void updatePropertySending(LocalPropertyItem localPropertyItem) throws Throwable {
        ISQLiteStatement iSQLiteStatement;
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        ISQLiteDatabase iSQLiteDatabase;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (localPropertyItem != null && !TextUtils.isEmpty(localPropertyItem.msgUuid)) {
            logDbFlow("updatePropertySending");
            localPropertyItem.status = 1;
            ISQLiteDatabase iSQLiteDatabase2 = null;
            iSQLiteStatementCompileStatement = null;
            ISQLiteStatement iSQLiteStatementCompileStatement = null;
            try {
                try {
                    iSQLiteDatabaseStartTransaction = getIMDBProxy().startTransaction("IMMsgPropertyDao .updatePropertySending");
                    try {
                        LocalPropertyItem localPropertyItemB3 = B3(localPropertyItem.msgUuid, localPropertyItem.key, localPropertyItem.idempotent_id);
                        if (localPropertyItemB3 == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("insert or ignore into msg_property_new values(");
                            sb.append(getIMDbHelperMultiInstanceExt().getBinderContent(DBMsgPropertyColumn.values().length));
                            sb.append(")");
                            iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(StringBuilderCache.release(sb));
                            x3(iSQLiteStatementCompileStatement, localPropertyItem);
                            iSQLiteStatementCompileStatement.executeInsert();
                        } else {
                            int i = localPropertyItemB3.status;
                            if (i == 1 || i == 4) {
                                localPropertyItem.status = 4;
                            }
                            ContentValues contentValues = new ContentValues();
                            contentValues.put(DBMsgPropertyColumn.COLUMN_SENDER.key, localPropertyItem.uid);
                            contentValues.put(DBMsgPropertyColumn.COLUMN_SENDER_SEC.key, localPropertyItem.sec_uid);
                            contentValues.put(DBMsgPropertyColumn.COLUMN_VALUE.key, localPropertyItem.value);
                            contentValues.put(DBMsgPropertyColumn.COLUMN_DELETED.key, Integer.valueOf(localPropertyItem.deleted));
                            contentValues.put(DBMsgPropertyColumn.COLUMN_VERSION.key, Long.valueOf(localPropertyItem.version));
                            contentValues.put(DBMsgPropertyColumn.COLUMN_STATUS.key, Integer.valueOf(localPropertyItem.status));
                            getIMDBProxy().update("msg_property_new", contentValues, C3(), new String[]{localPropertyItem.msgUuid, localPropertyItem.key, localPropertyItem.idempotent_id});
                        }
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgPropertyDao .updatePropertySending", true);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm1", "upro1sen3", "java/lang/Exception", ProfileManager.VERSION);
                        loge("updatePropertySending", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        IMMonitor.LIZLLL(this.imSdkContext, e);
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgPropertyDao .updatePropertySending", false);
                        getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
                        getReportManager().reportDBCost("IMMsgPropertyDao.updatePropertySending(LocalPropertyItem)", jCurrentTimeMillis);
                    }
                } catch (Throwable th) {
                    th = th;
                    iSQLiteStatement = null;
                    iSQLiteDatabase2 = iSQLiteDatabase;
                    getIMDBProxy().endTransaction2(iSQLiteDatabase2, "IMMsgPropertyDao .updatePropertySending", false);
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                iSQLiteDatabaseStartTransaction = null;
            } catch (Throwable th2) {
                th = th2;
                iSQLiteStatement = null;
                getIMDBProxy().endTransaction2(iSQLiteDatabase2, "IMMsgPropertyDao .updatePropertySending", false);
                getIMDbHelperMultiInstanceExt().close(iSQLiteStatement);
                throw th;
            }
            getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
            getReportManager().reportDBCost("IMMsgPropertyDao.updatePropertySending(LocalPropertyItem)", jCurrentTimeMillis);
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final LocalPropertyItem updateSendingProperty(LocalPropertyItem localPropertyItem, boolean z) throws Throwable {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (localPropertyItem == null) {
            return null;
        }
        logDbFlow("updateSendingProperty");
        LocalPropertyItem localPropertyItemB3 = B3(localPropertyItem.msgUuid, localPropertyItem.key, localPropertyItem.idempotent_id);
        if (localPropertyItemB3 == null) {
            return null;
        }
        if (localPropertyItemB3.status != 4) {
            localPropertyItemB3 = null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            String str = DBMsgPropertyColumn.COLUMN_STATUS.key;
            if (z) {
                i = 2;
            } else {
                i = 3;
            }
            contentValues.put(str, Integer.valueOf(i));
            getIMDBProxy().update("msg_property_new", contentValues, C3(), new String[]{localPropertyItem.msgUuid, localPropertyItem.key, localPropertyItem.idempotent_id});
            getReportManager().reportDBCost("IMMsgPropertyDao.updateSendingProperty(LocalPropertyItem,Boolean)", jCurrentTimeMillis);
            return localPropertyItemB3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm1", "usen3pro1", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateSendingProperty", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IMMonitor.LIZLLL(this.imSdkContext, e);
            return null;
        }
    }

    public final void x3(ISQLiteStatement iSQLiteStatement, LocalPropertyItem localPropertyItem) {
        if (iSQLiteStatement != null && localPropertyItem != null && !TextUtils.isEmpty(localPropertyItem.msgUuid)) {
            iSQLiteStatement.bindString(DBMsgPropertyColumn.COLUMN_MSG_UUID.ordinal() + 1, getCommonUtil().getSafeString(localPropertyItem.msgUuid));
            iSQLiteStatement.bindString(DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.ordinal() + 1, getCommonUtil().getSafeString(localPropertyItem.conversationId));
            iSQLiteStatement.bindString(DBMsgPropertyColumn.COLUMN_KEY.ordinal() + 1, getCommonUtil().getSafeString(localPropertyItem.key));
            iSQLiteStatement.bindString(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.ordinal() + 1, getCommonUtil().getSafeString(localPropertyItem.idempotent_id));
            iSQLiteStatement.bindLong(DBMsgPropertyColumn.COLUMN_SENDER.ordinal() + 1, localPropertyItem.uid.longValue());
            iSQLiteStatement.bindString(DBMsgPropertyColumn.COLUMN_SENDER_SEC.ordinal() + 1, getCommonUtil().getSafeString(localPropertyItem.sec_uid));
            iSQLiteStatement.bindLong(DBMsgPropertyColumn.COLUMN_CREATE_TIME.ordinal() + 1, localPropertyItem.create_time.longValue());
            iSQLiteStatement.bindString(DBMsgPropertyColumn.COLUMN_VALUE.ordinal() + 1, getCommonUtil().getSafeString(localPropertyItem.value));
            iSQLiteStatement.bindLong(DBMsgPropertyColumn.COLUMN_DELETED.ordinal() + 1, localPropertyItem.deleted);
            iSQLiteStatement.bindLong(DBMsgPropertyColumn.COLUMN_VERSION.ordinal() + 1, localPropertyItem.version);
            iSQLiteStatement.bindLong(DBMsgPropertyColumn.COLUMN_STATUS.ordinal() + 1, localPropertyItem.status);
        }
    }

    public final LocalPropertyItem B3(String str, String str2, String str3) throws Throwable {
        ICursor iCursorRawQuery;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ICursor iCursor = null;
        localPropertyItemY3 = null;
        localPropertyItemY3 = null;
        localPropertyItemY3 = null;
        LocalPropertyItem localPropertyItemY3 = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                IMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from msg_property_new where ");
                sb.append(C3());
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, str2, str3});
            } catch (Exception e) {
                e = e;
                iCursorRawQuery = null;
            } catch (Throwable th) {
                th = th;
                getIMDbHelperMultiInstanceExt().close(iCursor);
                throw th;
            }
            if (iCursorRawQuery != null) {
                try {
                    if (iCursorRawQuery.moveToNext()) {
                        localPropertyItemY3 = y3(iCursorRawQuery);
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.imm1", "gmepro1", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getMessageProperty", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IMMonitor.LIZLLL(this.imSdkContext, e);
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    getReportManager().reportDBCost("IMMsgPropertyDao.getMessageProperty(String,String,String)", jCurrentTimeMillis);
                    return localPropertyItemY3;
                }
            }
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            getReportManager().reportDBCost("IMMsgPropertyDao.getMessageProperty(String,String,String)", jCurrentTimeMillis);
            return localPropertyItemY3;
        } catch (Throwable th2) {
            th = th2;
            iCursor = iCursorRawQuery;
        }
    }

    public enum DBMsgPropertyColumn implements MarkDb {
        COLUMN_MSG_UUID("msg_uuid", "TEXT"),
        COLUMN_CONVERSATION_ID("conversation_id", "TEXT NOT NULL"),
        COLUMN_KEY("key", "TEXT"),
        COLUMN_IDEMPOTENT_ID("idempotent_id", "TEXT"),
        COLUMN_SENDER("sender", "INTEGER"),
        COLUMN_SENDER_SEC("sender_sec", "TEXT"),
        COLUMN_CREATE_TIME("create_time", "INTEGER"),
        COLUMN_VALUE("value", "TEXT"),
        COLUMN_DELETED("deleted", "INTEGER"),
        COLUMN_VERSION("version", "INTEGER"),
        COLUMN_STATUS("status", "INTEGER");

        public final String key;
        public final String type;

        DBMsgPropertyColumn(String str, String str2) {
            this.key = str;
            this.type = str2;
        }
    }
}
