package com.bytedance.im.core.internal.db.splitdb.migrate;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.db.wcdb.SQLiteDatabaseWCDB2Impl;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tencent.wcdb.compat.SQLiteDatabase;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.winq.StatementAttach;
import com.tencent.wcdb.winq.StatementDetach;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseMigrateTask extends MultiInstanceBaseObject {
    public final ISQLiteDatabase a;
    public final String b;
    public final String c;
    public final String d;

    public final boolean h3() {
        Database innerDB;
        try {
            ISQLiteDatabase iSQLiteDatabase = this.a;
            if (iSQLiteDatabase instanceof SQLiteDatabaseWCDB2Impl) {
                SQLiteDatabase sQLiteDatabase = ((SQLiteDatabaseWCDB2Impl) iSQLiteDatabase).b;
                if (sQLiteDatabase != null && (innerDB = sQLiteDatabase.getInnerDB()) != null) {
                    StatementAttach statementAttach = new StatementAttach();
                    statementAttach.attach(this.b);
                    statementAttach.key(this.c);
                    statementAttach.as(this.d);
                    innerDB.execute(statementAttach);
                    return true;
                }
                return true;
            }
            iSQLiteDatabase.execSQL(O.C("ATTACH DATABASE '", this.b, "' AS ", this.d, " KEY '", this.c, '\''));
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.mig1.bas53", "attooldb", "java/lang/Throwable", ProfileManager.VERSION);
            loge("attachOnOriginDb", th);
            IMMonitor.LIZLLL(this.imSdkContext, th);
            return false;
        }
    }

    public final void i3() {
        Database innerDB;
        try {
            ISQLiteDatabase iSQLiteDatabase = this.a;
            if (iSQLiteDatabase instanceof SQLiteDatabaseWCDB2Impl) {
                SQLiteDatabase sQLiteDatabase = ((SQLiteDatabaseWCDB2Impl) iSQLiteDatabase).b;
                if (sQLiteDatabase != null && (innerDB = sQLiteDatabase.getInnerDB()) != null) {
                    StatementDetach statementDetach = new StatementDetach();
                    statementDetach.detach(this.d);
                    innerDB.execute(statementDetach);
                    return;
                }
                return;
            }
            iSQLiteDatabase.execSQL(O.C("DETACH DATABASE ", this.d));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.mig1.bas53", "det4foldb", "java/lang/Throwable", ProfileManager.VERSION);
            loge("detachFromOriginDb", th);
            IMMonitor.LIZLLL(this.imSdkContext, th);
        }
    }

    public final boolean g3(Function0<Unit> execute) {
        Intrinsics.checkNotNullParameter(execute, "execute");
        boolean z = false;
        try {
            if (this.a.inTransaction()) {
                this.a.endTransaction();
            }
            boolean zH3 = h3();
            if (!zH3) {
                return false;
            }
            try {
                ISQLiteDatabase iSQLiteDatabase = this.a;
                iSQLiteDatabase.isWriteAheadLoggingEnabled();
                iSQLiteDatabase.beginTransactionNonExclusive();
                execute.invoke();
                ISQLiteDatabase iSQLiteDatabase2 = this.a;
                iSQLiteDatabase2.setTransactionSuccessful();
                iSQLiteDatabase2.endTransaction();
                i3();
                return true;
            } catch (Throwable th) {
                th = th;
                z = zH3;
                try {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.db.sp.mig1.bas53", "attandexe", "java/lang/Throwable", ProfileManager.VERSION);
                    loge("attachAndExecute", th);
                    throw th;
                } catch (Throwable th2) {
                    if (z) {
                        ISQLiteDatabase iSQLiteDatabase3 = this.a;
                        iSQLiteDatabase3.setTransactionSuccessful();
                        iSQLiteDatabase3.endTransaction();
                        i3();
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMigrateTask(IMSdkContext imSdkContext, ISQLiteDatabase newDb) {
        String path;
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(newDb, "newDb");
        this.a = newDb;
        ISQLiteDatabase database = getIMDBHelper().getDatabase();
        this.b = (database == null || (path = database.getPath()) == null) ? "" : path;
        String password = getIMDBHelper().getPassword();
        this.c = password != null ? password : "";
        this.d = "old_db";
    }

    public final String j3(String fromTableName, String toTableName, List<String> oldDbColumns, List<String> newDbColumns) {
        Intrinsics.checkNotNullParameter(fromTableName, "fromTableName");
        Intrinsics.checkNotNullParameter(toTableName, "toTableName");
        Intrinsics.checkNotNullParameter(oldDbColumns, "oldDbColumns");
        Intrinsics.checkNotNullParameter(newDbColumns, "newDbColumns");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("INSERT OR IGNORE INTO ");
        sb2.append(toTableName);
        sb2.append('(');
        sb.append(StringBuilderCache.release(sb2));
        sb.append(getCommonUtil().LLLLIIL(newDbColumns, Constants.ACCEPT_TIME_SEPARATOR_SP));
        sb.append(") SELECT ");
        sb.append(getCommonUtil().LLLLIIL(oldDbColumns, Constants.ACCEPT_TIME_SEPARATOR_SP));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" FROM ");
        sb3.append(this.d);
        sb3.append('.');
        sb3.append(fromTableName);
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
