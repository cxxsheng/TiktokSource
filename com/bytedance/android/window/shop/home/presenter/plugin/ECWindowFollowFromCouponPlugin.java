package com.bytedance.android.window.shop.home.presenter.plugin;

import X.C612140Nsv;
import com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowFollowFromCouponPlugin extends ECWindowJsbPlugin {
    public final Function0<String> b;
    public final Function0<Unit> c;

    @Override // com.bytedance.android.window.shop.home.tab.tabplugin.ECWindowJsbPlugin
    public final List<C612140Nsv> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(new C612140Nsv("ecom.coupon.follow_state_changed", new ECWindowFollowFromCouponPlugin$createJsbActions$1(this)));
    }

    public ECWindowFollowFromCouponPlugin(Function0<String> getSecAuthorId, Function0<Unit> receiver) {
        Intrinsics.checkNotNullParameter(getSecAuthorId, "getSecAuthorId");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.b = getSecAuthorId;
        this.c = receiver;
    }
}
