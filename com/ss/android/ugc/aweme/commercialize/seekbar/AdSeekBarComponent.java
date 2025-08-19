package com.ss.android.ugc.aweme.commercialize.seekbar;

import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class AdSeekBarComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AdSeekBarComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final boolean disableExpandSeekbarArea() {
        Aweme currentAweme;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme currentAweme2 = getCurrentAweme();
        if (currentAweme2 != null && AwemeAdRankUtilsKt.LIZ(currentAweme2) && CommonAdDataBaseUtils.LJI(getCurrentAweme()) && (currentAweme = getCurrentAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme)) != null && awemeRawAdLIZIZ.getOptNativeButtonClickWithBroadcastControl()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSeekBarComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
