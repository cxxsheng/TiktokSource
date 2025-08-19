package com.ss.android.ugc.aweme.ad.feed.shop;

import X.C146D;
import X.C1569940qqb;
import X.InterfaceC1570080qqp;
import X.InterfaceC1570100qqr;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdLandPagePreloadMemoryLimit;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdLandPagePreloadNetworkLimitType;
import java.util.List;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdGoodsDetailPreloadSessionConfig extends C1569940qqb {
    public final C146D LJIIIIZZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0qqg] */
    public AdGoodsDetailPreloadSessionConfig(C146D provider, List<? extends InterfaceC1570100qqr> customizedChecker) {
        super(new ALambdaS915S0100000_31(provider, 120), customizedChecker, new InterfaceC1570080qqp() { // from class: X.0qqg
            @Override // X.InterfaceC1570080qqp
            public final Context getContext() {
                return AppContextManager.INSTANCE.getApplicationContext();
            }

            @Override // X.InterfaceC1570080qqp
            public final C1570090qqq getConfig() {
                return new C1570090qqq(((Number) FeedAdLandPagePreloadMemoryLimit.LIZ.getValue()).intValue(), ((Number) FeedAdLandPagePreloadNetworkLimitType.LIZ.getValue()).intValue());
            }
        }, new ALambdaS855S0100000_24(provider, 180));
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(customizedChecker, "customizedChecker");
        this.LJIIIIZZ = provider;
    }
}
