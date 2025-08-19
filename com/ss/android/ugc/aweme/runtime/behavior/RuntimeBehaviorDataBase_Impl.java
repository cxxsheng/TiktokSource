package com.ss.android.ugc.aweme.runtime.behavior;

import X.C1786280wTX;
import X.InterfaceC21291118Dq;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class RuntimeBehaviorDataBase_Impl extends RuntimeBehaviorDataBase {
    public volatile C1786280wTX LIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC21291118Dq.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wTX] */
    @Override // com.ss.android.ugc.aweme.runtime.behavior.RuntimeBehaviorDataBase
    public final InterfaceC21291118Dq LIZJ() {
        C1786280wTX c1786280wTX;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new InterfaceC21291118Dq(this) { // from class: X.0wTX
                    public final RoomDatabase LIZ;
                    public final C1786290wTY LIZIZ;
                    public final C1786310wTa LIZJ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wTY] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wTa] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1786300wTZ>(this) { // from class: X.0wTY
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `runtimeBehaviorEntity` (`id`,`type`,`time`,`msg`) VALUES (nullif(?, 0),?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1786300wTZ c1786300wTZ) {
                                C1786300wTZ c1786300wTZ2 = c1786300wTZ;
                                supportSQLiteStatement.bindLong(1, c1786300wTZ2.LIZ);
                                String str = c1786300wTZ2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                supportSQLiteStatement.bindLong(3, c1786300wTZ2.LIZJ);
                                String str2 = c1786300wTZ2.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str2);
                                }
                            }
                        };
                        this.LIZJ = new SharedSQLiteStatement(this) { // from class: X.0wTa
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM runtimeBehaviorEntity where type = ? and time < ?";
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0wTb
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM runtimeBehaviorEntity";
                            }
                        };
                    }

                    @Override // X.InterfaceC21291118Dq
                    public final void LIZIZ(C1786300wTZ c1786300wTZ) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1786290wTY) c1786300wTZ);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC21291118Dq
                    public final void LIZJ(long j, String str) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        if (str == null) {
                            supportSQLiteStatementAcquire.bindNull(1);
                        } else {
                            supportSQLiteStatementAcquire.bindString(1, str);
                        }
                        supportSQLiteStatementAcquire.bindLong(2, j);
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }

                    @Override // X.InterfaceC21291118Dq
                    public final List LIZ(long j, String str) {
                        String string;
                        String string2;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM runtimeBehaviorEntity where type = ?  and time > ?", 2);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        roomSQLiteQueryAcquire.bindLong(2, j);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "type");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C1786300wTZ c1786300wTZ = new C1786300wTZ();
                                c1786300wTZ.LIZ = cursorQuery.getInt(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                Intrinsics.checkNotNullParameter(string, "<set-?>");
                                c1786300wTZ.LIZIZ = string;
                                c1786300wTZ.LIZJ = cursorQuery.getLong(columnIndexOrThrow3);
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                Intrinsics.checkNotNullParameter(string2, "<set-?>");
                                c1786300wTZ.LIZLLL = string2;
                                arrayList.add(c1786300wTZ);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1786280wTX = this.LIZ;
        }
        return c1786280wTX;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "runtimeBehaviorEntity");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `runtimeBehaviorEntity`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w94
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(1);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `runtimeBehaviorEntity` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `type` TEXT NOT NULL, `time` INTEGER NOT NULL, `msg` TEXT NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '977ffca18b985d80d9f488e58c9d7da9')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `runtimeBehaviorEntity`");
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
                HashMap map = new HashMap(4);
                map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                map.put("time", new TableInfo.Column("time", "INTEGER", true, 0, null, 1));
                map.put("msg", new TableInfo.Column("msg", "TEXT", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("runtimeBehaviorEntity", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "runtimeBehaviorEntity");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("runtimeBehaviorEntity(com.ss.android.ugc.aweme.runtime.behavior.RuntimeBehaviorEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "977ffca18b985d80d9f488e58c9d7da9", "3d4bcb8798a8e5184ae76e79c3f54456");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
