package com.ss.android.ugc.aweme.closefriends.moment3.db;

import X.C1786020wT7;
import X.InterfaceC1788440wX1;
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
import androidx.room.util.StringUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.moment3.db.entity.AwemeCacheEntity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class AwemeDatabase_Impl extends AwemeDatabase {
    public volatile C1786020wT7 LIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC1788440wX1.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wT7] */
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.db.AwemeDatabase
    public final InterfaceC1788440wX1 LIZJ() {
        C1786020wT7 c1786020wT7;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new InterfaceC1788440wX1(this) { // from class: X.0wT7
                    public final RoomDatabase LIZ;
                    public final C1786030wT8 LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wT8] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<AwemeCacheEntity>(this) { // from class: X.0wT8
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `aweme_cache` (`aid`,`author_uid`,`aweme`,`update_time_stamp`,`sources`) VALUES (?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, AwemeCacheEntity awemeCacheEntity) {
                                AwemeCacheEntity awemeCacheEntity2 = awemeCacheEntity;
                                if (awemeCacheEntity2.getAid() == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, awemeCacheEntity2.getAid());
                                }
                                if (awemeCacheEntity2.getAuthorUid() == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, awemeCacheEntity2.getAuthorUid());
                                }
                                if (awemeCacheEntity2.getAweme() == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, awemeCacheEntity2.getAweme());
                                }
                                supportSQLiteStatement.bindLong(4, awemeCacheEntity2.getUpdateTimeStamp());
                                if (awemeCacheEntity2.getSources() == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, awemeCacheEntity2.getSources());
                                }
                            }
                        };
                    }

                    @Override // X.InterfaceC1788440wX1
                    public final void LIZ(List<AwemeCacheEntity> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((Iterable) list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1788440wX1
                    public final void LIZJ(List<String> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("DELETE FROM aweme_cache WHERE aid IN (");
                        ArrayList arrayList = (ArrayList) list;
                        StringUtil.appendPlaceholders(sbNewStringBuilder, arrayList.size());
                        sbNewStringBuilder.append(")");
                        SupportSQLiteStatement supportSQLiteStatementCompileStatement = this.LIZ.compileStatement(sbNewStringBuilder.toString());
                        Iterator it = arrayList.iterator();
                        int i = 1;
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (str == null) {
                                supportSQLiteStatementCompileStatement.bindNull(i);
                            } else {
                                supportSQLiteStatementCompileStatement.bindString(i, str);
                            }
                            i++;
                        }
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementCompileStatement.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1788440wX1
                    public final List<AwemeCacheEntity> LIZIZ(String str) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM aweme_cache WHERE sources LIKE '%' || ? || '%'", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "aid");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "author_uid");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "aweme");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time_stamp");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sources");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                AwemeCacheEntity awemeCacheEntity = new AwemeCacheEntity();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                awemeCacheEntity.setAid(string);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                awemeCacheEntity.setAuthorUid(string2);
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                awemeCacheEntity.setAweme(string3);
                                awemeCacheEntity.setUpdateTimeStamp(cursorQuery.getLong(columnIndexOrThrow4));
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow5);
                                }
                                awemeCacheEntity.setSources(string4);
                                arrayList.add(awemeCacheEntity);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1788440wX1
                    public final List<AwemeCacheEntity> LIZLLL(String str) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM aweme_cache WHERE author_uid = ?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "aid");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "author_uid");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "aweme");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time_stamp");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sources");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                AwemeCacheEntity awemeCacheEntity = new AwemeCacheEntity();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                awemeCacheEntity.setAid(string);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                awemeCacheEntity.setAuthorUid(string2);
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                awemeCacheEntity.setAweme(string3);
                                awemeCacheEntity.setUpdateTimeStamp(cursorQuery.getLong(columnIndexOrThrow4));
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow5);
                                }
                                awemeCacheEntity.setSources(string4);
                                arrayList.add(awemeCacheEntity);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1788440wX1
                    public final List<AwemeCacheEntity> LJ(List<String> list) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("SELECT * FROM aweme_cache WHERE aid IN (");
                        ArrayList arrayList = (ArrayList) list;
                        int size = arrayList.size();
                        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
                        sbNewStringBuilder.append(")");
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
                        Iterator it = arrayList.iterator();
                        int i = 1;
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (str == null) {
                                roomSQLiteQueryAcquire.bindNull(i);
                            } else {
                                roomSQLiteQueryAcquire.bindString(i, str);
                            }
                            i++;
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "aid");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "author_uid");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "aweme");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time_stamp");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sources");
                            ArrayList arrayList2 = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                AwemeCacheEntity awemeCacheEntity = new AwemeCacheEntity();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                awemeCacheEntity.setAid(string);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                awemeCacheEntity.setAuthorUid(string2);
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                awemeCacheEntity.setAweme(string3);
                                awemeCacheEntity.setUpdateTimeStamp(cursorQuery.getLong(columnIndexOrThrow4));
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow5);
                                }
                                awemeCacheEntity.setSources(string4);
                                arrayList2.add(awemeCacheEntity);
                            }
                            return arrayList2;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1786020wT7 = this.LIZ;
        }
        return c1786020wT7;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "aweme_cache");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `aweme_cache`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w9V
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
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `aweme_cache` (`aid` TEXT NOT NULL, `author_uid` TEXT NOT NULL, `aweme` TEXT NOT NULL, `update_time_stamp` INTEGER NOT NULL, `sources` TEXT NOT NULL, PRIMARY KEY(`aid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '453e7dc3e48fae9baff11a8d5bc7468d')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `aweme_cache`");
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
                map.put("aid", new TableInfo.Column("aid", "TEXT", true, 1, null, 1));
                map.put("author_uid", new TableInfo.Column("author_uid", "TEXT", true, 0, null, 1));
                map.put("aweme", new TableInfo.Column("aweme", "TEXT", true, 0, null, 1));
                map.put("update_time_stamp", new TableInfo.Column("update_time_stamp", "INTEGER", true, 0, null, 1));
                map.put("sources", new TableInfo.Column("sources", "TEXT", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("aweme_cache", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "aweme_cache");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme_cache(com.ss.android.ugc.aweme.closefriends.moment3.db.entity.AwemeCacheEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "453e7dc3e48fae9baff11a8d5bc7468d", "5d8ae08fcf425888bd25a2516526b8f9");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
