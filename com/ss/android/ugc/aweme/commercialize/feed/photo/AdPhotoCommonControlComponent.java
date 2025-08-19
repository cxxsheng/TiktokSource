package com.ss.android.ugc.aweme.commercialize.feed.photo;

import X.C0G0D;
import X.C146D;
import X.C1657820t8L;
import X.C1672940tWj;
import X.C1673830tYA;
import X.C509050Jr2;
import X.C951690alQ;
import X.InterfaceC944310aZW;
import Y.AObjectS170S0100000_33;
import Y.AObjectS87S0200000_33;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdPhotoCommonControlComponent extends BaseAdFeedComponent {
    public int A;
    public IFeedSlidesPhotosVM B;
    public AdFeedPlayerVM C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final Map<Integer, Integer> G;
    public final AObjectS87S0200000_33 H;
    public final AObjectS170S0100000_33 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS87S0200000_33 f9184J;
    public final AObjectS87S0200000_33 K;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AdPhotoCommonControlCenter;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        Integer numValueOf;
        List<ImageUrlStruct> list;
        super.LJJIJLIJ();
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (list = aweme.images) != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        this.A = C0G0D.LJI(numValueOf);
        this.F = CommonAdDataBaseUtils.LJL(this.a.getAweme());
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C1673830tYA<Integer> c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2;
        C1657820t8L c1657820t8LUE0;
        C1657820t8L c1657820t8LWC;
        super.LJJJJLI();
        C1672940tWj.LIZJ = 0;
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.B;
        if (iFeedSlidesPhotosVM != null && (c1657820t8LWC = iFeedSlidesPhotosVM.wC()) != null) {
            c1657820t8LWC.LJFF(this.H);
        }
        IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.B;
        if (iFeedSlidesPhotosVM2 != null && (c1657820t8LUE0 = iFeedSlidesPhotosVM2.UE0()) != null) {
            c1657820t8LUE0.LJFF(this.I);
        }
        this.B = null;
        if (this.F) {
            AdFeedPlayerVM adFeedPlayerVM = this.C;
            if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.f8461t) != null) {
                c1673830tYA2.removeObserver(this.f9184J);
            }
            AdFeedPlayerVM adFeedPlayerVM2 = this.C;
            if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.u) != null) {
                c1673830tYA.removeObserver(this.K);
            }
            this.C = null;
            ((LinkedHashMap) this.G).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1657820t8L c1657820t8LBh0;
        C1673830tYA<Integer> c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2;
        C1657820t8L c1657820t8LUE0;
        C1657820t8L c1657820t8LWC;
        super.LJJJJJL();
        C1672940tWj.LIZJ = 0;
        C1672940tWj.LIZIZ = System.currentTimeMillis();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            IFeedSlidesPhotosVM feedSlidesPhotosVM = PhotosService.LIZIZ.getFeedSlidesPhotosVM(fragment);
            this.B = feedSlidesPhotosVM;
            if (feedSlidesPhotosVM != null && (c1657820t8LWC = feedSlidesPhotosVM.wC()) != null) {
                c1657820t8LWC.LIZ(fragment, this.H, true, AFLambdaS377S0000000_19.get$arr$(33));
            }
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.B;
            if (iFeedSlidesPhotosVM != null && (c1657820t8LUE0 = iFeedSlidesPhotosVM.UE0()) != null) {
                c1657820t8LUE0.LIZJ(fragment, this.I);
            }
            if (this.F) {
                AdFeedPlayerVM adFeedPlayerVM = null;
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ != null) {
                    adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class);
                }
                this.C = adFeedPlayerVM;
                if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.f8461t) != null) {
                    c1673830tYA2.observe(fragment, this.f9184J, false);
                    Integer value = c1673830tYA2.getValue();
                    if (value != null && value.intValue() >= 0) {
                        this.f9184J.onChanged(value);
                    }
                }
                AdFeedPlayerVM adFeedPlayerVM2 = this.C;
                if (adFeedPlayerVM2 != null && (c1673830tYA = adFeedPlayerVM2.u) != null) {
                    c1673830tYA.observe(fragment, this.K, false);
                }
            }
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM2 = this.B;
            if (iFeedSlidesPhotosVM2 != null && (c1657820t8LBh0 = iFeedSlidesPhotosVM2.bh0()) != null) {
                c1657820t8LBh0.LIZ(fragment, new C509050Jr2(new ALambdaS917S0100000_33(this, 188)), true, AFLambdaS377S0000000_19.get$arr$(33));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        this.E = false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        this.E = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPhotoCommonControlComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.E = true;
        this.G = new LinkedHashMap();
        this.H = new AObjectS87S0200000_33(this, provider, 12);
        this.I = new AObjectS170S0100000_33(this, 104);
        this.f9184J = new AObjectS87S0200000_33(this, provider, 14);
        this.K = new AObjectS87S0200000_33(this, provider, 13);
    }
}
