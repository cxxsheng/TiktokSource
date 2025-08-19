package com.ss.android.ugc.aweme.commercialize.feed.ads4ads;

import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19818112Zc;
import X.C951880alj;
import X.InterfaceC944310aZW;
import X.InterfaceC951870ali;
import X.InterfaceC951890alk;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class Ads4AdsButtonComponent extends BaseAdFeedComponent {
    public InterfaceC951870ali A;
    public InterfaceC951890alk B;
    public final Lazy C;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.ADS4ADSBUTTON;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.u) != null) {
            c1673830tYA.observe(fragment, (Observer) this.C.getValue(), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        InterfaceC951870ali interfaceC951870ali = this.A;
        if (interfaceC951870ali != null) {
            interfaceC951870ali.hide();
        }
        InterfaceC951890alk interfaceC951890alk = this.B;
        if (interfaceC951890alk != null) {
            interfaceC951890alk.hide();
        }
        InterfaceC951870ali interfaceC951870ali2 = this.A;
        if (interfaceC951870ali2 != null) {
            interfaceC951870ali2.LJIJ();
        }
        InterfaceC951890alk interfaceC951890alk2 = this.B;
        if (interfaceC951890alk2 != null) {
            interfaceC951890alk2.LJIJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Boolean> c1673830tYA;
        super.LJJJJLI();
        if (this.a.getFragment() != null && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.u) != null) {
            c1673830tYA.removeObserver((Observer) this.C.getValue());
        }
        InterfaceC951870ali interfaceC951870ali = this.A;
        if (interfaceC951870ali != null) {
            interfaceC951870ali.hide();
        }
        InterfaceC951890alk interfaceC951890alk = this.B;
        if (interfaceC951890alk != null) {
            interfaceC951890alk.hide();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        ViewStub viewStub;
        ViewStub viewStub2;
        super.LJJIJLIJ();
        Aweme aweme = this.a.getAweme();
        if (aweme == null) {
            return;
        }
        View rootView = this.a.getRootView();
        if (this.A == null && (viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4rl_res_0x7f0ac76d)) != null) {
            ICommercializeFeedService iCommercializeFeedServiceLJJJJZI = CommercializeFeedServiceImpl.LJJJJZI();
            Context context = rootView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.A = iCommercializeFeedServiceLJJJJZI.LJI(viewStub2, context);
        }
        C951880alj c951880alj = new C951880alj(AwemeRawAdExtensions.LIZIZ(aweme), new ALambdaS853S0100000_22(this, 629), new ALambdaS906S0100000_22(this, 349));
        InterfaceC951870ali interfaceC951870ali = this.A;
        if (interfaceC951870ali != null) {
            interfaceC951870ali.LJJIZ(c951880alj);
        }
        if (this.B == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._7__res_0x7f0a05af)) != null) {
            ICommercializeFeedService iCommercializeFeedServiceLJJJJZI2 = CommercializeFeedServiceImpl.LJJJJZI();
            Context context2 = rootView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.B = iCommercializeFeedServiceLJJJJZI2.LJIJJ(viewStub, context2);
        }
        InterfaceC951890alk interfaceC951890alk = this.B;
        if (interfaceC951890alk != null) {
            interfaceC951890alk.LJJIZ(c951880alj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ads4AdsButtonComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 630));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        String aid;
        super.LJJJJI(str);
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            return;
        }
        InterfaceC951870ali interfaceC951870ali = this.A;
        if (interfaceC951870ali != null) {
            interfaceC951870ali.LJJJJJL();
        }
        InterfaceC951890alk interfaceC951890alk = this.B;
        if (interfaceC951890alk != null) {
            interfaceC951890alk.LJJJJJL();
        }
    }

    public static void LJJLIIIJJIZ(AwemeRawAd awemeRawAd, String str, String str2) {
        String creativeIdStr;
        String logExtra;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
            creativeIdStr = "0";
        }
        String string = null;
        if (awemeRawAd != null) {
            logExtra = awemeRawAd.getLogExtra();
            Long groupId = awemeRawAd.getGroupId();
            if (groupId != null) {
                string = groupId.toString();
            }
        } else {
            logExtra = null;
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str, creativeIdStr, logExtra, string, null);
        c19818112ZcLIZ.LIZLLL(str2, "refer");
        c19818112ZcLIZ.LJIIIZ();
    }
}
