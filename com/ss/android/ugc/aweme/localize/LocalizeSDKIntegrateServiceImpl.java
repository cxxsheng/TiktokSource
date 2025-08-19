package com.ss.android.ugc.aweme.localize;

import X.C374540EfZ;
import X.C382360EsB;
import X.InterfaceC376600Eit;
import X.InterfaceC377900Ekz;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.localize.data.database.wcdb.WCDBDatabase;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class LocalizeSDKIntegrateServiceImpl implements ILocalizeSDKIntegrateService {
    public static volatile LocalizeSDKIntegrateServiceImpl LIZ;

    public static LocalizeSDKIntegrateServiceImpl LJ() {
        if (LIZ == null) {
            synchronized (LocalizeSDKIntegrateServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LocalizeSDKIntegrateServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService
    public final Object LIZIZ() {
        return new C382360EsB();
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService
    public final InterfaceC376600Eit LIZJ() {
        return new InterfaceC376600Eit() { // from class: X.0ElE
            @Override // X.InterfaceC376600Eit
            public final void deleteDatabase(String dbName) {
                Intrinsics.checkNotNullParameter(dbName, "dbName");
                AppContextManager.INSTANCE.getApplicationContext().deleteDatabase(dbName);
            }

            @Override // X.InterfaceC376600Eit
            public final long LIZIZ(String dbName) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(dbName, "dbName");
                try {
                    objCreateFailure = Long.valueOf(AppContextManager.INSTANCE.getApplicationContext().getDatabasePath(dbName).length());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.localize.dat.dat1.wc.WCDBDatabaseFactory", "getDbFileSizeBytes", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Long l = (Long) objCreateFailure;
                if (l != null) {
                    return l.longValue();
                }
                return -1L;
            }

            @Override // X.InterfaceC376600Eit
            public final WCDBDatabase LIZ(String dbName, C376570Eiq initListener) {
                Intrinsics.checkNotNullParameter(dbName, "dbName");
                Intrinsics.checkNotNullParameter(initListener, "initListener");
                return new WCDBDatabase(dbName, initListener);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService
    public final InterfaceC377900Ekz LIZ() {
        int i = C374540EfZ.LIZIZ;
        OutAbilityKt.LIZ().isLocalTest();
        return null;
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeSDKIntegrateService
    public final boolean LIZLLL() {
        return Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }
}
