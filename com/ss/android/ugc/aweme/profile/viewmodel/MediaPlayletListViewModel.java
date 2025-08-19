package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C0DWW;
import X.C2263991Dcg;
import X.C2361021HNp;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.DistinctBoolean;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.ss.android.ugc.aweme.base.arch.JediBaseViewModel;
import com.ss.android.ugc.aweme.profile.jedi.aweme.AwemeListApi;
import com.ss.android.ugc.aweme.profile.model.MediaPlayletList;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.AFLambdaS465S0000000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes48.dex */
public final class MediaPlayletListViewModel extends JediBaseViewModel<MediaPlayletListState> {
    public static AwemeListApi c;
    public static boolean d;
    public static boolean e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(517));
    public final ListMiddleware<MediaPlayletListState, SeriesStructV2, C2361021HNp> b;

    static {
        new C2263991Dcg();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        this.b.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.profile.viewmodel.MediaPlayletListViewModel.onStart.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaPlayletListState) obj).getListState();
            }
        }, AFLambdaS465S0000000_51.get$arr$(6));
        bindMiddleware(this.b);
    }

    public MediaPlayletListViewModel() {
        new LinkedHashSet();
        this.b = new ListMiddleware<>(AFLambdaS411S0000000_51.get$arr$(100), new ALambdaS935S0100000_51(this, 248), AFLambdaS426S0000000_13.get$arr$(49), (MediaPlayletListViewModel$middleware$4) new Function2<List<? extends SeriesStructV2>, List<? extends SeriesStructV2>, List<? extends SeriesStructV2>>() { // from class: com.ss.android.ugc.aweme.profile.viewmodel.MediaPlayletListViewModel$middleware$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends SeriesStructV2> invoke(List<? extends SeriesStructV2> list, List<? extends SeriesStructV2> list2) {
                List<? extends SeriesStructV2> list3 = list;
                List<? extends SeriesStructV2> loadMore = list2;
                Intrinsics.checkNotNullParameter(list3, "list");
                Intrinsics.checkNotNullParameter(loadMore, "loadMore");
                return CollectionsKt___CollectionsKt.plus((Collection) list3, (Iterable) loadMore);
            }
        });
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MediaPlayletListState("", "", "", new MediaPlayletList(null, 0L, 0, null), new ListState(new C2361021HNp(0), CollectionsKt__CollectionsKt.emptyList(), C0DWW.LIZ, C0DWW.LIZ, new DistinctBoolean(false)));
    }
}
