package com.ss.android.ugc.aweme.payment.autounlock.model;

import X.AnonymousClass0999;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockRequest$orderBuy$2", f = "IAPAutoUnlockAPI.kt", i = {}, l = {157, 157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class IAPAutoUnlockRequest$orderBuy$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends IAPAutoUnlockOrderBuyResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $extraParams;
    public final /* synthetic */ AnonymousClass0999 $orderBuyPanelInfo;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAPAutoUnlockRequest$orderBuy$2(AnonymousClass0999 anonymousClass0999, String str, Continuation<? super IAPAutoUnlockRequest$orderBuy$2> continuation) {
        super(2, continuation);
        this.$orderBuyPanelInfo = anonymousClass0999;
        this.$extraParams = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IAPAutoUnlockRequest$orderBuy$2 iAPAutoUnlockRequest$orderBuy$2 = new IAPAutoUnlockRequest$orderBuy$2(this.$orderBuyPanelInfo, this.$extraParams, continuation);
        iAPAutoUnlockRequest$orderBuy$2.L$0 = obj;
        return iAPAutoUnlockRequest$orderBuy$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends IAPAutoUnlockOrderBuyResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<IAPAutoUnlockOrderBuyResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<IAPAutoUnlockOrderBuyResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        JsonObject asJsonObject;
        JsonArray asJsonArray;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonArray asJsonArray2;
        String strLJFF;
        JsonElement jsonElement3;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            flowCollector = (FlowCollector) this.L$0;
            JsonArray jsonArray = this.$orderBuyPanelInfo.LIZ;
            if (jsonArray != null && (jsonElement3 = jsonArray.get(0)) != null) {
                asJsonObject = jsonElement3.getAsJsonObject();
            } else {
                asJsonObject = null;
            }
            JsonArray jsonArray2 = new JsonArray();
            if (asJsonObject != null && (jsonElement2 = asJsonObject.get("sku_ids")) != null && (asJsonArray2 = jsonElement2.getAsJsonArray()) != null) {
                Iterator<JsonElement> it = asJsonArray2.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    JsonObject jsonObject = new JsonObject();
                    if (asJsonObject != null) {
                        strLJFF = JsonObjectExtensionKt.LJFF(asJsonObject, "product_id");
                    } else {
                        strLJFF = "";
                    }
                    JsonObjectExtensionKt.LIZJ("product_id", jsonObject, strLJFF);
                    JsonObjectExtensionKt.LIZJ("sku_id", jsonObject, next.getAsString());
                    JsonObjectExtensionKt.LIZIZ(jsonObject, "purchase_quantity", Boxing.boxInt(1));
                    jsonArray2.add(jsonObject);
                }
            }
            JsonObject jsonObject2 = this.$orderBuyPanelInfo.LIZIZ;
            if (jsonObject2 != null && (jsonElement = jsonObject2.get("strategy_ids")) != null) {
                asJsonArray = jsonElement.getAsJsonArray();
            } else {
                asJsonArray = null;
            }
            JsonObject jsonObject3 = new JsonObject();
            AnonymousClass0999 anonymousClass0999 = this.$orderBuyPanelInfo;
            String str = this.$extraParams;
            jsonObject3.add("product_list", jsonArray2);
            jsonObject3.add("price_info", anonymousClass0999.LIZIZ);
            jsonObject3.add("strategy_ids", asJsonArray);
            JsonObjectExtensionKt.LIZJ("extra_params", jsonObject3, str);
            JsonObjectExtensionKt.LIZIZ(jsonObject3, "biz_scene", Boxing.boxInt(3));
            Object value = IAPAutoUnlockRequest.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            this.L$0 = flowCollector;
            this.label = 1;
            obj = ((IAPAutoUnlockAPI) value).orderBuy(jsonObject3, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Result.m1866constructorimpl(obj);
        Result resultM1865boximpl = Result.m1865boximpl(obj);
        this.L$0 = null;
        this.label = 2;
        if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
