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
public final class SplitDbIMShareMergeListDao extends SplitDbBaseDao {

    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DBShareMergeListColumn implements MarkDb {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DBShareMergeListColumn[] $VALUES;
        public static final DBShareMergeListColumn COLUMN_CONVERSATION_ID;
        public static final DBShareMergeListColumn COLUMN_CREATED_TIME;
        public static final DBShareMergeListColumn COLUMN_MSG_DATA;
        public static final DBShareMergeListColumn COLUMN_REQUEST_TIME;
        public static final DBShareMergeListColumn COLUMN_SERVER_ID;
        public final String key;
        public final String typeAndConstraint;

        public static EnumEntries<DBShareMergeListColumn> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public final String getTypeAndConstraint() {
            return this.typeAndConstraint;
        }

        public static DBShareMergeListColumn[] values() {
            return (DBShareMergeListColumn[]) $VALUES.clone();
        }

        static {
            DBShareMergeListColumn dBShareMergeListColumn = new DBShareMergeListColumn("COLUMN_SERVER_ID", 0, "msg_server_id", "BIGINT");
            COLUMN_SERVER_ID = dBShareMergeListColumn;
            DBShareMergeListColumn dBShareMergeListColumn2 = new DBShareMergeListColumn("COLUMN_CONVERSATION_ID", 1, "conversation_id", "TEXT");
            COLUMN_CONVERSATION_ID = dBShareMergeListColumn2;
            DBShareMergeListColumn dBShareMergeListColumn3 = new DBShareMergeListColumn("COLUMN_MSG_DATA", 2, "msg_data", "TEXT");
            COLUMN_MSG_DATA = dBShareMergeListColumn3;
            DBShareMergeListColumn dBShareMergeListColumn4 = new DBShareMergeListColumn("COLUMN_CREATED_TIME", 3, "created_time", "INTEGER");
            COLUMN_CREATED_TIME = dBShareMergeListColumn4;
            DBShareMergeListColumn dBShareMergeListColumn5 = new DBShareMergeListColumn("COLUMN_REQUEST_TIME", 4, "request_time", "INTEGER");
            COLUMN_REQUEST_TIME = dBShareMergeListColumn5;
            DBShareMergeListColumn[] dBShareMergeListColumnArr = {dBShareMergeListColumn, dBShareMergeListColumn2, dBShareMergeListColumn3, dBShareMergeListColumn4, dBShareMergeListColumn5};
            $VALUES = dBShareMergeListColumnArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dBShareMergeListColumnArr);
        }

        public static DBShareMergeListColumn valueOf(String str) {
            return (DBShareMergeListColumn) Enum.valueOf(DBShareMergeListColumn.class, str);
        }

        public DBShareMergeListColumn(String str, int i, String str2, String str3) {
            this.key = str2;
            this.typeAndConstraint = str3;
        }
    }

    static {
        new Companion();
    }

    public final String getCreator() {
        StringBuilder sb = new StringBuilder("CREATE TABLE IF NOT EXISTS share_merge_msg(");
        DBShareMergeListColumn[] dBShareMergeListColumnArrValues = DBShareMergeListColumn.values();
        int length = dBShareMergeListColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            DBShareMergeListColumn dBShareMergeListColumn = dBShareMergeListColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(dBShareMergeListColumn.getKey());
            sb2.append(' ');
            sb2.append(dBShareMergeListColumn.getTypeAndConstraint());
            sb.append(StringBuilderCache.release(sb2));
            if (i2 < dBShareMergeListColumnArrValues.length - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append(", PRIMARY KEY (");
                sb.append(DBShareMergeListColumn.COLUMN_SERVER_ID.getKey());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(DBShareMergeListColumn.COLUMN_CONVERSATION_ID.getKey());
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
    public SplitDbIMShareMergeListDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void y3(ICursor iCursor, List<ShareMergeMsgDbModel> list) {
        int columnIndex = iCursor.getColumnIndex(DBShareMergeListColumn.COLUMN_SERVER_ID.getKey());
        int columnIndex2 = iCursor.getColumnIndex(DBShareMergeListColumn.COLUMN_CONVERSATION_ID.getKey());
        int columnIndex3 = iCursor.getColumnIndex(DBShareMergeListColumn.COLUMN_MSG_DATA.getKey());
        int columnIndex4 = iCursor.getColumnIndex(DBShareMergeListColumn.COLUMN_CREATED_TIME.getKey());
        int columnIndex5 = iCursor.getColumnIndex(DBShareMergeListColumn.COLUMN_REQUEST_TIME.getKey());
        while (iCursor.moveToNext()) {
            ShareMergeMsgDbModel shareMergeMsgDbModel = new ShareMergeMsgDbModel();
            shareMergeMsgDbModel.setMsgId(iCursor.getLong(columnIndex));
            String string = iCursor.getString(columnIndex2);
            if (string == null) {
                string = "";
            }
            shareMergeMsgDbModel.setCardConversationId(string);
            try {
                shareMergeMsgDbModel.setMsg(this.imSdkContext.getBeanCreateService().deserializeMessage(iCursor.getString(columnIndex3)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.da.spl28", "bumodli", "java/lang/Throwable", ProfileManager.VERSION);
                loge("buildModelList", th);
            }
            shareMergeMsgDbModel.setCreateTime(iCursor.getLong(columnIndex4));
            shareMergeMsgDbModel.setRequestTime(iCursor.getLong(columnIndex5));
            ((ArrayList) list).add(shareMergeMsgDbModel);
        }
    }
}
