package com.ss.android.ugc.aweme.discover.alading.video;

import X.C0Y11;
import X.C873300Y7p;
import X.C873350Y7u;
import X.InterfaceC871950Y2k;
import X.InterfaceC872040Y2t;
import X.InterfaceC872300Y3t;
import X.InterfaceC872480Y4l;
import X.InterfaceC872490Y4m;
import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoItemDelegate implements InterfaceC872480Y4l, InterfaceC872490Y4m {
    public final SearchVideoView a;
    public final InterfaceC872300Y3t b;
    public final C0Y11 c;
    public final View d;
    public final Function2<? super SearchVideoView, ? super C873300Y7p, ? extends C873350Y7u> e;
    public InterfaceC871950Y2k f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.InterfaceC872480Y4l
    public final InterfaceC871950Y2k LJJJJL() {
        return this.f;
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        LIZ().LJIIIIZZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        LIZ().LJIIIZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        LIZ().LJJLI();
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        LIZ().onDestroy();
    }

    public final C873300Y7p LIZ() {
        return (C873300Y7p) this.g.getValue();
    }

    @Override // X.InterfaceC872480Y4l
    public final C873350Y7u e() {
        return (C873350Y7u) this.h.getValue();
    }

    @Override // X.InterfaceC872480Y4l
    public final SearchVideoDataProvider getDataProvider() {
        return (SearchVideoDataProvider) this.i.getValue();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        LIZ().LJLJLLL(j);
    }

    @Override // X.InterfaceC872490Y4m
    public final void setAdapterPosition(int i) {
        e().f2538m = i;
    }

    @Override // X.InterfaceC872480Y4l
    public final void LJJLL(InterfaceC871950Y2k interfaceC871950Y2k) {
        this.f = interfaceC871950Y2k;
        SearchVideoDataProvider dataProvider = getDataProvider();
        if (dataProvider != null) {
            dataProvider.p = this.f;
        }
    }

    public /* synthetic */ SearchVideoItemDelegate(SearchVideoView searchVideoView, ImageView imageView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, View view) {
        this(searchVideoView, imageView, interfaceC872300Y3t, a0Var, c0y11, view, null);
    }

    public SearchVideoItemDelegate(SearchVideoView searchVideoView, ImageView imageView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, View mItemView, Function2<? super SearchVideoView, ? super C873300Y7p, ? extends C873350Y7u> function2) {
        SearchPlayerCore searchPlayerCore;
        Intrinsics.checkNotNullParameter(mItemView, "mItemView");
        this.a = searchVideoView;
        this.b = interfaceC872300Y3t;
        this.c = c0y11;
        this.d = mItemView;
        this.e = function2;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 182));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 183));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 181));
        if (searchVideoView != null) {
            InterfaceC872040Y2t core = searchVideoView.getCore();
            if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
                searchPlayerCore.setUseFitType(false);
            }
            SearchVideoDataProvider dataProvider = searchVideoView.getDataProvider();
            if (dataProvider != null) {
                dataProvider.n = e();
            }
            SearchVideoDataProvider dataProvider2 = searchVideoView.getDataProvider();
            if (dataProvider2 != null) {
                dataProvider2.f12094m = a0Var;
            }
            SearchVideoDataProvider dataProvider3 = searchVideoView.getDataProvider();
            if (dataProvider3 != null) {
                dataProvider3.k = c0y11;
            }
            SearchVideoDataProvider dataProvider4 = searchVideoView.getDataProvider();
            if (dataProvider4 != null) {
                dataProvider4.LJ(interfaceC872300Y3t);
            }
            SearchVideoDataProvider dataProvider5 = searchVideoView.getDataProvider();
            if (dataProvider5 != null) {
                dataProvider5.LJFF(mItemView);
            }
            SearchVideoDataProvider dataProvider6 = searchVideoView.getDataProvider();
            if (dataProvider6 != null) {
                dataProvider6.o = LIZ();
            }
            SearchVideoDataProvider dataProvider7 = searchVideoView.getDataProvider();
            if (dataProvider7 != null) {
                dataProvider7.p = this.f;
            }
            SearchVideoDataProvider dataProvider8 = searchVideoView.getDataProvider();
            if (dataProvider8 != null) {
                dataProvider8.v = "general_search";
            }
            searchVideoView.setMCoverView(imageView);
        }
    }
}
