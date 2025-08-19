package com.ss.android.ugc.aweme.homepage.tab.data.verify;

import X.C1BNJ;
import X.C1BNK;
import X.C1BNU;
import X.C1BNV;
import X.C1BOD;
import X.C1BON;
import X.C1BOO;
import X.C2208231BNy;
import X.C806920VeJ;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceTypeFilter;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.data.verify.spi.HomeTabDataVerifyResult;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeTabDataVerify {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(332));

    public static HomeTabDataVerifyResult LIZ(C1BOO data, boolean z) {
        Object objCreateFailure;
        HomeTabDataVerifyResult homeTabDataVerifyResultLIZ;
        List<C2208231BNy> listLJFF;
        C1BNV c1bnvLIZJ;
        List<C2208231BNy> listLIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<C1BNJ> listLJFF2 = data.LJFF();
        if (listLJFF2 != null) {
            for (C1BNJ c1bnj : listLJFF2) {
                String strLJFF = c1bnj.LJFF();
                if (strLJFF != null) {
                    linkedHashSet.add(strLJFF);
                }
                C1BOD c1bodLJIILIIL = c1bnj.LJIILIIL();
                if (c1bodLJIILIIL != null && (listLJFF = c1bodLJIILIIL.LJFF()) != null) {
                    for (C2208231BNy c2208231BNy : listLJFF) {
                        String strLJFF2 = c2208231BNy.LJFF();
                        if (strLJFF2 != null) {
                            linkedHashSet.add(strLJFF2);
                        }
                        C1BNU c1bnuLJIILIIL = c2208231BNy.LJIILIIL();
                        if (c1bnuLJIILIIL != null && (c1bnvLIZJ = c1bnuLJIILIIL.LIZJ()) != null && (listLIZ = c1bnvLIZJ.LIZ()) != null) {
                            Iterator<T> it = listLIZ.iterator();
                            while (it.hasNext()) {
                                String strLJFF3 = ((C1BNK) it.next()).LJFF();
                                if (strLJFF3 != null) {
                                    linkedHashSet.add(strLJFF3);
                                }
                            }
                        }
                    }
                }
            }
        }
        ServiceManager.get().getServices(IHomeTabConfigExtension.class, new ServiceTypeFilter() { // from class: X.02wu
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceTypeFilter
            public final boolean filter(String str) {
                return CollectionsKt___CollectionsKt.contains(linkedHashSet, str);
            }
        });
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verify preFetchHomeTabConfig consume ");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb.append("ms");
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c806920VeJ.getClass();
            PLog.LJFF("HomeTabDataValidHandler", strRelease);
        }
        for (C1BON c1bon : (List) LIZ.getValue()) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            try {
                homeTabDataVerifyResultLIZ = c1bon.LIZ(data, z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.dat.ver.hom53", MicroConstants.Key.VERSION, "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (homeTabDataVerifyResultLIZ != HomeTabDataVerifyResult.SUCCESS) {
                C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1bon.getClass().getSimpleName());
                sb2.append(" verify failed.");
                c806920VeJ2.LIZLLL("HomeTabDataValidHandler", StringBuilderCache.release(sb2));
                return homeTabDataVerifyResultLIZ;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C806920VeJ c806920VeJ3 = C806920VeJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(c1bon.getClass().getSimpleName());
                sb3.append(" verify error. ");
                sb3.append(thM1869exceptionOrNullimpl.getMessage());
                c806920VeJ3.LIZ("HomeTabDataValidHandler", StringBuilderCache.release(sb3));
                HomeTabDataVerifyResult homeTabDataVerifyResult = HomeTabDataVerifyResult.ERROR;
                String message = thM1869exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                homeTabDataVerifyResult.setMessage(message);
                return homeTabDataVerifyResult;
            }
            C806920VeJ c806920VeJ4 = C806920VeJ.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(c1bon.getClass().getSimpleName());
            sb4.append(' ');
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            sb4.append(objCreateFailure);
            sb4.append(" consume ");
            sb4.append(SystemClock.elapsedRealtime() - jElapsedRealtime2);
            sb4.append("ms");
            String strRelease2 = StringBuilderCache.release(sb4);
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c806920VeJ4.getClass();
                PLog.LJFF("HomeTabDataValidHandler", strRelease2);
            }
        }
        return HomeTabDataVerifyResult.SUCCESS;
    }
}
