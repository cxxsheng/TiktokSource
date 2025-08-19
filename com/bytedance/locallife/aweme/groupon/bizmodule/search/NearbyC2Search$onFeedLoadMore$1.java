package com.bytedance.locallife.aweme.groupon.bizmodule.search;

import X.C382901Ua;
import X.C441301gu;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.api.LifeRealtimeUserActionsHelper;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar;
import com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.SearchRefreshTypeV1;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search$onFeedLoadMore$1", f = "NearbyC2Search.kt", i = {}, l = {747}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2Search$onFeedLoadMore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<Map<String, String>> $params;
    public int label;
    public final /* synthetic */ NearbyC2Search this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2Search$onFeedLoadMore$1(NearbyC2Search nearbyC2Search, Ref.ObjectRef<Map<String, String>> objectRef, Continuation<? super NearbyC2Search$onFeedLoadMore$1> continuation) {
        super(2, continuation);
        this.this$0 = nearbyC2Search;
        this.$params = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2Search$onFeedLoadMore$1(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map<Object, Object> mapLIZIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            NearbyPageType pageType = this.this$0.d.getPageType();
            String value = SearchRefreshTypeV1.GROUPON_FEED_LOAD_MORE.getValue();
            this.label = 1;
            obj = LifeRealtimeUserActionsHelper.LIZIZ(pageType, value, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        Ref.ObjectRef<Map<String, String>> objectRef = this.$params;
        PoiSearchBar poiSearchBar = null;
        if (str != null) {
            mapLIZIZ = C382901Ua.LIZIZ(str);
        } else {
            mapLIZIZ = null;
        }
        Map<String, String> mapLIZ = C382901Ua.LIZ(mapLIZIZ);
        T tEmptyMap = mapLIZ;
        if (mapLIZ == null) {
            tEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        objectRef.element = tEmptyMap;
        PoiSearchBar poiSearchBar2 = this.this$0.g;
        if (poiSearchBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
            poiSearchBar2 = null;
        }
        SearchRefreshTypeV1 searchRefreshTypeV1 = SearchRefreshTypeV1.GROUPON_FEED_LOAD_MORE;
        poiSearchBar2.LJIJJLI(searchRefreshTypeV1.getValue(), this.$params.element);
        String scene = searchRefreshTypeV1.getValue();
        PoiSearchBar poiSearchBar3 = this.this$0.g;
        if (poiSearchBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchBar");
        } else {
            poiSearchBar = poiSearchBar3;
        }
        int feedLoadmoreCount = poiSearchBar.getFeedLoadmoreCount();
        Intrinsics.checkNotNullParameter(scene, "scene");
        C441301gu.LIZ("search_message_native_send", scene, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("load_more_per_time", Integer.valueOf(feedLoadmoreCount))));
        return Unit.INSTANCE;
    }
}
