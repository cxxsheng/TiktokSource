package com.bytedance.android.shopping.abscontainer.commonbiz.customevent;

import X.C355400Dpn;
import X.C355810DqS;
import X.C355860DqX;
import X.InterfaceC355460Dpt;
import X.InterfaceC355690DqG;
import X.InterfaceC355780DqP;
import X.InterfaceC355980Dqj;
import X.InterfaceC356160Dr1;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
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

@DebugMetadata(c = "com.bytedance.android.shopping.abscontainer.commonbiz.customevent.SelfSubmitEvent$onExecute$1$response$1", f = "SelfSubmitEvent.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class SelfSubmitEvent$onExecute$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C355860DqX>, Object> {
    public final /* synthetic */ InterfaceC355780DqP $eventData;
    public int label;
    public final /* synthetic */ C355400Dpn<InterfaceC355460Dpt, C355810DqS> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelfSubmitEvent$onExecute$1$response$1(C355400Dpn<InterfaceC355460Dpt, C355810DqS> c355400Dpn, InterfaceC355780DqP interfaceC355780DqP, Continuation<? super SelfSubmitEvent$onExecute$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = c355400Dpn;
        this.$eventData = interfaceC355780DqP;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelfSubmitEvent$onExecute$1$response$1(this.this$0, this.$eventData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C355860DqX> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0Dqy] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0DrG] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Boolean bool;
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
            final String strLJ = this.this$0.LIZ.LIZLLL.LIZJ().LJ(this.$eventData.LIZLLL());
            final String str = "";
            if (strLJ == null) {
                strLJ = "";
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC355980Dqj platformContainerDelegate = this.this$0.LIZ.LJFF;
            Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
            platformContainerDelegate.getPlatformContainer();
            String bcmChainWhenBuyNow = EcomBcmTracker.getBcmChainWhenBuyNow(PageFinder.via(platformContainerDelegate));
            if (bcmChainWhenBuyNow != null) {
                str = bcmChainWhenBuyNow;
            }
            Map<String, Object> mapLIZJ = this.$eventData.LIZJ();
            final String string = null;
            if (mapLIZJ != null) {
                obj2 = mapLIZJ.get("is_virtual_click");
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                string = bool.toString();
            }
            final ?? r8 = new Object(str, string) { // from class: X.0DrG

                @SerializedName("bcm_chain")
                public final String LIZ;

                @SerializedName("is_virtual_click")
                public final String LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(str, "bcmChain");
                    this.LIZ = str;
                    this.LIZIZ = string;
                }
            };
            ?? r7 = new Object(strLJ, jCurrentTimeMillis, r8) { // from class: X.0Dqy

                @SerializedName("yata_param")
                public final String LIZ;

                @SerializedName("uplink_time")
                public final long LIZIZ;

                @SerializedName(MiPushMessage.KEY_EXTRA)
                public final C356310DrG LIZJ;

                {
                    Intrinsics.checkNotNullParameter(strLJ, "yataParam");
                    Intrinsics.checkNotNullParameter(r8, "extra");
                    this.LIZ = strLJ;
                    this.LIZIZ = jCurrentTimeMillis;
                    this.LIZJ = r8;
                }
            };
            C355400Dpn<InterfaceC355460Dpt, C355810DqS> c355400Dpn = this.this$0;
            InterfaceC355690DqG interfaceC355690DqG = c355400Dpn.LIZIZ;
            Map<String, Object> apiParams = ((InterfaceC356160Dr1) c355400Dpn.LIZ.LIZJ).getApiParams();
            this.label = 1;
            obj = interfaceC355690DqG.createOrder(r7, apiParams, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
