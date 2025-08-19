package com.bytedance.im.core.internal.db.splitdb;

import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkDbUpgradeOptSettings;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationCoreDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationKvDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationMemberDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationMemberReadDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationSettingDao;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.delegate.IOpenHelper;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMConvDBHelper extends BaseIMDBHelper {

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final int getVersion() {
        return 6;
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void onDowngrade(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final String E3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(G3());
        sb.append("encrypted_");
        sb.append(I3());
        sb.append("_im_conversation_v2.db");
        return StringBuilderCache.release(sb);
    }

    public final DbSchema getDbSchema() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = n3();
        splitDbIMConversationDaoN3.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (SplitDbIMConversationDao.DBConversationColumn dBConversationColumn : SplitDbIMConversationDao.DBConversationColumn.values()) {
            String key = dBConversationColumn.getKey();
            linkedHashMap2.put(key, new ColumnSchema(key, "conversation_list", dBConversationColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("conversation_list_deleted_stranger_sort_order_index", new IndexSchema("conversation_list_deleted_stranger_sort_order_index", "conversation_list", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey(), SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey(), SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey()})));
        TableSchema tableSchema = new TableSchema("conversation_list", linkedHashMap2, linkedHashMap3, MapsKt__MapsKt.emptyMap(), splitDbIMConversationDaoN3.getCreator());
        linkedHashMap.put(tableSchema.LIZ, tableSchema);
        SplitDbIMConversationCoreDao splitDbIMConversationCoreDaoM3 = m3();
        splitDbIMConversationCoreDaoM3.getClass();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (SplitDbIMConversationCoreDao.DBConversationCoreColumn dBConversationCoreColumn : SplitDbIMConversationCoreDao.DBConversationCoreColumn.values()) {
            String key2 = dBConversationCoreColumn.getKey();
            linkedHashMap4.put(key2, new ColumnSchema(key2, "conversation_core", dBConversationCoreColumn.getTypeAndConstraint()));
        }
        TableSchema tableSchema2 = new TableSchema("conversation_core", linkedHashMap4, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), splitDbIMConversationCoreDaoM3.getCreator());
        linkedHashMap.put(tableSchema2.LIZ, tableSchema2);
        SplitDbIMConversationSettingDao splitDbIMConversationSettingDaoQ3 = q3();
        splitDbIMConversationSettingDaoQ3.getClass();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        for (SplitDbIMConversationSettingDao.DBConversationSettingColumn dBConversationSettingColumn : SplitDbIMConversationSettingDao.DBConversationSettingColumn.values()) {
            String key3 = dBConversationSettingColumn.getKey();
            linkedHashMap5.put(key3, new ColumnSchema(key3, "conversation_setting", dBConversationSettingColumn.getTypeAndConstraint()));
        }
        TableSchema tableSchema3 = new TableSchema("conversation_setting", linkedHashMap5, new LinkedHashMap(), new LinkedHashMap(), splitDbIMConversationSettingDaoQ3.getCreator());
        linkedHashMap.put(tableSchema3.LIZ, tableSchema3);
        SplitDbIMConversationKvDao splitDbIMConversationKvDao = (SplitDbIMConversationKvDao) getInstance(SplitDbIMConversationKvDao.class);
        splitDbIMConversationKvDao.getClass();
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        for (SplitDbIMConversationKvDao.DBConversationKvColumn dBConversationKvColumn : SplitDbIMConversationKvDao.DBConversationKvColumn.values()) {
            String key4 = dBConversationKvColumn.getKey();
            linkedHashMap6.put(key4, new ColumnSchema(key4, "conversation_kv", dBConversationKvColumn.getTypeAndConstraint()));
        }
        TableSchema tableSchema4 = new TableSchema("conversation_kv", linkedHashMap6, new LinkedHashMap(), new LinkedHashMap(), splitDbIMConversationKvDao.getCreator());
        linkedHashMap.put(tableSchema4.LIZ, tableSchema4);
        SplitDbIMConversationMemberDao splitDbIMConversationMemberDaoO3 = o3();
        splitDbIMConversationMemberDaoO3.getClass();
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        for (SplitDbIMConversationMemberDao.DBConversationMemberColumn dBConversationMemberColumn : SplitDbIMConversationMemberDao.DBConversationMemberColumn.values()) {
            String key5 = dBConversationMemberColumn.getKey();
            linkedHashMap7.put(key5, new ColumnSchema(key5, "participant", dBConversationMemberColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        linkedHashMap8.put("participant_user_index", new IndexSchema("participant_user_index", "participant", CollectionsKt__CollectionsJVMKt.listOf(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_USER_ID.getKey())));
        SplitDbIMConversationMemberDao.DBConversationMemberColumn dBConversationMemberColumn2 = SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID;
        linkedHashMap8.put("participant_conversation_index", new IndexSchema("participant_conversation_index", "participant", CollectionsKt__CollectionsJVMKt.listOf(dBConversationMemberColumn2.getKey())));
        linkedHashMap8.put("participant_conversation_sort_order_index", new IndexSchema("participant_conversation_sort_order_index", "participant", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{dBConversationMemberColumn2.getKey(), SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey()})));
        TableSchema tableSchema5 = new TableSchema("participant", linkedHashMap7, linkedHashMap8, new LinkedHashMap(), splitDbIMConversationMemberDaoO3.getCreator());
        linkedHashMap.put(tableSchema5.LIZ, tableSchema5);
        SplitDbIMConversationMemberReadDao splitDbIMConversationMemberReadDaoP3 = p3();
        splitDbIMConversationMemberReadDaoP3.getClass();
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        for (SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn dBConversationMemberReadColumn : SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.values()) {
            String key6 = dBConversationMemberReadColumn.getKey();
            linkedHashMap9.put(key6, new ColumnSchema(key6, "participant_read", dBConversationMemberReadColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        linkedHashMap10.put("participant_read_conversation_index", new IndexSchema("participant_read_conversation_index", "participant_read", CollectionsKt__CollectionsJVMKt.listOf(SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.COLUMN_CONVERSATION_ID.getKey())));
        TableSchema tableSchema6 = new TableSchema("participant_read", linkedHashMap9, linkedHashMap10, new LinkedHashMap(), splitDbIMConversationMemberReadDaoP3.getCreator());
        linkedHashMap.put(tableSchema6.LIZ, tableSchema6);
        TableSchema tableSchema7 = j3().getTableSchema();
        linkedHashMap.put(tableSchema7.LIZ, tableSchema7);
        TableSchema tableSchema8 = k3().getTableSchema();
        linkedHashMap.put(tableSchema8.LIZ, tableSchema8);
        return new DbSchema(E3(), linkedHashMap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMConvDBHelper(IMSdkContext imSdkContext) {
        super(imSdkContext, DbType.CONV, true);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void y3(IOpenHelper iOpenHelper) {
        if (iOpenHelper != null) {
            boolean zW3 = getSPUtils().W3();
            IMSdkContext context = this.imSdkContext;
            Intrinsics.checkNotNullParameter(context, "context");
            boolean z = !context.isPigeon();
            ABSettingsManager.LIZ.getClass();
            if (ABSettingsManager.LIZ(context, "im_sdk_fix_duplicate_conv_member", z, true)) {
                if (zW3) {
                    getBridge().getHostUtils().postTaskAfterBootFinish("fixDuplicateConvMemberIfNeed", new ALambdaS566S0200000_41(this, iOpenHelper, 31));
                }
            } else {
                if (zW3) {
                    return;
                }
                getBridge().getHostUtils().postTaskAfterBootFinish("fixDuplicateConvMemberIfNeed", new ALambdaS566S0200000_41(this, iOpenHelper, 32));
            }
        }
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void onCreate(ISQLiteDatabase iSQLiteDatabase) {
        super.onCreate(iSQLiteDatabase);
        if (iSQLiteDatabase == null) {
            return;
        }
        if (ImSdkDbUpgradeOptSettings.LIZ(this.imSdkContext)) {
            DbSchema dbSchema = getDbSchema();
            B3(iSQLiteDatabase, dbSchema);
            z3(iSQLiteDatabase, dbSchema);
            C3(iSQLiteDatabase, dbSchema);
            return;
        }
        iSQLiteDatabase.execSQL(n3().getCreator());
        iSQLiteDatabase.execSQL(m3().getCreator());
        iSQLiteDatabase.execSQL(q3().getCreator());
        iSQLiteDatabase.execSQL(((SplitDbIMConversationKvDao) getInstance(SplitDbIMConversationKvDao.class)).getCreator());
        iSQLiteDatabase.execSQL(j3().getCreator());
        iSQLiteDatabase.execSQL(k3().getCreator());
        iSQLiteDatabase.execSQL(o3().getCreator());
        iSQLiteDatabase.execSQL(p3().getCreator());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create_time_");
        sb.append(System.currentTimeMillis());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE TABLE IF NOT EXISTS ");
        sb2.append(strRelease);
        sb2.append("(id INTEGER)");
        iSQLiteDatabase.execSQL(StringBuilderCache.release(sb2));
        n3().getClass();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CREATE INDEX IF NOT EXISTS conversation_list_deleted_stranger_sort_order_index ON conversation_list(");
        sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
        sb3.append(',');
        sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
        sb3.append(',');
        sb3.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey());
        sb3.append(')');
        iSQLiteDatabase.execSQL(StringBuilderCache.release(sb3));
        m3().getClass();
        q3().getClass();
        getInstance(SplitDbIMConversationKvDao.class).getClass();
        o3().getClass();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("CREATE INDEX IF NOT EXISTS participant_user_index ON participant(");
        sb4.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_USER_ID.getKey());
        sb4.append(");");
        int i = 0;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("CREATE INDEX IF NOT EXISTS participant_conversation_index ON participant(");
        SplitDbIMConversationMemberDao.DBConversationMemberColumn dBConversationMemberColumn = SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID;
        sb5.append(dBConversationMemberColumn.getKey());
        sb5.append(");");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("CREATE INDEX IF NOT EXISTS participant_conversation_sort_order_index ON participant(");
        sb6.append(dBConversationMemberColumn.getKey());
        sb6.append(',');
        sb6.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
        sb6.append(");");
        String[] strArr = {StringBuilderCache.release(sb4), StringBuilderCache.release(sb5), StringBuilderCache.release(sb6)};
        do {
            iSQLiteDatabase.execSQL(strArr[i]);
            i++;
        } while (i < 3);
        p3().getClass();
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("CREATE INDEX IF NOT EXISTS participant_read_conversation_index ON participant_read(");
        sb7.append(SplitDbIMConversationMemberReadDao.DBConversationMemberReadColumn.COLUMN_CONVERSATION_ID.getKey());
        sb7.append(");");
        iSQLiteDatabase.execSQL(StringBuilderCache.release(sb7));
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void K3(SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl, int i, int i2) {
        if (sQLiteDatabaseWCDB2Impl == null) {
            return;
        }
        if (i < 2) {
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn = SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_IN_STRANGER_BOX;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn.getKey(), dBConversationColumn.getTypeAndConstraint());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CREATE INDEX IF NOT EXISTS participant_conversation_sort_order_index ON participant(");
            sb.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_CONVERSATION_ID.getKey());
            sb.append(',');
            sb.append(SplitDbIMConversationMemberDao.DBConversationMemberColumn.COLUMN_SORT_ORDER.getKey());
            sb.append(')');
            D3(sQLiteDatabaseWCDB2Impl, StringBuilderCache.release(sb));
        } else {
            if (i >= 3) {
                if (i >= 4) {
                    if (i >= 5) {
                        if (i >= 6) {
                            return;
                        }
                    }
                    SplitDbIMConversationDao.DBConversationColumn dBConversationColumn2 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS;
                    BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn2.getKey(), dBConversationColumn2.getTypeAndConstraint());
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CREATE INDEX IF NOT EXISTS conversation_list_deleted_stranger_sort_order_index ON conversation_list(");
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
                sb2.append(',');
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
                sb2.append(',');
                sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey());
                sb2.append(')');
                D3(sQLiteDatabaseWCDB2Impl, StringBuilderCache.release(sb2));
                SplitDbIMConversationDao.DBConversationColumn dBConversationColumn22 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS;
                BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn22.getKey(), dBConversationColumn22.getTypeAndConstraint());
            }
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn3 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_UUID;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn3.getKey(), dBConversationColumn3.getTypeAndConstraint());
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn4 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_ID;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn4.getKey(), dBConversationColumn4.getTypeAndConstraint());
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn5 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn5.getKey(), dBConversationColumn5.getTypeAndConstraint());
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn6 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn6.getKey(), dBConversationColumn6.getTypeAndConstraint());
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn7 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn7.getKey(), dBConversationColumn7.getTypeAndConstraint());
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn8 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn8.getKey(), dBConversationColumn8.getTypeAndConstraint());
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn9 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn9.getKey(), dBConversationColumn9.getTypeAndConstraint());
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn10 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn10.getKey(), dBConversationColumn10.getTypeAndConstraint());
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn11 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn11.getKey(), dBConversationColumn11.getTypeAndConstraint());
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn12 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn12.getKey(), dBConversationColumn12.getTypeAndConstraint());
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("CREATE INDEX IF NOT EXISTS conversation_list_deleted_stranger_sort_order_index ON conversation_list(");
            sb22.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
            sb22.append(',');
            sb22.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
            sb22.append(',');
            sb22.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey());
            sb22.append(')');
            D3(sQLiteDatabaseWCDB2Impl, StringBuilderCache.release(sb22));
            SplitDbIMConversationDao.DBConversationColumn dBConversationColumn222 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS;
            BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn222.getKey(), dBConversationColumn222.getTypeAndConstraint());
        }
        D3(sQLiteDatabaseWCDB2Impl, j3().getCreator());
        D3(sQLiteDatabaseWCDB2Impl, k3().getCreator());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("IMConvDb update from ");
        sb3.append(i);
        sb3.append(" to ");
        sb3.append(i2);
        sb3.append(" success");
        logi(StringBuilderCache.release(sb3));
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn32 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_UUID;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn32.getKey(), dBConversationColumn32.getTypeAndConstraint());
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn42 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_MSG_ID;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn42.getKey(), dBConversationColumn42.getTypeAndConstraint());
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn52 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_ROOT_CONV_SHORT_ID;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn52.getKey(), dBConversationColumn52.getTypeAndConstraint());
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn62 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_BADGE_COUNT;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn62.getKey(), dBConversationColumn62.getTypeAndConstraint());
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn72 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_READ_BADGE_COUNT;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn72.getKey(), dBConversationColumn72.getTypeAndConstraint());
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn82 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_TOTAL_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn82.getKey(), dBConversationColumn82.getTypeAndConstraint());
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn92 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_BADGE_COUNT;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn92.getKey(), dBConversationColumn92.getTypeAndConstraint());
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn102 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_READ_BADGE_COUNT;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn102.getKey(), dBConversationColumn102.getTypeAndConstraint());
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn112 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_IMPORTANT_UNREAD_BADGE_COUNT;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn112.getKey(), dBConversationColumn112.getTypeAndConstraint());
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn122 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_MESSAGE_COUNT;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn122.getKey(), dBConversationColumn122.getTypeAndConstraint());
        StringBuilder sb222 = StringBuilderCache.get();
        sb222.append("CREATE INDEX IF NOT EXISTS conversation_list_deleted_stranger_sort_order_index ON conversation_list(");
        sb222.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey());
        sb222.append(',');
        sb222.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_IS_STRANGER.getKey());
        sb222.append(',');
        sb222.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_SORT_ORDER.getKey());
        sb222.append(')');
        D3(sQLiteDatabaseWCDB2Impl, StringBuilderCache.release(sb222));
        SplitDbIMConversationDao.DBConversationColumn dBConversationColumn2222 = SplitDbIMConversationDao.DBConversationColumn.COLUMN_THREAD_SUBSCRIBE_STATUS;
        BaseIMDBHelper.w3(this, sQLiteDatabaseWCDB2Impl, "conversation_list", dBConversationColumn2222.getKey(), dBConversationColumn2222.getTypeAndConstraint());
    }
}
