package com.ss.android.ugc.aweme.enterprise.shop;

import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.enterprise.shop.api.EnterpriseShopApi;
import com.ss.android.ugc.aweme.enterprise.shop.model.ShopBackgroundInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopViewModel$requestShopBackground$1$backgroundInfo$1", f = "EnterpriseShopViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EnterpriseShopViewModel$requestShopBackground$1$backgroundInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ShopBackgroundInfo>, Object> {
    public final /* synthetic */ String $secUid;
    public int label;
    public final /* synthetic */ EnterpriseShopViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseShopViewModel$requestShopBackground$1$backgroundInfo$1(EnterpriseShopViewModel enterpriseShopViewModel, String str, Continuation<? super EnterpriseShopViewModel$requestShopBackground$1$backgroundInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = enterpriseShopViewModel;
        this.$secUid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterpriseShopViewModel$requestShopBackground$1$backgroundInfo$1(this.this$0, this.$secUid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ShopBackgroundInfo> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            Deferred<ShopBackgroundInfo> shopBackground = ((EnterpriseShopApi) this.this$0.f.getValue()).getShopBackground(this.$secUid);
            this.label = 1;
            obj = shopBackground.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
