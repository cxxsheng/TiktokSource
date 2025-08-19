package com.ss.android.ugc.aweme.im.incentive_chat.impl.db;

import O.O;
import X.C0KOM;
import X.C1855980yHx;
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
import androidx.room.util.StringUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.IndicatorInfo;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes30.dex */
public final class IncentiveChatDatabase_Impl extends IncentiveChatDatabase {
    public volatile C1855980yHx LIZ;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(C0KOM.class, Collections.emptyList());
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yHx] */
    @Override // com.ss.android.ugc.aweme.im.incentive_chat.impl.db.IncentiveChatDatabase
    public final C0KOM LIZJ() {
        C1855980yHx c1855980yHx;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new C0KOM(this) { // from class: X.0yHx
                    public final RoomDatabase LIZ;
                    public final C1855970yHw LIZIZ;
                    public final C1855990yHy LIZJ;
                    public final C1855960yHv LIZLLL;
                    public final C1856010yI0 LJ;
                    public final C1856060yI5 LJFF;
                    public final C1856080yI7 LJI;

                    @Override // X.C0KOM
                    public final List<C1856020yI1> LIZJ() {
                        String string;
                        String string2;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM identity", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "relation_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "identity_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interaction_type");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "invite_type");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_update_time");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C1856020yI1 c1856020yI1 = new C1856020yI1();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                Intrinsics.checkNotNullParameter(string, "<set-?>");
                                c1856020yI1.LIZ = string;
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                Intrinsics.checkNotNullParameter(string2, "<set-?>");
                                c1856020yI1.LIZIZ = string2;
                                c1856020yI1.LIZJ = cursorQuery.getInt(columnIndexOrThrow3);
                                c1856020yI1.LIZLLL = cursorQuery.getInt(columnIndexOrThrow4);
                                c1856020yI1.LJ = cursorQuery.getLong(columnIndexOrThrow5);
                                arrayList.add(c1856020yI1);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.C0KOM
                    public final List<C1855900yHp> LIZLLL() {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        String string5;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM chat_relation", 0);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversation_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "relation_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversation_short_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "inviter_id");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "relation_status");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "quota");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "used_quota");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "group");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_update_time");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "indicator_info");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C1855900yHp c1855900yHp = new C1855900yHp();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                Intrinsics.checkNotNullParameter(string, "<set-?>");
                                c1855900yHp.LIZ = string;
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                Intrinsics.checkNotNullParameter(string2, "<set-?>");
                                c1855900yHp.LIZIZ = string2;
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                c1855900yHp.LIZJ = string3;
                                c1855900yHp.LIZLLL = cursorQuery.getLong(columnIndexOrThrow4);
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow5);
                                }
                                c1855900yHp.LJ = string4;
                                c1855900yHp.LJFF = cursorQuery.getInt(columnIndexOrThrow6);
                                c1855900yHp.LJI = cursorQuery.getInt(columnIndexOrThrow7);
                                c1855900yHp.LJII = cursorQuery.getInt(columnIndexOrThrow8);
                                c1855900yHp.LJIIIIZZ = cursorQuery.getInt(columnIndexOrThrow9);
                                c1855900yHp.LJIIIZ = cursorQuery.getLong(columnIndexOrThrow10);
                                if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                    string5 = null;
                                } else {
                                    string5 = cursorQuery.getString(columnIndexOrThrow11);
                                }
                                c1855900yHp.LJIIJ = C21008084t.LIZ(string5);
                                arrayList.add(c1855900yHp);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.C0KOM
                    public final List<ChatRelation> LJIIIZ(int i) {
                        this.LIZ.beginTransaction();
                        try {
                            List<ChatRelation> listLIZ = C0KON.LIZ(this, i);
                            this.LIZ.setTransactionSuccessful();
                            return listLIZ;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C0KOM
                    public final void LJIIJ(ChatRelation chatRelation) {
                        this.LIZ.beginTransaction();
                        try {
                            C0KON.LIZIZ(this, chatRelation);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C0KOM
                    public final void LIZ(C1856020yI1 c1856020yI1) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1855990yHy) c1856020yI1);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C0KOM
                    public final void LIZIZ(String str) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        if (str == null) {
                            supportSQLiteStatementAcquire.bindNull(1);
                        } else {
                            supportSQLiteStatementAcquire.bindString(1, str);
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

                    @Override // X.C0KOM
                    public final void LJ(String str) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        if (str == null) {
                            supportSQLiteStatementAcquire.bindNull(1);
                        } else {
                            supportSQLiteStatementAcquire.bindString(1, str);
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

                    @Override // X.C0KOM
                    public final void LJFF(List<C1856020yI1> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C0KOM
                    public final void LJIIIIZZ(C1855890yHo c1855890yHo) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1855960yHv) c1855890yHo);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.C0KOM
                    public final void LJIIL(C1855900yHp c1855900yHp) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C1855970yHw) c1855900yHp);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0yHw] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0yHy] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0yHv] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.0yI0] */
                    /* JADX WARN: Type inference failed for: r0v6, types: [X.0yI5] */
                    /* JADX WARN: Type inference failed for: r0v8, types: [X.0yI7] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C1855900yHp>(this) { // from class: X.0yHw
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `chat_relation` (`conversation_id`,`relation_id`,`conversation_short_id`,`create_time`,`inviter_id`,`relation_status`,`quota`,`used_quota`,`group`,`last_update_time`,`indicator_info`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1855900yHp c1855900yHp) {
                                String str;
                                C1855900yHp c1855900yHp2 = c1855900yHp;
                                String str2 = c1855900yHp2.LIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str2);
                                }
                                String str3 = c1855900yHp2.LIZIZ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str3);
                                }
                                String str4 = c1855900yHp2.LIZJ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str4);
                                }
                                supportSQLiteStatement.bindLong(4, c1855900yHp2.LIZLLL);
                                String str5 = c1855900yHp2.LJ;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str5);
                                }
                                supportSQLiteStatement.bindLong(6, c1855900yHp2.LJFF);
                                supportSQLiteStatement.bindLong(7, c1855900yHp2.LJI);
                                supportSQLiteStatement.bindLong(8, c1855900yHp2.LJII);
                                supportSQLiteStatement.bindLong(9, c1855900yHp2.LJIIIIZZ);
                                supportSQLiteStatement.bindLong(10, c1855900yHp2.LJIIIZ);
                                IndicatorInfo indicatorInfo = c1855900yHp2.LJIIJ;
                                String str6 = null;
                                if (indicatorInfo != null) {
                                    try {
                                        String json = new Gson().toJson(indicatorInfo);
                                        Result.m1866constructorimpl(json);
                                        str = json;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.db.IndicatorInfoConverter", "indicatorInfo2String", "java/lang/Throwable", ProfileManager.VERSION);
                                        Object objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                        str = objCreateFailure;
                                    }
                                    if (!Result.m1872isFailureimpl(str)) {
                                        str6 = str;
                                    }
                                    str6 = str6;
                                }
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindString(11, str6);
                                }
                            }
                        };
                        this.LIZJ = new EntityInsertionAdapter<C1856020yI1>(this) { // from class: X.0yHy
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `identity` (`relation_id`,`identity_id`,`interaction_type`,`invite_type`,`last_update_time`) VALUES (?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1856020yI1 c1856020yI1) {
                                C1856020yI1 c1856020yI12 = c1856020yI1;
                                String str = c1856020yI12.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1856020yI12.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                supportSQLiteStatement.bindLong(3, c1856020yI12.LIZJ);
                                supportSQLiteStatement.bindLong(4, c1856020yI12.LIZLLL);
                                supportSQLiteStatement.bindLong(5, c1856020yI12.LJ);
                            }
                        };
                        this.LIZLLL = new EntityInsertionAdapter<C1855890yHo>(this) { // from class: X.0yHv
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `progress` (`relation_id`,`conversation_id`,`conversation_short_id`,`overall_progress`,`target_progress`,`hasCompleted`,`version`,`special_bonus`,`cool_down_status`,`activation_status`,`suppression_info`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1855890yHo c1855890yHo) {
                                String str;
                                C1855890yHo c1855890yHo2 = c1855890yHo;
                                String str2 = c1855890yHo2.LIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str2);
                                }
                                String str3 = c1855890yHo2.LIZIZ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str3);
                                }
                                String str4 = c1855890yHo2.LIZJ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str4);
                                }
                                supportSQLiteStatement.bindLong(4, c1855890yHo2.LIZLLL);
                                supportSQLiteStatement.bindLong(5, c1855890yHo2.LJ);
                                supportSQLiteStatement.bindLong(6, c1855890yHo2.LJFF ? 1L : 0L);
                                supportSQLiteStatement.bindLong(7, c1855890yHo2.LJI);
                                supportSQLiteStatement.bindLong(8, c1855890yHo2.LJII);
                                String strLIZ = C1855650yHQ.LIZ(c1855890yHo2.LJIIIIZZ);
                                if (strLIZ == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, strLIZ);
                                }
                                String strLIZ2 = C1855650yHQ.LIZ(c1855890yHo2.LJIIIZ);
                                if (strLIZ2 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, strLIZ2);
                                }
                                C504950JkQ c504950JkQ = c1855890yHo2.LJIIJ;
                                String str5 = null;
                                if (c504950JkQ != null) {
                                    try {
                                        String json = new Gson().toJson(c504950JkQ);
                                        Result.m1866constructorimpl(json);
                                        str = json;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.db.ind4", "sup6stacon55str", "java/lang/Throwable", ProfileManager.VERSION);
                                        Object objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                        str = objCreateFailure;
                                    }
                                    if (!Result.m1872isFailureimpl(str)) {
                                        str5 = str;
                                    }
                                    str5 = str5;
                                }
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindString(11, str5);
                                }
                            }
                        };
                        this.LJ = new EntityDeletionOrUpdateAdapter<C1856020yI1>(this) { // from class: X.0yI0
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `identity` WHERE `relation_id` = ? AND `identity_id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C1856020yI1 c1856020yI1) {
                                C1856020yI1 c1856020yI12 = c1856020yI1;
                                String str = c1856020yI12.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c1856020yI12.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0yI3
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM chat_relation";
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0yI4
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM chat_relation WHERE conversation_id=?";
                            }
                        };
                        this.LJFF = new SharedSQLiteStatement(this) { // from class: X.0yI5
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM identity WHERE relation_id=?";
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0yI6
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM identity";
                            }
                        };
                        this.LJI = new SharedSQLiteStatement(this) { // from class: X.0yI7
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM progress WHERE conversation_id = ?";
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.0yI2
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM progress";
                            }
                        };
                    }

                    @Override // X.C0KOM
                    public final void LJII(List<String> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("DELETE FROM identity WHERE relation_id IN (");
                        StringUtil.appendPlaceholders(sbNewStringBuilder, list.size());
                        sbNewStringBuilder.append(")");
                        SupportSQLiteStatement supportSQLiteStatementCompileStatement = this.LIZ.compileStatement(sbNewStringBuilder.toString());
                        int i = 1;
                        for (String str : list) {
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

                    @Override // X.C0KOM
                    public final void LJIIJJI(List<String> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("DELETE FROM progress WHERE relation_id IN (");
                        StringUtil.appendPlaceholders(sbNewStringBuilder, list.size());
                        sbNewStringBuilder.append(")");
                        SupportSQLiteStatement supportSQLiteStatementCompileStatement = this.LIZ.compileStatement(sbNewStringBuilder.toString());
                        int i = 1;
                        for (String str : list) {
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

                    @Override // X.C0KOM
                    public final void LJIILIIL(List<String> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("DELETE FROM chat_relation WHERE relation_id IN (");
                        StringUtil.appendPlaceholders(sbNewStringBuilder, list.size());
                        sbNewStringBuilder.append(")");
                        SupportSQLiteStatement supportSQLiteStatementCompileStatement = this.LIZ.compileStatement(sbNewStringBuilder.toString());
                        int i = 1;
                        for (String str : list) {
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

                    @Override // X.C0KOM
                    public final ChatRelation LJIILJJIL(String conversationId) {
                        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                        try {
                            C1855900yHp c1855900yHpLJIILLIIL = LJIILLIIL(conversationId);
                            if (c1855900yHpLJIILLIIL != null) {
                                List<C1856020yI1> listLJIILL = LJIILL(c1855900yHpLJIILLIIL.LIZIZ);
                                ChatRelation chatRelationLIZ = C1855840yHj.LIZ(c1855900yHpLJIILLIIL);
                                List<RelationIdentity> identityList = chatRelationLIZ.getIdentityList();
                                Intrinsics.checkNotNull(identityList, "null cannot be cast to non-null type kotlin.collections.MutableList<com.ss.android.ugc.aweme.im.service.model.incentivechat.RelationIdentity>");
                                List listAsMutableList = TypeIntrinsics.asMutableList(identityList);
                                Iterator it = ((ArrayList) listLJIILL).iterator();
                                while (it.hasNext()) {
                                    listAsMutableList.add(C1856000yHz.LIZIZ((C1856020yI1) it.next()));
                                }
                                return chatRelationLIZ;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.db.ii", "qcha3rel1", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.LIZJ(O.C("queryChatRelation fail: ", e.getMessage()));
                        }
                        return null;
                    }

                    public final List<C1856020yI1> LJIILL(String str) {
                        String string;
                        String string2;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM identity WHERE relation_id =?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "relation_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "identity_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "interaction_type");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "invite_type");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_update_time");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C1856020yI1 c1856020yI1 = new C1856020yI1();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                Intrinsics.checkNotNullParameter(string, "<set-?>");
                                c1856020yI1.LIZ = string;
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                Intrinsics.checkNotNullParameter(string2, "<set-?>");
                                c1856020yI1.LIZIZ = string2;
                                c1856020yI1.LIZJ = cursorQuery.getInt(columnIndexOrThrow3);
                                c1856020yI1.LIZLLL = cursorQuery.getInt(columnIndexOrThrow4);
                                c1856020yI1.LJ = cursorQuery.getLong(columnIndexOrThrow5);
                                arrayList.add(c1856020yI1);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    public final C1855900yHp LJIILLIIL(String str) {
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        String string5;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM chat_relation WHERE conversation_id =?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        C1855900yHp c1855900yHp = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversation_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "relation_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversation_short_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "create_time");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "inviter_id");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "relation_status");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "quota");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "used_quota");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "group");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "last_update_time");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "indicator_info");
                            if (cursorQuery.moveToFirst()) {
                                c1855900yHp = new C1855900yHp();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow);
                                }
                                Intrinsics.checkNotNullParameter(string, "<set-?>");
                                c1855900yHp.LIZ = string;
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                Intrinsics.checkNotNullParameter(string2, "<set-?>");
                                c1855900yHp.LIZIZ = string2;
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                c1855900yHp.LIZJ = string3;
                                c1855900yHp.LIZLLL = cursorQuery.getLong(columnIndexOrThrow4);
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow5);
                                }
                                c1855900yHp.LJ = string4;
                                c1855900yHp.LJFF = cursorQuery.getInt(columnIndexOrThrow6);
                                c1855900yHp.LJI = cursorQuery.getInt(columnIndexOrThrow7);
                                c1855900yHp.LJII = cursorQuery.getInt(columnIndexOrThrow8);
                                c1855900yHp.LJIIIIZZ = cursorQuery.getInt(columnIndexOrThrow9);
                                c1855900yHp.LJIIIZ = cursorQuery.getLong(columnIndexOrThrow10);
                                if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                    string5 = null;
                                } else {
                                    string5 = cursorQuery.getString(columnIndexOrThrow11);
                                }
                                c1855900yHp.LJIIJ = C21008084t.LIZ(string5);
                            }
                            return c1855900yHp;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.C0KOM
                    public final C1855890yHo LJI(String str) {
                        String string;
                        String string2;
                        boolean z;
                        String string3;
                        String string4;
                        String string5;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM progress where relation_id = ?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        C1855890yHo c1855890yHo = null;
                        String string6 = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "relation_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversation_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "conversation_short_id");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "overall_progress");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "target_progress");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "hasCompleted");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "version");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "special_bonus");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cool_down_status");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "activation_status");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "suppression_info");
                            if (cursorQuery.moveToFirst()) {
                                C1855890yHo c1855890yHo2 = new C1855890yHo();
                                if (!cursorQuery.isNull(columnIndexOrThrow)) {
                                    string6 = cursorQuery.getString(columnIndexOrThrow);
                                }
                                Intrinsics.checkNotNullParameter(string6, "<set-?>");
                                c1855890yHo2.LIZ = string6;
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                c1855890yHo2.LIZIZ = string;
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    string2 = null;
                                } else {
                                    string2 = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                c1855890yHo2.LIZJ = string2;
                                c1855890yHo2.LIZLLL = cursorQuery.getLong(columnIndexOrThrow4);
                                c1855890yHo2.LJ = cursorQuery.getLong(columnIndexOrThrow5);
                                if (cursorQuery.getInt(columnIndexOrThrow6) != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c1855890yHo2.LJFF = z;
                                c1855890yHo2.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                c1855890yHo2.LJII = cursorQuery.getInt(columnIndexOrThrow8);
                                if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                    string3 = null;
                                } else {
                                    string3 = cursorQuery.getString(columnIndexOrThrow9);
                                }
                                c1855890yHo2.LJIIIIZZ = C1855650yHQ.LIZIZ(string3);
                                if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                    string4 = null;
                                } else {
                                    string4 = cursorQuery.getString(columnIndexOrThrow10);
                                }
                                c1855890yHo2.LJIIIZ = C1855650yHQ.LIZIZ(string4);
                                if (cursorQuery.isNull(columnIndexOrThrow11)) {
                                    string5 = null;
                                } else {
                                    string5 = cursorQuery.getString(columnIndexOrThrow11);
                                }
                                c1855890yHo2.LJIIJ = C1855650yHQ.LIZJ(string5);
                                c1855890yHo = c1855890yHo2;
                            }
                            return c1855890yHo;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c1855980yHx = this.LIZ;
        }
        return c1855980yHx;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "chat_relation", "identity", "progress");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `chat_relation`");
            writableDatabase.execSQL("DELETE FROM `identity`");
            writableDatabase.execSQL("DELETE FROM `progress`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0wUQ
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(5);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `chat_relation` (`conversation_id` TEXT NOT NULL, `relation_id` TEXT NOT NULL, `conversation_short_id` TEXT, `create_time` INTEGER NOT NULL, `inviter_id` TEXT, `relation_status` INTEGER NOT NULL, `quota` INTEGER NOT NULL, `used_quota` INTEGER NOT NULL, `group` INTEGER NOT NULL, `last_update_time` INTEGER NOT NULL, `indicator_info` TEXT, PRIMARY KEY(`conversation_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `identity` (`relation_id` TEXT NOT NULL, `identity_id` TEXT NOT NULL, `interaction_type` INTEGER NOT NULL, `invite_type` INTEGER NOT NULL, `last_update_time` INTEGER NOT NULL, PRIMARY KEY(`relation_id`, `identity_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `progress` (`relation_id` TEXT NOT NULL, `conversation_id` TEXT, `conversation_short_id` TEXT, `overall_progress` INTEGER NOT NULL, `target_progress` INTEGER NOT NULL, `hasCompleted` INTEGER NOT NULL, `version` INTEGER NOT NULL, `special_bonus` INTEGER NOT NULL, `cool_down_status` TEXT, `activation_status` TEXT, `suppression_info` TEXT, PRIMARY KEY(`relation_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '153c09f47a5d87106f5743ce0758d126')");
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
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `chat_relation`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `identity`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `progress`");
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
                HashMap map = new HashMap(11);
                map.put("conversation_id", new TableInfo.Column("conversation_id", "TEXT", true, 1, null, 1));
                map.put("relation_id", new TableInfo.Column("relation_id", "TEXT", true, 0, null, 1));
                map.put("conversation_short_id", new TableInfo.Column("conversation_short_id", "TEXT", false, 0, null, 1));
                map.put("create_time", new TableInfo.Column("create_time", "INTEGER", true, 0, null, 1));
                map.put("inviter_id", new TableInfo.Column("inviter_id", "TEXT", false, 0, null, 1));
                map.put("relation_status", new TableInfo.Column("relation_status", "INTEGER", true, 0, null, 1));
                map.put("quota", new TableInfo.Column("quota", "INTEGER", true, 0, null, 1));
                map.put("used_quota", new TableInfo.Column("used_quota", "INTEGER", true, 0, null, 1));
                map.put("group", new TableInfo.Column("group", "INTEGER", true, 0, null, 1));
                map.put("last_update_time", new TableInfo.Column("last_update_time", "INTEGER", true, 0, null, 1));
                map.put("indicator_info", new TableInfo.Column("indicator_info", "TEXT", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("chat_relation", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "chat_relation");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("chat_relation(com.ss.android.ugc.aweme.im.incentive_chat.impl.db.ChatRelationEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(5);
                map2.put("relation_id", new TableInfo.Column("relation_id", "TEXT", true, 1, null, 1));
                map2.put("identity_id", new TableInfo.Column("identity_id", "TEXT", true, 2, null, 1));
                map2.put("interaction_type", new TableInfo.Column("interaction_type", "INTEGER", true, 0, null, 1));
                map2.put("invite_type", new TableInfo.Column("invite_type", "INTEGER", true, 0, null, 1));
                map2.put("last_update_time", new TableInfo.Column("last_update_time", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("identity", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "identity");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("identity(com.ss.android.ugc.aweme.im.incentive_chat.impl.db.RelationIdentityEntity).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                HashMap map3 = new HashMap(11);
                map3.put("relation_id", new TableInfo.Column("relation_id", "TEXT", true, 1, null, 1));
                map3.put("conversation_id", new TableInfo.Column("conversation_id", "TEXT", false, 0, null, 1));
                map3.put("conversation_short_id", new TableInfo.Column("conversation_short_id", "TEXT", false, 0, null, 1));
                map3.put("overall_progress", new TableInfo.Column("overall_progress", "INTEGER", true, 0, null, 1));
                map3.put("target_progress", new TableInfo.Column("target_progress", "INTEGER", true, 0, null, 1));
                map3.put("hasCompleted", new TableInfo.Column("hasCompleted", "INTEGER", true, 0, null, 1));
                map3.put("version", new TableInfo.Column("version", "INTEGER", true, 0, null, 1));
                map3.put("special_bonus", new TableInfo.Column("special_bonus", "INTEGER", true, 0, null, 1));
                map3.put("cool_down_status", new TableInfo.Column("cool_down_status", "TEXT", false, 0, null, 1));
                map3.put("activation_status", new TableInfo.Column("activation_status", "TEXT", false, 0, null, 1));
                map3.put("suppression_info", new TableInfo.Column("suppression_info", "TEXT", false, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("progress", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "progress");
                if (!tableInfo5.equals(tableInfo6)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("progress(com.ss.android.ugc.aweme.im.incentive_chat.impl.db.ChatProgressEntity).\n Expected:\n");
                    sb3.append(tableInfo5);
                    sb3.append("\n Found:\n");
                    sb3.append(tableInfo6);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb3));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "153c09f47a5d87106f5743ce0758d126", "3175581b314279b1d3bc5f5c8c700fd5");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
