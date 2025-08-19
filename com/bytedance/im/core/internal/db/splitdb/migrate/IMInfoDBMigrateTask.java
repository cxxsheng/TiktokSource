package com.bytedance.im.core.internal.db.splitdb.migrate;

import com.bytedance.im.core.internal.db.IMShareMergeListDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMShareMergeListDao;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.mi.IMSdkContext;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMInfoDBMigrateTask extends BaseMigrateTask {
    public static final LinkedHashMap<String, String> e;

    public static final class Companion {
    }

    static {
        new Companion();
        e = MapsKt__MapsKt.linkedMapOf(TuplesKt.to(IMShareMergeListDao.Companion.DBShareMergeListColumn.COLUMN_MSG_ID.getKey(), SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_SERVER_ID.getKey()), TuplesKt.to(IMShareMergeListDao.Companion.DBShareMergeListColumn.COLUMN_CARD_CONVERSATION_ID.getKey(), SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_CONVERSATION_ID.getKey()), TuplesKt.to(IMShareMergeListDao.Companion.DBShareMergeListColumn.COLUMN_MSG_DATA.getKey(), SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_MSG_DATA.getKey()), TuplesKt.to(IMShareMergeListDao.Companion.DBShareMergeListColumn.COLUMN_CREATED_TIME.getKey(), SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_CREATED_TIME.getKey()), TuplesKt.to(IMShareMergeListDao.Companion.DBShareMergeListColumn.COLUMN_REQUEST_TIME.getKey(), SplitDbIMShareMergeListDao.DBShareMergeListColumn.COLUMN_REQUEST_TIME.getKey()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMInfoDBMigrateTask(IMSdkContext imSdkContext, ISQLiteDatabase newDb) {
        super(imSdkContext, newDb);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(newDb, "newDb");
    }
}
