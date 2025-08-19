package com.ss.android.ugc.aweme.discover.alading;

import X.C0YN2;
import X.C1192970h2a;
import X.C2201781Azd;
import X.C2201791Aze;
import X.C2201811Azg;
import X.C887790YlS;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.alading.SearchPlayMusicAladdinViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.CommonAladdin;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.module.SearchPlayMusicAladdinUIModule;
import com.ss.android.ugc.aweme.discover.mixfeed.quick.viewmodel.PlayListsViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdinPlayList;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SearchPlayMusicAladdinViewHolder extends AbsSearchViewHolder implements InterfaceC873680Y9b {
    public static final /* synthetic */ int s = 0;
    public final InterfaceC872300Y3t h;
    public final a0 i;
    public final QUIManager j;
    public final Lazy k;
    public final C2201781Azd l;

    /* renamed from: m, reason: collision with root package name */
    public String f9340m;
    public boolean n;
    public final C2201811Azg o;
    public final Lazy p;
    public final Lazy q;
    public boolean r;

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final ScrollStateObserver m2() {
        return null;
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final PlayListsViewModel u2() {
        return (PlayListsViewModel) this.k.getValue();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        PlayListsViewModel playListsViewModelU2 = u2();
        if (playListsViewModelU2 != null) {
            playListsViewModelU2.pauseMusic();
        }
        PlayListsViewModel playListsViewModelU22 = u2();
        if (playListsViewModelU22 != null) {
            playListsViewModelU22.Zk1().LJJII(false);
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        IMusicListPlayerController iMusicListPlayerControllerZk1;
        PlayListsViewModel playListsViewModelU2 = u2();
        if (playListsViewModelU2 != null && playListsViewModelU2.k) {
            PlayListsViewModel playListsViewModelU22 = u2();
            if (playListsViewModelU22 != null && (iMusicListPlayerControllerZk1 = playListsViewModelU22.Zk1()) != null) {
                iMusicListPlayerControllerZk1.LJIIZILJ();
                return;
            }
            return;
        }
        PlayListsViewModel playListsViewModelU23 = u2();
        if (playListsViewModelU23 != null) {
            playListsViewModelU23.pauseMusic();
        }
        PlayListsViewModel playListsViewModelU24 = u2();
        if (playListsViewModelU24 != null) {
            playListsViewModelU24.pauseMusic();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        PlayListsViewModel playListsViewModelU2 = u2();
        if (playListsViewModelU2 != null && playListsViewModelU2.l) {
            return;
        }
        PlayListsViewModel playListsViewModelU22 = u2();
        if (playListsViewModelU22 != null) {
            playListsViewModelU22.bl1();
        }
        PlayListsViewModel playListsViewModelU23 = u2();
        if (playListsViewModelU23 != null) {
            playListsViewModelU23.Zk1().LJJII(true);
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
        PlayListsViewModel playListsViewModelU2;
        C2201781Azd c2201781Azd;
        PlayListsViewModel playListsViewModelU22;
        IMusicListPlayerController iMusicListPlayerControllerZk1;
        if (this.n && (playListsViewModelU2 = u2()) != null && !playListsViewModelU2.l && t2() && (c2201781Azd = this.l) != null && c2201781Azd.a == 16 && (playListsViewModelU22 = u2()) != null && (iMusicListPlayerControllerZk1 = playListsViewModelU22.Zk1()) != null) {
            iMusicListPlayerControllerZk1.resume();
        }
    }

    public final boolean t2() {
        NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        SearchIntermediateViewModel searchIntermediateViewModel = (SearchIntermediateViewModel) this.p.getValue();
        if (searchIntermediateViewModel == null || (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) == null || (value = nextLiveDataYl1.getValue()) == null || value.intValue() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        PlayListsViewModel playListsViewModelU2;
        Long lValueOf;
        IMusicListPlayerController iMusicListPlayerControllerZk1;
        com.bytedance.ies.sdk.widgets.NextLiveData<Long> nextLiveData;
        IMusicListPlayerController iMusicListPlayerControllerZk12;
        PlayListsViewModel playListsViewModelU22 = u2();
        if (playListsViewModelU22 != null && playListsViewModelU22.k) {
            this.r = true;
            PlayListsViewModel playListsViewModelU23 = u2();
            if (playListsViewModelU23 != null) {
                playListsViewModelU23.k = false;
            }
            PlayListsViewModel playListsViewModelU24 = u2();
            if (playListsViewModelU24 != null && (iMusicListPlayerControllerZk12 = playListsViewModelU24.Zk1()) != null) {
                lValueOf = Long.valueOf(iMusicListPlayerControllerZk12.getCurrentPlaybackTime());
            } else {
                lValueOf = null;
            }
            PlayListsViewModel playListsViewModelU25 = u2();
            if (playListsViewModelU25 != null && (nextLiveData = playListsViewModelU25.i) != null) {
                nextLiveData.postValue(lValueOf);
            }
            PlayListsViewModel playListsViewModelU26 = u2();
            if (playListsViewModelU26 != null && (iMusicListPlayerControllerZk1 = playListsViewModelU26.Zk1()) != null) {
                iMusicListPlayerControllerZk1.LJIJI();
                return;
            }
            return;
        }
        this.r = false;
        if (this.n) {
            return;
        }
        PlayListsViewModel playListsViewModelU27 = u2();
        if ((playListsViewModelU27 == null || !playListsViewModelU27.l || t2()) && (playListsViewModelU2 = u2()) != null) {
            playListsViewModelU2.bl1();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        a0 a0Var = this.i;
        if (a0Var != null) {
            a0Var.LJIJI(this.l);
        }
        SearchMediaCenter.LIZ.LJIILJJIL(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        PlayListsViewModel playListsViewModelU2 = u2();
        if (playListsViewModelU2 != null) {
            playListsViewModelU2.pauseMusic();
        }
        SearchMediaCenter.LIZ.LJIJ(this);
    }

    public final void s2(SearchMixFeed searchMixFeed) {
        String docId;
        List<SearchMusicAladdinPlayList> listLJII;
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        CommonAladdin commonAladdin = searchMixFeed.getCommonAladdin();
        if (commonAladdin == null || (docId = commonAladdin.getDocId()) == null) {
            docId = "";
        }
        this.f9340m = docId;
        PlayListsViewModel playListsViewModelU2 = u2();
        if (playListsViewModelU2 != null) {
            playListsViewModelU2.Zk1().LJJIII(PlaybackStatus.STOPPED);
            playListsViewModelU2.k = false;
            playListsViewModelU2.l = false;
            playListsViewModelU2.f9432m = false;
            playListsViewModelU2.q = false;
            playListsViewModelU2.n = 0;
            playListsViewModelU2.o = 0L;
            if (!EventBusWrapper.isRegistered(playListsViewModelU2)) {
                EventBusWrapper.register(playListsViewModelU2);
            }
        }
        PlayListsViewModel playListsViewModelU22 = u2();
        if (playListsViewModelU22 != null) {
            playListsViewModelU22.r = new ALambdaS877S0100000_46(this, 333);
        }
        LJJJIL().LJIL = new ALambdaS930S0100000_46(this, 182);
        C887790YlS searchCardInfo = searchMixFeed.getSearchCardInfo();
        if (searchCardInfo != null && (listLJII = searchCardInfo.LJII()) != null) {
            QUIManager qUIManager = this.j;
            j2();
            qUIManager.bind(SearchPlayMusicAladdinUIModule.class, new C2201791Aze(listLJII, this.i, this.l, LJJJIL()));
        }
        C1192970h2a.LIZ(this.itemView, new Runnable() { // from class: X.1Azf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PlayListsViewModel playListsViewModelU23 = this.a.u2();
                if (playListsViewModelU23 != null) {
                    playListsViewModelU23.al1(null);
                }
                PlayListsViewModel playListsViewModelU24 = this.a.u2();
                if (playListsViewModelU24 != null) {
                    playListsViewModelU24.al1("music_player");
                }
                PlayListsViewModel playListsViewModelU25 = this.a.u2();
                if (playListsViewModelU25 != null) {
                    playListsViewModelU25.al1("list");
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Azd] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1Azg, com.ss.android.ugc.aweme.utils.ActivityStack$OnAppBackGroundListener] */
    public SearchPlayMusicAladdinViewHolder(FrameLayout itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = interfaceC872300Y3t;
        this.i = a0Var;
        QUIManager qUIManager = new QUIManager();
        this.j = qUIManager;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 334));
        this.f9340m = "";
        ?? r3 = new ActivityStack.OnAppBackGroundListener() { // from class: X.1Azg
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                this.a.n = true;
            }
        };
        this.o = r3;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 174));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(itemView, 58));
        SearchPlayMusicAladdinUIModule searchPlayMusicAladdinUIModule = new SearchPlayMusicAladdinUIModule(itemView);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(searchPlayMusicAladdinUIModule, context);
        ActivityStack.addAppBackGroundListener(r3);
        this.l = new ScrollStateObserver() { // from class: X.1Azd
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
            public final void LJ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final String LJIIL() {
                return "SearchMusicAladdinVH";
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final int LJIIJJI() {
                return this.j.j2();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJ() {
                this.j.LJIIIZ();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final Rect getLocation() {
                SearchPlayMusicAladdinViewHolder searchPlayMusicAladdinViewHolder = this.j;
                searchPlayMusicAladdinViewHolder.getClass();
                int[] iArr = new int[2];
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(searchPlayMusicAladdinViewHolder.itemView, iArr);
                int i = iArr[0];
                rect.set(i, iArr[1], searchPlayMusicAladdinViewHolder.itemView.getWidth() + i, iArr[1] + searchPlayMusicAladdinViewHolder.itemView.getHeight());
                return rect;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJLI(int i) {
                if (this.j.t2()) {
                    this.j.LJJLIIIJLJLI();
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJI(int i) {
                SearchPlayMusicAladdinViewHolder searchPlayMusicAladdinViewHolder = this.j;
                if (searchPlayMusicAladdinViewHolder.r) {
                    return;
                }
                if (searchPlayMusicAladdinViewHolder.n) {
                    searchPlayMusicAladdinViewHolder.n = false;
                } else if (searchPlayMusicAladdinViewHolder.t2()) {
                    this.j.LJJLIIIJLJLI();
                }
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ao2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        C0YN2.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 16, true, true, true, true);
    }
}
