package com.bytedance.im.core.internal.db.splitdb.dao;

import android.content.ContentValues;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes37.dex */
public final class SplitDbIMAttachmentDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBAttachmentColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBAttachmentColumn[] $VALUES;
        public static final DBAttachmentColumn COLUMN_CONVERSATION_ID;
        public static final DBAttachmentColumn COLUMN_DISPLAY_TYPE;
        public static final DBAttachmentColumn COLUMN_EXT;
        public static final DBAttachmentColumn COLUMN_HASH;
        public static final DBAttachmentColumn COLUMN_INDEX;
        public static final DBAttachmentColumn COLUMN_LOCAL_URI;
        public static final DBAttachmentColumn COLUMN_MIME_TYPE;
        public static final DBAttachmentColumn COLUMN_REMOTE_URI;
        public static final DBAttachmentColumn COLUMN_SIZE;
        public static final DBAttachmentColumn COLUMN_STATUS;
        public static final DBAttachmentColumn COLUMN_TYPE;
        public static final DBAttachmentColumn COLUMN_UUID;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBAttachmentColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBAttachmentColumn[] values() {
            return (DBAttachmentColumn[]) $VALUES.clone();
        }

        static {
            DBAttachmentColumn dBAttachmentColumn = new DBAttachmentColumn("COLUMN_UUID", 0, UserBox.TYPE, "TEXT NOT NULL");
            COLUMN_UUID = dBAttachmentColumn;
            DBAttachmentColumn dBAttachmentColumn2 = new DBAttachmentColumn("COLUMN_LOCAL_URI", 1, "local_uri", "TEXT");
            COLUMN_LOCAL_URI = dBAttachmentColumn2;
            DBAttachmentColumn dBAttachmentColumn3 = new DBAttachmentColumn("COLUMN_REMOTE_URI", 2, "remote_uri", "TEXT");
            COLUMN_REMOTE_URI = dBAttachmentColumn3;
            DBAttachmentColumn dBAttachmentColumn4 = new DBAttachmentColumn("COLUMN_SIZE", 3, "size", "BIGINT");
            COLUMN_SIZE = dBAttachmentColumn4;
            DBAttachmentColumn dBAttachmentColumn5 = new DBAttachmentColumn("COLUMN_TYPE", 4, "type", "TEXT");
            COLUMN_TYPE = dBAttachmentColumn5;
            DBAttachmentColumn dBAttachmentColumn6 = new DBAttachmentColumn("COLUMN_HASH", 5, "hash", "TEXT");
            COLUMN_HASH = dBAttachmentColumn6;
            DBAttachmentColumn dBAttachmentColumn7 = new DBAttachmentColumn("COLUMN_INDEX", 6, "position", "INTEGER");
            COLUMN_INDEX = dBAttachmentColumn7;
            DBAttachmentColumn dBAttachmentColumn8 = new DBAttachmentColumn("COLUMN_STATUS", 7, "status", "INTEGER");
            COLUMN_STATUS = dBAttachmentColumn8;
            DBAttachmentColumn dBAttachmentColumn9 = new DBAttachmentColumn("COLUMN_EXT", 8, "ext", "TEXT");
            COLUMN_EXT = dBAttachmentColumn9;
            DBAttachmentColumn dBAttachmentColumn10 = new DBAttachmentColumn("COLUMN_DISPLAY_TYPE", 9, "display_type", "TEXT");
            COLUMN_DISPLAY_TYPE = dBAttachmentColumn10;
            DBAttachmentColumn dBAttachmentColumn11 = new DBAttachmentColumn("COLUMN_MIME_TYPE", 10, "mime_type", "TEXT");
            COLUMN_MIME_TYPE = dBAttachmentColumn11;
            DBAttachmentColumn dBAttachmentColumn12 = new DBAttachmentColumn("COLUMN_CONVERSATION_ID", 11, "conversation_id", "TEXT");
            COLUMN_CONVERSATION_ID = dBAttachmentColumn12;
            DBAttachmentColumn[] dBAttachmentColumnArr = {dBAttachmentColumn, dBAttachmentColumn2, dBAttachmentColumn3, dBAttachmentColumn4, dBAttachmentColumn5, dBAttachmentColumn6, dBAttachmentColumn7, dBAttachmentColumn8, dBAttachmentColumn9, dBAttachmentColumn10, dBAttachmentColumn11, dBAttachmentColumn12};
            $VALUES = dBAttachmentColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBAttachmentColumnArr);
        }

        public static DBAttachmentColumn valueOf(String str) {
            return (DBAttachmentColumn) Enum.valueOf(DBAttachmentColumn.class, str);
        }

        public DBAttachmentColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS attachment(");
        DBAttachmentColumn[] dBAttachmentColumnArrValues = DBAttachmentColumn.values();
        int length = dBAttachmentColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBAttachmentColumn dBAttachmentColumn = dBAttachmentColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBAttachmentColumn.getKey());
            sb2.append(' ');
            sb2.append(dBAttachmentColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 < dBAttachmentColumnArrValues.length - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append(")");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMAttachmentDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean deleteConversation(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBAttachmentColumn.COLUMN_CONVERSATION_ID.getKey());
        sb.append("=?");
        boolean zU3 = getIMMessageDBProxy().u3(str, "attachment", StringBuilderCache.release(sb), new String[]{str});
        getReportManager().reportDBCost("SplitDbIMAttachmentDao.deleteConversation(String)", jCurrentTimeMillis);
        return zU3;
    }

    public final void A3(String str, List list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0 && list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(DBAttachmentColumn.COLUMN_UUID.getKey());
            sb2.append(" IN (");
            sb.append(StringBuilderCache.release(sb2));
            sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list));
            sb.append(")");
            getIMMessageDBProxy().u3(str, "attachment", sb.toString(), null);
            getReportManager().reportDBCost("SplitDbIMAttachmentDao.deleteAll(String,List)", jCurrentTimeMillis);
        }
    }

    public final boolean delete(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(DBAttachmentColumn.COLUMN_UUID.getKey());
        sb.append("=?");
        boolean zU3 = getIMMessageDBProxy().u3(str, "attachment", StringBuilderCache.release(sb), new String[]{str2});
        getReportManager().reportDBCost("SplitDbIMAttachmentDao.delete(String,String)", jCurrentTimeMillis);
        return zU3;
    }

    public static void z3(ICursor iCursor, List list) {
        int columnIndex = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_UUID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_LOCAL_URI.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_REMOTE_URI.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_INDEX.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_SIZE.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_TYPE.getKey());
        int columnIndex7 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_EXT.getKey());
        int columnIndex8 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_STATUS.getKey());
        int columnIndex9 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_HASH.getKey());
        int columnIndex10 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_DISPLAY_TYPE.getKey());
        int columnIndex11 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_MIME_TYPE.getKey());
        int columnIndex12 = iCursor.getColumnIndex(DBAttachmentColumn.COLUMN_CONVERSATION_ID.getKey());
        while (iCursor.moveToNext()) {
            Attachment attachment = new Attachment();
            attachment.setMsgUuid(iCursor.getString(columnIndex));
            attachment.setLocalPath(iCursor.getString(columnIndex2));
            attachment.setRemoteUrl(iCursor.getString(columnIndex3));
            attachment.setIndex(iCursor.getInt(columnIndex4));
            attachment.setLength(iCursor.getLong(columnIndex5));
            attachment.setType(iCursor.getString(columnIndex6));
            attachment.setExtStr(iCursor.getString(columnIndex7));
            attachment.setStatus(iCursor.getInt(columnIndex8));
            attachment.setHash(iCursor.getString(columnIndex9));
            attachment.setDisplayType(iCursor.getString(columnIndex10));
            attachment.setMimeType(iCursor.getString(columnIndex11));
            attachment.setConversationId(iCursor.getString(columnIndex12));
            ((ArrayList) list).add(attachment);
        }
    }

    public final List<Attachment> B3(String str, String str2) {
        boolean z;
        boolean z2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (str2 != null && str2.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                ArrayList arrayList = new ArrayList();
                ICursor iCursor = null;
                try {
                    StringBuilder sb = new StringBuilder("SELECT * FROM attachment");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" WHERE ");
                    sb2.append(DBAttachmentColumn.COLUMN_UUID.getKey());
                    sb2.append("=?");
                    sb.append(StringBuilderCache.release(sb2));
                    IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ICursor iCursorH3 = iMMessageDBProxy.H3(str, string, new String[]{str2});
                    if (iCursorH3 != null) {
                        z3(iCursorH3, arrayList);
                        iCursor = iCursorH3;
                    }
                } finally {
                    try {
                        getIMMessageDBProxy().close(iCursor);
                        getReportManager().reportDBCost("SplitDbIMAttachmentDao.getAttachments(String,String)", jCurrentTimeMillis);
                        return arrayList;
                    } catch (Throwable th) {
                    }
                }
                getIMMessageDBProxy().close(iCursor);
                getReportManager().reportDBCost("SplitDbIMAttachmentDao.getAttachments(String,String)", jCurrentTimeMillis);
                return arrayList;
            }
        }
        return new ArrayList();
    }

    public final boolean C3(String str, List<? extends Attachment> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zY3 = false;
        if (str == null || str.length() == 0 || list == null || list.isEmpty()) {
            return true;
        }
        List list2 = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.distinct(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filterNotNull(CollectionsKt___CollectionsKt.asSequence(list)), AFLambdaS399S0000000_41.get$arr$(18))));
        StringBuilder sb = new StringBuilder("DELETE FROM attachment");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" WHERE ");
        sb2.append(DBAttachmentColumn.COLUMN_UUID.getKey());
        sb2.append(" IN (");
        sb.append(StringBuilderCache.release(sb2));
        sb.append(getCommonUtil().Z1(Constants.ACCEPT_TIME_SEPARATOR_SP, list2));
        sb.append(")");
        IMMessageDBProxy iMMessageDBProxy = getIMMessageDBProxy();
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (iMMessageDBProxy.w3(str, string, null)) {
            zY3 = y3(str, list);
        }
        getReportManager().reportDBCost("SplitDbIMAttachmentDao.updateAttachments(String,List)", jCurrentTimeMillis);
        return zY3;
    }

    public final boolean y3(String str, List<? extends Attachment> list) {
        if (str == null || str.length() == 0 || list == null || list.isEmpty()) {
            return false;
        }
        int iZ3 = getIMMessageDBProxy().z3(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list == null || list.isEmpty()) {
            return false;
        }
        int i = 0;
        for (Attachment attachment : CollectionsKt___CollectionsKt.filterNotNull(list)) {
            ContentValues contentValues = new ContentValues();
            contentValues.put(DBAttachmentColumn.COLUMN_UUID.getKey(), attachment.getMsgUuid());
            contentValues.put(DBAttachmentColumn.COLUMN_LOCAL_URI.getKey(), attachment.getLocalPath());
            contentValues.put(DBAttachmentColumn.COLUMN_REMOTE_URI.getKey(), attachment.getRemoteUrl());
            contentValues.put(DBAttachmentColumn.COLUMN_HASH.getKey(), attachment.getHash());
            contentValues.put(DBAttachmentColumn.COLUMN_INDEX.getKey(), Integer.valueOf(attachment.getIndex()));
            contentValues.put(DBAttachmentColumn.COLUMN_EXT.getKey(), attachment.getExtStr());
            contentValues.put(DBAttachmentColumn.COLUMN_STATUS.getKey(), Integer.valueOf(attachment.getStatus()));
            contentValues.put(DBAttachmentColumn.COLUMN_TYPE.getKey(), attachment.getType());
            contentValues.put(DBAttachmentColumn.COLUMN_SIZE.getKey(), Long.valueOf(attachment.getLength()));
            contentValues.put(DBAttachmentColumn.COLUMN_DISPLAY_TYPE.getKey(), attachment.getDisplayType());
            contentValues.put(DBAttachmentColumn.COLUMN_MIME_TYPE.getKey(), attachment.getMimeType());
            contentValues.put(DBAttachmentColumn.COLUMN_CONVERSATION_ID.getKey(), attachment.getConversationId());
            if (getIMMessageDBProxy().E3("attachment", null, contentValues, iZ3) >= 0) {
                i++;
            }
        }
        getReportManager().reportDBCost("SplitDbIMAttachmentDao.addAttachments(Int,List)", jCurrentTimeMillis);
        if (i != list.size()) {
            return false;
        }
        return true;
    }
}
