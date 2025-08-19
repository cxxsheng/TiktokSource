package com.ss.android.ugc.aweme.ad.feed.bonus;

import X.C145T;
import X.C146D;
import X.C14DB;
import X.C14DC;
import X.C1567830qnC;
import X.C1673830tYA;
import X.InterfaceC944310aZW;
import Y.AObjectS92S0200000_40;
import android.view.View;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.feed.bonus.AdBonusLayout;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class AdBonusTagComponent extends BaseAdFeedComponent {
    public C1567830qnC A;
    public final C14DB B;
    public final AObjectS92S0200000_40 C;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.BONUS_TAG;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Integer> c1673830tYA;
        super.LJJJJL();
        C1567830qnC c1567830qnC = this.A;
        if (c1567830qnC != null && (c1673830tYA = c1567830qnC.a) != null) {
            c1673830tYA.removeObserver(this.C);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        C14DB c14db = this.B;
        View view = c14db.LIZJ;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, c14db.LJIIIIZZ);
            TimonTransmit.android_view_View_removeCallbacks(view, c14db.LJIIIZ);
            view.setVisibility(8);
            AdBonusLayout adBonusLayout = c14db.LJII;
            if (adBonusLayout != null) {
                adBonusLayout.f = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        int iCoerceAtLeast;
        super.LJJJJJL();
        final C14DB c14db = this.B;
        AdQpons adQpons = c14db.LJI;
        int iCoerceAtLeast2 = 0;
        if (adQpons != null) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(adQpons.LJFF(), 0);
        } else {
            iCoerceAtLeast = 0;
        }
        if (iCoerceAtLeast <= 0) {
            View view = c14db.LIZJ;
            if (view != null) {
                view.setAlpha(1.0f);
                C145T.LIZIZ(view);
            }
            c14db.LIZ("othershow");
            AdBonusLayout adBonusLayout = c14db.LJII;
            if (adBonusLayout != null) {
                TimonTransmit.android_view_View_postDelayed(adBonusLayout, new Runnable() { // from class: X.14DE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AdBonusLayout adBonusLayout2 = c14db.LJII;
                        if (adBonusLayout2 != null) {
                            adBonusLayout2.LIZ();
                        }
                    }
                }, 500L);
                return;
            }
            return;
        }
        View view2 = c14db.LIZJ;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
        C14DC c14dc = c14db.LJIIIIZZ;
        AdQpons adQpons2 = c14db.LJI;
        if (adQpons2 != null) {
            iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(adQpons2.LJFF(), 0);
        }
        TimonTransmit.android_view_View_postDelayed(view2, c14dc, iCoerceAtLeast2 * 1000);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.bonus.AdBonusTagComponent.LJJIJLIJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBonusTagComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = new C14DB(false, new ALambdaS924S0100000_40(this, 21));
        this.C = new AObjectS92S0200000_40(this, provider, 2);
    }
}
