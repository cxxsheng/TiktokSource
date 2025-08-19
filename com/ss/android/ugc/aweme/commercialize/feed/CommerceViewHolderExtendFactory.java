package com.ss.android.ugc.aweme.commercialize.feed;

import X.C1384410m1M;
import X.InterfaceC1652660t01;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.feed.IAdNormalVideoService;
import com.ss.android.ugc.aweme.commercialize.feed.normalvideo.AdNormalVideoServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.normalvideo.CommonVideoDelegate;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.adapter.extend.FeedViewHolderExtendFactory;
import com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class CommerceViewHolderExtendFactory implements FeedViewHolderExtendFactory {
    public static volatile CommerceViewHolderExtendFactory LIZ;

    public static CommerceViewHolderExtendFactory LIZJ() {
        if (LIZ == null) {
            synchronized (CommerceViewHolderExtendFactory.class) {
                if (LIZ == null) {
                    LIZ = new CommerceViewHolderExtendFactory();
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
        return new C1384410m1M(param) { // from class: X.0tPz
            public final VideoViewHolderProducerParams a;
            public InterfaceC1668770tQ0 b;
            public FrameLayout c;
            public FrameLayout d;
            public MultiSegmentMaskView e;
            public View f;
            public InterfaceC1668730tPw g;
            public InterfaceC1666790tMo h;
            public ViewGroup i;
            public ViewGroup j;
            public IFeedViewHolder k;
            public VideoItemParams l;

            /* renamed from: m, reason: collision with root package name */
            public C1668780tQ1 f3607m;

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJI() {
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.LLLJL();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onResume() {
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.onResume();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LIZJ() {
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.unbind();
                }
                InterfaceC1666790tMo interfaceC1666790tMo = this.h;
                if (interfaceC1666790tMo != null) {
                    interfaceC1666790tMo.onUnBind();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJ() {
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.LLLLIIIILLL();
                    return false;
                }
                return false;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onDestroy() {
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.LLLLIIL();
                }
                InterfaceC1666790tMo interfaceC1666790tMo = this.h;
                if (interfaceC1666790tMo != null) {
                    interfaceC1666790tMo.onDestroy();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LIZ() {
                View view;
                BaseFeedViewHolder baseFeedViewHolder;
                WidgetManager widgetManager;
                ViewGroup viewGroup = this.i;
                if (viewGroup == null || (view = this.f) == null) {
                    return false;
                }
                C1668780tQ1 c1668780tQ1 = new C1668780tQ1(this.a.LIZ, viewGroup, view);
                this.f3607m = c1668780tQ1;
                IFeedViewHolder iFeedViewHolder = this.k;
                if ((iFeedViewHolder instanceof VideoViewHolder) && (baseFeedViewHolder = (BaseFeedViewHolder) iFeedViewHolder) != null && (widgetManager = baseFeedViewHolder.b) != null) {
                    widgetManager.bind(R.id._017_res_0x7f0aafe7, c1668780tQ1);
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onRecycle() {
                /*
                    r3 = this;
                    boolean r0 = com.ss.android.ugc.aweme.experiment.ViewLeakFixV3.LIZ()
                    if (r0 != 0) goto L7
                    return
                L7:
                    com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r1 = r3.k
                    boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder
                    r2 = 0
                    if (r0 == 0) goto L21
                    com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder r1 = (com.ss.android.ugc.aweme.feed.adapter.BaseFeedViewHolder) r1
                    if (r1 == 0) goto L21
                    com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager r1 = r1.b
                    if (r1 == 0) goto L21
                    X.0tQ1 r0 = r3.f3607m
                    r1.unBind(r0)
                    androidx.fragment.app.FragmentActivity r0 = r1.getActivity()
                    if (r0 != 0) goto L28
                L21:
                    X.0tQ1 r0 = r3.f3607m
                    if (r0 == 0) goto L28
                    r0.onDestroy()
                L28:
                    X.0tQ1 r0 = r3.f3607m
                    if (r0 == 0) goto L33
                    r0.i = r2
                    X.0Lbi r0 = r0.h
                    r0.LJIIJ()
                L33:
                    r3.f3607m = r2
                    X.0tMo r0 = r3.h
                    if (r0 == 0) goto L3c
                    r0.onRecycle()
                L3c:
                    X.0tPw r0 = r3.g
                    if (r0 == 0) goto L43
                    r0.onRecycle()
                L43:
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r3.l
                    if (r0 == 0) goto L50
                    X.19bm r0 = r0.LJ()
                    if (r0 == 0) goto L50
                    r0.LIZIZ(r2)
                L50:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1668760tPz.onRecycle():void");
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onViewHolderUnSelected() {
                VideoItemParams videoItemParams;
                FeedParam feedParamLJJ;
                Aweme aweme;
                int iHashCode;
                Aweme aweme2;
                SplashAdServices.getSplashAdService().getPreloadManager().LJIIL();
                VideoItemParams videoItemParams2 = this.l;
                String downloadUrl = null;
                if (videoItemParams2 != null && (aweme2 = videoItemParams2.getAweme()) != null && CommonAdDataBaseUtils.LJJJ(aweme2)) {
                    MultiSegmentMaskView multiSegmentMaskView = this.e;
                    View view = this.f;
                    BusinessComponentServiceUtils.getBusinessBridgeService().LIZ().getClass();
                    if (!C2271831DpK.LIZIZ) {
                        C1975807hp.LIZ(null, multiSegmentMaskView, view);
                        if (MemoriesAweme.Companion.isSubStory(aweme2)) {
                            multiSegmentMaskView.setVisibility(8);
                        }
                    }
                }
                SplashAdServices.LJII().LIZJ();
                VideoItemParams videoItemParams3 = this.l;
                if (videoItemParams3 == null || !videoItemParams3.isPoiExclusiveViewHolder) {
                    InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                    if (interfaceC1668730tPw != null) {
                        interfaceC1668730tPw.onViewHolderUnSelected();
                    }
                    InterfaceC1668770tQ0 interfaceC1668770tQ0 = this.b;
                    if (interfaceC1668770tQ0 != null) {
                        interfaceC1668770tQ0.onViewHolderUnSelected();
                    }
                }
                InterfaceC1666790tMo interfaceC1666790tMo = this.h;
                if (interfaceC1666790tMo != null) {
                    interfaceC1666790tMo.LJ();
                }
                VideoItemParams videoItemParams4 = this.l;
                if (videoItemParams4 != null && (aweme = videoItemParams4.getAweme()) != null && AwemeRawAdExtensions.LJII(aweme)) {
                    ITTDownloader downloader = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().getDownloader();
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null) {
                        downloadUrl = awemeRawAdLIZIZ.getDownloadUrl();
                    }
                    IFeedViewHolder iFeedViewHolder = this.k;
                    if (iFeedViewHolder != null) {
                        iHashCode = iFeedViewHolder.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    downloader.unbind(downloadUrl, iHashCode);
                }
                InterfaceC1668770tQ0 interfaceC1668770tQ02 = this.b;
                if (interfaceC1668770tQ02 != null && (videoItemParams = this.l) != null && (feedParamLJJ = videoItemParams.LJJ()) != null && feedParamLJJ.isCommerceHybridPage()) {
                    interfaceC1668770tQ02.onViewHolderUnSelected();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LIZIZ(float f) {
                InterfaceC1668770tQ0 interfaceC1668770tQ0 = this.b;
                if (interfaceC1668770tQ0 != null) {
                    interfaceC1668770tQ0.LIZIZ(f);
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIIZILJ(JSONObject jSONObject) {
                InterfaceC1668770tQ0 interfaceC1668770tQ0 = this.b;
                if (interfaceC1668770tQ0 != null) {
                    interfaceC1668770tQ0.LJFF();
                }
            }

            {
                Intrinsics.checkNotNullParameter(param, "param");
                this.a = param;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIIIIZZ(boolean z) {
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.LLLJIL(null, z);
                }
                InterfaceC1668770tQ0 interfaceC1668770tQ0 = this.b;
                if (interfaceC1668770tQ0 != null) {
                    interfaceC1668770tQ0.enterDislikeMode(z);
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIJ(C20279914Gs c20279914Gs) {
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.doAdaptation();
                }
                InterfaceC1668770tQ0 interfaceC1668770tQ0 = this.b;
                if (interfaceC1668770tQ0 != null) {
                    interfaceC1668770tQ0.doAdaptation();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onHolderPause(int i) {
                InterfaceC1668730tPw interfaceC1668730tPw;
                if (i != 4 && i != 5 && (interfaceC1668730tPw = this.g) != null) {
                    interfaceC1668730tPw.onHolderPause();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onHolderResume(int i) {
                InterfaceC1668730tPw interfaceC1668730tPw;
                VideoItemParams videoItemParams = this.l;
                if (videoItemParams != null && videoItemParams.getAweme() != null && (interfaceC1668730tPw = this.g) != null) {
                    interfaceC1668730tPw.onHolderResume();
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJIJJLI(View view) {
                Aweme aweme;
                VideoItemParams videoItemParams = this.l;
                if (videoItemParams != null) {
                    aweme = videoItemParams.getAweme();
                } else {
                    aweme = null;
                }
                if (view != null && aweme != null) {
                    if (CommonAdDataBaseUtils.LJJJ(aweme)) {
                        return SplashAdServices.getSplashAdService().LJIIIZ(aweme);
                    }
                    return this instanceof C1390250mAm;
                }
                return this instanceof C1390250mAm;
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void onViewHolderSelected(int i) {
                boolean z;
                InterfaceC1668730tPw interfaceC1668730tPw;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                FeedViewPagerContext feedViewPagerContext;
                Aweme aweme;
                String eventType;
                VideoItemParams videoItemParams;
                C1025120cfr c1025120cfr;
                ViewGroup viewGroup;
                VideoItemParams videoItemParams2 = this.l;
                Aweme aweme2 = null;
                if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null) {
                    if (CommonAdDataBaseUtils.LJJJ(aweme) && !CommonAdDataBaseUtils.LJJJI(aweme) && (videoItemParams = this.l) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (viewGroup = this.j) != null) {
                        SplashAdServices.getSplashServiceV2().LJIIIIZZ(viewGroup, c1025120cfr, aweme);
                    }
                    VideoItemParams videoItemParams3 = this.l;
                    if (videoItemParams3 != null) {
                        eventType = videoItemParams3.getEventType();
                    } else {
                        eventType = null;
                    }
                    if (C1965407g9.LIZ(eventType)) {
                        SplashAdServices.LJII().LJI(this.a.LJ.getContext(), aweme);
                        SplashAdServices.LJII().LJIIIIZZ(this.a.LJ.getContext(), aweme);
                    }
                }
                VideoItemParams videoItemParams4 = this.l;
                if (videoItemParams4 != null && (interfaceC1659530tB6 = videoItemParams4.mFeedContext) != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && feedViewPagerContext.a.ignorePageSelectedForPlayer()) {
                    z = true;
                } else {
                    z = false;
                }
                VideoItemParams videoItemParams5 = this.l;
                if ((videoItemParams5 == null || !videoItemParams5.isPoiExclusiveViewHolder) && !z && (interfaceC1668730tPw = this.g) != null) {
                    interfaceC1668730tPw.LIZIZ();
                }
                InterfaceC1666790tMo interfaceC1666790tMo = this.h;
                if (interfaceC1666790tMo != null) {
                    interfaceC1666790tMo.LIZIZ();
                }
                InterfaceC1668770tQ0 interfaceC1668770tQ0 = this.b;
                if (interfaceC1668770tQ0 != null) {
                    VideoItemParams videoItemParams6 = this.l;
                    if (videoItemParams6 != null) {
                        aweme2 = videoItemParams6.getAweme();
                    }
                    interfaceC1668770tQ0.LIZJ(i, aweme2);
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIILIIL(Aweme aweme) {
                VideoItemParams videoItemParams;
                VideoItemParams videoItemParams2;
                FeedParam feedParamLJJ;
                ViewGroup viewGroup;
                IAdNormalVideoService iAdNormalVideoServiceLIZIZ;
                C21615119bm c21615119bmLJ;
                String eventType;
                C21615119bm c21615119bmLJ2;
                String eventType2;
                Fragment fragment;
                C1318760kJT c1318760kJT;
                C1025120cfr c1025120cfr = null;
                if (CommercializeGlueService.LJJIFFI().LJIILIIL(aweme)) {
                    if (this.g == null) {
                        InterfaceC792450Uw4 interfaceC792450Uw4LIZLLL = C1349370l6q.LIZLLL();
                        IFeedViewHolder iFeedViewHolder = this.k;
                        View view = this.a.LIZ;
                        VideoItemParams videoItemParams3 = this.l;
                        if (videoItemParams3 != null) {
                            eventType2 = videoItemParams3.getEventType();
                        } else {
                            eventType2 = null;
                        }
                        int iLIZ = this.a.LJI.LIZ();
                        VideoItemParams videoItemParams4 = this.l;
                        if (videoItemParams4 != null) {
                            fragment = videoItemParams4.fragment;
                        } else {
                            fragment = null;
                        }
                        C215181192y c215181192yLIZ = interfaceC792450Uw4LIZLLL.LIZ(iFeedViewHolder, view, eventType2, iLIZ, fragment);
                        if (this.a.LJI.LJ() != null) {
                            c215181192yLIZ.LJII(this.a.LJI.LJ());
                        }
                        VideoItemParams videoItemParams5 = this.l;
                        if (videoItemParams5 != null) {
                            c1318760kJT = videoItemParams5.mDataCenter;
                        } else {
                            c1318760kJT = null;
                        }
                        c215181192yLIZ.LJIIJJI = c1318760kJT;
                        if (videoItemParams5 != null) {
                            videoItemParams5.LJJLIIIJ(c215181192yLIZ.LJJIJ);
                        }
                        VideoItemParams videoItemParams6 = this.l;
                        if (videoItemParams6 != null) {
                            videoItemParams6.LJJLIIIJILLIZJL(c215181192yLIZ.LJIILIIL);
                        }
                        this.g = c215181192yLIZ;
                    }
                } else {
                    VideoItemParams videoItemParams7 = this.l;
                    if ((videoItemParams7 == null || videoItemParams7.LIZJ() == null) && (videoItemParams = this.l) != null) {
                        videoItemParams.LJJLIIIJ(new InterfaceC1564960qiZ() { // from class: X.0tQ2
                            @Override // X.InterfaceC1564960qiZ
                            public final void LIZ(int i) {
                            }

                            @Override // X.InterfaceC1564960qiZ
                            public final /* synthetic */ void LIZIZ() {
                            }
                        });
                    }
                    VideoItemParams videoItemParams8 = this.l;
                    if ((videoItemParams8 == null || videoItemParams8.LJ() == null) && (videoItemParams2 = this.l) != null) {
                        videoItemParams2.LJJLIIIJILLIZJL(new C21615119bm());
                    }
                    VideoItemParams videoItemParams9 = this.l;
                    if (videoItemParams9 != null && (feedParamLJJ = videoItemParams9.LJJ()) != null && aweme != null) {
                        aweme.setActivityId(feedParamLJJ.getActivityId());
                        aweme.setNewSourceType(feedParamLJJ.getNewSourceType());
                        aweme.setNewSourceId(feedParamLJJ.getNewSourceId());
                    }
                }
                VideoItemParams videoItemParams10 = this.l;
                if (videoItemParams10 != null && (c21615119bmLJ2 = videoItemParams10.LJ()) != null) {
                    c21615119bmLJ2.LIZIZ(this.k);
                }
                VideoItemParams videoItemParams11 = this.l;
                if (videoItemParams11 != null && (c21615119bmLJ = videoItemParams11.LJ()) != null) {
                    Context contextP = this.a.LIZLLL.getContextP();
                    VideoItemParams videoItemParams12 = this.l;
                    if (videoItemParams12 != null) {
                        eventType = videoItemParams12.getEventType();
                    } else {
                        eventType = null;
                    }
                    c21615119bmLJ.LJIIIIZZ(contextP, aweme, eventType);
                }
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    VideoItemParams videoItemParams13 = this.l;
                    if (videoItemParams13 != null) {
                        c1025120cfr = videoItemParams13.feedItemFragment;
                    }
                    interfaceC1668730tPw.LJ(c1025120cfr);
                }
                VideoItemParams videoItemParams14 = this.l;
                if (videoItemParams14 != null) {
                    videoItemParams14.commerceDelegate = this.g;
                }
                if (this.h == null && (viewGroup = this.j) != null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdNormalVideoService.class, false);
                    if (serviceFromMap != null) {
                        iAdNormalVideoServiceLIZIZ = (IAdNormalVideoService) serviceFromMap;
                    } else {
                        iAdNormalVideoServiceLIZIZ = AdNormalVideoServiceImpl.LIZIZ();
                    }
                    CommonVideoDelegate commonVideoDelegateLIZ = iAdNormalVideoServiceLIZIZ.LIZ(this.a.LJI.LIZ(), viewGroup);
                    this.h = commonVideoDelegateLIZ;
                    VideoItemParams videoItemParams15 = this.l;
                    if (videoItemParams15 != null) {
                        videoItemParams15.commonVideoDelegate = commonVideoDelegateLIZ;
                    }
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIILJJIL(Aweme aweme, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                InterfaceC1668770tQ0 interfaceC1668770tQ0 = this.b;
                if (interfaceC1668770tQ0 != null) {
                    interfaceC1668770tQ0.LJII(aweme);
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJII(String str, boolean z) {
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.LLLJIL(str, z);
                }
                InterfaceC1666790tMo interfaceC1666790tMo = this.h;
                if (interfaceC1666790tMo != null) {
                    interfaceC1666790tMo.LLLJIL(str, z);
                }
                InterfaceC1668770tQ0 interfaceC1668770tQ0 = this.b;
                if (interfaceC1668770tQ0 != null) {
                    interfaceC1668770tQ0.openCleanMode(z);
                }
            }

            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final boolean LJIIIZ(int i, Aweme aweme) {
                String eventType;
                C21615119bm c21615119bmLJ;
                String eventType2;
                C21615119bm c21615119bmLJ2;
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (CommonAdDataBaseUtils.LJJJ(aweme) && !CommonAdDataBaseUtils.LJJJI(aweme) && (viewGroup = this.j) != null) {
                    SplashAdServices.getSplashServiceV2().LIZLLL(aweme, viewGroup, this.k);
                }
                VideoItemParams videoItemParams = this.l;
                if (videoItemParams != null && (c21615119bmLJ2 = videoItemParams.LJ()) != null) {
                    c21615119bmLJ2.LIZIZ(this.k);
                }
                VideoItemParams videoItemParams2 = this.l;
                C1318760kJT c1318760kJT = null;
                if (videoItemParams2 != null && (c21615119bmLJ = videoItemParams2.LJ()) != null) {
                    Context contextP = this.a.LIZLLL.getContextP();
                    VideoItemParams videoItemParams3 = this.l;
                    if (videoItemParams3 != null) {
                        eventType2 = videoItemParams3.getEventType();
                    } else {
                        eventType2 = null;
                    }
                    c21615119bmLJ.LJIIIIZZ(contextP, aweme, eventType2);
                }
                InterfaceC1668730tPw interfaceC1668730tPw = this.g;
                if (interfaceC1668730tPw != null) {
                    interfaceC1668730tPw.bind(aweme);
                }
                InterfaceC1666790tMo interfaceC1666790tMo = this.h;
                if (interfaceC1666790tMo != null) {
                    VideoItemParams videoItemParams4 = this.l;
                    if (videoItemParams4 != null) {
                        c1318760kJT = videoItemParams4.mDataCenter;
                    }
                    interfaceC1666790tMo.LJII(c1318760kJT);
                }
                InterfaceC1666790tMo interfaceC1666790tMo2 = this.h;
                if (interfaceC1666790tMo2 != null) {
                    VideoItemParams videoItemParams5 = this.l;
                    if (videoItemParams5 == null || (eventType = videoItemParams5.getEventType()) == null) {
                        eventType = "";
                    }
                    interfaceC1666790tMo2.LJFF(aweme, this.k, eventType);
                }
                InterfaceC1668730tPw interfaceC1668730tPw2 = this.g;
                if (interfaceC1668730tPw2 != null) {
                    interfaceC1668730tPw2.LJFF();
                    return false;
                }
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v8, types: [X.0UZ6] */
            @Override // X.C1384410m1M, X.InterfaceC1652660t01
            public final void LJIILL(C1025120cfr itemFragment, VideoItemParams videoItemParams, InterfaceC1384330m1E ability, IFeedViewHolder holder) {
                Intrinsics.checkNotNullParameter(itemFragment, "itemFragment");
                Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
                Intrinsics.checkNotNullParameter(ability, "ability");
                Intrinsics.checkNotNullParameter(holder, "holder");
                this.k = holder;
                this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id.ef6);
                this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id.ef__res_0x7f0a2162);
                this.i = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id.bh4);
                this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id._4ql_res_0x7f0ac745);
                this.e = (MultiSegmentMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id.j8a);
                this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ, R.id.p___res_0x7f0a6c65);
                ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                Context context = this.a.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Fragment fragment = this.a.LJ;
                InterfaceC1668770tQ0 eCVideoViewHolder = iCommerceServiceLIZIZ.getECVideoViewHolder(context, fragment, fragment.getView(), this.c, this.d, this.a.LJI.LIZLLL(), this.a.LJI.LJ(), this.a.LJI.LIZIZ(), holder);
                this.b = eCVideoViewHolder;
                if (eCVideoViewHolder != 0) {
                    eCVideoViewHolder.LJIIIIZZ(this.i, new InterfaceC773370UFg(this.a.LIZ) { // from class: X.0UZ6
                        public final View LIZ;

                        @Override // X.InterfaceC773370UFg
                        public final boolean LIZ() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.ikn);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
                                return false;
                            }
                            return true;
                        }

                        {
                            Intrinsics.checkNotNullParameter(view, "view");
                            this.LIZ = view;
                        }
                    });
                }
                InterfaceC1666790tMo interfaceC1666790tMo = this.h;
                if (interfaceC1666790tMo != null) {
                    interfaceC1666790tMo.LJII(videoItemParams.mDataCenter);
                }
                videoItemParams.mECVideoViewHolder = this.b;
                this.l = videoItemParams;
            }
        };
    }
}
