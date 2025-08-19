package com.ss.android.ugc.aweme.commercialize.feed.photo;

import X.C1025120cfr;
import X.C1672940tWj;
import X.C1690660tzJ;
import X.C951690alQ;
import X.InterfaceC1659530tB6;
import Y.AObjectS165S0100000_28;
import Y.AObjectS170S0100000_33;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ImageAdData;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdFeedPhotoComponent extends AbsFeedComponent {
    public Aweme j;
    public final AObjectS165S0100000_28 k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS170S0100000_33 f9183m;
    public final AObjectS170S0100000_33 n;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AdFeedPhotoComponent";
    }

    public final boolean LJJZ() {
        Aweme aweme;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ;
        ImageAdData imageAdData;
        AwemeRawAd awemeRawAdLIZIZ2;
        boolean zLJJLIIIJ = PhotosService.LIZIZ.LJJLIIIJ();
        Aweme aweme3 = this.j;
        if ((aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && Intrinsics.areEqual(awemeRawAdLIZIZ2.getDisableRevealButton(), Boolean.TRUE)) || !zLJJLIIIJ || (aweme = this.j) == null || !AwemeRawAdExtensions.LJIIJ(aweme) || CommonAdDataBaseUtils.LJL(this.j) || ((aweme2 = this.j) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (imageAdData = awemeRawAdLIZIZ.getImageAdData()) != null && imageAdData.getAdType() == 2)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void handleSingleClick() {
        boolean z;
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        IFeedSlidesPhotosVM feedSlidesPhotosVM2;
        AwemeRawAd awemeRawAdLIZIZ;
        ImageAdData imageAdData;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ2;
        ImageAdData imageAdData2;
        AwemeRawAd awemeRawAdLIZIZ3;
        ImageAdData imageAdData3;
        Aweme aweme2 = this.j;
        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (imageAdData3 = awemeRawAdLIZIZ3.getImageAdData()) != null && imageAdData3.getAdType() == 2) {
            z = true;
        } else {
            z = false;
        }
        Aweme aweme3 = this.j;
        Context context = null;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && (imageAdData = awemeRawAdLIZIZ.getImageAdData()) != null && Integer.valueOf(imageAdData.getAdType()) != null && (aweme = this.j) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (imageAdData2 = awemeRawAdLIZIZ2.getImageAdData()) != null) {
            imageAdData2.getAdType();
        }
        boolean zLJJLIIIJ = PhotosService.LIZIZ.LJJLIIIJ();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Aweme aweme4 = this.j;
            if (aweme4 != null && AwemeRawAdExtensions.LJIIJ(aweme4) && !CommonAdDataBaseUtils.LJL(this.j) && (!zLJJLIIIJ || z)) {
                if (this.a.feedPlayerContext().LJIJJLI(this.j)) {
                    IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
                    Fragment fragment = getFragment();
                    if (fragment != null) {
                        context = fragment.getContext();
                    }
                    iFeedRawAdLogServiceLJLLI.LJJJJLI(context, this.j, C1672940tWj.LIZJ);
                    IFeedViewHolder currentViewHolder = getCurrentViewHolder();
                    if (currentViewHolder != null && (feedSlidesPhotosVM2 = currentViewHolder.getFeedSlidesPhotosVM()) != null) {
                        feedSlidesPhotosVM2.yA(false, false);
                    }
                } else if (this.a.feedPlayerContext().LJIJI(this.j)) {
                    IFeedRawAdLogService iFeedRawAdLogServiceLJLLI2 = FeedRawAdLogServiceImpl.LJLLI();
                    Fragment fragment2 = getFragment();
                    if (fragment2 != null) {
                        context = fragment2.getContext();
                    }
                    iFeedRawAdLogServiceLJLLI2.LJJLIIIIJ(context, this.j, C1672940tWj.LIZJ);
                    IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
                    if (currentViewHolder2 != null && (feedSlidesPhotosVM = currentViewHolder2.getFeedSlidesPhotosVM()) != null) {
                        feedSlidesPhotosVM.yA(true, false);
                    }
                }
            }
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        this.l = CommonAdDataBaseUtils.LJL(this.j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdFeedPhotoComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.k = new AObjectS165S0100000_28(this, 32);
        this.f9183m = new AObjectS170S0100000_33(this, 102);
        this.n = new AObjectS170S0100000_33(this, 103);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        IFeedSlidesPhotosVM feedSlidesPhotosVM;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        this.j = getCurrentAweme();
        IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
        if (currentViewHolderP != null && (feedSlidesPhotosVM = currentViewHolderP.getFeedSlidesPhotosVM()) != null) {
            feedSlidesPhotosVM.cC(false, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final boolean rq(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            boolean z = false;
            if (LJJZ()) {
                LJL(aweme, "graph", false);
                z = true;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        IFeedViewHolder currentViewHolder;
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        ViewModelProvider viewModelProviderLIZ;
        FeedItemFragmentVM feedItemFragmentVM;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        this.j = currentAweme;
        if (currentAweme != null && AwemeRawAdExtensions.LJIIJ(currentAweme) && (currentViewHolder = getCurrentViewHolder()) != null && (videoItemParams = currentViewHolder.getVideoItemParams()) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && (viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true)) != null && (feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class)) != null) {
            QArchLiveData<Boolean> qArchLiveData = feedItemFragmentVM.M5;
            if (qArchLiveData != null) {
                qArchLiveData.observe(c1025120cfr, this.k);
            }
            QLiveData<String> qLiveData = feedItemFragmentVM.i;
            if (qLiveData != null) {
                qLiveData.observe(c1025120cfr, this.f9183m);
            }
            QLiveData<String> qLiveData2 = feedItemFragmentVM.h;
            if (qLiveData2 != null) {
                qLiveData2.observe(c1025120cfr, this.n);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d6 A[PHI: r11
      0x02d6: PHI (r11v4 int) = (r11v3 int), (r11v6 int), (r11v6 int) binds: [B:144:0x02d2, B:12:0x0026, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(com.ss.android.ugc.aweme.feed.model.Aweme r16, java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.photo.AdFeedPhotoComponent.LJL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):void");
    }
}
