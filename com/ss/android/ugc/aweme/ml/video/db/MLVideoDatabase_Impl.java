package com.ss.android.ugc.aweme.ml.video.db;

import X.C1785780wSj;
import X.InterfaceC2220301BoP;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityDeletionOrUpdateAdapter;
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
public final class MLVideoDatabase_Impl extends MLVideoDatabase {
    public volatile C1785780wSj LIZIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC2220301BoP.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSj] */
    @Override // com.ss.android.ugc.aweme.ml.video.db.MLVideoDatabase
    public final InterfaceC2220301BoP LIZJ() {
        C1785780wSj c1785780wSj;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC2220301BoP(this) { // from class: X.0wSj
                    public final RoomDatabase LIZ;
                    public final C1785800wSl LIZIZ;
                    public final C1785810wSm LIZJ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSl] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wSm] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1785820wSn>(this) { // from class: X.0wSl
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `user_album_history` (`id`,`user_id`,`album_id`,`remind_count`,`skip_open`) VALUES (nullif(?, 0),?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785820wSn c1785820wSn) {
                                C1785820wSn c1785820wSn2 = c1785820wSn;
                                supportSQLiteStatement.bindLong(1, c1785820wSn2.LIZ);
                                String str = c1785820wSn2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c1785820wSn2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                supportSQLiteStatement.bindLong(4, c1785820wSn2.LIZLLL);
                                supportSQLiteStatement.bindLong(5, c1785820wSn2.LJ);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C1785820wSn>(this) { // from class: X.0wSk
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `user_album_history` WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785820wSn c1785820wSn) {
                                supportSQLiteStatement.bindLong(1, c1785820wSn.LIZ);
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C1785820wSn>(this) { // from class: X.0wSm
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `user_album_history` SET `id` = ?,`user_id` = ?,`album_id` = ?,`remind_count` = ?,`skip_open` = ? WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1785820wSn c1785820wSn) {
                                C1785820wSn c1785820wSn2 = c1785820wSn;
                                supportSQLiteStatement.bindLong(1, c1785820wSn2.LIZ);
                                String str = c1785820wSn2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c1785820wSn2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                supportSQLiteStatement.bindLong(4, c1785820wSn2.LIZLLL);
                                supportSQLiteStatement.bindLong(5, c1785820wSn2.LJ);
                                supportSQLiteStatement.bindLong(6, c1785820wSn2.LIZ);
                            }
                        };
                    }

                    @Override // X.InterfaceC2220301BoP
                    public final void LIZ(C1785820wSn c1785820wSn) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1785800wSl) c1785820wSn);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC2220301BoP
                    public final void LIZJ(C1785820wSn c1785820wSn) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handle(c1785820wSn);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC2220301BoP
                    public final C1785820wSn LIZIZ(String str, String str2) {
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM user_album_history WHERE user_id = ? AND album_id = ?", 2);
                        roomSQLiteQueryAcquire.bindString(1, str);
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str2);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        C1785820wSn c1785820wSn = null;
                        String string2 = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "user_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "album_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remind_count");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "skip_open");
                            if (cursorQuery.moveToFirst()) {
                                int i = cursorQuery.getInt(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (!cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                c1785820wSn = new C1785820wSn(i, cursorQuery.getInt(columnIndexOrThrow4), cursorQuery.getInt(columnIndexOrThrow5), string, string2);
                            }
                            return c1785820wSn;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785780wSj = this.LIZIZ;
        }
        return c1785780wSj;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "user_album_history");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `user_album_history`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w9H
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
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `user_album_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `user_id` TEXT NOT NULL, `album_id` TEXT NOT NULL, `remind_count` INTEGER NOT NULL, `skip_open` INTEGER NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f0a47e1e9154a1158aa751f092dd8a29')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `user_album_history`");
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
                map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map.put("user_id", new TableInfo.Column("user_id", "TEXT", true, 0, null, 1));
                map.put("album_id", new TableInfo.Column("album_id", "TEXT", true, 0, null, 1));
                map.put("remind_count", new TableInfo.Column("remind_count", "INTEGER", true, 0, null, 1));
                map.put("skip_open", new TableInfo.Column("skip_open", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("user_album_history", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "user_album_history");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("user_album_history(com.ss.android.ugc.aweme.ml.video.db.AlbumHistory).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "f0a47e1e9154a1158aa751f092dd8a29", "4a806c13e3a7e0052b42f18d43774182");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
