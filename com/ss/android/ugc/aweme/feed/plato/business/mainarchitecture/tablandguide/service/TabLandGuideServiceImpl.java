package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.service;

import X.C20191713sm;
import X.C23609096u;
import X.C23610096v;
import X.C23611096w;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.service.ITabLandGuideService;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes45.dex */
public final class TabLandGuideServiceImpl implements ITabLandGuideService {
    public static final /* synthetic */ int LIZJ = 0;
    public final CoroutineScope LIZ;
    public final CoroutineScope LIZIZ;

    public static TabLandGuideServiceImpl LJFF() {
        return new TabLandGuideServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final String LIZ() {
        return C20191713sm.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final boolean LIZLLL() {
        return C20191713sm.LIZJ();
    }

    public TabLandGuideServiceImpl() {
        CoroutineContext coroutineContextPlus = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
        CoroutineExceptionHandler.Key key = CoroutineExceptionHandler.Key;
        this.LIZ = CoroutineScopeKt.CoroutineScope(coroutineContextPlus.plus(new C23609096u(key)));
        this.LIZIZ = CoroutineScopeKt.CoroutineScope(JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C23610096v(key)));
    }

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final void LIZJ(C23611096w data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new TabLandGuideServiceImpl$recordTimeStamps$1(data, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final void LJ(C23611096w data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, null, null, new TabLandGuideServiceImpl$clearNotClickRecord$1(data, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.service.ITabLandGuideService
    public final void LIZIZ(C23611096w data, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        Intrinsics.checkNotNullParameter(data, "data");
        BuildersKt__Builders_commonKt.launch$default(this.LIZ, null, null, new TabLandGuideServiceImpl$checkFrequencyControl$1(function2, data, null), 3, null);
    }
}
