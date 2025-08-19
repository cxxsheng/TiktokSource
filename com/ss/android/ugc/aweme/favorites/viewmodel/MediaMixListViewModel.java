package com.ss.android.ugc.aweme.favorites.viewmodel;

import X.C09C8;
import X.C0DWW;
import X.C1656320t5v;
import X.C2361021HNp;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.arch.JediBaseViewModel;
import com.ss.android.ugc.aweme.favorites.api.MixCollectionApi;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.AFLambdaS465S0000000_51;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes48.dex */
public final class MediaMixListViewModel extends JediBaseViewModel<MediaMixState> {
    public ArrayList<Long> a;
    public ArrayList<String> b;
    public int c;
    public String d;
    public String e;
    public boolean f = true;
    public String g;
    public String h;
    public final MixCollectionApi i;
    public final Set<String> j;
    public final List<String> k;
    public final ListMiddleware<MediaMixState, MixStruct, C2361021HNp> l;

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public final void updateState() {
        setState(AFLambdaS411S0000000_51.get$arr$(72));
    }

    public final void Zk1() {
        int i = this.c;
        if (i == 1 || i == 2 || ((ArrayList) this.k).size() == 0) {
            return;
        }
        withState(new ALambdaS930S0100000_46(this, 391));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        this.l.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixListViewModel.onStart.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaMixState) obj).getListState();
            }
        }, AFLambdaS465S0000000_51.get$arr$(3));
        bindMiddleware(this.l);
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MediaMixState("", "", "", new ListState(new C2361021HNp(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), new C1656320t5v("", "", -1L));
    }

    public MediaMixListViewModel() {
        MixCollectionApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(MixCollectionApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.i = (MixCollectionApi) objCreate;
        this.j = new LinkedHashSet();
        this.k = new ArrayList();
        this.l = new ListMiddleware<>(new ALambdaS935S0100000_51(this, 194), new ALambdaS935S0100000_51(this, 195), (MediaMixListViewModel$middleware$3) new Function2<List<? extends MixStruct>, List<? extends MixStruct>, List<? extends MixStruct>>() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixListViewModel$middleware$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends MixStruct> invoke(List<? extends MixStruct> list, List<? extends MixStruct> list2) {
                List<? extends MixStruct> list3 = list;
                List<? extends MixStruct> refresh = list2;
                Intrinsics.checkNotNullParameter(list3, "list");
                Intrinsics.checkNotNullParameter(refresh, "refresh");
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : refresh) {
                    if (hashSet.add(((MixStruct) obj).mixId)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }, (MediaMixListViewModel$middleware$4) new Function2<List<? extends MixStruct>, List<? extends MixStruct>, List<? extends MixStruct>>() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixListViewModel$middleware$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends MixStruct> invoke(List<? extends MixStruct> list, List<? extends MixStruct> list2) {
                List<? extends MixStruct> list3 = list;
                List<? extends MixStruct> loadMore = list2;
                Intrinsics.checkNotNullParameter(list3, "list");
                Intrinsics.checkNotNullParameter(loadMore, "loadMore");
                List listPlus = CollectionsKt___CollectionsKt.plus((Collection) list3, (Iterable) loadMore);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listPlus) {
                    if (hashSet.add(((MixStruct) obj).mixId)) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        });
    }

    @Subscribe
    public final void updateCompilationSeenEpisode(C1656320t5v event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setState(new ALambdaS935S0100000_51(event, 196));
    }

    @Subscribe
    public final void updateCollectStatus(C09C8 mixAddCollectEvent) {
        Intrinsics.checkNotNullParameter(mixAddCollectEvent, "mixAddCollectEvent");
        if (this.f) {
            if (mixAddCollectEvent.LIZIZ == 0) {
                if (!CollectionsKt___CollectionsKt.contains(this.k, mixAddCollectEvent.LIZ)) {
                    List<String> list = this.k;
                    String str = mixAddCollectEvent.LIZ;
                    Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
                    ((ArrayList) list).add(str);
                    return;
                }
                return;
            }
            List<String> list2 = this.k;
            TypeIntrinsics.asMutableCollection(list2).remove(mixAddCollectEvent.LIZ);
        }
    }

    public final void Yk1(MixStruct mix, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(mix, "mix");
        withState(new ALambdaS256S0300000_33(this, (MediaMixListViewModel) mix, (MixStruct) map, (Map<String, ? extends Object>) 6));
    }
}
