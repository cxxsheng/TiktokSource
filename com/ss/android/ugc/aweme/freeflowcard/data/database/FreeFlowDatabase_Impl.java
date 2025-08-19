package com.ss.android.ugc.aweme.freeflowcard.data.database;

import X.AbstractC1786380wTh;
import X.AbstractC1786430wTm;
import X.AbstractC1786480wTr;
import X.C1786360wTf;
import X.C1786410wTk;
import X.C1786460wTp;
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
import com.ss.android.ugc.aweme.freeflowcard.data.entity.AppStartMode;
import com.ss.android.ugc.aweme.freeflowcard.data.entity.AutoPlaySetting;
import com.ss.android.ugc.aweme.freeflowcard.data.entity.UserClickEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class FreeFlowDatabase_Impl extends FreeFlowDatabase {
    public volatile C1786360wTf LIZ;
    public volatile C1786410wTk LIZIZ;
    public volatile C1786460wTp LIZJ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wTp] */
    @Override // com.ss.android.ugc.aweme.freeflowcard.data.database.FreeFlowDatabase
    public final AbstractC1786480wTr LIZJ() {
        C1786460wTp c1786460wTp;
        if (this.LIZJ != null) {
            return this.LIZJ;
        }
        synchronized (this) {
            if (this.LIZJ == null) {
                this.LIZJ = new AbstractC1786480wTr(this) { // from class: X.0wTp
                    public final RoomDatabase LIZ;
                    public final C1786470wTq LIZIZ;
                    public final C1786490wTs LIZJ;

                    @Override // X.AbstractC1786480wTr
                    public final void LIZIZ() {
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

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wTq] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wTs] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<AppStartMode>(this) { // from class: X.0wTq
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `tb_app_start_mode` (`id`,`time`,`start_mode`) VALUES (nullif(?, 0),?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, AppStartMode appStartMode) {
                                supportSQLiteStatement.bindLong(1, r5.id);
                                supportSQLiteStatement.bindLong(2, appStartMode.time);
                                supportSQLiteStatement.bindLong(3, r5.mode);
                            }
                        };
                        this.LIZJ = new SharedSQLiteStatement(this) { // from class: X.0wTs
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "delete from tb_app_start_mode";
                            }
                        };
                    }

                    @Override // X.AbstractC1786480wTr
                    public final void LIZ(AppStartMode appStartMode) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1786470wTq) appStartMode);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.AbstractC1786480wTr
                    public final List<AppStartMode> LIZJ(long j, long j2) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from tb_app_start_mode where time between ? and ?", 2);
                        roomSQLiteQueryAcquire.bindLong(1, j);
                        roomSQLiteQueryAcquire.bindLong(2, j2);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "start_mode");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                AppStartMode appStartMode = new AppStartMode();
                                appStartMode.id = cursorQuery.getInt(columnIndexOrThrow);
                                appStartMode.time = cursorQuery.getLong(columnIndexOrThrow2);
                                appStartMode.mode = cursorQuery.getInt(columnIndexOrThrow3);
                                arrayList.add(appStartMode);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.AbstractC1786480wTr
                    public final List LIZLLL(long j, long j2) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from tb_app_start_mode where start_mode=? and time between ? and ?", 3);
                        roomSQLiteQueryAcquire.bindLong(1, 0);
                        roomSQLiteQueryAcquire.bindLong(2, j);
                        roomSQLiteQueryAcquire.bindLong(3, j2);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "start_mode");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                AppStartMode appStartMode = new AppStartMode();
                                appStartMode.id = cursorQuery.getInt(columnIndexOrThrow);
                                appStartMode.time = cursorQuery.getLong(columnIndexOrThrow2);
                                appStartMode.mode = cursorQuery.getInt(columnIndexOrThrow3);
                                arrayList.add(appStartMode);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1786460wTp = this.LIZJ;
        }
        return c1786460wTp;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wTf] */
    @Override // com.ss.android.ugc.aweme.freeflowcard.data.database.FreeFlowDatabase
    public final AbstractC1786380wTh LIZLLL() {
        C1786360wTf c1786360wTf;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new AbstractC1786380wTh(this) { // from class: X.0wTf
                    public final RoomDatabase LIZ;
                    public final C1786390wTi LIZIZ;
                    public final C1786370wTg LIZJ;

                    @Override // X.AbstractC1786380wTh
                    public final void LIZIZ() {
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

                    @Override // X.AbstractC1786380wTh
                    public final List<AutoPlaySetting> LIZJ() {
                        boolean z;
                        boolean z2;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from tb_auto_play_setting", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "is_open");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "change_type");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "reset_time");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "monthly_state");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "day_open");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "day_open_reset_time");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.getInt(columnIndexOrThrow2) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                int i = cursorQuery.getInt(columnIndexOrThrow3);
                                long j = cursorQuery.getLong(columnIndexOrThrow4);
                                int i2 = cursorQuery.getInt(columnIndexOrThrow5);
                                if (cursorQuery.getInt(columnIndexOrThrow6) != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                AutoPlaySetting autoPlaySetting = new AutoPlaySetting(z, i, j, i2, z2, cursorQuery.getLong(columnIndexOrThrow7));
                                autoPlaySetting.id = cursorQuery.getInt(columnIndexOrThrow);
                                arrayList.add(autoPlaySetting);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wTi] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wTg] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<AutoPlaySetting>(this) { // from class: X.0wTi
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `tb_auto_play_setting` (`id`,`is_open`,`change_type`,`reset_time`,`monthly_state`,`day_open`,`day_open_reset_time`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, AutoPlaySetting autoPlaySetting) {
                                AutoPlaySetting autoPlaySetting2 = autoPlaySetting;
                                supportSQLiteStatement.bindLong(1, autoPlaySetting2.id);
                                supportSQLiteStatement.bindLong(2, autoPlaySetting2.isOpen ? 1L : 0L);
                                supportSQLiteStatement.bindLong(3, autoPlaySetting2.changeType);
                                supportSQLiteStatement.bindLong(4, autoPlaySetting2.resetTime);
                                supportSQLiteStatement.bindLong(5, autoPlaySetting2.monthlyState);
                                supportSQLiteStatement.bindLong(6, autoPlaySetting2.isDayOpen ? 1L : 0L);
                                supportSQLiteStatement.bindLong(7, autoPlaySetting2.dayOpenResetTime);
                            }
                        };
                        this.LIZJ = new SharedSQLiteStatement(this) { // from class: X.0wTg
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "delete from tb_auto_play_setting";
                            }
                        };
                    }

                    @Override // X.AbstractC1786380wTh
                    public final void LIZ(AutoPlaySetting autoPlaySetting) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1786390wTi) autoPlaySetting);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1786360wTf = this.LIZ;
        }
        return c1786360wTf;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wTk] */
    @Override // com.ss.android.ugc.aweme.freeflowcard.data.database.FreeFlowDatabase
    public final AbstractC1786430wTm LJ() {
        C1786410wTk c1786410wTk;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new AbstractC1786430wTm(this) { // from class: X.0wTk
                    public final RoomDatabase LIZ;
                    public final C1786420wTl LIZIZ;

                    @Override // X.AbstractC1786430wTm
                    public final void LIZ() {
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

                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wTl] */
                    {
                        this.LIZ = this;
                        new EntityInsertionAdapter<UserClickEvent>(this) { // from class: X.0wTn
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `tb_user_click_event` (`id`,`time`,`click_type`,`is_auto_play`) VALUES (nullif(?, 0),?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, UserClickEvent userClickEvent) {
                                UserClickEvent userClickEvent2 = userClickEvent;
                                supportSQLiteStatement.bindLong(1, userClickEvent2.id);
                                supportSQLiteStatement.bindLong(2, userClickEvent2.time);
                                supportSQLiteStatement.bindLong(3, userClickEvent2.clickType);
                                supportSQLiteStatement.bindLong(4, userClickEvent2.isAutoPlay ? 1L : 0L);
                            }
                        };
                        this.LIZIZ = new SharedSQLiteStatement(this) { // from class: X.0wTl
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "delete from tb_user_click_event";
                            }
                        };
                    }
                };
            }
            c1786410wTk = this.LIZIZ;
        }
        return c1786410wTk;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "tb_auto_play_setting", "tb_user_click_event", "tb_app_start_mode");
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(AbstractC1786380wTh.class, Collections.emptyList());
        map.put(AbstractC1786430wTm.class, Collections.emptyList());
        map.put(AbstractC1786480wTr.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `tb_auto_play_setting`");
            writableDatabase.execSQL("DELETE FROM `tb_user_click_event`");
            writableDatabase.execSQL("DELETE FROM `tb_app_start_mode`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0wTe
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
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `tb_auto_play_setting` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `is_open` INTEGER NOT NULL, `change_type` INTEGER NOT NULL, `reset_time` INTEGER NOT NULL, `monthly_state` INTEGER NOT NULL, `day_open` INTEGER NOT NULL, `day_open_reset_time` INTEGER NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `tb_user_click_event` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `time` INTEGER NOT NULL, `click_type` INTEGER NOT NULL, `is_auto_play` INTEGER NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `tb_app_start_mode` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `time` INTEGER NOT NULL, `start_mode` INTEGER NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1967f4d2e5a4f7e5e76e753b06cafe2b')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `tb_auto_play_setting`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `tb_user_click_event`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `tb_app_start_mode`");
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
                HashMap map = new HashMap(7);
                map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map.put("is_open", new TableInfo.Column("is_open", "INTEGER", true, 0, null, 1));
                map.put("change_type", new TableInfo.Column("change_type", "INTEGER", true, 0, null, 1));
                map.put("reset_time", new TableInfo.Column("reset_time", "INTEGER", true, 0, null, 1));
                map.put("monthly_state", new TableInfo.Column("monthly_state", "INTEGER", true, 0, null, 1));
                map.put("day_open", new TableInfo.Column("day_open", "INTEGER", true, 0, null, 1));
                map.put("day_open_reset_time", new TableInfo.Column("day_open_reset_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("tb_auto_play_setting", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "tb_auto_play_setting");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tb_auto_play_setting(com.ss.android.ugc.aweme.freeflowcard.data.entity.AutoPlaySetting).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(4);
                map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map2.put("time", new TableInfo.Column("time", "INTEGER", true, 0, null, 1));
                map2.put("click_type", new TableInfo.Column("click_type", "INTEGER", true, 0, null, 1));
                map2.put("is_auto_play", new TableInfo.Column("is_auto_play", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("tb_user_click_event", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "tb_user_click_event");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("tb_user_click_event(com.ss.android.ugc.aweme.freeflowcard.data.entity.UserClickEvent).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                HashMap map3 = new HashMap(3);
                map3.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map3.put("time", new TableInfo.Column("time", "INTEGER", true, 0, null, 1));
                map3.put("start_mode", new TableInfo.Column("start_mode", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("tb_app_start_mode", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "tb_app_start_mode");
                if (!tableInfo5.equals(tableInfo6)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tb_app_start_mode(com.ss.android.ugc.aweme.freeflowcard.data.entity.AppStartMode).\n Expected:\n");
                    sb3.append(tableInfo5);
                    sb3.append("\n Found:\n");
                    sb3.append(tableInfo6);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb3));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "1967f4d2e5a4f7e5e76e753b06cafe2b", "b3be3e5c94533db90027e813123cd689");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
