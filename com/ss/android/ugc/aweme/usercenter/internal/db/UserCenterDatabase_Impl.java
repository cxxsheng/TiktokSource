package com.ss.android.ugc.aweme.usercenter.internal.db;

import X.AbstractC380680EpT;
import X.AbstractC380690EpU;
import X.AbstractC380700EpV;
import X.AbstractC380710EpW;
import X.AbstractC380720EpX;
import X.AbstractC380730EpY;
import X.AbstractC380740EpZ;
import X.AbstractC380750Epa;
import X.AbstractC380760Epb;
import X.AbstractC380770Epc;
import X.AbstractC380780Epd;
import X.AbstractC380790Epe;
import X.AbstractC380800Epf;
import X.AbstractC380810Epg;
import X.C1787950wWE;
import X.C1787990wWI;
import X.C1788030wWM;
import X.C1788070wWQ;
import X.C1788110wWU;
import X.C1788150wWY;
import X.C1788190wWc;
import X.C1788230wWg;
import X.C1788270wWk;
import X.C1788310wWo;
import X.C1788350wWs;
import X.C1788390wWw;
import X.C1788790wXa;
import X.C1788830wXe;
import android.database.Cursor;
import androidx.room.DatabaseConfiguration;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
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
public final class UserCenterDatabase_Impl extends UserCenterDatabase {
    public volatile C1788390wWw LIZ;
    public volatile C1788150wWY LIZIZ;
    public volatile C1788230wWg LIZJ;
    public volatile C1788310wWo LIZLLL;
    public volatile C1788270wWk LJ;
    public volatile C1788830wXe LJFF;
    public volatile C1788790wXa LJI;
    public volatile C1788350wWs LJII;
    public volatile C1788190wWc LJIIIIZZ;
    public volatile C1788030wWM LJIIIZ;
    public volatile C1787990wWI LJIIJ;
    public volatile C1787950wWE LJIIJJI;
    public volatile C1788110wWU LJIIL;
    public volatile C1788070wWQ LJIILIIL;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wXa] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380800Epf LIZJ() {
        C1788790wXa c1788790wXa;
        if (this.LJI != null) {
            return this.LJI;
        }
        synchronized (this) {
            if (this.LJI == null) {
                this.LJI = new AbstractC380800Epf(this) { // from class: X.0wXa
                    public final RoomDatabase LIZ;
                    public final C1788800wXb LIZIZ;
                    public final C1788810wXc LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(-1928396613);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wXb] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wXc] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C381400Eqd>(this) { // from class: X.0wXb
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `basic_user` (`uid`,`sec_uid`,`short_id`,`unique_id`,`nickname`,`avatar_thumb`,`remark_name`,`follow_status`,`follower_status`,`signature`,`custom_verify`,`enterprise_verify_reason`,`account_cert_info`,`verification_type`,`secret`,`gender`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381400Eqd c381400Eqd) {
                                C381400Eqd c381400Eqd2 = c381400Eqd;
                                String str = c381400Eqd2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c381400Eqd2.LJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c381400Eqd2.LJFF;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                String str4 = c381400Eqd2.LJI;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str4);
                                }
                                String str5 = c381400Eqd2.LJII;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str5);
                                }
                                String str6 = c381400Eqd2.LJIIIIZZ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str6);
                                }
                                String str7 = c381400Eqd2.LJIIIZ;
                                if (str7 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str7);
                                }
                                supportSQLiteStatement.bindLong(8, c381400Eqd2.LJIIJ);
                                supportSQLiteStatement.bindLong(9, c381400Eqd2.LJIIJJI);
                                String str8 = c381400Eqd2.LJIIL;
                                if (str8 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str8);
                                }
                                String str9 = c381400Eqd2.LJIILIIL;
                                if (str9 == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindString(11, str9);
                                }
                                String str10 = c381400Eqd2.LJIILJJIL;
                                if (str10 == null) {
                                    supportSQLiteStatement.bindNull(12);
                                } else {
                                    supportSQLiteStatement.bindString(12, str10);
                                }
                                String str11 = c381400Eqd2.LJIILL;
                                if (str11 == null) {
                                    supportSQLiteStatement.bindNull(13);
                                } else {
                                    supportSQLiteStatement.bindString(13, str11);
                                }
                                supportSQLiteStatement.bindLong(14, c381400Eqd2.LJIILLIIL);
                                supportSQLiteStatement.bindLong(15, c381400Eqd2.LJIIZILJ);
                                supportSQLiteStatement.bindLong(16, c381400Eqd2.LJIJ);
                                supportSQLiteStatement.bindLong(17, c381400Eqd2.LIZ);
                                supportSQLiteStatement.bindLong(18, c381400Eqd2.LIZIZ);
                                supportSQLiteStatement.bindLong(19, c381400Eqd2.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C381400Eqd>(this) { // from class: X.0wXd
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `basic_user` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381400Eqd c381400Eqd) {
                                String str = c381400Eqd.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C381400Eqd>(this) { // from class: X.0wXc
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `basic_user` SET `uid` = ?,`sec_uid` = ?,`short_id` = ?,`unique_id` = ?,`nickname` = ?,`avatar_thumb` = ?,`remark_name` = ?,`follow_status` = ?,`follower_status` = ?,`signature` = ?,`custom_verify` = ?,`enterprise_verify_reason` = ?,`account_cert_info` = ?,`verification_type` = ?,`secret` = ?,`gender` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381400Eqd c381400Eqd) {
                                C381400Eqd c381400Eqd2 = c381400Eqd;
                                String str = c381400Eqd2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c381400Eqd2.LJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c381400Eqd2.LJFF;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                String str4 = c381400Eqd2.LJI;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str4);
                                }
                                String str5 = c381400Eqd2.LJII;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str5);
                                }
                                String str6 = c381400Eqd2.LJIIIIZZ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str6);
                                }
                                String str7 = c381400Eqd2.LJIIIZ;
                                if (str7 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str7);
                                }
                                supportSQLiteStatement.bindLong(8, c381400Eqd2.LJIIJ);
                                supportSQLiteStatement.bindLong(9, c381400Eqd2.LJIIJJI);
                                String str8 = c381400Eqd2.LJIIL;
                                if (str8 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str8);
                                }
                                String str9 = c381400Eqd2.LJIILIIL;
                                if (str9 == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindString(11, str9);
                                }
                                String str10 = c381400Eqd2.LJIILJJIL;
                                if (str10 == null) {
                                    supportSQLiteStatement.bindNull(12);
                                } else {
                                    supportSQLiteStatement.bindString(12, str10);
                                }
                                String str11 = c381400Eqd2.LJIILL;
                                if (str11 == null) {
                                    supportSQLiteStatement.bindNull(13);
                                } else {
                                    supportSQLiteStatement.bindString(13, str11);
                                }
                                supportSQLiteStatement.bindLong(14, c381400Eqd2.LJIILLIIL);
                                supportSQLiteStatement.bindLong(15, c381400Eqd2.LJIIZILJ);
                                supportSQLiteStatement.bindLong(16, c381400Eqd2.LJIJ);
                                supportSQLiteStatement.bindLong(17, c381400Eqd2.LIZ);
                                supportSQLiteStatement.bindLong(18, c381400Eqd2.LIZIZ);
                                supportSQLiteStatement.bindLong(19, c381400Eqd2.LIZJ ? 1L : 0L);
                                String str12 = c381400Eqd2.LIZLLL;
                                if (str12 == null) {
                                    supportSQLiteStatement.bindNull(20);
                                } else {
                                    supportSQLiteStatement.bindString(20, str12);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C381400Eqd> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C381400Eqd> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C381400Eqd LJIILIIL(Cursor cursor) {
                        int i;
                        boolean z;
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
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "sec_uid");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "short_id");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "unique_id");
                        int iLJIILJJIL5 = LJIILJJIL(cursor, "nickname");
                        int iLJIILJJIL6 = LJIILJJIL(cursor, "avatar_thumb");
                        int iLJIILJJIL7 = LJIILJJIL(cursor, "remark_name");
                        int iLJIILJJIL8 = LJIILJJIL(cursor, "follow_status");
                        int iLJIILJJIL9 = LJIILJJIL(cursor, "follower_status");
                        int iLJIILJJIL10 = LJIILJJIL(cursor, "signature");
                        int iLJIILJJIL11 = LJIILJJIL(cursor, "custom_verify");
                        int iLJIILJJIL12 = LJIILJJIL(cursor, "enterprise_verify_reason");
                        int iLJIILJJIL13 = LJIILJJIL(cursor, "account_cert_info");
                        int iLJIILJJIL14 = LJIILJJIL(cursor, "verification_type");
                        int iLJIILJJIL15 = LJIILJJIL(cursor, "secret");
                        int iLJIILJJIL16 = LJIILJJIL(cursor, "gender");
                        int iLJIILJJIL17 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL18 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL19 = LJIILJJIL(cursor, "deleted");
                        C381400Eqd c381400Eqd = new C381400Eqd();
                        String string11 = null;
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string10 = null;
                            } else {
                                string10 = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string10, "<set-?>");
                            c381400Eqd.LIZLLL = string10;
                            i = -1;
                        } else {
                            i = -1;
                        }
                        if (iLJIILJJIL2 != i) {
                            if (cursor.isNull(iLJIILJJIL2)) {
                                string9 = null;
                            } else {
                                string9 = cursor.getString(iLJIILJJIL2);
                            }
                            c381400Eqd.LJ = string9;
                        }
                        if (iLJIILJJIL3 != i) {
                            if (cursor.isNull(iLJIILJJIL3)) {
                                string8 = null;
                            } else {
                                string8 = cursor.getString(iLJIILJJIL3);
                            }
                            c381400Eqd.LJFF = string8;
                        }
                        if (iLJIILJJIL4 != i) {
                            if (cursor.isNull(iLJIILJJIL4)) {
                                string7 = null;
                            } else {
                                string7 = cursor.getString(iLJIILJJIL4);
                            }
                            c381400Eqd.LJI = string7;
                        }
                        if (iLJIILJJIL5 != i) {
                            if (cursor.isNull(iLJIILJJIL5)) {
                                string6 = null;
                            } else {
                                string6 = cursor.getString(iLJIILJJIL5);
                            }
                            c381400Eqd.LJII = string6;
                        }
                        if (iLJIILJJIL6 != i) {
                            if (cursor.isNull(iLJIILJJIL6)) {
                                string5 = null;
                            } else {
                                string5 = cursor.getString(iLJIILJJIL6);
                            }
                            c381400Eqd.LJIIIIZZ = string5;
                        }
                        if (iLJIILJJIL7 != i) {
                            if (cursor.isNull(iLJIILJJIL7)) {
                                string4 = null;
                            } else {
                                string4 = cursor.getString(iLJIILJJIL7);
                            }
                            c381400Eqd.LJIIIZ = string4;
                        }
                        if (iLJIILJJIL8 != i) {
                            c381400Eqd.LJIIJ = cursor.getInt(iLJIILJJIL8);
                        }
                        if (iLJIILJJIL9 != i) {
                            c381400Eqd.LJIIJJI = cursor.getInt(iLJIILJJIL9);
                        }
                        if (iLJIILJJIL10 != i) {
                            if (cursor.isNull(iLJIILJJIL10)) {
                                string3 = null;
                            } else {
                                string3 = cursor.getString(iLJIILJJIL10);
                            }
                            c381400Eqd.LJIIL = string3;
                        }
                        if (iLJIILJJIL11 != i) {
                            if (cursor.isNull(iLJIILJJIL11)) {
                                string2 = null;
                            } else {
                                string2 = cursor.getString(iLJIILJJIL11);
                            }
                            c381400Eqd.LJIILIIL = string2;
                        }
                        if (iLJIILJJIL12 != i) {
                            if (cursor.isNull(iLJIILJJIL12)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL12);
                            }
                            c381400Eqd.LJIILJJIL = string;
                        }
                        if (iLJIILJJIL13 != i) {
                            if (!cursor.isNull(iLJIILJJIL13)) {
                                string11 = cursor.getString(iLJIILJJIL13);
                            }
                            c381400Eqd.LJIILL = string11;
                        }
                        if (iLJIILJJIL14 != i) {
                            c381400Eqd.LJIILLIIL = cursor.getInt(iLJIILJJIL14);
                        }
                        if (iLJIILJJIL15 != i) {
                            c381400Eqd.LJIIZILJ = cursor.getInt(iLJIILJJIL15);
                        }
                        if (iLJIILJJIL16 != i) {
                            c381400Eqd.LJIJ = cursor.getInt(iLJIILJJIL16);
                        }
                        if (iLJIILJJIL17 != i) {
                            c381400Eqd.LIZ = cursor.getLong(iLJIILJJIL17);
                        }
                        if (iLJIILJJIL18 != i) {
                            c381400Eqd.LIZIZ = cursor.getLong(iLJIILJJIL18);
                        }
                        if (iLJIILJJIL19 != i) {
                            if (cursor.getInt(iLJIILJJIL19) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c381400Eqd.LIZJ = z;
                        }
                        return c381400Eqd;
                    }
                };
            }
            c1788790wXa = this.LJI;
        }
        return c1788790wXa;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wXe] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380810Epg LIZLLL() {
        C1788830wXe c1788830wXe;
        if (this.LJFF != null) {
            return this.LJFF;
        }
        synchronized (this) {
            if (this.LJFF == null) {
                this.LJFF = new AbstractC380810Epg(this) { // from class: X.0wXe
                    public final RoomDatabase LIZ;
                    public final C1788840wXf LIZIZ;
                    public final C1788850wXg LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(-158831628);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wXf] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wXg] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C381410Eqe>(this) { // from class: X.0wXf
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `basic_user_v2` (`uid`,`sec_uid`,`short_id`,`unique_id`,`nickname`,`avatar_thumb`,`remark_name`,`follow_status`,`follower_status`,`signature`,`custom_verify`,`enterprise_verify_reason`,`account_cert_info`,`verification_type`,`secret`,`gender`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381410Eqe c381410Eqe) {
                                C381410Eqe c381410Eqe2 = c381410Eqe;
                                String str = c381410Eqe2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c381410Eqe2.LJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c381410Eqe2.LJFF;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                String str4 = c381410Eqe2.LJI;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str4);
                                }
                                String str5 = c381410Eqe2.LJII;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str5);
                                }
                                String str6 = c381410Eqe2.LJIIIIZZ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str6);
                                }
                                String str7 = c381410Eqe2.LJIIIZ;
                                if (str7 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str7);
                                }
                                supportSQLiteStatement.bindLong(8, c381410Eqe2.LJIIJ);
                                supportSQLiteStatement.bindLong(9, c381410Eqe2.LJIIJJI);
                                String str8 = c381410Eqe2.LJIIL;
                                if (str8 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str8);
                                }
                                String str9 = c381410Eqe2.LJIILIIL;
                                if (str9 == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindString(11, str9);
                                }
                                String str10 = c381410Eqe2.LJIILJJIL;
                                if (str10 == null) {
                                    supportSQLiteStatement.bindNull(12);
                                } else {
                                    supportSQLiteStatement.bindString(12, str10);
                                }
                                String str11 = c381410Eqe2.LJIILL;
                                if (str11 == null) {
                                    supportSQLiteStatement.bindNull(13);
                                } else {
                                    supportSQLiteStatement.bindString(13, str11);
                                }
                                supportSQLiteStatement.bindLong(14, c381410Eqe2.LJIILLIIL);
                                supportSQLiteStatement.bindLong(15, c381410Eqe2.LJIIZILJ);
                                supportSQLiteStatement.bindLong(16, c381410Eqe2.LJIJ);
                                supportSQLiteStatement.bindLong(17, c381410Eqe2.LIZ);
                                supportSQLiteStatement.bindLong(18, c381410Eqe2.LIZIZ);
                                supportSQLiteStatement.bindLong(19, c381410Eqe2.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C381410Eqe>(this) { // from class: X.0wXh
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `basic_user_v2` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381410Eqe c381410Eqe) {
                                String str = c381410Eqe.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C381410Eqe>(this) { // from class: X.0wXg
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `basic_user_v2` SET `uid` = ?,`sec_uid` = ?,`short_id` = ?,`unique_id` = ?,`nickname` = ?,`avatar_thumb` = ?,`remark_name` = ?,`follow_status` = ?,`follower_status` = ?,`signature` = ?,`custom_verify` = ?,`enterprise_verify_reason` = ?,`account_cert_info` = ?,`verification_type` = ?,`secret` = ?,`gender` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381410Eqe c381410Eqe) {
                                C381410Eqe c381410Eqe2 = c381410Eqe;
                                String str = c381410Eqe2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c381410Eqe2.LJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c381410Eqe2.LJFF;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                String str4 = c381410Eqe2.LJI;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str4);
                                }
                                String str5 = c381410Eqe2.LJII;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str5);
                                }
                                String str6 = c381410Eqe2.LJIIIIZZ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str6);
                                }
                                String str7 = c381410Eqe2.LJIIIZ;
                                if (str7 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str7);
                                }
                                supportSQLiteStatement.bindLong(8, c381410Eqe2.LJIIJ);
                                supportSQLiteStatement.bindLong(9, c381410Eqe2.LJIIJJI);
                                String str8 = c381410Eqe2.LJIIL;
                                if (str8 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str8);
                                }
                                String str9 = c381410Eqe2.LJIILIIL;
                                if (str9 == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindString(11, str9);
                                }
                                String str10 = c381410Eqe2.LJIILJJIL;
                                if (str10 == null) {
                                    supportSQLiteStatement.bindNull(12);
                                } else {
                                    supportSQLiteStatement.bindString(12, str10);
                                }
                                String str11 = c381410Eqe2.LJIILL;
                                if (str11 == null) {
                                    supportSQLiteStatement.bindNull(13);
                                } else {
                                    supportSQLiteStatement.bindString(13, str11);
                                }
                                supportSQLiteStatement.bindLong(14, c381410Eqe2.LJIILLIIL);
                                supportSQLiteStatement.bindLong(15, c381410Eqe2.LJIIZILJ);
                                supportSQLiteStatement.bindLong(16, c381410Eqe2.LJIJ);
                                supportSQLiteStatement.bindLong(17, c381410Eqe2.LIZ);
                                supportSQLiteStatement.bindLong(18, c381410Eqe2.LIZIZ);
                                supportSQLiteStatement.bindLong(19, c381410Eqe2.LIZJ ? 1L : 0L);
                                String str12 = c381410Eqe2.LIZLLL;
                                if (str12 == null) {
                                    supportSQLiteStatement.bindNull(20);
                                } else {
                                    supportSQLiteStatement.bindString(20, str12);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C381410Eqe> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C381410Eqe> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C381410Eqe LJIILIIL(Cursor cursor) {
                        int i;
                        boolean z;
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
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "sec_uid");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "short_id");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "unique_id");
                        int iLJIILJJIL5 = LJIILJJIL(cursor, "nickname");
                        int iLJIILJJIL6 = LJIILJJIL(cursor, "avatar_thumb");
                        int iLJIILJJIL7 = LJIILJJIL(cursor, "remark_name");
                        int iLJIILJJIL8 = LJIILJJIL(cursor, "follow_status");
                        int iLJIILJJIL9 = LJIILJJIL(cursor, "follower_status");
                        int iLJIILJJIL10 = LJIILJJIL(cursor, "signature");
                        int iLJIILJJIL11 = LJIILJJIL(cursor, "custom_verify");
                        int iLJIILJJIL12 = LJIILJJIL(cursor, "enterprise_verify_reason");
                        int iLJIILJJIL13 = LJIILJJIL(cursor, "account_cert_info");
                        int iLJIILJJIL14 = LJIILJJIL(cursor, "verification_type");
                        int iLJIILJJIL15 = LJIILJJIL(cursor, "secret");
                        int iLJIILJJIL16 = LJIILJJIL(cursor, "gender");
                        int iLJIILJJIL17 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL18 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL19 = LJIILJJIL(cursor, "deleted");
                        C381410Eqe c381410Eqe = new C381410Eqe();
                        String string11 = null;
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string10 = null;
                            } else {
                                string10 = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string10, "<set-?>");
                            c381410Eqe.LIZLLL = string10;
                            i = -1;
                        } else {
                            i = -1;
                        }
                        if (iLJIILJJIL2 != i) {
                            if (cursor.isNull(iLJIILJJIL2)) {
                                string9 = null;
                            } else {
                                string9 = cursor.getString(iLJIILJJIL2);
                            }
                            c381410Eqe.LJ = string9;
                        }
                        if (iLJIILJJIL3 != i) {
                            if (cursor.isNull(iLJIILJJIL3)) {
                                string8 = null;
                            } else {
                                string8 = cursor.getString(iLJIILJJIL3);
                            }
                            c381410Eqe.LJFF = string8;
                        }
                        if (iLJIILJJIL4 != i) {
                            if (cursor.isNull(iLJIILJJIL4)) {
                                string7 = null;
                            } else {
                                string7 = cursor.getString(iLJIILJJIL4);
                            }
                            c381410Eqe.LJI = string7;
                        }
                        if (iLJIILJJIL5 != i) {
                            if (cursor.isNull(iLJIILJJIL5)) {
                                string6 = null;
                            } else {
                                string6 = cursor.getString(iLJIILJJIL5);
                            }
                            c381410Eqe.LJII = string6;
                        }
                        if (iLJIILJJIL6 != i) {
                            if (cursor.isNull(iLJIILJJIL6)) {
                                string5 = null;
                            } else {
                                string5 = cursor.getString(iLJIILJJIL6);
                            }
                            c381410Eqe.LJIIIIZZ = string5;
                        }
                        if (iLJIILJJIL7 != i) {
                            if (cursor.isNull(iLJIILJJIL7)) {
                                string4 = null;
                            } else {
                                string4 = cursor.getString(iLJIILJJIL7);
                            }
                            c381410Eqe.LJIIIZ = string4;
                        }
                        if (iLJIILJJIL8 != i) {
                            c381410Eqe.LJIIJ = cursor.getInt(iLJIILJJIL8);
                        }
                        if (iLJIILJJIL9 != i) {
                            c381410Eqe.LJIIJJI = cursor.getInt(iLJIILJJIL9);
                        }
                        if (iLJIILJJIL10 != i) {
                            if (cursor.isNull(iLJIILJJIL10)) {
                                string3 = null;
                            } else {
                                string3 = cursor.getString(iLJIILJJIL10);
                            }
                            c381410Eqe.LJIIL = string3;
                        }
                        if (iLJIILJJIL11 != i) {
                            if (cursor.isNull(iLJIILJJIL11)) {
                                string2 = null;
                            } else {
                                string2 = cursor.getString(iLJIILJJIL11);
                            }
                            c381410Eqe.LJIILIIL = string2;
                        }
                        if (iLJIILJJIL12 != i) {
                            if (cursor.isNull(iLJIILJJIL12)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL12);
                            }
                            c381410Eqe.LJIILJJIL = string;
                        }
                        if (iLJIILJJIL13 != i) {
                            if (!cursor.isNull(iLJIILJJIL13)) {
                                string11 = cursor.getString(iLJIILJJIL13);
                            }
                            c381410Eqe.LJIILL = string11;
                        }
                        if (iLJIILJJIL14 != i) {
                            c381410Eqe.LJIILLIIL = cursor.getInt(iLJIILJJIL14);
                        }
                        if (iLJIILJJIL15 != i) {
                            c381410Eqe.LJIIZILJ = cursor.getInt(iLJIILJJIL15);
                        }
                        if (iLJIILJJIL16 != i) {
                            c381410Eqe.LJIJ = cursor.getInt(iLJIILJJIL16);
                        }
                        if (iLJIILJJIL17 != i) {
                            c381410Eqe.LIZ = cursor.getLong(iLJIILJJIL17);
                        }
                        if (iLJIILJJIL18 != i) {
                            c381410Eqe.LIZIZ = cursor.getLong(iLJIILJJIL18);
                        }
                        if (iLJIILJJIL19 != i) {
                            if (cursor.getInt(iLJIILJJIL19) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c381410Eqe.LIZJ = z;
                        }
                        return c381410Eqe;
                    }
                };
            }
            c1788830wXe = this.LJFF;
        }
        return c1788830wXe;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWM] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380690EpU LJ() {
        C1788030wWM c1788030wWM;
        if (this.LJIIIZ != null) {
            return this.LJIIIZ;
        }
        synchronized (this) {
            if (this.LJIIIZ == null) {
                this.LJIIIZ = new AbstractC380690EpU(this) { // from class: X.0wWM
                    public final RoomDatabase LIZ;
                    public final C1788040wWN LIZIZ;
                    public final C1788050wWO LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(940081139);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWN] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWO] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C380420Ep3>(this) { // from class: X.0wWN
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `block` (`uid`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380420Ep3 c380420Ep3) {
                                C380420Ep3 c380420Ep32 = c380420Ep3;
                                String str = c380420Ep32.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380420Ep32.LIZ);
                                supportSQLiteStatement.bindLong(3, c380420Ep32.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380420Ep32.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C380420Ep3>(this) { // from class: X.0wWP
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `block` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380420Ep3 c380420Ep3) {
                                String str = c380420Ep3.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C380420Ep3>(this) { // from class: X.0wWO
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `block` SET `uid` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380420Ep3 c380420Ep3) {
                                C380420Ep3 c380420Ep32 = c380420Ep3;
                                String str = c380420Ep32.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380420Ep32.LIZ);
                                supportSQLiteStatement.bindLong(3, c380420Ep32.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380420Ep32.LIZJ ? 1L : 0L);
                                String str2 = c380420Ep32.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C380420Ep3> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C380420Ep3> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C380420Ep3 LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "deleted");
                        C380420Ep3 c380420Ep3 = new C380420Ep3();
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c380420Ep3.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            c380420Ep3.LIZ = cursor.getLong(iLJIILJJIL2);
                        }
                        if (iLJIILJJIL3 != -1) {
                            c380420Ep3.LIZIZ = cursor.getLong(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            if (cursor.getInt(iLJIILJJIL4) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c380420Ep3.LIZJ = z;
                        }
                        return c380420Ep3;
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1788030wWM = this.LJIIIZ;
        }
        return c1788030wWM;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWc] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380780Epd LJFF() {
        C1788190wWc c1788190wWc;
        if (this.LJIIIIZZ != null) {
            return this.LJIIIIZZ;
        }
        synchronized (this) {
            if (this.LJIIIIZZ == null) {
                this.LJIIIIZZ = new AbstractC380780Epd(this) { // from class: X.0wWc
                    public final RoomDatabase LIZ;
                    public final C1788200wWd LIZIZ;
                    public final C1788210wWe LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(687343224);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWd] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWe] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C381420Eqf>(this) { // from class: X.0wWd
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `close_friend` (`uid`,`close_friend_type`,`close_time`,`rev_close_time`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381420Eqf c381420Eqf) {
                                C381420Eqf c381420Eqf2 = c381420Eqf;
                                String str = c381420Eqf2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c381420Eqf2.LJ);
                                supportSQLiteStatement.bindLong(3, c381420Eqf2.LJFF);
                                supportSQLiteStatement.bindLong(4, c381420Eqf2.LJI);
                                supportSQLiteStatement.bindLong(5, c381420Eqf2.LIZ);
                                supportSQLiteStatement.bindLong(6, c381420Eqf2.LIZIZ);
                                supportSQLiteStatement.bindLong(7, c381420Eqf2.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C381420Eqf>(this) { // from class: X.0wWf
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `close_friend` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381420Eqf c381420Eqf) {
                                String str = c381420Eqf.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C381420Eqf>(this) { // from class: X.0wWe
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `close_friend` SET `uid` = ?,`close_friend_type` = ?,`close_time` = ?,`rev_close_time` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381420Eqf c381420Eqf) {
                                C381420Eqf c381420Eqf2 = c381420Eqf;
                                String str = c381420Eqf2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c381420Eqf2.LJ);
                                supportSQLiteStatement.bindLong(3, c381420Eqf2.LJFF);
                                supportSQLiteStatement.bindLong(4, c381420Eqf2.LJI);
                                supportSQLiteStatement.bindLong(5, c381420Eqf2.LIZ);
                                supportSQLiteStatement.bindLong(6, c381420Eqf2.LIZIZ);
                                supportSQLiteStatement.bindLong(7, c381420Eqf2.LIZJ ? 1L : 0L);
                                String str2 = c381420Eqf2.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(8);
                                } else {
                                    supportSQLiteStatement.bindString(8, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C381420Eqf> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C381420Eqf> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C381420Eqf LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "close_friend_type");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "close_time");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "rev_close_time");
                        int iLJIILJJIL5 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL6 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL7 = LJIILJJIL(cursor, "deleted");
                        C381420Eqf c381420Eqf = new C381420Eqf();
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c381420Eqf.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            c381420Eqf.LJ = cursor.getInt(iLJIILJJIL2);
                        }
                        if (iLJIILJJIL3 != -1) {
                            c381420Eqf.LJFF = cursor.getLong(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            c381420Eqf.LJI = cursor.getLong(iLJIILJJIL4);
                        }
                        if (iLJIILJJIL5 != -1) {
                            c381420Eqf.LIZ = cursor.getLong(iLJIILJJIL5);
                        }
                        if (iLJIILJJIL6 != -1) {
                            c381420Eqf.LIZIZ = cursor.getLong(iLJIILJJIL6);
                        }
                        if (iLJIILJJIL7 != -1) {
                            if (cursor.getInt(iLJIILJJIL7) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c381420Eqf.LIZJ = z;
                        }
                        return c381420Eqf;
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1788190wWc = this.LJIIIIZZ;
        }
        return c1788190wWc;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWs] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380760Epb LJI() {
        C1788350wWs c1788350wWs;
        if (this.LJII != null) {
            return this.LJII;
        }
        synchronized (this) {
            if (this.LJII == null) {
                this.LJII = new AbstractC380760Epb(this) { // from class: X.0wWs
                    public final RoomDatabase LIZ;
                    public final C1788360wWt LIZIZ;
                    public final C1788370wWu LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(-1561006247);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWt] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWu] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C381460Eqj>(this) { // from class: X.0wWt
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `color_ring` (`uid`,`items`,`notes`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381460Eqj c381460Eqj) {
                                C381460Eqj c381460Eqj2 = c381460Eqj;
                                String str = c381460Eqj2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c381460Eqj2.LJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c381460Eqj2.LJFF;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                supportSQLiteStatement.bindLong(4, c381460Eqj2.LIZ);
                                supportSQLiteStatement.bindLong(5, c381460Eqj2.LIZIZ);
                                supportSQLiteStatement.bindLong(6, c381460Eqj2.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C381460Eqj>(this) { // from class: X.0wWv
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `color_ring` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381460Eqj c381460Eqj) {
                                String str = c381460Eqj.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C381460Eqj>(this) { // from class: X.0wWu
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `color_ring` SET `uid` = ?,`items` = ?,`notes` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381460Eqj c381460Eqj) {
                                C381460Eqj c381460Eqj2 = c381460Eqj;
                                String str = c381460Eqj2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c381460Eqj2.LJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c381460Eqj2.LJFF;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                supportSQLiteStatement.bindLong(4, c381460Eqj2.LIZ);
                                supportSQLiteStatement.bindLong(5, c381460Eqj2.LIZIZ);
                                supportSQLiteStatement.bindLong(6, c381460Eqj2.LIZJ ? 1L : 0L);
                                String str4 = c381460Eqj2.LIZLLL;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str4);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C381460Eqj> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C381460Eqj> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C381460Eqj LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        String string2;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "items");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "notes");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL5 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL6 = LJIILJJIL(cursor, "deleted");
                        C381460Eqj c381460Eqj = new C381460Eqj();
                        String string3 = null;
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string2 = null;
                            } else {
                                string2 = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string2, "<set-?>");
                            c381460Eqj.LIZLLL = string2;
                        }
                        if (iLJIILJJIL2 != -1) {
                            if (cursor.isNull(iLJIILJJIL2)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL2);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c381460Eqj.LJ = string;
                        }
                        if (iLJIILJJIL3 != -1) {
                            if (!cursor.isNull(iLJIILJJIL3)) {
                                string3 = cursor.getString(iLJIILJJIL3);
                            }
                            c381460Eqj.LJFF = string3;
                        }
                        if (iLJIILJJIL4 != -1) {
                            c381460Eqj.LIZ = cursor.getLong(iLJIILJJIL4);
                        }
                        if (iLJIILJJIL5 != -1) {
                            c381460Eqj.LIZIZ = cursor.getLong(iLJIILJJIL5);
                        }
                        if (iLJIILJJIL6 != -1) {
                            if (cursor.getInt(iLJIILJJIL6) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c381460Eqj.LIZJ = z;
                        }
                        return c381460Eqj;
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1788350wWs = this.LJII;
        }
        return c1788350wWs;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWk] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380740EpZ LJII() {
        C1788270wWk c1788270wWk;
        if (this.LJ != null) {
            return this.LJ;
        }
        synchronized (this) {
            if (this.LJ == null) {
                this.LJ = new AbstractC380740EpZ(this) { // from class: X.0wWk
                    public final RoomDatabase LIZ;
                    public final C1788280wWl LIZIZ;
                    public final C1788290wWm LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(-770294205);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWl] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWm] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C380400Ep1>(this) { // from class: X.0wWl
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `familiar_confidence` (`uid`,`relation_type`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380400Ep1 c380400Ep1) {
                                C380400Ep1 c380400Ep12 = c380400Ep1;
                                String str = c380400Ep12.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                if (c380400Ep12.LJ == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindLong(2, r0.intValue());
                                }
                                supportSQLiteStatement.bindLong(3, c380400Ep12.LIZ);
                                supportSQLiteStatement.bindLong(4, c380400Ep12.LIZIZ);
                                supportSQLiteStatement.bindLong(5, c380400Ep12.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C380400Ep1>(this) { // from class: X.0wWn
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `familiar_confidence` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380400Ep1 c380400Ep1) {
                                String str = c380400Ep1.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C380400Ep1>(this) { // from class: X.0wWm
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `familiar_confidence` SET `uid` = ?,`relation_type` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380400Ep1 c380400Ep1) {
                                C380400Ep1 c380400Ep12 = c380400Ep1;
                                String str = c380400Ep12.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                if (c380400Ep12.LJ == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindLong(2, r0.intValue());
                                }
                                supportSQLiteStatement.bindLong(3, c380400Ep12.LIZ);
                                supportSQLiteStatement.bindLong(4, c380400Ep12.LIZIZ);
                                supportSQLiteStatement.bindLong(5, c380400Ep12.LIZJ ? 1L : 0L);
                                String str2 = c380400Ep12.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C380400Ep1> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C380400Ep1> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C380400Ep1 LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "relation_type");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL5 = LJIILJJIL(cursor, "deleted");
                        C380400Ep1 c380400Ep1 = new C380400Ep1();
                        Integer numValueOf = null;
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c380400Ep1.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            if (!cursor.isNull(iLJIILJJIL2)) {
                                numValueOf = Integer.valueOf(cursor.getInt(iLJIILJJIL2));
                            }
                            c380400Ep1.LJ = numValueOf;
                        }
                        if (iLJIILJJIL3 != -1) {
                            c380400Ep1.LIZ = cursor.getLong(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            c380400Ep1.LIZIZ = cursor.getLong(iLJIILJJIL4);
                        }
                        if (iLJIILJJIL5 != -1) {
                            if (cursor.getInt(iLJIILJJIL5) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c380400Ep1.LIZJ = z;
                        }
                        return c380400Ep1;
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1788270wWk = this.LJ;
        }
        return c1788270wWk;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWw] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380770Epc LJIIIIZZ() {
        C1788390wWw c1788390wWw;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new AbstractC380770Epc(this) { // from class: X.0wWw
                    public final RoomDatabase LIZ;
                    public final C1788400wWx LIZIZ;
                    public final C1788410wWy LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(638725551);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWx] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWy] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C381450Eqi>(this) { // from class: X.0wWx
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `familiar` (`uid`,`reason`,`template`,`recommend_reason_data`,`reason_code`,`score`,`extra`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381450Eqi c381450Eqi) {
                                C381450Eqi c381450Eqi2 = c381450Eqi;
                                String str = c381450Eqi2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c381450Eqi2.LJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c381450Eqi2.LJFF;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                String str4 = c381450Eqi2.LJI;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str4);
                                }
                                String str5 = c381450Eqi2.LJII;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str5);
                                }
                                supportSQLiteStatement.bindDouble(6, c381450Eqi2.LJIIIIZZ);
                                String str6 = c381450Eqi2.LJIIIZ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str6);
                                }
                                supportSQLiteStatement.bindLong(8, c381450Eqi2.LIZ);
                                supportSQLiteStatement.bindLong(9, c381450Eqi2.LIZIZ);
                                supportSQLiteStatement.bindLong(10, c381450Eqi2.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C381450Eqi>(this) { // from class: X.0wWz
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `familiar` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381450Eqi c381450Eqi) {
                                String str = c381450Eqi.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C381450Eqi>(this) { // from class: X.0wWy
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `familiar` SET `uid` = ?,`reason` = ?,`template` = ?,`recommend_reason_data` = ?,`reason_code` = ?,`score` = ?,`extra` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C381450Eqi c381450Eqi) {
                                C381450Eqi c381450Eqi2 = c381450Eqi;
                                String str = c381450Eqi2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c381450Eqi2.LJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c381450Eqi2.LJFF;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                String str4 = c381450Eqi2.LJI;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str4);
                                }
                                String str5 = c381450Eqi2.LJII;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str5);
                                }
                                supportSQLiteStatement.bindDouble(6, c381450Eqi2.LJIIIIZZ);
                                String str6 = c381450Eqi2.LJIIIZ;
                                if (str6 == null) {
                                    supportSQLiteStatement.bindNull(7);
                                } else {
                                    supportSQLiteStatement.bindString(7, str6);
                                }
                                supportSQLiteStatement.bindLong(8, c381450Eqi2.LIZ);
                                supportSQLiteStatement.bindLong(9, c381450Eqi2.LIZIZ);
                                supportSQLiteStatement.bindLong(10, c381450Eqi2.LIZJ ? 1L : 0L);
                                String str7 = c381450Eqi2.LIZLLL;
                                if (str7 == null) {
                                    supportSQLiteStatement.bindNull(11);
                                } else {
                                    supportSQLiteStatement.bindString(11, str7);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C381450Eqi> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C381450Eqi> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C381450Eqi LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        String string2;
                        String string3;
                        String string4;
                        String string5;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, MiPushCommandMessage.KEY_REASON);
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "template");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "recommend_reason_data");
                        int iLJIILJJIL5 = LJIILJJIL(cursor, "reason_code");
                        int iLJIILJJIL6 = LJIILJJIL(cursor, "score");
                        int iLJIILJJIL7 = LJIILJJIL(cursor, MiPushMessage.KEY_EXTRA);
                        int iLJIILJJIL8 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL9 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL10 = LJIILJJIL(cursor, "deleted");
                        C381450Eqi c381450Eqi = new C381450Eqi();
                        String string6 = null;
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string5 = null;
                            } else {
                                string5 = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string5, "<set-?>");
                            c381450Eqi.LIZLLL = string5;
                        }
                        if (iLJIILJJIL2 != -1) {
                            if (cursor.isNull(iLJIILJJIL2)) {
                                string4 = null;
                            } else {
                                string4 = cursor.getString(iLJIILJJIL2);
                            }
                            c381450Eqi.LJ = string4;
                        }
                        if (iLJIILJJIL3 != -1) {
                            if (cursor.isNull(iLJIILJJIL3)) {
                                string3 = null;
                            } else {
                                string3 = cursor.getString(iLJIILJJIL3);
                            }
                            c381450Eqi.LJFF = string3;
                        }
                        if (iLJIILJJIL4 != -1) {
                            if (cursor.isNull(iLJIILJJIL4)) {
                                string2 = null;
                            } else {
                                string2 = cursor.getString(iLJIILJJIL4);
                            }
                            c381450Eqi.LJI = string2;
                        }
                        if (iLJIILJJIL5 != -1) {
                            if (cursor.isNull(iLJIILJJIL5)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL5);
                            }
                            c381450Eqi.LJII = string;
                        }
                        if (iLJIILJJIL6 != -1) {
                            c381450Eqi.LJIIIIZZ = cursor.getFloat(iLJIILJJIL6);
                        }
                        if (iLJIILJJIL7 != -1) {
                            if (!cursor.isNull(iLJIILJJIL7)) {
                                string6 = cursor.getString(iLJIILJJIL7);
                            }
                            c381450Eqi.LJIIIZ = string6;
                        }
                        if (iLJIILJJIL8 != -1) {
                            c381450Eqi.LIZ = cursor.getLong(iLJIILJJIL8);
                        }
                        if (iLJIILJJIL9 != -1) {
                            c381450Eqi.LIZIZ = cursor.getLong(iLJIILJJIL9);
                        }
                        if (iLJIILJJIL10 != -1) {
                            if (cursor.getInt(iLJIILJJIL10) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c381450Eqi.LIZJ = z;
                        }
                        return c381450Eqi;
                    }
                };
            }
            c1788390wWw = this.LIZ;
        }
        return c1788390wWw;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWg] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380750Epa LJIIIZ() {
        C1788230wWg c1788230wWg;
        if (this.LIZJ != null) {
            return this.LIZJ;
        }
        synchronized (this) {
            if (this.LIZJ == null) {
                this.LIZJ = new AbstractC380750Epa(this) { // from class: X.0wWg
                    public final RoomDatabase LIZ;
                    public final C1788240wWh LIZIZ;
                    public final C1788250wWi LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(-1554409844);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWh] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWi] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C380520EpD>(this) { // from class: X.0wWh
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `follow` (`uid`,`follow_status`,`follow_type`,`forward_time`,`reverse_time`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380520EpD c380520EpD) {
                                C380520EpD c380520EpD2 = c380520EpD;
                                String str = c380520EpD2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380520EpD2.LJ);
                                supportSQLiteStatement.bindLong(3, c380520EpD2.LJFF);
                                supportSQLiteStatement.bindLong(4, c380520EpD2.LJI);
                                supportSQLiteStatement.bindLong(5, c380520EpD2.LJII);
                                supportSQLiteStatement.bindLong(6, c380520EpD2.LIZ);
                                supportSQLiteStatement.bindLong(7, c380520EpD2.LIZIZ);
                                supportSQLiteStatement.bindLong(8, c380520EpD2.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C380520EpD>(this) { // from class: X.0wWj
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `follow` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380520EpD c380520EpD) {
                                String str = c380520EpD.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C380520EpD>(this) { // from class: X.0wWi
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `follow` SET `uid` = ?,`follow_status` = ?,`follow_type` = ?,`forward_time` = ?,`reverse_time` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380520EpD c380520EpD) {
                                C380520EpD c380520EpD2 = c380520EpD;
                                String str = c380520EpD2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380520EpD2.LJ);
                                supportSQLiteStatement.bindLong(3, c380520EpD2.LJFF);
                                supportSQLiteStatement.bindLong(4, c380520EpD2.LJI);
                                supportSQLiteStatement.bindLong(5, c380520EpD2.LJII);
                                supportSQLiteStatement.bindLong(6, c380520EpD2.LIZ);
                                supportSQLiteStatement.bindLong(7, c380520EpD2.LIZIZ);
                                supportSQLiteStatement.bindLong(8, c380520EpD2.LIZJ ? 1L : 0L);
                                String str2 = c380520EpD2.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C380520EpD> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C380520EpD> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C380520EpD LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "follow_status");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "follow_type");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "forward_time");
                        int iLJIILJJIL5 = LJIILJJIL(cursor, "reverse_time");
                        int iLJIILJJIL6 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL7 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL8 = LJIILJJIL(cursor, "deleted");
                        C380520EpD c380520EpD = new C380520EpD();
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c380520EpD.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            c380520EpD.LJ = cursor.getInt(iLJIILJJIL2);
                        }
                        if (iLJIILJJIL3 != -1) {
                            c380520EpD.LJFF = cursor.getInt(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            c380520EpD.LJI = cursor.getLong(iLJIILJJIL4);
                        }
                        if (iLJIILJJIL5 != -1) {
                            c380520EpD.LJII = cursor.getLong(iLJIILJJIL5);
                        }
                        if (iLJIILJJIL6 != -1) {
                            c380520EpD.LIZ = cursor.getLong(iLJIILJJIL6);
                        }
                        if (iLJIILJJIL7 != -1) {
                            c380520EpD.LIZIZ = cursor.getLong(iLJIILJJIL7);
                        }
                        if (iLJIILJJIL8 != -1) {
                            if (cursor.getInt(iLJIILJJIL8) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c380520EpD.LIZJ = z;
                        }
                        return c380520EpD;
                    }
                };
            }
            c1788230wWg = this.LIZJ;
        }
        return c1788230wWg;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWY] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380720EpX LJIIJ() {
        C1788150wWY c1788150wWY;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new AbstractC380720EpX(this) { // from class: X.0wWY
                    public final RoomDatabase LIZ;
                    public final C1788160wWZ LIZIZ;
                    public final C1788170wWa LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(-1092016084);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWZ] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWa] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C380470Ep8>(this) { // from class: X.0wWZ
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `friend` (`uid`,`create_time_idx`,`affinity_idx`,`is_cf`,`close_time`,`rev_close_time`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380470Ep8 c380470Ep8) {
                                C380470Ep8 c380470Ep82 = c380470Ep8;
                                String str = c380470Ep82.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380470Ep82.LJ);
                                supportSQLiteStatement.bindLong(3, c380470Ep82.LJFF);
                                supportSQLiteStatement.bindLong(4, c380470Ep82.LJI);
                                supportSQLiteStatement.bindLong(5, c380470Ep82.LJII);
                                supportSQLiteStatement.bindLong(6, c380470Ep82.LJIIIIZZ);
                                supportSQLiteStatement.bindLong(7, c380470Ep82.LIZ);
                                supportSQLiteStatement.bindLong(8, c380470Ep82.LIZIZ);
                                supportSQLiteStatement.bindLong(9, c380470Ep82.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C380470Ep8>(this) { // from class: X.0wWb
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `friend` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380470Ep8 c380470Ep8) {
                                String str = c380470Ep8.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C380470Ep8>(this) { // from class: X.0wWa
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `friend` SET `uid` = ?,`create_time_idx` = ?,`affinity_idx` = ?,`is_cf` = ?,`close_time` = ?,`rev_close_time` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380470Ep8 c380470Ep8) {
                                C380470Ep8 c380470Ep82 = c380470Ep8;
                                String str = c380470Ep82.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380470Ep82.LJ);
                                supportSQLiteStatement.bindLong(3, c380470Ep82.LJFF);
                                supportSQLiteStatement.bindLong(4, c380470Ep82.LJI);
                                supportSQLiteStatement.bindLong(5, c380470Ep82.LJII);
                                supportSQLiteStatement.bindLong(6, c380470Ep82.LJIIIIZZ);
                                supportSQLiteStatement.bindLong(7, c380470Ep82.LIZ);
                                supportSQLiteStatement.bindLong(8, c380470Ep82.LIZIZ);
                                supportSQLiteStatement.bindLong(9, c380470Ep82.LIZJ ? 1L : 0L);
                                String str2 = c380470Ep82.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C380470Ep8> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C380470Ep8> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C380470Ep8 LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "create_time_idx");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "affinity_idx");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "is_cf");
                        int iLJIILJJIL5 = LJIILJJIL(cursor, "close_time");
                        int iLJIILJJIL6 = LJIILJJIL(cursor, "rev_close_time");
                        int iLJIILJJIL7 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL8 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL9 = LJIILJJIL(cursor, "deleted");
                        C380470Ep8 c380470Ep8 = new C380470Ep8();
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c380470Ep8.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            c380470Ep8.LJ = cursor.getInt(iLJIILJJIL2);
                        }
                        if (iLJIILJJIL3 != -1) {
                            c380470Ep8.LJFF = cursor.getInt(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            c380470Ep8.LJI = cursor.getInt(iLJIILJJIL4);
                        }
                        if (iLJIILJJIL5 != -1) {
                            c380470Ep8.LJII = cursor.getLong(iLJIILJJIL5);
                        }
                        if (iLJIILJJIL6 != -1) {
                            c380470Ep8.LJIIIIZZ = cursor.getLong(iLJIILJJIL6);
                        }
                        if (iLJIILJJIL7 != -1) {
                            c380470Ep8.LIZ = cursor.getLong(iLJIILJJIL7);
                        }
                        if (iLJIILJJIL8 != -1) {
                            c380470Ep8.LIZIZ = cursor.getLong(iLJIILJJIL8);
                        }
                        if (iLJIILJJIL9 != -1) {
                            if (cursor.getInt(iLJIILJJIL9) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c380470Ep8.LIZJ = z;
                        }
                        return c380470Ep8;
                    }
                };
            }
            c1788150wWY = this.LIZIZ;
        }
        return c1788150wWY;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWo] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380790Epe LJIIJJI() {
        C1788310wWo c1788310wWo;
        if (this.LIZLLL != null) {
            return this.LIZLLL;
        }
        synchronized (this) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new AbstractC380790Epe(this) { // from class: X.0wWo
                    public final RoomDatabase LIZ;
                    public final C1788320wWp LIZIZ;
                    public final C1788330wWq LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(27899956);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWp] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWq] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C380410Ep2>(this) { // from class: X.0wWp
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `mate` (`uid`,`status`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380410Ep2 c380410Ep2) {
                                C380410Ep2 c380410Ep22 = c380410Ep2;
                                String str = c380410Ep22.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380410Ep22.LJ);
                                supportSQLiteStatement.bindLong(3, c380410Ep22.LIZ);
                                supportSQLiteStatement.bindLong(4, c380410Ep22.LIZIZ);
                                supportSQLiteStatement.bindLong(5, c380410Ep22.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C380410Ep2>(this) { // from class: X.0wWr
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `mate` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380410Ep2 c380410Ep2) {
                                String str = c380410Ep2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C380410Ep2>(this) { // from class: X.0wWq
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `mate` SET `uid` = ?,`status` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380410Ep2 c380410Ep2) {
                                C380410Ep2 c380410Ep22 = c380410Ep2;
                                String str = c380410Ep22.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380410Ep22.LJ);
                                supportSQLiteStatement.bindLong(3, c380410Ep22.LIZ);
                                supportSQLiteStatement.bindLong(4, c380410Ep22.LIZIZ);
                                supportSQLiteStatement.bindLong(5, c380410Ep22.LIZJ ? 1L : 0L);
                                String str2 = c380410Ep22.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C380410Ep2> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C380410Ep2> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C380410Ep2 LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "status");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL5 = LJIILJJIL(cursor, "deleted");
                        C380410Ep2 c380410Ep2 = new C380410Ep2();
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c380410Ep2.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            c380410Ep2.LJ = cursor.getInt(iLJIILJJIL2);
                        }
                        if (iLJIILJJIL3 != -1) {
                            c380410Ep2.LIZ = cursor.getLong(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            c380410Ep2.LIZIZ = cursor.getLong(iLJIILJJIL4);
                        }
                        if (iLJIILJJIL5 != -1) {
                            if (cursor.getInt(iLJIILJJIL5) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c380410Ep2.LIZJ = z;
                        }
                        return c380410Ep2;
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1788310wWo = this.LIZLLL;
        }
        return c1788310wWo;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWU] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380710EpW LJIIL() {
        C1788110wWU c1788110wWU;
        if (this.LJIIL != null) {
            return this.LJIIL;
        }
        synchronized (this) {
            if (this.LJIIL == null) {
                this.LJIIL = new AbstractC380710EpW(this) { // from class: X.0wWU
                    public final RoomDatabase LIZ;
                    public final C1788120wWV LIZIZ;
                    public final C1788130wWW LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(-223176604);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWV] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWW] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C380430Ep4>(this) { // from class: X.0wWV
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `not_other_show` (`uid`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380430Ep4 c380430Ep4) {
                                C380430Ep4 c380430Ep42 = c380430Ep4;
                                String str = c380430Ep42.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380430Ep42.LIZ);
                                supportSQLiteStatement.bindLong(3, c380430Ep42.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380430Ep42.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C380430Ep4>(this) { // from class: X.0wWX
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `not_other_show` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380430Ep4 c380430Ep4) {
                                String str = c380430Ep4.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C380430Ep4>(this) { // from class: X.0wWW
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `not_other_show` SET `uid` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380430Ep4 c380430Ep4) {
                                C380430Ep4 c380430Ep42 = c380430Ep4;
                                String str = c380430Ep42.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380430Ep42.LIZ);
                                supportSQLiteStatement.bindLong(3, c380430Ep42.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380430Ep42.LIZJ ? 1L : 0L);
                                String str2 = c380430Ep42.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C380430Ep4> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C380430Ep4> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C380430Ep4 LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "deleted");
                        C380430Ep4 c380430Ep4 = new C380430Ep4();
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c380430Ep4.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            c380430Ep4.LIZ = cursor.getLong(iLJIILJJIL2);
                        }
                        if (iLJIILJJIL3 != -1) {
                            c380430Ep4.LIZIZ = cursor.getLong(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            if (cursor.getInt(iLJIILJJIL4) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c380430Ep4.LIZJ = z;
                        }
                        return c380430Ep4;
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1788110wWU = this.LJIIL;
        }
        return c1788110wWU;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWE] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380730EpY LJIILIIL() {
        C1787950wWE c1787950wWE;
        if (this.LJIIJJI != null) {
            return this.LJIIJJI;
        }
        synchronized (this) {
            if (this.LJIIJJI == null) {
                this.LJIIJJI = new AbstractC380730EpY(this) { // from class: X.0wWE
                    public final RoomDatabase LIZ;
                    public final C1787960wWF LIZIZ;
                    public final C1787970wWG LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(214785462);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWF] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWG] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C380440Ep5>(this) { // from class: X.0wWF
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `not_show` (`uid`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380440Ep5 c380440Ep5) {
                                C380440Ep5 c380440Ep52 = c380440Ep5;
                                String str = c380440Ep52.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380440Ep52.LIZ);
                                supportSQLiteStatement.bindLong(3, c380440Ep52.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380440Ep52.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C380440Ep5>(this) { // from class: X.0wWH
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `not_show` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380440Ep5 c380440Ep5) {
                                String str = c380440Ep5.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C380440Ep5>(this) { // from class: X.0wWG
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `not_show` SET `uid` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380440Ep5 c380440Ep5) {
                                C380440Ep5 c380440Ep52 = c380440Ep5;
                                String str = c380440Ep52.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380440Ep52.LIZ);
                                supportSQLiteStatement.bindLong(3, c380440Ep52.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380440Ep52.LIZJ ? 1L : 0L);
                                String str2 = c380440Ep52.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C380440Ep5> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C380440Ep5> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C380440Ep5 LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "deleted");
                        C380440Ep5 c380440Ep5 = new C380440Ep5();
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c380440Ep5.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            c380440Ep5.LIZ = cursor.getLong(iLJIILJJIL2);
                        }
                        if (iLJIILJJIL3 != -1) {
                            c380440Ep5.LIZIZ = cursor.getLong(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            if (cursor.getInt(iLJIILJJIL4) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c380440Ep5.LIZJ = z;
                        }
                        return c380440Ep5;
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1787950wWE = this.LJIIJJI;
        }
        return c1787950wWE;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWI] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380680EpT LJIILJJIL() {
        C1787990wWI c1787990wWI;
        if (this.LJIIJ != null) {
            return this.LJIIJ;
        }
        synchronized (this) {
            if (this.LJIIJ == null) {
                this.LJIIJ = new AbstractC380680EpT(this) { // from class: X.0wWI
                    public final RoomDatabase LIZ;
                    public final C1788000wWJ LIZIZ;
                    public final C1788010wWK LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(-666973259);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWJ] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWK] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C380380Eoz>(this) { // from class: X.0wWJ
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `reverse_block` (`uid`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380380Eoz c380380Eoz) {
                                C380380Eoz c380380Eoz2 = c380380Eoz;
                                String str = c380380Eoz2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380380Eoz2.LIZ);
                                supportSQLiteStatement.bindLong(3, c380380Eoz2.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380380Eoz2.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C380380Eoz>(this) { // from class: X.0wWL
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `reverse_block` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380380Eoz c380380Eoz) {
                                String str = c380380Eoz.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C380380Eoz>(this) { // from class: X.0wWK
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `reverse_block` SET `uid` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380380Eoz c380380Eoz) {
                                C380380Eoz c380380Eoz2 = c380380Eoz;
                                String str = c380380Eoz2.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380380Eoz2.LIZ);
                                supportSQLiteStatement.bindLong(3, c380380Eoz2.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380380Eoz2.LIZJ ? 1L : 0L);
                                String str2 = c380380Eoz2.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C380380Eoz> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C380380Eoz> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C380380Eoz LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "deleted");
                        C380380Eoz c380380Eoz = new C380380Eoz();
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c380380Eoz.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            c380380Eoz.LIZ = cursor.getLong(iLJIILJJIL2);
                        }
                        if (iLJIILJJIL3 != -1) {
                            c380380Eoz.LIZIZ = cursor.getLong(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            if (cursor.getInt(iLJIILJJIL4) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c380380Eoz.LIZJ = z;
                        }
                        return c380380Eoz;
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1787990wWI = this.LJIIJ;
        }
        return c1787990wWI;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0wWQ] */
    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.UserCenterDatabase
    public final AbstractC380700EpV LJIILL() {
        C1788070wWQ c1788070wWQ;
        if (this.LJIILIIL != null) {
            return this.LJIILIIL;
        }
        synchronized (this) {
            if (this.LJIILIIL == null) {
                this.LJIILIIL = new AbstractC380700EpV(this) { // from class: X.0wWQ
                    public final RoomDatabase LIZ;
                    public final C1788080wWR LIZIZ;
                    public final C1788090wWS LIZJ;

                    public static int LJIILJJIL(Cursor cursor, String str) {
                        if (HeliosOptimize.shouldSkip(104503, cursor)) {
                            return cursor.getColumnIndex(str);
                        }
                        Object[] objArr = {str};
                        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                            return cursor.getColumnIndex(str);
                        }
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                        extraInfo.setHashTokenValue(2055597666);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                        }
                        int columnIndex = cursor.getColumnIndex(str);
                        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                        return columnIndex;
                    }

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wWR] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.0wWS] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C380390Ep0>(this) { // from class: X.0wWR
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `reverse_not_other_show` (`uid`,`modify_time`,`sync_time`,`deleted`) VALUES (?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380390Ep0 c380390Ep0) {
                                C380390Ep0 c380390Ep02 = c380390Ep0;
                                String str = c380390Ep02.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380390Ep02.LIZ);
                                supportSQLiteStatement.bindLong(3, c380390Ep02.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380390Ep02.LIZJ ? 1L : 0L);
                            }
                        };
                        new EntityDeletionOrUpdateAdapter<C380390Ep0>(this) { // from class: X.0wWT
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `reverse_not_other_show` WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380390Ep0 c380390Ep0) {
                                String str = c380390Ep0.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C380390Ep0>(this) { // from class: X.0wWS
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR ABORT `reverse_not_other_show` SET `uid` = ?,`modify_time` = ?,`sync_time` = ?,`deleted` = ? WHERE `uid` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C380390Ep0 c380390Ep0) {
                                C380390Ep0 c380390Ep02 = c380390Ep0;
                                String str = c380390Ep02.LIZLLL;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c380390Ep02.LIZ);
                                supportSQLiteStatement.bindLong(3, c380390Ep02.LIZIZ);
                                supportSQLiteStatement.bindLong(4, c380390Ep02.LIZJ ? 1L : 0L);
                                String str2 = c380390Ep02.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str2);
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZIZ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final int LIZJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int i = 0;
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    i = cursorQuery.getInt(0);
                                }
                                this.LIZ.setTransactionSuccessful();
                                return i;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final long LIZLLL(SimpleSQLiteQuery simpleSQLiteQuery) {
                        long j;
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                if (cursorQuery.moveToFirst()) {
                                    j = cursorQuery.getLong(0);
                                } else {
                                    j = 0;
                                }
                                this.LIZ.setTransactionSuccessful();
                                return j;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List<Long> LJIIJJI(List<? extends C380390Ep0> list) {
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

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final void LJIIL(List<? extends C380390Ep0> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    public static C380390Ep0 LJIILIIL(Cursor cursor) {
                        boolean z;
                        String string;
                        int iLJIILJJIL = LJIILJJIL(cursor, "uid");
                        int iLJIILJJIL2 = LJIILJJIL(cursor, "modify_time");
                        int iLJIILJJIL3 = LJIILJJIL(cursor, "sync_time");
                        int iLJIILJJIL4 = LJIILJJIL(cursor, "deleted");
                        C380390Ep0 c380390Ep0 = new C380390Ep0();
                        if (iLJIILJJIL != -1) {
                            if (cursor.isNull(iLJIILJJIL)) {
                                string = null;
                            } else {
                                string = cursor.getString(iLJIILJJIL);
                            }
                            Intrinsics.checkNotNullParameter(string, "<set-?>");
                            c380390Ep0.LIZLLL = string;
                        }
                        if (iLJIILJJIL2 != -1) {
                            c380390Ep0.LIZ = cursor.getLong(iLJIILJJIL2);
                        }
                        if (iLJIILJJIL3 != -1) {
                            c380390Ep0.LIZIZ = cursor.getLong(iLJIILJJIL3);
                        }
                        if (iLJIILJJIL4 != -1) {
                            if (cursor.getInt(iLJIILJJIL4) != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c380390Ep0.LIZJ = z;
                        }
                        return c380390Ep0;
                    }

                    @Override // com.ss.android.ugc.aweme.usercenter.internal.db.dao.IBaseDao
                    public final List LJ(SimpleSQLiteQuery simpleSQLiteQuery) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            Cursor cursorQuery = DBUtil.query(this.LIZ, simpleSQLiteQuery, false, null);
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    arrayList.add(LJIILIIL(cursorQuery));
                                }
                                this.LIZ.setTransactionSuccessful();
                                return arrayList;
                            } finally {
                                cursorQuery.close();
                            }
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }
                };
            }
            c1788070wWQ = this.LJIILIIL;
        }
        return c1788070wWQ;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "familiar", "friend", "basic_user", "color_ring", "close_friend", "block", "reverse_block", "not_show", "not_other_show", "reverse_not_other_show", "mate", "basic_user_v2", "familiar_confidence", "follow");
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `familiar`");
            writableDatabase.execSQL("DELETE FROM `friend`");
            writableDatabase.execSQL("DELETE FROM `basic_user`");
            writableDatabase.execSQL("DELETE FROM `color_ring`");
            writableDatabase.execSQL("DELETE FROM `close_friend`");
            writableDatabase.execSQL("DELETE FROM `block`");
            writableDatabase.execSQL("DELETE FROM `reverse_block`");
            writableDatabase.execSQL("DELETE FROM `not_show`");
            writableDatabase.execSQL("DELETE FROM `not_other_show`");
            writableDatabase.execSQL("DELETE FROM `reverse_not_other_show`");
            writableDatabase.execSQL("DELETE FROM `mate`");
            writableDatabase.execSQL("DELETE FROM `basic_user_v2`");
            writableDatabase.execSQL("DELETE FROM `familiar_confidence`");
            writableDatabase.execSQL("DELETE FROM `follow`");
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
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(AbstractC380770Epc.class, Collections.emptyList());
        map.put(AbstractC380720EpX.class, Collections.emptyList());
        map.put(AbstractC380750Epa.class, Collections.emptyList());
        map.put(AbstractC380790Epe.class, Collections.emptyList());
        map.put(AbstractC380740EpZ.class, Collections.emptyList());
        map.put(AbstractC380810Epg.class, Collections.emptyList());
        map.put(AbstractC380800Epf.class, Collections.emptyList());
        map.put(AbstractC380760Epb.class, Collections.emptyList());
        map.put(AbstractC380780Epd.class, Collections.emptyList());
        map.put(AbstractC380690EpU.class, Collections.emptyList());
        map.put(AbstractC380680EpT.class, Collections.emptyList());
        map.put(AbstractC380730EpY.class, Collections.emptyList());
        map.put(AbstractC380710EpW.class, Collections.emptyList());
        map.put(AbstractC380700EpV.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> map) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // androidx.room.RoomDatabase
    public final SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration databaseConfiguration) {
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0wW2
            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPostMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase supportSQLiteDatabase) {
                HashMap map = new HashMap(10);
                map.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map.put(MiPushCommandMessage.KEY_REASON, new TableInfo.Column(MiPushCommandMessage.KEY_REASON, "TEXT", false, 0, null, 1));
                map.put("template", new TableInfo.Column("template", "TEXT", false, 0, null, 1));
                map.put("recommend_reason_data", new TableInfo.Column("recommend_reason_data", "TEXT", false, 0, null, 1));
                map.put("reason_code", new TableInfo.Column("reason_code", "TEXT", false, 0, null, 1));
                map.put("score", new TableInfo.Column("score", "REAL", true, 0, null, 1));
                map.put(MiPushMessage.KEY_EXTRA, new TableInfo.Column(MiPushMessage.KEY_EXTRA, "TEXT", false, 0, null, 1));
                map.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("familiar", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "familiar");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("familiar(com.ss.android.ugc.aweme.usercenter.internal.model.row.FamiliarEntity).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(9);
                map2.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map2.put("create_time_idx", new TableInfo.Column("create_time_idx", "INTEGER", true, 0, null, 1));
                map2.put("affinity_idx", new TableInfo.Column("affinity_idx", "INTEGER", true, 0, null, 1));
                map2.put("is_cf", new TableInfo.Column("is_cf", "INTEGER", true, 0, null, 1));
                map2.put("close_time", new TableInfo.Column("close_time", "INTEGER", true, 0, null, 1));
                map2.put("rev_close_time", new TableInfo.Column("rev_close_time", "INTEGER", true, 0, null, 1));
                map2.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map2.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map2.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("friend", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "friend");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("friend(com.ss.android.ugc.aweme.usercenter.internal.model.row.FriendEntity).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                HashMap map3 = new HashMap(19);
                map3.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map3.put("sec_uid", new TableInfo.Column("sec_uid", "TEXT", false, 0, null, 1));
                map3.put("short_id", new TableInfo.Column("short_id", "TEXT", false, 0, null, 1));
                map3.put("unique_id", new TableInfo.Column("unique_id", "TEXT", false, 0, null, 1));
                map3.put("nickname", new TableInfo.Column("nickname", "TEXT", false, 0, null, 1));
                map3.put("avatar_thumb", new TableInfo.Column("avatar_thumb", "TEXT", false, 0, null, 1));
                map3.put("remark_name", new TableInfo.Column("remark_name", "TEXT", false, 0, null, 1));
                map3.put("follow_status", new TableInfo.Column("follow_status", "INTEGER", true, 0, null, 1));
                map3.put("follower_status", new TableInfo.Column("follower_status", "INTEGER", true, 0, null, 1));
                map3.put("signature", new TableInfo.Column("signature", "TEXT", false, 0, null, 1));
                map3.put("custom_verify", new TableInfo.Column("custom_verify", "TEXT", false, 0, null, 1));
                map3.put("enterprise_verify_reason", new TableInfo.Column("enterprise_verify_reason", "TEXT", false, 0, null, 1));
                map3.put("account_cert_info", new TableInfo.Column("account_cert_info", "TEXT", false, 0, null, 1));
                map3.put("verification_type", new TableInfo.Column("verification_type", "INTEGER", true, 0, null, 1));
                map3.put("secret", new TableInfo.Column("secret", "INTEGER", true, 0, null, 1));
                map3.put("gender", new TableInfo.Column("gender", "INTEGER", true, 0, null, 1));
                map3.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map3.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map3.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("basic_user", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "basic_user");
                if (!tableInfo5.equals(tableInfo6)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("basic_user(com.ss.android.ugc.aweme.usercenter.internal.model.row.BasicUserEntity).\n Expected:\n");
                    sb3.append(tableInfo5);
                    sb3.append("\n Found:\n");
                    sb3.append(tableInfo6);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb3));
                }
                HashMap map4 = new HashMap(6);
                map4.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map4.put("items", new TableInfo.Column("items", "TEXT", true, 0, null, 1));
                map4.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, 1));
                map4.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map4.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map4.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("color_ring", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "color_ring");
                if (!tableInfo7.equals(tableInfo8)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("color_ring(com.ss.android.ugc.aweme.usercenter.internal.model.row.ColorRingEntity).\n Expected:\n");
                    sb4.append(tableInfo7);
                    sb4.append("\n Found:\n");
                    sb4.append(tableInfo8);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb4));
                }
                HashMap map5 = new HashMap(7);
                map5.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map5.put("close_friend_type", new TableInfo.Column("close_friend_type", "INTEGER", true, 0, null, 1));
                map5.put("close_time", new TableInfo.Column("close_time", "INTEGER", true, 0, null, 1));
                map5.put("rev_close_time", new TableInfo.Column("rev_close_time", "INTEGER", true, 0, null, 1));
                map5.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map5.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map5.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo9 = new TableInfo("close_friend", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "close_friend");
                if (!tableInfo9.equals(tableInfo10)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("close_friend(com.ss.android.ugc.aweme.usercenter.internal.model.row.CloseFriendEntity).\n Expected:\n");
                    sb5.append(tableInfo9);
                    sb5.append("\n Found:\n");
                    sb5.append(tableInfo10);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb5));
                }
                HashMap map6 = new HashMap(4);
                map6.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map6.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map6.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map6.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo11 = new TableInfo("block", map6, new HashSet(0), new HashSet(0));
                TableInfo tableInfo12 = TableInfo.read(supportSQLiteDatabase, "block");
                if (!tableInfo11.equals(tableInfo12)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("block(com.ss.android.ugc.aweme.usercenter.internal.model.row.BlockEntity).\n Expected:\n");
                    sb6.append(tableInfo11);
                    sb6.append("\n Found:\n");
                    sb6.append(tableInfo12);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb6));
                }
                HashMap map7 = new HashMap(4);
                map7.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map7.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map7.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map7.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo13 = new TableInfo("reverse_block", map7, new HashSet(0), new HashSet(0));
                TableInfo tableInfo14 = TableInfo.read(supportSQLiteDatabase, "reverse_block");
                if (!tableInfo13.equals(tableInfo14)) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("reverse_block(com.ss.android.ugc.aweme.usercenter.internal.model.row.ReverseBlockEntity).\n Expected:\n");
                    sb7.append(tableInfo13);
                    sb7.append("\n Found:\n");
                    sb7.append(tableInfo14);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb7));
                }
                HashMap map8 = new HashMap(4);
                map8.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map8.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map8.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map8.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo15 = new TableInfo("not_show", map8, new HashSet(0), new HashSet(0));
                TableInfo tableInfo16 = TableInfo.read(supportSQLiteDatabase, "not_show");
                if (!tableInfo15.equals(tableInfo16)) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("not_show(com.ss.android.ugc.aweme.usercenter.internal.model.row.NotShowEntity).\n Expected:\n");
                    sb8.append(tableInfo15);
                    sb8.append("\n Found:\n");
                    sb8.append(tableInfo16);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb8));
                }
                HashMap map9 = new HashMap(4);
                map9.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map9.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map9.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map9.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo17 = new TableInfo("not_other_show", map9, new HashSet(0), new HashSet(0));
                TableInfo tableInfo18 = TableInfo.read(supportSQLiteDatabase, "not_other_show");
                if (!tableInfo17.equals(tableInfo18)) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("not_other_show(com.ss.android.ugc.aweme.usercenter.internal.model.row.NotOtherShowEntity).\n Expected:\n");
                    sb9.append(tableInfo17);
                    sb9.append("\n Found:\n");
                    sb9.append(tableInfo18);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb9));
                }
                HashMap map10 = new HashMap(4);
                map10.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map10.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map10.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map10.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo19 = new TableInfo("reverse_not_other_show", map10, new HashSet(0), new HashSet(0));
                TableInfo tableInfo20 = TableInfo.read(supportSQLiteDatabase, "reverse_not_other_show");
                if (!tableInfo19.equals(tableInfo20)) {
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("reverse_not_other_show(com.ss.android.ugc.aweme.usercenter.internal.model.row.ReverseNotOtherShowEntity).\n Expected:\n");
                    sb10.append(tableInfo19);
                    sb10.append("\n Found:\n");
                    sb10.append(tableInfo20);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb10));
                }
                HashMap map11 = new HashMap(5);
                map11.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map11.put("status", new TableInfo.Column("status", "INTEGER", true, 0, null, 1));
                map11.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map11.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map11.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo21 = new TableInfo("mate", map11, new HashSet(0), new HashSet(0));
                TableInfo tableInfo22 = TableInfo.read(supportSQLiteDatabase, "mate");
                if (!tableInfo21.equals(tableInfo22)) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("mate(com.ss.android.ugc.aweme.usercenter.internal.table.mate.MateEntity).\n Expected:\n");
                    sb11.append(tableInfo21);
                    sb11.append("\n Found:\n");
                    sb11.append(tableInfo22);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb11));
                }
                HashMap map12 = new HashMap(19);
                map12.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map12.put("sec_uid", new TableInfo.Column("sec_uid", "TEXT", false, 0, null, 1));
                map12.put("short_id", new TableInfo.Column("short_id", "TEXT", false, 0, null, 1));
                map12.put("unique_id", new TableInfo.Column("unique_id", "TEXT", false, 0, null, 1));
                map12.put("nickname", new TableInfo.Column("nickname", "TEXT", false, 0, null, 1));
                map12.put("avatar_thumb", new TableInfo.Column("avatar_thumb", "TEXT", false, 0, null, 1));
                map12.put("remark_name", new TableInfo.Column("remark_name", "TEXT", false, 0, null, 1));
                map12.put("follow_status", new TableInfo.Column("follow_status", "INTEGER", true, 0, null, 1));
                map12.put("follower_status", new TableInfo.Column("follower_status", "INTEGER", true, 0, null, 1));
                map12.put("signature", new TableInfo.Column("signature", "TEXT", false, 0, null, 1));
                map12.put("custom_verify", new TableInfo.Column("custom_verify", "TEXT", false, 0, null, 1));
                map12.put("enterprise_verify_reason", new TableInfo.Column("enterprise_verify_reason", "TEXT", false, 0, null, 1));
                map12.put("account_cert_info", new TableInfo.Column("account_cert_info", "TEXT", false, 0, null, 1));
                map12.put("verification_type", new TableInfo.Column("verification_type", "INTEGER", true, 0, null, 1));
                map12.put("secret", new TableInfo.Column("secret", "INTEGER", true, 0, null, 1));
                map12.put("gender", new TableInfo.Column("gender", "INTEGER", true, 0, null, 1));
                map12.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map12.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map12.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo23 = new TableInfo("basic_user_v2", map12, new HashSet(0), new HashSet(0));
                TableInfo tableInfo24 = TableInfo.read(supportSQLiteDatabase, "basic_user_v2");
                if (!tableInfo23.equals(tableInfo24)) {
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("basic_user_v2(com.ss.android.ugc.aweme.usercenter.internal.table.userv2.BasicUserV2Entity).\n Expected:\n");
                    sb12.append(tableInfo23);
                    sb12.append("\n Found:\n");
                    sb12.append(tableInfo24);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb12));
                }
                HashMap map13 = new HashMap(5);
                map13.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map13.put("relation_type", new TableInfo.Column("relation_type", "INTEGER", false, 0, null, 1));
                map13.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map13.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map13.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo25 = new TableInfo("familiar_confidence", map13, new HashSet(0), new HashSet(0));
                TableInfo tableInfo26 = TableInfo.read(supportSQLiteDatabase, "familiar_confidence");
                if (!tableInfo25.equals(tableInfo26)) {
                    StringBuilder sb13 = StringBuilderCache.get();
                    sb13.append("familiar_confidence(com.ss.android.ugc.aweme.usercenter.internal.table.confidence.FamiliarConfidenceEntity).\n Expected:\n");
                    sb13.append(tableInfo25);
                    sb13.append("\n Found:\n");
                    sb13.append(tableInfo26);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb13));
                }
                HashMap map14 = new HashMap(8);
                map14.put("uid", new TableInfo.Column("uid", "TEXT", true, 1, null, 1));
                map14.put("follow_status", new TableInfo.Column("follow_status", "INTEGER", true, 0, null, 1));
                map14.put("follow_type", new TableInfo.Column("follow_type", "INTEGER", true, 0, null, 1));
                map14.put("forward_time", new TableInfo.Column("forward_time", "INTEGER", true, 0, null, 1));
                map14.put("reverse_time", new TableInfo.Column("reverse_time", "INTEGER", true, 0, null, 1));
                map14.put("modify_time", new TableInfo.Column("modify_time", "INTEGER", true, 0, null, 1));
                map14.put("sync_time", new TableInfo.Column("sync_time", "INTEGER", true, 0, null, 1));
                map14.put("deleted", new TableInfo.Column("deleted", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo27 = new TableInfo("follow", map14, new HashSet(0), new HashSet(0));
                TableInfo tableInfo28 = TableInfo.read(supportSQLiteDatabase, "follow");
                if (!tableInfo27.equals(tableInfo28)) {
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append("follow(com.ss.android.ugc.aweme.usercenter.internal.table.follow.FollowEntity).\n Expected:\n");
                    sb14.append(tableInfo27);
                    sb14.append("\n Found:\n");
                    sb14.append(tableInfo28);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb14));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void onPreMigrate(SupportSQLiteDatabase supportSQLiteDatabase) {
                DBUtil.dropFtsSyncTriggers(supportSQLiteDatabase);
            }

            {
                super(9);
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
            public final void createAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `familiar` (`uid` TEXT NOT NULL, `reason` TEXT, `template` TEXT, `recommend_reason_data` TEXT, `reason_code` TEXT, `score` REAL NOT NULL, `extra` TEXT, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `friend` (`uid` TEXT NOT NULL, `create_time_idx` INTEGER NOT NULL, `affinity_idx` INTEGER NOT NULL, `is_cf` INTEGER NOT NULL, `close_time` INTEGER NOT NULL, `rev_close_time` INTEGER NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `basic_user` (`uid` TEXT NOT NULL, `sec_uid` TEXT, `short_id` TEXT, `unique_id` TEXT, `nickname` TEXT, `avatar_thumb` TEXT, `remark_name` TEXT, `follow_status` INTEGER NOT NULL, `follower_status` INTEGER NOT NULL, `signature` TEXT, `custom_verify` TEXT, `enterprise_verify_reason` TEXT, `account_cert_info` TEXT, `verification_type` INTEGER NOT NULL, `secret` INTEGER NOT NULL, `gender` INTEGER NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `color_ring` (`uid` TEXT NOT NULL, `items` TEXT NOT NULL, `notes` TEXT, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `close_friend` (`uid` TEXT NOT NULL, `close_friend_type` INTEGER NOT NULL, `close_time` INTEGER NOT NULL, `rev_close_time` INTEGER NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `block` (`uid` TEXT NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `reverse_block` (`uid` TEXT NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `not_show` (`uid` TEXT NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `not_other_show` (`uid` TEXT NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `reverse_not_other_show` (`uid` TEXT NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `mate` (`uid` TEXT NOT NULL, `status` INTEGER NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `basic_user_v2` (`uid` TEXT NOT NULL, `sec_uid` TEXT, `short_id` TEXT, `unique_id` TEXT, `nickname` TEXT, `avatar_thumb` TEXT, `remark_name` TEXT, `follow_status` INTEGER NOT NULL, `follower_status` INTEGER NOT NULL, `signature` TEXT, `custom_verify` TEXT, `enterprise_verify_reason` TEXT, `account_cert_info` TEXT, `verification_type` INTEGER NOT NULL, `secret` INTEGER NOT NULL, `gender` INTEGER NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `familiar_confidence` (`uid` TEXT NOT NULL, `relation_type` INTEGER, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `follow` (`uid` TEXT NOT NULL, `follow_status` INTEGER NOT NULL, `follow_type` INTEGER NOT NULL, `forward_time` INTEGER NOT NULL, `reverse_time` INTEGER NOT NULL, `modify_time` INTEGER NOT NULL, `sync_time` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`uid`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'dcf91cddd43e5657519ad8e0c5e01b7c')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `familiar`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `friend`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `basic_user`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `color_ring`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `close_friend`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `block`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `reverse_block`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `not_show`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `not_other_show`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `reverse_not_other_show`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `mate`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `basic_user_v2`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `familiar_confidence`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `follow`");
                List<RoomDatabase.Callback> list = this.LIZ.mCallbacks;
                if (list != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        this.LIZ.mCallbacks.get(i).onDestructiveMigration(supportSQLiteDatabase);
                    }
                }
            }
        }, "dcf91cddd43e5657519ad8e0c5e01b7c", "5584ae77cd3179eb72b7b6eac4a6ef33");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
