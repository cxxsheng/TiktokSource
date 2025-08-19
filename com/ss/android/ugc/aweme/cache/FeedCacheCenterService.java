package com.ss.android.ugc.aweme.cache;

import X.C1020920cZ5;
import X.C1GE1;
import android.os.Bundle;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.cache.pipeline.PipelineContext;
import com.ss.android.ugc.aweme.service.FeedCacheCenter;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class FeedCacheCenterService implements FeedCacheCenter {
    public static volatile FeedCacheCenterService LIZ;

    public static FeedCacheCenterService LJII() {
        if (LIZ == null) {
            synchronized (FeedCacheCenterService.class) {
                if (LIZ == null) {
                    LIZ = new FeedCacheCenterService();
                }
            }
        }
        return LIZ;
    }

    public static FeedCacheCenter LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(FeedCacheCenter.class, false);
        if (serviceFromMap != null) {
            return (FeedCacheCenter) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.service.FeedCacheCenter
    public final C1020920cZ5 LIZLLL() {
        C1020920cZ5 c1020920cZ5 = (C1020920cZ5) C1GE1.LIZ("disaster:loadCache").LIZIZ(new PipelineContext(12, "disaster:loadCache"));
        if (c1020920cZ5 == null) {
            return new C1020920cZ5(new Bundle(), CollectionsKt__CollectionsKt.emptyList());
        }
        return c1020920cZ5;
    }

    @Override // com.ss.android.ugc.aweme.service.FeedCacheCenter
    public final void LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1GE1.LIZ(tag).LIZ(new PipelineContext(Unit.INSTANCE, tag));
    }

    @Override // com.ss.android.ugc.aweme.service.FeedCacheCenter
    public final List LJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        List list = (List) C1GE1.LIZ(tag).LIZIZ(new PipelineContext(-1, tag));
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.service.FeedCacheCenter
    public final void LJFF(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1GE1.LIZ("outside:storeCache").LIZ(new PipelineContext(data, "outside:storeCache"));
    }

    @Override // com.ss.android.ugc.aweme.service.FeedCacheCenter
    public final void clearCache(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1GE1.LIZ(tag).LIZ(new PipelineContext(Unit.INSTANCE, tag));
    }

    @Override // com.ss.android.ugc.aweme.service.FeedCacheCenter
    public final C1020920cZ5 LIZJ(List ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        C1020920cZ5 c1020920cZ5 = (C1020920cZ5) C1GE1.LIZ("outside:loadCache").LIZIZ(new PipelineContext(ids, "outside:loadCache"));
        if (c1020920cZ5 == null) {
            return new C1020920cZ5(new Bundle(), CollectionsKt__CollectionsKt.emptyList());
        }
        return c1020920cZ5;
    }

    @Override // com.ss.android.ugc.aweme.service.FeedCacheCenter
    public final void LJI(String tag, List<String> ids) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(ids, "ids");
        C1GE1.LIZ(tag).LIZ(new PipelineContext(ids, tag));
    }
}
