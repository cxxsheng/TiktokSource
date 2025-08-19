package com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FeedMarketingScoreProvider implements IFeedInfoProvider {
    public static FeedMarketingScoreProvider LIZIZ() {
        return new FeedMarketingScoreProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final String name() {
        return "marketing_score";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final Object LIZ(Aweme aweme, String scene) {
        float fOptDouble;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        JSONObject extraInfoJson = aweme.getExtraInfoJson();
        if (extraInfoJson != null) {
            fOptDouble = (float) extraInfoJson.optDouble("static_commerce_survey_is_com", 0.0d);
        } else {
            fOptDouble = 0.0f;
        }
        return Float.valueOf(fOptDouble);
    }
}
