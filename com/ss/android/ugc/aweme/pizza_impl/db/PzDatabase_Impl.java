package com.ss.android.ugc.aweme.pizza_impl.db;

import X.AbstractC1789980wZV;
import X.C1787660wVl;
import X.C1787760wVv;
import X.C1789040wXz;
import X.C1789100wY5;
import X.C1789230wYI;
import X.C1789870wZK;
import X.InterfaceC1789810wZE;
import X.InterfaceC1789820wZF;
import X.InterfaceC1789830wZG;
import X.InterfaceC1789840wZH;
import X.InterfaceC1789850wZI;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class PzDatabase_Impl extends PzDatabase {
    public volatile C1787660wVl LIZLLL;
    public volatile C1789870wZK LJ;
    public volatile C1789040wXz LJFF;
    public volatile C1789100wY5 LJI;
    public volatile C1787760wVv LJII;
    public volatile C1789230wYI LJIIIIZZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wVl] */
    @Override // com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase
    public final InterfaceC1789850wZI LIZJ() {
        C1787660wVl c1787660wVl;
        if (this.LIZLLL != null) {
            return this.LIZLLL;
        }
        synchronized (this) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new InterfaceC1789850wZI(this) { // from class: X.0wVl
                    public final RoomDatabase LIZ;
                    public final C1787680wVn LIZIZ;
                    public final C1787690wVo LIZJ;

                    @Override // X.InterfaceC1789850wZI
                    public final List<C1787700wVp> getAll() {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_components", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_first_show");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_last_show");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "show_count");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_count");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                long j = cursorQuery.getLong(columnIndexOrThrow3);
                                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                                int i = cursorQuery.getInt(columnIndexOrThrow5);
                                int i2 = cursorQuery.getInt(columnIndexOrThrow6);
                                if (cursorQuery.isNull(columnIndexOrThrow7)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow7);
                                }
                                arrayList.add(new C1787700wVp(i, string, j, string2, j2, i2, string3));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wVn] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wVo] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1787700wVp>(this) { // from class: X.0wVn
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `pz_components` (`component_id`,`uid`,`time_of_first_show`,`time_of_last_show`,`show_count`,`consume_count`,`domain`) VALUES (?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1787700wVp c1787700wVp) {
                                C1787700wVp c1787700wVp2 = c1787700wVp;
                                String str = c1787700wVp2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1787700wVp2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                supportSQLiteStatement.bindLong(3, c1787700wVp2.LIZJ);
                                supportSQLiteStatement.bindLong(4, c1787700wVp2.LIZLLL);
                                supportSQLiteStatement.bindLong(5, c1787700wVp2.LJ);
                                supportSQLiteStatement.bindLong(6, c1787700wVp2.LJFF);
                                String str3 = c1787700wVp2.LJI;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str3);
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C1787700wVp>(this) { // from class: X.0wVm
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `pz_components` WHERE `component_id` = ? AND `uid` = ? AND `domain` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1787700wVp c1787700wVp) {
                                C1787700wVp c1787700wVp2 = c1787700wVp;
                                String str = c1787700wVp2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1787700wVp2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c1787700wVp2.LJI;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C1787700wVp>(this) { // from class: X.0wVo
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `pz_components` SET `component_id` = ?,`uid` = ?,`time_of_first_show` = ?,`time_of_last_show` = ?,`show_count` = ?,`consume_count` = ?,`domain` = ? WHERE `component_id` = ? AND `uid` = ? AND `domain` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1787700wVp c1787700wVp) {
                                C1787700wVp c1787700wVp2 = c1787700wVp;
                                String str = c1787700wVp2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1787700wVp2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                supportSQLiteStatement.bindLong(3, c1787700wVp2.LIZJ);
                                supportSQLiteStatement.bindLong(4, c1787700wVp2.LIZLLL);
                                supportSQLiteStatement.bindLong(5, c1787700wVp2.LJ);
                                supportSQLiteStatement.bindLong(6, c1787700wVp2.LJFF);
                                String str3 = c1787700wVp2.LJI;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str3);
                                }
                                String str4 = c1787700wVp2.LIZ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(8);
                                } else {
                                    supportSQLiteStatement.bindString(8, str4);
                                }
                                String str5 = c1787700wVp2.LIZIZ;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, str5);
                                }
                                String str6 = c1787700wVp2.LJI;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str6);
                                }
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0wVq
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM pz_components WHERE domain = ?";
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0wVr
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM pz_components";
                            }
                        };
                    }

                    @Override // X.InterfaceC1789800wZD
                    public final long LIZLLL(InterfaceC348701Gw interfaceC348701Gw) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(interfaceC348701Gw);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1789800wZD
                    public final int LJFF(C1787700wVp c1787700wVp) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int iHandle = handle(c1787700wVp);
                            this.LIZ.setTransactionSuccessful();
                            return iHandle;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC1789850wZI
                    public final List<C1787700wVp> LIZJ(String str, String str2) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_components WHERE component_id = ? AND domain = ?", 2);
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str2);
                        }
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_first_show");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_last_show");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "show_count");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_count");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                long j = cursorQuery.getLong(columnIndexOrThrow3);
                                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                                int i = cursorQuery.getInt(columnIndexOrThrow5);
                                int i2 = cursorQuery.getInt(columnIndexOrThrow6);
                                if (cursorQuery.isNull(columnIndexOrThrow7)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow7);
                                }
                                arrayList.add(new C1787700wVp(i, string, j, string2, j2, i2, string3));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1789850wZI
                    public final C1787700wVp LJII(String str, String str2) {
                        String string;
                        String string2;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_components WHERE component_id = ? AND domain = ?", 2);
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str2);
                        }
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        C1787700wVp c1787700wVp = null;
                        String string3 = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_first_show");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_last_show");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "show_count");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_count");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                            if (cursorQuery.moveToFirst()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                long j = cursorQuery.getLong(columnIndexOrThrow3);
                                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                                int i = cursorQuery.getInt(columnIndexOrThrow5);
                                int i2 = cursorQuery.getInt(columnIndexOrThrow6);
                                if (!cursorQuery.isNull(columnIndexOrThrow7)) {
                                    string3 = cursorQuery.getString(columnIndexOrThrow7);
                                }
                                c1787700wVp = new C1787700wVp(i, string, j, string2, j2, i2, string3);
                            }
                            return c1787700wVp;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1789850wZI
                    public final List<C1787700wVp> LJI(String str, String str2, String str3) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_components WHERE component_id = ? AND domain = ? AND uid = ?", 3);
                        if (str3 == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str3);
                        }
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str);
                        }
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(3);
                        } else {
                            roomSQLiteQueryAcquire.bindString(3, str2);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_first_show");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_last_show");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "show_count");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_count");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                long j = cursorQuery.getLong(columnIndexOrThrow3);
                                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                                int i = cursorQuery.getInt(columnIndexOrThrow5);
                                int i2 = cursorQuery.getInt(columnIndexOrThrow6);
                                if (cursorQuery.isNull(columnIndexOrThrow7)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow7);
                                }
                                arrayList.add(new C1787700wVp(i, string, j, string2, j2, i2, string3));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1789850wZI
                    public final C1787700wVp LJIIIIZZ(String str, String str2, String str3) {
                        String string;
                        String string2;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM pz_components WHERE component_id = ? AND domain = ? AND uid = ?", 3);
                        if (str3 == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str3);
                        }
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str);
                        }
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(3);
                        } else {
                            roomSQLiteQueryAcquire.bindString(3, str2);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        C1787700wVp c1787700wVp = null;
                        String string3 = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "component_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_first_show");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "time_of_last_show");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "show_count");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_count");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "domain");
                            if (cursorQuery.moveToFirst()) {
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                long j = cursorQuery.getLong(columnIndexOrThrow3);
                                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                                int i = cursorQuery.getInt(columnIndexOrThrow5);
                                int i2 = cursorQuery.getInt(columnIndexOrThrow6);
                                if (!cursorQuery.isNull(columnIndexOrThrow7)) {
                                    string3 = cursorQuery.getString(columnIndexOrThrow7);
                                }
                                c1787700wVp = new C1787700wVp(i, string, j, string2, j2, i2, string3);
                            }
                            return c1787700wVp;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1787660wVl = this.LIZLLL;
        }
        return c1787660wVl;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wVv] */
    @Override // com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase
    public final InterfaceC1789830wZG LIZLLL() {
        C1787760wVv c1787760wVv;
        if (this.LJII != null) {
            return this.LJII;
        }
        synchronized (this) {
            if (this.LJII == null) {
                this.LJII = new InterfaceC1789830wZG(this) { // from class: X.0wVv
                    public final RoomDatabase LIZ;
                    public final C1787810wW0 LIZIZ;

                    @Override // X.InterfaceC1789830wZG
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

                    @Override // X.InterfaceC1789830wZG
                    public final String getContent() {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT content FROM pz_config WHERE id = 0", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        String string = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                                string = cursorQuery.getString(0);
                            }
                            return string;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1789830wZG
                    public final String getHash() {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT hash FROM pz_config WHERE id = 0", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        String string = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                                string = cursorQuery.getString(0);
                            }
                            return string;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wW0] */
                    {
                        this.LIZ = this;
                        new EntityInsertionAdapter<C348601Gv>(this) { // from class: X.0wVw
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `pz_config` (`id`,`hash`,`content`) VALUES (?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C348601Gv c348601Gv) {
                                c348601Gv.getClass();
                                supportSQLiteStatement.bindLong(1, 0);
                                supportSQLiteStatement.bindNull(2);
                                supportSQLiteStatement.bindNull(3);
                            }
                        };
                        new EntityInsertionAdapter<C348601Gv>(this) { // from class: X.0wVx
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `pz_config` (`id`,`hash`,`content`) VALUES (?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C348601Gv c348601Gv) {
                                c348601Gv.getClass();
                                supportSQLiteStatement.bindLong(1, 0);
                                supportSQLiteStatement.bindNull(2);
                                supportSQLiteStatement.bindNull(3);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C348601Gv>(this) { // from class: X.0wVz
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `pz_config` WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C348601Gv c348601Gv) {
                                c348601Gv.getClass();
                                supportSQLiteStatement.bindLong(1, 0);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C348601Gv>(this) { // from class: X.0wVy
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `pz_config` SET `id` = ?,`hash` = ?,`content` = ? WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C348601Gv c348601Gv) {
                                c348601Gv.getClass();
                                long j = 0;
                                supportSQLiteStatement.bindLong(1, j);
                                supportSQLiteStatement.bindNull(2);
                                supportSQLiteStatement.bindNull(3);
                                supportSQLiteStatement.bindLong(4, j);
                            }
                        };
                        this.LIZIZ = new SharedSQLiteStatement(this) { // from class: X.0wW0
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM pz_config";
                            }
                        };
                    }
                };
            }
            c1787760wVv = this.LJII;
        }
        return c1787760wVv;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wXz] */
    @Override // com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase
    public final InterfaceC1789810wZE LJ() {
        C1789040wXz c1789040wXz;
        if (this.LJFF != null) {
            return this.LJFF;
        }
        synchronized (this) {
            if (this.LJFF == null) {
                this.LJFF = new InterfaceC1789810wZE(this) { // from class: X.0wXz
                    public final RoomDatabase LIZ;
                    public final C1789070wY2 LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wY2] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1789090wY4>(this) { // from class: X.0wY2
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `pz_journal_c_tags` (`id`,`journal_id`,`tag`) VALUES (?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789090wY4 c1789090wY4) {
                                C1789090wY4 c1789090wY42 = c1789090wY4;
                                Long l = c1789090wY42.LIZ;
                                if (l == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindLong(1, l.longValue());
                                }
                                supportSQLiteStatement.bindLong(2, c1789090wY42.LIZIZ);
                                String str = c1789090wY42.LIZJ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str);
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C1789090wY4>(this) { // from class: X.0wY1
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `pz_journal_c_tags` WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789090wY4 c1789090wY4) {
                                Long l = c1789090wY4.LIZ;
                                if (l == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindLong(1, l.longValue());
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C1789090wY4>(this) { // from class: X.0wY3
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `pz_journal_c_tags` SET `id` = ?,`journal_id` = ?,`tag` = ? WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789090wY4 c1789090wY4) {
                                C1789090wY4 c1789090wY42 = c1789090wY4;
                                Long l = c1789090wY42.LIZ;
                                if (l == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindLong(1, l.longValue());
                                }
                                supportSQLiteStatement.bindLong(2, c1789090wY42.LIZIZ);
                                String str = c1789090wY42.LIZJ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str);
                                }
                                Long l2 = c1789090wY42.LIZ;
                                if (l2 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindLong(4, l2.longValue());
                                }
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0wY0
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM pz_journal_c_tags";
                            }
                        };
                    }

                    @Override // X.InterfaceC1789800wZD
                    public final long LIZLLL(InterfaceC348701Gw interfaceC348701Gw) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(interfaceC348701Gw);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1789040wXz = this.LJFF;
        }
        return c1789040wXz;
    }

    @Override // com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase
    public final AbstractC1789980wZV LJFF() {
        C1789870wZK c1789870wZK;
        if (this.LJ != null) {
            return this.LJ;
        }
        synchronized (this) {
            if (this.LJ == null) {
                this.LJ = new C1789870wZK(this);
            }
            c1789870wZK = this.LJ;
        }
        return c1789870wZK;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wY5] */
    @Override // com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase
    public final InterfaceC1789840wZH LJI() {
        C1789100wY5 c1789100wY5;
        if (this.LJI != null) {
            return this.LJI;
        }
        synchronized (this) {
            if (this.LJI == null) {
                this.LJI = new InterfaceC1789840wZH(this) { // from class: X.0wY5
                    public final RoomDatabase LIZ;
                    public final C1789130wY8 LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wY8] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1789140wY9>(this) { // from class: X.0wY8
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `pz_journal_s_tags` (`id`,`journal_id`,`tag`) VALUES (?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789140wY9 c1789140wY9) {
                                C1789140wY9 c1789140wY92 = c1789140wY9;
                                Long l = c1789140wY92.LIZ;
                                if (l == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindLong(1, l.longValue());
                                }
                                supportSQLiteStatement.bindLong(2, c1789140wY92.LIZIZ);
                                String str = c1789140wY92.LIZJ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str);
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C1789140wY9>(this) { // from class: X.0wY7
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `pz_journal_s_tags` WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789140wY9 c1789140wY9) {
                                Long l = c1789140wY9.LIZ;
                                if (l == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindLong(1, l.longValue());
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C1789140wY9>(this) { // from class: X.0wYA
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `pz_journal_s_tags` SET `id` = ?,`journal_id` = ?,`tag` = ? WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789140wY9 c1789140wY9) {
                                C1789140wY9 c1789140wY92 = c1789140wY9;
                                Long l = c1789140wY92.LIZ;
                                if (l == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindLong(1, l.longValue());
                                }
                                supportSQLiteStatement.bindLong(2, c1789140wY92.LIZIZ);
                                String str = c1789140wY92.LIZJ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str);
                                }
                                Long l2 = c1789140wY92.LIZ;
                                if (l2 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindLong(4, l2.longValue());
                                }
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0wY6
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM pz_journal_s_tags";
                            }
                        };
                    }

                    @Override // X.InterfaceC1789800wZD
                    public final long LIZLLL(InterfaceC348701Gw interfaceC348701Gw) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(interfaceC348701Gw);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1789100wY5 = this.LJI;
        }
        return c1789100wY5;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wYI] */
    @Override // com.ss.android.ugc.aweme.pizza_impl.db.PzDatabase
    public final InterfaceC1789820wZF LJII() {
        C1789230wYI c1789230wYI;
        if (this.LJIIIIZZ != null) {
            return this.LJIIIIZZ;
        }
        synchronized (this) {
            if (this.LJIIIIZZ == null) {
                this.LJIIIIZZ = new InterfaceC1789820wZF(this) { // from class: X.0wYI
                    public final RoomDatabase LIZ;
                    public final C1789280wYN LIZIZ;

                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wYN] */
                    {
                        this.LIZ = this;
                        new EntityInsertionAdapter<C1789270wYM>(this) { // from class: X.0wYL
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `pz_service_config` (`service_config_key`,`key_type`,`hash`,`content`,`domain`,`info`) VALUES (?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789270wYM c1789270wYM) {
                                C1789270wYM c1789270wYM2 = c1789270wYM;
                                String str = c1789270wYM2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c1789270wYM2.LIZIZ);
                                String str2 = c1789270wYM2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c1789270wYM2.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                String str4 = c1789270wYM2.LJ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str4);
                                }
                                String str5 = c1789270wYM2.LJFF;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str5);
                                }
                            }
                        };
                        this.LIZIZ = new EntityInsertionAdapter<C1789270wYM>(this) { // from class: X.0wYN
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `pz_service_config` (`service_config_key`,`key_type`,`hash`,`content`,`domain`,`info`) VALUES (?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789270wYM c1789270wYM) {
                                C1789270wYM c1789270wYM2 = c1789270wYM;
                                String str = c1789270wYM2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c1789270wYM2.LIZIZ);
                                String str2 = c1789270wYM2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c1789270wYM2.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                String str4 = c1789270wYM2.LJ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str4);
                                }
                                String str5 = c1789270wYM2.LJFF;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str5);
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C1789270wYM>(this) { // from class: X.0wYJ
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `pz_service_config` WHERE `service_config_key` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789270wYM c1789270wYM) {
                                String str = c1789270wYM.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C1789270wYM>(this) { // from class: X.0wYO
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `pz_service_config` SET `service_config_key` = ?,`key_type` = ?,`hash` = ?,`content` = ?,`domain` = ?,`info` = ? WHERE `service_config_key` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1789270wYM c1789270wYM) {
                                C1789270wYM c1789270wYM2 = c1789270wYM;
                                String str = c1789270wYM2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c1789270wYM2.LIZIZ);
                                String str2 = c1789270wYM2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c1789270wYM2.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                String str4 = c1789270wYM2.LJ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str4);
                                }
                                String str5 = c1789270wYM2.LJFF;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str5);
                                }
                                String str6 = c1789270wYM2.LIZ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str6);
                                }
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0wYK
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM pz_service_config";
                            }
                        };
                    }

                    @Override // X.InterfaceC1789820wZF
                    public final String LIZ(String str) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT content FROM pz_service_config WHERE service_config_key = ?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        String string = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                                string = cursorQuery.getString(0);
                            }
                            return string;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1789820wZF
                    public final String LIZIZ(String str) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT hash FROM pz_service_config WHERE service_config_key = ?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        String string = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                                string = cursorQuery.getString(0);
                            }
                            return string;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC1789820wZF
                    public final long LJ(C1789270wYM c1789270wYM) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c1789270wYM);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1789230wYI = this.LJIIIIZZ;
        }
        return c1789230wYI;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "pz_components", "pz_journals", "pz_journal_c_tags", "pz_journal_s_tags", "pz_config", "pz_service_config");
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC1789850wZI.class, Collections.emptyList());
        map.put(AbstractC1789980wZV.class, Collections.emptyList());
        map.put(InterfaceC1789810wZE.class, Collections.emptyList());
        map.put(InterfaceC1789840wZH.class, Collections.emptyList());
        map.put(InterfaceC1789830wZG.class, Collections.emptyList());
        map.put(InterfaceC1789820wZF.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.execSQL("DELETE FROM `pz_components`");
            writableDatabase.execSQL("DELETE FROM `pz_journals`");
            writableDatabase.execSQL("DELETE FROM `pz_journal_c_tags`");
            writableDatabase.execSQL("DELETE FROM `pz_journal_s_tags`");
            writableDatabase.execSQL("DELETE FROM `pz_config`");
            writableDatabase.execSQL("DELETE FROM `pz_service_config`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0wVj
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
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `pz_components` (`component_id` TEXT NOT NULL, `uid` TEXT NOT NULL, `time_of_first_show` INTEGER NOT NULL, `time_of_last_show` INTEGER NOT NULL, `show_count` INTEGER NOT NULL, `consume_count` INTEGER NOT NULL, `domain` TEXT NOT NULL, PRIMARY KEY(`component_id`, `uid`, `domain`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `pz_journals` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `component_id` TEXT NOT NULL, `component_type` TEXT NOT NULL, `uid` TEXT NOT NULL, `domain` TEXT NOT NULL, `time_of_show` INTEGER NOT NULL, `time_of_hide` INTEGER NOT NULL, `time_of_consume` INTEGER NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `journal_index` ON `pz_journals` (`time_of_show` DESC)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `pz_journal_c_tags` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `journal_id` INTEGER NOT NULL, `tag` TEXT NOT NULL, FOREIGN KEY(`journal_id`) REFERENCES `pz_journals`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_pz_journal_c_tags_journal_id` ON `pz_journal_c_tags` (`journal_id`)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `pz_journal_s_tags` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `journal_id` INTEGER NOT NULL, `tag` TEXT NOT NULL, FOREIGN KEY(`journal_id`) REFERENCES `pz_journals`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
                supportSQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_pz_journal_s_tags_journal_id` ON `pz_journal_s_tags` (`journal_id`)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `pz_config` (`id` INTEGER NOT NULL, `hash` TEXT NOT NULL, `content` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `pz_service_config` (`service_config_key` TEXT NOT NULL, `key_type` INTEGER NOT NULL, `hash` TEXT NOT NULL, `content` TEXT NOT NULL, `domain` TEXT NOT NULL, `info` TEXT NOT NULL, PRIMARY KEY(`service_config_key`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b8a03ac47278537da00d743626e5f201')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `pz_components`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `pz_journals`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `pz_journal_c_tags`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `pz_journal_s_tags`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `pz_config`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `pz_service_config`");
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
                supportSQLiteDatabase.execSQL("PRAGMA foreign_keys = ON");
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
                map.put("component_id", new TableInfo.Column("component_id", "TEXT", true, 1, null, 1));
                map.put("uid", new TableInfo.Column("uid", "TEXT", true, 2, null, 1));
                map.put("time_of_first_show", new TableInfo.Column("time_of_first_show", "INTEGER", true, 0, null, 1));
                map.put("time_of_last_show", new TableInfo.Column("time_of_last_show", "INTEGER", true, 0, null, 1));
                map.put("show_count", new TableInfo.Column("show_count", "INTEGER", true, 0, null, 1));
                map.put("consume_count", new TableInfo.Column("consume_count", "INTEGER", true, 0, null, 1));
                map.put("domain", new TableInfo.Column("domain", "TEXT", true, 3, null, 1));
                TableInfo tableInfo = new TableInfo("pz_components", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "pz_components");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pz_components(com.ss.android.ugc.aweme.pizza_impl.db.entity.PzComponentEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(8);
                map2.put("id", new TableInfo.Column("id", "INTEGER", false, 1, null, 1));
                map2.put("component_id", new TableInfo.Column("component_id", "TEXT", true, 0, null, 1));
                map2.put("component_type", new TableInfo.Column("component_type", "TEXT", true, 0, null, 1));
                map2.put("uid", new TableInfo.Column("uid", "TEXT", true, 0, null, 1));
                map2.put("domain", new TableInfo.Column("domain", "TEXT", true, 0, null, 1));
                map2.put("time_of_show", new TableInfo.Column("time_of_show", "INTEGER", true, 0, null, 1));
                map2.put("time_of_hide", new TableInfo.Column("time_of_hide", "INTEGER", true, 0, null, 1));
                map2.put("time_of_consume", new TableInfo.Column("time_of_consume", "INTEGER", true, 0, null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new TableInfo.Index("journal_index", false, Arrays.asList("time_of_show"), Arrays.asList("DESC")));
                TableInfo tableInfo3 = new TableInfo("pz_journals", map2, hashSet, hashSet2);
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "pz_journals");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pz_journals(com.ss.android.ugc.aweme.pizza_impl.db.entity.PzJournalEntity).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                HashMap map3 = new HashMap(3);
                map3.put("id", new TableInfo.Column("id", "INTEGER", false, 1, null, 1));
                map3.put("journal_id", new TableInfo.Column("journal_id", "INTEGER", true, 0, null, 1));
                map3.put("tag", new TableInfo.Column("tag", "TEXT", true, 0, null, 1));
                HashSet hashSet3 = new HashSet(1);
                hashSet3.add(new TableInfo.ForeignKey("pz_journals", "CASCADE", "NO ACTION", Arrays.asList("journal_id"), Arrays.asList("id")));
                HashSet hashSet4 = new HashSet(1);
                hashSet4.add(new TableInfo.Index("index_pz_journal_c_tags_journal_id", false, Arrays.asList("journal_id"), Arrays.asList("ASC")));
                TableInfo tableInfo5 = new TableInfo("pz_journal_c_tags", map3, hashSet3, hashSet4);
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "pz_journal_c_tags");
                if (!tableInfo5.equals(tableInfo6)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("pz_journal_c_tags(com.ss.android.ugc.aweme.pizza_impl.db.entity.PzJournalCTagsEntity).\n Expected:\n");
                    sb3.append(tableInfo5);
                    sb3.append("\n Found:\n");
                    sb3.append(tableInfo6);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb3));
                }
                HashMap map4 = new HashMap(3);
                map4.put("id", new TableInfo.Column("id", "INTEGER", false, 1, null, 1));
                map4.put("journal_id", new TableInfo.Column("journal_id", "INTEGER", true, 0, null, 1));
                map4.put("tag", new TableInfo.Column("tag", "TEXT", true, 0, null, 1));
                HashSet hashSet5 = new HashSet(1);
                hashSet5.add(new TableInfo.ForeignKey("pz_journals", "CASCADE", "NO ACTION", Arrays.asList("journal_id"), Arrays.asList("id")));
                HashSet hashSet6 = new HashSet(1);
                hashSet6.add(new TableInfo.Index("index_pz_journal_s_tags_journal_id", false, Arrays.asList("journal_id"), Arrays.asList("ASC")));
                TableInfo tableInfo7 = new TableInfo("pz_journal_s_tags", map4, hashSet5, hashSet6);
                TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "pz_journal_s_tags");
                if (!tableInfo7.equals(tableInfo8)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("pz_journal_s_tags(com.ss.android.ugc.aweme.pizza_impl.db.entity.PzJournalSTagsEntity).\n Expected:\n");
                    sb4.append(tableInfo7);
                    sb4.append("\n Found:\n");
                    sb4.append(tableInfo8);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb4));
                }
                HashMap map5 = new HashMap(3);
                map5.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map5.put("hash", new TableInfo.Column("hash", "TEXT", true, 0, null, 1));
                map5.put(MiPushMessage.KEY_CONTENT, new TableInfo.Column(MiPushMessage.KEY_CONTENT, "TEXT", true, 0, null, 1));
                TableInfo tableInfo9 = new TableInfo("pz_config", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "pz_config");
                if (!tableInfo9.equals(tableInfo10)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("pz_config(com.ss.android.ugc.aweme.pizza_impl.db.entity.PzConfigEntity).\n Expected:\n");
                    sb5.append(tableInfo9);
                    sb5.append("\n Found:\n");
                    sb5.append(tableInfo10);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb5));
                }
                HashMap map6 = new HashMap(6);
                map6.put("service_config_key", new TableInfo.Column("service_config_key", "TEXT", true, 1, null, 1));
                map6.put("key_type", new TableInfo.Column("key_type", "INTEGER", true, 0, null, 1));
                map6.put("hash", new TableInfo.Column("hash", "TEXT", true, 0, null, 1));
                map6.put(MiPushMessage.KEY_CONTENT, new TableInfo.Column(MiPushMessage.KEY_CONTENT, "TEXT", true, 0, null, 1));
                map6.put("domain", new TableInfo.Column("domain", "TEXT", true, 0, null, 1));
                map6.put("info", new TableInfo.Column("info", "TEXT", true, 0, null, 1));
                TableInfo tableInfo11 = new TableInfo("pz_service_config", map6, new HashSet(0), new HashSet(0));
                TableInfo tableInfo12 = TableInfo.read(supportSQLiteDatabase, "pz_service_config");
                if (!tableInfo11.equals(tableInfo12)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("pz_service_config(com.ss.android.ugc.aweme.pizza_impl.db.entity.PzServiceConfigEntity).\n Expected:\n");
                    sb6.append(tableInfo11);
                    sb6.append("\n Found:\n");
                    sb6.append(tableInfo12);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb6));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "b8a03ac47278537da00d743626e5f201", "9d6c1459abbed6d12733a7e7dd89b991");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
