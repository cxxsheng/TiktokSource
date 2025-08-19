package com.ss.android.ugc.aweme.feed.model.migration;

import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class DrawRewardLivePendantHandler implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("2961");
        if (componentData != null) {
            awemeRawAd.setDrawRewardLivePendantUrl(componentData.getUri());
        }
    }
}
