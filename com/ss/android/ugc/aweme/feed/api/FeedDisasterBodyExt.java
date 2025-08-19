package com.ss.android.ugc.aweme.feed.api;

import X.C1293250jeK;
import X.C1293260jeL;
import X.C787702vg;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.cache.FeedCacheCenterService;
import com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt;
import com.ss.android.ugc.aweme.service.FeedCacheCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedDisasterBodyExt implements FeedApiBodyExt {
    public static FeedDisasterBodyExt LJJIIJ() {
        return new FeedDisasterBodyExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        List listLJ;
        boolean z;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        FeedCacheCenter feedCacheCenterLIZIZ = FeedCacheCenterService.LIZIZ();
        if (feedCacheCenterLIZIZ != null && (listLJ = feedCacheCenterLIZIZ.LJ("disaster:availableIds")) != null) {
            if (listLJ.size() >= 12) {
                z = true;
            } else {
                z = false;
            }
            json.addProperty("has_client_demotion", Boolean.valueOf(z));
        }
    }
}
