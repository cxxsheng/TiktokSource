package com.ss.android.ugc.aweme.album.livephoto;

import X.C1785360wS3;
import X.InterfaceC535710Ksw;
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
import com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoEntity;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class AlbumLivePhotoDatabase_Impl extends AlbumLivePhotoDatabase {
    public volatile C1785360wS3 LIZIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC535710Ksw.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wS3] */
    @Override // com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoDatabase
    public final InterfaceC535710Ksw LIZJ() {
        C1785360wS3 c1785360wS3;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC535710Ksw(this) { // from class: X.0wS3
                    public final RoomDatabase LIZ;
                    public final C1785370wS4 LIZIZ;
                    public final C1785380wS5 LIZJ;

                    @Override // X.InterfaceC535710Ksw
                    public final int LIZLLL() {
                        int i = 0;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM album_livephoto where is_livephoto = 1", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            if (cursorQuery.moveToFirst()) {
                                i = cursorQuery.getInt(0);
                            }
                            return i;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC535710Ksw
                    public final void deleteAll() {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }

                    @Override // X.InterfaceC535710Ksw
                    public final List<AlbumLivePhotoEntity> LIZJ() {
                        String string;
                        boolean z;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM album_livephoto where is_livephoto = 1", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_livephoto");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.getInt(columnIndexOrThrow2) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                arrayList.add(new AlbumLivePhotoEntity(string, z));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wS4] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wS5] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<AlbumLivePhotoEntity>(this) { // from class: X.0wS4
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `album_livephoto` (`path`,`is_livephoto`) VALUES (?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, AlbumLivePhotoEntity albumLivePhotoEntity) {
                                AlbumLivePhotoEntity albumLivePhotoEntity2 = albumLivePhotoEntity;
                                if (albumLivePhotoEntity2.getPath() == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, albumLivePhotoEntity2.getPath());
                                }
                                supportSQLiteStatement.bindLong(2, albumLivePhotoEntity2.isLivePhoto() ? 1L : 0L);
                            }
                        };
                        this.LIZJ = new SharedSQLiteStatement(this) { // from class: X.0wS5
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM album_livephoto";
                            }
                        };
                    }

                    @Override // X.InterfaceC535710Ksw
                    public final void LIZ(List<AlbumLivePhotoEntity> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((Iterable) list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC535710Ksw
                    public final List LIZIZ(int i) {
                        String string;
                        boolean z;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM album_livephoto LIMIT ? OFFSET ?", 2);
                        roomSQLiteQueryAcquire.bindLong(1, 1000);
                        roomSQLiteQueryAcquire.bindLong(2, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_livephoto");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.getInt(columnIndexOrThrow2) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                arrayList.add(new AlbumLivePhotoEntity(string, z));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785360wS3 = this.LIZIZ;
        }
        return c1785360wS3;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "album_livephoto");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `album_livephoto`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w97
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
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `album_livephoto` (`path` TEXT NOT NULL, `is_livephoto` INTEGER NOT NULL, PRIMARY KEY(`path`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '01eaf11d1808fdb84f9ab4ab51b39218')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `album_livephoto`");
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
                map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, new TableInfo.Column(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "TEXT", true, 1, null, 1));
                map.put("is_livephoto", new TableInfo.Column("is_livephoto", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("album_livephoto", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "album_livephoto");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("album_livephoto(com.ss.android.ugc.aweme.album.livephoto.AlbumLivePhotoEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "01eaf11d1808fdb84f9ab4ab51b39218", "c1ed7ad5f8cb0d65e385e3e3e0ae6745");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
