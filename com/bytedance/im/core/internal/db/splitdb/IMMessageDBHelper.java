package com.bytedance.im.core.internal.db.splitdb;

import com.bytedance.im.core.db.model.ColumnSchema;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.model.IndexSchema;
import com.bytedance.im.core.db.model.TableSchema;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkDbUpgradeOptSettings;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMAttachmentDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMentionDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgKvDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgPropertyDao;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMMessageDBHelper extends BaseIMDBHelper {
    public static final Companion h = new Companion();
    public final int g;

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final int getVersion() {
        return 4;
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void onDowngrade(ISQLiteDatabase iSQLiteDatabase, int i, int i2) {
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final void J3() {
        SPUtils sPUtils = getSPUtils();
        sPUtils.a.putLong(sPUtils.u3(this.g), -1L);
    }

    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    public final String E3() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(G3());
        sb.append("encrypted_");
        sb.append(I3());
        sb.append("_im_message_");
        sb.append(this.g);
        sb.append("_v2.db");
        return StringBuilderCache.release(sb);
    }

    public final DbSchema getDbSchema() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Companion companion = h;
        int i = this.g;
        companion.getClass();
        Iterator it = ((ArrayList) Companion.LIZIZ(i)).iterator();
        while (it.hasNext()) {
            String tableName = (String) it.next();
            SplitDbIMMsgDao splitDbIMMsgDaoS3 = s3();
            splitDbIMMsgDaoS3.getClass();
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (SplitDbIMMsgDao.DBMsgColumn dBMsgColumn : SplitDbIMMsgDao.DBMsgColumn.values()) {
                String key = dBMsgColumn.getKey();
                linkedHashMap2.put(key, new ColumnSchema(key, tableName, dBMsgColumn.getTypeAndConstraint()));
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tableName);
            sb.append("_server_id_index");
            String strRelease = StringBuilderCache.release(sb);
            linkedHashMap3.put(strRelease, new IndexSchema(strRelease, tableName, CollectionsKt__CollectionsJVMKt.listOf(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.getKey())));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(tableName);
            sb2.append("_conversation_index_v1_index");
            String strRelease2 = StringBuilderCache.release(sb2);
            SplitDbIMMsgDao.DBMsgColumn dBMsgColumn2 = SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID;
            linkedHashMap3.put(strRelease2, new IndexSchema(strRelease2, tableName, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{dBMsgColumn2.getKey(), SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1.getKey()})));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(tableName);
            sb3.append("_conversation_index_v2_index");
            String strRelease3 = StringBuilderCache.release(sb3);
            linkedHashMap3.put(strRelease3, new IndexSchema(strRelease3, tableName, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{dBMsgColumn2.getKey(), SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2.getKey()})));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(tableName);
            sb4.append("_conversation_order_index_created_time_index");
            String strRelease4 = StringBuilderCache.release(sb4);
            linkedHashMap3.put(strRelease4, new IndexSchema(strRelease4, tableName, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{dBMsgColumn2.getKey(), SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey(), SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey()})));
            TableSchema tableSchema = new TableSchema(tableName, linkedHashMap2, linkedHashMap3, MapsKt__MapsKt.emptyMap(), splitDbIMMsgDaoS3.I3(tableName));
            linkedHashMap.put(tableSchema.LIZ, tableSchema);
        }
        SplitDbIMAttachmentDao splitDbIMAttachmentDaoL3 = l3();
        splitDbIMAttachmentDaoL3.getClass();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (SplitDbIMAttachmentDao.DBAttachmentColumn dBAttachmentColumn : SplitDbIMAttachmentDao.DBAttachmentColumn.values()) {
            String key2 = dBAttachmentColumn.getKey();
            linkedHashMap4.put(key2, new ColumnSchema(key2, "attachment", dBAttachmentColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("attachment_uuid_index", new IndexSchema("attachment_uuid_index", "attachment", CollectionsKt__CollectionsJVMKt.listOf(SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_UUID.getKey())));
        TableSchema tableSchema2 = new TableSchema("attachment", linkedHashMap4, linkedHashMap5, MapsKt__MapsKt.emptyMap(), splitDbIMAttachmentDaoL3.getCreator());
        linkedHashMap.put(tableSchema2.LIZ, tableSchema2);
        SplitDbIMMsgKvDao splitDbIMMsgKvDaoT3 = t3();
        splitDbIMMsgKvDaoT3.getClass();
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        for (SplitDbIMMsgKvDao.DBMsgKvColumn dBMsgKvColumn : SplitDbIMMsgKvDao.DBMsgKvColumn.values()) {
            String key3 = dBMsgKvColumn.getKey();
            linkedHashMap6.put(key3, new ColumnSchema(key3, "message_kv", dBMsgKvColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("message_kv_key_index", new IndexSchema("message_kv_key_index", "message_kv", CollectionsKt__CollectionsJVMKt.listOf(SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_KEY.getKey())));
        TableSchema tableSchema3 = new TableSchema("message_kv", linkedHashMap6, linkedHashMap7, MapsKt__MapsKt.emptyMap(), splitDbIMMsgKvDaoT3.getCreator());
        linkedHashMap.put(tableSchema3.LIZ, tableSchema3);
        SplitDbIMMsgPropertyDao splitDbIMMsgPropertyDaoU3 = u3();
        splitDbIMMsgPropertyDaoU3.getClass();
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        for (SplitDbIMMsgPropertyDao.DBMsgPropertyColumn dBMsgPropertyColumn : SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.values()) {
            String key4 = dBMsgPropertyColumn.getKey();
            linkedHashMap8.put(key4, new ColumnSchema(key4, "msg_property_new", dBMsgPropertyColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        linkedHashMap9.put("msg_property_new_uuid_create_time", new IndexSchema("msg_property_new_uuid_create_time", "msg_property_new", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey(), SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CREATE_TIME.getKey()})));
        TableSchema tableSchema4 = new TableSchema("msg_property_new", linkedHashMap8, linkedHashMap9, MapsKt__MapsKt.emptyMap(), splitDbIMMsgPropertyDaoU3.getCreator());
        linkedHashMap.put(tableSchema4.LIZ, tableSchema4);
        SplitDbIMMentionDao splitDbIMMentionDaoR3 = r3();
        splitDbIMMentionDaoR3.getClass();
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        for (SplitDbIMMentionDao.DBMentionColumn dBMentionColumn : SplitDbIMMentionDao.DBMentionColumn.values()) {
            String key5 = dBMentionColumn.getKey();
            linkedHashMap10.put(key5, new ColumnSchema(key5, "mention", dBMentionColumn.getTypeAndConstraint()));
        }
        LinkedHashMap linkedHashMap11 = new LinkedHashMap();
        linkedHashMap11.put("mention_conversation_created_time_index", new IndexSchema("mention_conversation_created_time_index", "mention", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{SplitDbIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.getKey(), SplitDbIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.getKey()})));
        TableSchema tableSchema5 = new TableSchema("mention", linkedHashMap10, linkedHashMap11, new LinkedHashMap(), splitDbIMMentionDaoR3.getCreator());
        linkedHashMap.put(tableSchema5.LIZ, tableSchema5);
        return new DbSchema(E3(), linkedHashMap);
    }

    /* loaded from: classes35.dex */
    public static final class Companion {
        public static List LIZIZ(int i) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(LIZ(i, 0));
            return arrayList;
        }

        public static String LIZ(int i, int i2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg_");
            sb.append(i);
            sb.append('_');
            sb.append(i2);
            return StringBuilderCache.release(sb);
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
        Companion companion = h;
        int i = this.g;
        companion.getClass();
        int i2 = 0;
        String tableName = Companion.LIZ(i, 0);
        iSQLiteDatabase.execSQL(s3().I3(tableName));
        s3().getClass();
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CREATE INDEX IF NOT EXISTS ");
        sb.append(tableName);
        sb.append("_server_id_index ON ");
        sb.append(tableName);
        sb.append('(');
        sb.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.getKey());
        sb.append(')');
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CREATE INDEX IF NOT EXISTS ");
        sb2.append(tableName);
        sb2.append("_conversation_index_v1_index ON ");
        sb2.append(tableName);
        sb2.append('(');
        SplitDbIMMsgDao.DBMsgColumn dBMsgColumn = SplitDbIMMsgDao.DBMsgColumn.COLUMN_CONVERSATION_ID;
        sb2.append(dBMsgColumn.getKey());
        sb2.append(',');
        sb2.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V1.getKey());
        sb2.append(')');
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CREATE INDEX IF NOT EXISTS ");
        sb3.append(tableName);
        sb3.append("_conversation_index_v2_index ON ");
        sb3.append(tableName);
        sb3.append('(');
        sb3.append(dBMsgColumn.getKey());
        sb3.append(',');
        sb3.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_INDEX_V2.getKey());
        sb3.append(')');
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("CREATE INDEX IF NOT EXISTS ");
        sb4.append(tableName);
        sb4.append("_conversation_order_index_created_time_index ON ");
        sb4.append(tableName);
        sb4.append('(');
        sb4.append(dBMsgColumn.getKey());
        sb4.append(',');
        sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_ORDER_INDEX.getKey());
        sb4.append(',');
        sb4.append(SplitDbIMMsgDao.DBMsgColumn.COLUMN_CREATED_TIME.getKey());
        sb4.append(')');
        String[] strArr = {StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3), StringBuilderCache.release(sb4)};
        do {
            iSQLiteDatabase.execSQL(strArr[i2]);
            i2++;
        } while (i2 < 4);
        iSQLiteDatabase.execSQL(l3().getCreator());
        iSQLiteDatabase.execSQL(u3().getCreator());
        iSQLiteDatabase.execSQL(t3().getCreator());
        iSQLiteDatabase.execSQL(r3().getCreator());
        l3().getClass();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("CREATE INDEX IF NOT EXISTS attachment_uuid_index ON attachment(");
        sb5.append(SplitDbIMAttachmentDao.DBAttachmentColumn.COLUMN_UUID.getKey());
        sb5.append(')');
        iSQLiteDatabase.execSQL(StringBuilderCache.release(sb5));
        u3().getClass();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("CREATE INDEX IF NOT EXISTS msg_property_new_uuid_create_time ON msg_property_new(");
        sb6.append(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_MSG_UUID.getKey());
        sb6.append(',');
        sb6.append(SplitDbIMMsgPropertyDao.DBMsgPropertyColumn.COLUMN_CREATE_TIME.getKey());
        sb6.append(')');
        iSQLiteDatabase.execSQL(StringBuilderCache.release(sb6));
        t3().getClass();
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("CREATE INDEX IF NOT EXISTS message_kv_key_index ON message_kv(");
        sb7.append(SplitDbIMMsgKvDao.DBMsgKvColumn.COLUMN_KEY.getKey());
        sb7.append(");");
        iSQLiteDatabase.execSQL(StringBuilderCache.release(sb7));
        r3().getClass();
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("CREATE INDEX IF NOT EXISTS mention_conversation_created_time_index ON mention(");
        sb8.append(SplitDbIMMentionDao.DBMentionColumn.COLUMN_CONVERSATION_ID.getKey());
        sb8.append(',');
        sb8.append(SplitDbIMMentionDao.DBMentionColumn.COLUMN_CREATED_TIME.getKey());
        sb8.append(");");
        iSQLiteDatabase.execSQL(StringBuilderCache.release(sb8));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IMMessageDBHelper(IMSdkContext imSdkContext, int i) {
        DbType dbType;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        h.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        dbType = DbType.SPLIT_MSG_1;
                    } else {
                        dbType = DbType.SPLIT_MSG_4;
                    }
                } else {
                    dbType = DbType.SPLIT_MSG_3;
                }
            } else {
                dbType = DbType.SPLIT_MSG_2;
            }
        } else {
            dbType = DbType.SPLIT_MSG_1;
        }
        super(imSdkContext, dbType, true);
        this.g = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e A[LOOP:2: B:15:0x0048->B:17:0x004e, LOOP_END] */
    @Override // com.bytedance.im.core.internal.db.splitdb.BaseIMDBHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K3(com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.db.splitdb.IMMessageDBHelper.K3(com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl, int, int):void");
    }
}
