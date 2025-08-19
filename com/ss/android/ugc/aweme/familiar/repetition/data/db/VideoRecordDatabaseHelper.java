package com.ss.android.ugc.aweme.familiar.repetition.data.db;

import X.C1023330ccy;
import X.C1D9S;
import X.C1D9U;
import Y.ACallableS434S0100000_48;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import java.util.concurrent.FutureTask;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class VideoRecordDatabaseHelper extends SQLiteOpenHelper implements IAccountService.ILoginOrLogoutListener {
    public static final C1D9U b = new C1D9U();
    public static volatile String c = "";
    public static volatile VideoRecordDatabaseHelper d;
    public final FutureTask<Set<C1D9S>> a;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "VideoRecordDatabaseHelper";
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    public final void LIZIZ() {
        LIZLLL(new ALambdaS879S0100000_48(this, 114));
    }

    public static String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record_");
        sb.append(c);
        return StringBuilderCache.release(sb);
    }

    public VideoRecordDatabaseHelper() {
        super(AppContextManager.INSTANCE.getApplicationContext(), "video_record.db", (SQLiteDatabase.CursorFactory) null, 5);
        AccountProxyService.get().addLoginOrLogoutListener(this);
        this.a = new FutureTask<>(new ACallableS434S0100000_48(this, 3));
    }

    public final Set<C1D9S> LIZ() {
        try {
            LIZLLL(new ALambdaS879S0100000_48(this, 113));
            Set<C1D9S> set = this.a.get();
            Intrinsics.checkNotNull(set);
            return set;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.rep8.dat.db.vid22", "fetal", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere(e);
            return SetsKt__SetsKt.emptySet();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        CrashlyticsWrapper.log("VideoRecordDB", "do close");
        AccountProxyService.get().removeLoginOrLogoutListener(this);
        VideoRecordDataSource.LJII = false;
        VideoRecordDataSource.LIZIZ.clear();
        VideoRecordDataSource.LIZJ.clear();
        VideoRecordDataSource.LIZLLL.clear();
        VideoRecordDataSource.LJ.clear();
        VideoRecordDataSource.LJFF.clear();
        VideoRecordDataSource.LJI.clear();
        C1023330ccy.LIZ();
        super.close();
    }

    public final void LIZJ(C1D9S aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LIZLLL(new ALambdaS573S0200000_48(this, aweme, 12));
    }

    public static void LIZLLL(final Function0 function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0Jaz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                }
            });
        } else {
            function0.invoke();
        }
    }

    public static void LJFF(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
        Throwable th = null;
        if (sQLiteDatabase != null) {
            try {
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select name from sqlite_master where type='table' and name like 'record_%'", null);
                if (cursorRawQuery != null) {
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            try {
                                String string = cursorRawQuery.getString(0);
                                if (sQLiteDatabase != null) {
                                    try {
                                        sQLiteDatabase.execSQL("ALTER TABLE " + string + " ADD COLUMN " + str + " varchar(256) DEFAULT \"0\"");
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.rep8.dat.db.vid22", "uve", "java/lang/Exception", ProfileManager.VERSION);
                                        CrashlyticsWrapper.log(6, "VideoRecordDB", "onUpgrade name=" + string + " add column " + str + " error: " + e);
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.rep8.dat.db.vid22", "uve", "java/lang/Exception", ProfileManager.VERSION);
                                CrashlyticsWrapper.log(6, "VideoRecordDB", "onUpgrade get name error: " + e2);
                            }
                        } catch (Throwable th2) {
                            try {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fa.rep8.dat.db.vid22", "uve", "java/lang/Throwable", ProfileManager.VERSION);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            try {
                                throw th2;
                            } catch (Throwable th4) {
                                th = th4;
                                th = th2;
                                CloseableKt.closeFinally(cursorRawQuery, th);
                                throw th;
                            }
                        }
                    }
                    CloseableKt.closeFinally(cursorRawQuery, null);
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fa.rep8.dat.db.vid22", "uve", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "VideoRecordDB", "onUpgrade sqlite_master query error: " + e3);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws Throwable {
        if (i2 >= 3) {
            if (i < 3) {
                LJFF(sQLiteDatabase, "is_story");
            }
            if (i2 >= 4) {
                if (i < 4) {
                    LJFF(sQLiteDatabase, "is_cf");
                }
                if (i2 >= 5 && i < 5) {
                    LJFF(sQLiteDatabase, "is_mask");
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        String uid;
        String str = c;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (!Intrinsics.areEqual(str, uid)) {
            close();
            if (i != 1 && i != 2) {
                return;
            }
            CrashlyticsWrapper.log("VideoRecordDB", "onAccountResult");
            LIZLLL(AFLambdaS321S0000000_23.get$arr$(480));
        }
    }
}
