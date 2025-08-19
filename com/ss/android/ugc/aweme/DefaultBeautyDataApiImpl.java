package com.ss.android.ugc.aweme;

import X.C0QNS;
import X.C0RF7;
import X.C698360RKt;
import X.C701020RUz;
import X.InterfaceC1392410mEG;
import X.InterfaceC698250RKi;
import X.InterfaceC698290RKm;
import X.InterfaceC698300RKn;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.FetchDataState;
import com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes9.dex */
public class DefaultBeautyDataApiImpl implements C0RF7 {
    public final CKBeautyContextImpl LIZ;
    public final InterfaceC698300RKn LIZIZ;
    public final InterfaceC698290RKm LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public C698360RKt LJFF;
    public FetchDataState LJI;
    public final MutableLiveData<Pair<Long, Boolean>> LJII;
    public final MutableLiveData<Map<String, String>> LJIIIIZZ;
    public final MutableLiveData LJIIIZ;
    public final MutableLiveData LJIIJ;

    @Override // X.C0RF7
    public LiveData<C0QNS> Fg() {
        return null;
    }

    public void LIZ(C698360RKt data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0RF7
    public final FetchDataState Bg() {
        return this.LJI;
    }

    @Override // X.C0RF7
    public final MutableLiveData Cg() {
        return this.LJIIIZ;
    }

    @Override // X.C0RF7
    public final MutableLiveData Eg() {
        return this.LJIIJ;
    }

    @Override // X.C0RF7
    public final void Gg() {
        this.LIZJ.LIZ();
    }

    @Override // X.C0RF7
    public final void LJLLL() {
        this.LIZIZ.LJLLL();
    }

    @Override // X.C0RF7
    public final boolean LJZI() {
        return this.LIZIZ.LJZI();
    }

    @Override // X.C0RF7
    public final void y3() {
        this.LIZIZ.j0();
    }

    @Override // X.C0RF7
    public final void Ag() {
        this.LIZIZ.f0(new ALambdaS900S0100000_16(this, 39));
    }

    @Override // X.C0RF7
    public final void applyBeauty() {
        this.LIZIZ.h0(this.LJFF);
        this.LIZIZ.c0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.aweme.DefaultBeautyDataApiImpl$fetchData$fetchCallback$1] */
    @Override // X.C0RF7
    public final void LJJIIJZLJL() {
        FetchDataState fetchDataState = this.LJI;
        FetchDataState fetchDataState2 = FetchDataState.FETCHING;
        if (fetchDataState != fetchDataState2 && fetchDataState != FetchDataState.FETCH_SUCCESS) {
            this.LJI = fetchDataState2;
            LIZIZ(new InterfaceC698250RKi() { // from class: com.ss.android.ugc.aweme.DefaultBeautyDataApiImpl$fetchData$fetchCallback$1
                @Override // X.InterfaceC698250RKi
                public final void LIZIZ(Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                    DefaultBeautyDataApiImpl defaultBeautyDataApiImpl = this.LIZ;
                    defaultBeautyDataApiImpl.getClass();
                    defaultBeautyDataApiImpl.LJIIIIZZ.postValue(map);
                }

                @Override // X.InterfaceC698250RKi
                public final void LIZ(C698360RKt data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PreFetchBeautyData-Step PreFetchBeautyData# queryBeautyData onSuccess: size=");
                    sb.append(data.LIZ.size());
                    CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new DefaultBeautyDataApiImpl$fetchData$fetchCallback$1$onSuccess$1(this.LIZ, data, null), 3, null);
                }

                @Override // X.InterfaceC698250RKi
                public final void onError(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    this.LIZ.LJI = FetchDataState.FETCH_ERROR;
                    InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PreFetchBeautyData# queryBeautyData onError: msg:");
                    sb.append(msg);
                    CKBeautyLog.LIZIZ(StringBuilderCache.release(sb));
                    this.LIZ.LJII.postValue(TuplesKt.to(Long.valueOf(System.currentTimeMillis()), Boolean.FALSE));
                }
            });
        }
    }

    @Override // X.C0RF7
    public final void W() {
        Iterator it = this.LIZIZ.W().iterator();
        while (it.hasNext()) {
            this.LIZ.LIZLLL(((C701020RUz) it.next()).LIZ);
        }
    }

    @Override // X.C0RF7
    public final void a3() {
        Iterator<T> it = this.LIZIZ.m0().iterator();
        while (it.hasNext()) {
            this.LIZ.LIZLLL(((C701020RUz) it.next()).LIZ);
        }
    }

    @Override // X.C0RF7
    public final void Xc() {
        Iterator<T> it = this.LIZIZ.m0().iterator();
        while (it.hasNext()) {
            this.LIZ.LIZLLL(((C701020RUz) it.next()).LIZ);
        }
        this.LIZIZ.c0();
    }

    public void LIZIZ(DefaultBeautyDataApiImpl$fetchData$fetchCallback$1 fetchCallback) {
        Intrinsics.checkNotNullParameter(fetchCallback, "fetchCallback");
        this.LIZJ.LIZIZ(fetchCallback);
    }

    @Override // X.C0RF7
    public final void Dg(BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        if (!this.LIZIZ.r0(gender)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new DefaultBeautyDataApiImpl$changeGender$1(this, null), 3, null);
    }

    public DefaultBeautyDataApiImpl(CKBeautyContextImpl beautyContext, CKBeautyBusinessManagerImpl businessManager, InterfaceC698290RKm fetcher, LogicComponent lifeCycleOwner, boolean z, int i) {
        boolean z2;
        z = (i & 16) != 0 ? false : z;
        if ((i & 32) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(businessManager, "businessManager");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        this.LIZ = beautyContext;
        this.LIZIZ = businessManager;
        this.LIZJ = fetcher;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = new C698360RKt(CollectionsKt__CollectionsKt.emptyList());
        this.LJI = FetchDataState.NO_FETCH;
        MutableLiveData<Pair<Long, Boolean>> mutableLiveData = new MutableLiveData<>();
        this.LJII = mutableLiveData;
        MutableLiveData<Map<String, String>> mutableLiveData2 = new MutableLiveData<>();
        this.LJIIIIZZ = mutableLiveData2;
        beautyContext.LIZIZ(lifeCycleOwner, new ALambdaS900S0100000_16(this, 38), false);
        this.LJIIIZ = mutableLiveData;
        this.LJIIJ = mutableLiveData2;
    }
}
