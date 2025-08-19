package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao.IMMsgDao;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class IMMsgPropertyDao extends AbsDaoProvider implements IIMMsgPropertyDao {
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final int LJJIJLIJ() {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final String[] getIndexCreator() {
        return new String[0];
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final /* synthetic */ TableSchema getTableSchema() {
        return IIMMsgPropertyDao.CC.$default$getTableSchema(this);
    }

    public final String w3() {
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
    public final List<String> getUuidList() {
        ICursor iCursorRawQuery;
        ArrayList arrayList = new ArrayList();
        ICursor iCursor = null;
        try {
            DBMsgPropertyColumn dBMsgPropertyColumn = DBMsgPropertyColumn.COLUMN_MSG_UUID;
            iCursorRawQuery = getIMDBProxy().rawQuery(O.C("SELECT rowId,", dBMsgPropertyColumn.key, " FROM msg_property_new"), null);
            if (iCursorRawQuery != null) {
                try {
                    try {
                        int columnIndex = iCursorRawQuery.getColumnIndex(dBMsgPropertyColumn.key);
                        while (iCursorRawQuery.moveToNext()) {
                            arrayList.add(iCursorRawQuery.getString(columnIndex));
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm1", "guuli", "java/lang/Exception", ProfileManager.VERSION);
                        loge(" getUuidList ", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDbHelperMultiInstanceExt().close(iCursor);
                    throw th;
                }
            }
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            return arrayList;
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            getIMDbHelperMultiInstanceExt().close(iCursor);
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00e1: MOVE (r2 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:393441), block:B:31:0x00e1 */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final Collection<ModifyMsgPropertyMsg> collectResendProperties() throws Throwable {
        ICursor iCursorRawQuery;
        ICursor iCursor;
        LocalPropertyItem localPropertyItemS3;
        logDbFlow("collectResendProperties");
        ICursor iCursor2 = null;
        try {
            try {
                iCursorRawQuery = getIMDBProxy().rawQuery(O.C("select p.*, m.", IMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.key, " from msg_property_new p left join msg m on p.", DBMsgPropertyColumn.COLUMN_MSG_UUID.key, "=m.", IMMsgDao.DBMsgColumn.COLUMN_MSG_ID.key, " where p.", DBMsgPropertyColumn.COLUMN_STATUS.key, " in (3)"), null);
                try {
                    HashMap map = new HashMap();
                    while (iCursorRawQuery != null && iCursorRawQuery.moveToNext()) {
                        long j = iCursorRawQuery.getLong(iCursorRawQuery.getColumnIndex(IMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.key));
                        if (j > 0 && (localPropertyItemS3 = s3(iCursorRawQuery)) != null && !TextUtils.isEmpty(localPropertyItemS3.msgUuid)) {
                            ModifyMsgPropertyMsg modifyMsgPropertyMsg = (ModifyMsgPropertyMsg) map.get(localPropertyItemS3.msgUuid);
                            if (modifyMsgPropertyMsg == null) {
                                Conversation conversation = getConversationListModel().getConversation(localPropertyItemS3.conversationId);
                                if (conversation != null) {
                                    modifyMsgPropertyMsg = new ModifyMsgPropertyMsg();
                                    modifyMsgPropertyMsg.setClientMessageId(localPropertyItemS3.msgUuid);
                                    modifyMsgPropertyMsg.setServerMessageId(j);
                                    modifyMsgPropertyMsg.setConversationId(conversation.getConversationId());
                                    modifyMsgPropertyMsg.setConversationShortId(conversation.getConversationShortId());
                                    modifyMsgPropertyMsg.setConversationType(conversation.getConversationType());
                                    modifyMsgPropertyMsg.setTicket(conversation.getTicket());
                                    modifyMsgPropertyMsg.setInboxType(conversation.getInboxType());
                                    map.put(localPropertyItemS3.msgUuid, modifyMsgPropertyMsg);
                                }
                            }
                            modifyMsgPropertyMsg.addPropertyContent(localPropertyItemS3);
                        }
                    }
                    Collection<ModifyMsgPropertyMsg> collectionValues = map.values();
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    return collectionValues;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm1", "col1res42pro10", "java/lang/Exception", ProfileManager.VERSION);
                    loge("collectResendProperties", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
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

    public IMMsgPropertyDao(IIMSdkClientInternal iIMSdkClientInternal) {
        super(iIMSdkClientInternal);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final void deleteConversation(String str) {
        if (!TextUtils.isEmpty(str)) {
            IIMDBProxy iMDBProxy = getIMDBProxy();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.key);
            sb.append("=?");
            iMDBProxy.delete("msg_property_new", StringBuilderCache.release(sb), new String[]{str});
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

    public final ContentValues u3(LocalPropertyItem localPropertyItem) {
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
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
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
            iCursorRawQuery = getIMDBProxy().rawQuery(O.C(strC2, " order by ", DBMsgPropertyColumn.COLUMN_CREATE_TIME.key, " asc"), (String[]) list.toArray(new String[0]));
            try {
                List<LocalPropertyItem> listT3 = t3(iCursorRawQuery);
                if (listT3 != null) {
                    Iterator it = ((ArrayList) listT3).iterator();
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
                getReportManager().reportDBCost("getMessagePropertiesMap", jCurrentTimeMillis);
                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                return map;
            } catch (Exception e) {
                e = e;
                try {
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm1", "gmepro10mainn", "java/lang/Exception", ProfileManager.VERSION);
                    loge("getMessageProperties", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    return null;
                } catch (Throwable th) {
                    th = th;
                    iCursor = iCursorRawQuery;
                    getIMDbHelperMultiInstanceExt().close(iCursor);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                iCursor = iCursorRawQuery;
                getIMDbHelperMultiInstanceExt().close(iCursor);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            iCursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00a3: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:17170595), block:B:26:0x00a3 */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final void injectMessageProperties(Message message) {
        ICursor iCursorRawQuery;
        ICursor iCursor;
        if (message != null) {
            String uuid = message.getUuid();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ICursor iCursor2 = null;
            HashMap map = null;
            try {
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
                                LocalPropertyItem localPropertyItemS3 = s3(iCursorRawQuery);
                                if (localPropertyItemS3 != null && localPropertyItemS3.deleted != 1) {
                                    if (map2 == null) {
                                        map2 = new HashMap();
                                    }
                                    List arrayList = (List) map2.get(localPropertyItemS3.key);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        map2.put(localPropertyItemS3.key, arrayList);
                                    }
                                    arrayList.add(localPropertyItemS3);
                                }
                            } catch (Exception e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm1", "gmepro10", "java/lang/Exception", ProfileManager.VERSION);
                                loge("getMessageProperties", e);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                getIMMonitor().monitorException2(getSdkContext(), e);
                                getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                                message.setPropertyItemListMap(map);
                            }
                        }
                    }
                    getReportManager().reportDBCost("getMessageProperties", jCurrentTimeMillis);
                    getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                    map = map2;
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
            message.setPropertyItemListMap(map);
        }
    }

    public final LocalPropertyItem s3(ICursor iCursor) {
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

    public final List<LocalPropertyItem> t3(ICursor iCursor) {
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
    public final void updateMessageProperty(Message message) {
        ISQLiteStatement iSQLiteStatement;
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        ISQLiteStatement iSQLiteStatementCompileStatement;
        List<LocalPropertyItem> value;
        if (message != null && !TextUtils.isEmpty(message.getUuid())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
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
                                        if (getOptions().optOfflineMsgPullCost) {
                                            getIMDBProxy().insert("msg_property_new", null, u3(localPropertyItem));
                                        } else {
                                            r3(iSQLiteStatementCompileStatement, localPropertyItem);
                                            iSQLiteStatementCompileStatement.executeInsert();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    injectMessageProperties(message);
                    z = true;
                    getReportManager().reportDBCost("updateMessageProperty", jCurrentTimeMillis);
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgPropertyDao .updateMessageProperty", true);
                } catch (Exception e2) {
                    e = e2;
                    iSQLiteDatabase = iSQLiteStatementCompileStatement;
                    CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm1", "umepro1", "java/lang/Exception", ProfileManager.VERSION);
                    loge("updateMessageProperty", e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    getIMMonitor().monitorException2(getSdkContext(), e);
                    getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgPropertyDao .updateMessageProperty", z);
                    iSQLiteStatementCompileStatement = iSQLiteDatabase;
                    getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
                } catch (Throwable th2) {
                    th = th2;
                    iSQLiteDatabase = iSQLiteStatementCompileStatement;
                    iSQLiteStatement = iSQLiteDatabase;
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

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0106: MOVE (r3 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:17236230), block:B:28:0x0105 */
    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final void updatePropertySending(LocalPropertyItem localPropertyItem) throws Throwable {
        ISQLiteStatement iSQLiteStatement;
        ISQLiteDatabase iSQLiteDatabaseStartTransaction;
        ISQLiteDatabase iSQLiteDatabase;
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
                        LocalPropertyItem localPropertyItemV3 = v3(localPropertyItem.msgUuid, localPropertyItem.key, localPropertyItem.idempotent_id);
                        if (localPropertyItemV3 == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("insert or ignore into msg_property_new values(");
                            sb.append(getIMDbHelperMultiInstanceExt().getBinderContent(DBMsgPropertyColumn.values().length));
                            sb.append(")");
                            iSQLiteStatementCompileStatement = getIMDBProxy().compileStatement(StringBuilderCache.release(sb));
                            r3(iSQLiteStatementCompileStatement, localPropertyItem);
                            iSQLiteStatementCompileStatement.executeInsert();
                        } else {
                            int i = localPropertyItemV3.status;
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
                            getIMDBProxy().update("msg_property_new", contentValues, w3(), new String[]{localPropertyItem.msgUuid, localPropertyItem.key, localPropertyItem.idempotent_id});
                        }
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgPropertyDao .updatePropertySending", true);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm1", "upro1sen3", "java/lang/Exception", ProfileManager.VERSION);
                        loge("updatePropertySending", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDBProxy().endTransaction2(iSQLiteDatabaseStartTransaction, "IMMsgPropertyDao .updatePropertySending", false);
                        getIMDbHelperMultiInstanceExt().close(iSQLiteStatementCompileStatement);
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
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMMsgPropertyDao
    public final LocalPropertyItem updateSendingProperty(LocalPropertyItem localPropertyItem, boolean z) throws Throwable {
        int i;
        if (localPropertyItem == null) {
            return null;
        }
        logDbFlow("updateSendingProperty");
        LocalPropertyItem localPropertyItemV3 = v3(localPropertyItem.msgUuid, localPropertyItem.key, localPropertyItem.idempotent_id);
        if (localPropertyItemV3 == null) {
            return null;
        }
        if (localPropertyItemV3.status != 4) {
            localPropertyItemV3 = null;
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
            getIMDBProxy().update("msg_property_new", contentValues, w3(), new String[]{localPropertyItem.msgUuid, localPropertyItem.key, localPropertyItem.idempotent_id});
            return localPropertyItemV3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm1", "usen3pro1", "java/lang/Exception", ProfileManager.VERSION);
            loge("updateSendingProperty", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            getIMMonitor().monitorException2(getSdkContext(), e);
            return null;
        }
    }

    public final void r3(ISQLiteStatement iSQLiteStatement, LocalPropertyItem localPropertyItem) {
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

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0071: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:50659441), block:B:22:0x0071 */
    public final LocalPropertyItem v3(String str, String str2, String str3) throws Throwable {
        ICursor iCursor;
        ICursor iCursorRawQuery;
        ICursor iCursor2 = null;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                IIMDBProxy iMDBProxy = getIMDBProxy();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from msg_property_new where ");
                sb.append(w3());
                iCursorRawQuery = iMDBProxy.rawQuery(StringBuilderCache.release(sb), new String[]{str, str2, str3});
                if (iCursorRawQuery != null) {
                    try {
                        if (iCursorRawQuery.moveToNext()) {
                            LocalPropertyItem localPropertyItemS3 = s3(iCursorRawQuery);
                            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                            return localPropertyItemS3;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.imm1", "gmepro1", "java/lang/Exception", ProfileManager.VERSION);
                        loge("getMessageProperty", e);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        getIMMonitor().monitorException2(getSdkContext(), e);
                        getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
                        return null;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                iCursorRawQuery = null;
            } catch (Throwable th) {
                th = th;
                getIMDbHelperMultiInstanceExt().close(iCursor2);
                throw th;
            }
            getIMDbHelperMultiInstanceExt().close(iCursorRawQuery);
            return null;
        } catch (Throwable th2) {
            th = th2;
            iCursor2 = iCursor;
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
