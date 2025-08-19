package com.ss.android.ugc.aweme.miniluna.vip.database;

import X.C1785620wST;
import X.C1785630wSU;
import X.InterfaceC1791380wbl;
import X.InterfaceC1791400wbn;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomSQLiteQuery;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class VipDatabase_Impl extends VipDatabase {
    public volatile C1785630wSU LIZ;
    public volatile C1785620wST LIZIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wST] */
    @Override // com.ss.android.ugc.aweme.miniluna.vip.database.VipDatabase
    public final InterfaceC1791380wbl LIZJ() {
        C1785620wST c1785620wST;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC1791380wbl(this) { // from class: X.0wST
                    public final RoomDatabase LIZ;
                    public final C1785640wSV LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSV] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1785660wSX>(this) { // from class: X.0wSV
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `user_upsell_info` (`store_key`,`response`) VALUES (?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785660wSX c1785660wSX) {
                                C1785660wSX c1785660wSX2 = c1785660wSX;
                                String str = c1785660wSX2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1785660wSX2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                            }
                        };
                    }

                    @Override // X.InterfaceC1791380wbl
                    public final long LIZ(C1785660wSX c1785660wSX) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c1785660wSX);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1791380wbl
                    public final C1785660wSX getResponse(String str) {
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM user_upsell_info  WHERE store_key  = ?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        C1785660wSX c1785660wSX = null;
                        String string2 = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "store_key");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "response");
                            if (cursorQuery.moveToFirst()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                c1785660wSX = new C1785660wSX(string, string2);
                            }
                            return c1785660wSX;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785620wST = this.LIZIZ;
        }
        return c1785620wST;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSU] */
    @Override // com.ss.android.ugc.aweme.miniluna.vip.database.VipDatabase
    public final InterfaceC1791400wbn LIZLLL() {
        C1785630wSU c1785630wSU;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new InterfaceC1791400wbn(this) { // from class: X.0wSU
                    public final RoomDatabase LIZ;
                    public final C1785650wSW LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSW] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1785670wSY>(this) { // from class: X.0wSW
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `user_subscription_info` (`store_key`,`response`) VALUES (?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785670wSY c1785670wSY) {
                                C1785670wSY c1785670wSY2 = c1785670wSY;
                                String str = c1785670wSY2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1785670wSY2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                            }
                        };
                    }

                    @Override // X.InterfaceC1791400wbn
                    public final long LIZ(C1785670wSY c1785670wSY) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c1785670wSY);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1791400wbn
                    public final C1785670wSY getResponse(String str) {
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM user_subscription_info  WHERE store_key  = ?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        C1785670wSY c1785670wSY = null;
                        String string2 = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "store_key");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "response");
                            if (cursorQuery.moveToFirst()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (!cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                c1785670wSY = new C1785670wSY(string, string2);
                            }
                            return c1785670wSY;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785630wSU = this.LIZ;
        }
        return c1785630wSU;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "user_subscription_info", "user_upsell_info");
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC1791400wbn.class, Collections.emptyList());
        map.put(InterfaceC1791380wbl.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `user_subscription_info`");
            writableDatabase.execSQL("DELETE FROM `user_upsell_info`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    public final List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w9L
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(2);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `user_subscription_info` (`store_key` TEXT NOT NULL, `response` TEXT NOT NULL, PRIMARY KEY(`store_key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `user_upsell_info` (`store_key` TEXT NOT NULL, `response` TEXT NOT NULL, PRIMARY KEY(`store_key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '75f6a797d738ed7ab646708d9c343756')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onCreate(SupportSQLiteDatabase supportSQLiteDatabase) {
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onCreate(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `user_subscription_info`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `user_upsell_info`");
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onOpen(SupportSQLiteDatabase supportSQLiteDatabase) {
                this.LIZ.mDatabase = supportSQLiteDatabase;
                this.LIZ.internalInitInvalidationTracker(supportSQLiteDatabase);
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onOpen(supportSQLiteDatabase);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(2);
                map.put("store_key", new TableInfo.Column("store_key", "TEXT", true, 1, null, 1));
                map.put("response", new TableInfo.Column("response", "TEXT", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("user_subscription_info", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "user_subscription_info");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("user_subscription_info(com.ss.android.ugc.aweme.miniluna.vip.database.UserSubscriptionEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(2);
                map2.put("store_key", new TableInfo.Column("store_key", "TEXT", true, 1, null, 1));
                map2.put("response", new TableInfo.Column("response", "TEXT", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("user_upsell_info", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "user_upsell_info");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("user_upsell_info(com.ss.android.ugc.aweme.miniluna.vip.database.UpsellInfoEntity).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "75f6a797d738ed7ab646708d9c343756", "2407bee919388e0cf4528288ca7005d0");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
