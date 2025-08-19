package com.ss.android.ugc.aweme.enterprise.messagecard.view.product.vm;

import X.C1704970uMO;
import X.C1881070ywQ;
import X.C1881080ywR;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.product.ProductContent;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.product.ShopProduct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.messagecard.view.product.vm.EnterpriseProductListRepository$getProductList$1", f = "EnterpriseProductListRepository.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class EnterpriseProductListRepository$getProductList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1704970uMO $content;
    public final /* synthetic */ Ref.ObjectRef<List<ProductContent>> $finalProductList;
    public final /* synthetic */ Message $msg;
    public final /* synthetic */ Ref.ObjectRef<List<ShopProduct>> $shopProductList;
    public Object L$0;
    public int label;
    public final /* synthetic */ EnterpriseProductListRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseProductListRepository$getProductList$1(Ref.ObjectRef<List<ShopProduct>> objectRef, EnterpriseProductListRepository enterpriseProductListRepository, C1704970uMO c1704970uMO, Ref.ObjectRef<List<ProductContent>> objectRef2, Message message, Continuation<? super EnterpriseProductListRepository$getProductList$1> continuation) {
        super(2, continuation);
        this.$shopProductList = objectRef;
        this.this$0 = enterpriseProductListRepository;
        this.$content = c1704970uMO;
        this.$finalProductList = objectRef2;
        this.$msg = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterpriseProductListRepository$getProductList$1(this.$shopProductList, this.this$0, this.$content, this.$finalProductList, this.$msg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v8, types: [T] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef<List<ShopProduct>> objectRef;
        List<ProductContent> list;
        LinkedHashMap linkedHashMap;
        Map<String, String> localExt;
        Boolean boolBoxBoolean;
        ProductContent productContent;
        ShopProduct shopProduct;
        ?? r1 = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(r1);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(r1);
            objectRef = this.$shopProductList;
            EnterpriseProductListRepository enterpriseProductListRepository = this.this$0;
            C1704970uMO c1704970uMO = this.$content;
            this.L$0 = objectRef;
            this.label = 1;
            enterpriseProductListRepository.getClass();
            ArrayList arrayList = new ArrayList();
            if (c1704970uMO != null && (list = c1704970uMO.LIZ) != null) {
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    String productId = list.get(i2).getProductId();
                    if (productId != null) {
                        Boxing.boxBoolean(arrayList.add(productId));
                    }
                }
                Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new EnterpriseProductListRepository$requestPostList$2$2(enterpriseProductListRepository, arrayList.toString(), null), this);
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                r1 = objWithContext;
            } else {
                r1 = 0;
            }
            if (r1 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        objectRef.element = r1;
        List<ShopProduct> list2 = this.$shopProductList.element;
        if (list2 != null && !list2.isEmpty()) {
            Ref.ObjectRef<List<ProductContent>> objectRef2 = this.$finalProductList;
            List<ProductContent> list3 = objectRef2.element;
            if (list3 != null) {
                EnterpriseProductListRepository enterpriseProductListRepository2 = this.this$0;
                Ref.ObjectRef<List<ShopProduct>> objectRef3 = this.$shopProductList;
                Message message = this.$msg;
                List<ShopProduct> list4 = objectRef3.element;
                enterpriseProductListRepository2.getClass();
                if (list4 != null && !list4.isEmpty()) {
                    linkedHashMap = new LinkedHashMap();
                    int size2 = list4.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        String productId2 = list4.get(i3).getProductId();
                        if (productId2 != null) {
                            linkedHashMap.put(productId2, list4.get(i3));
                        }
                    }
                } else {
                    linkedHashMap = null;
                }
                int size3 = list3.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    String productId3 = list3.get(i4).getProductId();
                    if (productId3 != null) {
                        if (linkedHashMap != null) {
                            boolBoxBoolean = Boxing.boxBoolean(linkedHashMap.containsKey(productId3));
                        } else {
                            boolBoxBoolean = null;
                        }
                        if (Intrinsics.areEqual(boolBoxBoolean, Boxing.boxBoolean(true))) {
                            String strValueOf = String.valueOf(list3.get(i4).getSchema());
                            if (linkedHashMap == null || (shopProduct = (ShopProduct) linkedHashMap.get(list3.get(i4).getProductId())) == null || (productContent = shopProduct.toProductContent(strValueOf)) == null) {
                                productContent = new ProductContent(null, null, null, null, null, null, null);
                            }
                            list3.set(i4, productContent);
                        }
                    }
                }
                enterpriseProductListRepository2.LIZJ.setValue(new C1881070ywQ(objectRef2.element));
                if (message != null && (localExt = message.getLocalExt()) != null) {
                    localExt.put("product_list", GsonUtil.toJson(objectRef2.element));
                }
            }
            return Unit.INSTANCE;
        }
        this.this$0.LIZJ.setValue(new C1881080ywR(this.$finalProductList.element));
        return Unit.INSTANCE;
    }
}
