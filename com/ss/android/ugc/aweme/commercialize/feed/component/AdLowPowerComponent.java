package com.ss.android.ugc.aweme.commercialize.feed.component;

import X.C146D;
import X.C21403618il;
import X.C490801ot;
import X.InterfaceC944310aZW;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdComponentPowerDowngradeOpt;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdLowPowerComponent extends BaseAdFeedComponent {
    public final Lazy A;
    public final Lazy B;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_LOW_POWER;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        C21403618il listener = (C21403618il) this.B.getValue();
        C490801ot c490801ot = FeedAdComponentPowerDowngradeOpt.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) FeedAdComponentPowerDowngradeOpt.LIZLLL).add(listener);
        listener.LIZ(FeedAdComponentPowerDowngradeOpt.LJ);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        Object listener = this.B.getValue();
        C490801ot c490801ot = FeedAdComponentPowerDowngradeOpt.LIZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) FeedAdComponentPowerDowngradeOpt.LIZLLL).remove(listener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdLowPowerComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(provider, 87));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 213));
    }
}
