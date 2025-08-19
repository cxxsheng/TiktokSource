package com.bytedance.im.core.internal.db.splitdb;

import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkDbUpgradeOptSettings;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMCopyShareMergeListDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMShareMergeListDao;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMInfoDBHelper extends BaseIMDBHelper {

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final int getVersion() {
        return 3;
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
        sb.append("_im_info_v2.db");
        return StringBuilderCache.release(sb);
    }

    public final DbSchema getDbSchema() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SplitDbIMShareMergeListDao splitDbIMShareMergeListDaoV3 = v3();
        splitDbIMShareMergeListDaoV3.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (SplitDbIMShareMergeListDao.DBShareMergeListColumn dBShareMergeListColumn : SplitDbIMShareMergeListDao.DBShareMergeListColumn.values()) {
            String key = dBShareMergeListColumn.getKey();
            linkedHashMap2.put(key, new ColumnSchema(key, "share_merge_msg", dBShareMergeListColumn.getTypeAndConstraint()));
        }
        TableSchema tableSchema = new TableSchema("share_merge_msg", linkedHashMap2, new LinkedHashMap(), new LinkedHashMap(), splitDbIMShareMergeListDaoV3.getCreator());
        linkedHashMap.put(tableSchema.LIZ, tableSchema);
        SplitDbIMCopyShareMergeListDao splitDbIMCopyShareMergeListDaoG3 = g3();
        splitDbIMCopyShareMergeListDaoG3.getClass();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn dBCopyShareMergeListColumn : SplitDbIMCopyShareMergeListDao.DBCopyShareMergeListColumn.values()) {
            String key2 = dBCopyShareMergeListColumn.getKey();
            linkedHashMap3.put(key2, new ColumnSchema(key2, "copy_share_merge_msg", dBCopyShareMergeListColumn.getTypeAndConstraint()));
        }
        TableSchema tableSchema2 = new TableSchema("copy_share_merge_msg", linkedHashMap3, new LinkedHashMap(), new LinkedHashMap(), splitDbIMCopyShareMergeListDaoG3.getCreator());
        linkedHashMap.put(tableSchema2.LIZ, tableSchema2);
        return new DbSchema(E3(), linkedHashMap);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMInfoDBHelper(IMSdkContext imSdkContext) {
        super(imSdkContext, DbType.SPLIT_INFO, true);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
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
        iSQLiteDatabase.execSQL(v3().getCreator());
        iSQLiteDatabase.execSQL(g3().getCreator());
        v3().getClass();
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void K3(SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl, int i, int i2) {
        if (i < 3 && sQLiteDatabaseWCDB2Impl != null) {
            D3(sQLiteDatabaseWCDB2Impl, g3().getCreator());
        }
    }
}
