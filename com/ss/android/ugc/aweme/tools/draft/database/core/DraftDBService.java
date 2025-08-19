package com.ss.android.ugc.aweme.tools.draft.database.core;

import X.C0GFS;
import X.C0TSW;
import X.C1G59;
import X.C751260TSf;
import android.database.sqlite.SQLiteDatabase;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draft.database.tables.DraftEntity;
import com.ss.android.ugc.aweme.tools.draft.database.tables.FaceTableEntity;
import com.ss.android.ugc.aweme.tools.draft.monitor.DraftDBTrackService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class DraftDBService {
    public static final C751260TSf LIZIZ = new C751260TSf(FaceTableEntity.class, DraftEntity.class);
    public static final Lazy<C0TSW> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS316S0000000_18.get$arr$(498));
    public static final ReentrantReadWriteLock LIZLLL = new ReentrantReadWriteLock();
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(499));

    public final SQLiteDatabase LIZIZ() {
        Object value = this.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SQLiteDatabase) value;
    }

    public final <R> R LIZJ(Function1<? super SQLiteDatabase, ? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            ReentrantReadWriteLock.ReadLock lock = LIZLLL.readLock();
            lock.lock();
            try {
                ThreadMethodProxy.currentThread();
                ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                return action.invoke(LIZIZ());
            } finally {
                lock.unlock();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.co.dra24", "readb", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJIIIZ(C0GFS.LIZIZ, th);
            DraftDBTrackService.LJI(th);
            return null;
        }
    }

    public final <R> R LIZLLL(Function1<? super SQLiteDatabase, ? extends R> action) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(action, "action");
        ReentrantReadWriteLock reentrantReadWriteLock = LIZLLL;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
        } else {
            readHoldCount = 0;
        }
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ThreadMethodProxy.currentThread();
            ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            return action.invoke(LIZIZ());
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public final boolean LIZ(Function1<? super SQLiteDatabase, Boolean> action) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(action, "action");
        ReentrantReadWriteLock reentrantReadWriteLock = LIZLLL;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ThreadMethodProxy.currentThread();
            ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            LIZIZ().beginTransaction();
            try {
                if (action.invoke(LIZIZ()).booleanValue()) {
                    LIZIZ().setTransactionSuccessful();
                }
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                return true;
            } catch (Throwable th) {
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.co.dra24", "dbtra4", "java/lang/Throwable", ProfileManager.VERSION);
                    C1G59.LJIIIZ(C0GFS.LIZIZ, th);
                    DraftDBTrackService.LJI(th);
                    LIZIZ().endTransaction();
                    for (int i3 = 0; i3 < readHoldCount; i3++) {
                        lock.lock();
                    }
                    writeLock.unlock();
                    return false;
                } finally {
                    LIZIZ().endTransaction();
                }
            }
        } catch (Throwable th2) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th2;
        }
    }
}
