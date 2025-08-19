package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C604890NhE;
import X.C604900NhF;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopHybridDataTransformer$customSingleTransformers$4 extends FunctionReferenceImpl implements Function2<C604900NhF, String, StoreV2ProductItemVO> {
    public ShopHybridDataTransformer$customSingleTransformers$4(Object obj) {
        super(2, obj, C604890NhE.class, "transFromStoreV2ProductItemDTO", "transFromStoreV2ProductItemDTO(Lcom/bytedance/android/ec/store/repository/dto/StoreV2ProductItemDTO;Ljava/lang/String;)Lcom/bytedance/android/ec/store/repository/vo/StoreV2ProductItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final StoreV2ProductItemVO invoke(C604900NhF p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return C604890NhE.LIZIZ(p0);
    }
}
