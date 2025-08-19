package com.bytedance.im.core.search.split;

import com.bytedance.im.core.abtest.FTSDBAbConfig;
import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.model.TriggerSchema;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseForIMClient;
import com.bytedance.im.core.search.FTSCleanUtil;
import com.bytedance.im.core.search.FTSDBAB;
import com.bytedance.im.core.search.split.FtsSplitSearchMsgBizDao;
import com.bytedance.im.core.search.split.FtsSplitSearchMsgFtsDao;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class FtsSplitDBHelper extends BaseIMDBHelper {

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void K3(SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl, int i, int i2) {
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final int getVersion() {
        return 1;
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
        sb.append("_im_fts_split.db");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FtsSplitDBHelper(IMSdkContext imSdkContext) {
        super(imSdkContext, DbType.SPLIT_FTS, true);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void onCreate(ISQLiteDatabase iSQLiteDatabase) {
        super.onCreate(iSQLiteDatabase);
        if (iSQLiteDatabase == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        getInstance(FtsSplitSearchMsgBizDao.class).getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn : FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.values()) {
            String key = dBFTSSearchMsgBizColumn.getKey();
            linkedHashMap2.put(key, new ColumnSchema(key, "fts_search_msg_biz", dBFTSSearchMsgBizColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn2 = FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_TYPE;
        FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn3 = FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CREATED_TIME;
        linkedHashMap3.put("fsmb_type_created_time_index", new IndexSchema("fsmb_type_created_time_index", "fts_search_msg_biz", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{dBFTSSearchMsgBizColumn2.getKey(), dBFTSSearchMsgBizColumn3.getKey()})));
        linkedHashMap3.put("fsmb_conversation_type_created_time_index", new IndexSchema("fsmb_conversation_type_created_time_index", "fts_search_msg_biz", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_CONVERSATION_ID.getKey(), dBFTSSearchMsgBizColumn2.getKey(), dBFTSSearchMsgBizColumn3.getKey()})));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE TRIGGER IF NOT EXISTS ");
        sb.append("fsmb_ad");
        sb.append(" AFTER DELETE ON fts_search_msg_biz BEGIN ");
        sb.append("DELETE FROM fts_msg_index_table_new WHERE fts_msg_index_table_new.rowid=OLD.rowid;");
        sb.append(" END;");
        linkedHashMap4.put("fsmb_ad", new TriggerSchema("fsmb_ad", StringBuilderCache.release(sb)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("INSERT OR REPLACE INTO fts_msg_index_table_new (rowid, search_content) VALUES (NEW.rowid, NEW.");
        FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn4 = FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.COLUMN_SEARCH_CONTENT;
        sb2.append(dBFTSSearchMsgBizColumn4.getKey());
        sb2.append(");");
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CREATE TRIGGER IF NOT EXISTS ");
        sb3.append("fsmb_au");
        sb3.append(" AFTER UPDATE ON fts_search_msg_biz BEGIN ");
        sb3.append(strRelease);
        sb3.append(" END;");
        linkedHashMap4.put("fsmb_au", new TriggerSchema("fsmb_au", StringBuilderCache.release(sb3)));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("INSERT OR REPLACE INTO fts_msg_index_table_new (rowid, search_content) VALUES (NEW.rowid, NEW.");
        sb4.append(dBFTSSearchMsgBizColumn4.getKey());
        sb4.append(");");
        String strRelease2 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("CREATE TRIGGER IF NOT EXISTS fsmb_ai AFTER INSERT ON fts_search_msg_biz BEGIN ");
        sb5.append(strRelease2);
        sb5.append(" END;");
        linkedHashMap4.put("fsmb_ai", new TriggerSchema("fsmb_ai", StringBuilderCache.release(sb5)));
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS fts_search_msg_biz (");
        FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn[] dBFTSSearchMsgBizColumnArrValues = FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn.values();
        int length = dBFTSSearchMsgBizColumnArrValues.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            FtsSplitSearchMsgBizDao.DBFTSSearchMsgBizColumn dBFTSSearchMsgBizColumn5 = dBFTSSearchMsgBizColumnArrValues[i];
            int i3 = i2 + 1;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(dBFTSSearchMsgBizColumn5.getKey());
            sb7.append(' ');
            sb7.append(dBFTSSearchMsgBizColumn5.getTypeAndConstraint());
            sb6.append(StringBuilderCache.release(sb7));
            if (i2 < dBFTSSearchMsgBizColumnArrValues.length - 1) {
                sb6.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb6.append(")");
            }
            i++;
            i2 = i3;
        }
        String string = sb6.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        TableSchema tableSchema = new TableSchema("fts_search_msg_biz", linkedHashMap2, linkedHashMap3, linkedHashMap4, string);
        linkedHashMap.put(tableSchema.LIZ, tableSchema);
        MultiInstanceBaseForIMClient multiInstanceBaseForIMClient = (MultiInstanceBaseForIMClient) getInstance(FtsSplitSearchMsgFtsDao.class);
        multiInstanceBaseForIMClient.getClass();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        for (FtsSplitSearchMsgFtsDao.DBFTSSearchMsgNewColumn dBFTSSearchMsgNewColumn : FtsSplitSearchMsgFtsDao.DBFTSSearchMsgNewColumn.values()) {
            String key2 = dBFTSSearchMsgNewColumn.getKey();
            linkedHashMap5.put(key2, new ColumnSchema(key2, "fts_msg_index_table_new", ""));
        }
        ArrayList arrayList = new ArrayList();
        FTSCleanUtil.LIZ.getClass();
        FTSCleanUtil.LIZ("fts_msg_index_table_new", arrayList);
        StringBuilder sb8 = new StringBuilder();
        FTSDBAbConfig fTSDBAbConfigLIZ = FTSDBAB.LIZ(multiInstanceBaseForIMClient.imSdkContext);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("CREATE VIRTUAL TABLE IF NOT EXISTS fts_msg_index_table_new USING fts");
        sb9.append(fTSDBAbConfigLIZ.LIZLLL());
        sb9.append("(tokenize=");
        sb9.append(fTSDBAbConfigLIZ.LIZJ());
        sb9.append(',');
        sb8.append(StringBuilderCache.release(sb9));
        FtsSplitSearchMsgFtsDao.DBFTSSearchMsgNewColumn[] dBFTSSearchMsgNewColumnArrValues = FtsSplitSearchMsgFtsDao.DBFTSSearchMsgNewColumn.values();
        int length2 = dBFTSSearchMsgNewColumnArrValues.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length2) {
            int i6 = i5 + 1;
            sb8.append(dBFTSSearchMsgNewColumnArrValues[i4].getKey());
            if (i5 < dBFTSSearchMsgNewColumnArrValues.length - 1) {
                sb8.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb8.append(")");
            }
            i4++;
            i5 = i6;
        }
        String string2 = sb8.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        arrayList.add(string2);
        TableSchema tableSchema2 = new TableSchema("fts_msg_index_table_new", linkedHashMap5, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), string2, arrayList);
        linkedHashMap.put(tableSchema2.LIZ, tableSchema2);
        MultiInstanceBaseForIMClient multiInstanceBaseForIMClient2 = (MultiInstanceBaseForIMClient) getInstance(FtsSplitSearchGroupDao.class);
        multiInstanceBaseForIMClient2.getClass();
        HashMap map = new HashMap();
        map.put("fts_name", new ColumnSchema("fts_name", "fts_group_index_table", ""));
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        ArrayList arrayList2 = new ArrayList();
        FTSCleanUtil.LIZ.getClass();
        FTSCleanUtil.LIZ("fts_group_index_table", arrayList2);
        StringBuilder sb10 = new StringBuilder("CREATE VIRTUAL TABLE IF NOT EXISTS fts_group_index_table USING fts");
        FTSDBAbConfig fTSDBAbConfigLIZ2 = FTSDBAB.LIZ(multiInstanceBaseForIMClient2.imSdkContext);
        int iLIZLLL = fTSDBAbConfigLIZ2.LIZLLL();
        String strLIZJ = fTSDBAbConfigLIZ2.LIZJ();
        sb10.append(iLIZLLL);
        sb10.append("(tokenize=");
        sb10.append(strLIZJ);
        sb10.append(",fts_name);");
        String string3 = sb10.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        arrayList2.add(string3);
        TableSchema tableSchema3 = new TableSchema("fts_group_index_table", map, mapEmptyMap, MapsKt__MapsKt.emptyMap(), string3, arrayList2);
        linkedHashMap.put(tableSchema3.LIZ, tableSchema3);
        DbSchema dbSchema = new DbSchema(E3(), linkedHashMap);
        B3(iSQLiteDatabase, dbSchema);
        z3(iSQLiteDatabase, dbSchema);
        C3(iSQLiteDatabase, dbSchema);
        getSPUtils().W4(Boolean.TRUE, "exists_fts_split_db");
    }
}
