package com.bytedance.im.core.dependency;

import android.util.Pair;
import com.bytedance.im.core.client.callback.OnImDbMigrateListener;
import com.bytedance.im.core.db.model.DbSchema;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteStatement;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public interface IIMSdkDBHelper {
    boolean F0(String str);

    Pair LJJLIIIJLLLLLLLZ(Long l, Long l2, List list);

    void LLJJLIIIJLLLLLLLZ(SQLiteDatabaseWCDB2Impl sQLiteDatabaseWCDB2Impl);

    void checkAndDelSaaSHistoryDB();

    void close();

    void close(ICursor iCursor);

    void close(ISQLiteDatabase iSQLiteDatabase);

    void close(ISQLiteStatement iSQLiteStatement);

    void closeDatabaseConnection();

    void deleteDatabase(String str);

    void deleteDatabaseFor(String str, String str2);

    Pair<Boolean, String> forceReconstructDB(Function1<Integer, Unit> function1);

    String getBinderContent(int i);

    Pair<Long, Long> getDBAndWalFileSize();

    Long getDBFileTotalSize(String str, List<String> list);

    String getDBNameMayEncrypted();

    int getDBVersion();

    ISQLiteDatabase getDatabase();

    String getDbName();

    String getDbName(boolean z);

    DbSchema getDbSchema();

    Long getFreeSpaceMayEncrypted();

    String getOldDBNameMayEncrypted();

    String getPassword();

    boolean isDbMigrating();

    boolean isEncrypt();

    void onCreate(ISQLiteDatabase iSQLiteDatabase);

    void onDowngrade(ISQLiteDatabase iSQLiteDatabase, int i, int i2);

    void onMigrateEnd(boolean z);

    void onMigrateStart();

    void onUpgrade(ISQLiteDatabase iSQLiteDatabase, int i, int i2);

    void registerImDbMigrateListener(OnImDbMigrateListener onImDbMigrateListener);

    List<List<String>> splitSqlParamList(List<String> list, int i);

    void unRegisterImDbMigrateListener(OnImDbMigrateListener onImDbMigrateListener);

    /* renamed from: com.bytedance.im.core.dependency.IIMSdkDBHelper$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$checkAndDelSaaSHistoryDB(IIMSdkDBHelper iIMSdkDBHelper) {
        }

        public static boolean $default$tryVacuumIfNeeded(IIMSdkDBHelper iIMSdkDBHelper, String str) {
            return false;
        }

        public static DbSchema $default$getDbSchema(IIMSdkDBHelper iIMSdkDBHelper) {
            return new DbSchema("", Collections.emptyMap());
        }
    }
}
