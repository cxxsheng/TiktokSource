package com.ss.android.ugc.aweme.memories.player;

import X.C1075890dzk;
import X.C1381520lwh;
import X.C1386760m59;
import X.C1387700m6f;
import X.C1387850m6u;
import X.C1387920m71;
import X.C1387970m76;
import X.C1655110t3y;
import X.C1655810t56;
import X.C1680020ti9;
import X.C1690660tzJ;
import X.C960780b05;
import X.InterfaceC1386740m57;
import X.InterfaceC1657860t8P;
import X.InterfaceC2195308c8;
import X.InterfaceC2238708j8;
import Y.AObserverS259S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.vm.HorizonLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.PlayerHorizontalSwitchParam;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.memories.data.IThumbnailFling;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.player.MemoriesPlayerView;
import com.ss.android.ugc.aweme.memories.player.model.MemoriesFeedParams;
import com.ss.android.ugc.aweme.memories.settings.MemoriesPlayerPermissionTimeLimit;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS45S0301000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class MemoriesPlayerView extends BaseMemoriesPlayerView implements ViewPager.OnPageChangeListener, InterfaceC1386740m57 {
    public QPlayVM A;
    public boolean B;
    public int C;
    public Integer D;
    public final AtomicBoolean E;
    public int F;
    public Integer G;
    public Integer H;
    public final ViewGroup g;
    public final VideoViewHolderProducerParams h;
    public final Context i;
    public final View j;
    public final MemoriesViewPager k;
    public final CoverImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f11228m;
    public final InterfaceC1657860t8P n;
    public final float o;
    public final C1386760m59 p;
    public final C1387850m6u q;
    public final MemoriesFeedsAdapter r;
    public final C1387920m71 s;

    /* renamed from: t, reason: collision with root package name */
    public IFeedViewHolder f11229t;
    public C1655110t3y u;
    public boolean v;
    public boolean w;
    public int x;
    public FeedItemFragmentVM y;
    public C1655810t56 z;

    @Override // X.InterfaceC1386730m56
    public final void LJJJJJL(Memento memento) {
    }

    @Override // X.InterfaceC1386750m58
    public final void LJJLIIIJJIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1386730m56
    public final void LLFII() {
    }

    @Override // X.InterfaceC1386750m58
    public final void b() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final IFeedViewHolder LIZJ() {
        if (LJJIJIIJI(this.k.getCurrentItem(), this.f11229t)) {
            return this.f11229t;
        }
        for (int childCount = this.k.getChildCount() - 1; -1 < childCount; childCount--) {
            IFeedViewHolder iFeedViewHolderLJJJZ = this.r.LJJJZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.k, childCount));
            if (LJJIJIIJI(this.k.getCurrentItem(), iFeedViewHolderLJJJZ)) {
                return iFeedViewHolderLJJJZ;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIILJJIL() {
        IFeedViewHolder iFeedViewHolder;
        LJJ();
        MemoriesDataCenter.LJIIIIZZ(this);
        for (int childCount = this.k.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.k, childCount);
            Object tag = null;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.iij);
            }
            if ((tag instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) tag) != null) {
                iFeedViewHolder.onDestroyView();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJIILIIL() {
        FragmentActivity fragmentActivity;
        Object next;
        PlaceholderAweme placeholderAweme;
        int iVq = this.n.Vq(this.e);
        List<Aweme> awemes = this.n.MG(this.e);
        C1386760m59 c1386760m59 = this.p;
        c1386760m59.getClass();
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        Iterator<T> it = awemes.iterator();
        while (true) {
            fragmentActivity = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof PlaceholderAweme) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof PlaceholderAweme) || (placeholderAweme = (PlaceholderAweme) next) == null) {
            placeholderAweme = new PlaceholderAweme();
        }
        c1386760m59.LIZIZ = placeholderAweme;
        this.f11229t = null;
        this.r.setData(awemes);
        LJJIL(this, awemes.size(), iVq);
        LJJIJLIJ(Integer.valueOf(iVq), false);
        this.h.LIZLLL.feedPlayerContext();
        Activity activityP = this.h.LIZLLL.getActivityP();
        if (activityP instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityP;
        }
        IFeedViewHolder currentViewHolderP = this.h.LIZLLL.getCurrentViewHolderP();
        if (fragmentActivity != null && MemoriesPlayerPermissionTimeLimit.LIZ() >= 0 && C1381520lwh.LIZ()) {
            this.p.LIZ(fragmentActivity, currentViewHolderP, "start_play", AFLambdaS327S0000000_29.get$arr$(395), AFLambdaS387S0000000_29.get$arr$(134));
        }
    }

    @Override // X.InterfaceC1386750m58
    public final void LLLLZ(List<Memento> appendList) {
        Intrinsics.checkNotNullParameter(appendList, "appendList");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final IFeedViewHolder LJIIJJI(String str) {
        Object tag;
        IFeedViewHolder iFeedViewHolder;
        String aid;
        Aweme originalAweme;
        String aid2;
        Aweme originalAweme2;
        if (str != null) {
            IFeedViewHolder iFeedViewHolder2 = this.f11229t;
            if (iFeedViewHolder2 != null && (originalAweme2 = iFeedViewHolder2.getOriginalAweme()) != null) {
                aid2 = originalAweme2.getAid();
            } else {
                aid2 = null;
            }
            if (TextUtils.equals(aid2, str)) {
                return this.f11229t;
            }
        }
        for (int childCount = this.k.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.k, childCount);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(R.id.iij);
            } else {
                tag = null;
            }
            if (tag instanceof IFeedViewHolder) {
                iFeedViewHolder = (IFeedViewHolder) tag;
            } else {
                iFeedViewHolder = null;
            }
            if (str != null) {
                if (iFeedViewHolder != null && (originalAweme = iFeedViewHolder.getOriginalAweme()) != null) {
                    aid = originalAweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, str)) {
                    return iFeedViewHolder;
                }
            }
        }
        return null;
    }

    public final void LJJIZ(List<StoryStruct> list) {
        String aid;
        FeedItemFragmentVM feedVM;
        QLiveData<Pair<Integer, Boolean>> qLiveData;
        PlaceholderAweme placeholderAweme = this.p.LIZIZ;
        if (placeholderAweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPlaceholderAweme");
            placeholderAweme = null;
        }
        placeholderAweme.setType(PlaceholderAweme.StatusType.EMPTY);
        Aweme aweme = this.e;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        placeholderAweme.setStoryWrappedAwemeId(aid);
        list.add(new StoryStruct(placeholderAweme, false));
        this.n.wV0(placeholderAweme, placeholderAweme.getStoryWrappedAwemeId());
        IFeedViewHolder currentViewHolderP = this.h.LIZLLL.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.f6) != null) {
            qLiveData.setValue(new Pair<>(0, Boolean.FALSE));
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        IFeedViewHolder iFeedViewHolderLIZJ = LIZJ();
        if (i != 0) {
            if (i == 1 || i == 2) {
                if (iFeedViewHolderLIZJ != null) {
                    InterfaceC2195308c8 feedUGView = iFeedViewHolderLIZJ.getFeedUGView();
                    if (feedUGView != null) {
                        feedUGView.LIZLLL();
                    }
                    InterfaceC2195308c8 feedUGView2 = iFeedViewHolderLIZJ.getFeedUGView();
                    if (feedUGView2 != null) {
                        feedUGView2.LIZ();
                    }
                    iFeedViewHolderLIZJ.tryStopAnimationWhenScrollStart();
                }
                if (i == 1) {
                    this.w = true;
                }
            }
        } else {
            if (iFeedViewHolderLIZJ != null) {
                iFeedViewHolderLIZJ.tryStartAnimationWhenScrolledIdle(i);
                InterfaceC2195308c8 feedUGView3 = iFeedViewHolderLIZJ.getFeedUGView();
                if (feedUGView3 != null) {
                    feedUGView3.LJ();
                }
            }
            C1387920m71 c1387920m71 = this.s;
            c1387920m71.LIZJ = false;
            c1387920m71.LIZ.LIZLLL = false;
            this.w = false;
            LJJIJLIJ(null, false);
        }
        this.x = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJIIJ(Fragment fragment) {
        QLiveData<Integer> qLiveData;
        QLiveData<C1690660tzJ> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isAdded()) {
            QViewModelOwner qViewModelOwner = (QViewModelOwner) fragment;
            this.y = (FeedItemFragmentVM) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(FeedItemFragmentVM.class);
            this.z = (C1655810t56) ViewModelProviders.of(fragment, qViewModelOwner.getFactory()).get(C1655810t56.class);
            if (this.B) {
                return;
            }
            this.B = true;
            FeedItemFragmentVM feedItemFragmentVM = this.y;
            if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.K4) != null) {
                qLiveData2.observe(fragment, new AObserverS259S0100000_29(this, 111));
            }
            this.A = (QPlayVM) ViewModelProviders.of(this.h.LJ).get(QPlayVM.class);
            FeedPlayerContext feedPlayerContext = this.h.LIZLLL.feedPlayerContext();
            Object context = fragment.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            feedPlayerContext.observer((LifecycleOwner) context, new FeedPlayContextObserver() { // from class: X.0mLq
                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                public final long getFeedPlayerContextFlags() {
                    return FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.FLAG_PausePlay;
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Na(FeedResumePlayParam feedResumePlayParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                    FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                    FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                    FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                    FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void wm(FeedResumeParam feedResumeParam) {
                    FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yF(boolean z) {
                    FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void I1(FeedTryPreRenderParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void In(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Ks(FeedSeekStartParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void OG(FeedPlayReadyParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void PJ(FeedSeekEndParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void SL(FeedSubtitleInfoParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void a4(FeedPlayStopParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void yD(FeedResumePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void LI(FeedPausePlayParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    C1387700m6f.LJ("onPausePlay");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void eN(FeedPlayingParam param) {
                    String aid;
                    QLiveData<Boolean> qLiveData3;
                    QLiveData<Integer> qLiveData4;
                    Intrinsics.checkNotNullParameter(param, "param");
                    MemoriesPlayerView memoriesPlayerView = this.a;
                    Aweme item = memoriesPlayerView.r.getItem(memoriesPlayerView.C);
                    if (item != null) {
                        aid = item.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, param.getId())) {
                        FeedItemFragmentVM feedItemFragmentVM2 = this.a.y;
                        if (feedItemFragmentVM2 != null && (qLiveData4 = feedItemFragmentVM2.g6) != null) {
                            qLiveData4.setValue(1);
                        }
                        FeedItemFragmentVM feedItemFragmentVM3 = this.a.y;
                        if (feedItemFragmentVM3 != null && (qLiveData3 = feedItemFragmentVM3.i6) != null) {
                            qLiveData3.setValue(Boolean.FALSE);
                        }
                    }
                    C1387700m6f.LJ("onPlaying");
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                    FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                }

                @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(param, "param");
                }
            });
            FeedItemFragmentVM feedItemFragmentVM2 = this.y;
            if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.g6) != null) {
                Object context2 = fragment.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                qLiveData.observe((LifecycleOwner) context2, new AObserverS259S0100000_29(this, 112));
            }
        }
    }

    public final void LJJJ(PlaceholderAweme.StatusType viewType) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        PlaceholderAweme placeholderAweme = null;
        if (CollectionsKt___CollectionsKt.lastOrNull((List) this.n.MG(this.e)) instanceof PlaceholderAweme) {
            PlaceholderAweme.StatusType statusType = PlaceholderAweme.StatusType.DEFAULT;
            if (viewType != statusType && viewType != PlaceholderAweme.StatusType.REQUEST_PERMISSION) {
                C1386760m59 c1386760m59 = this.p;
                if (viewType == PlaceholderAweme.StatusType.EMPTY) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1386760m59.LIZIZ(z2);
            }
            Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) this.n.MG(this.e));
            Intrinsics.checkNotNull(objLast, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PlaceholderAweme");
            ((PlaceholderAweme) objLast).setType(viewType);
            PlaceholderAweme placeholderAweme2 = this.p.LIZIZ;
            if (placeholderAweme2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPlaceholderAweme");
                placeholderAweme2 = null;
            }
            IFeedViewHolder iFeedViewHolderLJIIJJI = LJIIJJI(placeholderAweme2.getAid());
            if (iFeedViewHolderLJIIJJI != null) {
                PlaceholderAweme placeholderAweme3 = this.p.LIZIZ;
                if (placeholderAweme3 != null) {
                    placeholderAweme = placeholderAweme3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("mPlaceholderAweme");
                }
                iFeedViewHolderLJIIJJI.bind(placeholderAweme);
            }
            if (viewType != statusType) {
                C1386760m59 c1386760m592 = this.p;
                if (viewType == PlaceholderAweme.StatusType.NET_ERROR) {
                    z = true;
                } else {
                    z = false;
                }
                if (!c1386760m592.LJI) {
                    c1386760m592.LJI = true;
                    MemoriesPlayerMob.LJIJ(System.currentTimeMillis() - c1386760m592.LJ, false, z);
                    return;
                }
                return;
            }
            return;
        }
        Aweme[] awemeArr = new Aweme[1];
        PlaceholderAweme placeholderAweme4 = this.p.LIZIZ;
        if (placeholderAweme4 != null) {
            placeholderAweme = placeholderAweme4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mPlaceholderAweme");
        }
        placeholderAweme.setType(viewType);
        awemeArr[0] = placeholderAweme;
        LLJJJJ(CollectionsKt__CollectionsKt.arrayListOf(awemeArr), false);
    }

    @Override // X.InterfaceC1386730m56
    public final void LLLLIIIILLL(String str) {
        Aweme aweme;
        StoryGroupStruct storyGroup;
        List<StoryStruct> storyList;
        String aid;
        String storyWrappedAwemeId;
        StoryGroupStruct storyGroup2;
        int size;
        StoryGroupStruct storyGroup3;
        List<StoryStruct> storyList2;
        if (str == null) {
            return;
        }
        IFeedViewHolder iFeedViewHolderLIZJ = LIZJ();
        String aid2 = null;
        if (iFeedViewHolderLIZJ != null) {
            aweme = iFeedViewHolderLIZJ.getAweme();
        } else {
            aweme = null;
        }
        Aweme aweme2 = this.e;
        if (aweme2 != null && (storyGroup = aweme2.getStoryGroup()) != null && (storyList = storyGroup.getStoryList()) != null) {
            Iterator<StoryStruct> it = storyList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Aweme story = it.next().getStory();
                if (story != null) {
                    aid = story.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, str)) {
                    if (i >= 0 && i <= storyList.size() - 1) {
                        StoryStruct storyStruct = storyList.get(i);
                        storyList.remove(i);
                        InterfaceC1657860t8P interfaceC1657860t8P = this.n;
                        Aweme story2 = storyStruct.getStory();
                        if (story2 != null) {
                            storyWrappedAwemeId = story2.getStoryWrappedAwemeId();
                        } else {
                            storyWrappedAwemeId = null;
                        }
                        interfaceC1657860t8P.Sn(storyStruct.getStory(), storyWrappedAwemeId, null, false);
                        if (storyList.isEmpty()) {
                            LJJIZ(storyList);
                        }
                        Aweme aweme3 = this.e;
                        if (aweme3 != null && (storyGroup2 = aweme3.getStoryGroup()) != null) {
                            Aweme aweme4 = this.e;
                            if (aweme4 != null && (storyGroup3 = aweme4.getStoryGroup()) != null && (storyList2 = storyGroup3.getStoryList()) != null) {
                                size = storyList2.size();
                            } else {
                                size = 0;
                            }
                            storyGroup2.setTotal(size);
                        }
                        List<Aweme> listMG = this.n.MG(this.e);
                        this.f11229t = null;
                        this.r.setData(listMG);
                        String aid3 = listMG.get(0).getAid();
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        }
                        if (!TextUtils.equals(aid3, aid2)) {
                            onPageSelected(0);
                        }
                        LJJIJLIJ(0, false);
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        String aid;
        String aid2;
        boolean z;
        int size;
        int i2;
        InterfaceC2195308c8 feedUGView;
        VideoViewHolder videoViewHolder;
        View viewLJJJJZI;
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        FeedItemFragmentVM feedItemFragmentVM = this.y;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.g6) != null) {
            qLiveData2.setValue(1);
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.y;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.i6) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        int iIntValue = 0;
        this.h.LIZLLL.feedPlayerContext().LJJIJIL(this.r.getItem(this.C), false);
        IFeedViewHolder iFeedViewHolderLIZJ = LIZJ();
        this.f11229t = iFeedViewHolderLIZJ;
        if ((iFeedViewHolderLIZJ instanceof VideoViewHolder) && (videoViewHolder = (VideoViewHolder) iFeedViewHolderLIZJ) != null && (viewLJJJJZI = videoViewHolder.LJJJJZI(R.id.ikp)) != null) {
            viewLJJJJZI.setVisibility(8);
        }
        boolean z2 = this.w;
        int i3 = this.C;
        this.C = i;
        IFeedViewHolder iFeedViewHolder = this.f11229t;
        if (iFeedViewHolder != null && (feedUGView = iFeedViewHolder.getFeedUGView()) != null) {
            feedUGView.LJ();
        }
        this.n.XV0(this.C, this.e);
        Aweme item = this.r.getItem(i);
        if (item != null && (aid = item.getAid()) != null && aid.length() != 0) {
            Integer numValueOf = this.H;
            if (numValueOf == null) {
                C1386760m59 c1386760m59 = this.p;
                if (this.C > i3) {
                    z = true;
                } else {
                    z = false;
                }
                c1386760m59.getClass();
                if ((!item.isMultiImage() && !item.isImage()) || !z2) {
                    numValueOf = null;
                } else {
                    if (z) {
                        i2 = 0;
                    } else {
                        List<ImageUrlStruct> list = item.images;
                        if (list != null) {
                            size = list.size();
                        } else {
                            size = 1;
                        }
                        i2 = size - 1;
                    }
                    numValueOf = Integer.valueOf(i2);
                }
            }
            this.H = numValueOf;
            Aweme aweme = this.e;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            C1655110t3y c1655110t3y = new C1655110t3y(aid2, item, i);
            c1655110t3y.LIZLLL = i3;
            c1655110t3y.LJ = z2;
            c1655110t3y.LJFF = this.H;
            this.u = c1655110t3y;
            if (i3 != i) {
                InterfaceC1657860t8P interfaceC1657860t8P = this.n;
                Intrinsics.checkNotNull(c1655110t3y);
                interfaceC1657860t8P.Dv0(c1655110t3y);
            }
            Integer num = this.H;
            if (num != null) {
                iIntValue = num.intValue();
            }
            LJJIJIL(i, iIntValue, item, "selected", !z2);
            this.H = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LIZIZ(Aweme aweme, int i) {
        this.k.addOnPageChangeListener(this);
        MemoriesDataCenter.LJ(this);
        this.v = true;
        this.e = aweme;
        this.n.px(aweme, false, null);
        this.r.P = this.e;
    }

    public final boolean LJJIJIIJI(int i, IFeedViewHolder iFeedViewHolder) {
        Aweme item;
        int length;
        String aid;
        if (iFeedViewHolder == null || (item = this.r.getItem(i)) == null) {
            return false;
        }
        String aid2 = item.getAid();
        if (aid2 != null) {
            length = aid2.length();
        } else {
            length = 0;
        }
        FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
        if (length > familiarFeedService.getFamiliarStoryService().LJIJ()) {
            String aid3 = item.getAid();
            Aweme originalAweme = iFeedViewHolder.getOriginalAweme();
            if (originalAweme != null) {
                aid = originalAweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(aid3, aid) && item != iFeedViewHolder.getOriginalAweme()) {
                iFeedViewHolder.bind(item);
            }
        }
        if (!Intrinsics.areEqual(item, iFeedViewHolder.getOriginalAweme()) && !familiarFeedService.getFamiliarStoryService().LJIL(i, iFeedViewHolder.getOriginalAweme())) {
            return false;
        }
        return true;
    }

    public final void LJJIJLIJ(Integer num, boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (num != null) {
            LJJII(num.intValue(), z, false);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemClick -step<sendPageSelectedEvent><Player><1> ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        if (this.u != null) {
            C1655110t3y c1655110t3y = this.u;
            if (c1655110t3y == null) {
                return;
            }
            LJJIJL(new C1075890dzk("on_page_selected", c1655110t3y), "key_story_event");
            this.u = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onItemClick -step<sendPageSelectedEvent><Player><2> ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1387700m6f.LIZ(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0m6u] */
    public MemoriesPlayerView(ViewGroup rootView, VideoViewHolderProducerParams params) throws Resources.NotFoundException {
        MemoriesFeedParams memoriesFeedParams;
        super(rootView, params);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.g = rootView;
        this.h = params;
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.i = context;
        View viewInflate = View.inflate(rootView.getContext(), R.layout.__res_0x7f0d44a3, rootView);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.j = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._411_res_0x7f0ac910);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        MemoriesViewPager memoriesViewPager = (MemoriesViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.k = memoriesViewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dmn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = (CoverImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i4n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f11228m = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        Fragment fragment = params.LJ;
        this.n = familiarStoryService.LJIIL(fragment, fragment, params.LJIIIIZZ);
        this.o = 1.0f;
        Context context2 = memoriesViewPager.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        FeedParam feedParamP = params.LIZLLL.getFeedParamP();
        this.p = new C1386760m59(context2, (!(feedParamP instanceof MemoriesFeedParams) || (memoriesFeedParams = (MemoriesFeedParams) feedParamP) == null) ? new MemoriesFeedParams() : memoriesFeedParams);
        this.q = new InterfaceC2238708j8() { // from class: X.0m6u
            /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
            
                if (r4.equals("key_photos_play_completed") == false) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
            
                if (r4.equals("on_play_completed") == false) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
            
                r7 = r5.r.getItem(r5.C);
                r6 = r5.C;
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x008b, code lost:
            
                if (r7 == null) goto L62;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x008d, code lost:
            
                r4 = r7.getAid();
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x0091, code lost:
            
                r5.LJJIJL(new X.C1075890dzk("on_progress_update", new X.C1076240e0J(r6, 0, 100.0f, r4)), "key_story_event");
                r8 = !com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJ();
                r9 = r5.n;
                r1 = r5.C;
                r0 = r5.e;
             */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x00b5, code lost:
            
                if (r0 == null) goto L61;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x00b7, code lost:
            
                r0 = r0.getAid();
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00bb, code lost:
            
                r9.MW(new X.C813902zu(r1, r7, r0, r8));
             */
            /* JADX WARN: Code restructure failed: missing block: B:41:0x00cd, code lost:
            
                if ((r5.C + 1) < r5.n.o90(r5.e)) goto L60;
             */
            /* JADX WARN: Code restructure failed: missing block: B:42:0x00cf, code lost:
            
                r5.d.LIZIZ = true;
                r0 = 0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x00d4, code lost:
            
                if (r8 == false) goto L96;
             */
            /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
            
                if (r0 != 0) goto L72;
             */
            /* JADX WARN: Code restructure failed: missing block: B:46:0x00dc, code lost:
            
                if (com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideo.LIZ() == false) goto L63;
             */
            /* JADX WARN: Code restructure failed: missing block: B:48:0x00f2, code lost:
            
                if (com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(com.ss.android.ugc.aweme.services.IExternalService.Companion, null, 1, null).memoriesService().dataService().isMemoryTypeAdded(com.ss.android.ugc.aweme.services.social.memories.sharememories.MemoryType.LOCAL) != false) goto L63;
             */
            /* JADX WARN: Code restructure failed: missing block: B:50:0x00f8, code lost:
            
                if (com.ss.android.ugc.aweme.album.settings.ILAReverseExp.LIZ() != false) goto L63;
             */
            /* JADX WARN: Code restructure failed: missing block: B:51:0x00fa, code lost:
            
                r0 = r5.h.LIZLLL.getCurrentViewHolderP();
             */
            /* JADX WARN: Code restructure failed: missing block: B:52:0x0102, code lost:
            
                if (r0 == null) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x0104, code lost:
            
                r0 = r0.getFeedVM();
             */
            /* JADX WARN: Code restructure failed: missing block: B:54:0x0108, code lost:
            
                if (r0 == null) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:55:0x010a, code lost:
            
                r1 = r0.getMemoriesShowLoadingEvent();
             */
            /* JADX WARN: Code restructure failed: missing block: B:56:0x010e, code lost:
            
                if (r1 == null) goto L58;
             */
            /* JADX WARN: Code restructure failed: missing block: B:57:0x0110, code lost:
            
                r1.setValue(0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x0117, code lost:
            
                r5.D = 1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:59:0x011e, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:60:0x011f, code lost:
            
                r0 = r5.C + 1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:61:0x0124, code lost:
            
                r0 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:62:0x0126, code lost:
            
                r4 = null;
             */
            /* JADX WARN: Code restructure failed: missing block: B:63:0x0129, code lost:
            
                r0 = r5.LJJIIZ();
             */
            /* JADX WARN: Code restructure failed: missing block: B:64:0x012d, code lost:
            
                if (r0 == null) goto L68;
             */
            /* JADX WARN: Code restructure failed: missing block: B:66:0x0133, code lost:
            
                if (X.C1387520m6N.LIZJ(r0) != true) goto L68;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x0135, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:69:0x013e, code lost:
            
                if (com.ss.android.ugc.aweme.memories.settings.MemoriesPlayerPermissionTimeLimit.LIZ() >= 0) goto L97;
             */
            /* JADX WARN: Code restructure failed: missing block: B:70:0x0140, code lost:
            
                r5.LJJIJIIJIL(1, r7, r7);
             */
            /* JADX WARN: Code restructure failed: missing block: B:71:0x0143, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x0144, code lost:
            
                r5.LJJIJLIJ(java.lang.Integer.valueOf(r0), false);
             */
            /* JADX WARN: Code restructure failed: missing block: B:73:0x014b, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:97:?, code lost:
            
                return;
             */
            @Override // X.InterfaceC2238708j8
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onInternalEvent(X.C21629419e5 r11) {
                /*
                    Method dump skipped, instructions count: 401
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1387850m6u.onInternalEvent(X.19e5):void");
            }
        };
        Context context3 = this.i;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context3);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        MemoriesFeedsAdapter memoriesFeedsAdapter = new MemoriesFeedsAdapter(context3, layoutInflaterFrom, this.q, params.LIZLLL, params.LJ, params.LJFF, params.LJI, params.LJII);
        this.r = memoriesFeedsAdapter;
        Context context4 = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.s = new C1387920m71(context4, memoriesViewPager);
        this.v = true;
        this.x = -1;
        this.E = new AtomicBoolean(false);
        this.F = -1;
        memoriesViewPager.setAdapter(memoriesFeedsAdapter);
        memoriesViewPager.setScrollInterceptor(new ALambdaS860S0100000_29(this, 538));
        memoriesViewPager.setSingleImageIndicator(new ALambdaS860S0100000_29(this, 539));
    }

    @Override // X.InterfaceC1386730m56
    public final void LLZIL(int i, int i2) {
        Aweme aweme;
        StoryGroupStruct storyGroup;
        List<StoryStruct> storyList;
        int i3;
        int i4;
        StoryGroupStruct storyGroup2;
        int size;
        StoryGroupStruct storyGroup3;
        List<StoryStruct> storyList2;
        Aweme aweme2;
        StoryGroupStruct storyGroup4;
        List<StoryStruct> storyList3;
        String storyWrappedAwemeId;
        IFeedViewHolder iFeedViewHolderLIZJ = LIZJ();
        String aid = null;
        if (iFeedViewHolderLIZJ != null) {
            aweme = iFeedViewHolderLIZJ.getAweme();
        } else {
            aweme = null;
        }
        Aweme aweme3 = this.e;
        if (aweme3 != null && (storyGroup = aweme3.getStoryGroup()) != null && (storyList = storyGroup.getStoryList()) != null && i != -1 && i < storyList.size() && (i3 = i2 + i) <= storyList.size()) {
            List<StoryStruct> listSubList = storyList.subList(i, i3);
            for (StoryStruct storyStruct : listSubList) {
                InterfaceC1657860t8P interfaceC1657860t8P = this.n;
                Aweme story = storyStruct.getStory();
                if (story != null) {
                    storyWrappedAwemeId = story.getStoryWrappedAwemeId();
                } else {
                    storyWrappedAwemeId = null;
                }
                interfaceC1657860t8P.Sn(storyStruct.getStory(), storyWrappedAwemeId, null, false);
            }
            listSubList.clear();
            if (i == 0 && (aweme2 = this.e) != null && (storyGroup4 = aweme2.getStoryGroup()) != null && (storyList3 = storyGroup4.getStoryList()) != null && storyList3.size() == 0) {
                LJJIZ(storyList);
            }
            Aweme aweme4 = this.e;
            if (aweme4 != null && (storyGroup2 = aweme4.getStoryGroup()) != null) {
                Aweme aweme5 = this.e;
                if (aweme5 != null && (storyGroup3 = aweme5.getStoryGroup()) != null && (storyList2 = storyGroup3.getStoryList()) != null) {
                    size = storyList2.size();
                } else {
                    size = 0;
                }
                storyGroup2.setTotal(size);
            }
            int i5 = this.C;
            if (i5 >= 0 && i5 < storyList.size()) {
                i4 = this.C;
            } else {
                i4 = 0;
            }
            List<Aweme> listMG = this.n.MG(this.e);
            this.f11229t = null;
            this.r.setData(listMG);
            String aid2 = listMG.get(i4).getAid();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (!TextUtils.equals(aid2, aid)) {
                onPageSelected(i4);
            }
            LJJIJLIJ(Integer.valueOf(i4), false);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJL(Object obj, String str) {
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Integer> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM2;
        QLiveData<Boolean> qLiveData2;
        FeedItemFragmentVM feedItemFragmentVM3;
        QLiveData<String> qLiveData3;
        FeedItemFragmentVM feedItemFragmentVM4;
        QLiveData<String> qLiveData4;
        QArchLiveData<C1075890dzk> qArchLiveData;
        QArchLiveData<C1075890dzk> qArchLiveData2;
        QLiveData<C1075890dzk> qLiveData5;
        FeedItemFragmentVM feedItemFragmentVM5;
        QLiveData<String> qLiveData6;
        FeedItemFragmentVM feedItemFragmentVM6;
        MutableSharedFlow<OptionsBean> mutableSharedFlow;
        FeedItemFragmentVM feedItemFragmentVM7;
        QLiveData<Boolean> qLiveData7;
        FeedItemFragmentVM feedItemFragmentVM8;
        QLiveData<String> qLiveData8;
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        HorizonLiveData<Boolean> horizonLiveDataIsDragging;
        QLiveData<Integer> qLiveData9;
        FeedItemFragmentVM feedItemFragmentVM9;
        QLiveData<String> qLiveData10;
        FeedItemFragmentVM feedItemFragmentVM10;
        QLiveData<String> qLiveData11;
        Object obj2 = null;
        switch (str.hashCode()) {
            case -2058685350:
                if (str.equals("pausePlayAnimation") && (feedItemFragmentVM10 = this.y) != null && (qLiveData11 = feedItemFragmentVM10.f10066m) != null) {
                    qLiveData11.postValue("pausePlayAnimation");
                    break;
                }
                break;
            case -1661876786:
                if (str.equals("stopPlayAnimation") && (feedItemFragmentVM9 = this.y) != null && (qLiveData10 = feedItemFragmentVM9.f10066m) != null) {
                    qLiveData10.postValue("stopPlayAnimation");
                    break;
                }
                break;
            case -1634719923:
                if (str.equals("key_photos_current_position") && obj != null) {
                    FeedItemFragmentVM feedItemFragmentVM11 = this.y;
                    if (feedItemFragmentVM11 != null && (qLiveData9 = feedItemFragmentVM11.H3) != null) {
                        qLiveData9.postValue(obj);
                    }
                    Aweme item = this.r.getItem(this.C);
                    boolean zAreEqual = false;
                    if (item != null && item.isMultiImage()) {
                        item.getShareLocalData().setDailyPhotosSharePos(item.photosCurPos);
                        IFeedViewHolder iFeedViewHolderLIZJ = LIZJ();
                        if (iFeedViewHolderLIZJ != null && (feedSlidesPhotosVM = iFeedViewHolderLIZJ.getFeedSlidesPhotosVM()) != null && (horizonLiveDataIsDragging = feedSlidesPhotosVM.isDragging()) != null) {
                            zAreEqual = Intrinsics.areEqual(horizonLiveDataIsDragging.getValue(), Boolean.TRUE);
                        }
                        LJJIJIL(this.C, item.photosCurPos, item, "slides", !zAreEqual);
                        break;
                    }
                }
                break;
            case -1410821767:
                if (str.equals("video_on_pause_play") && obj != null && (feedItemFragmentVM8 = this.y) != null && (qLiveData8 = feedItemFragmentVM8.i) != 0) {
                    if (obj instanceof String) {
                        obj2 = obj;
                    }
                    qLiveData8.postValue(obj2);
                    break;
                }
                break;
            case -904341062:
                if (str.equals("load_progress_bar") && obj != null && (feedItemFragmentVM7 = this.y) != null && (qLiveData7 = feedItemFragmentVM7.U) != null) {
                    qLiveData7.setValue(obj);
                    break;
                }
                break;
            case 117350960:
                if (str.equals("on_vote_option_selected") && (feedItemFragmentVM6 = this.y) != null && (mutableSharedFlow = feedItemFragmentVM6.d6) != 0) {
                    if (obj instanceof OptionsBean) {
                        obj2 = obj;
                    }
                    mutableSharedFlow.tryEmit(obj2);
                    break;
                }
                break;
            case 175757201:
                if (str.equals("video_on_render_first_frame") && obj != null && (feedItemFragmentVM5 = this.y) != null && (qLiveData6 = feedItemFragmentVM5.k) != null) {
                    qLiveData6.setValue(obj);
                    break;
                }
                break;
            case 180021488:
                if (str.equals("key_story_event") && obj != null) {
                    C1075890dzk c1075890dzk = (C1075890dzk) obj;
                    if (!Intrinsics.areEqual(c1075890dzk.LIZ, "on_page_selected") && !Intrinsics.areEqual(c1075890dzk.LIZ, "on_page_unselected")) {
                        C1655810t56 c1655810t56 = this.z;
                        if (c1655810t56 != null && (qLiveData5 = c1655810t56.b) != null) {
                            qLiveData5.setValue(c1075890dzk);
                            break;
                        }
                    } else if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        C1655810t56 c1655810t562 = this.z;
                        if (c1655810t562 != null && (qArchLiveData2 = c1655810t562.s) != null) {
                            qArchLiveData2.setValue(c1075890dzk);
                            break;
                        }
                    } else {
                        C1655810t56 c1655810t563 = this.z;
                        if (c1655810t563 != null && (qArchLiveData = c1655810t563.s) != null) {
                            qArchLiveData.postValue(c1075890dzk);
                            break;
                        }
                    }
                }
                break;
            case 307897710:
                if (str.equals("startPlayAnimation") && (feedItemFragmentVM4 = this.y) != null && (qLiveData4 = feedItemFragmentVM4.f10066m) != null) {
                    qLiveData4.postValue("startPlayAnimation");
                    break;
                }
                break;
            case 601070058:
                if (str.equals("video_on_resume_play") && obj != null && (feedItemFragmentVM3 = this.y) != null && (qLiveData3 = feedItemFragmentVM3.h) != 0) {
                    if (obj instanceof String) {
                        obj2 = obj;
                    }
                    qLiveData3.postValue(obj2);
                    break;
                }
                break;
            case 800761863:
                if (str.equals("on_image_page_selected") && obj != null && (feedItemFragmentVM2 = this.y) != null && (qLiveData2 = feedItemFragmentVM2.T) != null) {
                    qLiveData2.setValue(obj);
                    break;
                }
                break;
            case 1712777270:
                if (str.equals("key_photos_download_count") && obj != null && (feedItemFragmentVM = this.y) != null && (qLiveData = feedItemFragmentVM.L0) != null) {
                    qLiveData.postValue(obj);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00fa  */
    @Override // X.InterfaceC1386730m56
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJJ(java.util.List r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.player.MemoriesPlayerView.LLJJJJ(java.util.List, boolean):void");
    }

    public static void LJJIL(MemoriesPlayerView memoriesPlayerView, int i, int i2) {
        memoriesPlayerView.getClass();
        if (i > i2) {
            memoriesPlayerView.LJJIJL(new C1075890dzk("on_total_count_change", new C1387970m76(i, i2, true)), "key_story_event");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView
    public final void LJJII(int i, boolean z, boolean z2) {
        int iO90 = this.n.o90(this.e);
        if (i >= iO90) {
            this.n.XV0(iO90 - 1, this.e);
        } else {
            this.n.XV0(i, this.e);
        }
        C1387920m71 c1387920m71 = this.s;
        c1387920m71.LIZJ = z2;
        c1387920m71.LIZ.LIZLLL = z2;
        try {
            this.k.setCurrentItem(i, z);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem1.pl.mem31", "secupos", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJJIJIIJIL(int i, Aweme aweme, Aweme aweme2) {
        FragmentActivity fragmentActivity;
        String enterFrom;
        Mob mob;
        Activity activityP = this.h.LIZLLL.getActivityP();
        if (activityP instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityP;
        } else {
            fragmentActivity = null;
        }
        IFeedViewHolder currentViewHolderP = this.h.LIZLLL.getCurrentViewHolderP();
        if (fragmentActivity != null) {
            FeedPlayerContext feedPlayerContext = this.h.LIZLLL.feedPlayerContext();
            C1386760m59 c1386760m59 = this.p;
            if (i != 1) {
                if (i != 2) {
                    enterFrom = "start_play";
                } else {
                    LaunchConfig launchConfigLJJIIZ = LJJIIZ();
                    if (launchConfigLJJIIZ == null || (mob = launchConfigLJJIIZ.getMob()) == null || (enterFrom = mob.getEnterFrom()) == null) {
                        enterFrom = "local_start_play";
                    }
                }
            } else {
                enterFrom = "complete_play";
            }
            c1386760m59.LIZ(fragmentActivity, currentViewHolderP, enterFrom, new ALambdaS303S0300000_29(feedPlayerContext, aweme, this, 12), new ALambdaS45S0301000_29(i, this, feedPlayerContext, aweme2, 0));
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        Aweme item;
        QPlayVM qPlayVM;
        C1680020ti9 c1680020ti9;
        QPlayVM qPlayVM2;
        C1680020ti9 c1680020ti92;
        if (this.v && this.C == i && f == 0.0f && i2 == 0) {
            onPageSelected(i);
            this.v = false;
        }
        if (this.x == 1) {
            int i3 = this.C;
            String str = "";
            if (i == i3 && f > 0.0f) {
                MemoriesFeedsAdapter memoriesFeedsAdapter = this.r;
                if (i < memoriesFeedsAdapter.Q - 1) {
                    i++;
                }
                Aweme item2 = memoriesFeedsAdapter.getItem(i);
                if (item2 != null && (qPlayVM2 = this.A) != null && (c1680020ti92 = qPlayVM2.E) != null) {
                    String aid = item2.getAid();
                    if (aid != null) {
                        str = aid;
                    }
                    c1680020ti92.setValue(new PlayerHorizontalSwitchParam(i, str, true));
                    return;
                }
                return;
            }
            if (i < i3 && (item = this.r.getItem(i)) != null && (qPlayVM = this.A) != null && (c1680020ti9 = qPlayVM.E) != null) {
                String aid2 = item.getAid();
                if (aid2 != null) {
                    str = aid2;
                }
                c1680020ti9.setValue(new PlayerHorizontalSwitchParam(i, str, false));
            }
        }
    }

    @Override // X.InterfaceC1386740m57
    public final void m(int i, int i2, Pair curAwemePos) {
        String aid;
        MemoriesPlayerMob.SlideMethod slideMethod;
        String aid2;
        QLiveData<Integer> qLiveData;
        Memento mementoLIZIZ;
        Integer num;
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        long jCurrentTimeMillis = System.currentTimeMillis();
        final int iIntValue = ((Number) curAwemePos.getFirst()).intValue();
        int iIntValue2 = ((Number) curAwemePos.getSecond()).intValue();
        if (this.F == iIntValue && (num = this.G) != null && num.intValue() == iIntValue2) {
            return;
        }
        FeedPlayerContext feedPlayerContext = this.h.LIZLLL.feedPlayerContext();
        Aweme item = this.r.getItem(iIntValue);
        Set<String> set = this.d.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        if (item != null) {
            aid = item.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        sb.append(iIntValue);
        sb.append('-');
        sb.append(iIntValue2);
        set.add(StringBuilderCache.release(sb));
        if (item != null && (mementoLIZIZ = MemoriesDataCenter.LIZIZ(item)) != null) {
            ((ArrayList) this.d.LIZLLL).add(mementoLIZIZ);
        }
        if (i != 0) {
            if (i != 1) {
                slideMethod = null;
            } else {
                slideMethod = MemoriesPlayerMob.SlideMethod.METHOD_GRID_CLICK;
            }
        } else {
            slideMethod = MemoriesPlayerMob.SlideMethod.METHOD_MANUAL;
        }
        MemoriesPlayerMob.LJJIJ(item, LJJIIZ(), slideMethod, this.i, null);
        MemoriesPlayerMob.LJJIIZ(LJJIIZ(), item, slideMethod);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Position. onCurPosChanged  <");
        sb2.append(iIntValue);
        sb2.append(",  ");
        sb2.append(iIntValue2);
        sb2.append('>');
        C1387700m6f.LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onItemClick -step<onCurPosChanged><Player><1> ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1387700m6f.LIZ(StringBuilderCache.release(sb3));
        this.H = Integer.valueOf(iIntValue2);
        this.F = iIntValue;
        this.G = Integer.valueOf(iIntValue2);
        int i3 = this.C;
        if (iIntValue == i3) {
            Aweme item2 = this.r.getItem(i3);
            int i4 = this.C;
            Aweme aweme = this.e;
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            C1655110t3y c1655110t3y = new C1655110t3y(aid2, item2, i4);
            c1655110t3y.LIZLLL = -1;
            c1655110t3y.LJ = false;
            c1655110t3y.LJFF = this.H;
            this.n.Dv0(c1655110t3y);
            this.H = null;
            if (feedPlayerContext.LJIJI(item)) {
                feedPlayerContext.LJJIL(item);
                FeedItemFragmentVM feedItemFragmentVM = this.y;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.g6) != null) {
                    qLiveData.setValue(1);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 1) {
            TimonTransmit.android_view_View_post(this.g, new Runnable() { // from class: X.0m6w
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIJLIJ(Integer.valueOf(iIntValue), false);
                }
            });
        } else {
            LJJIJLIJ(Integer.valueOf(iIntValue), false);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("onItemClick -step<onCurPosChanged><Player><2> ");
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
        C1387700m6f.LIZ(StringBuilderCache.release(sb4));
    }

    @Override // com.ss.android.ugc.aweme.memories.data.IThumbnailFling
    public final void LJLJJL(Pair<Integer, Integer> curAwemePos, int i, IThumbnailFling.FlingStatus status) {
        Aweme aweme;
        UrlModel originCover;
        final C960780b05 c960780b05;
        List<String> urlList;
        String str;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        List<String> list2;
        String str2;
        Integer num;
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        Intrinsics.checkNotNullParameter(curAwemePos, "curAwemePos");
        Intrinsics.checkNotNullParameter(status, "status");
        IFeedViewHolder iFeedViewHolderLIZJ = LIZJ();
        if (iFeedViewHolderLIZJ != null) {
            aweme = iFeedViewHolderLIZJ.getAweme();
        } else {
            aweme = null;
        }
        FeedPlayerContext feedPlayerContext = this.h.LIZLLL.feedPlayerContext();
        final int iIntValue = curAwemePos.getFirst().intValue();
        int iIntValue2 = curAwemePos.getSecond().intValue();
        List<Aweme> listMG = this.n.MG(this.e);
        if (iIntValue >= 0 && iIntValue < listMG.size()) {
            Aweme aweme2 = listMG.get(iIntValue);
            FeedItemFragmentVM feedItemFragmentVM = this.y;
            if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.g6) != null) {
                qLiveData2.setValue(1);
            }
            if (status == IThumbnailFling.FlingStatus.END) {
                LJJIJLIJ(null, false);
                FeedItemFragmentVM feedItemFragmentVM2 = this.y;
                if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.i6) != null) {
                    qLiveData.setValue(Boolean.FALSE);
                }
                if (!(aweme2 instanceof PlaceholderAweme) && iIntValue == this.F) {
                    feedPlayerContext.LJJIL(aweme);
                }
                C1386760m59 c1386760m59 = this.p;
                FrameLayout container = this.f11228m;
                CoverImageView cover = this.l;
                c1386760m59.getClass();
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(cover, "cover");
                PlayerExtKt.LIZIZ(container, 8, new ALambdaS860S0100000_29(cover, 537));
                return;
            }
            if ((iIntValue != this.F || (num = this.G) == null || iIntValue2 != num.intValue()) && !(aweme2 instanceof PlaceholderAweme)) {
                if (feedPlayerContext.LJIJJLI(aweme)) {
                    feedPlayerContext.LJJIJIL(aweme, false);
                }
                if (this.E.get()) {
                    return;
                }
                this.E.set(true);
                this.p.getClass();
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                if (aweme2.isMultiImage()) {
                    if (iIntValue2 >= 0 && (list = aweme2.images) != null && iIntValue2 < list.size()) {
                        List<ImageUrlStruct> list3 = aweme2.images;
                        if (list3 != null) {
                            imageUrlStruct = list3.get(iIntValue2);
                        } else {
                            imageUrlStruct = null;
                        }
                        if (imageUrlStruct != null && (list2 = imageUrlStruct.urlList) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                            c960780b05 = new C960780b05(str2, imageUrlStruct.width, imageUrlStruct.height);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    Video video = aweme2.getVideo();
                    if (video != null) {
                        originCover = video.getOriginCover();
                    } else {
                        originCover = null;
                    }
                    if (originCover != null && (urlList = originCover.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                        Integer width = originCover.getWidth();
                        Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
                        int iIntValue3 = width.intValue();
                        Integer height = originCover.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                        c960780b05 = new C960780b05(str, iIntValue3, height.intValue());
                    } else {
                        return;
                    }
                }
                PlayerExtKt.LIZIZ(this.f11228m, 0, null);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C1386760m59 c1386760m592 = this.p;
                Pair pair = new Pair(Integer.valueOf(c960780b05.LIZIZ), Integer.valueOf(c960780b05.LIZJ));
                Pair pair2 = new Pair(Integer.valueOf(this.k.getWidth()), Integer.valueOf(this.k.getHeight()));
                String str3 = this.h.LJIIIIZZ;
                c1386760m592.getClass();
                if (aweme2.isMultiImage()) {
                    PhotosService.LIZIZ.getMemoriesBridgeService().LIZ(c1386760m592.LIZLLL, pair, pair2);
                } else {
                    c1386760m592.LIZJ.LJIJJLI(c1386760m592.LIZLLL.getContext(), aweme2, c1386760m592.LIZLLL, ((Number) pair2.getSecond()).intValue(), 0, str3);
                }
                Pair pair3 = new Pair(Integer.valueOf(c1386760m592.LIZLLL.getLayoutParams().width), Integer.valueOf(c1386760m592.LIZLLL.getLayoutParams().height));
                final int iIntValue4 = ((Number) pair3.getFirst()).intValue();
                final int iIntValue5 = ((Number) pair3.getSecond()).intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFling-resize  start  duration=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb.append(", path=");
                sb.append(c960780b05.LIZ);
                sb.append(", size=");
                sb.append(c960780b05.LIZIZ);
                sb.append('-');
                sb.append(c960780b05.LIZJ);
                sb.append(", resize=");
                sb.append(iIntValue4);
                sb.append('-');
                sb.append(iIntValue5);
                sb.append(", outerPosition=");
                sb.append(iIntValue);
                C1387700m6f.LIZ(StringBuilderCache.release(sb));
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c960780b05.LIZ);
                lightenImageRequestBuilderLoad.LJJJ = true;
                lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                lightenImageRequestBuilderLoad.LJJJJI = "tools_fresco_disk_cache";
                if (iIntValue4 > 0 && iIntValue5 > 0) {
                    float f = this.o;
                    lightenImageRequestBuilderLoad.resize((int) (iIntValue4 * f), (int) (iIntValue5 * f));
                }
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0m6v
                    @Override // com.bytedance.lighten.core.listener.DummyImageLoadListener, com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCanceled() {
                        this.E.set(false);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFling-resize  end  duration=");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb2.append(", path=");
                        sb2.append(c960780b05.LIZ);
                        sb2.append(", outerPosition=");
                        sb2.append(iIntValue);
                        C1387700m6f.LIZ(StringBuilderCache.release(sb2));
                        CoverImageView coverImageView = this.l;
                        int i2 = iIntValue4;
                        int i3 = iIntValue5;
                        ViewGroup.LayoutParams layoutParams = coverImageView.getLayoutParams();
                        if (layoutParams != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.width = i2;
                            marginLayoutParams.height = i3;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(coverImageView, marginLayoutParams);
                            this.l.setImageBitmap(bitmap);
                            this.E.set(false);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onFling-resize  end  duration=");
                        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        sb2.append(", path=");
                        sb2.append(c960780b05.LIZ);
                        sb2.append(", outerPosition=");
                        sb2.append(iIntValue);
                        sb2.append(", error=");
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb2.append(message);
                        C1387700m6f.LIZ(StringBuilderCache.release(sb2));
                        this.E.set(false);
                    }
                });
                return;
            }
            C1386760m59 c1386760m593 = this.p;
            FrameLayout container2 = this.f11228m;
            CoverImageView cover2 = this.l;
            c1386760m593.getClass();
            Intrinsics.checkNotNullParameter(container2, "container");
            Intrinsics.checkNotNullParameter(cover2, "cover");
            PlayerExtKt.LIZIZ(container2, 8, new ALambdaS860S0100000_29(cover2, 537));
        }
    }

    public final void LJJIJIL(int i, int i2, Aweme aweme, String str, boolean z) {
        int i3;
        MemoriesPlayerMob.SlideMethod slideMethod;
        QLiveData<Integer> qLiveData;
        Integer num;
        if (i2 < 0) {
            i3 = 0;
        } else {
            i3 = i2;
        }
        if (this.F == i && (num = this.G) != null && num.intValue() == i2) {
            return;
        }
        FeedPlayerContext feedPlayerContext = this.h.LIZLLL.feedPlayerContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Position. notifyPositionChanged. <from = ");
        sb.append(str);
        sb.append(">, <isAuto: ");
        sb.append(z);
        sb.append(">, <outerPosition = ");
        sb.append(i);
        sb.append(", innerPosition = ");
        sb.append(i3);
        sb.append('>');
        C1387700m6f.LIZ(StringBuilderCache.release(sb));
        Set<String> set = this.d.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(aweme.getAid());
        sb2.append('-');
        sb2.append(i);
        sb2.append('-');
        sb2.append(i3);
        set.add(StringBuilderCache.release(sb2));
        Memento mementoLIZIZ = MemoriesDataCenter.LIZIZ(aweme);
        if (mementoLIZIZ != null) {
            ((ArrayList) this.d.LIZLLL).add(mementoLIZIZ);
        }
        if (z) {
            slideMethod = MemoriesPlayerMob.SlideMethod.METHOD_AUTO;
        } else if (!Intrinsics.areEqual(str, "slides") && !Intrinsics.areEqual(str, "selected")) {
            slideMethod = null;
        } else {
            slideMethod = MemoriesPlayerMob.SlideMethod.METHOD_MANUAL;
        }
        MemoriesPlayerMob.LJJIJ(aweme, LJJIIZ(), slideMethod, this.i, null);
        MemoriesPlayerMob.LJJIIZ(LJJIIZ(), aweme, slideMethod);
        this.F = i;
        this.G = Integer.valueOf(i3);
        if (feedPlayerContext.LJIJI(aweme)) {
            feedPlayerContext.LJJIL(aweme);
            FeedItemFragmentVM feedItemFragmentVM = this.y;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.g6) != null) {
                qLiveData.setValue(1);
            }
        }
        MemoriesDataCenter.LJFF(aweme, i, i3, this);
    }
}
