package com.ss.android.ugc.aweme.slides.presenter;

import X.C1348690l5k;
import X.C1655810t56;
import X.C1656720t6Z;
import X.C1656860t6n;
import X.C1659220tAb;
import X.C1663390tHK;
import X.C1699140uCz;
import X.C962320b2Z;
import X.InterfaceC1658360t9D;
import Y.AObjectS170S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.ad.ab.AdImageUnitySettings;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesAweme;
import com.ss.android.ugc.aweme.slides.presenter.NormalHorizonPresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class NormalHorizonPresenter extends CommonHorizonPresenter {
    public boolean v1;
    public final C1656860t6n x1;

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final boolean p0() {
        return !PhotosService.LIZIZ.LJIJ(this.j, false);
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final void o0(boolean z) {
        if (!z) {
            r0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0t6n] */
    public NormalHorizonPresenter(View holderRootView) {
        super(holderRootView);
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        this.x1 = new HorizonImageLoadListener() { // from class: X.0t6n
            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onStarted(int i) {
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onBlurHashCompleted(C1664360tIt params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onCompleted(HorizonImageLoadParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                NormalHorizonPresenter normalHorizonPresenter = this.a;
                if (params.LJ == 0) {
                    if (!normalHorizonPresenter.v1) {
                        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = normalHorizonPresenter.s;
                        if (iFeedSlidesPhotosVM != null) {
                            iFeedSlidesPhotosVM.x40(true);
                        }
                        normalHorizonPresenter.v1 = true;
                    }
                } else {
                    normalHorizonPresenter.getClass();
                }
                EventBusWrapper.post(params);
            }

            @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
            public final void onFailed(HorizonImageLoadParams params) {
                Intrinsics.checkNotNullParameter(params, "params");
                NormalHorizonPresenter normalHorizonPresenter = this.a;
                if (params.LJ == 0) {
                    if (!normalHorizonPresenter.v1) {
                        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = normalHorizonPresenter.s;
                        if (iFeedSlidesPhotosVM != null) {
                            iFeedSlidesPhotosVM.x40(false);
                        }
                        normalHorizonPresenter.v1 = true;
                    }
                } else {
                    normalHorizonPresenter.getClass();
                }
                EventBusWrapper.post(params);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter, X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.p) != null) {
            qLiveData.observe(fragment, new AObjectS170S0100000_33(this, 386));
        }
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final void n0(int i) {
        QLiveData<Boolean> qLiveData;
        if (i == b0() - 1 && b0() > 1) {
            f0(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(this.j, 700L));
            C1655810t56 c1655810t56 = this.f;
            if (c1655810t56 != null && (qLiveData = c1655810t56.A) != null) {
                qLiveData.setValue(Boolean.TRUE);
            }
        }
        InterfaceC1658360t9D interfaceC1658360t9D = this.f12696t;
        if (interfaceC1658360t9D != null) {
            interfaceC1658360t9D.D91(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final CommonHorizonConfig W(VideoItemParams videoItemParams) {
        Aweme aweme;
        boolean z;
        boolean zIsPhotoPinchViewEnable;
        int size;
        Integer numValueOf;
        boolean z2;
        boolean z3;
        boolean z4;
        Aweme aweme2;
        Aweme aweme3;
        boolean z5;
        List<ImageUrlStruct> list;
        C1656720t6Z c1656720t6Z = this.H0;
        c1656720t6Z.getClass();
        boolean z6 = true;
        if ((!MemoriesAweme.Companion.isSubStory(c1656720t6Z.LIZ.videoItemParams.getAweme()) && (c1656720t6Z.LIZ.videoItemParams.LJJJLL() || c1656720t6Z.LIZ.videoItemParams.LJJJLIIL())) || FamiliarFeedService.INSTANCE.isFromFeedShareEventType(this.h) || videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || aweme.getAwemeType() != 134) {
            z = false;
        } else {
            z = true;
        }
        if (this.H0.LIZ.videoItemParams.LJJJJI().getStoryGroup() instanceof MixGroupStruct) {
            Aweme aweme4 = this.j;
            String str = this.h;
            if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(ActivityStack.getValidTopActivity(), str)) {
                zIsPhotoPinchViewEnable = C1699140uCz.LIZ(aweme4, str);
            } else {
                zIsPhotoPinchViewEnable = false;
            }
        } else {
            zIsPhotoPinchViewEnable = FeedPinchService.INSTANCE.getPinchService().isPhotoPinchViewEnable(this.j);
        }
        Aweme aweme5 = this.j;
        if (aweme5 != null && (list = aweme5.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.FEED);
        builder.adapterBackGroundColorByBitmap(true);
        PhotosService photosService = PhotosService.LIZIZ;
        builder.scrollAnimationDuration(photosService.getSlidesPhotoScrollAnimationDuration(this.j, 700L));
        builder.clipPlayDuration(photosService.LJIIJ(this.j));
        builder.progressInterval(500L);
        builder.showStickerTag(true);
        Aweme aweme6 = null;
        if (videoItemParams != null) {
            numValueOf = Integer.valueOf(videoItemParams.getPageType());
        } else {
            numValueOf = null;
        }
        builder.pageType(numValueOf);
        if (size > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        builder.enableLoopPlay(z2);
        builder.enableInnerPinch(z);
        builder.supportStableView(zIsPhotoPinchViewEnable);
        if (C1663390tHK.LIZIZ) {
            builder.backgroundTransformer(new C1659220tAb());
        }
        if (photosService.LJIJ(this.j, false)) {
            builder.dragEnabled(false);
            builder.pinchEnabled(FeedPinchService.INSTANCE.isVideoPinchExperimentOn());
            if (b0() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            builder.autoPlay(z5);
        } else {
            builder.pinchEnabled(FeedPinchService.INSTANCE.isVideoPinchExperimentOn());
            if (b0() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            builder.autoPlay(z3);
            builder.dragEnabled(true);
        }
        Aweme aweme7 = this.j;
        if (aweme7 != null && !aweme7.isAd() && size <= 1) {
            z4 = false;
        } else {
            z4 = true;
        }
        builder.useMusicBeatsDriver(z4);
        if (videoItemParams != null) {
            aweme2 = videoItemParams.getAweme();
        } else {
            aweme2 = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        if (awemeRawAdLIZIZ != null && Intrinsics.areEqual(awemeRawAdLIZIZ.getDisableRevealButton(), Boolean.TRUE)) {
            builder.pinchEnabled(false);
        }
        if (videoItemParams != null) {
            aweme3 = videoItemParams.getAweme();
        } else {
            aweme3 = null;
        }
        if (AwemeRawAdExtensions.LJIIJ(aweme3)) {
            if (videoItemParams != null) {
                aweme6 = videoItemParams.getAweme();
            }
            if (AwemeRawAdExtensions.LJIJ(aweme6) || ((C962320b2Z) AdImageUnitySettings.LIZIZ.getValue()).LIZ()) {
                z6 = false;
            }
            builder.stopByDrag(z6);
        }
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        AFLambdaS391S0000000_33 config = AFLambdaS391S0000000_33.get$arr$(ReportExperiment.MASK_REPORT);
        commonHorizonConfigBuild.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        config.invoke(commonHorizonConfigBuild.LJJIJLIJ);
        d0(commonHorizonConfigBuild);
        return commonHorizonConfigBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014d  */
    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter, X.C818380Vwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r13) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.slides.presenter.NormalHorizonPresenter.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
    public final void m0(int i, float f, long j, boolean z) {
        QLiveData<C1348690l5k> qLiveData;
        String aid;
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.B) != null) {
            Aweme aweme = this.j;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            qLiveData.setValue(new C1348690l5k(i, j, f, aid));
        }
    }
}
