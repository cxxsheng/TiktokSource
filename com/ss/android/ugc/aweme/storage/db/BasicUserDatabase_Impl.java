package com.ss.android.ugc.aweme.storage.db;

import X.C115N;
import X.C115X;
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
import com.ss.android.ugc.aweme.framework.storage.entity.FollowerBasicUser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes30.dex */
public final class BasicUserDatabase_Impl extends BasicUserDatabase {
    public volatile C115X LIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(C115N.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.115X] */
    @Override // com.ss.android.ugc.aweme.storage.db.BasicUserDatabase
    public final C115N LIZJ() {
        C115X c115x;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new C115N(this) { // from class: X.115X
                    public final RoomDatabase LIZ;
                    public final C115Q LIZIZ;
                    public final C115Y LIZJ;
                    public final C115Z LIZLLL;
                    public final C194851115a LJ;
                    public final C194852115b LJFF;

                    @Override // X.C115N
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

                    @Override // X.C115N
                    public final List<FollowerBasicUser> getAll() throws Throwable {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        String string5;
                        String string6;
                        String string7;
                        String string8;
                        String string9;
                        String string10;
                        String string11;
                        String string12;
                        String string13;
                        String string14;
                        String string15;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM follower_basic_user", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sec_uid");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "unique_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "short_id");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "nick_name");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remark_name");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "avatar_thumb");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "follow_status");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "verification_type");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "enterprise_verify_reason");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "custom_verify");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "account_cert_info");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "signature");
                            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "secret");
                            try {
                                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "nick_name_pinyin");
                                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remark_name_pinyin");
                                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "nick_name_pinyin_initial");
                                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "remark_name_pinyin_initial");
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    FollowerBasicUser followerBasicUser = new FollowerBasicUser();
                                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                                        string = null;
                                    } else {
                                        string = cursorQuery.getString(columnIndexOrThrow);
                                    }
                                    followerBasicUser.setSecUid(string);
                                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                        string2 = null;
                                    } else {
                                        string2 = cursorQuery.getString(columnIndexOrThrow2);
                                    }
                                    followerBasicUser.setUid(string2);
                                    if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                        string3 = null;
                                    } else {
                                        string3 = cursorQuery.getString(columnIndexOrThrow3);
                                    }
                                    followerBasicUser.setUniqueId(string3);
                                    if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                        string4 = null;
                                    } else {
                                        string4 = cursorQuery.getString(columnIndexOrThrow4);
                                    }
                                    followerBasicUser.setShortId(string4);
                                    if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                        string5 = null;
                                    } else {
                                        string5 = cursorQuery.getString(columnIndexOrThrow5);
                                    }
                                    followerBasicUser.setNickName(string5);
                                    if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                        string6 = null;
                                    } else {
                                        string6 = cursorQuery.getString(columnIndexOrThrow6);
                                    }
                                    followerBasicUser.setRemarkName(string6);
                                    if (cursorQuery.isNull(columnIndexOrThrow7)) {
                                        string7 = null;
                                    } else {
                                        string7 = cursorQuery.getString(columnIndexOrThrow7);
                                    }
                                    followerBasicUser.setAvatarThumbStr(string7);
                                    followerBasicUser.setFollowStatus(cursorQuery.getInt(columnIndexOrThrow8));
                                    followerBasicUser.setVerificationType(cursorQuery.getInt(columnIndexOrThrow9));
                                    if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                        string8 = null;
                                    } else {
                                        string8 = cursorQuery.getString(columnIndexOrThrow10);
                                    }
                                    followerBasicUser.setEnterpriseVerifyReason(string8);
                                    if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                        string9 = null;
                                    } else {
                                        string9 = cursorQuery.getString(columnIndexOrThrow11);
                                    }
                                    followerBasicUser.setCustomVerify(string9);
                                    if (cursorQuery.isNull(columnIndexOrThrow12)) {
                                        string10 = null;
                                    } else {
                                        string10 = cursorQuery.getString(columnIndexOrThrow12);
                                    }
                                    followerBasicUser.setAccountCertInfo(string10);
                                    if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                        string11 = null;
                                    } else {
                                        string11 = cursorQuery.getString(columnIndexOrThrow13);
                                    }
                                    followerBasicUser.setSignature(string11);
                                    followerBasicUser.setSecret(cursorQuery.getInt(columnIndexOrThrow14));
                                    if (cursorQuery.isNull(columnIndexOrThrow15)) {
                                        string12 = null;
                                    } else {
                                        string12 = cursorQuery.getString(columnIndexOrThrow15);
                                    }
                                    followerBasicUser.setNickNamePinYin(string12);
                                    if (cursorQuery.isNull(columnIndexOrThrow16)) {
                                        string13 = null;
                                    } else {
                                        string13 = cursorQuery.getString(columnIndexOrThrow16);
                                    }
                                    followerBasicUser.setRemarkNamePinYin(string13);
                                    if (cursorQuery.isNull(columnIndexOrThrow17)) {
                                        string14 = null;
                                    } else {
                                        string14 = cursorQuery.getString(columnIndexOrThrow17);
                                    }
                                    followerBasicUser.setNickNamePinYinInitial(string14);
                                    if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                        string15 = null;
                                    } else {
                                        string15 = cursorQuery.getString(columnIndexOrThrow18);
                                    }
                                    followerBasicUser.setRemarkNamePinYinInitial(string15);
                                    arrayList.add(followerBasicUser);
                                }
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                return arrayList;
                            } catch (Throwable th) {
                                th = th;
                                cursorQuery.close();
                                roomSQLiteQueryAcquire.release();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.115Q] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.115Y] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.115Z] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.115a] */
                    /* JADX WARN: Type inference failed for: r0v4, types: [X.115b] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<FollowerBasicUser>(this) { // from class: X.115Q
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `follower_basic_user` (`sec_uid`,`uid`,`unique_id`,`short_id`,`nick_name`,`remark_name`,`avatar_thumb`,`follow_status`,`verification_type`,`enterprise_verify_reason`,`custom_verify`,`account_cert_info`,`signature`,`secret`,`nick_name_pinyin`,`remark_name_pinyin`,`nick_name_pinyin_initial`,`remark_name_pinyin_initial`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, FollowerBasicUser followerBasicUser) {
                                FollowerBasicUser followerBasicUser2 = followerBasicUser;
                                if (followerBasicUser2.getSecUid() == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, followerBasicUser2.getSecUid());
                                }
                                if (followerBasicUser2.getUid() == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, followerBasicUser2.getUid());
                                }
                                if (followerBasicUser2.getUniqueId() == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, followerBasicUser2.getUniqueId());
                                }
                                if (followerBasicUser2.getShortId() == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, followerBasicUser2.getShortId());
                                }
                                if (followerBasicUser2.getNickName() == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, followerBasicUser2.getNickName());
                                }
                                if (followerBasicUser2.getRemarkName() == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, followerBasicUser2.getRemarkName());
                                }
                                if (followerBasicUser2.getAvatarThumbStr() == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, followerBasicUser2.getAvatarThumbStr());
                                }
                                supportSQLiteStatement.bindLong(8, followerBasicUser2.getFollowStatus());
                                supportSQLiteStatement.bindLong(9, followerBasicUser2.getVerificationType());
                                if (followerBasicUser2.getEnterpriseVerifyReason() == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, followerBasicUser2.getEnterpriseVerifyReason());
                                }
                                if (followerBasicUser2.getCustomVerify() == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindString(11, followerBasicUser2.getCustomVerify());
                                }
                                if (followerBasicUser2.getAccountCertInfo() == null) {
                                    supportSQLiteStatement.bindNull(12);
                                } else {
                                    supportSQLiteStatement.bindString(12, followerBasicUser2.getAccountCertInfo());
                                }
                                if (followerBasicUser2.getSignature() == null) {
                                    supportSQLiteStatement.bindNull(13);
                                } else {
                                    supportSQLiteStatement.bindString(13, followerBasicUser2.getSignature());
                                }
                                supportSQLiteStatement.bindLong(14, followerBasicUser2.getSecret());
                                if (followerBasicUser2.getNickNamePinYin() == null) {
                                    supportSQLiteStatement.bindNull(15);
                                } else {
                                    supportSQLiteStatement.bindString(15, followerBasicUser2.getNickNamePinYin());
                                }
                                if (followerBasicUser2.getRemarkNamePinYin() == null) {
                                    supportSQLiteStatement.bindNull(16);
                                } else {
                                    supportSQLiteStatement.bindString(16, followerBasicUser2.getRemarkNamePinYin());
                                }
                                if (followerBasicUser2.getNickNamePinYinInitial() == null) {
                                    supportSQLiteStatement.bindNull(17);
                                } else {
                                    supportSQLiteStatement.bindString(17, followerBasicUser2.getNickNamePinYinInitial());
                                }
                                if (followerBasicUser2.getRemarkNamePinYinInitial() == null) {
                                    supportSQLiteStatement.bindNull(18);
                                } else {
                                    supportSQLiteStatement.bindString(18, followerBasicUser2.getRemarkNamePinYinInitial());
                                }
                            }
                        };
                        this.LIZJ = new SharedSQLiteStatement(this) { // from class: X.115Y
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE follower_basic_user SET remark_name = ?, remark_name_pinyin = ?, remark_name_pinyin_initial = ? WHERE sec_uid = ?";
                            }
                        };
                        this.LIZLLL = new SharedSQLiteStatement(this) { // from class: X.115Z
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE follower_basic_user SET follow_status = ? WHERE sec_uid = ?";
                            }
                        };
                        this.LJ = new SharedSQLiteStatement(this) { // from class: X.115a
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM follower_basic_user WHERE sec_uid = ?";
                            }
                        };
                        this.LJFF = new SharedSQLiteStatement(this) { // from class: X.115b
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM follower_basic_user";
                            }
                        };
                    }

                    @Override // X.C115N
                    public final List<Long> LIZIZ(List<FollowerBasicUser> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            List<Long> listInsertAndReturnIdsList = insertAndReturnIdsList(list);
                            this.LIZ.setTransactionSuccessful();
                            return listInsertAndReturnIdsList;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C115N
                    public final int LIZLLL(String str) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        if (str == null) {
                            supportSQLiteStatementAcquire.bindNull(1);
                        } else {
                            supportSQLiteStatementAcquire.bindString(1, str);
                        }
                        this.LIZ.beginTransaction();
                        try {
                            int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                            return iExecuteUpdateDelete;
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }

                    @Override // X.C115N
                    public final void LIZ(int i, String str) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        supportSQLiteStatementAcquire.bindLong(1, i);
                        if (str == null) {
                            supportSQLiteStatementAcquire.bindNull(2);
                        } else {
                            supportSQLiteStatementAcquire.bindString(2, str);
                        }
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }

                    @Override // X.C115N
                    public final void LIZJ(String str, String str2, String str3, String str4) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        supportSQLiteStatementAcquire.bindString(1, str2);
                        if (str3 == null) {
                            supportSQLiteStatementAcquire.bindNull(2);
                        } else {
                            supportSQLiteStatementAcquire.bindString(2, str3);
                        }
                        if (str4 == null) {
                            supportSQLiteStatementAcquire.bindNull(3);
                        } else {
                            supportSQLiteStatementAcquire.bindString(3, str4);
                        }
                        if (str == null) {
                            supportSQLiteStatementAcquire.bindNull(4);
                        } else {
                            supportSQLiteStatementAcquire.bindString(4, str);
                        }
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }
                };
            }
            c115x = this.LIZ;
        }
        return c115x;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "follower_basic_user");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `follower_basic_user`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0wUP
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(3);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `follower_basic_user` (`sec_uid` TEXT NOT NULL, `uid` TEXT, `unique_id` TEXT, `short_id` TEXT, `nick_name` TEXT, `remark_name` TEXT, `avatar_thumb` TEXT, `follow_status` INTEGER NOT NULL, `verification_type` INTEGER NOT NULL, `enterprise_verify_reason` TEXT, `custom_verify` TEXT, `account_cert_info` TEXT, `signature` TEXT, `secret` INTEGER NOT NULL, `nick_name_pinyin` TEXT, `remark_name_pinyin` TEXT, `nick_name_pinyin_initial` TEXT, `remark_name_pinyin_initial` TEXT, PRIMARY KEY(`sec_uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'db7fe278ca76e92dcdd7b0f766954b45')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `follower_basic_user`");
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
                HashMap map = new HashMap(18);
                map.put("sec_uid", new TableInfo.Column("sec_uid", "TEXT", true, 1, null, 1));
                map.put("uid", new TableInfo.Column("uid", "TEXT", false, 0, null, 1));
                map.put("unique_id", new TableInfo.Column("unique_id", "TEXT", false, 0, null, 1));
                map.put("short_id", new TableInfo.Column("short_id", "TEXT", false, 0, null, 1));
                map.put("nick_name", new TableInfo.Column("nick_name", "TEXT", false, 0, null, 1));
                map.put("remark_name", new TableInfo.Column("remark_name", "TEXT", false, 0, null, 1));
                map.put("avatar_thumb", new TableInfo.Column("avatar_thumb", "TEXT", false, 0, null, 1));
                map.put("follow_status", new TableInfo.Column("follow_status", "INTEGER", true, 0, null, 1));
                map.put("verification_type", new TableInfo.Column("verification_type", "INTEGER", true, 0, null, 1));
                map.put("enterprise_verify_reason", new TableInfo.Column("enterprise_verify_reason", "TEXT", false, 0, null, 1));
                map.put("custom_verify", new TableInfo.Column("custom_verify", "TEXT", false, 0, null, 1));
                map.put("account_cert_info", new TableInfo.Column("account_cert_info", "TEXT", false, 0, null, 1));
                map.put("signature", new TableInfo.Column("signature", "TEXT", false, 0, null, 1));
                map.put("secret", new TableInfo.Column("secret", "INTEGER", true, 0, null, 1));
                map.put("nick_name_pinyin", new TableInfo.Column("nick_name_pinyin", "TEXT", false, 0, null, 1));
                map.put("remark_name_pinyin", new TableInfo.Column("remark_name_pinyin", "TEXT", false, 0, null, 1));
                map.put("nick_name_pinyin_initial", new TableInfo.Column("nick_name_pinyin_initial", "TEXT", false, 0, null, 1));
                map.put("remark_name_pinyin_initial", new TableInfo.Column("remark_name_pinyin_initial", "TEXT", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("follower_basic_user", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "follower_basic_user");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("follower_basic_user(com.ss.android.ugc.aweme.framework.storage.entity.FollowerBasicUser).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "db7fe278ca76e92dcdd7b0f766954b45", "3c22fce304682508c2700ace71098f69");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
