package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.ai;

import X.C1786840wUR;
import X.InterfaceC2325771Fu8;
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
import androidx.room.util.StringUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class LLMShoppingAIDatabase_Impl extends LLMShoppingAIDatabase {
    public volatile C1786840wUR LIZIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC2325771Fu8.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wUR] */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.ai.LLMShoppingAIDatabase
    public final InterfaceC2325771Fu8 LIZJ() {
        C1786840wUR c1786840wUR;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC2325771Fu8(this) { // from class: X.0wUR
                    public final RoomDatabase LIZ;
                    public final C1792740wdx LIZIZ;
                    public final C1786900wUX LIZJ;
                    public final C1786850wUS LIZLLL;
                    public final C1786860wUT LJ;
                    public final C1786870wUU LJFF;
                    public final C1786890wUW LJI;

                    @Override // X.InterfaceC2325771Fu8
                    public final void LJIILL() {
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

                    @Override // X.InterfaceC2325771Fu8
                    public final void removeAll() {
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

                    @Override // X.InterfaceC2325771Fu8
                    public final List LJIIL() {
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT message_id FROM commerce_llm_shopping_ai_guide ORDER BY id DESC LIMIT ?", 1);
                        roomSQLiteQueryAcquire.bindLong(1, 10);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                if (cursorQuery.isNull(0)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(0);
                                }
                                arrayList.add(string);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wdx] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0wUX] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wUS] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.0wUT] */
                    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wUU] */
                    /* JADX WARN: Type inference failed for: r0v6, types: [X.0wUW] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1792750wdy>(this) { // from class: X.0wdx
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `commerce_llm_shopping_ai_guide` (`id`,`message_id`,`session_id`,`message_type`,`create_time`,`content`) VALUES (?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1792750wdy c1792750wdy) {
                                C1792750wdy c1792750wdy2 = c1792750wdy;
                                supportSQLiteStatement.bindLong(1, c1792750wdy2.LIZ);
                                String str = c1792750wdy2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c1792750wdy2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c1792750wdy2.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                supportSQLiteStatement.bindLong(5, c1792750wdy2.LJ);
                                String str4 = c1792750wdy2.LJFF;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str4);
                                }
                            }
                        };
                        this.LIZJ = new EntityInsertionAdapter<C1786910wUY>(this) { // from class: X.0wUX
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `commerce_llm_shopping_ai_guide_save` (`id`,`message_id`,`session_id`,`create_time`,`scene`,`content`) VALUES (nullif(?, 0),?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1786910wUY c1786910wUY) {
                                C1786910wUY c1786910wUY2 = c1786910wUY;
                                supportSQLiteStatement.bindLong(1, c1786910wUY2.LIZ);
                                String str = c1786910wUY2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                String str2 = c1786910wUY2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                supportSQLiteStatement.bindLong(4, c1786910wUY2.LIZLLL);
                                supportSQLiteStatement.bindLong(5, c1786910wUY2.LJ);
                                String str3 = c1786910wUY2.LJFF;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str3);
                                }
                            }
                        };
                        this.LIZLLL = new SharedSQLiteStatement(this) { // from class: X.0wUS
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE commerce_llm_shopping_ai_guide SET content = ? WHERE id = ?";
                            }
                        };
                        this.LJ = new SharedSQLiteStatement(this) { // from class: X.0wUT
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM commerce_llm_shopping_ai_guide";
                            }
                        };
                        this.LJFF = new SharedSQLiteStatement(this) { // from class: X.0wUU
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM commerce_llm_shopping_ai_guide WHERE id = ?";
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0wUV
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM commerce_llm_shopping_ai_guide_save WHERE scene = ?";
                            }
                        };
                        this.LJI = new SharedSQLiteStatement(this) { // from class: X.0wUW
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM commerce_llm_shopping_ai_guide_save";
                            }
                        };
                    }

                    @Override // X.InterfaceC2325771Fu8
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

                    @Override // X.InterfaceC2325771Fu8
                    public final int LJ(int i) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select count(id) from commerce_llm_shopping_ai_guide_save WHERE scene = ?", 1);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        int i2 = 0;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            if (cursorQuery.moveToFirst()) {
                                i2 = cursorQuery.getInt(0);
                            }
                            return i2;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final void LJFF(C1786910wUY c1786910wUY) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1786900wUX) c1786910wUY);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final void LJIIJ(C1792750wdy c1792750wdy) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1792740wdx) c1792750wdy);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final List<C1792750wdy> LIZIZ(List<String> list) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("SELECT * FROM commerce_llm_shopping_ai_guide WHERE message_id in (");
                        int size = list.size();
                        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
                        sbNewStringBuilder.append(") ORDER BY id DESC");
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
                        int i = 1;
                        for (String str : list) {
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
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "session_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushMessageHelper.MESSAGE_TYPE);
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_CONTENT);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                long j2 = cursorQuery.getLong(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                arrayList.add(new C1792750wdy(j, j2, string, string2, string3, string4));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final List<C1792750wdy> LJII(String str) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM commerce_llm_shopping_ai_guide WHERE message_id = ? ", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "session_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushMessageHelper.MESSAGE_TYPE);
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_CONTENT);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                long j2 = cursorQuery.getLong(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                arrayList.add(new C1792750wdy(j, j2, string, string2, string3, string4));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final C1792750wdy LJIIIZ(long j) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM commerce_llm_shopping_ai_guide WHERE id = ? LIMIT 1", 1);
                        roomSQLiteQueryAcquire.bindLong(1, j);
                        this.LIZ.assertNotSuspendingTransaction();
                        C1792750wdy c1792750wdy = null;
                        String string4 = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "session_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushMessageHelper.MESSAGE_TYPE);
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_CONTENT);
                            if (cursorQuery.moveToFirst()) {
                                long j2 = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                long j3 = cursorQuery.getLong(columnIndexOrThrow5);
                                if (!cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string4 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                c1792750wdy = new C1792750wdy(j2, j3, string, string2, string3, string4);
                            }
                            return c1792750wdy;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final List<C1792750wdy> LJIILJJIL(long j) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM commerce_llm_shopping_ai_guide WHERE id < ?", 1);
                        roomSQLiteQueryAcquire.bindLong(1, j);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "session_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, PushMessageHelper.MESSAGE_TYPE);
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_CONTENT);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j2 = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                long j3 = cursorQuery.getLong(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                arrayList.add(new C1792750wdy(j2, j3, string, string2, string3, string4));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final void LJI(long j, String str) {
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

                    @Override // X.InterfaceC2325771Fu8
                    public final int LJIIIIZZ(int i, String str) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select count(id) from commerce_llm_shopping_ai_guide_save WHERE scene = ? and message_id = ?", 2);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        int i2 = 0;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            if (cursorQuery.moveToFirst()) {
                                i2 = cursorQuery.getInt(0);
                            }
                            return i2;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final List<C1786910wUY> LIZLLL(int i, int i2, int i3) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM commerce_llm_shopping_ai_guide_save WHERE scene = ? order by id LIMIT ? OFFSET ?", 3);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        roomSQLiteQueryAcquire.bindLong(2, i3);
                        roomSQLiteQueryAcquire.bindLong(3, i2);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "session_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Scene.SCENE_SERVICE);
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_CONTENT);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                                int i4 = cursorQuery.getInt(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                arrayList.add(new C1786910wUY(i4, string, j, j2, string2, string3));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final List<C1786910wUY> LJIILIIL(int i, int i2, int i3) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM commerce_llm_shopping_ai_guide_save WHERE scene = ? order by id desc LIMIT ? OFFSET ?", 3);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        roomSQLiteQueryAcquire.bindLong(2, i3);
                        roomSQLiteQueryAcquire.bindLong(3, i2);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "session_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Scene.SCENE_SERVICE);
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_CONTENT);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                                int i4 = cursorQuery.getInt(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                arrayList.add(new C1786910wUY(i4, string, j, j2, string2, string3));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final List LIZJ(int i, int i2, int i3, String str) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM commerce_llm_shopping_ai_guide_save WHERE scene = ? and message_id = ? order by id desc LIMIT ? OFFSET ?", 4);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str);
                        }
                        roomSQLiteQueryAcquire.bindLong(3, i3);
                        roomSQLiteQueryAcquire.bindLong(4, i2);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "session_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Scene.SCENE_SERVICE);
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_CONTENT);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                                int i4 = cursorQuery.getInt(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                arrayList.add(new C1786910wUY(i4, string, j, j2, string2, string3));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC2325771Fu8
                    public final List LJIIJJI(int i, int i2, int i3, String str) {
                        String string;
                        String string2;
                        String string3;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM commerce_llm_shopping_ai_guide_save WHERE scene = ? and message_id = ? order by id LIMIT ? OFFSET ?", 4);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str);
                        }
                        roomSQLiteQueryAcquire.bindLong(3, i3);
                        roomSQLiteQueryAcquire.bindLong(4, i2);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "message_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "session_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Scene.SCENE_SERVICE);
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_CONTENT);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                long j = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                long j2 = cursorQuery.getLong(columnIndexOrThrow4);
                                int i4 = cursorQuery.getInt(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                arrayList.add(new C1786910wUY(i4, string, j, j2, string2, string3));
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1786840wUR = this.LIZIZ;
        }
        return c1786840wUR;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "commerce_llm_shopping_ai_guide", "commerce_llm_shopping_ai_guide_save");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `commerce_llm_shopping_ai_guide`");
            writableDatabase.execSQL("DELETE FROM `commerce_llm_shopping_ai_guide_save`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0w9h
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
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `commerce_llm_shopping_ai_guide` (`id` INTEGER NOT NULL, `message_id` TEXT NOT NULL, `session_id` TEXT NOT NULL, `message_type` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `content` TEXT NOT NULL, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `commerce_llm_shopping_ai_guide_save` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `message_id` TEXT NOT NULL, `session_id` TEXT NOT NULL, `create_time` INTEGER NOT NULL, `scene` INTEGER NOT NULL, `content` TEXT NOT NULL)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a1aa20c46a5d66d2341888f795f70f0b')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `commerce_llm_shopping_ai_guide`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `commerce_llm_shopping_ai_guide_save`");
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
                map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map.put("message_id", new TableInfo.Column("message_id", "TEXT", true, 0, null, 1));
                map.put("session_id", new TableInfo.Column("session_id", "TEXT", true, 0, null, 1));
                map.put(PushMessageHelper.MESSAGE_TYPE, new TableInfo.Column(PushMessageHelper.MESSAGE_TYPE, "TEXT", true, 0, null, 1));
                map.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
                map.put(MiPushMessage.KEY_CONTENT, new TableInfo.Column(MiPushMessage.KEY_CONTENT, "TEXT", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("commerce_llm_shopping_ai_guide", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "commerce_llm_shopping_ai_guide");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("commerce_llm_shopping_ai_guide(com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.ai.LLMAIDataItem).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(6);
                map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map2.put("message_id", new TableInfo.Column("message_id", "TEXT", true, 0, null, 1));
                map2.put("session_id", new TableInfo.Column("session_id", "TEXT", true, 0, null, 1));
                map2.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
                map2.put(Scene.SCENE_SERVICE, new TableInfo.Column(Scene.SCENE_SERVICE, "INTEGER", true, 0, null, 1));
                map2.put(MiPushMessage.KEY_CONTENT, new TableInfo.Column(MiPushMessage.KEY_CONTENT, "TEXT", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("commerce_llm_shopping_ai_guide_save", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "commerce_llm_shopping_ai_guide_save");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("commerce_llm_shopping_ai_guide_save(com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.ai.LLMAISaveDataItem).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "a1aa20c46a5d66d2341888f795f70f0b", "d0101bbe693b2fc33f5ef5d12f84f175");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
