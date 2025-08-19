package com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.imsdk_extend.dao;

import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.mi.IIMSdkClientInternal;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.dependency.dao.IIMShareMergeListDao;
import com.bytedance.im.core.internal.db.MarkDb;
import com.bytedance.im.core.internal.db.base.IIMDBProxy;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMShareMergeListDao extends AbsDaoProvider implements IIMShareMergeListDao {

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class DBShareMergeListColumn implements MarkDb {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ DBShareMergeListColumn[] $VALUES;
            public static final DBShareMergeListColumn COLUMN_CARD_CONVERSATION_ID;
            public static final DBShareMergeListColumn COLUMN_CREATED_TIME;
            public static final DBShareMergeListColumn COLUMN_MSG_DATA;
            public static final DBShareMergeListColumn COLUMN_MSG_ID;
            public static final DBShareMergeListColumn COLUMN_REQUEST_TIME;
            public final String key;
            public final String type;

            public static EnumEntries<DBShareMergeListColumn> getEntries() {
                return $ENTRIES;
            }

            public final String getKey() {
                return this.key;
            }

            public final String getType() {
                return this.type;
            }

            public static DBShareMergeListColumn[] values() {
                return (DBShareMergeListColumn[]) $VALUES.clone();
            }

            static {
                DBShareMergeListColumn dBShareMergeListColumn = new DBShareMergeListColumn("COLUMN_MSG_ID", 0, "msg_id", "BIGINT");
                COLUMN_MSG_ID = dBShareMergeListColumn;
                DBShareMergeListColumn dBShareMergeListColumn2 = new DBShareMergeListColumn("COLUMN_CARD_CONVERSATION_ID", 1, "card_conversation_id", "TEXT");
                COLUMN_CARD_CONVERSATION_ID = dBShareMergeListColumn2;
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
                this.type = str3;
            }
        }
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMShareMergeListDao
    public final int LIZIZ() {
        return 0;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMShareMergeListDao
    public final TableSchema getTableSchema() {
        return IIMShareMergeListDao.DefaultImpls.getTableSchema(this);
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMShareMergeListDao
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists share_merge_msg(");
        for (Companion.DBShareMergeListColumn dBShareMergeListColumn : Companion.DBShareMergeListColumn.values()) {
            sb.append(dBShareMergeListColumn.getKey());
            sb.append(" ");
            sb.append(dBShareMergeListColumn.getType());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("primary key(");
        sb.append(Companion.DBShareMergeListColumn.COLUMN_MSG_ID.getKey());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(Companion.DBShareMergeListColumn.COLUMN_CARD_CONVERSATION_ID.getKey());
        sb.append("));");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareMergeListDao(IIMSdkClientInternal imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final ShareMergeMsgDbModel r3(ICursor iCursor) {
        ShareMergeMsgDbModel shareMergeMsgDbModel = new ShareMergeMsgDbModel();
        shareMergeMsgDbModel.setMsgId(iCursor.getLong(iCursor.getColumnIndex(Companion.DBShareMergeListColumn.COLUMN_MSG_ID.getKey())));
        String string = iCursor.getString(iCursor.getColumnIndex(Companion.DBShareMergeListColumn.COLUMN_CARD_CONVERSATION_ID.getKey()));
        if (string == null) {
            string = "";
        }
        shareMergeMsgDbModel.setCardConversationId(string);
        try {
            shareMergeMsgDbModel.setMsg(getSdkContext().getBeanCreateService().deserializeMessage(iCursor.getString(iCursor.getColumnIndex(Companion.DBShareMergeListColumn.COLUMN_MSG_DATA.getKey()))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.ims5", "bumod", "java/lang/Exception", ProfileManager.VERSION);
            loge("buildModel error", e);
        }
        shareMergeMsgDbModel.setCreateTime(iCursor.getLong(iCursor.getColumnIndex(Companion.DBShareMergeListColumn.COLUMN_CREATED_TIME.getKey())));
        shareMergeMsgDbModel.setRequestTime(iCursor.getLong(iCursor.getColumnIndex(Companion.DBShareMergeListColumn.COLUMN_REQUEST_TIME.getKey())));
        return shareMergeMsgDbModel;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMShareMergeListDao
    public final boolean updateMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentValues contentValues = new ContentValues();
        String key = Companion.DBShareMergeListColumn.COLUMN_MSG_DATA.getKey();
        msg.getContent();
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), msg);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        contentValues.put(key, json);
        IIMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Companion.DBShareMergeListColumn.COLUMN_MSG_ID.getKey());
        sb.append("=? And ");
        sb.append(Companion.DBShareMergeListColumn.COLUMN_CARD_CONVERSATION_ID.getKey());
        sb.append("=?");
        if (iMDBProxy.update("share_merge_msg", contentValues, StringBuilderCache.release(sb), new String[]{String.valueOf(msg.getMsgId()), MsgExtKt.getMergeShareCardConId(msg)}) == -1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMShareMergeListDao
    public final boolean insertOrUpdate(ShareMergeMsgDbModel model) {
        String json;
        Intrinsics.checkNotNullParameter(model, "model");
        ContentValues contentValues = new ContentValues();
        contentValues.put(Companion.DBShareMergeListColumn.COLUMN_MSG_ID.getKey(), Long.valueOf(model.getMsgId()));
        contentValues.put(Companion.DBShareMergeListColumn.COLUMN_CARD_CONVERSATION_ID.getKey(), model.getCardConversationId());
        String key = Companion.DBShareMergeListColumn.COLUMN_MSG_DATA.getKey();
        Message msg = model.getMsg();
        if (msg == null) {
            json = "";
        } else {
            msg.getContent();
            json = GsonProtectorUtils.toJson(GsonUtil.getGson(), msg);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        }
        contentValues.put(key, json);
        contentValues.put(Companion.DBShareMergeListColumn.COLUMN_CREATED_TIME.getKey(), Long.valueOf(model.getCreateTime()));
        contentValues.put(Companion.DBShareMergeListColumn.COLUMN_REQUEST_TIME.getKey(), Long.valueOf(model.getRequestTime()));
        long jReplace = getIMDBProxy().replace("share_merge_msg", null, contentValues);
        if (jReplace < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertOrUpdate failed, ");
            sb.append(model);
            loge(StringBuilderCache.release(sb));
            return false;
        }
        if (jReplace <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.dependency.dao.IIMShareMergeListDao
    public final List<ShareMergeMsgDbModel> query(String cardConversationId, List<Long> msgId) {
        Intrinsics.checkNotNullParameter(cardConversationId, "cardConversationId");
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        ICursor iCursorRawQuery = null;
        try {
            try {
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(msgId, Constants.ACCEPT_TIME_SEPARATOR_SP, "(", ")", 0, null, null, 56, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from share_merge_msg where ");
                sb.append(Companion.DBShareMergeListColumn.COLUMN_MSG_ID.getKey());
                sb.append(" in ");
                sb.append(strJoinToString$default);
                sb.append(" AND ");
                sb.append(Companion.DBShareMergeListColumn.COLUMN_CARD_CONVERSATION_ID.getKey());
                sb.append("='");
                sb.append(cardConversationId);
                sb.append('\'');
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[0]);
                if (iCursorRawQuery != null) {
                    ArrayList arrayList = new ArrayList();
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList.add(r3(iCursorRawQuery));
                    }
                    return arrayList;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.imc14.im.mul11.ims3.da.ims5", "q", "java/lang/Exception", ProfileManager.VERSION);
                loge("query error", e);
                getIMMonitor().monitorException2(getSdkContext(), e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            return CollectionsKt__CollectionsKt.emptyList();
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }
}
