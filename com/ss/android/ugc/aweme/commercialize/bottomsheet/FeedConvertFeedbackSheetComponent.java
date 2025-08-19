package com.ss.android.ugc.aweme.commercialize.bottomsheet;

import X.AnonymousClass1935;
import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C19818112Zc;
import X.C787810Uoa;
import X.C929260aBF;
import X.InterfaceC787820Uob;
import X.InterfaceC944310aZW;
import Y.AObjectS95S0200000_44;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ConvertPopupInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedConvertFeedbackSheetComponent extends BaseAdFeedComponent {
    public volatile boolean A;
    public long B;
    public final Lazy C;
    public final Lazy D;
    public boolean E;
    public DuxPopupNotice F;
    public final AObjectS95S0200000_44 G;
    public final AnonymousClass1935 H;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.FEED_CONVERT_FEEDBACK_SHEET;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1673740tY1 c1673740tY1;
        C1673830tYA<C929260aBF> c1673830tYA;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c1673740tY1 = this.b) != null && (c1673830tYA = c1673740tY1.g) != null) {
            c1673830tYA.observe(fragment, this.G, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<C929260aBF> c1673830tYA;
        super.LJJJJL();
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.g) != null) {
            c1673830tYA.removeObserver(this.G);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        C787810Uoa.LJII(this.H);
        DuxPopupNotice duxPopupNotice = this.F;
        if (duxPopupNotice != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJJJJJL();
        C787810Uoa.LJFF(this.H, CollectionsKt__CollectionsKt.listOf((Object[]) new ConvertPageType[]{ConvertPageType.AD_PROFILE_PAGE, ConvertPageType.LANDING_PAGE, ConvertPageType.OTHER_APP_PAGE}));
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && !awemeRawAdLIZIZ.getHasConfirmOrderCenterTips()) {
            this.a.LJIIIIZZ(2, null).postDelayed(new FeedConvertFeedbackSheetComponent$showConfirmTips$1(this), 300L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1935] */
    public FeedConvertFeedbackSheetComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = -1L;
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(234));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(235));
        this.E = true;
        this.G = new AObjectS95S0200000_44(this, provider, 6);
        this.H = new InterfaceC787820Uob() { // from class: X.1935
            @Override // X.InterfaceC787820Uob
            public final void Gg(int i, long j, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.InterfaceC787820Uob
            public final void S1(int i, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.a.A = true;
                this.a.B = System.currentTimeMillis();
            }
        };
    }

    public final void LJJLIIIJJIZ(String str, String str2) {
        AwemeRawAd awemeRawAdLIZIZ;
        ConvertPopupInfo convertPopupInfo;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (convertPopupInfo = awemeRawAdLIZIZ.getConvertPopupInfo()) != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("ad_order_confirm", awemeRawAdLIZIZ, str, null);
            c19818112ZcLJ.LIZLLL(str2, "refer");
            c19818112ZcLJ.LIZJ(Integer.valueOf(convertPopupInfo.getConvertType()), "type");
            c19818112ZcLJ.LJIIIZ();
        }
    }

    public final void LJJLIIIJL(String str, String str2) {
        AwemeRawAd awemeRawAdLIZIZ;
        ConvertPopupInfo convertPopupInfo;
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (convertPopupInfo = awemeRawAdLIZIZ.getConvertPopupInfo()) != null) {
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("ad_order_tips", awemeRawAdLIZIZ, str, null);
            c19818112ZcLJ.LIZLLL(str2, "refer");
            c19818112ZcLJ.LIZJ(Integer.valueOf(convertPopupInfo.getConvertType()), "type");
            c19818112ZcLJ.LJIIIZ();
        }
    }
}
