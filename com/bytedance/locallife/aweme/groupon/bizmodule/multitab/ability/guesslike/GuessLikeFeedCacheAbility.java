package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.guesslike;

import X.AbstractC982660bZN;
import X.C973470bKY;
import X.C982670bZO;
import X.InterfaceC983750bb8;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import com.bytedance.locallife.aweme.groupon.experiment.LifeMallFeedsCacheDataOptExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeFeedCacheAbility extends AbstractC982660bZN implements InterfaceC983750bb8 {
    public final NearbyC2HomepageRequestViewModel h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;

    @Override // X.InterfaceC983750bb8
    public final void LJJIIZI(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC983750bb8
    public final boolean Nf() {
        return this.k;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ea  */
    @Override // X.InterfaceC983750bb8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.guesslike.GuessLikeFeedCacheAbility.LJIILLIIL():boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuessLikeFeedCacheAbility(C982670bZO feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.h = feedContext.LJIIIZ;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 77));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 76));
    }

    public final void LIZIZ(C973470bKY c973470bKY) {
        if (this.f.LJIIL.getValue() != null) {
            Lazy lazy = LifeMallFeedsCacheDataOptExp.LIZ;
            if (!((Boolean) LifeMallFeedsCacheDataOptExp.LIZ.getValue()).booleanValue()) {
                this.f.LJIIL.setValue(c973470bKY);
                return;
            }
            return;
        }
        this.f.LJIIL.setValue(c973470bKY);
    }
}
