package com.bytedance.im.core.internal.db.splitdb.dao;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class SplitDbIMCopyShareMergeListDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBCopyShareMergeListColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBCopyShareMergeListColumn[] $VALUES;
        public static final DBCopyShareMergeListColumn COLUMN_CONVERSATION_ID;
        public static final DBCopyShareMergeListColumn COLUMN_CREATED_TIME;
        public static final DBCopyShareMergeListColumn COLUMN_KEY;
        public static final DBCopyShareMergeListColumn COLUMN_MSG_DATA;
        public static final DBCopyShareMergeListColumn COLUMN_ORIGIN_SERVER_ID;
        public static final DBCopyShareMergeListColumn COLUMN_REQUEST_TIME;
        public static final DBCopyShareMergeListColumn COLUMN_SERVER_ID;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBCopyShareMergeListColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBCopyShareMergeListColumn[] values() {
            return (DBCopyShareMergeListColumn[]) $VALUES.clone();
        }

        static {
            DBCopyShareMergeListColumn dBCopyShareMergeListColumn = new DBCopyShareMergeListColumn("COLUMN_KEY", 0, "origin_key", "TEXT");
            COLUMN_KEY = dBCopyShareMergeListColumn;
            DBCopyShareMergeListColumn dBCopyShareMergeListColumn2 = new DBCopyShareMergeListColumn("COLUMN_ORIGIN_SERVER_ID", 1, "origin_msg_server_id", "BIGINT");
            COLUMN_ORIGIN_SERVER_ID = dBCopyShareMergeListColumn2;
            DBCopyShareMergeListColumn dBCopyShareMergeListColumn3 = new DBCopyShareMergeListColumn("COLUMN_SERVER_ID", 2, "msg_server_id", "BIGINT");
            COLUMN_SERVER_ID = dBCopyShareMergeListColumn3;
            DBCopyShareMergeListColumn dBCopyShareMergeListColumn4 = new DBCopyShareMergeListColumn("COLUMN_CONVERSATION_ID", 3, "conversation_id", "TEXT");
            COLUMN_CONVERSATION_ID = dBCopyShareMergeListColumn4;
            DBCopyShareMergeListColumn dBCopyShareMergeListColumn5 = new DBCopyShareMergeListColumn("COLUMN_MSG_DATA", 4, "msg_data", "TEXT");
            COLUMN_MSG_DATA = dBCopyShareMergeListColumn5;
            DBCopyShareMergeListColumn dBCopyShareMergeListColumn6 = new DBCopyShareMergeListColumn("COLUMN_CREATED_TIME", 5, "created_time", "INTEGER");
            COLUMN_CREATED_TIME = dBCopyShareMergeListColumn6;
            DBCopyShareMergeListColumn dBCopyShareMergeListColumn7 = new DBCopyShareMergeListColumn("COLUMN_REQUEST_TIME", 6, "request_time", "INTEGER");
            COLUMN_REQUEST_TIME = dBCopyShareMergeListColumn7;
            DBCopyShareMergeListColumn[] dBCopyShareMergeListColumnArr = {dBCopyShareMergeListColumn, dBCopyShareMergeListColumn2, dBCopyShareMergeListColumn3, dBCopyShareMergeListColumn4, dBCopyShareMergeListColumn5, dBCopyShareMergeListColumn6, dBCopyShareMergeListColumn7};
            $VALUES = dBCopyShareMergeListColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBCopyShareMergeListColumnArr);
        }

        public static DBCopyShareMergeListColumn valueOf(String str) {
            return (DBCopyShareMergeListColumn) Enum.valueOf(DBCopyShareMergeListColumn.class, str);
        }

        public DBCopyShareMergeListColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS copy_share_merge_msg(");
        DBCopyShareMergeListColumn[] dBCopyShareMergeListColumnArrValues = DBCopyShareMergeListColumn.values();
        int length = dBCopyShareMergeListColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBCopyShareMergeListColumn dBCopyShareMergeListColumn = dBCopyShareMergeListColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBCopyShareMergeListColumn.getKey());
            sb2.append(' ');
            sb2.append(dBCopyShareMergeListColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 < dBCopyShareMergeListColumnArrValues.length - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append(", PRIMARY KEY (");
                sb.append(DBCopyShareMergeListColumn.COLUMN_KEY.getKey());
                sb.append("))");
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMCopyShareMergeListDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final String z3(long j, long j2) {
        String str = j + "_" + j2;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public final void y3(ICursor iCursor, List<ShareMergeMsgDbModel> list) {
        int columnIndex = iCursor.getColumnIndex(DBCopyShareMergeListColumn.COLUMN_ORIGIN_SERVER_ID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBCopyShareMergeListColumn.COLUMN_SERVER_ID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBCopyShareMergeListColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBCopyShareMergeListColumn.COLUMN_MSG_DATA.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBCopyShareMergeListColumn.COLUMN_CREATED_TIME.getKey());
        int columnIndex6 = iCursor.getColumnIndex(DBCopyShareMergeListColumn.COLUMN_REQUEST_TIME.getKey());
        while (iCursor.moveToNext()) {
            ShareMergeMsgDbModel shareMergeMsgDbModel = new ShareMergeMsgDbModel();
            shareMergeMsgDbModel.setMsgId(iCursor.getLong(columnIndex2));
            shareMergeMsgDbModel.LJFF = iCursor.getLong(columnIndex);
            String string = iCursor.getString(columnIndex3);
            if (string == null) {
                string = "";
            }
            shareMergeMsgDbModel.setCardConversationId(string);
            try {
                shareMergeMsgDbModel.setMsg(this.imSdkContext.getBeanCreateService().deserializeMessage(iCursor.getString(columnIndex4)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.SplitDbIMCopyShareMergeListDao", "bumodli", "java/lang/Throwable", ProfileManager.VERSION);
                loge("buildModelList-share_merge_new", th);
            }
            shareMergeMsgDbModel.setCreateTime(iCursor.getLong(columnIndex5));
            shareMergeMsgDbModel.setRequestTime(iCursor.getLong(columnIndex6));
            ((ArrayList) list).add(shareMergeMsgDbModel);
        }
    }
}
