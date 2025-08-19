package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache;

import X.C0KPY;
import X.C1785580wSP;
import X.C1785890wSu;
import X.C1786520wTv;
import X.InterfaceC1735590v9m;
import X.InterfaceC1735610v9o;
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
public final class AutoEmojiDatabase_Impl extends AutoEmojiDatabase {
    public volatile C1786520wTv LIZ;
    public volatile C1785580wSP LIZIZ;
    public volatile C1785890wSu LIZJ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.AutoEmojiDatabase
    public final InterfaceC1735610v9o LIZJ() {
        C1786520wTv c1786520wTv;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new C1786520wTv(this);
            }
            c1786520wTv = this.LIZ;
        }
        return c1786520wTv;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSP] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.AutoEmojiDatabase
    public final InterfaceC1735590v9m LIZLLL() {
        C1785580wSP c1785580wSP;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC1735590v9m(this) { // from class: X.0wSP
                    public final RoomDatabase LIZ;
                    public final C1785590wSQ LIZIZ;
                    public final C1785610wSS LIZJ;

                    @Override // X.InterfaceC1735590v9m
                    public final int LJFF() {
                        int i = 0;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM click_stat", 0);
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

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSQ] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wSS] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1735670v9u>(this) { // from class: X.0wSQ
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `click_stat` (`search_key`,`click_count`,`timestamp`) VALUES (?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1735670v9u c1735670v9u) {
                                C1735670v9u c1735670v9u2 = c1735670v9u;
                                String str = c1735670v9u2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                if (c1735670v9u2.LIZIZ == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindLong(2, r0.intValue());
                                }
                                Long l = c1735670v9u2.LIZJ;
                                if (l == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindLong(3, l.longValue());
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C1735670v9u>(this) { // from class: X.0wSR
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `click_stat` WHERE `search_key` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1735670v9u c1735670v9u) {
                                String str = c1735670v9u.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new SharedSQLiteStatement(this) { // from class: X.0wSS
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM click_stat WHERE search_key IN (SELECT search_key FROM click_stat ORDER BY click_count ASC,timestamp ASC LIMIT ?)";
                            }
                        };
                    }

                    @Override // X.InterfaceC1735590v9m
                    public final void LIZLLL(int i) {
                        this.LIZ.beginTransaction();
                        try {
                            C1735600v9n.LIZ(this, i);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1735590v9m
                    public final void LIZ(int i) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        supportSQLiteStatementAcquire.bindLong(1, i);
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }

                    @Override // X.InterfaceC1735590v9m
                    public final void LJI(C1735670v9u c1735670v9u) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1785590wSQ) c1735670v9u);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1735590v9m
                    public final List<C1735670v9u> LIZIZ(int i) {
                        String string;
                        Integer numValueOf;
                        Long lValueOf;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM click_stat ORDER BY click_count DESC, timeStamp DESC LIMIT ?;", 1);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "search_key");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "click_count");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C1735670v9u c1735670v9u = new C1735670v9u();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                Intrinsics.checkNotNullParameter(string, "<set-?>");
                                c1735670v9u.LIZ = string;
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow2));
                                }
                                c1735670v9u.LIZIZ = numValueOf;
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    lValueOf = null;
                                } else {
                                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow3));
                                }
                                c1735670v9u.LIZJ = lValueOf;
                                arrayList.add(c1735670v9u);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1735590v9m
                    public final List<C1735670v9u> LIZJ(String str) {
                        String string;
                        Integer numValueOf;
                        Long lValueOf;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM  click_stat WHERE search_key = ?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "search_key");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "click_count");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C1735670v9u c1735670v9u = new C1735670v9u();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                Intrinsics.checkNotNullParameter(string, "<set-?>");
                                c1735670v9u.LIZ = string;
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow2));
                                }
                                c1735670v9u.LIZIZ = numValueOf;
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    lValueOf = null;
                                } else {
                                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow3));
                                }
                                c1735670v9u.LIZJ = lValueOf;
                                arrayList.add(c1735670v9u);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1735590v9m
                    public final List<C1735670v9u> LJ(int i) {
                        String string;
                        Integer numValueOf;
                        Long lValueOf;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM click_stat ORDER BY timestamp DESC LIMIT ?", 1);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "search_key");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "click_count");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "timestamp");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C1735670v9u c1735670v9u = new C1735670v9u();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                Intrinsics.checkNotNullParameter(string, "<set-?>");
                                c1735670v9u.LIZ = string;
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf(cursorQuery.getInt(columnIndexOrThrow2));
                                }
                                c1735670v9u.LIZIZ = numValueOf;
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    lValueOf = null;
                                } else {
                                    lValueOf = Long.valueOf(cursorQuery.getLong(columnIndexOrThrow3));
                                }
                                c1735670v9u.LIZJ = lValueOf;
                                arrayList.add(c1735670v9u);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785580wSP = this.LIZIZ;
        }
        return c1785580wSP;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wSu] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.AutoEmojiDatabase
    public final C0KPY LJ() {
        C1785890wSu c1785890wSu;
        if (this.LIZJ != null) {
            return this.LIZJ;
        }
        synchronized (this) {
            if (this.LIZJ == null) {
                this.LIZJ = new C0KPY(this) { // from class: X.0wSu
                    public final RoomDatabase LIZ;
                    public final C1785900wSv LIZIZ;
                    public final C1785910wSw LIZJ;
                    public final C1785920wSx LIZLLL;
                    public final C1785930wSy LJ;

                    @Override // X.C0KPY
                    public final int LIZLLL() {
                        this.LIZ.beginTransaction();
                        try {
                            int iLIZIZ = C0KPZ.LIZIZ(this);
                            this.LIZ.setTransactionSuccessful();
                            return iLIZIZ;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C0KPY
                    public final int size() {
                        int i = 0;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT count(keyword) FROM useless_keyword_cache", 0);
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

                    @Override // X.C0KPY
                    public final boolean contains(String str) {
                        this.LIZ.beginTransaction();
                        try {
                            boolean zLIZ = C0KPZ.LIZ(this, str);
                            this.LIZ.setTransactionSuccessful();
                            return zLIZ;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wSv] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wSw] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wSx] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wSy] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C521110KPa>(this) { // from class: X.0wSv
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `useless_keyword_cache` (`keyword`,`update_time`) VALUES (?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C521110KPa c521110KPa) {
                                C521110KPa c521110KPa2 = c521110KPa;
                                String str = c521110KPa2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c521110KPa2.LIZIZ);
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C521110KPa>(this) { // from class: X.0wSw
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `useless_keyword_cache` WHERE `keyword` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C521110KPa c521110KPa) {
                                String str = c521110KPa.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZLLL = new SharedSQLiteStatement(this) { // from class: X.0wSx
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM useless_keyword_cache WHERE update_time < ?";
                            }
                        };
                        this.LJ = new SharedSQLiteStatement(this) { // from class: X.0wSy
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM useless_keyword_cache WHERE keyword IN (SELECT keyword FROM useless_keyword_cache ORDER BY update_time ASC LIMIT ?)";
                            }
                        };
                    }

                    @Override // X.C0KPY
                    public final void LIZ(long j) {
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

                    @Override // X.C0KPY
                    public final void LJ(C521110KPa c521110KPa) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1785900wSv) c521110KPa);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C0KPY
                    public final void LJFF(C521110KPa c521110KPa) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handle(c521110KPa);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C0KPY
                    public final void LJI(int i) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        supportSQLiteStatementAcquire.bindLong(1, i);
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }

                    @Override // X.C0KPY
                    public final List<C521110KPa> LIZIZ(int i) {
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM useless_keyword_cache ORDER BY update_time ASC LIMIT ?", 1);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "keyword");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                arrayList.add(new C521110KPa(string, cursorQuery.getLong(columnIndexOrThrow2)));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.C0KPY
                    public final List LIZJ(String str) {
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM useless_keyword_cache WHERE keyword = ? LIMIT ?", 2);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        roomSQLiteQueryAcquire.bindLong(2, 1);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "keyword");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "update_time");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                arrayList.add(new C521110KPa(string, cursorQuery.getLong(columnIndexOrThrow2)));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1785890wSu = this.LIZJ;
        }
        return c1785890wSu;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "cache_item", "click_stat", "useless_keyword_cache");
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC1735610v9o.class, Collections.emptyList());
        map.put(InterfaceC1735590v9m.class, Collections.emptyList());
        map.put(C0KPY.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `cache_item`");
            writableDatabase.execSQL("DELETE FROM `click_stat`");
            writableDatabase.execSQL("DELETE FROM `useless_keyword_cache`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0wAE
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
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `cache_item` (`search_key` TEXT NOT NULL, `raw_data` TEXT, `timestamp` INTEGER, `conversation_type` INTEGER, `source` TEXT, `version` INTEGER, PRIMARY KEY(`search_key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `click_stat` (`search_key` TEXT NOT NULL, `click_count` INTEGER, `timestamp` INTEGER, PRIMARY KEY(`search_key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `useless_keyword_cache` (`keyword` TEXT NOT NULL, `update_time` INTEGER NOT NULL, PRIMARY KEY(`keyword`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '02cebb0b1d0ed709f7dfdd77a0d05ce3')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `cache_item`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `click_stat`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `useless_keyword_cache`");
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
                HashMap map = new HashMap(6);
                map.put("search_key", new TableInfo.Column("search_key", "TEXT", true, 1, null, 1));
                map.put("raw_data", new TableInfo.Column("raw_data", "TEXT", false, 0, null, 1));
                map.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", false, 0, null, 1));
                map.put("conversation_type", new TableInfo.Column("conversation_type", "INTEGER", false, 0, null, 1));
                map.put("source", new TableInfo.Column("source", "TEXT", false, 0, null, 1));
                map.put("version", new TableInfo.Column("version", "INTEGER", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("cache_item", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "cache_item");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cache_item(com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.entity.AutoEmojiCacheEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(3);
                map2.put("search_key", new TableInfo.Column("search_key", "TEXT", true, 1, null, 1));
                map2.put("click_count", new TableInfo.Column("click_count", "INTEGER", false, 0, null, 1));
                map2.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("click_stat", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "click_stat");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("click_stat(com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.entity.AutoEmojiUsageEntity).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                HashMap map3 = new HashMap(2);
                map3.put("keyword", new TableInfo.Column("keyword", "TEXT", true, 1, null, 1));
                map3.put("update_time", new TableInfo.Column("update_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("useless_keyword_cache", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "useless_keyword_cache");
                if (!tableInfo5.equals(tableInfo6)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("useless_keyword_cache(com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.hotcache.entity.AutoEmojiUselessKeywordEntity).\n Expected:\n");
                    sb3.append(tableInfo5);
                    sb3.append("\n Found:\n");
                    sb3.append(tableInfo6);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb3));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "02cebb0b1d0ed709f7dfdd77a0d05ce3", "31abc07378e771c69941c9b919effa79");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
