package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin;

import X.C09I5;
import X.C09I9;
import X.C09IA;
import X.C18RJ;
import X.C973600bKl;
import X.C973960bLL;
import X.C973970bLM;
import X.C979490bUG;
import X.C990220blZ;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyTabPinTopConfig;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.PinTopCouponUIHandler$onSuccess$1$1", f = "PinTopCouponUIHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class PinTopCouponUIHandler$onSuccess$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NearbyTabPinTopConfig.PinTopCouponInfo $it;
    public int label;
    public final /* synthetic */ PinTopCouponUIHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinTopCouponUIHandler$onSuccess$1$1(PinTopCouponUIHandler pinTopCouponUIHandler, NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo, Continuation<? super PinTopCouponUIHandler$onSuccess$1$1> continuation) {
        super(2, continuation);
        this.this$0 = pinTopCouponUIHandler;
        this.$it = pinTopCouponInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PinTopCouponUIHandler$onSuccess$1$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final String transCouponData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PinTopCouponUIHandler pinTopCouponUIHandler = this.this$0;
            NearbyTabPinTopConfig.PinTopCouponInfo pinTopCouponInfo = this.$it;
            NearbyPageType nearbyPageType = pinTopCouponUIHandler.d;
            NearbyTabPinTopConfig.CouponInfo couponInfo = pinTopCouponInfo.getCouponInfo();
            if (couponInfo != null && (transCouponData = couponInfo.getTransCouponData()) != null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("trans_coupon_data", transCouponData);
                C973970bLM c973970bLM = C973960bLL.LIZ;
                jsonObject.addProperty("location_permission", Boolean.valueOf(C990220blZ.LIZ()));
                String string = jsonObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C09I5 c09i5LIZ = C18RJ.LIZ(string);
                if (c09i5LIZ instanceof C09I9) {
                    final String str = null;
                    C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.JSB_TRIGGER_FEED_RESOURCE, null, null, null, null, false, null, 0, 508), nearbyPageType);
                    final boolean z = true;
                    Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z)));
                            String str2 = str;
                            String str3 = str;
                            if (str2 != null) {
                                eventMapBuilderNewBuilder.appendParam("err_msg", str2);
                            }
                            if (str3 != null) {
                                eventMapBuilderNewBuilder.appendParam("trans_coupon_data", str3);
                            }
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("life_mall_send_coupon_monitor", mapBuilder);
                        }
                    });
                } else if (c09i5LIZ instanceof C09IA) {
                    final String message = ((C09IA) c09i5LIZ).LIZIZ.getMessage();
                    final boolean z2 = false;
                    Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z2)));
                            String str2 = message;
                            String str3 = transCouponData;
                            if (str2 != null) {
                                eventMapBuilderNewBuilder.appendParam("err_msg", str2);
                            }
                            if (str3 != null) {
                                eventMapBuilderNewBuilder.appendParam("trans_coupon_data", str3);
                            }
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            C1002310c54.LIZJ("life_mall_send_coupon_monitor", mapBuilder);
                        }
                    });
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
