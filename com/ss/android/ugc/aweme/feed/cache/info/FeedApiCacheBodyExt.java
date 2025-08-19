package com.ss.android.ugc.aweme.feed.cache.info;

import X.C03B8;
import X.C1293250jeK;
import X.C1293260jeL;
import X.C787702vg;
import X.C931360aEd;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheEvaluatorUseServer;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedReportLocalCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedApiCacheBodyExt implements FeedApiBodyExt {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(288));

    public static FeedApiCacheBodyExt LJJIIJ() {
        return new FeedApiCacheBodyExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        if (((Boolean) FeedCacheEvaluatorUseServer.LIZ.getValue()).booleanValue() && CollectionsKt___CollectionsKt.contains((ArrayList) FeedReportLocalCache.LIZIZ.getValue(), recommendApiParam.LJI)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<ICacheInfoExt> set = (Set) this.a.getValue();
            if (set != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                for (ICacheInfoExt iCacheInfoExt : set) {
                    List<C03B8> listLIZ = iCacheInfoExt.LIZ();
                    if (!listLIZ.isEmpty()) {
                        ArrayList arrayList2 = (ArrayList) linkedHashMap.get(iCacheInfoExt.source());
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.addAll(listLIZ);
                        linkedHashMap.put(iCacheInfoExt.source(), arrayList2);
                    }
                    arrayList.add(Unit.INSTANCE);
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            json.addProperty("client_cache_infos", C931360aEd.LJI(linkedHashMap));
        }
    }
}
