package com.ss.android.ugc.aweme.slides.uimodule;

import X.C1093580eSH;
import X.C1654400t2p;
import X.C1656480t6B;
import X.InterfaceC1673860tYD;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter;
import com.ss.android.ugc.aweme.slides.presenter.MemoriesHorizonPresenter;
import com.ss.android.ugc.aweme.slides.presenter.NormalHorizonPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CommonHorizonModule extends FamiliarFeedModule {
    public final CommonHorizonPresenter a;

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d10a0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommonHorizonModule";
    }

    @Override // com.ss.android.ugc.aweme.familiar.quick.FamiliarFeedModule
    public final QIPresenter LJIJ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        String eventType = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        InterfaceC1673860tYD interfaceC1673860tYDLIZIZ = C1093580eSH.LIZIZ.LIZIZ();
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
            eventType = videoItemParams.getEventType();
        } else {
            aweme = null;
        }
        if (interfaceC1673860tYDLIZIZ.LJIIIIZZ(aweme, eventType)) {
            return 8;
        }
        return super.visibility(qModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonHorizonModule(final View holderRootView, C1654400t2p config) {
        CommonHorizonPresenter normalHorizonPresenter;
        super(R.id.yk4);
        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LIZ) {
            if (!config.LIZIZ) {
                if (config.LIZJ) {
                    normalHorizonPresenter = new MemoriesHorizonPresenter(holderRootView);
                } else {
                    normalHorizonPresenter = new C1656480t6B(holderRootView);
                }
            } else {
                normalHorizonPresenter = new CommonHorizonPresenter(holderRootView) { // from class: X.0t6C
                    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
                    public final boolean Z() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
                    public final void n0(int i) {
                    }

                    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
                    public final void o0(boolean z) {
                        if (!z) {
                            r0();
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(holderRootView);
                        Intrinsics.checkNotNullParameter(holderRootView, "holderRootView");
                    }

                    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
                    public final void k0(int i) {
                        super.k0(i);
                        if (i == b0() - 1) {
                            f0(0L);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter, X.C818380Vwn
                    public final void bind(VideoItemParams videoItemParams) {
                        super.bind(videoItemParams);
                        if (videoItemParams == null) {
                            return;
                        }
                        ICommonHorizonView iCommonHorizonViewA0 = a0();
                        CommonHorizonModel commonHorizonModel = new CommonHorizonModel(this.j, null, 6);
                        commonHorizonModel.LJII = Integer.valueOf(videoItemParams.LJJ().getPageType());
                        commonHorizonModel.LJIIIIZZ = videoItemParams.LJJ().getPreviousPage();
                        V(commonHorizonModel);
                        iCommonHorizonViewA0.bind(commonHorizonModel);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
                    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig W(com.ss.android.ugc.aweme.feed.model.VideoItemParams r8) {
                        /*
                            r7 = this;
                            r2 = 0
                            if (r8 == 0) goto Lad
                            androidx.fragment.app.Fragment r0 = r8.fragment
                            if (r0 == 0) goto Lad
                            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                            if (r0 == 0) goto Lad
                            android.content.Intent r1 = r0.getIntent()
                            if (r1 == 0) goto Lad
                            java.lang.String r0 = "id"
                            java.lang.String r1 = r1.getStringExtra(r0)
                        L19:
                            boolean r0 = r7.z
                            r3 = 0
                            if (r0 == 0) goto Lab
                            if (r1 == 0) goto Lab
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.j
                            if (r0 == 0) goto L28
                            java.lang.String r2 = r0.getAid()
                        L28:
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                            if (r0 == 0) goto Lab
                            androidx.fragment.app.Fragment r0 = r8.fragment
                            if (r0 == 0) goto Lab
                            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                            if (r0 == 0) goto Lab
                            android.content.Intent r1 = r0.getIntent()
                            if (r1 == 0) goto La9
                            java.lang.String r0 = "photos_position"
                            int r0 = r1.getIntExtra(r0, r3)
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                            if (r0 == 0) goto La9
                            int r6 = r0.intValue()
                        L4e:
                            r7.z = r3
                        L50:
                            com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig$Builder r4 = new com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig$Builder
                            r4.<init>()
                            com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom r0 = com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom.FEED
                            r4.enterFrom(r0)
                            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r5 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
                            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r7.j
                            r0 = 700(0x2bc, double:3.46E-321)
                            long r0 = r5.getSlidesPhotoScrollAnimationDuration(r2, r0)
                            r4.scrollAnimationDuration(r0)
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.j
                            long r0 = r5.LJIIJ(r0)
                            r4.clipPlayDuration(r0)
                            r2 = 1
                            r4.dragEnabled(r2)
                            r0 = 300(0x12c, double:1.48E-321)
                            r4.progressInterval(r0)
                            r4.initPosition(r6)
                            r4.showStickerTag(r2)
                            int r0 = r7.b0()
                            if (r0 <= 0) goto La7
                            r0 = 1
                        L86:
                            r4.autoPlay(r0)
                            r4.pinchEnabled(r2)
                            r4.useMusicBeatsDriver(r2)
                            X.0t8P r1 = r7.r
                            if (r1 == 0) goto L9c
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.k
                            int r0 = r1.o90(r0)
                            if (r0 != r2) goto L9c
                            r3 = 1
                        L9c:
                            r4.needOptAnim(r3)
                            com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig r0 = r4.build()
                            r7.d0(r0)
                            return r0
                        La7:
                            r0 = 0
                            goto L86
                        La9:
                            r6 = 0
                            goto L4e
                        Lab:
                            r6 = 0
                            goto L50
                        Lad:
                            r1 = r2
                            goto L19
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1656490t6C.W(com.ss.android.ugc.aweme.feed.model.VideoItemParams):com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig");
                    }

                    @Override // com.ss.android.ugc.aweme.slides.presenter.CommonHorizonPresenter
                    public final void m0(int i, float f, long j, boolean z) {
                        QLiveData<C1348690l5k> qLiveData;
                        String aid;
                        float fB0 = b0();
                        float f2 = ((i * 100.0f) / fB0) + (f / fB0);
                        C1655810t56 c1655810t56 = this.f;
                        if (c1655810t56 != null && (qLiveData = c1655810t56.B) != null) {
                            Aweme aweme = this.j;
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            qLiveData.setValue(new C1348690l5k(i, j, f2, aid));
                        }
                    }
                };
            }
        } else {
            normalHorizonPresenter = new NormalHorizonPresenter(holderRootView);
        }
        this.a = normalHorizonPresenter;
    }
}
