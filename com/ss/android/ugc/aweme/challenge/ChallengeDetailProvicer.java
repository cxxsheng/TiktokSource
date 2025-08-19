package com.ss.android.ugc.aweme.challenge;

import X.C1330610kca;
import X.C21426618mT;
import X.InterfaceC1329650kb2;
import X.InterfaceC1331020kdF;
import X.InterfaceC926670a74;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.live.LiveChallengeDetailDelegate;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetail;
import com.ss.android.ugc.aweme.challenge.pageparam.ButtonType;
import com.ss.android.ugc.aweme.challenge.pageparam.HeaderParam;
import com.ss.android.ugc.aweme.challenge.service.IChallengeDetailProvider;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.commerce_challenge_api.model.PageType;
import com.ss.android.ugc.aweme.commerce_challenge_impl.service.CommerceChallengeServiceImpl;
import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;

/* loaded from: classes22.dex */
public class ChallengeDetailProvicer implements IChallengeDetailProvider {
    public static ChallengeDetailProvicer instance = new ChallengeDetailProvicer();

    @Override // com.ss.android.ugc.aweme.challenge.service.IChallengeDetailProvider
    public InterfaceC926670a74 createLiveChallengeDelegate() {
        return new LiveChallengeDetailDelegate();
    }

    @Override // com.ss.android.ugc.aweme.challenge.service.IChallengeDetailProvider
    public InterfaceC1329650kb2 createCommerceHeaderDelegate() {
        C21426618mT.LIZIZ("商业化挑战页", "创建CommerceHeaderDelegate");
        return new InterfaceC1329650kb2() { // from class: X.0kbp
            public final InterfaceC1330150kbq LIZ = CommerceChallengeServiceImpl.LJJ().createCommerceHeaderDelegate();

            @Override // X.InterfaceC1329650kb2
            public final void LIZ() {
                this.LIZ.LIZ();
            }

            @Override // X.InterfaceC1329650kb2
            public final void LIZIZ() {
                this.LIZ.LIZIZ();
            }

            @Override // X.InterfaceC1329650kb2
            public final void LIZLLL() {
                this.LIZ.LIZLLL();
            }

            @Override // X.InterfaceC1329650kb2
            public final void onDestroy() {
                this.LIZ.onDestroy();
            }

            @Override // X.InterfaceC1329650kb2
            public final void onScrollEnd() {
                this.LIZ.onScrollEnd();
            }

            @Override // X.InterfaceC1329650kb2
            public final void LJ(float f) {
                this.LIZ.LJ(f);
            }

            @Override // X.InterfaceC1329650kb2
            public final void LJII(C05FI c05fi) {
                this.LIZ.LJIIJ(c05fi);
            }

            @Override // X.InterfaceC1329650kb2
            public final void LJFF(ChallengeDetail challengeDetail, Lifecycle lifecycle, SimpleAdInfo simpleAdInfo) {
                this.LIZ.LJIIIIZZ(challengeDetail.getChallenge(), challengeDetail.getSlideTitle(), challengeDetail.getSlideList(), lifecycle, simpleAdInfo);
            }

            @Override // X.InterfaceC1329650kb2
            public final void LJI(View view, FrameLayout frameLayout, HeaderParam headerParam) {
                int i;
                PageType pageType;
                InterfaceC1330150kbq interfaceC1330150kbq = this.LIZ;
                if (headerParam.getButtonType() == ButtonType.TYPE_NORMAL) {
                    i = 0;
                } else {
                    i = 1;
                }
                String enterFrom = headerParam.getEnterFrom();
                if (headerParam.getUseNewDescStyle()) {
                    pageType = PageType.TYPE_NORMAL;
                } else {
                    pageType = PageType.TYPE_COMMERCE;
                }
                interfaceC1330150kbq.LJIILJJIL(frameLayout, view, new C776950UTa(i, enterFrom, pageType));
                this.LIZ.LJII((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._44p_res_0x7f0ac980));
                this.LIZ.LJIILL((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._44q_res_0x7f0ac981));
                InterfaceC1330150kbq interfaceC1330150kbq2 = this.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._44s_res_0x7f0ac983);
                interfaceC1330150kbq2.LJIIL();
                this.LIZ.LJIIJJI((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._44t_res_0x7f0ac984));
                this.LIZ.LJFF((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._468_res_0x7f0ac9e7));
                this.LIZ.LJIILLIIL((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._469_res_0x7f0ac9e8));
                this.LIZ.LIZJ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._44r_res_0x7f0ac982));
                if (headerParam.getButtonType() == ButtonType.TYPE_TRANSFORM) {
                    this.LIZ.LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._05d_res_0x7f0ab069));
                    this.LIZ.LJIIIZ((CheckableImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.nrz));
                    this.LIZ.LJIILIIL((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._3hb_res_0x7f0abf7f));
                }
                C21426618mT.LIZIZ("商业化挑战页", "CommerceHeaderDelegate initView");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.challenge.service.IChallengeDetailProvider
    public InterfaceC1331020kdF createCommerceDelegate(View view, ChallengeDetailFragment challengeDetailFragment) {
        C21426618mT.LIZIZ("商业化挑战页", "创建CommerceDelegate");
        return new C1330610kca(view, challengeDetailFragment);
    }
}
