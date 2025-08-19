package com.ss.android.ugc.aweme.notmaintenance.staggered.nearby.viewmodel;

import X.C0DWW;
import X.C1972707hK;
import X.C2282451EFk;
import X.C2282491EFo;
import X.C882420Ycn;
import X.InterfaceC2282481EFn;
import Y.AConsumerS136S0100000_49;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.arch.JediBaseViewModel;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class PoiStreetFeedsViewModel extends JediBaseViewModel<PoiStreetFeedsState> {
    public static final /* synthetic */ int c = 0;
    public final C2282491EFo a = new C2282491EFo();
    public Disposable b;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new PoiStreetFeedsState(false, null, "", C0DWW.LIZ, C0DWW.LIZ);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable = this.b;
        if (disposable != null && disposable.isDisposed()) {
            disposable.dispose();
        }
        super.onCleared();
    }

    public final void Zk1(C2282451EFk params, InterfaceC2282481EFn interfaceC2282481EFn) {
        Intrinsics.checkNotNullParameter(params, "params");
        params.LJ = 2;
        setState(AFLambdaS408S0000000_49.get$arr$(44));
        C2282491EFo c2282491EFo = this.a;
        c2282491EFo.getClass();
        Single singleFromObservable = Single.fromObservable(c2282491EFo.a.request(params));
        Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
        this.b = singleFromObservable.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, interfaceC2282481EFn, 32), 85), new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, interfaceC2282481EFn, 33), 85));
    }

    public static void Yk1(LogPbBean logPbBean, List list, List list2) {
        String imprId;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = list.size();
        if (list2 != null) {
            int i = 0;
            for (Object obj : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Aweme aweme = (Aweme) obj;
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(aweme.getAid());
                sb.append("10");
                String strRelease = StringBuilderCache.release(sb);
                String imprId2 = null;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                iRequestIdServiceLJ.LIZJ(i + size, strRelease, imprId);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                if (logPbBean != null) {
                    imprId2 = logPbBean.getImprId();
                }
                c882420Ycn.LJII(logPbBean, imprId2);
                if (aweme.getAid() != null && !CollectionsKt___CollectionsKt.contains(linkedHashSet, aweme.getAid())) {
                    String aid = aweme.getAid();
                    Intrinsics.checkNotNull(aid);
                    linkedHashSet.add(aid);
                    list.add(aweme);
                }
                i = i2;
            }
        }
    }

    public final void al1(C2282451EFk params, boolean z, InterfaceC2282481EFn interfaceC2282481EFn) {
        Intrinsics.checkNotNullParameter(params, "params");
        SharkMobHelper.LIZJ("unexpected_reach", "PoiStreetFeedsViewModel#refresh", "", null);
        params.LJ = !z ? 1 : 0;
        setState(AFLambdaS408S0000000_49.get$arr$(45));
        C2282491EFo c2282491EFo = this.a;
        c2282491EFo.getClass();
        Single singleFromObservable = Single.fromObservable(c2282491EFo.a.request(params));
        Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
        this.b = singleFromObservable.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, interfaceC2282481EFn, 35), 85), new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, interfaceC2282481EFn, 36), 85));
    }
}
