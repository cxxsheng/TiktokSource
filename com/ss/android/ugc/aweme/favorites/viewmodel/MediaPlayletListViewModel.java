package com.ss.android.ugc.aweme.favorites.viewmodel;

import X.C09C8;
import X.C0DWW;
import X.C2361021HNp;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.arch.JediBaseViewModel;
import com.ss.android.ugc.aweme.favorites.api.PlayletCollectionApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.AFLambdaS465S0000000_51;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes48.dex */
public final class MediaPlayletListViewModel extends JediBaseViewModel<PlayletState> {
    public int a;
    public String b;
    public String c;
    public boolean d;
    public final PlayletCollectionApi e;
    public final Set<String> f;
    public final List<String> g;
    public final ListMiddleware<PlayletState, SeriesStructV2, C2361021HNp> h;

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public final void updateState() {
        setState(AFLambdaS411S0000000_51.get$arr$(77));
    }

    public final void Zk1() {
        int i = this.a;
        if (i == 1 || i == 2 || ((ArrayList) this.g).size() == 0) {
            return;
        }
        withState(new ALambdaS930S0100000_46(this, 392));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        this.h.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel.onStart.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((PlayletState) obj).getListState();
            }
        }, AFLambdaS465S0000000_51.get$arr$(4));
        bindMiddleware(this.h);
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new PlayletState("", "", "", new ListState(new C2361021HNp(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }

    public MediaPlayletListViewModel() {
        PlayletCollectionApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PlayletCollectionApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.e = (PlayletCollectionApi) objCreate;
        this.f = new LinkedHashSet();
        this.g = new ArrayList();
        this.h = new ListMiddleware<>(new ALambdaS935S0100000_51(this, 197), new ALambdaS935S0100000_51(this, 198), (MediaPlayletListViewModel$middleware$3) new Function2<List<? extends SeriesStructV2>, List<? extends SeriesStructV2>, List<? extends SeriesStructV2>>() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel$middleware$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends SeriesStructV2> invoke(List<? extends SeriesStructV2> list, List<? extends SeriesStructV2> list2) {
                List<? extends SeriesStructV2> list3 = list;
                List<? extends SeriesStructV2> refresh = list2;
                Intrinsics.checkNotNullParameter(list3, "list");
                Intrinsics.checkNotNullParameter(refresh, "refresh");
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : refresh) {
                    if (hashSet.add(((SeriesStructV2) obj).seriesId)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }, (MediaPlayletListViewModel$middleware$4) new Function2<List<? extends SeriesStructV2>, List<? extends SeriesStructV2>, List<? extends SeriesStructV2>>() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.MediaPlayletListViewModel$middleware$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends SeriesStructV2> invoke(List<? extends SeriesStructV2> list, List<? extends SeriesStructV2> list2) {
                List<? extends SeriesStructV2> list3 = list;
                List<? extends SeriesStructV2> loadMore = list2;
                Intrinsics.checkNotNullParameter(list3, "list");
                Intrinsics.checkNotNullParameter(loadMore, "loadMore");
                List listPlus = CollectionsKt___CollectionsKt.plus((Collection) list3, (Iterable) loadMore);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listPlus) {
                    if (hashSet.add(((SeriesStructV2) obj).seriesId)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        });
    }

    public final void Yk1(SeriesStructV2 mix) {
        Intrinsics.checkNotNullParameter(mix, "mix");
        withState(new ALambdaS506S0200000_33(this, mix, 19));
    }

    @Subscribe
    public final void updateCollectStatus(C09C8 mixAddCollectEvent) {
        Intrinsics.checkNotNullParameter(mixAddCollectEvent, "mixAddCollectEvent");
        if (mixAddCollectEvent.LIZIZ == 0) {
            if (!CollectionsKt___CollectionsKt.contains(this.g, mixAddCollectEvent.LIZ)) {
                List<String> list = this.g;
                String str = mixAddCollectEvent.LIZ;
                Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
                ((ArrayList) list).add(str);
                return;
            }
            return;
        }
        List<String> list2 = this.g;
        TypeIntrinsics.asMutableCollection(list2).remove(mixAddCollectEvent.LIZ);
    }
}
