package com.ss.android.ugc.aweme.commercialize.feed.component;

import X.C146D;
import X.C1673830tYA;
import X.C2133008Hd;
import X.C780130UcC;
import X.InterfaceC944310aZW;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.ab.AdVideoSpeedOpt;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdVideoSpeedComponent extends BaseAdFeedComponent {
    public final Lazy A;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_VIDEO_SPEED;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        LJJLIIIJJIZ(1.0f);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        LJJLIIIJJIZ(((C780130UcC) AdVideoSpeedOpt.LIZIZ.getValue()).LIZLLL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdVideoSpeedComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 312));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        super.LJJJJI(str);
        Lazy lazy = AdVideoSpeedOpt.LIZIZ;
        if (((C780130UcC) lazy.getValue()).LIZIZ() && ((C780130UcC) lazy.getValue()).LIZ() > 0) {
            this.a.LJIIIIZZ(0, null).postDelayed(new Runnable() { // from class: X.0UcD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLIIIJJIZ(((C780130UcC) AdVideoSpeedOpt.LIZIZ.getValue()).LIZLLL());
                }
            }, ((C780130UcC) lazy.getValue()).LIZ());
        }
    }

    public final void LJJLIIIJJIZ(float f) {
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<C2133008Hd> c1673830tYA;
        String aid;
        if (((C780130UcC) AdVideoSpeedOpt.LIZIZ.getValue()).LIZIZ() && (adFeedPlayerVM = (AdFeedPlayerVM) this.A.getValue()) != null && (c1673830tYA = adFeedPlayerVM.x) != null) {
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1673830tYA.setValue(new C2133008Hd(aid, f));
        }
    }
}
