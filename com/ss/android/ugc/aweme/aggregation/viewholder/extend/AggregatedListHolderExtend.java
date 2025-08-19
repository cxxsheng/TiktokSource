package com.ss.android.ugc.aweme.aggregation.viewholder.extend;

import X.C1025120cfr;
import X.C1075890dzk;
import X.C1384410m1M;
import X.C1655090t3w;
import X.C1655110t3y;
import X.C1655720t4x;
import X.C1655810t56;
import X.C1657850t8O;
import X.C1658250t92;
import X.C20279914Gs;
import X.C21629419e5;
import X.C21629519e6;
import X.C851203Ed;
import X.InterfaceC1384330m1E;
import X.InterfaceC1654910t3e;
import Y.AObserverS259S0100000_29;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.viewholder.playerprovider.AggregatedListPlayerAbilityProvider;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AggregatedListHolderExtend extends C1384410m1M {
    public final VideoViewHolderProducerParams a;
    public final String b;
    public final AggregatedListPlayerAbilityProvider c;
    public final Function0<InterfaceC1654910t3e> d;
    public InterfaceC1384330m1E e;
    public VideoItemParams f;
    public Aweme g;
    public Aweme h;
    public int i;
    public boolean j;
    public final Lazy k;
    public boolean l;

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final Aweme LJIJI() {
        return this.g;
    }

    public final InterfaceC1654910t3e LJIL() {
        return this.d.invoke();
    }

    public final StoryFeedViewModel LJJI() {
        return (StoryFeedViewModel) this.k.getValue();
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onDestroy() {
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.d.invoke();
        if (interfaceC1654910t3eInvoke != null) {
            interfaceC1654910t3eInvoke.onDestroyView();
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onInstantiateItem() {
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.d.invoke();
        if (interfaceC1654910t3eInvoke != null) {
            interfaceC1654910t3eInvoke.notifyDataSetChanged();
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onPause() {
        IFeedViewHolder iFeedViewHolderLJJ = LJJ();
        if (iFeedViewHolderLJJ != null) {
            iFeedViewHolderLJJ.onPause();
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onResume() {
        IFeedViewHolder iFeedViewHolderLJJ = LJJ();
        if (iFeedViewHolderLJJ != null) {
            iFeedViewHolderLJJ.onResume();
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LIZJ() {
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.d.invoke();
        if (interfaceC1654910t3eInvoke != null) {
            interfaceC1654910t3eInvoke.unBind();
        }
        IFeedViewHolder iFeedViewHolderLJJ = LJJ();
        if (iFeedViewHolderLJJ != null) {
            iFeedViewHolderLJJ.unBind();
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final IFeedViewHolder LJIJJ() {
        IFeedViewHolder currentViewHolder;
        InterfaceC1654910t3e interfaceC1654910t3eLJIL = LJIL();
        if (interfaceC1654910t3eLJIL != null) {
            currentViewHolder = interfaceC1654910t3eLJIL.getCurrentViewHolder();
        } else {
            currentViewHolder = null;
        }
        if (!(currentViewHolder instanceof IFeedViewHolder)) {
            return null;
        }
        return currentViewHolder;
    }

    public final IFeedViewHolder LJJ() {
        IFeedViewHolder currentViewHolder;
        InterfaceC1654910t3e interfaceC1654910t3eInvoke = this.d.invoke();
        if (interfaceC1654910t3eInvoke != null) {
            currentViewHolder = interfaceC1654910t3eInvoke.getCurrentViewHolder();
        } else {
            currentViewHolder = null;
        }
        if (!(currentViewHolder instanceof IFeedViewHolder)) {
            return null;
        }
        return currentViewHolder;
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onViewHolderUnSelected() {
        Aweme aweme;
        String aid;
        String aid2;
        Aweme aweme2;
        String aid3;
        this.l = false;
        StoryFeedViewModel storyFeedViewModelLJJI = LJJI();
        String eventType = null;
        if (storyFeedViewModelLJJI != null && (aweme2 = this.g) != null && (aid3 = aweme2.getAid()) != null) {
            storyFeedViewModelLJJI.f8540O.remove(aid3);
        }
        IFeedViewHolder iFeedViewHolderLJJ = LJJ();
        if (iFeedViewHolderLJJ != null) {
            iFeedViewHolderLJJ.onViewHolderUnSelected();
        }
        StoryFeedViewModel storyFeedViewModelLJJI2 = LJJI();
        if (storyFeedViewModelLJJI2 != null) {
            Aweme aweme3 = this.h;
            int i = this.i;
            Aweme aweme4 = this.g;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            storyFeedViewModelLJJI2.E.setValue(new C1655090t3w(i, aweme3, aid2, false));
        }
        StoryFeedViewModel storyFeedViewModelLJJI3 = LJJI();
        if (storyFeedViewModelLJJI3 != null) {
            Aweme aweme5 = this.g;
            VideoItemParams videoItemParams = this.f;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            }
            storyFeedViewModelLJJI3.LE0(aweme5, eventType, this.h, this.a.LJI.LJI());
        }
        StoryFeedViewModel storyFeedViewModelLJJI4 = LJJI();
        if (storyFeedViewModelLJJI4 != null && (aweme = this.g) != null && (aid = aweme.getAid()) != null) {
            storyFeedViewModelLJJI4.o.remove(aid);
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LIZLLL(boolean z) {
        C1655810t56 feedFamiliarVM;
        QLiveData<Boolean> qLiveData;
        IFeedViewHolder iFeedViewHolderLJJ = LJJ();
        if (iFeedViewHolderLJJ != null && (feedFamiliarVM = iFeedViewHolderLJJ.getFeedFamiliarVM()) != null && (qLiveData = feedFamiliarVM.f3556m) != null) {
            qLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final IFeedViewHolder getViewHolderByAwemeId(String str) {
        IFeedViewHolder viewHolderByAwemeId;
        InterfaceC1654910t3e interfaceC1654910t3eLJIL = LJIL();
        if (interfaceC1654910t3eLJIL != null) {
            viewHolderByAwemeId = interfaceC1654910t3eLJIL.getViewHolderByAwemeId(str);
        } else {
            viewHolderByAwemeId = null;
        }
        if (!(viewHolderByAwemeId instanceof IFeedViewHolder)) {
            return null;
        }
        return viewHolderByAwemeId;
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onHolderPause(int i) {
        FeedItemFragmentVM feedVM;
        QLiveData<Integer> qLiveData;
        IFeedViewHolder iFeedViewHolderLJJ = LJJ();
        if (iFeedViewHolderLJJ != null && (feedVM = iFeedViewHolderLJJ.getFeedVM()) != null && (qLiveData = feedVM.f) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onHolderResume(int i) {
        FeedItemFragmentVM feedVM;
        QLiveData<Integer> qLiveData;
        IFeedViewHolder iFeedViewHolderLJJ = LJJ();
        if (iFeedViewHolderLJJ != null && (feedVM = iFeedViewHolderLJJ.getFeedVM()) != null && (qLiveData = feedVM.e) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }

    public AggregatedListHolderExtend(VideoViewHolderProducerParams mProducerParams) {
        Intrinsics.checkNotNullParameter(mProducerParams, "mProducerParams");
        this.a = mProducerParams;
        this.b = "AggregatedExt";
        AggregatedListPlayerAbilityProvider aggregatedListPlayerAbilityProvider = new AggregatedListPlayerAbilityProvider(mProducerParams, new ALambdaS864S0100000_33(this, 151));
        this.c = aggregatedListPlayerAbilityProvider;
        this.d = aggregatedListPlayerAbilityProvider.LJ;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 148));
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LJIJ(C20279914Gs c20279914Gs) {
        FeedItemFragmentVM feedVM;
        QLiveData<Integer> qLiveData;
        FeedItemFragmentVM feedVM2;
        QLiveData<Integer> doAdaptation;
        IFeedViewHolder iFeedViewHolderLJJ = LJJ();
        if (iFeedViewHolderLJJ != null && (feedVM2 = iFeedViewHolderLJJ.getFeedVM()) != null && (doAdaptation = feedVM2.getDoAdaptation()) != null) {
            doAdaptation.postValue(1);
        }
        IFeedViewHolder iFeedViewHolderLJJ2 = LJJ();
        if (iFeedViewHolderLJJ2 != null && (feedVM = iFeedViewHolderLJJ2.getFeedVM()) != null && (qLiveData = feedVM.q5) != null) {
            qLiveData.setValue(1);
        }
    }

    public final void LJJIFFI(C1075890dzk c1075890dzk) {
        String str;
        C1655110t3y c1655110t3y;
        String aid;
        String aid2;
        InterfaceC1384330m1E interfaceC1384330m1E;
        String aid3 = null;
        if (c1075890dzk != null) {
            str = c1075890dzk.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "on_page_selected") && c1075890dzk != null) {
            Object obj = c1075890dzk.LIZIZ;
            if ((obj instanceof C1655110t3y) && (c1655110t3y = (C1655110t3y) obj) != null) {
                Aweme aweme = c1655110t3y.LIZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!TextUtils.isEmpty(aid)) {
                    Aweme aweme2 = this.h;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    Aweme aweme3 = c1655110t3y.LIZ;
                    if (aweme3 != null) {
                        aid3 = aweme3.getAid();
                    }
                    if (!TextUtils.equals(aid2, aid3) && (interfaceC1384330m1E = this.e) != null) {
                        interfaceC1384330m1E.LIZ(c1655110t3y.LIZ);
                    }
                }
                this.a.LIZJ.onInternalEvent(new C21629419e5(55, c1075890dzk));
            }
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void onViewHolderSelected(int i) {
        int iO90;
        StoryGroupStruct storyGroup;
        String eventType;
        int iVq;
        Aweme aweme;
        String aid;
        String eventType2;
        String mixId;
        String authorUid;
        StoryGroupStruct storyGroup2;
        String recommendAwemeId;
        MixGroupStruct mixGroupStruct;
        this.i = i;
        String aid2 = null;
        if (!this.l && FamiliarFeedService.INSTANCE.isMixWrappedAweme(this.g)) {
            this.l = true;
            VideoItemParams videoItemParams = this.f;
            if (videoItemParams != null) {
                eventType2 = videoItemParams.getEventType();
            } else {
                eventType2 = null;
            }
            Aweme aweme2 = this.g;
            if (aweme2 != null) {
                mixId = aweme2.getMixId();
            } else {
                mixId = null;
            }
            Aweme aweme3 = this.g;
            if (aweme3 != null) {
                authorUid = aweme3.getAuthorUid();
            } else {
                authorUid = null;
            }
            Aweme aweme4 = this.g;
            if (aweme4 != null) {
                storyGroup2 = aweme4.getStoryGroup();
            } else {
                storyGroup2 = null;
            }
            if ((storyGroup2 instanceof MixGroupStruct) && (mixGroupStruct = (MixGroupStruct) storyGroup2) != null) {
                recommendAwemeId = mixGroupStruct.getRecommendAwemeId();
            } else {
                recommendAwemeId = null;
            }
            MixEventExportExtensionKt.LJ(eventType2, mixId, authorUid, aweme4, "multi_video", recommendAwemeId, null, null, null, null, null, null, null, 8128);
        }
        StoryFeedViewModel storyFeedViewModelLJJI = LJJI();
        if (storyFeedViewModelLJJI != null && (aweme = this.g) != null && (aid = aweme.getAid()) != null) {
            storyFeedViewModelLJJI.f8540O.remove(aid);
        }
        IFeedViewHolder iFeedViewHolderLJJ = LJJ();
        if (iFeedViewHolderLJJ != null) {
            iFeedViewHolderLJJ.onViewHolderSelected(i);
        }
        StoryFeedViewModel storyFeedViewModelLJJI2 = LJJI();
        if (storyFeedViewModelLJJI2 != null) {
            Aweme aweme5 = this.g;
            if (C1657850t8O.LIZJ(storyFeedViewModelLJJI2.i) == 5 && aweme5 != null) {
                storyFeedViewModelLJJI2.v.add(aweme5);
            }
        }
        StoryFeedViewModel storyFeedViewModelLJJI3 = LJJI();
        if (storyFeedViewModelLJJI3 != null) {
            Aweme aweme6 = this.h;
            Aweme aweme7 = this.g;
            if (aweme7 != null) {
                aid2 = aweme7.getAid();
            }
            storyFeedViewModelLJJI3.E.setValue(new C1655090t3w(i, aweme6, aid2, true));
        }
        StoryFeedViewModel storyFeedViewModelLJJI4 = LJJI();
        String str = "";
        int total = 0;
        if (storyFeedViewModelLJJI4 != null) {
            Aweme aweme8 = this.g;
            StoryFeedViewModel storyFeedViewModelLJJI5 = LJJI();
            if (storyFeedViewModelLJJI5 != null) {
                iVq = storyFeedViewModelLJJI5.Vq(this.g);
            } else {
                iVq = 0;
            }
            if (aweme8 != null) {
                Integer numValueOf = Integer.valueOf(iVq);
                HashMap<String, Integer> map = storyFeedViewModelLJJI4.q;
                String aid3 = aweme8.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                map.put(aid3, numValueOf);
            }
        }
        StoryFeedViewModel storyFeedViewModelLJJI6 = LJJI();
        if (storyFeedViewModelLJJI6 == null || (iO90 = storyFeedViewModelLJJI6.o90(this.g)) <= 0) {
            Aweme aweme9 = this.g;
            if (aweme9 != null && (storyGroup = aweme9.getStoryGroup()) != null) {
                total = storyGroup.getTotal();
            }
            iO90 = total;
        }
        if (!FamiliarFeedService.INSTANCE.isMixWrappedAweme(this.g)) {
            Aweme aweme10 = this.g;
            String strValueOf = String.valueOf(iO90);
            VideoItemParams videoItemParams2 = this.f;
            if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
                eventType = "";
            }
            String strLJI = this.a.LJI.LJI();
            if (strLJI != null) {
                str = strLJI;
            }
            C1655720t4x.LIZ(aweme10, strValueOf, eventType, str);
        }
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final boolean LJIIIZ(int i, Aweme aweme) {
        C1025120cfr c1025120cfr;
        Aweme awemeSw;
        C1025120cfr c1025120cfr2;
        InterfaceC1654910t3e interfaceC1654910t3eInvoke;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int iLJIJ = 0;
        if (C21629519e6.LJJLIIIJLJLI(aweme)) {
            C1658250t92 c1658250t92 = C1658250t92.LIZ;
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" bind Story ");
            sb.append(aweme.getAid());
            sb.append(", type ");
            sb.append(aweme.getAwemeType());
            c1658250t92.LIZ(str, StringBuilderCache.release(sb));
            this.g = aweme;
            VideoItemParams videoItemParams = this.f;
            if (videoItemParams != null) {
                videoItemParams.LL(true);
            }
            VideoItemParams videoItemParams2 = this.f;
            if (videoItemParams2 != null && (c1025120cfr2 = videoItemParams2.feedItemFragment) != null && (interfaceC1654910t3eInvoke = this.d.invoke()) != null) {
                interfaceC1654910t3eInvoke.LJ(c1025120cfr2);
            }
            InterfaceC1654910t3e interfaceC1654910t3eInvoke2 = this.d.invoke();
            if (interfaceC1654910t3eInvoke2 != null) {
                VideoItemParams videoItemParams3 = this.f;
                if (videoItemParams3 != null) {
                    iLJIJ = videoItemParams3.LJIJ();
                }
                interfaceC1654910t3eInvoke2.bind(aweme, iLJIJ);
            }
            VideoItemParams videoItemParams4 = this.f;
            if (videoItemParams4 != null) {
                videoItemParams4.LLIFFJFJJ(aweme);
            }
            StoryFeedViewModel storyFeedViewModelLJJI = LJJI();
            Aweme aweme2 = null;
            if (storyFeedViewModelLJJI != null && (awemeSw = storyFeedViewModelLJJI.sw(aweme)) != null) {
                awemeSw.setStoryGroup(null);
                aweme2 = awemeSw;
            }
            InterfaceC1384330m1E interfaceC1384330m1E = this.e;
            if (interfaceC1384330m1E != null) {
                interfaceC1384330m1E.LIZ(aweme2);
            }
            return true;
        }
        this.h = aweme;
        VideoItemParams videoItemParams5 = this.f;
        if (videoItemParams5 != null && (c1025120cfr = videoItemParams5.feedItemFragment) != null && !this.j && c1025120cfr.isAdded()) {
            this.j = true;
            Intrinsics.checkNotNull(c1025120cfr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner");
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
            C1655810t56 c1655810t56 = (C1655810t56) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(C1655810t56.class);
            IFeedSlidesPhotosVM feedSlidesPhotosVM = PhotosService.LIZIZ.getFeedSlidesPhotosVM(c1025120cfr);
            c1655810t56.U = new ALambdaS860S0100000_29(this, 112);
            if (feedSlidesPhotosVM != null) {
                feedSlidesPhotosVM.le0(new ALambdaS864S0100000_33(this, 149));
            }
            feedItemFragmentVM.N6 = new ALambdaS864S0100000_33(this, 150);
            c1655810t56.b.observe(c1025120cfr, new AObserverS259S0100000_29(this, 30));
            c1655810t56.s.observe(c1025120cfr, new C851203Ed(new ALambdaS913S0100000_29(this, 84)));
            feedItemFragmentVM.A5.observe(c1025120cfr, new AObserverS259S0100000_29(this, 31));
            feedItemFragmentVM.z5.observe(c1025120cfr, new AObserverS259S0100000_29(this, 32));
            feedItemFragmentVM.B5.observe(c1025120cfr, new AObserverS259S0100000_29(this, 33));
            feedItemFragmentVM.v6.observe(c1025120cfr, new AObserverS259S0100000_29(this, 34));
            feedItemFragmentVM.Q4.observe(c1025120cfr, new AObserverS259S0100000_29(this, 27));
            feedItemFragmentVM.R4.observe(c1025120cfr, new AObserverS259S0100000_29(this, 28));
            feedItemFragmentVM.s5.observe(c1025120cfr, new AObserverS259S0100000_29(this, 29));
        }
        VideoItemParams videoItemParams6 = this.f;
        if (videoItemParams6 != null) {
            videoItemParams6.mBaseFeedPlayerView = this.c.getFeedPlayerView();
        }
        VideoItemParams videoItemParams7 = this.f;
        if (videoItemParams7 != null) {
            videoItemParams7.LJLJI(this.c);
        }
        C1658250t92 c1658250t922 = C1658250t92.LIZ;
        String str2 = this.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" bind not Story ");
        sb2.append(aweme.getAid());
        sb2.append(", type ");
        sb2.append(aweme.getAwemeType());
        c1658250t922.LIZ(str2, StringBuilderCache.release(sb2));
        return false;
    }

    @Override // X.C1384410m1M, X.InterfaceC1652660t01
    public final void LJIILL(C1025120cfr itemFragment, VideoItemParams videoItemParams, InterfaceC1384330m1E ability, IFeedViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.f = videoItemParams;
        this.e = ability;
    }
}
