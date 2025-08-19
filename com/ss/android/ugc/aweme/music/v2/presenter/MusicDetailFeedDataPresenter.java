package com.ss.android.ugc.aweme.music.v2.presenter;

import X.C1315180kDh;
import X.C1336660kmL;
import X.C1336750kmU;
import X.C1336760kmV;
import X.C1336780kmX;
import X.C1336790kmY;
import X.C1336800kmZ;
import X.C1336870kmg;
import X.C510270Jt0;
import X.InterfaceC1017920cUF;
import X.InterfaceC1336850kme;
import X.InterfaceC1336960kmp;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.model.MusicDetailAwemeModel;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailFeedViewModel;
import com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRVAdapter;
import com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailFeedDataPresenter implements InterfaceC1336960kmp {
    public final MusicDetailFragmentData LIZ;
    public final LifecycleOwner LIZIZ;
    public final ViewModelProvider LIZJ;
    public List<C1336780kmX> LIZLLL;
    public List<C1336790kmY> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public MusicDetailRecyclerView LJII;
    public MusicDetailRVAdapter LJIIIIZZ;
    public final boolean LJIIIZ;

    @Override // X.InterfaceC1336960kmp
    public final List<C1336780kmX> LIZ() {
        return this.LIZLLL;
    }

    public final MusicDetailFeedViewModel LIZJ() {
        return (MusicDetailFeedViewModel) this.LJFF.getValue();
    }

    public final C1336660kmL LIZLLL() {
        return (C1336660kmL) this.LJI.getValue();
    }

    public final MusicDetailAwemeModel LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Iterator it = CollectionsKt___CollectionsKt.plus((Collection) this.LIZLLL, (Iterable) this.LJ).iterator();
        while (it.hasNext()) {
            MusicDetailAwemeModel musicDetailAwemeModelLIZ = ((InterfaceC1336850kme) it.next()).LIZ();
            if (musicDetailAwemeModelLIZ != null && (aweme == musicDetailAwemeModelLIZ.LIZ() || Intrinsics.areEqual(aweme.getAid(), musicDetailAwemeModelLIZ.LIZ().getAid()))) {
                return musicDetailAwemeModelLIZ;
            }
        }
        return null;
    }

    public final void LJ(View root) {
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(root, "root");
        LIZJ().a = this.LIZ;
        MusicDetailFeedViewModel musicDetailFeedViewModelLIZJ = LIZJ();
        C1336760kmV c1336760kmV = new C1336760kmV();
        musicDetailFeedViewModelLIZJ.getClass();
        musicDetailFeedViewModelLIZJ.b.bindModel(c1336760kmV);
        LIZLLL().a = this.LIZ;
        C1336660kmL c1336660kmLLIZLLL = LIZLLL();
        C1336750kmU c1336750kmU = new C1336750kmU(this);
        c1336660kmLLIZLLL.getClass();
        c1336660kmLLIZLLL.b.bindModel(c1336750kmU);
        MusicDetailRecyclerView musicDetailRecyclerView = (MusicDetailRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.rsg);
        this.LJII = musicDetailRecyclerView;
        MusicDetailRVAdapter musicDetailRVAdapter = null;
        if (musicDetailRecyclerView != null) {
            adapter = musicDetailRecyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (adapter instanceof MusicDetailRVAdapter) {
            musicDetailRVAdapter = (MusicDetailRVAdapter) adapter;
        }
        this.LJIIIIZZ = musicDetailRVAdapter;
        MusicDetailRecyclerView musicDetailRecyclerView2 = this.LJII;
        if (musicDetailRecyclerView2 != null) {
            if (musicDetailRVAdapter != null) {
                musicDetailRVAdapter.k = new MusicDetailFeedDataPresenter$initLoadMore$1$1(this);
            }
            if (!C1336870kmg.LIZ()) {
                C1315180kDh.LIZ(musicDetailRecyclerView2, new InterfaceC1017920cUF() { // from class: X.0kma
                    @Override // X.InterfaceC1017920cUF
                    public final void handleHasMore(boolean z) {
                    }

                    @Override // X.InterfaceC1017920cUF
                    public final void preload() {
                        this.a.LIZJ().Zk1(true);
                    }

                    @Override // X.InterfaceC1017920cUF
                    public final boolean hasMore() {
                        List<Aweme> items;
                        MusicAwemeList value;
                        MusicAwemeList value2 = this.a.LIZJ().c.getValue();
                        if (value2 != null) {
                            items = value2.getItems();
                        } else {
                            items = null;
                        }
                        if (items == null || items.isEmpty() || (value = this.a.LIZJ().c.getValue()) == null || !value.isHasMore()) {
                            return false;
                        }
                        return true;
                    }
                });
            } else {
                C1315180kDh.LIZ(musicDetailRecyclerView2, new InterfaceC1017920cUF() { // from class: X.0kmW
                    @Override // X.InterfaceC1017920cUF
                    public final void handleHasMore(boolean z) {
                    }

                    @Override // X.InterfaceC1017920cUF
                    public final void preload() {
                        if (!NullableExtensionsKt.LIZ(this.a.LIZLLL().g.getValue())) {
                            this.a.LIZJ().Zk1(true);
                        } else {
                            this.a.LIZLLL().Yk1(true);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1017920cUF
                    public final boolean hasMore() {
                        List<Aweme> items;
                        MusicAwemeList value;
                        if (!NullableExtensionsKt.LIZ(this.a.LIZLLL().g.getValue())) {
                            MusicAwemeList value2 = this.a.LIZJ().c.getValue();
                            if (value2 == null || (items = value2.getItems()) == null || items.isEmpty() || (value = this.a.LIZJ().c.getValue()) == null || !value.isHasMore()) {
                                return false;
                            }
                        } else {
                            List<C1336790kmY> value3 = this.a.LIZLLL().c.getValue();
                            if (value3 == null || value3.isEmpty() || !((AbstractC1023460cdB) this.a.LIZLLL().b.getModel()).isHasMore()) {
                                return false;
                            }
                        }
                        return true;
                    }
                });
            }
        }
        LIZJ().c.observe(this.LIZIZ, new C510270Jt0(new ALambdaS912S0100000_28(this, 271)));
        LIZLLL().c.observe(this.LIZIZ, new C510270Jt0(new ALambdaS912S0100000_28(this, 272)));
        LIZJ().d.observe(this.LIZIZ, new C510270Jt0(new ALambdaS912S0100000_28(this, 273)));
        LIZLLL().h.observe(this.LIZIZ, new C510270Jt0(new ALambdaS912S0100000_28(this, 274)));
    }

    public MusicDetailFeedDataPresenter(MusicDetailFragmentData pageData, LifecycleOwner lifecycleOwner, ViewModelProvider viewModelProvider) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        this.LIZ = pageData;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = viewModelProvider;
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 451));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 452));
        this.LJIIIZ = C1336800kmZ.LJI(pageData);
    }
}
