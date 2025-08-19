package com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar;

import X.C01UZ;
import X.C1002150c4o;
import X.C987410bh2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.entrance.poi.search.searchbar.PoiSearchBar$tryRefreshByClientAiParams$1", f = "PoiSearchBar.kt", i = {}, l = {1387}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class PoiSearchBar$tryRefreshByClientAiParams$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, String> $originParams;
    public final /* synthetic */ NearbyPageType $pageType;
    public final /* synthetic */ Map<String, String> $penetrateParams;
    public final /* synthetic */ String $scene;
    public int label;
    public final /* synthetic */ PoiSearchBar this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiSearchBar$tryRefreshByClientAiParams$1(PoiSearchBar poiSearchBar, NearbyPageType nearbyPageType, String str, Map<String, String> map, Map<String, String> map2, Continuation<? super PoiSearchBar$tryRefreshByClientAiParams$1> continuation) {
        super(2, continuation);
        this.this$0 = poiSearchBar;
        this.$pageType = nearbyPageType;
        this.$scene = str;
        this.$originParams = map;
        this.$penetrateParams = map2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiSearchBar$tryRefreshByClientAiParams$1(this.this$0, this.$pageType, this.$scene, this.$originParams, this.$penetrateParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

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
            C1002150c4o nearbyC2SearchBarService = this.this$0.getNearbyC2SearchBarService();
            NearbyPageType nearbyPageType = this.$pageType;
            String str = this.$scene;
            this.label = 1;
            obj = nearbyC2SearchBarService.LJFF(str, nearbyPageType, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str2 = (String) obj;
        Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        if (str2 == null) {
            mapLIZIZ = null;
        } else {
            try {
                mapLIZIZ = C01UZ.LIZIZ(str2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.p.sea.sea1.PoiSearchBar$tryRefreshByClientAiParams$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("PoiSearchBar", "注入参数格式错误，应是json格式");
            }
        }
        Map<String, String> mapLIZ = C01UZ.LIZ(mapLIZIZ);
        if (mapLIZ == null) {
            mapLIZ = MapsKt__MapsKt.emptyMap();
        }
        mapEmptyMap = mapLIZ;
        Map<String, String> map = this.$originParams;
        if (map != null) {
            this.$penetrateParams.putAll(map);
        }
        this.$penetrateParams.putAll(mapEmptyMap);
        this.$penetrateParams.put("from_page", "groupon_tab_search_card_click");
        this.this$0.LJIJJ(new C987410bh2("click_search_bar", null, this.$penetrateParams, false, null, 0, 56), null);
        return Unit.INSTANCE;
    }
}
