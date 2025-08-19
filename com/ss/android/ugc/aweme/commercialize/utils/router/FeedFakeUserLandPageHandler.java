package com.ss.android.ugc.aweme.commercialize.utils.router;

import X.C1672030tVG;
import android.content.Intent;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdConsultExperiment;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.setting.FeedFakeUserLandPagePassClickFrom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class FeedFakeUserLandPageHandler extends AbsAdRouterHandler {
    public final Lazy LJJLIIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 354));

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJIILLIIL;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        String type;
        AwemeRawAd awemeRawAdLIZIZ;
        Lazy lazy = SearchAdConsultExperiment.LIZ;
        Aweme awemeLIZLLL = LIZLLL();
        int iLJ = LJ();
        if (((Number) SearchAdConsultExperiment.LIZ.getValue()).intValue() != 0) {
            if (awemeLIZLLL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null) {
                type = awemeRawAdLIZIZ.getType();
            } else {
                type = null;
            }
            if (Intrinsics.areEqual(type, "counsel") && (iLJ == 28 || iLJ == 27 || iLJ == 30)) {
                C1672030tVG.LIZIZ(LJFF(), String.valueOf(LJ()), true);
                return true;
            }
        }
        if (FeedFakeUserLandPagePassClickFrom.INSTANCE.isEnabled()) {
            C1672030tVG.LIZIZ(LJFF(), String.valueOf(LJ()), true);
            return true;
        }
        C1672030tVG.LIZIZ(LJFF(), null, true);
        return true;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        String pageFrom;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme awemeLIZLLL = LIZLLL();
        String webUrl = null;
        if (awemeLIZLLL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null) {
            pageFrom = awemeRawAdLIZIZ.getPageFrom();
        } else {
            pageFrom = null;
        }
        if (!Intrinsics.areEqual(pageFrom, "homepage_hot") && !Intrinsics.areEqual(pageFrom, "challenge") && !Intrinsics.areEqual(pageFrom, "challenge_fresh")) {
            return false;
        }
        if (this.LIZIZ.LIZJ.LIZ.length() != 0 && ToolUtils.isInstalledApp(LJFF(), (Intent) this.LJJLIIIJJI.getValue())) {
            return false;
        }
        String str = this.LIZIZ.LIZIZ.LIZ;
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ2 != null) {
            webUrl = awemeRawAdLIZIZ2.getWebUrl();
        }
        if (!Intrinsics.areEqual(str, webUrl) || !AdRouterHandlerDepend.INSTANCE.LIZ(LIZLLL())) {
            return false;
        }
        return true;
    }
}
