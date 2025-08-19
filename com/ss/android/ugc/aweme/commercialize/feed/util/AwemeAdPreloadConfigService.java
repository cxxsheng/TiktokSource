package com.ss.android.ugc.aweme.commercialize.feed.util;

import X.C1561240qcZ;
import X.C1561420qcr;
import X.InterfaceC1561150qcQ;
import android.content.Context;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.gecko.GeckoXNetImpl;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AwemeAdPreloadConfigService implements InterfaceC1561150qcQ {
    public final C1561420qcr LIZ;

    @Override // X.InterfaceC1561150qcQ
    public final C1561420qcr getConfig() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1561150qcQ
    public final Function0<GeckoConfig.Builder> LIZIZ() {
        return new ALambdaS862S0100000_31(this, 340);
    }

    @Override // X.InterfaceC1561150qcQ
    public final Context getContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    @Override // X.InterfaceC1561150qcQ
    public final GeckoXNetImpl LIZ() {
        getContext();
        return new GeckoXNetImpl();
    }

    public AwemeAdPreloadConfigService(C1561420qcr config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        C1561240qcZ.LIZJ = "aweme_ad_feed";
        Lazy lazy = AdALogHelper.LIZ;
        C1561240qcZ.LIZIZ = AdALogHelper.LIZIZ.getValue();
    }
}
