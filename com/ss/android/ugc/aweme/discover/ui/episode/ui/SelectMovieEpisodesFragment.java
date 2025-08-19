package com.ss.android.ugc.aweme.discover.ui.episode.ui;

import X.C1217500hg9;
import X.C1217580hgH;
import X.InterfaceC1217560hgF;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SelectMovieEpisodesFragment extends C1217580hgH implements InterfaceC1217560hgF {
    public static final /* synthetic */ int v = 0;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1217560hgF f9499t;
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 166));

    @Override // X.C1217580hgH, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/episode/ui/SelectMovieEpisodesFragment";
    }

    @Override // X.C1217580hgH, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelectMovieEpisodesFragment";
    }

    @Override // X.InterfaceC1217560hgF
    public final void Sb(int i, EpisodeData episodeData) {
        Intrinsics.checkNotNullParameter(episodeData, "episodeData");
        InterfaceC1217560hgF interfaceC1217560hgF = this.f9499t;
        if (interfaceC1217560hgF != null) {
            interfaceC1217560hgF.Sb(i, episodeData);
        }
    }

    @Override // X.InterfaceC1217560hgF
    public final void h5(int i, EpisodeData episodeData) {
        Intrinsics.checkNotNullParameter(episodeData, "episodeData");
        InterfaceC1217560hgF interfaceC1217560hgF = this.f9499t;
        if (interfaceC1217560hgF != null) {
            interfaceC1217560hgF.h5(i, episodeData);
        }
    }

    @Override // X.C1217580hgH, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initPresenter();
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rlm);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1217500hg9 c1217500hg9 = new C1217500hg9(context, this, true);
        this.e = c1217500hg9;
        c1217500hg9.LLLLLL(this);
        BaseAdapter<EpisodeData> baseAdapter = this.e;
        if (baseAdapter != null) {
            baseAdapter.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGInputReverse);
        }
        BaseAdapter<EpisodeData> baseAdapter2 = this.e;
        boolean z = baseAdapter2 instanceof C1217500hg9;
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setAdapter(baseAdapter2);
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new GridLayoutManager(getContext(), 5));
        }
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration((RecyclerView.ItemDecoration) this.u.getValue());
        }
        onRefresh();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ff9, viewGroup, false);
    }
}
