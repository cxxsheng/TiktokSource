package com.ss.android.ugc.aweme.discover.jedi.viewmodel;

import X.C2361091HNw;
import com.bytedance.jedi.arch.MiddlewareBinding;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchMusicListState;
import com.ss.android.ugc.aweme.discover.viewmodel.SearchMusicViewModel;
import kotlin.jvm.internal.AFLambdaS465S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes48.dex */
public final class SearchMusicViewModel_MiddlewareBinding implements MiddlewareBinding<SearchMusicListState, SearchMusicViewModel> {
    @Override // com.bytedance.jedi.arch.MiddlewareBinding
    public void binding(SearchMusicViewModel target) {
        Intrinsics.checkNotNullParameter(target, "target");
        bind_0(target);
    }

    private final void bind_0(SearchMusicViewModel searchMusicViewModel) {
        ListMiddleware<SearchMusicListState, SearchMusic, C2361091HNw> listMiddleware = searchMusicViewModel.a;
        listMiddleware.inject(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.discover.jedi.viewmodel.SearchMusicViewModel_MiddlewareBinding$bind_0$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((SearchMusicListState) obj).getListState();
            }
        }, AFLambdaS465S0000000_51.get$arr$(1));
        searchMusicViewModel.bindMiddleware(listMiddleware);
    }
}
