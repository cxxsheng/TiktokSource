package com.ss.android.ugc.aweme.miniluna.util.state.playable;

import X.C0G1D;
import X.C0G8H;
import X.C1900440zRf;
import X.C20300014Ol;
import X.C2190601Ahb;
import X.C2198121Atj;
import X.InterfaceC2189521Afr;
import X.InterfaceC411250Fxg;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS477S0100000_46;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.miniluna.api.IMusicLunaApi;
import com.ss.android.ugc.aweme.miniluna.util.state.NotifyStrategy;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MediaCollectService extends C0G1D {
    public final CopyOnWriteArrayList<InterfaceC2189521Afr> LJ;
    public final IMusicLunaApi LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaCollectService() {
        final NotifyStrategy notifyStrategy = NotifyStrategy.FAKE;
        new C0G8H<C20300014Ol>(notifyStrategy) { // from class: X.0G1D
            public static final /* synthetic */ int LIZLLL = 0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(notifyStrategy);
                Intrinsics.checkNotNullParameter(notifyStrategy, "notifyStrategy");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2193511AmI
            public final List<Pair<InterfaceC411250Fxg, C20300014Ol>> LIZJ(Throwable t2, List<? extends Pair<? extends InterfaceC411250Fxg, C20300014Ol>> list) {
                Intrinsics.checkNotNullParameter(t2, "t");
                if (list == 0) {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return list;
            }

            @Override // X.AbstractC2193511AmI
            public final List LIZLLL(List<? extends InterfaceC411250Fxg> list, List states) {
                List<? extends InterfaceC411250Fxg> response = list;
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(states, "states");
                ArrayList arrayList = new ArrayList();
                for (Object obj : states) {
                    if (response.contains(((Pair) obj).getFirst())) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        };
        this.LJ = new CopyOnWriteArrayList<>();
        IMusicLunaApi iMusicLunaApi = C2198121Atj.LIZ;
        this.LJFF = C2198121Atj.LIZ;
    }

    @Override // X.C0G8H
    public final Observable<List<InterfaceC411250Fxg>> LJIIJ(List<? extends InterfaceC411250Fxg> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        List listLJIIIZ = C1900440zRf.LJIIIZ(100, items);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
        Iterator it = ((ArrayList) listLJIIIZ).iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C2190601Ahb) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((C2190601Ahb) it2.next()).LIZIZ);
            }
            arrayList2.add(this.LJFF.collectMedia(new IMusicLunaApi.MediaParam(arrayList4)).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(arrayList, (ArrayList<InterfaceC411250Fxg>) arrayList3, (List<C2190601Ahb>) 119), 26)));
        }
        Observable observableLJIILLIIL = Observable.concat(arrayList2).lastElement().LJIILLIIL();
        Intrinsics.checkNotNullExpressionValue(observableLJIILLIIL, "toObservable(...)");
        Observable<List<InterfaceC411250Fxg>> map = RxExtKt.io2main(observableLJIILLIIL).doOnNext(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(arrayList, (ArrayList<InterfaceC411250Fxg>) this, (MediaCollectService) 118), 93)).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(arrayList, (ArrayList<ProfileNaviFeatureDataModel>) 557), 26));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C0G8H
    public final Observable<List<InterfaceC411250Fxg>> LJIIJJI(List<? extends InterfaceC411250Fxg> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ArrayList arrayList = new ArrayList();
        List<List> listLJIIIZ = C1900440zRf.LJIIIZ(100, items);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
        for (List list : listLJIIIZ) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C2190601Ahb) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList4.add(((C2190601Ahb) it.next()).LIZIZ);
            }
            arrayList2.add(this.LJFF.deleteCollectedMedia(new IMusicLunaApi.MediaParam(arrayList4)).map(new AFunctionS477S0100000_46(new ALambdaS518S0200000_46(arrayList, (ArrayList<InterfaceC411250Fxg>) arrayList3, (List<C2190601Ahb>) BuildConfig.VERSION_CODE), 26)));
        }
        Observable observableLJIILLIIL = Observable.concat(arrayList2).lastElement().LJIILLIIL();
        Intrinsics.checkNotNullExpressionValue(observableLJIILLIIL, "toObservable(...)");
        Observable<List<InterfaceC411250Fxg>> map = RxExtKt.io2main(observableLJIILLIIL).doOnNext(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(arrayList, (ArrayList<InterfaceC411250Fxg>) this, (MediaCollectService) 120), 93)).map(new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(arrayList, (ArrayList<ProfileNaviFeatureDataModel>) 558), 26));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
