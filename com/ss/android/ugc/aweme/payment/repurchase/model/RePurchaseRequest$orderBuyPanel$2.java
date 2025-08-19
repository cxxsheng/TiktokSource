package com.ss.android.ugc.aweme.payment.repurchase.model;

import X.AnonymousClass0994;
import X.C099A;
import X.C554701zC;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.repurchase.model.RePurchaseRequest$orderBuyPanel$2", f = "RePurchaseAPI.kt", i = {0}, l = {142, 144, 146}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class RePurchaseRequest$orderBuyPanel$2 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends EntertainmentOrderBuyResponse>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Integer $bizScene;
    public final /* synthetic */ String $cashierPayParams;
    public final /* synthetic */ String $extraParams;
    public final /* synthetic */ boolean $isSelectedDeduct;
    public final /* synthetic */ String $prePayCashierData;
    public final /* synthetic */ AnonymousClass0994 $priceInfo;
    public final /* synthetic */ List<C099A> $productList;
    public final /* synthetic */ List<String> $selectedCoupon;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RePurchaseRequest$orderBuyPanel$2(List<C099A> list, AnonymousClass0994 anonymousClass0994, List<String> list2, boolean z, String str, String str2, String str3, Integer num, Continuation<? super RePurchaseRequest$orderBuyPanel$2> continuation) {
        super(2, continuation);
        this.$productList = list;
        this.$priceInfo = anonymousClass0994;
        this.$selectedCoupon = list2;
        this.$isSelectedDeduct = z;
        this.$cashierPayParams = str;
        this.$extraParams = str2;
        this.$prePayCashierData = str3;
        this.$bizScene = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RePurchaseRequest$orderBuyPanel$2 rePurchaseRequest$orderBuyPanel$2 = new RePurchaseRequest$orderBuyPanel$2(this.$productList, this.$priceInfo, this.$selectedCoupon, this.$isSelectedDeduct, this.$cashierPayParams, this.$extraParams, this.$prePayCashierData, this.$bizScene, continuation);
        rePurchaseRequest$orderBuyPanel$2.L$0 = obj;
        return rePurchaseRequest$orderBuyPanel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends EntertainmentOrderBuyResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<EntertainmentOrderBuyResponse>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<EntertainmentOrderBuyResponse>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector;
        JsonObject jsonObjectLIZ;
        Object objOrderBuyPanel = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objOrderBuyPanel);
                return Unit.INSTANCE;
            }
            flowCollector = (FlowCollector) this.L$0;
            ResultKt.throwOnFailure(objOrderBuyPanel);
        } else {
            ResultKt.throwOnFailure(objOrderBuyPanel);
            flowCollector = (FlowCollector) this.L$0;
            AhaUtil.Companion.getClass();
            Json json = Json.INSTANCE;
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(json.getGson(), this.$productList);
            Object obj2 = this.$priceInfo;
            if (obj2 != null) {
                Gson gson = json.getGson();
                Intrinsics.checkNotNullParameter(gson, "<this>");
                if (obj2 instanceof String) {
                    jsonObjectLIZ = C554701zC.LIZ(gson, (String) obj2);
                } else if (obj2 instanceof byte[]) {
                    byte[] content = (byte[]) obj2;
                    Intrinsics.checkNotNullParameter(content, "content");
                    jsonObjectLIZ = new JsonParser().parse(new InputStreamReader(new ByteArrayInputStream(content))).getAsJsonObject();
                    Intrinsics.checkNotNullExpressionValue(jsonObjectLIZ, "getAsJsonObject(...)");
                } else {
                    String json2 = GsonProtectorUtils.toJson(gson, obj2);
                    Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                    jsonObjectLIZ = C554701zC.LIZ(gson, json2);
                }
            } else {
                jsonObjectLIZ = null;
            }
            JsonElement jsonTree2 = GsonProtectorUtils.toJsonTree(json.getGson(), this.$selectedCoupon);
            JsonObject jsonObject = new JsonObject();
            boolean z = this.$isSelectedDeduct;
            String str = this.$cashierPayParams;
            String str2 = this.$extraParams;
            String str3 = this.$prePayCashierData;
            Integer num = this.$bizScene;
            jsonObject.add("product_list", jsonTree);
            jsonObject.add("price_info", jsonObjectLIZ);
            JsonObjectExtensionKt.LIZ(jsonObject, "is_selected_deduct", Boxing.boxBoolean(z));
            jsonObject.add("selected_coupon", jsonTree2);
            JsonObjectExtensionKt.LIZJ("cashier_pay_params", jsonObject, str);
            JsonObjectExtensionKt.LIZJ("extra_params", jsonObject, str2);
            JsonObjectExtensionKt.LIZJ("pre_pay_cashier_data", jsonObject, str3);
            JsonObjectExtensionKt.LIZIZ(jsonObject, "biz_scene", num);
            RePurchaseAPI rePurchaseAPILIZJ = RePurchaseRequest.LIZJ();
            this.L$0 = flowCollector;
            this.label = 1;
            objOrderBuyPanel = rePurchaseAPILIZJ.orderBuyPanel(jsonObject, this);
            if (objOrderBuyPanel == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        BaseResponse baseResponse = (BaseResponse) objOrderBuyPanel;
        if (baseResponse.error_code == 0) {
            Result.m1866constructorimpl(baseResponse);
            Result resultM1865boximpl = Result.m1865boximpl(baseResponse);
            this.L$0 = null;
            this.label = 2;
            if (flowCollector.emit(resultM1865boximpl, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException(baseResponse.status_msg));
            Result.m1866constructorimpl(objCreateFailure);
            Result resultM1865boximpl2 = Result.m1865boximpl(objCreateFailure);
            this.L$0 = null;
            this.label = 3;
            if (flowCollector.emit(resultM1865boximpl2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
