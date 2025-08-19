package com.ss.android.ugc.aweme.search.op.tasks;

import X.C893360YuR;
import X.C897140Z1h;
import X.C898510Z6o;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import com.ss.android.ugc.aweme.discover.model.SearchMusicList;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchBulletResourceLoaderTask<TResult> extends C897140Z1h<TResult> {
    public static final /* synthetic */ int e = 0;
    public final SearchResultParam c;
    public final String d;

    static {
        new Companion();
    }

    @Override // X.C897140Z1h, bolts.Continuation
    public final /* bridge */ /* synthetic */ Object then(Task task) {
        then(task);
        return task;
    }

    public /* synthetic */ SearchBulletResourceLoaderTask(SearchResultParam searchResultParam) {
        this("", searchResultParam);
    }

    @Override // X.C897140Z1h
    /* renamed from: LIZIZ */
    public final Task<TResult> then(Task<TResult> task) {
        Class<?> cls;
        TResult result;
        TResult result2;
        TResult result3;
        TResult result4;
        StringBuilder sb = new StringBuilder("resourceLoaderTask.then, task.result: ");
        TResult result5 = null;
        if (task != null && (result4 = task.getResult()) != null) {
            cls = result4.getClass();
        } else {
            cls = null;
        }
        sb.append(cls);
        CachalotALog.LJ("ResourceLoaderTask", sb.toString());
        if (task != null) {
            result = task.getResult();
        } else {
            result = null;
        }
        if ((result instanceof SearchMixFeedList) && result != null) {
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            SearchDynamicTools.LIZLLL(result, this.c, this.d, AFLambdaS434S0000000_21.get$arr$(15));
        }
        if (task != null) {
            result2 = task.getResult();
        } else {
            result2 = null;
        }
        if ((result2 instanceof SearchMusicList) && result2 != null) {
            SearchDynamicTools searchDynamicTools2 = SearchDynamicTools.LIZ;
            SearchDynamicTools.LIZLLL(result2, this.c, this.d, AFLambdaS434S0000000_21.get$arr$(16));
        }
        if (task != null) {
            result3 = task.getResult();
        } else {
            result3 = null;
        }
        if ((result3 instanceof C898510Z6o) && result3 != null) {
            SearchDynamicTools searchDynamicTools3 = SearchDynamicTools.LIZ;
            SearchDynamicTools.LIZLLL(result3, this.c, this.d, AFLambdaS434S0000000_21.get$arr$(17));
        }
        if (task != null) {
            result5 = task.getResult();
        }
        if ((result5 instanceof SearchCommodityAggregateResponse) && result5 != null) {
            SearchDynamicTools searchDynamicTools4 = SearchDynamicTools.LIZ;
            SearchDynamicTools.LIZLLL(result5, this.c, this.d, AFLambdaS434S0000000_21.get$arr$(18));
        }
        if (!this.a) {
            return task;
        }
        throw new CancellationException();
    }

    public static final class Companion {
        public static void LIZIZ(ECSearchCommodityResponse eCSearchCommodityResponse, SearchResultParam searchResultParam) {
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            SearchDynamicTools.LIZLLL(eCSearchCommodityResponse, searchResultParam, "", AFLambdaS434S0000000_21.get$arr$(14));
        }

        public static void LIZJ(C898510Z6o dataList, Function1 resolvedAction) {
            List<RenderInfoItem> mutableList;
            JsonElement jsonElement;
            JsonObject jsonObjectLIZ;
            JsonElement jsonElement2;
            String asString;
            Intrinsics.checkNotNullParameter(dataList, "dataList");
            Intrinsics.checkNotNullParameter(resolvedAction, "resolvedAction");
            CopyOnWriteArrayList<RenderInfoItem> renderInfo = dataList.getRenderInfo();
            if (renderInfo != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) renderInfo)) != null) {
                for (RenderInfoItem renderInfoItem : mutableList) {
                    String asString2 = null;
                    boolean z = false;
                    if (C893360YuR.LIZ() && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement2 = jsonObjectLIZ.get("template")) != null && (asString = jsonElement2.getAsString()) != null && asString.length() != 0) {
                        z = true;
                    }
                    if (Intrinsics.areEqual(renderInfoItem.LIZJ(), ProfileManager.VERSION) && !z) {
                        JsonObject jsonObjectLIZ2 = renderInfoItem.LIZ();
                        if (jsonObjectLIZ2 != null && (jsonElement = jsonObjectLIZ2.get("schema")) != null) {
                            asString2 = jsonElement.getAsString();
                        }
                        DynamicPatch dynamicPatch = new DynamicPatch();
                        dynamicPatch.setSchema(asString2);
                        dynamicPatch.setRawData("{}");
                        resolvedAction.invoke(dynamicPatch);
                    }
                }
            }
        }

        public static void LIZ(FeedModel feedModel, SearchResultParam searchResultParam, String scene) {
            Intrinsics.checkNotNullParameter(feedModel, "feedModel");
            Intrinsics.checkNotNullParameter(scene, "scene");
            SearchDynamicTools searchDynamicTools = SearchDynamicTools.LIZ;
            SearchDynamicTools.LIZLLL(feedModel, searchResultParam, scene, AFLambdaS434S0000000_21.get$arr$(13));
        }
    }

    public SearchBulletResourceLoaderTask(String scene, SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.c = searchResultParam;
        this.d = scene;
    }
}
