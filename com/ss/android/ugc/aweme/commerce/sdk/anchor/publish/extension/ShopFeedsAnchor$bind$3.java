package com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes18.dex */
public final class ShopFeedsAnchor$bind$3 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ ShopFeedsAnchor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopFeedsAnchor$bind$3(ShopFeedsAnchor shopFeedsAnchor, Aweme aweme) {
        super(0);
        this.this$0 = shopFeedsAnchor;
        this.$aweme = aweme;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        this.this$0.LJJJJI(this.$aweme);
        return Unit.INSTANCE;
    }
}
