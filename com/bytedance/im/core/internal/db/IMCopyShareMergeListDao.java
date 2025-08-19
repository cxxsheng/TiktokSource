package com.bytedance.im.core.internal.db;

import X.InterfaceC20443614sJ;
import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.base.IMDBProxy;
import com.bytedance.im.core.internal.db.base.SingleDaoProvider;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMCopyShareMergeListDao extends SingleDaoProvider implements InterfaceC20443614sJ {

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class DBCopyShareMergeListColumn implements MarkDb {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ DBCopyShareMergeListColumn[] $VALUES;
            public static final DBCopyShareMergeListColumn COLUMN_CARD_CONVERSATION_ID;
            public static final DBCopyShareMergeListColumn COLUMN_CREATED_TIME;
            public static final DBCopyShareMergeListColumn COLUMN_KEY;
            public static final DBCopyShareMergeListColumn COLUMN_MSG_DATA;
            public static final DBCopyShareMergeListColumn COLUMN_MSG_ID;
            public static final DBCopyShareMergeListColumn COLUMN_ORIGIN_SERVER_ID;
            public static final DBCopyShareMergeListColumn COLUMN_REQUEST_TIME;
            public final String key;
            public final String type;

            public static EnumEntries<DBCopyShareMergeListColumn> getEntries() {
                return $ENTRIES;
            }

            public final String getKey() {
                return this.key;
            }

            public final String getType() {
                return this.type;
            }

            public static DBCopyShareMergeListColumn[] values() {
                return (DBCopyShareMergeListColumn[]) $VALUES.clone();
            }

            static {
                DBCopyShareMergeListColumn dBCopyShareMergeListColumn = new DBCopyShareMergeListColumn("COLUMN_KEY", 0, "origin_key", "TEXT");
                COLUMN_KEY = dBCopyShareMergeListColumn;
                DBCopyShareMergeListColumn dBCopyShareMergeListColumn2 = new DBCopyShareMergeListColumn("COLUMN_ORIGIN_SERVER_ID", 1, "origin_msg_server_id", "BIGINT");
                COLUMN_ORIGIN_SERVER_ID = dBCopyShareMergeListColumn2;
                DBCopyShareMergeListColumn dBCopyShareMergeListColumn3 = new DBCopyShareMergeListColumn("COLUMN_MSG_ID", 2, "msg_id", "BIGINT");
                COLUMN_MSG_ID = dBCopyShareMergeListColumn3;
                DBCopyShareMergeListColumn dBCopyShareMergeListColumn4 = new DBCopyShareMergeListColumn("COLUMN_CARD_CONVERSATION_ID", 3, "card_conversation_id", "TEXT");
                COLUMN_CARD_CONVERSATION_ID = dBCopyShareMergeListColumn4;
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
                this.type = str3;
            }
        }
    }

    static {
        new Companion();
    }

    @Override // X.InterfaceC20443614sJ
    public final TableSchema getTableSchema() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Companion.DBCopyShareMergeListColumn dBCopyShareMergeListColumn : Companion.DBCopyShareMergeListColumn.values()) {
            String key = dBCopyShareMergeListColumn.getKey();
            linkedHashMap.put(key, new ColumnSchema(key, "copy_share_merge_msg", dBCopyShareMergeListColumn.getType()));
        }
        return new TableSchema("copy_share_merge_msg", linkedHashMap, new LinkedHashMap(), new LinkedHashMap(), getCreator());
    }

    @Override // X.InterfaceC20443614sJ
    public final int LIZIZ() {
        int i = 0;
        try {
            ICursor iCursor = null;
            ICursor iCursorRawQuery = getIMDBProxy().rawQuery("SELECT COUNT(*) FROM copy_share_merge_msg", null);
            if (iCursorRawQuery != null) {
                if (iCursorRawQuery.moveToFirst()) {
                    i = iCursorRawQuery.getInt(0);
                }
                iCursor = iCursorRawQuery;
            }
            getIMDbHelperMultiInstanceExt().close(iCursor);
            return i;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.IMCopyShareMergeListDao", "gshmermscou", "java/lang/Throwable", ProfileManager.VERSION);
                loge("share_merge_new getShareMergeMsgCount", th);
                IMMonitor.LIZLLL(this.imSdkContext, th);
                return i;
            } finally {
                getIMDbHelperMultiInstanceExt().getClass();
            }
        }
    }

    @Override // X.InterfaceC20443614sJ
    public final String getCreator() {
        StringBuilder sb = new StringBuilder("create table if not exists copy_share_merge_msg(");
        for (Companion.DBCopyShareMergeListColumn dBCopyShareMergeListColumn : Companion.DBCopyShareMergeListColumn.values()) {
            sb.append(dBCopyShareMergeListColumn.getKey());
            sb.append(" ");
            sb.append(dBCopyShareMergeListColumn.getType());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append("primary key(");
        sb.append(Companion.DBCopyShareMergeListColumn.COLUMN_KEY.getKey());
        sb.append("));");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMCopyShareMergeListDao(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC20443614sJ
    public final boolean insertOrUpdate(ShareMergeMsgDbModel model) {
        String json;
        Intrinsics.checkNotNullParameter(model, "model");
        ContentValues contentValues = new ContentValues();
        contentValues.put(Companion.DBCopyShareMergeListColumn.COLUMN_KEY.getKey(), y3(model.LJFF, model.getMsgId()));
        contentValues.put(Companion.DBCopyShareMergeListColumn.COLUMN_ORIGIN_SERVER_ID.getKey(), Long.valueOf(model.LJFF));
        contentValues.put(Companion.DBCopyShareMergeListColumn.COLUMN_MSG_ID.getKey(), Long.valueOf(model.getMsgId()));
        contentValues.put(Companion.DBCopyShareMergeListColumn.COLUMN_CARD_CONVERSATION_ID.getKey(), model.getCardConversationId());
        String key = Companion.DBCopyShareMergeListColumn.COLUMN_MSG_DATA.getKey();
        Message msg = model.getMsg();
        if (msg == null) {
            json = "";
        } else {
            msg.getContent();
            json = GsonProtectorUtils.toJson(GsonUtil.getGson(), msg);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        }
        contentValues.put(key, json);
        contentValues.put(Companion.DBCopyShareMergeListColumn.COLUMN_CREATED_TIME.getKey(), Long.valueOf(model.getCreateTime()));
        contentValues.put(Companion.DBCopyShareMergeListColumn.COLUMN_REQUEST_TIME.getKey(), Long.valueOf(model.getRequestTime()));
        long jReplace = getIMDBProxy().replace("copy_share_merge_msg", null, contentValues);
        if (jReplace < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share_merge_new insertOrUpdate failed, ");
            sb.append(model);
            loge(StringBuilderCache.release(sb));
            return false;
        }
        if (jReplace <= 0) {
            return false;
        }
        return true;
    }

    public final ShareMergeMsgDbModel x3(ICursor iCursor) {
        ShareMergeMsgDbModel shareMergeMsgDbModel = new ShareMergeMsgDbModel();
        shareMergeMsgDbModel.setMsgId(iCursor.getLong(iCursor.getColumnIndex(Companion.DBCopyShareMergeListColumn.COLUMN_MSG_ID.getKey())));
        String string = iCursor.getString(iCursor.getColumnIndex(Companion.DBCopyShareMergeListColumn.COLUMN_CARD_CONVERSATION_ID.getKey()));
        if (string == null) {
            string = "";
        }
        shareMergeMsgDbModel.setCardConversationId(string);
        shareMergeMsgDbModel.LJFF = iCursor.getLong(iCursor.getColumnIndex(Companion.DBCopyShareMergeListColumn.COLUMN_ORIGIN_SERVER_ID.getKey()));
        try {
            shareMergeMsgDbModel.setMsg(this.imSdkContext.getBeanCreateService().deserializeMessage(iCursor.getString(iCursor.getColumnIndex(Companion.DBCopyShareMergeListColumn.COLUMN_MSG_DATA.getKey()))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.IMCopyShareMergeListDao", "bumod", "java/lang/Exception", ProfileManager.VERSION);
            loge("buildModel error", e);
        }
        shareMergeMsgDbModel.setCreateTime(iCursor.getLong(iCursor.getColumnIndex(Companion.DBCopyShareMergeListColumn.COLUMN_CREATED_TIME.getKey())));
        shareMergeMsgDbModel.setRequestTime(iCursor.getLong(iCursor.getColumnIndex(Companion.DBCopyShareMergeListColumn.COLUMN_REQUEST_TIME.getKey())));
        return shareMergeMsgDbModel;
    }

    public final String y3(long j, long j2) {
        String str = j + "_" + j2;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    @Override // X.InterfaceC20443614sJ
    public final boolean LJJJIL(Message msg, long j) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentValues contentValues = new ContentValues();
        String key = Companion.DBCopyShareMergeListColumn.COLUMN_MSG_DATA.getKey();
        msg.getContent();
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), msg);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        contentValues.put(key, json);
        IMDBProxy iMDBProxy = getIMDBProxy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Companion.DBCopyShareMergeListColumn.COLUMN_KEY.getKey());
        sb.append("=?");
        if (iMDBProxy.update("copy_share_merge_msg", contentValues, StringBuilderCache.release(sb), new String[]{y3(j, msg.getMsgId())}) != -1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20443614sJ
    public final List<ShareMergeMsgDbModel> LJ(long j, String cardConversationId, List<Long> msgId) {
        Intrinsics.checkNotNullParameter(cardConversationId, "cardConversationId");
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        ICursor iCursorRawQuery = null;
        try {
            try {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(msgId, 10));
                Iterator<T> it = msgId.iterator();
                while (it.hasNext()) {
                    arrayList.add(y3(j, ((Number) it.next()).longValue()));
                }
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "','", "('", "')", 0, null, null, 56, null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("select * from copy_share_merge_msg where ");
                sb.append(Companion.DBCopyShareMergeListColumn.COLUMN_KEY.getKey());
                sb.append(" in ");
                sb.append(strJoinToString$default);
                iCursorRawQuery = getIMDBProxy().rawQuery(StringBuilderCache.release(sb), new String[0]);
                if (iCursorRawQuery != null) {
                    ArrayList arrayList2 = new ArrayList();
                    while (iCursorRawQuery.moveToNext()) {
                        arrayList2.add(x3(iCursorRawQuery));
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("share_merge_new result is ");
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ShareMergeMsgDbModel shareMergeMsgDbModel = (ShareMergeMsgDbModel) it2.next();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(shareMergeMsgDbModel.LJFF);
                        sb3.append(shareMergeMsgDbModel.getCardConversationId());
                        sb3.append(shareMergeMsgDbModel.getMsgId());
                        arrayList3.add(StringBuilderCache.release(sb3));
                    }
                    sb2.append(arrayList3);
                    logi("IMCopyShareMergeListDao", sb2.toString());
                    return arrayList2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.IMCopyShareMergeListDao", "q", "java/lang/Exception", ProfileManager.VERSION);
                loge("share_merge_new query error", e);
                IMMonitor.LIZLLL(this.imSdkContext, e);
            }
            getIMDBHelper().close(iCursorRawQuery);
            return CollectionsKt__CollectionsKt.emptyList();
        } finally {
            getIMDBHelper().close(iCursorRawQuery);
        }
    }
}
