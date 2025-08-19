package com.ss.android.ugc.aweme.favorites.viewmodel;

import X.C09C8;
import X.C0DWW;
import X.C1656320t5v;
import X.C2178271A6s;
import X.C2361071HNu;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.arch.JediBaseViewModel;
import com.ss.android.ugc.aweme.favorites.api.MixCollectionApi;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.SeriesStructV2;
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
public final class MediaMixAndNewMixListViewModel extends JediBaseViewModel<MediaMixAndNewMixState> {
    public ArrayList<Long> a;
    public ArrayList<String> b;
    public int c;
    public String d;
    public String e;
    public boolean f = true;
    public boolean g;
    public String h;
    public String i;
    public final MixCollectionApi j;
    public final Set<String> k;
    public final List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final ListMiddleware<MediaMixAndNewMixState, Object, C2361071HNu> f9764m;

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        EventBusWrapper.unregister(this);
    }

    public final void updateState() {
        setState(AFLambdaS411S0000000_51.get$arr$(66));
    }

    public final void cl1() {
        int i = this.c;
        if (i == 1 || i == 2 || ((ArrayList) this.l).size() == 0) {
            return;
        }
        withState(new ALambdaS930S0100000_46(this, 390));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        this.f9764m.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel.onStart.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaMixAndNewMixState) obj).getListState();
            }
        }, AFLambdaS465S0000000_51.get$arr$(2));
        bindMiddleware(this.f9764m);
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MediaMixAndNewMixState("", "", "", new ListState(new C2361071HNu(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)), new C1656320t5v("", "", -1L));
    }

    public MediaMixAndNewMixListViewModel() {
        MixCollectionApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(MixCollectionApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.j = (MixCollectionApi) objCreate;
        this.k = new LinkedHashSet();
        this.l = new ArrayList();
        this.f9764m = new ListMiddleware<>(new ALambdaS935S0100000_51(this, 188), new ALambdaS935S0100000_51(this, 191), new Function2<List<? extends Object>, List<? extends Object>, List<? extends Object>>() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel$middleware$3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends Object> invoke(List<? extends Object> list, List<? extends Object> list2) {
                List<? extends Object> list3 = list;
                List<? extends Object> refresh = list2;
                Intrinsics.checkNotNullParameter(list3, "list");
                Intrinsics.checkNotNullParameter(refresh, "refresh");
                MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = this.this$0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : refresh) {
                    mediaMixAndNewMixListViewModel.getClass();
                    if (hashSet.add(MediaMixAndNewMixListViewModel.al1(obj))) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }, new Function2<List<? extends Object>, List<? extends Object>, List<? extends Object>>() { // from class: com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixAndNewMixListViewModel$middleware$4
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends Object> invoke(List<? extends Object> list, List<? extends Object> list2) {
                List<? extends Object> list3 = list;
                List<? extends Object> loadMore = list2;
                Intrinsics.checkNotNullParameter(list3, "list");
                Intrinsics.checkNotNullParameter(loadMore, "loadMore");
                List listPlus = CollectionsKt___CollectionsKt.plus((Collection) list3, (Iterable) loadMore);
                MediaMixAndNewMixListViewModel mediaMixAndNewMixListViewModel = this.this$0;
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listPlus) {
                    mediaMixAndNewMixListViewModel.getClass();
                    if (hashSet.add(MediaMixAndNewMixListViewModel.al1(obj))) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        });
    }

    public final List<Object> dl1(List<? extends Object> list) {
        if (list == null || list.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Subscribe
    public final void updateCompilationSeenEpisode(C1656320t5v event) {
        Intrinsics.checkNotNullParameter(event, "event");
        setState(new ALambdaS935S0100000_51(event, 192));
    }

    public static String Yk1(Object obj) {
        User user;
        if (obj instanceof MixStruct) {
            User user2 = ((MixStruct) obj).author;
            if (user2 != null) {
                return user2.getUid();
            }
            return null;
        }
        if ((obj instanceof SeriesStructV2) && (user = ((SeriesStructV2) obj).author) != null) {
            return user.getUid();
        }
        return null;
    }

    public static String al1(Object obj) {
        if (obj instanceof MixStruct) {
            return ((MixStruct) obj).mixId;
        }
        if (obj instanceof SeriesStructV2) {
            return ((SeriesStructV2) obj).seriesId;
        }
        return null;
    }

    @Subscribe
    public final void updateCollectStatus(C09C8 mixAddCollectEvent) {
        Intrinsics.checkNotNullParameter(mixAddCollectEvent, "mixAddCollectEvent");
        if (this.f) {
            if (mixAddCollectEvent.LIZIZ == 0) {
                if (!CollectionsKt___CollectionsKt.contains(this.l, mixAddCollectEvent.LIZ)) {
                    List<String> list = this.l;
                    String str = mixAddCollectEvent.LIZ;
                    Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
                    ((ArrayList) list).add(str);
                    return;
                }
                return;
            }
            List<String> list2 = this.l;
            TypeIntrinsics.asMutableCollection(list2).remove(mixAddCollectEvent.LIZ);
        }
    }

    public final void bl1(Object mixInfo, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
        withState(new ALambdaS256S0300000_33(this, (MediaMixAndNewMixListViewModel) mixInfo, (Object) map, (Map<String, String>) 5));
    }

    public static void Zk1(int i, String str, LogPbBean logPbBean) {
        if (i != 0) {
            C2178271A6s.LIZIZ("enter_compilation_list_monitor", null, null, Integer.valueOf(i), str, logPbBean, 70);
        } else {
            C2178271A6s.LIZIZ("enter_compilation_list_monitor", null, null, null, null, null, 126);
        }
    }
}
