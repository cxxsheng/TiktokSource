package com.bytedance.sync.v4.presistence;

import X.C20338514bM;
import X.C20338614bN;
import X.C20338714bO;
import X.C20338814bP;
import X.InterfaceC20332914aS;
import X.InterfaceC20337014b7;
import X.InterfaceC20337114b8;
import X.InterfaceC20337214b9;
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
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.model.DataType;
import com.bytedance.sync.v4.protocal.Bucket;
import com.bytedance.sync.v4.protocal.ConsumeType;
import com.bytedance.sync.v4.protocal.PacketCtrl;
import com.bytedance.sync.v4.protocal.PacketStatus;
import com.bytedance.sync.v4.protocal.TopicType;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AppDatabaseV4_Impl extends AppDatabaseV4 {
    public volatile C20338814bP LIZ;
    public volatile C20338514bM LIZIZ;
    public volatile C20338714bO LIZJ;
    public volatile C20338614bN LIZLLL;

    @Override // androidx.room.RoomDatabase
    public final Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.14bP] */
    @Override // com.bytedance.sync.v4.presistence.AppDatabaseV4
    public final InterfaceC20337114b8 LIZJ() {
        C20338814bP c20338814bP;
        if (this.LIZ != null) {
            return this.LIZ;
        }
        synchronized (this) {
            if (this.LIZ == null) {
                this.LIZ = new InterfaceC20337114b8(this) { // from class: X.14bP
                    public final RoomDatabase LIZ;
                    public final C20338314bK LIZIZ;
                    public final C20338114bI LIZJ;
                    public final C20339414bV LIZLLL;
                    public final C20339514bW LJ;
                    public final C20339614bX LJFF;

                    @Override // X.InterfaceC20337114b8
                    public final void LJII() {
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

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.14bK] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.14bI] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.14bV] */
                    /* JADX WARN: Type inference failed for: r0v4, types: [X.14bW] */
                    /* JADX WARN: Type inference failed for: r0v5, types: [X.14bX] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C20334814al>(this) { // from class: X.14bK
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `t_business` (`id`,`consume_type`,`bucket`) VALUES (?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334814al c20334814al) {
                                C20334814al c20334814al2 = c20334814al;
                                supportSQLiteStatement.bindLong(1, c20334814al2.LIZ);
                                supportSQLiteStatement.bindLong(2, c20334814al2.LIZIZ.getValue());
                                supportSQLiteStatement.bindLong(3, C20340014bb.LIZ(c20334814al2.LIZJ));
                            }
                        };
                        this.LIZJ = new EntityInsertionAdapter<C20334314ag>(this) { // from class: X.14bI
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `t_sync_cursor` (`sync_id`,`did`,`uid`,`topic_type`,`bucket`,`recv_cursor`,`report_cursor`) VALUES (?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334314ag c20334314ag) {
                                C20334314ag c20334314ag2 = c20334314ag;
                                String str = c20334314ag2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c20334314ag2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c20334314ag2.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                supportSQLiteStatement.bindLong(4, C20336214az.LIZ(c20334314ag2.LIZLLL));
                                supportSQLiteStatement.bindLong(5, C20340014bb.LIZ(c20334314ag2.LJ));
                                supportSQLiteStatement.bindLong(6, c20334314ag2.LJFF);
                                supportSQLiteStatement.bindLong(7, c20334314ag2.LJI);
                            }
                        };
                        new SharedSQLiteStatement(this) { // from class: X.14bU
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE t_sync_cursor SET report_cursor = ?,did=?,uid=?,bucket=? WHERE sync_id = ? ";
                            }
                        };
                        this.LIZLLL = new SharedSQLiteStatement(this) { // from class: X.14bV
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE t_sync_cursor SET report_cursor = ? WHERE sync_id = ? ";
                            }
                        };
                        this.LJ = new SharedSQLiteStatement(this) { // from class: X.14bW
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE t_sync_cursor SET recv_cursor = 0 WHERE sync_id=?";
                            }
                        };
                        this.LJFF = new SharedSQLiteStatement(this) { // from class: X.14bX
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE t_sync_cursor set recv_cursor = 0";
                            }
                        };
                    }

                    @Override // X.InterfaceC20337114b8
                    public final void LIZLLL(List<? extends C20334814al> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((Iterable) list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337114b8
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

                    @Override // X.InterfaceC20337114b8
                    public final void LJI(List<? extends C20334314ag> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((Iterable) list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337114b8
                    public final void LIZJ(List<String> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("DELETE from t_sync_cursor where sync_id in (");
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

                    @Override // X.InterfaceC20337114b8
                    public final C20334314ag LIZIZ(long j) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_sync_cursor WHERE sync_id = ?", 1);
                        roomSQLiteQueryAcquire.bindLong(1, j);
                        this.LIZ.assertNotSuspendingTransaction();
                        C20334314ag c20334314ag = null;
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "topic_type");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "recv_cursor");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "report_cursor");
                            if (cursorQuery.moveToFirst()) {
                                C20334314ag c20334314ag2 = new C20334314ag();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    c20334314ag2.LIZ = null;
                                } else {
                                    c20334314ag2.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    c20334314ag2.LIZIZ = null;
                                } else {
                                    c20334314ag2.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    c20334314ag2.LIZJ = null;
                                } else {
                                    c20334314ag2.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                c20334314ag2.LIZLLL = C20336214az.LIZIZ(cursorQuery.getInt(columnIndexOrThrow4));
                                c20334314ag2.LJ = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow5));
                                c20334314ag2.LJFF = cursorQuery.getLong(columnIndexOrThrow6);
                                c20334314ag2.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                c20334314ag = c20334314ag2;
                            }
                            return c20334314ag;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC20337114b8
                    public final List<C20334314ag> LJFF(String str) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_sync_cursor WHERE did = ?", 1);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "topic_type");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "recv_cursor");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "report_cursor");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C20334314ag c20334314ag = new C20334314ag();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    c20334314ag.LIZ = null;
                                } else {
                                    c20334314ag.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    c20334314ag.LIZIZ = null;
                                } else {
                                    c20334314ag.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    c20334314ag.LIZJ = null;
                                } else {
                                    c20334314ag.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                c20334314ag.LIZLLL = C20336214az.LIZIZ(cursorQuery.getInt(columnIndexOrThrow4));
                                c20334314ag.LJ = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow5));
                                c20334314ag.LJFF = cursorQuery.getLong(columnIndexOrThrow6);
                                c20334314ag.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                arrayList.add(c20334314ag);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC20337114b8
                    public final List<C20334314ag> LJIIIIZZ(List<String> list) {
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("SELECT * FROM t_sync_cursor WHERE sync_id IN (");
                        int size = list.size();
                        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
                        sbNewStringBuilder.append(")");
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
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "topic_type");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "recv_cursor");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "report_cursor");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C20334314ag c20334314ag = new C20334314ag();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    c20334314ag.LIZ = null;
                                } else {
                                    c20334314ag.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    c20334314ag.LIZIZ = null;
                                } else {
                                    c20334314ag.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    c20334314ag.LIZJ = null;
                                } else {
                                    c20334314ag.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                c20334314ag.LIZLLL = C20336214az.LIZIZ(cursorQuery.getInt(columnIndexOrThrow4));
                                c20334314ag.LJ = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow5));
                                c20334314ag.LJFF = cursorQuery.getLong(columnIndexOrThrow6);
                                c20334314ag.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                arrayList.add(c20334314ag);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC20337114b8
                    public final int LIZ(long j, String str) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        supportSQLiteStatementAcquire.bindLong(1, j);
                        if (str == null) {
                            supportSQLiteStatementAcquire.bindNull(2);
                        } else {
                            supportSQLiteStatementAcquire.bindString(2, str);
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
                };
            }
            c20338814bP = this.LIZ;
        }
        return c20338814bP;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.14bN] */
    @Override // com.bytedance.sync.v4.presistence.AppDatabaseV4
    public final InterfaceC20332914aS LIZLLL() {
        C20338614bN c20338614bN;
        if (this.LIZLLL != null) {
            return this.LIZLLL;
        }
        synchronized (this) {
            if (this.LIZLLL == null) {
                this.LIZLLL = new InterfaceC20332914aS(this) { // from class: X.14bN
                    public final RoomDatabase LIZ;
                    public final C20337614bD LIZIZ;
                    public final C20338414bL LIZJ;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.14bD] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.14bL] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C20334614aj>(this) { // from class: X.14bD
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `t_history_synclog` (`sync_id`,`did`,`uid`,`sync_cursor`,`data`,`md5`,`business`,`consume_type`,`data_type`,`publish_ts`,`receive_ts`,`bucket`,`req_id`,`topic_type`,`packet_status`,`expire_ts`,`packet_ctrl`,`extra`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334614aj c20334614aj) {
                                int value;
                                int value2;
                                int value3;
                                C20334614aj c20334614aj2 = c20334614aj;
                                String str = c20334614aj2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c20334614aj2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c20334614aj2.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                supportSQLiteStatement.bindLong(4, c20334614aj2.LIZLLL);
                                byte[] bArr = c20334614aj2.LJ;
                                if (bArr == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindBlob(5, bArr);
                                }
                                String str4 = c20334614aj2.LJFF;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str4);
                                }
                                supportSQLiteStatement.bindLong(7, c20334614aj2.LJI);
                                supportSQLiteStatement.bindLong(8, c20334614aj2.LJII.getValue());
                                DataType dataType = c20334614aj2.LJIIIIZZ;
                                if (dataType == null) {
                                    value = DataType.ORIGIN.getValue();
                                } else {
                                    value = dataType.getValue();
                                }
                                supportSQLiteStatement.bindLong(9, value);
                                supportSQLiteStatement.bindLong(10, c20334614aj2.LJIIIZ);
                                supportSQLiteStatement.bindLong(11, c20334614aj2.LJIIJ);
                                supportSQLiteStatement.bindLong(12, C20340014bb.LIZ(c20334614aj2.LJIIJJI));
                                String str5 = c20334614aj2.LJIIL;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(13);
                                } else {
                                    supportSQLiteStatement.bindString(13, str5);
                                }
                                supportSQLiteStatement.bindLong(14, C20336214az.LIZ(c20334614aj2.LJIILIIL));
                                PacketStatus packetStatus = c20334614aj2.LJIILJJIL;
                                if (packetStatus == null) {
                                    value2 = PacketStatus.Full.getValue();
                                } else {
                                    value2 = packetStatus.getValue();
                                }
                                supportSQLiteStatement.bindLong(15, value2);
                                supportSQLiteStatement.bindLong(16, c20334614aj2.LJIILL);
                                PacketCtrl packetCtrl = c20334614aj2.LJIILLIIL;
                                if (packetCtrl == null) {
                                    value3 = PacketCtrl.Noop.getValue();
                                } else {
                                    value3 = packetCtrl.getValue();
                                }
                                supportSQLiteStatement.bindLong(17, value3);
                                Map<String, String> map = c20334614aj2.LJIIZILJ;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                                if (map != null) {
                                    try {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.sy.v4.presistence.con23.ExtraConverter", "converterStatus", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                                    supportSQLiteStatement.bindNull(18);
                                } else {
                                    supportSQLiteStatement.bindString(18, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                }
                            }
                        };
                        this.LIZJ = new EntityDeletionOrUpdateAdapter<C20334614aj>(this) { // from class: X.14bL
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `t_history_synclog` WHERE `sync_id` = ? AND `sync_cursor` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334614aj c20334614aj) {
                                C20334614aj c20334614aj2 = c20334614aj;
                                String str = c20334614aj2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c20334614aj2.LIZLLL);
                            }
                        };
                    }

                    @Override // X.InterfaceC20332914aS
                    public final void LIZ(List<? extends C20334614aj> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20332914aS
                    public final void LIZJ(ArrayList<C20334614aj> arrayList) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((Iterable) arrayList);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20332914aS
                    public final List<C20334614aj> LIZIZ(String str, String str2, long j, TopicType topicType, int i) throws Throwable {
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_history_synclog  WHERE did=? AND uid in (0, ?) AND business =?  AND topic_type = ? ORDER BY sync_cursor DESC  LIMIT ?", 5);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str2);
                        }
                        roomSQLiteQueryAcquire.bindLong(3, j);
                        roomSQLiteQueryAcquire.bindLong(4, C20336214az.LIZ(topicType));
                        roomSQLiteQueryAcquire.bindLong(5, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_cursor");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_type");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data_type");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_ts");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "receive_ts");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "req_id");
                            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "topic_type");
                            try {
                                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_status");
                                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expire_ts");
                                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_ctrl");
                                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_EXTRA);
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    C20334614aj c20334614aj = new C20334614aj();
                                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                                        c20334614aj.LIZ = null;
                                    } else {
                                        c20334614aj.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                        c20334614aj.LIZIZ = null;
                                    } else {
                                        c20334614aj.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                        c20334614aj.LIZJ = null;
                                    } else {
                                        c20334614aj.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                    }
                                    c20334614aj.LIZLLL = cursorQuery.getLong(columnIndexOrThrow4);
                                    if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                        c20334614aj.LJ = null;
                                    } else {
                                        c20334614aj.LJ = cursorQuery.getBlob(columnIndexOrThrow5);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                        c20334614aj.LJFF = null;
                                    } else {
                                        c20334614aj.LJFF = cursorQuery.getString(columnIndexOrThrow6);
                                    }
                                    c20334614aj.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                    c20334614aj.LJII = C20340114bc.LIZ(cursorQuery.getInt(columnIndexOrThrow8));
                                    c20334614aj.LJIIIIZZ = C20336014ax.LIZ(cursorQuery.getInt(columnIndexOrThrow9));
                                    c20334614aj.LJIIIZ = cursorQuery.getLong(columnIndexOrThrow10);
                                    c20334614aj.LJIIJ = cursorQuery.getLong(columnIndexOrThrow11);
                                    c20334614aj.LJIIJJI = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow12));
                                    if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                        c20334614aj.LJIIL = null;
                                    } else {
                                        c20334614aj.LJIIL = cursorQuery.getString(columnIndexOrThrow13);
                                    }
                                    c20334614aj.LJIILIIL = C20336214az.LIZIZ(cursorQuery.getInt(columnIndexOrThrow14));
                                    PacketStatus packetStatusFromValue = PacketStatus.fromValue(cursorQuery.getInt(columnIndexOrThrow15));
                                    if (packetStatusFromValue == null) {
                                        packetStatusFromValue = PacketStatus.Full;
                                    }
                                    c20334614aj.LJIILJJIL = packetStatusFromValue;
                                    c20334614aj.LJIILL = cursorQuery.getLong(columnIndexOrThrow16);
                                    PacketCtrl packetCtrlFromValue = PacketCtrl.fromValue(cursorQuery.getInt(columnIndexOrThrow17));
                                    if (packetCtrlFromValue == null) {
                                        packetCtrlFromValue = PacketCtrl.Noop;
                                    }
                                    c20334614aj.LJIILLIIL = packetCtrlFromValue;
                                    if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                        string = null;
                                    } else {
                                        string = cursorQuery.getString(columnIndexOrThrow18);
                                    }
                                    c20334614aj.LJIIZILJ = C450801iR.LIZ(string);
                                    arrayList.add(c20334614aj);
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

                    @Override // X.InterfaceC20332914aS
                    public final List<C20334614aj> LJ(String str, String str2, long j, TopicType topicType, int i) throws Throwable {
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_history_synclog  WHERE did=? AND uid in (0, ?) AND business =?  AND topic_type = ? ORDER BY publish_ts DESC  LIMIT ?", 5);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str2);
                        }
                        roomSQLiteQueryAcquire.bindLong(3, j);
                        roomSQLiteQueryAcquire.bindLong(4, C20336214az.LIZ(topicType));
                        roomSQLiteQueryAcquire.bindLong(5, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_cursor");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_type");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data_type");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_ts");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "receive_ts");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "req_id");
                            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "topic_type");
                            try {
                                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_status");
                                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expire_ts");
                                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_ctrl");
                                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_EXTRA);
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    C20334614aj c20334614aj = new C20334614aj();
                                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                                        c20334614aj.LIZ = null;
                                    } else {
                                        c20334614aj.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                        c20334614aj.LIZIZ = null;
                                    } else {
                                        c20334614aj.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                        c20334614aj.LIZJ = null;
                                    } else {
                                        c20334614aj.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                    }
                                    c20334614aj.LIZLLL = cursorQuery.getLong(columnIndexOrThrow4);
                                    if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                        c20334614aj.LJ = null;
                                    } else {
                                        c20334614aj.LJ = cursorQuery.getBlob(columnIndexOrThrow5);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                        c20334614aj.LJFF = null;
                                    } else {
                                        c20334614aj.LJFF = cursorQuery.getString(columnIndexOrThrow6);
                                    }
                                    c20334614aj.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                    c20334614aj.LJII = C20340114bc.LIZ(cursorQuery.getInt(columnIndexOrThrow8));
                                    c20334614aj.LJIIIIZZ = C20336014ax.LIZ(cursorQuery.getInt(columnIndexOrThrow9));
                                    c20334614aj.LJIIIZ = cursorQuery.getLong(columnIndexOrThrow10);
                                    c20334614aj.LJIIJ = cursorQuery.getLong(columnIndexOrThrow11);
                                    c20334614aj.LJIIJJI = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow12));
                                    if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                        c20334614aj.LJIIL = null;
                                    } else {
                                        c20334614aj.LJIIL = cursorQuery.getString(columnIndexOrThrow13);
                                    }
                                    c20334614aj.LJIILIIL = C20336214az.LIZIZ(cursorQuery.getInt(columnIndexOrThrow14));
                                    PacketStatus packetStatusFromValue = PacketStatus.fromValue(cursorQuery.getInt(columnIndexOrThrow15));
                                    if (packetStatusFromValue == null) {
                                        packetStatusFromValue = PacketStatus.Full;
                                    }
                                    c20334614aj.LJIILJJIL = packetStatusFromValue;
                                    c20334614aj.LJIILL = cursorQuery.getLong(columnIndexOrThrow16);
                                    PacketCtrl packetCtrlFromValue = PacketCtrl.fromValue(cursorQuery.getInt(columnIndexOrThrow17));
                                    if (packetCtrlFromValue == null) {
                                        packetCtrlFromValue = PacketCtrl.Noop;
                                    }
                                    c20334614aj.LJIILLIIL = packetCtrlFromValue;
                                    if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                        string = null;
                                    } else {
                                        string = cursorQuery.getString(columnIndexOrThrow18);
                                    }
                                    c20334614aj.LJIIZILJ = C450801iR.LIZ(string);
                                    arrayList.add(c20334614aj);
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

                    @Override // X.InterfaceC20332914aS
                    public final List<C20334614aj> LIZLLL(String str, String str2, long j, TopicType topicType, String str3, int i) throws Throwable {
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_history_synclog  WHERE did=? AND uid in (0, ?) AND business =?  AND topic_type = ? AND req_id = ? ORDER BY sync_cursor DESC LIMIT ?", 6);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str2);
                        }
                        roomSQLiteQueryAcquire.bindLong(3, j);
                        roomSQLiteQueryAcquire.bindLong(4, C20336214az.LIZ(topicType));
                        if (str3 == null) {
                            roomSQLiteQueryAcquire.bindNull(5);
                        } else {
                            roomSQLiteQueryAcquire.bindString(5, str3);
                        }
                        roomSQLiteQueryAcquire.bindLong(6, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_cursor");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_type");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data_type");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_ts");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "receive_ts");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "req_id");
                            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "topic_type");
                            try {
                                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_status");
                                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expire_ts");
                                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_ctrl");
                                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_EXTRA);
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    C20334614aj c20334614aj = new C20334614aj();
                                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                                        c20334614aj.LIZ = null;
                                    } else {
                                        c20334614aj.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                        c20334614aj.LIZIZ = null;
                                    } else {
                                        c20334614aj.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                        c20334614aj.LIZJ = null;
                                    } else {
                                        c20334614aj.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                    }
                                    c20334614aj.LIZLLL = cursorQuery.getLong(columnIndexOrThrow4);
                                    if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                        c20334614aj.LJ = null;
                                    } else {
                                        c20334614aj.LJ = cursorQuery.getBlob(columnIndexOrThrow5);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                        c20334614aj.LJFF = null;
                                    } else {
                                        c20334614aj.LJFF = cursorQuery.getString(columnIndexOrThrow6);
                                    }
                                    c20334614aj.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                    c20334614aj.LJII = C20340114bc.LIZ(cursorQuery.getInt(columnIndexOrThrow8));
                                    c20334614aj.LJIIIIZZ = C20336014ax.LIZ(cursorQuery.getInt(columnIndexOrThrow9));
                                    c20334614aj.LJIIIZ = cursorQuery.getLong(columnIndexOrThrow10);
                                    c20334614aj.LJIIJ = cursorQuery.getLong(columnIndexOrThrow11);
                                    c20334614aj.LJIIJJI = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow12));
                                    if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                        c20334614aj.LJIIL = null;
                                    } else {
                                        c20334614aj.LJIIL = cursorQuery.getString(columnIndexOrThrow13);
                                    }
                                    c20334614aj.LJIILIIL = C20336214az.LIZIZ(cursorQuery.getInt(columnIndexOrThrow14));
                                    PacketStatus packetStatusFromValue = PacketStatus.fromValue(cursorQuery.getInt(columnIndexOrThrow15));
                                    if (packetStatusFromValue == null) {
                                        packetStatusFromValue = PacketStatus.Full;
                                    }
                                    c20334614aj.LJIILJJIL = packetStatusFromValue;
                                    c20334614aj.LJIILL = cursorQuery.getLong(columnIndexOrThrow16);
                                    PacketCtrl packetCtrlFromValue = PacketCtrl.fromValue(cursorQuery.getInt(columnIndexOrThrow17));
                                    if (packetCtrlFromValue == null) {
                                        packetCtrlFromValue = PacketCtrl.Noop;
                                    }
                                    c20334614aj.LJIILLIIL = packetCtrlFromValue;
                                    if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                        string = null;
                                    } else {
                                        string = cursorQuery.getString(columnIndexOrThrow18);
                                    }
                                    c20334614aj.LJIIZILJ = C450801iR.LIZ(string);
                                    arrayList.add(c20334614aj);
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
                };
            }
            c20338614bN = this.LIZLLL;
        }
        return c20338614bN;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.14bM] */
    @Override // com.bytedance.sync.v4.presistence.AppDatabaseV4
    public final InterfaceC20337014b7 LJ() {
        C20338514bM c20338514bM;
        if (this.LIZIZ != null) {
            return this.LIZIZ;
        }
        synchronized (this) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new InterfaceC20337014b7(this) { // from class: X.14bM
                    public final RoomDatabase LIZ;
                    public final C20337714bE LIZIZ;
                    public final C20337814bF LIZJ;
                    public final C20338914bQ LIZLLL;
                    public final C20339714bY LJ;
                    public final C20339814bZ LJFF;
                    public final C20339914ba LJI;

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.14bE] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.14bF] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.14bQ] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.14bY] */
                    /* JADX WARN: Type inference failed for: r0v4, types: [X.14bZ] */
                    /* JADX WARN: Type inference failed for: r0v5, types: [X.14ba] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C20334514ai>(this) { // from class: X.14bE
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `t_synclog` (`sync_id`,`did`,`uid`,`sync_cursor`,`data`,`md5`,`business`,`consume_type`,`data_type`,`publish_ts`,`receive_ts`,`bucket`,`req_id`,`topic_type`,`packet_status`,`expire_ts`,`packet_ctrl`,`extra`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334514ai c20334514ai) {
                                int value;
                                int value2;
                                int value3;
                                C20334514ai c20334514ai2 = c20334514ai;
                                String str = c20334514ai2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                String str2 = c20334514ai2.LIZIZ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str2);
                                }
                                String str3 = c20334514ai2.LIZJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str3);
                                }
                                supportSQLiteStatement.bindLong(4, c20334514ai2.LIZLLL);
                                byte[] bArr = c20334514ai2.LJ;
                                if (bArr == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindBlob(5, bArr);
                                }
                                String str4 = c20334514ai2.LJFF;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindString(6, str4);
                                }
                                supportSQLiteStatement.bindLong(7, c20334514ai2.LJI);
                                supportSQLiteStatement.bindLong(8, c20334514ai2.LJII.getValue());
                                DataType dataType = c20334514ai2.LJIIIIZZ;
                                if (dataType == null) {
                                    value = DataType.ORIGIN.getValue();
                                } else {
                                    value = dataType.getValue();
                                }
                                supportSQLiteStatement.bindLong(9, value);
                                supportSQLiteStatement.bindLong(10, c20334514ai2.LJIIIZ);
                                supportSQLiteStatement.bindLong(11, c20334514ai2.LJIIJ);
                                supportSQLiteStatement.bindLong(12, C20340014bb.LIZ(c20334514ai2.LJIIJJI));
                                String str5 = c20334514ai2.LJIIL;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(13);
                                } else {
                                    supportSQLiteStatement.bindString(13, str5);
                                }
                                supportSQLiteStatement.bindLong(14, C20336214az.LIZ(c20334514ai2.LJIILIIL));
                                PacketStatus packetStatus = c20334514ai2.LJIILJJIL;
                                if (packetStatus == null) {
                                    value2 = PacketStatus.Full.getValue();
                                } else {
                                    value2 = packetStatus.getValue();
                                }
                                supportSQLiteStatement.bindLong(15, value2);
                                supportSQLiteStatement.bindLong(16, c20334514ai2.LJIILL);
                                PacketCtrl packetCtrl = c20334514ai2.LJIILLIIL;
                                if (packetCtrl == null) {
                                    value3 = PacketCtrl.Noop.getValue();
                                } else {
                                    value3 = packetCtrl.getValue();
                                }
                                supportSQLiteStatement.bindLong(17, value3);
                                Map<String, String> map = c20334514ai2.LJIIZILJ;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                                if (map != null) {
                                    try {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.sy.v4.presistence.con23.ExtraConverter", "converterStatus", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                                if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                                    supportSQLiteStatement.bindNull(18);
                                } else {
                                    supportSQLiteStatement.bindString(18, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                }
                            }
                        };
                        this.LIZJ = new EntityInsertionAdapter<C20333714aa>(this) { // from class: X.14bF
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `t_snapshot` (`sync_id`,`business`,`uid`,`did`,`cursor`,`data`,`notified`,`bucket`,`data_type`,`publish_ts`,`receive_ts`,`consume_type`,`patch_cnt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20333714aa c20333714aa) {
                                int value;
                                C20333714aa c20333714aa2 = c20333714aa;
                                String str = c20333714aa2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c20333714aa2.LIZIZ);
                                String str2 = c20333714aa2.LIZJ;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(3);
                                } else {
                                    supportSQLiteStatement.bindString(3, str2);
                                }
                                String str3 = c20333714aa2.LIZLLL;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str3);
                                }
                                supportSQLiteStatement.bindLong(5, c20333714aa2.LJ);
                                byte[] bArr = c20333714aa2.LJFF;
                                if (bArr == null) {
                                    supportSQLiteStatement.bindNull(6);
                                } else {
                                    supportSQLiteStatement.bindBlob(6, bArr);
                                }
                                supportSQLiteStatement.bindLong(7, c20333714aa2.LJI);
                                supportSQLiteStatement.bindLong(8, C20340014bb.LIZ(c20333714aa2.LJII));
                                DataType dataType = c20333714aa2.LJIIIIZZ;
                                if (dataType == null) {
                                    value = DataType.ORIGIN.getValue();
                                } else {
                                    value = dataType.getValue();
                                }
                                supportSQLiteStatement.bindLong(9, value);
                                supportSQLiteStatement.bindLong(10, c20333714aa2.LJIIIZ);
                                supportSQLiteStatement.bindLong(11, c20333714aa2.LJIIJ);
                                supportSQLiteStatement.bindLong(12, c20333714aa2.LJIIJJI.getValue());
                                supportSQLiteStatement.bindLong(13, c20333714aa2.LJIIL);
                            }
                        };
                        this.LIZLLL = new EntityDeletionOrUpdateAdapter<C20334514ai>(this) { // from class: X.14bQ
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `t_synclog` WHERE `sync_id` = ? AND `sync_cursor` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334514ai c20334514ai) {
                                C20334514ai c20334514ai2 = c20334514ai;
                                String str = c20334514ai2.LIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(1);
                                } else {
                                    supportSQLiteStatement.bindString(1, str);
                                }
                                supportSQLiteStatement.bindLong(2, c20334514ai2.LIZLLL);
                            }
                        };
                        this.LJ = new SharedSQLiteStatement(this) { // from class: X.14bY
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM t_synclog WHERE sync_id = ?";
                            }
                        };
                        this.LJFF = new SharedSQLiteStatement(this) { // from class: X.14bZ
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM t_snapshot WHERE sync_id = ?";
                            }
                        };
                        this.LJI = new SharedSQLiteStatement(this) { // from class: X.14ba
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM t_synclog WHERE expire_ts < ?";
                            }
                        };
                    }

                    @Override // X.InterfaceC20337014b7
                    public final void LIZIZ(ArrayList<C20334514ai> arrayList) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((Iterable) arrayList);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337014b7
                    public final void LIZJ(String str) {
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

                    @Override // X.InterfaceC20337014b7
                    public final long LIZLLL(C20333714aa c20333714aa) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c20333714aa);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337014b7
                    public final void LJFF(long j) {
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

                    @Override // X.InterfaceC20337014b7
                    public final void LJIIIIZZ(String str) {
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

                    @Override // X.InterfaceC20337014b7
                    public final void LJIIIZ(C20333714aa c20333714aa) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((C20337814bF) c20333714aa);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337014b7
                    public final int delete(List<? extends C20334514ai> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int iHandleMultiple = handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                            return iHandleMultiple;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337014b7
                    public final List<C20333714aa> LIZ(int i, int i2) throws Throwable {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_snapshot WHERE notified < cursor ORDER BY sync_id,business LIMIT ? offset ?", 2);
                        roomSQLiteQueryAcquire.bindLong(1, i);
                        roomSQLiteQueryAcquire.bindLong(2, i2);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cursor");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "notified");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data_type");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_ts");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "receive_ts");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_type");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "patch_cnt");
                            try {
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    C20333714aa c20333714aa = new C20333714aa();
                                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                                        c20333714aa.LIZ = null;
                                    } else {
                                        c20333714aa.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                    }
                                    c20333714aa.LIZIZ = cursorQuery.getLong(columnIndexOrThrow2);
                                    if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                        c20333714aa.LIZJ = null;
                                    } else {
                                        c20333714aa.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                        c20333714aa.LIZLLL = null;
                                    } else {
                                        c20333714aa.LIZLLL = cursorQuery.getString(columnIndexOrThrow4);
                                    }
                                    c20333714aa.LJ = cursorQuery.getLong(columnIndexOrThrow5);
                                    if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                        c20333714aa.LJFF = null;
                                    } else {
                                        c20333714aa.LJFF = cursorQuery.getBlob(columnIndexOrThrow6);
                                    }
                                    c20333714aa.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                    c20333714aa.LJII = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow8));
                                    c20333714aa.LJIIIIZZ = C20336014ax.LIZ(cursorQuery.getInt(columnIndexOrThrow9));
                                    c20333714aa.LJIIIZ = cursorQuery.getLong(columnIndexOrThrow10);
                                    c20333714aa.LJIIJ = cursorQuery.getLong(columnIndexOrThrow11);
                                    c20333714aa.LJIIJJI = C20340114bc.LIZ(cursorQuery.getInt(columnIndexOrThrow12));
                                    c20333714aa.LJIIL = cursorQuery.getInt(columnIndexOrThrow13);
                                    arrayList.add(c20333714aa);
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

                    @Override // X.InterfaceC20337014b7
                    public final C20333714aa LJ(long j, String str) {
                        C20333714aa c20333714aa;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_snapshot WHERE sync_id = ? AND business = ? ", 2);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        roomSQLiteQueryAcquire.bindLong(2, j);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cursor");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "notified");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data_type");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_ts");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "receive_ts");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_type");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "patch_cnt");
                            if (cursorQuery.moveToFirst()) {
                                c20333714aa = new C20333714aa();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    c20333714aa.LIZ = null;
                                } else {
                                    c20333714aa.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                }
                                c20333714aa.LIZIZ = cursorQuery.getLong(columnIndexOrThrow2);
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    c20333714aa.LIZJ = null;
                                } else {
                                    c20333714aa.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    c20333714aa.LIZLLL = null;
                                } else {
                                    c20333714aa.LIZLLL = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                c20333714aa.LJ = cursorQuery.getLong(columnIndexOrThrow5);
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    c20333714aa.LJFF = null;
                                } else {
                                    c20333714aa.LJFF = cursorQuery.getBlob(columnIndexOrThrow6);
                                }
                                c20333714aa.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                c20333714aa.LJII = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow8));
                                c20333714aa.LJIIIIZZ = C20336014ax.LIZ(cursorQuery.getInt(columnIndexOrThrow9));
                                c20333714aa.LJIIIZ = cursorQuery.getLong(columnIndexOrThrow10);
                                c20333714aa.LJIIJ = cursorQuery.getLong(columnIndexOrThrow11);
                                c20333714aa.LJIIJJI = C20340114bc.LIZ(cursorQuery.getInt(columnIndexOrThrow12));
                                c20333714aa.LJIIL = cursorQuery.getInt(columnIndexOrThrow13);
                            } else {
                                c20333714aa = null;
                            }
                            return c20333714aa;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC20337014b7
                    public final List<C20334514ai> LJI(long j, int i, ConsumeType consumeType, int i2, long j2) throws Throwable {
                        int columnIndexOrThrow;
                        int columnIndexOrThrow2;
                        int columnIndexOrThrow3;
                        int columnIndexOrThrow4;
                        int columnIndexOrThrow5;
                        int columnIndexOrThrow6;
                        int columnIndexOrThrow7;
                        int columnIndexOrThrow8;
                        int columnIndexOrThrow9;
                        int columnIndexOrThrow10;
                        int columnIndexOrThrow11;
                        int columnIndexOrThrow12;
                        int columnIndexOrThrow13;
                        int columnIndexOrThrow14;
                        String string;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_synclog WHERE business = ? AND consume_type = ? AND expire_ts >= ? ORDER BY sync_cursor ASC limit ? offset ?", 5);
                        roomSQLiteQueryAcquire.bindLong(1, j);
                        roomSQLiteQueryAcquire.bindLong(2, consumeType.getValue());
                        roomSQLiteQueryAcquire.bindLong(3, j2);
                        roomSQLiteQueryAcquire.bindLong(4, i);
                        roomSQLiteQueryAcquire.bindLong(5, i2);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_cursor");
                            columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
                            columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_type");
                            columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data_type");
                            columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_ts");
                            columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "receive_ts");
                            columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "req_id");
                            columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "topic_type");
                        } catch (Throwable th) {
                            th = th;
                        }
                        try {
                            int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_status");
                            int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expire_ts");
                            int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_ctrl");
                            int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_EXTRA);
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C20334514ai c20334514ai = new C20334514ai();
                                if (cursorQuery.isNull(columnIndexOrThrow)) {
                                    c20334514ai.LIZ = null;
                                } else {
                                    c20334514ai.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    c20334514ai.LIZIZ = null;
                                } else {
                                    c20334514ai.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                    c20334514ai.LIZJ = null;
                                } else {
                                    c20334514ai.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                }
                                c20334514ai.LIZLLL = cursorQuery.getLong(columnIndexOrThrow4);
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    c20334514ai.LJ = null;
                                } else {
                                    c20334514ai.LJ = cursorQuery.getBlob(columnIndexOrThrow5);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                    c20334514ai.LJFF = null;
                                } else {
                                    c20334514ai.LJFF = cursorQuery.getString(columnIndexOrThrow6);
                                }
                                c20334514ai.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                c20334514ai.LJII = C20340114bc.LIZ(cursorQuery.getInt(columnIndexOrThrow8));
                                c20334514ai.LJIIIIZZ = C20336014ax.LIZ(cursorQuery.getInt(columnIndexOrThrow9));
                                c20334514ai.LJIIIZ = cursorQuery.getLong(columnIndexOrThrow10);
                                c20334514ai.LJIIJ = cursorQuery.getLong(columnIndexOrThrow11);
                                c20334514ai.LJIIJJI = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow12));
                                if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                    c20334514ai.LJIIL = null;
                                } else {
                                    c20334514ai.LJIIL = cursorQuery.getString(columnIndexOrThrow13);
                                }
                                c20334514ai.LJIILIIL = C20336214az.LIZIZ(cursorQuery.getInt(columnIndexOrThrow14));
                                PacketStatus packetStatusFromValue = PacketStatus.fromValue(cursorQuery.getInt(columnIndexOrThrow15));
                                if (packetStatusFromValue == null) {
                                    packetStatusFromValue = PacketStatus.Full;
                                }
                                c20334514ai.LJIILJJIL = packetStatusFromValue;
                                c20334514ai.LJIILL = cursorQuery.getLong(columnIndexOrThrow16);
                                PacketCtrl packetCtrlFromValue = PacketCtrl.fromValue(cursorQuery.getInt(columnIndexOrThrow17));
                                if (packetCtrlFromValue == null) {
                                    packetCtrlFromValue = PacketCtrl.Noop;
                                }
                                c20334514ai.LJIILLIIL = packetCtrlFromValue;
                                if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                    string = null;
                                } else {
                                    string = cursorQuery.getString(columnIndexOrThrow18);
                                }
                                c20334514ai.LJIIZILJ = C450801iR.LIZ(string);
                                arrayList.add(c20334514ai);
                            }
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                            return arrayList;
                        } catch (Throwable th2) {
                            th = th2;
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                            throw th;
                        }
                    }

                    @Override // X.InterfaceC20337014b7
                    public final List<C20334514ai> LJII(Set<Long> set, PacketStatus packetStatus, int i, int i2, long j) throws Throwable {
                        int value;
                        String string;
                        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
                        sbNewStringBuilder.append("SELECT * FROM t_synclog WHERE sync_id in (");
                        int size = set.size();
                        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
                        sbNewStringBuilder.append(") AND packet_status =");
                        sbNewStringBuilder.append("?");
                        sbNewStringBuilder.append(" AND expire_ts >= (");
                        sbNewStringBuilder.append("?");
                        sbNewStringBuilder.append(") ORDER BY sync_id, business, sync_cursor ASC LIMIT ");
                        sbNewStringBuilder.append("?");
                        sbNewStringBuilder.append(" offset ");
                        sbNewStringBuilder.append("?");
                        int i3 = size + 4;
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), i3);
                        int i4 = 1;
                        for (Long l : set) {
                            if (l == null) {
                                roomSQLiteQueryAcquire.bindNull(i4);
                            } else {
                                roomSQLiteQueryAcquire.bindLong(i4, l.longValue());
                            }
                            i4++;
                        }
                        int i5 = size + 1;
                        if (packetStatus == null) {
                            value = PacketStatus.Full.getValue();
                        } else {
                            value = packetStatus.getValue();
                        }
                        roomSQLiteQueryAcquire.bindLong(i5, value);
                        roomSQLiteQueryAcquire.bindLong(size + 2, j);
                        roomSQLiteQueryAcquire.bindLong(size + 3, i);
                        roomSQLiteQueryAcquire.bindLong(i3, i2);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_cursor");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "consume_type");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data_type");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "publish_ts");
                            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "receive_ts");
                            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "req_id");
                            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "topic_type");
                            try {
                                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_status");
                                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "expire_ts");
                                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "packet_ctrl");
                                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, MiPushMessage.KEY_EXTRA);
                                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                                while (cursorQuery.moveToNext()) {
                                    C20334514ai c20334514ai = new C20334514ai();
                                    if (cursorQuery.isNull(columnIndexOrThrow)) {
                                        c20334514ai.LIZ = null;
                                    } else {
                                        c20334514ai.LIZ = cursorQuery.getString(columnIndexOrThrow);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                        c20334514ai.LIZIZ = null;
                                    } else {
                                        c20334514ai.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow3)) {
                                        c20334514ai.LIZJ = null;
                                    } else {
                                        c20334514ai.LIZJ = cursorQuery.getString(columnIndexOrThrow3);
                                    }
                                    c20334514ai.LIZLLL = cursorQuery.getLong(columnIndexOrThrow4);
                                    if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                        c20334514ai.LJ = null;
                                    } else {
                                        c20334514ai.LJ = cursorQuery.getBlob(columnIndexOrThrow5);
                                    }
                                    if (cursorQuery.isNull(columnIndexOrThrow6)) {
                                        c20334514ai.LJFF = null;
                                    } else {
                                        c20334514ai.LJFF = cursorQuery.getString(columnIndexOrThrow6);
                                    }
                                    c20334514ai.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                    c20334514ai.LJII = C20340114bc.LIZ(cursorQuery.getInt(columnIndexOrThrow8));
                                    c20334514ai.LJIIIIZZ = C20336014ax.LIZ(cursorQuery.getInt(columnIndexOrThrow9));
                                    c20334514ai.LJIIIZ = cursorQuery.getLong(columnIndexOrThrow10);
                                    c20334514ai.LJIIJ = cursorQuery.getLong(columnIndexOrThrow11);
                                    c20334514ai.LJIIJJI = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow12));
                                    if (cursorQuery.isNull(columnIndexOrThrow13)) {
                                        c20334514ai.LJIIL = null;
                                    } else {
                                        c20334514ai.LJIIL = cursorQuery.getString(columnIndexOrThrow13);
                                    }
                                    c20334514ai.LJIILIIL = C20336214az.LIZIZ(cursorQuery.getInt(columnIndexOrThrow14));
                                    PacketStatus packetStatusFromValue = PacketStatus.fromValue(cursorQuery.getInt(columnIndexOrThrow15));
                                    if (packetStatusFromValue == null) {
                                        packetStatusFromValue = PacketStatus.Full;
                                    }
                                    c20334514ai.LJIILJJIL = packetStatusFromValue;
                                    c20334514ai.LJIILL = cursorQuery.getLong(columnIndexOrThrow16);
                                    PacketCtrl packetCtrlFromValue = PacketCtrl.fromValue(cursorQuery.getInt(columnIndexOrThrow17));
                                    if (packetCtrlFromValue == null) {
                                        packetCtrlFromValue = PacketCtrl.Noop;
                                    }
                                    c20334514ai.LJIILLIIL = packetCtrlFromValue;
                                    if (cursorQuery.isNull(columnIndexOrThrow18)) {
                                        string = null;
                                    } else {
                                        string = cursorQuery.getString(columnIndexOrThrow18);
                                    }
                                    c20334514ai.LJIIZILJ = C450801iR.LIZ(string);
                                    arrayList.add(c20334514ai);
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
                };
            }
            c20338514bM = this.LIZIZ;
        }
        return c20338514bM;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.14bO] */
    @Override // com.bytedance.sync.v4.presistence.AppDatabaseV4
    public final InterfaceC20337214b9 LJFF() {
        C20338714bO c20338714bO;
        if (this.LIZJ != null) {
            return this.LIZJ;
        }
        synchronized (this) {
            if (this.LIZJ == null) {
                this.LIZJ = new InterfaceC20337214b9(this) { // from class: X.14bO
                    public final RoomDatabase LIZ;
                    public final C20337914bG LIZIZ;
                    public final C20338014bH LIZJ;
                    public final C20339014bR LIZLLL;
                    public final C20338214bJ LJ;
                    public final C20339114bS LJFF;
                    public final C20339214bT LJI;

                    @Override // X.InterfaceC20337214b9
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

                    /* JADX WARN: Type inference failed for: r0v0, types: [X.14bG] */
                    /* JADX WARN: Type inference failed for: r0v1, types: [X.14bH] */
                    /* JADX WARN: Type inference failed for: r0v2, types: [X.14bR] */
                    /* JADX WARN: Type inference failed for: r0v3, types: [X.14bJ] */
                    /* JADX WARN: Type inference failed for: r0v4, types: [X.14bS] */
                    /* JADX WARN: Type inference failed for: r0v5, types: [X.14bT] */
                    {
                        this.LIZ = this;
                        this.LIZIZ = new EntityInsertionAdapter<C20334714ak>(this) { // from class: X.14bG
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR ABORT INTO `t_report_synclog` (`id`,`sync_id`,`business`,`did`,`uid`,`bucket`,`cursor`,`data`,`md5`,`msg_id`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334714ak c20334714ak) {
                                C20334714ak c20334714ak2 = c20334714ak;
                                supportSQLiteStatement.bindLong(1, c20334714ak2.LIZ);
                                String str = c20334714ak2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                supportSQLiteStatement.bindLong(3, c20334714ak2.LIZJ);
                                String str2 = c20334714ak2.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str2);
                                }
                                String str3 = c20334714ak2.LJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str3);
                                }
                                supportSQLiteStatement.bindLong(6, C20340014bb.LIZ(c20334714ak2.LJFF));
                                supportSQLiteStatement.bindLong(7, c20334714ak2.LJI);
                                byte[] bArr = c20334714ak2.LJII;
                                if (bArr == null) {
                                    supportSQLiteStatement.bindNull(8);
                                } else {
                                    supportSQLiteStatement.bindBlob(8, bArr);
                                }
                                String str4 = c20334714ak2.LJIIIIZZ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, str4);
                                }
                                String str5 = c20334714ak2.LJIIIZ;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str5);
                                }
                            }
                        };
                        this.LIZJ = new EntityInsertionAdapter<C20334714ak>(this) { // from class: X.14bH
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "INSERT OR REPLACE INTO `t_report_synclog` (`id`,`sync_id`,`business`,`did`,`uid`,`bucket`,`cursor`,`data`,`md5`,`msg_id`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
                            }

                            @Override // androidx.room.EntityInsertionAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334714ak c20334714ak) {
                                C20334714ak c20334714ak2 = c20334714ak;
                                supportSQLiteStatement.bindLong(1, c20334714ak2.LIZ);
                                String str = c20334714ak2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                supportSQLiteStatement.bindLong(3, c20334714ak2.LIZJ);
                                String str2 = c20334714ak2.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str2);
                                }
                                String str3 = c20334714ak2.LJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str3);
                                }
                                supportSQLiteStatement.bindLong(6, C20340014bb.LIZ(c20334714ak2.LJFF));
                                supportSQLiteStatement.bindLong(7, c20334714ak2.LJI);
                                byte[] bArr = c20334714ak2.LJII;
                                if (bArr == null) {
                                    supportSQLiteStatement.bindNull(8);
                                } else {
                                    supportSQLiteStatement.bindBlob(8, bArr);
                                }
                                String str4 = c20334714ak2.LJIIIIZZ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, str4);
                                }
                                String str5 = c20334714ak2.LJIIIZ;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str5);
                                }
                            }
                        };
                        this.LIZLLL = new EntityDeletionOrUpdateAdapter<C20334714ak>(this) { // from class: X.14bR
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM `t_report_synclog` WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334714ak c20334714ak) {
                                supportSQLiteStatement.bindLong(1, c20334714ak.LIZ);
                            }
                        };
                        this.LJ = new EntityDeletionOrUpdateAdapter<C20334714ak>(this) { // from class: X.14bJ
                            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "UPDATE OR REPLACE `t_report_synclog` SET `id` = ?,`sync_id` = ?,`business` = ?,`did` = ?,`uid` = ?,`bucket` = ?,`cursor` = ?,`data` = ?,`md5` = ?,`msg_id` = ? WHERE `id` = ?";
                            }

                            @Override // androidx.room.EntityDeletionOrUpdateAdapter
                            public final void bind(SupportSQLiteStatement supportSQLiteStatement, C20334714ak c20334714ak) {
                                C20334714ak c20334714ak2 = c20334714ak;
                                supportSQLiteStatement.bindLong(1, c20334714ak2.LIZ);
                                String str = c20334714ak2.LIZIZ;
                                if (str == null) {
                                    supportSQLiteStatement.bindNull(2);
                                } else {
                                    supportSQLiteStatement.bindString(2, str);
                                }
                                supportSQLiteStatement.bindLong(3, c20334714ak2.LIZJ);
                                String str2 = c20334714ak2.LIZLLL;
                                if (str2 == null) {
                                    supportSQLiteStatement.bindNull(4);
                                } else {
                                    supportSQLiteStatement.bindString(4, str2);
                                }
                                String str3 = c20334714ak2.LJ;
                                if (str3 == null) {
                                    supportSQLiteStatement.bindNull(5);
                                } else {
                                    supportSQLiteStatement.bindString(5, str3);
                                }
                                supportSQLiteStatement.bindLong(6, C20340014bb.LIZ(c20334714ak2.LJFF));
                                supportSQLiteStatement.bindLong(7, c20334714ak2.LJI);
                                byte[] bArr = c20334714ak2.LJII;
                                if (bArr == null) {
                                    supportSQLiteStatement.bindNull(8);
                                } else {
                                    supportSQLiteStatement.bindBlob(8, bArr);
                                }
                                String str4 = c20334714ak2.LJIIIIZZ;
                                if (str4 == null) {
                                    supportSQLiteStatement.bindNull(9);
                                } else {
                                    supportSQLiteStatement.bindString(9, str4);
                                }
                                String str5 = c20334714ak2.LJIIIZ;
                                if (str5 == null) {
                                    supportSQLiteStatement.bindNull(10);
                                } else {
                                    supportSQLiteStatement.bindString(10, str5);
                                }
                                supportSQLiteStatement.bindLong(11, c20334714ak2.LIZ);
                            }
                        };
                        this.LJFF = new SharedSQLiteStatement(this) { // from class: X.14bS
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM t_report_synclog WHERE t_report_synclog.business not in (SELECT distinct id from t_business) ";
                            }
                        };
                        this.LJI = new SharedSQLiteStatement(this) { // from class: X.14bT
                            @Override // androidx.room.SharedSQLiteStatement
                            public final String createQuery() {
                                return "DELETE FROM t_report_synclog WHERE sync_id = ? AND cursor > 0 AND cursor <=?";
                            }
                        };
                    }

                    @Override // X.InterfaceC20337214b9
                    public final int LJIIIIZZ(List<? extends C20334714ak> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int iHandleMultiple = handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                            return iHandleMultiple;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337214b9
                    public final long LJIIJ(C20334714ak c20334714ak) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            long jInsertAndReturnId = insertAndReturnId(c20334714ak);
                            this.LIZ.setTransactionSuccessful();
                            return jInsertAndReturnId;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337214b9
                    public final void insert(List<? extends C20334714ak> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            insert((Iterable) list);
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337214b9
                    public final int update(List<? extends C20334714ak> list) {
                        this.LIZ.assertNotSuspendingTransaction();
                        this.LIZ.beginTransaction();
                        try {
                            int iHandleMultiple = handleMultiple(list);
                            this.LIZ.setTransactionSuccessful();
                            return iHandleMultiple;
                        } finally {
                            this.LIZ.endTransaction();
                        }
                    }

                    @Override // X.InterfaceC20337214b9
                    public final void LJI(long j, long j2) {
                        this.LIZ.assertNotSuspendingTransaction();
                        SupportSQLiteStatement supportSQLiteStatementAcquire = acquire();
                        supportSQLiteStatementAcquire.bindLong(1, j);
                        supportSQLiteStatementAcquire.bindLong(2, j2);
                        this.LIZ.beginTransaction();
                        try {
                            supportSQLiteStatementAcquire.executeUpdateDelete();
                            this.LIZ.setTransactionSuccessful();
                        } finally {
                            this.LIZ.endTransaction();
                            release(supportSQLiteStatementAcquire);
                        }
                    }

                    @Override // X.InterfaceC20337214b9
                    public final List LJII(int i, String str) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_report_synclog WHERE cursor > 0 and sync_id=? ORDER BY cursor ASC LIMIT ?", 2);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        roomSQLiteQueryAcquire.bindLong(2, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cursor");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C20334714ak c20334714ak = new C20334714ak();
                                c20334714ak.LIZ = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    c20334714ak.LIZIZ = null;
                                } else {
                                    c20334714ak.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                c20334714ak.LIZJ = cursorQuery.getLong(columnIndexOrThrow3);
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    c20334714ak.LIZLLL = null;
                                } else {
                                    c20334714ak.LIZLLL = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    c20334714ak.LJ = null;
                                } else {
                                    c20334714ak.LJ = cursorQuery.getString(columnIndexOrThrow5);
                                }
                                c20334714ak.LJFF = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow6));
                                c20334714ak.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                if (cursorQuery.isNull(columnIndexOrThrow8)) {
                                    c20334714ak.LJII = null;
                                } else {
                                    c20334714ak.LJII = cursorQuery.getBlob(columnIndexOrThrow8);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                    c20334714ak.LJIIIIZZ = null;
                                } else {
                                    c20334714ak.LJIIIIZZ = cursorQuery.getString(columnIndexOrThrow9);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                    c20334714ak.LJIIIZ = null;
                                } else {
                                    c20334714ak.LJIIIZ = cursorQuery.getString(columnIndexOrThrow10);
                                }
                                arrayList.add(c20334714ak);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC20337214b9
                    public final List<C20334714ak> LJIIIZ(Bucket bucket, String str, int i) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_report_synclog WHERE cursor <= 0 and did = ? and business in (SELECT distinct id from t_business where bucket=?) ORDER BY id ASC LIMIT ?", 3);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        roomSQLiteQueryAcquire.bindLong(2, C20340014bb.LIZ(bucket));
                        roomSQLiteQueryAcquire.bindLong(3, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cursor");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C20334714ak c20334714ak = new C20334714ak();
                                c20334714ak.LIZ = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    c20334714ak.LIZIZ = null;
                                } else {
                                    c20334714ak.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                c20334714ak.LIZJ = cursorQuery.getLong(columnIndexOrThrow3);
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    c20334714ak.LIZLLL = null;
                                } else {
                                    c20334714ak.LIZLLL = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    c20334714ak.LJ = null;
                                } else {
                                    c20334714ak.LJ = cursorQuery.getString(columnIndexOrThrow5);
                                }
                                c20334714ak.LJFF = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow6));
                                c20334714ak.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                if (cursorQuery.isNull(columnIndexOrThrow8)) {
                                    c20334714ak.LJII = null;
                                } else {
                                    c20334714ak.LJII = cursorQuery.getBlob(columnIndexOrThrow8);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                    c20334714ak.LJIIIIZZ = null;
                                } else {
                                    c20334714ak.LJIIIIZZ = cursorQuery.getString(columnIndexOrThrow9);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                    c20334714ak.LJIIIZ = null;
                                } else {
                                    c20334714ak.LJIIIZ = cursorQuery.getString(columnIndexOrThrow10);
                                }
                                arrayList.add(c20334714ak);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }

                    @Override // X.InterfaceC20337214b9
                    public final List<C20334714ak> LJIIJJI(Bucket bucket, String str, String str2, int i) {
                        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM t_report_synclog WHERE cursor <= 0 and did = ? and uid = ? and business in (SELECT distinct id from t_business where bucket=?) ORDER BY id ASC LIMIT ?", 4);
                        if (str == null) {
                            roomSQLiteQueryAcquire.bindNull(1);
                        } else {
                            roomSQLiteQueryAcquire.bindString(1, str);
                        }
                        if (str2 == null) {
                            roomSQLiteQueryAcquire.bindNull(2);
                        } else {
                            roomSQLiteQueryAcquire.bindString(2, str2);
                        }
                        roomSQLiteQueryAcquire.bindLong(3, C20340014bb.LIZ(bucket));
                        roomSQLiteQueryAcquire.bindLong(4, i);
                        this.LIZ.assertNotSuspendingTransaction();
                        Cursor cursorQuery = DBUtil.query(this.LIZ, roomSQLiteQueryAcquire, false, null);
                        try {
                            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
                            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "sync_id");
                            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "business");
                            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "did");
                            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
                            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bucket");
                            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "cursor");
                            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
                            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "md5");
                            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "msg_id");
                            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                            while (cursorQuery.moveToNext()) {
                                C20334714ak c20334714ak = new C20334714ak();
                                c20334714ak.LIZ = cursorQuery.getLong(columnIndexOrThrow);
                                if (cursorQuery.isNull(columnIndexOrThrow2)) {
                                    c20334714ak.LIZIZ = null;
                                } else {
                                    c20334714ak.LIZIZ = cursorQuery.getString(columnIndexOrThrow2);
                                }
                                c20334714ak.LIZJ = cursorQuery.getLong(columnIndexOrThrow3);
                                if (cursorQuery.isNull(columnIndexOrThrow4)) {
                                    c20334714ak.LIZLLL = null;
                                } else {
                                    c20334714ak.LIZLLL = cursorQuery.getString(columnIndexOrThrow4);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow5)) {
                                    c20334714ak.LJ = null;
                                } else {
                                    c20334714ak.LJ = cursorQuery.getString(columnIndexOrThrow5);
                                }
                                c20334714ak.LJFF = C20340014bb.LIZIZ(cursorQuery.getInt(columnIndexOrThrow6));
                                c20334714ak.LJI = cursorQuery.getLong(columnIndexOrThrow7);
                                if (cursorQuery.isNull(columnIndexOrThrow8)) {
                                    c20334714ak.LJII = null;
                                } else {
                                    c20334714ak.LJII = cursorQuery.getBlob(columnIndexOrThrow8);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow9)) {
                                    c20334714ak.LJIIIIZZ = null;
                                } else {
                                    c20334714ak.LJIIIIZZ = cursorQuery.getString(columnIndexOrThrow9);
                                }
                                if (cursorQuery.isNull(columnIndexOrThrow10)) {
                                    c20334714ak.LJIIIZ = null;
                                } else {
                                    c20334714ak.LJIIIZ = cursorQuery.getString(columnIndexOrThrow10);
                                }
                                arrayList.add(c20334714ak);
                            }
                            return arrayList;
                        } finally {
                            cursorQuery.close();
                            roomSQLiteQueryAcquire.release();
                        }
                    }
                };
            }
            c20338714bO = this.LIZJ;
        }
        return c20338714bO;
    }

    @Override // androidx.room.RoomDatabase
    public final InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "t_business", "t_report_synclog", "t_sync_cursor", "t_synclog", "t_snapshot", "t_history_synclog");
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(InterfaceC20337114b8.class, Collections.emptyList());
        map.put(InterfaceC20337014b7.class, Collections.emptyList());
        map.put(InterfaceC20337214b9.class, Collections.emptyList());
        map.put(InterfaceC20332914aS.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public final void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `t_business`");
            writableDatabase.execSQL("DELETE FROM `t_report_synclog`");
            writableDatabase.execSQL("DELETE FROM `t_sync_cursor`");
            writableDatabase.execSQL("DELETE FROM `t_synclog`");
            writableDatabase.execSQL("DELETE FROM `t_snapshot`");
            writableDatabase.execSQL("DELETE FROM `t_history_synclog`");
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
        RoomOpenHelper roomOpenHelper = new RoomOpenHelper(databaseConfiguration, new RoomOpenHelper.Delegate() { // from class: X.0wUZ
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
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `t_business` (`id` INTEGER NOT NULL, `consume_type` INTEGER, `bucket` INTEGER, PRIMARY KEY(`id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `t_report_synclog` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `sync_id` TEXT, `business` INTEGER NOT NULL, `did` TEXT, `uid` TEXT, `bucket` INTEGER, `cursor` INTEGER NOT NULL, `data` BLOB, `md5` TEXT, `msg_id` TEXT)");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `t_sync_cursor` (`sync_id` TEXT NOT NULL, `did` TEXT, `uid` TEXT, `topic_type` INTEGER, `bucket` INTEGER, `recv_cursor` INTEGER NOT NULL, `report_cursor` INTEGER NOT NULL, PRIMARY KEY(`sync_id`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `t_synclog` (`sync_id` TEXT NOT NULL, `did` TEXT, `uid` TEXT, `sync_cursor` INTEGER NOT NULL, `data` BLOB, `md5` TEXT, `business` INTEGER NOT NULL, `consume_type` INTEGER, `data_type` INTEGER, `publish_ts` INTEGER NOT NULL, `receive_ts` INTEGER NOT NULL, `bucket` INTEGER, `req_id` TEXT, `topic_type` INTEGER NOT NULL, `packet_status` INTEGER NOT NULL, `expire_ts` INTEGER NOT NULL, `packet_ctrl` INTEGER NOT NULL, `extra` TEXT, PRIMARY KEY(`sync_id`, `sync_cursor`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `t_snapshot` (`sync_id` TEXT NOT NULL, `business` INTEGER NOT NULL, `uid` TEXT, `did` TEXT, `cursor` INTEGER NOT NULL, `data` BLOB, `notified` INTEGER NOT NULL, `bucket` INTEGER, `data_type` INTEGER, `publish_ts` INTEGER NOT NULL, `receive_ts` INTEGER NOT NULL, `consume_type` INTEGER, `patch_cnt` INTEGER NOT NULL, PRIMARY KEY(`sync_id`, `business`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `t_history_synclog` (`sync_id` TEXT NOT NULL, `did` TEXT, `uid` TEXT, `sync_cursor` INTEGER NOT NULL, `data` BLOB, `md5` TEXT, `business` INTEGER NOT NULL, `consume_type` INTEGER, `data_type` INTEGER, `publish_ts` INTEGER NOT NULL, `receive_ts` INTEGER NOT NULL, `bucket` INTEGER, `req_id` TEXT, `topic_type` INTEGER, `packet_status` INTEGER, `expire_ts` INTEGER NOT NULL, `packet_ctrl` INTEGER NOT NULL, `extra` TEXT, PRIMARY KEY(`sync_id`, `sync_cursor`))");
                supportSQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                supportSQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '6d03e4e34642405367b0801527728f44')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public final void dropAllTables(SupportSQLiteDatabase supportSQLiteDatabase) {
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `t_business`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `t_report_synclog`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `t_sync_cursor`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `t_synclog`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `t_snapshot`");
                supportSQLiteDatabase.execSQL("DROP TABLE IF EXISTS `t_history_synclog`");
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
                HashMap map = new HashMap(3);
                map.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map.put("consume_type", new TableInfo.Column("consume_type", "INTEGER", false, 0, null, 1));
                map.put("bucket", new TableInfo.Column("bucket", "INTEGER", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("t_business", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(supportSQLiteDatabase, "t_business");
                if (!tableInfo.equals(tableInfo2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("t_business(com.bytedance.sync.v4.presistence.table.Business).\n Expected:\n");
                    sb.append(tableInfo);
                    sb.append("\n Found:\n");
                    sb.append(tableInfo2);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb));
                }
                HashMap map2 = new HashMap(10);
                map2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                map2.put("sync_id", new TableInfo.Column("sync_id", "TEXT", false, 0, null, 1));
                map2.put("business", new TableInfo.Column("business", "INTEGER", true, 0, null, 1));
                map2.put("did", new TableInfo.Column("did", "TEXT", false, 0, null, 1));
                map2.put("uid", new TableInfo.Column("uid", "TEXT", false, 0, null, 1));
                map2.put("bucket", new TableInfo.Column("bucket", "INTEGER", false, 0, null, 1));
                map2.put("cursor", new TableInfo.Column("cursor", "INTEGER", true, 0, null, 1));
                map2.put("data", new TableInfo.Column("data", "BLOB", false, 0, null, 1));
                map2.put("md5", new TableInfo.Column("md5", "TEXT", false, 0, null, 1));
                map2.put("msg_id", new TableInfo.Column("msg_id", "TEXT", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("t_report_synclog", map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(supportSQLiteDatabase, "t_report_synclog");
                if (!tableInfo3.equals(tableInfo4)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("t_report_synclog(com.bytedance.sync.v4.presistence.table.UploadItemV4).\n Expected:\n");
                    sb2.append(tableInfo3);
                    sb2.append("\n Found:\n");
                    sb2.append(tableInfo4);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb2));
                }
                HashMap map3 = new HashMap(7);
                map3.put("sync_id", new TableInfo.Column("sync_id", "TEXT", true, 1, null, 1));
                map3.put("did", new TableInfo.Column("did", "TEXT", false, 0, null, 1));
                map3.put("uid", new TableInfo.Column("uid", "TEXT", false, 0, null, 1));
                map3.put("topic_type", new TableInfo.Column("topic_type", "INTEGER", false, 0, null, 1));
                map3.put("bucket", new TableInfo.Column("bucket", "INTEGER", false, 0, null, 1));
                map3.put("recv_cursor", new TableInfo.Column("recv_cursor", "INTEGER", true, 0, null, 1));
                map3.put("report_cursor", new TableInfo.Column("report_cursor", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("t_sync_cursor", map3, new HashSet(0), new HashSet(0));
                TableInfo tableInfo6 = TableInfo.read(supportSQLiteDatabase, "t_sync_cursor");
                if (!tableInfo5.equals(tableInfo6)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("t_sync_cursor(com.bytedance.sync.v4.presistence.table.SyncCursor).\n Expected:\n");
                    sb3.append(tableInfo5);
                    sb3.append("\n Found:\n");
                    sb3.append(tableInfo6);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb3));
                }
                HashMap map4 = new HashMap(18);
                map4.put("sync_id", new TableInfo.Column("sync_id", "TEXT", true, 1, null, 1));
                map4.put("did", new TableInfo.Column("did", "TEXT", false, 0, null, 1));
                map4.put("uid", new TableInfo.Column("uid", "TEXT", false, 0, null, 1));
                map4.put("sync_cursor", new TableInfo.Column("sync_cursor", "INTEGER", true, 2, null, 1));
                map4.put("data", new TableInfo.Column("data", "BLOB", false, 0, null, 1));
                map4.put("md5", new TableInfo.Column("md5", "TEXT", false, 0, null, 1));
                map4.put("business", new TableInfo.Column("business", "INTEGER", true, 0, null, 1));
                map4.put("consume_type", new TableInfo.Column("consume_type", "INTEGER", false, 0, null, 1));
                map4.put("data_type", new TableInfo.Column("data_type", "INTEGER", false, 0, null, 1));
                map4.put("publish_ts", new TableInfo.Column("publish_ts", "INTEGER", true, 0, null, 1));
                map4.put("receive_ts", new TableInfo.Column("receive_ts", "INTEGER", true, 0, null, 1));
                map4.put("bucket", new TableInfo.Column("bucket", "INTEGER", false, 0, null, 1));
                map4.put("req_id", new TableInfo.Column("req_id", "TEXT", false, 0, null, 1));
                map4.put("topic_type", new TableInfo.Column("topic_type", "INTEGER", true, 0, null, 1));
                map4.put("packet_status", new TableInfo.Column("packet_status", "INTEGER", true, 0, null, 1));
                map4.put("expire_ts", new TableInfo.Column("expire_ts", "INTEGER", true, 0, null, 1));
                map4.put("packet_ctrl", new TableInfo.Column("packet_ctrl", "INTEGER", true, 0, null, 1));
                map4.put(MiPushMessage.KEY_EXTRA, new TableInfo.Column(MiPushMessage.KEY_EXTRA, "TEXT", false, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("t_synclog", map4, new HashSet(0), new HashSet(0));
                TableInfo tableInfo8 = TableInfo.read(supportSQLiteDatabase, "t_synclog");
                if (!tableInfo7.equals(tableInfo8)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("t_synclog(com.bytedance.sync.v4.presistence.table.SyncLogV4).\n Expected:\n");
                    sb4.append(tableInfo7);
                    sb4.append("\n Found:\n");
                    sb4.append(tableInfo8);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb4));
                }
                HashMap map5 = new HashMap(13);
                map5.put("sync_id", new TableInfo.Column("sync_id", "TEXT", true, 1, null, 1));
                map5.put("business", new TableInfo.Column("business", "INTEGER", true, 2, null, 1));
                map5.put("uid", new TableInfo.Column("uid", "TEXT", false, 0, null, 1));
                map5.put("did", new TableInfo.Column("did", "TEXT", false, 0, null, 1));
                map5.put("cursor", new TableInfo.Column("cursor", "INTEGER", true, 0, null, 1));
                map5.put("data", new TableInfo.Column("data", "BLOB", false, 0, null, 1));
                map5.put("notified", new TableInfo.Column("notified", "INTEGER", true, 0, null, 1));
                map5.put("bucket", new TableInfo.Column("bucket", "INTEGER", false, 0, null, 1));
                map5.put("data_type", new TableInfo.Column("data_type", "INTEGER", false, 0, null, 1));
                map5.put("publish_ts", new TableInfo.Column("publish_ts", "INTEGER", true, 0, null, 1));
                map5.put("receive_ts", new TableInfo.Column("receive_ts", "INTEGER", true, 0, null, 1));
                map5.put("consume_type", new TableInfo.Column("consume_type", "INTEGER", false, 0, null, 1));
                map5.put("patch_cnt", new TableInfo.Column("patch_cnt", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo9 = new TableInfo("t_snapshot", map5, new HashSet(0), new HashSet(0));
                TableInfo tableInfo10 = TableInfo.read(supportSQLiteDatabase, "t_snapshot");
                if (!tableInfo9.equals(tableInfo10)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("t_snapshot(com.bytedance.sync.v4.presistence.table.Snapshot).\n Expected:\n");
                    sb5.append(tableInfo9);
                    sb5.append("\n Found:\n");
                    sb5.append(tableInfo10);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb5));
                }
                HashMap map6 = new HashMap(18);
                map6.put("sync_id", new TableInfo.Column("sync_id", "TEXT", true, 1, null, 1));
                map6.put("did", new TableInfo.Column("did", "TEXT", false, 0, null, 1));
                map6.put("uid", new TableInfo.Column("uid", "TEXT", false, 0, null, 1));
                map6.put("sync_cursor", new TableInfo.Column("sync_cursor", "INTEGER", true, 2, null, 1));
                map6.put("data", new TableInfo.Column("data", "BLOB", false, 0, null, 1));
                map6.put("md5", new TableInfo.Column("md5", "TEXT", false, 0, null, 1));
                map6.put("business", new TableInfo.Column("business", "INTEGER", true, 0, null, 1));
                map6.put("consume_type", new TableInfo.Column("consume_type", "INTEGER", false, 0, null, 1));
                map6.put("data_type", new TableInfo.Column("data_type", "INTEGER", false, 0, null, 1));
                map6.put("publish_ts", new TableInfo.Column("publish_ts", "INTEGER", true, 0, null, 1));
                map6.put("receive_ts", new TableInfo.Column("receive_ts", "INTEGER", true, 0, null, 1));
                map6.put("bucket", new TableInfo.Column("bucket", "INTEGER", false, 0, null, 1));
                map6.put("req_id", new TableInfo.Column("req_id", "TEXT", false, 0, null, 1));
                map6.put("topic_type", new TableInfo.Column("topic_type", "INTEGER", false, 0, null, 1));
                map6.put("packet_status", new TableInfo.Column("packet_status", "INTEGER", false, 0, null, 1));
                map6.put("expire_ts", new TableInfo.Column("expire_ts", "INTEGER", true, 0, null, 1));
                map6.put("packet_ctrl", new TableInfo.Column("packet_ctrl", "INTEGER", true, 0, null, 1));
                map6.put(MiPushMessage.KEY_EXTRA, new TableInfo.Column(MiPushMessage.KEY_EXTRA, "TEXT", false, 0, null, 1));
                TableInfo tableInfo11 = new TableInfo("t_history_synclog", map6, new HashSet(0), new HashSet(0));
                TableInfo tableInfo12 = TableInfo.read(supportSQLiteDatabase, "t_history_synclog");
                if (!tableInfo11.equals(tableInfo12)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("t_history_synclog(com.bytedance.sync.v4.presistence.table.SyncHistoryLogV4).\n Expected:\n");
                    sb6.append(tableInfo11);
                    sb6.append("\n Found:\n");
                    sb6.append(tableInfo12);
                    return new RoomOpenHelper.ValidationResult(false, StringBuilderCache.release(sb6));
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "6d03e4e34642405367b0801527728f44", "3d169a4e9b45d6f96877cb9348070b8e");
        SupportSQLiteOpenHelper.Configuration.Builder builder = SupportSQLiteOpenHelper.Configuration.builder(databaseConfiguration.context);
        builder.name(databaseConfiguration.name);
        builder.callback(roomOpenHelper);
        return databaseConfiguration.sqliteOpenHelperFactory.create(builder.build());
    }
}
