package com.ss.android.ugc.aweme.poi.anchor.v2.poi;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2$update$1", f = "PoiViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class PoiViewModelV2$update$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ JSONObject $requestId;
    public int label;
    public final /* synthetic */ PoiViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiViewModelV2$update$1(PoiViewModelV2 poiViewModelV2, Aweme aweme, JSONObject jSONObject, Continuation<? super PoiViewModelV2$update$1> continuation) {
        super(2, continuation);
        this.this$0 = poiViewModelV2;
        this.$aweme = aweme;
        this.$requestId = jSONObject;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiViewModelV2$update$1(this.this$0, this.$aweme, this.$requestId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PoiExtJsonStruct poiExtJsonStruct;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        PoiStruct poiStruct;
        PoiExtJsonStruct poiExtJsonStruct2;
        PoiAnchorInfoExtra poiAnchorInfoExtra2;
        PoiStruct poiStruct2;
        PoiExtJsonStruct poiExtJsonStruct3;
        PoiAnchorInfoExtra poiAnchorInfoExtra3;
        String preloadUrl;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.jl1(this.$requestId, this.$aweme);
            PoiViewModelV2 poiViewModelV2 = this.this$0;
            PoiStruct poiStruct3 = poiViewModelV2.f11671m;
            if (poiStruct3 != null && (poiExtJsonStruct = poiStruct3.poiJsonStruct) != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null && (poiStruct = poiViewModelV2.f11671m) != null && (poiExtJsonStruct2 = poiStruct.poiJsonStruct) != null && (poiAnchorInfoExtra2 = poiExtJsonStruct2.getPoiAnchorInfoExtra()) != null && (poiStruct2 = poiViewModelV2.f11671m) != null && (poiExtJsonStruct3 = poiStruct2.poiJsonStruct) != null && (poiAnchorInfoExtra3 = poiExtJsonStruct3.getPoiAnchorInfoExtra()) != null && poiAnchorInfoExtra3.getBizType() == 2 && poiAnchorInfoExtra2.getAutoOpenMicroApp() == 1 && poiAnchorInfoExtra.getNeedPreloadMiniApp() == 1 && (preloadUrl = poiAnchorInfoExtra.getPreloadUrl()) != null && preloadUrl.length() != 0) {
                MiniAppServiceProxy.inst().getService().preloadMiniApp(preloadUrl);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
