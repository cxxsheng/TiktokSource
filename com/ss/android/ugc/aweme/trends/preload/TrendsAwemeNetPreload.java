package com.ss.android.ugc.aweme.trends.preload;

import X.C0M1M;
import X.C1233480i5v;
import X.C1334740kjF;
import X.C1334760kjH;
import X.InterfaceC1882210yyG;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeList;
import com.ss.android.ugc.aweme.trends.network.TrendsAwemeReqParam;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailAwemeApiRx;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsPageReqUtils;
import io.reactivex.Observable;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TrendsAwemeNetPreload implements InterfaceC1882210yyG<Object, Unit> {
    public static final C1334760kjH Companion = new Object() { // from class: X.0kjH
    };

    @Override // X.InterfaceC1882210yyG
    public C1233480i5v getPreloadStrategy() {
        return C0M1M.LIZ();
    }

    @Override // X.InterfaceC1882210yyG
    public boolean handleException(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // X.InterfaceC1882230yyI
    public boolean enable(Bundle bundle) {
        return C1334740kjF.LIZ.LJ();
    }

    @Override // X.InterfaceC1882210yyG
    public /* bridge */ /* synthetic */ Unit preload(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        preload2(bundle, function1);
        return Unit.INSTANCE;
    }

    /* renamed from: preload, reason: avoid collision after fix types in other method */
    public void preload2(Bundle bundle, Function1<? super Class<Object>, ? extends Object> create) {
        Object objCreateFailure;
        Observable<TrendsAwemeList> observableQueryTrendsAwemeList;
        Intrinsics.checkNotNullParameter(create, "create");
        try {
            TrendsDetailActivityPageData trendsDetailActivityPageData = new TrendsDetailActivityPageData();
            trendsDetailActivityPageData.bindData(bundle);
            Lazy lazy = TrendsPageReqUtils.LIZ;
            TrendsAwemeReqParam reqParam = TrendsPageReqUtils.LIZJ(trendsDetailActivityPageData, 0L);
            Intrinsics.checkNotNullParameter(reqParam, "reqParam");
            TrendsDetailAwemeApiRx trendsDetailAwemeApiRx = (TrendsDetailAwemeApiRx) TrendsPageReqUtils.LIZIZ.getValue();
            objCreateFailure = null;
            if (trendsDetailAwemeApiRx != null && (observableQueryTrendsAwemeList = trendsDetailAwemeApiRx.queryTrendsAwemeList(CommonUtilsKt.LJIIIZ(reqParam.LIZLLL))) != null) {
                objCreateFailure = observableQueryTrendsAwemeList.subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS377S0000000_19.get$arr$(490), 134), new AConsumerS115S0100000_28((Function1) AFLambdaS377S0000000_19.get$arr$(491), 134));
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tre.pre1.tre12", "pre", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "TrendsAwemeNetPreload preload error");
        }
    }
}
