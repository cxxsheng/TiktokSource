package com.bytedance.im.core.internal.db.splitdb.dao;

import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDbIMMsgPropertyDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBMsgPropertyColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBMsgPropertyColumn[] $VALUES;
        public static final DBMsgPropertyColumn COLUMN_CONVERSATION_ID;
        public static final DBMsgPropertyColumn COLUMN_CREATE_TIME;
        public static final DBMsgPropertyColumn COLUMN_DELETED;
        public static final DBMsgPropertyColumn COLUMN_IDEMPOTENT_ID;
        public static final DBMsgPropertyColumn COLUMN_KEY;
        public static final DBMsgPropertyColumn COLUMN_MSG_UUID;
        public static final DBMsgPropertyColumn COLUMN_SENDER;
        public static final DBMsgPropertyColumn COLUMN_SENDER_SEC;
        public static final DBMsgPropertyColumn COLUMN_STATUS;
        public static final DBMsgPropertyColumn COLUMN_VALUE;
        public static final DBMsgPropertyColumn COLUMN_VERSION;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBMsgPropertyColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBMsgPropertyColumn[] values() {
            return (DBMsgPropertyColumn[]) $VALUES.clone();
        }

        static {
            DBMsgPropertyColumn dBMsgPropertyColumn = new DBMsgPropertyColumn("COLUMN_MSG_UUID", 0, "msg_uuid", "TEXT");
            COLUMN_MSG_UUID = dBMsgPropertyColumn;
            DBMsgPropertyColumn dBMsgPropertyColumn2 = new DBMsgPropertyColumn("COLUMN_CONVERSATION_ID", 1, "conversation_id", "TEXT NOT NULL");
            COLUMN_CONVERSATION_ID = dBMsgPropertyColumn2;
            DBMsgPropertyColumn dBMsgPropertyColumn3 = new DBMsgPropertyColumn("COLUMN_KEY", 2, "key", "TEXT");
            COLUMN_KEY = dBMsgPropertyColumn3;
            DBMsgPropertyColumn dBMsgPropertyColumn4 = new DBMsgPropertyColumn("COLUMN_IDEMPOTENT_ID", 3, "idempotent_id", "TEXT");
            COLUMN_IDEMPOTENT_ID = dBMsgPropertyColumn4;
            DBMsgPropertyColumn dBMsgPropertyColumn5 = new DBMsgPropertyColumn("COLUMN_SENDER", 4, "sender", "INTEGER");
            COLUMN_SENDER = dBMsgPropertyColumn5;
            DBMsgPropertyColumn dBMsgPropertyColumn6 = new DBMsgPropertyColumn("COLUMN_SENDER_SEC", 5, "sender_sec", "TEXT");
            COLUMN_SENDER_SEC = dBMsgPropertyColumn6;
            DBMsgPropertyColumn dBMsgPropertyColumn7 = new DBMsgPropertyColumn("COLUMN_CREATE_TIME", 6, "create_time", "INTEGER");
            COLUMN_CREATE_TIME = dBMsgPropertyColumn7;
            DBMsgPropertyColumn dBMsgPropertyColumn8 = new DBMsgPropertyColumn("COLUMN_VALUE", 7, "vale", "TEXT");
            COLUMN_VALUE = dBMsgPropertyColumn8;
            DBMsgPropertyColumn dBMsgPropertyColumn9 = new DBMsgPropertyColumn("COLUMN_DELETED", 8, "deleted", "INTEGER");
            COLUMN_DELETED = dBMsgPropertyColumn9;
            DBMsgPropertyColumn dBMsgPropertyColumn10 = new DBMsgPropertyColumn("COLUMN_VERSION", 9, "version", "INTEGER");
            COLUMN_VERSION = dBMsgPropertyColumn10;
            DBMsgPropertyColumn dBMsgPropertyColumn11 = new DBMsgPropertyColumn("COLUMN_STATUS", 10, "status", "INTEGER");
            COLUMN_STATUS = dBMsgPropertyColumn11;
            DBMsgPropertyColumn[] dBMsgPropertyColumnArr = {dBMsgPropertyColumn, dBMsgPropertyColumn2, dBMsgPropertyColumn3, dBMsgPropertyColumn4, dBMsgPropertyColumn5, dBMsgPropertyColumn6, dBMsgPropertyColumn7, dBMsgPropertyColumn8, dBMsgPropertyColumn9, dBMsgPropertyColumn10, dBMsgPropertyColumn11};
            $VALUES = dBMsgPropertyColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBMsgPropertyColumnArr);
        }

        public static DBMsgPropertyColumn valueOf(String str) {
            return (DBMsgPropertyColumn) Enum.valueOf(DBMsgPropertyColumn.class, str);
        }

        public DBMsgPropertyColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS msg_property_new(");
        DBMsgPropertyColumn[] dBMsgPropertyColumnArrValues = DBMsgPropertyColumn.values();
        int length = dBMsgPropertyColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBMsgPropertyColumn dBMsgPropertyColumn = dBMsgPropertyColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBMsgPropertyColumn.getKey());
            sb2.append(' ');
            sb2.append(dBMsgPropertyColumn.getTypeAndConstraint());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
            if (i2 == dBMsgPropertyColumnArrValues.length - 1) {
                sb.append("PRIMARY KEY(");
                sb.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(DBMsgPropertyColumn.COLUMN_KEY.getKey());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.getKey());
                sb.append("));");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMMsgPropertyDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public static void y3(StringBuilder sb) {
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(' ');
        sb2.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
        sb2.append("=?");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" AND ");
        sb3.append(DBMsgPropertyColumn.COLUMN_KEY.getKey());
        sb3.append("=?");
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" AND ");
        sb4.append(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.getKey());
        sb4.append("=?");
        sb.append(StringBuilderCache.release(sb4));
    }

    public final LocalPropertyItem A3(ICursor iCursor) {
        LocalPropertyItem localPropertyItem = new LocalPropertyItem();
        localPropertyItem.msgUuid = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey()));
        localPropertyItem.conversationId = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.getKey()));
        localPropertyItem.uid = Long.valueOf(iCursor.getLong(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_SENDER.getKey())));
        localPropertyItem.sec_uid = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_SENDER_SEC.getKey()));
        localPropertyItem.create_time = Long.valueOf(iCursor.getLong(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_CREATE_TIME.getKey())));
        localPropertyItem.idempotent_id = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.getKey()));
        localPropertyItem.key = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_KEY.getKey()));
        localPropertyItem.value = iCursor.getString(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_VALUE.getKey()));
        localPropertyItem.version = iCursor.getLong(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_VERSION.getKey()));
        localPropertyItem.status = iCursor.getInt(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_STATUS.getKey()));
        localPropertyItem.deleted = iCursor.getInt(iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_DELETED.getKey()));
        return localPropertyItem;
    }

    public final ContentValues C3(LocalPropertyItem localPropertyItem) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey(), localPropertyItem.msgUuid);
        contentValues.put(DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.getKey(), localPropertyItem.conversationId);
        contentValues.put(DBMsgPropertyColumn.COLUMN_KEY.getKey(), localPropertyItem.key);
        contentValues.put(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.getKey(), localPropertyItem.idempotent_id);
        contentValues.put(DBMsgPropertyColumn.COLUMN_SENDER.getKey(), localPropertyItem.uid);
        contentValues.put(DBMsgPropertyColumn.COLUMN_SENDER_SEC.getKey(), localPropertyItem.sec_uid);
        contentValues.put(DBMsgPropertyColumn.COLUMN_CREATE_TIME.getKey(), localPropertyItem.create_time);
        contentValues.put(DBMsgPropertyColumn.COLUMN_VALUE.getKey(), localPropertyItem.value);
        contentValues.put(DBMsgPropertyColumn.COLUMN_DELETED.getKey(), Integer.valueOf(localPropertyItem.deleted));
        contentValues.put(DBMsgPropertyColumn.COLUMN_VERSION.getKey(), Long.valueOf(localPropertyItem.version));
        contentValues.put(DBMsgPropertyColumn.COLUMN_STATUS.getKey(), Integer.valueOf(localPropertyItem.status));
        return contentValues;
    }

    public final void injectMessageProperties(Message message) {
        LinkedHashMap linkedHashMap;
        if (message == null) {
            return;
        }
        String conversationId = message.getConversationId();
        String uuid = message.getUuid();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (conversationId != null && conversationId.length() != 0 && uuid != null && uuid.length() != 0) {
            linkedHashMap = new LinkedHashMap();
            ICursor iCursor = null;
            try {
                StringBuilder sb = new StringBuilder("SELECT * FROM msg_property_new");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" WHERE ");
                sb2.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
                sb2.append("=?");
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" ORDER BY ");
                sb3.append(DBMsgPropertyColumn.COLUMN_CREATE_TIME.getKey());
                sb3.append(" ASC");
                sb.append(StringBuilderCache.release(sb3));
                ArrayList arrayList = new ArrayList();
                IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ICursor iCursorH3 = iMMessageDBProxy.H3(conversationId, string, new String[]{uuid});
                if (iCursorH3 != null) {
                    B3(iCursorH3, arrayList);
                    iCursor = iCursorH3;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    LocalPropertyItem localPropertyItem = (LocalPropertyItem) it.next();
                    String str = localPropertyItem.key;
                    if (localPropertyItem.deleted != 1 && str != null) {
                        List arrayList2 = (List) linkedHashMap.get(str);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(localPropertyItem);
                        linkedHashMap.put(str, arrayList2);
                    }
                }
                getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.getMessageProperties(String,String)", jCurrentTimeMillis);
            } finally {
                try {
                } finally {
                }
            }
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        message.setPropertyItemListMap(linkedHashMap);
    }

    public final void updateMessageProperty(Message message) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ISQLiteDatabase iSQLiteDatabaseT3 = null;
        if (message != null) {
            String conversationId = message.getConversationId();
            String uuid = message.getUuid();
            boolean z = false;
            boolean z2 = true;
            if (conversationId != null && conversationId.length() != 0 && uuid != null && uuid.length() != 0) {
                try {
                    iSQLiteDatabaseT3 = getIMMessageDBProxy().t3(conversationId, "IMMsgPropertyDao.updateMessageProperty");
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
                    sb2.append("=?");
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" AND ");
                    sb3.append(DBMsgPropertyColumn.COLUMN_STATUS.getKey());
                    sb3.append(" NOT IN (?, ?, ?)");
                    sb.append(StringBuilderCache.release(sb3));
                    getIMMessageDBProxy().u3(conversationId, "msg_property_new", sb.toString(), new String[]{uuid, ProfileManager.VERSION, "4", "3"});
                    Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
                    if (propertyItemListMap != null) {
                        for (Map.Entry<String, List<LocalPropertyItem>> entry : propertyItemListMap.entrySet()) {
                            String key = entry.getKey();
                            List<LocalPropertyItem> value = entry.getValue();
                            if (key != null) {
                                try {
                                    if (key.length() != 0 && value != null && !value.isEmpty()) {
                                        for (LocalPropertyItem localPropertyItem : CollectionsKt___CollectionsKt.filterNotNull(value)) {
                                            localPropertyItem.msgUuid = uuid;
                                            localPropertyItem.conversationId = conversationId;
                                            localPropertyItem.key = key;
                                            IMMessageDBProxy.F3(getIMMessageDBProxy(), conversationId, "msg_property_new", C3(localPropertyItem));
                                        }
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl11", "umepro1", "java/lang/Throwable", ProfileManager.VERSION);
                                        loge("updateMessageProperty", th);
                                        IMMonitor.LIZLLL(this.imSdkContext, th);
                                        z2 = z;
                                        getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "IMMsgPropertyDao.updateMessageProperty", z2);
                                    } catch (Throwable th2) {
                                        getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "IMMsgPropertyDao.updateMessageProperty", z);
                                        throw th2;
                                    }
                                }
                            }
                            z = false;
                        }
                        injectMessageProperties(message);
                        try {
                            getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.updateMessageProperty(Message)", jCurrentTimeMillis);
                        } catch (Throwable th3) {
                            th = th3;
                            z = true;
                            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl11", "umepro1", "java/lang/Throwable", ProfileManager.VERSION);
                            loge("updateMessageProperty", th);
                            IMMonitor.LIZLLL(this.imSdkContext, th);
                            z2 = z;
                            getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "IMMsgPropertyDao.updateMessageProperty", z2);
                        }
                    } else {
                        injectMessageProperties(message);
                        getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.updateMessageProperty(Message)", jCurrentTimeMillis);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z = false;
                }
                getIMMessageDBProxy().j3(iSQLiteDatabaseT3, "IMMsgPropertyDao.updateMessageProperty", z2);
            }
        }
    }

    public final void D3(String str, List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
            sb2.append(" IN (");
            sb.append(StringBuilderCache.release(sb2));
            sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
            sb.append(")");
            getIMMessageDBProxy().u3(str, "msg_property_new", sb.toString(), null);
            getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.deleteAll(String,List)", jCurrentTimeMillis);
        }
    }

    public final boolean delete(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
        sb.append("=?");
        boolean zU3 = getIMMessageDBProxy().u3(str, "msg_property_new", StringBuilderCache.release(sb), new String[]{str2});
        getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.delete(String,String)", jCurrentTimeMillis);
        return zU3;
    }

    public static void B3(ICursor iCursor, List list) {
        int columnIndex = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_SENDER.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_SENDER_SEC.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_CREATE_TIME.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.getKey());
        int columnIndex7 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_KEY.getKey());
        int columnIndex8 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_VALUE.getKey());
        int columnIndex9 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_VERSION.getKey());
        int columnIndex10 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_STATUS.getKey());
        int columnIndex11 = iCursor.getColumnIndex(DBMsgPropertyColumn.COLUMN_DELETED.getKey());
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
            ((ArrayList) list).add(localPropertyItem);
        }
    }

    public final void z3(ISQLiteStatement iSQLiteStatement, LocalPropertyItem localPropertyItem) {
        iSQLiteStatement.clearBindings();
        int iOrdinal = DBMsgPropertyColumn.COLUMN_MSG_UUID.ordinal() + 1;
        String str = localPropertyItem.msgUuid;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        iSQLiteStatement.bindString(iOrdinal, str);
        int iOrdinal2 = DBMsgPropertyColumn.COLUMN_CONVERSATION_ID.ordinal() + 1;
        String str3 = localPropertyItem.conversationId;
        if (str3 == null) {
            str3 = "";
        }
        iSQLiteStatement.bindString(iOrdinal2, str3);
        int iOrdinal3 = DBMsgPropertyColumn.COLUMN_KEY.ordinal() + 1;
        String str4 = localPropertyItem.key;
        if (str4 == null) {
            str4 = "";
        }
        iSQLiteStatement.bindString(iOrdinal3, str4);
        int iOrdinal4 = DBMsgPropertyColumn.COLUMN_IDEMPOTENT_ID.ordinal() + 1;
        String str5 = localPropertyItem.idempotent_id;
        if (str5 == null) {
            str5 = "";
        }
        iSQLiteStatement.bindString(iOrdinal4, str5);
        int iOrdinal5 = DBMsgPropertyColumn.COLUMN_SENDER.ordinal() + 1;
        Long uid = localPropertyItem.uid;
        Intrinsics.checkNotNullExpressionValue(uid, "uid");
        iSQLiteStatement.bindLong(iOrdinal5, uid.longValue());
        int iOrdinal6 = DBMsgPropertyColumn.COLUMN_SENDER_SEC.ordinal() + 1;
        String str6 = localPropertyItem.sec_uid;
        if (str6 == null) {
            str6 = "";
        }
        iSQLiteStatement.bindString(iOrdinal6, str6);
        int iOrdinal7 = DBMsgPropertyColumn.COLUMN_CREATE_TIME.ordinal() + 1;
        Long create_time = localPropertyItem.create_time;
        Intrinsics.checkNotNullExpressionValue(create_time, "create_time");
        iSQLiteStatement.bindLong(iOrdinal7, create_time.longValue());
        int iOrdinal8 = DBMsgPropertyColumn.COLUMN_VALUE.ordinal() + 1;
        String str7 = localPropertyItem.value;
        if (str7 != null) {
            str2 = str7;
        }
        iSQLiteStatement.bindString(iOrdinal8, str2);
        iSQLiteStatement.bindLong(DBMsgPropertyColumn.COLUMN_DELETED.ordinal() + 1, localPropertyItem.deleted);
        iSQLiteStatement.bindLong(DBMsgPropertyColumn.COLUMN_VERSION.ordinal() + 1, localPropertyItem.version);
        iSQLiteStatement.bindLong(DBMsgPropertyColumn.COLUMN_STATUS.ordinal() + 1, localPropertyItem.status);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.bytedance.im.core.internal.db.splitdb.proxy.BaseIMDBProxy, com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.bytedance.im.core.db.wrapper.ICursor] */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.bytedance.im.core.model.LocalPropertyItem] */
    public final LocalPropertyItem E3(String str, String str2, String str3, String str4) {
        boolean z;
        LocalPropertyItem localPropertyItem;
        LocalPropertyItem localPropertyItem2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ?? A3 = 0;
        LocalPropertyItem localPropertyItem3 = null;
        ICursor iCursor = null;
        if (z || str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0 || str4 == null || str4.length() == 0) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM msg_property_new");
            sb.append(" WHERE");
            Intrinsics.checkNotNull(sb);
            y3(sb);
            IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str2, str3, str4});
            if (iCursorH3 != null) {
                if (iCursorH3.moveToFirst()) {
                    A3 = A3(iCursorH3);
                    localPropertyItem3 = A3;
                }
                localPropertyItem2 = localPropertyItem3;
                iCursor = iCursorH3;
            } else {
                localPropertyItem2 = null;
            }
            getIMMessageDBProxy().close(iCursor);
            localPropertyItem = localPropertyItem2;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl11", "gmepro1", "java/lang/Throwable", ProfileManager.VERSION);
                loge("getMessageProperty", th);
                IMMonitor.LIZLLL(this.imSdkContext, th);
            } finally {
                getIMMessageDBProxy().close(A3);
            }
        }
        getReportManager().reportDBCost("SplitDbIMMsgPropertyDao.getMessageProperty(String,String,String,String)", jCurrentTimeMillis);
        return localPropertyItem;
    }
}
