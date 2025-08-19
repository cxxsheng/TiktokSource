package com.ss.android.ugc.aweme.openplatform.manager.db;

import X.C1786040wT9;
import X.InterfaceC545200LJr;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityDeletionOrUpdateAdapter;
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
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class OpenPlatformDataBase_Impl extends OpenPlatformDataBase {
    public volatile C1786040wT9 LIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC545200LJr.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wT9] */
    @Override // com.ss.android.ugc.aweme.openplatform.manager.db.OpenPlatformDataBase
    public final InterfaceC545200LJr LIZJ() {
        C1786040wT9 c1786040wT9;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new InterfaceC545200LJr(this) { // from class: X.0wT9
                    public final RoomDatabase LIZ;
                    public final C1786050wTA LIZIZ;
                    public final C1786060wTB LIZJ;
                    public final C1786070wTC LIZLLL;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wTA] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wTB] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wTC] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C545210LJs>(this) { // from class: X.0wTA
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `open_user` (`client_key`,`open_id`,`uid`,`key`,`update_time`) VALUES (?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C545210LJs c545210LJs) {
                                C545210LJs c545210LJs2 = c545210LJs;
                                String str = c545210LJs2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c545210LJs2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c545210LJs2.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                String str4 = c545210LJs2.LIZLLL;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str4);
                                }
                                supportSQLiteStatement.bindLong(5, c545210LJs2.LJ);
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C545210LJs>(this) { // from class: X.0wTB
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `open_user` SET `client_key` = ?,`open_id` = ?,`uid` = ?,`key` = ?,`update_time` = ? WHERE `client_key` = ? AND `open_id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C545210LJs c545210LJs) {
                                C545210LJs c545210LJs2 = c545210LJs;
                                String str = c545210LJs2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c545210LJs2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c545210LJs2.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                String str4 = c545210LJs2.LIZLLL;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str4);
                                }
                                supportSQLiteStatement.bindLong(5, c545210LJs2.LJ);
                                String str5 = c545210LJs2.LIZ;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str5);
                                }
                                String str6 = c545210LJs2.LIZIZ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str6);
                                }
                            }
                        };
                        this.LIZLLL = new SharedSQLiteStatement(this) { // from class: X.0wTC
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM OPEN_USER WHERE update_time<(?)";
                            }
                        };
                    }

                    @Override // X.InterfaceC545200LJr
                    public final void LIZ(C545210LJs c545210LJs) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1786050wTA) c545210LJs);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC545200LJr
                    public final void LIZIZ(C545210LJs c545210LJs) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handle(c545210LJs);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC545200LJr
                    public final void LIZJ(long j) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        supportSQLiteStatementAcquire.bindLong(1, j);
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }

                    @Override // X.InterfaceC545200LJr
                    public final C545210LJs LIZLLL(String str, String str2) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM OPEN_USER WHERE client_key=? and open_id=?", 2);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str2);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        C545210LJs c545210LJs = null;
                        String string4 = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "client_key");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "open_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "key");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
                            if (cursorQuery.moveToFirst()) {
                                C545210LJs c545210LJs2 = new C545210LJs();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                Intrinsics.checkNotNullParameter(string, "<set-?>");
                                c545210LJs2.LIZ = string;
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                Intrinsics.checkNotNullParameter(string2, "<set-?>");
                                c545210LJs2.LIZIZ = string2;
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                Intrinsics.checkNotNullParameter(string3, "<set-?>");
                                c545210LJs2.LIZJ = string3;
                                if (!cursorQuery.isNull(columnIndexOrThrow4)) {
                                    string4 = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                Intrinsics.checkNotNullParameter(string4, "<set-?>");
                                c545210LJs2.LIZLLL = string4;
                                c545210LJs2.LJ = cursorQuery.getLong(columnIndexOrThrow5);
                                c545210LJs = c545210LJs2;
                            }
                            return c545210LJs;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1786040wT9 = this.LIZ;
        }
        return c1786040wT9;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "open_user");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `open_user`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w9F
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
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `open_user` (`client_key` TEXT NOT NULL, `open_id` TEXT NOT NULL, `uid` TEXT NOT NULL, `key` TEXT NOT NULL, `update_time` INTEGER NOT NULL, PRIMARY KEY(`client_key`, `open_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8abbfd2b946dd45f2ac48022ccbe54e3')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `open_user`");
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
                HashMap map = new HashMap(5);
                map.put("client_key", new TableInfo.Column("client_key", "TEXT", true, 1, null, 1));
                map.put("open_id", new TableInfo.Column("open_id", "TEXT", true, 2, null, 1));
                map.put("uid", new TableInfo.Column("uid", "TEXT", true, 0, null, 1));
                map.put("key", new TableInfo.Column("key", "TEXT", true, 0, null, 1));
                map.put("update_time", new TableInfo.Column("update_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("open_user", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "open_user");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open_user(com.ss.android.ugc.aweme.openplatform.manager.db.OpenUser).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "8abbfd2b946dd45f2ac48022ccbe54e3", "f9bc28b5fd44ea853d7e9a34a90ed593");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
