package com.bytedance.android.shopping.new_cart.router;

import X.C360220DxZ;
import X.C360320Dxj;
import X.C360400Dxr;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.android.shopping.new_cart.monitor.ECCartMonitorReporter;
import com.bytedance.android.shopping.new_cart.repo.CartRepository;
import com.bytedance.android.shopping.new_cart.utils.CartCommonLog;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.shopping.new_cart.router.NewCartStarter$getCartCacheResponse$2", f = "NewCartStarter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class NewCartStarter$getCartCacheResponse$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $newSourceType;
    public int label;
    public final /* synthetic */ NewCartStarter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCartStarter$getCartCacheResponse$2(NewCartStarter newCartStarter, String str, Continuation<? super NewCartStarter$getCartCacheResponse$2> continuation) {
        super(2, continuation);
        this.this$0 = newCartStarter;
        this.$newSourceType = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewCartStarter$getCartCacheResponse$2(this.this$0, this.$newSourceType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = CartCommonLog.LIZ;
            CartCommonLog.LIZ("NewCartStarter", new ALambdaS838S0100000_7(this.this$0, 721));
            if (((Boolean) this.this$0.LJIJ.getValue()).booleanValue()) {
                int i = ECCartMonitorReporter.LIZJ;
                ECCartMonitorReporter eCCartMonitorReporterLIZ = C360320Dxj.LIZ();
                String str = this.this$0.LJIIJJI;
                eCCartMonitorReporterLIZ.getClass();
                ECCartMonitorReporter.LIZ(str, "request_end");
                ECCartMonitorReporter eCCartMonitorReporterLIZ2 = C360320Dxj.LIZ();
                String str2 = this.this$0.LJIIJJI;
                eCCartMonitorReporterLIZ2.getClass();
                ECCartMonitorReporter.LIZ(str2, "render_start");
            }
            DownLinkDataResponse response = CartRepository.parseResponse(this.$newSourceType);
            if (response != null) {
                NewCartStarter newCartStarter = this.this$0;
                String str3 = this.$newSourceType;
                newCartStarter.LIZLLL(response);
                C360220DxZ.LIZ(newCartStarter.LIZ, "GetCartCacheResponseEnd");
                C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                if (str3 == null) {
                    str3 = "";
                }
                C360400Dxr.LIZ("success", str3, CartRepository.INSTANCE.getCacheSourceType());
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
