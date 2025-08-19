package com.ss.android.ugc.aweme.enterprise.messagecard.view.product.vm;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.messagecard.api.EnterpriseMessageCardApi;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.product.EnterpriseProductListResponse;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.product.ShopProduct;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.messagecard.view.product.vm.EnterpriseProductListRepository$requestPostList$2$2", f = "EnterpriseProductListRepository.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EnterpriseProductListRepository$requestPostList$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ShopProduct>>, Object> {
    public final /* synthetic */ String $productListString;
    public int label;
    public final /* synthetic */ EnterpriseProductListRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseProductListRepository$requestPostList$2$2(EnterpriseProductListRepository enterpriseProductListRepository, String str, Continuation<? super EnterpriseProductListRepository$requestPostList$2$2> continuation) {
        super(2, continuation);
        this.this$0 = enterpriseProductListRepository;
        this.$productListString = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterpriseProductListRepository$requestPostList$2$2(this.this$0, this.$productListString, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ShopProduct>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<ShopProduct>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ShopProduct>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                EnterpriseMessageCardApi enterpriseMessageCardApi = (EnterpriseMessageCardApi) this.this$0.LIZIZ.getValue();
                Integer numBoxInt = Boxing.boxInt(1);
                Integer numBoxInt2 = Boxing.boxInt(50);
                Integer numBoxInt3 = Boxing.boxInt(0);
                Integer numBoxInt4 = Boxing.boxInt(3);
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                String str = this.$productListString;
                String strSubstring = str.substring(1, str.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Deferred<EnterpriseProductListResponse> productListAsync = enterpriseMessageCardApi.getProductListAsync(numBoxInt, numBoxInt2, numBoxInt3, numBoxInt4, boolBoxBoolean, strSubstring);
                this.label = 1;
                obj = productListAsync.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return ((EnterpriseProductListResponse) obj).getProductList();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.pro14.vm.EnterpriseProductListRepository$requestPostList$2$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
