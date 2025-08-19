package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C597200NNr;
import X.C597210NNs;
import X.C604900NhF;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopHybridDataTransformer$customSingleTransformers$17 extends FunctionReferenceImpl implements Function2<C604900NhF, String, C597200NNr> {
    public ShopHybridDataTransformer$customSingleTransformers$17(Object obj) {
        super(2, obj, C597210NNs.class, "transFromStoreV2ProductItemDTO", "transFromStoreV2ProductItemDTO(Lcom/bytedance/android/ec/store/repository/dto/StoreV2ProductItemDTO;Ljava/lang/String;)Lcom/bytedance/android/ec/store/repository/vo/ShopSlcProductItemVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C597200NNr invoke(C604900NhF p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return C597210NNs.LIZ(p0);
    }
}
