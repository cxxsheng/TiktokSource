package com.ss.android.ugc.aweme.feed.recommend.sharefeed;

import X.AbstractC1088120eJT;
import X.C1090400eN9;
import X.C2253531D2e;
import X.C2253641D2p;
import X.InterfaceC1081140e8D;
import android.content.Context;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FamiliarRecommendPresenter extends AbstractC1088120eJT {
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 333));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 336));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 334));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 337));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 335));
    public final ChannelKey i = ChannelKey.familiar_recommend;

    @Override // X.AbstractC1066610dkm
    public final InterfaceC1081140e8D Y() {
        return this.i;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final boolean X() {
        Context context = getQContext().context();
        String str = (String) this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-enterFrom>(...)");
        Aweme aweme = (Aweme) this.d.getValue();
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1090400eN9.LIZIZ(context, aweme, str, (String) value, (Map) this.h.getValue(), ((Boolean) this.e.getValue()).booleanValue());
        return true;
    }

    @Override // X.AbstractC1088120eJT, X.AbstractC1066610dkm
    public final void b0() {
        Aweme aweme = (Aweme) this.d.getValue();
        String str = (String) this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-enterFrom>(...)");
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C2253531D2e c2253531D2eLIZJ = C1090400eN9.LIZJ(aweme, "show", str, (String) value, (Map) this.h.getValue());
        if (((Boolean) this.e.getValue()).booleanValue()) {
            C2253641D2p.LIZIZ.LJJIJIIJIL(c2253531D2eLIZJ);
        } else if (AccountProxyService.userService().isLogin()) {
            C2253641D2p.LIZIZ.LJIIJ(c2253531D2eLIZJ);
        } else {
            C2253641D2p.LIZIZ.LJJJJIZL(c2253531D2eLIZJ);
        }
    }
}
