package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability;

import X.AbstractC982700bZR;
import X.C982690bZQ;
import X.InterfaceC982860bZh;
import X.InterfaceC983750bb8;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.container.impl.viewmodel.NearbyC2HomepageRequestViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponFeedCacheAbility extends AbstractC982700bZR implements InterfaceC983750bb8 {
    public final NearbyC2HomepageRequestViewModel j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7934m;

    @Override // X.InterfaceC983750bb8
    public final void LJJIIZI(NearbyC2FeedData<NearbyC2CardData> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC983750bb8
    public final boolean Nf() {
        return this.f7934m;
    }

    public final InterfaceC982860bZh LJJLIIIJILLIZJL() {
        return this.a.LJIILIIL.s0();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x034e  */
    @Override // X.InterfaceC983750bb8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILLIIL() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.multitab.ability.GrouponFeedCacheAbility.LJIILLIIL():boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponFeedCacheAbility(C982690bZQ feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = feedContext.LJIIJJI;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 75));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 74));
    }
}
