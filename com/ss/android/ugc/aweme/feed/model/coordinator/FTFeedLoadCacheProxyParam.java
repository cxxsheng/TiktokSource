package com.ss.android.ugc.aweme.feed.model.coordinator;

import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class FTFeedLoadCacheProxyParam {
    public final Integer firstRefreshTrigger;
    public final boolean isColdLaunch;
    public final List<FamiliarFeed> list;
    public final FamiliarFeedStashType type;

    public final Integer LIZ() {
        return this.firstRefreshTrigger;
    }

    public final List<FamiliarFeed> LIZIZ() {
        return this.list;
    }

    public final FamiliarFeedStashType LIZJ() {
        return this.type;
    }

    public final boolean LIZLLL() {
        return this.isColdLaunch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FTFeedLoadCacheProxyParam(List<? extends FamiliarFeed> list, FamiliarFeedStashType type, boolean z, Integer num) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.list = list;
        this.type = type;
        this.isColdLaunch = z;
        this.firstRefreshTrigger = num;
    }
}
