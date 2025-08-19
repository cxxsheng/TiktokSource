package com.ss.android.ugc.aweme.feedliveshare.feed;

import X.C1384410m1M;
import X.InterfaceC1652660t01;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedPoiDouTagRootModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IMobService;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedShareViewHolderExtendFactory implements FeedViewHolderExtendFactory {
    public static volatile FeedShareViewHolderExtendFactory LIZ;

    public static FeedShareViewHolderExtendFactory LIZJ() {
        if (LIZ == null) {
            synchronized (FeedShareViewHolderExtendFactory.class) {
                if (LIZ == null) {
                    LIZ = new FeedShareViewHolderExtendFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final boolean LIZ(int i, VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory
    public final InterfaceC1652660t01 LIZIZ(final VideoViewHolderProducerParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return new C1384410m1M(param) { // from class: X.0tMV
            public final VideoViewHolderProducerParams a;
            public final InterfaceC1666610tMW b;
            public FeedItemFragmentVM c;
            public InterfaceC1384330m1E d;
            public FrameLayout e;
            public View f;
            public VideoItemParams g;

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJFF(IFeedViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LIZ() {
                if (this.b.o3()) {
                    return true;
                }
                return false;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onViewHolderUnSelected() {
                View view;
                if (this.b.o3() && (view = this.f) != null) {
                    view.setVisibility(0);
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJI() {
                Aweme aweme;
                String eventType;
                FeedLiveShareParams feedLiveShareParamsLIZLLL;
                Fragment fragment;
                InterfaceC19423310s8 interfaceC19423310s8FeedService = RelationService.INSTANCE.feedService();
                VideoItemParams videoItemParams = this.g;
                FeedParam feedParamLJJ = null;
                if (videoItemParams != null) {
                    aweme = videoItemParams.getAweme();
                } else {
                    aweme = null;
                }
                VideoItemParams videoItemParams2 = this.g;
                if (videoItemParams2 != null) {
                    eventType = videoItemParams2.getEventType();
                } else {
                    eventType = null;
                }
                InterfaceC1666610tMW interfaceC1666610tMW = this.b;
                if (interfaceC1666610tMW != null && interfaceC1666610tMW.o3()) {
                    IMobService mobService = C14BS.LIZIZ.getMobService();
                    VideoItemParams videoItemParams3 = this.g;
                    if (videoItemParams3 != null) {
                        fragment = videoItemParams3.fragment;
                    } else {
                        fragment = null;
                    }
                    feedLiveShareParamsLIZLLL = mobService.LIZLLL(fragment);
                } else {
                    feedLiveShareParamsLIZLLL = null;
                }
                VideoItemParams videoItemParams4 = this.g;
                if (videoItemParams4 != null) {
                    feedParamLJJ = videoItemParams4.LJJ();
                }
                interfaceC19423310s8FeedService.LJI(new C19423410s9(aweme, eventType, "enter_profile", "click_name", -1, new C1233120i5L(feedLiveShareParamsLIZLLL, feedParamLJJ)));
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJIIL(boolean z) {
                if (!z && this.b.n3() == 10) {
                    return true;
                }
                return false;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIILIIL(Aweme aweme) {
                QLiveData<Boolean> qLiveData;
                boolean z;
                FeedItemFragmentVM feedItemFragmentVM = this.c;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.H5) != null) {
                    if (this.b.n3() == 10) {
                        z = true;
                    } else {
                        z = false;
                    }
                    qLiveData.postValue(Boolean.valueOf(z));
                }
            }

            {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a = param;
                C1654600t39.LIZ.getClass();
                this.b = C14BS.LIZIZ.LJII().LLLI(param.LJ, param.LJIIJJI.LIZLLL);
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIILLIIL(FeedRootModuleConfig config) {
                boolean z;
                Intrinsics.checkNotNullParameter(config, "config");
                boolean z2 = false;
                if (this.b.o3()) {
                    z = true;
                } else {
                    z = false;
                }
                config.LJ = z;
                config.LJJJ = this.b.n3();
                if (this.b.o3()) {
                    config.LJJIFFI = true;
                    config.LJJI = true;
                    config.LJJ = true;
                    config.LJIL = true;
                    config.LJJII = true;
                    config.LJIJJLI = true;
                    config.LJIJI = true;
                    this.b.r3();
                    config.setShowDislikeModule(false);
                    config.setShowVideoRedPackTagModule(false);
                    if (this.b.r3() || (this.b.p3() && this.b.q3())) {
                        z2 = true;
                    }
                    config.LJIJ = z2;
                    config.LJIJJ = z2;
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJIJJLI(View view) {
                VideoItemParams videoItemParams;
                Aweme aweme;
                Video video;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                if (this.b.n3() != 10) {
                    return false;
                }
                if (view != null && (videoItemParams = this.g) != null && (aweme = videoItemParams.getAweme()) != null && (video = aweme.getVideo()) != null) {
                    int screenWidth = ScreenUtils.getScreenWidth(this.a.LIZLLL.getContextP());
                    double width = video.getWidth() / video.getHeight();
                    int i = (int) (((screenWidth * 1.0f) * 175) / 375);
                    int i2 = (int) (i / width);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (marginLayoutParams != null) {
                            marginLayoutParams.width = i;
                            marginLayoutParams.height = i2;
                        }
                    } else {
                        marginLayoutParams = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    view.setRotation(0.0f);
                }
                return true;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onViewHolderSelected(int i) {
                Aweme aweme;
                String eventType;
                FeedLiveShareParams feedLiveShareParamsLIZLLL;
                View view;
                Fragment fragment;
                InterfaceC19423310s8 interfaceC19423310s8FeedService = RelationService.INSTANCE.feedService();
                VideoItemParams videoItemParams = this.g;
                FeedParam feedParamLJJ = null;
                if (videoItemParams != null) {
                    aweme = videoItemParams.getAweme();
                } else {
                    aweme = null;
                }
                VideoItemParams videoItemParams2 = this.g;
                if (videoItemParams2 != null) {
                    eventType = videoItemParams2.getEventType();
                } else {
                    eventType = null;
                }
                if (this.b.o3()) {
                    IMobService mobService = C14BS.LIZIZ.getMobService();
                    VideoItemParams videoItemParams3 = this.g;
                    if (videoItemParams3 != null) {
                        fragment = videoItemParams3.fragment;
                    } else {
                        fragment = null;
                    }
                    feedLiveShareParamsLIZLLL = mobService.LIZLLL(fragment);
                } else {
                    feedLiveShareParamsLIZLLL = null;
                }
                VideoItemParams videoItemParams4 = this.g;
                if (videoItemParams4 != null) {
                    feedParamLJJ = videoItemParams4.LJJ();
                }
                interfaceC19423310s8FeedService.LJI(new C19423410s9(aweme, eventType, "impression", "", -1, new C1233120i5L(feedLiveShareParamsLIZLLL, feedParamLJJ)));
                if (this.b.o3() && (view = this.f) != null) {
                    view.setVisibility(0);
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJIIIZ(int i, Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (this.b.o3()) {
                    View view = this.f;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    InterfaceC1384330m1E interfaceC1384330m1E = this.d;
                    if (interfaceC1384330m1E != null) {
                        interfaceC1384330m1E.LIZJ(FeedPoiDouTagRootModule.class);
                    }
                    FrameLayout frameLayout = this.e;
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                    }
                }
                return false;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIILL(C1025120cfr itemFragment, VideoItemParams videoItemParams, InterfaceC1384330m1E ability, IFeedViewHolder holder) {
                Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(ability, "ability");
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.g = videoItemParams;
                this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id.ef6);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id.jm);
                this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id.bh4);
                this.d = ability;
                videoItemParams.LJLJJL(this.b.n3());
                videoItemParams.feedShareComponent = this.b;
                if (itemFragment instanceof C1025120cfr) {
                    this.c = (FeedItemFragmentVM) ViewModelProviders.of(itemFragment, itemFragment.getFactory()).get(FeedItemFragmentVM.class);
                }
            }
        };
    }
}
