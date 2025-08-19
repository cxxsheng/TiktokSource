package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C602990NeA;
import X.C603010NeC;
import com.bytedance.android.shopping.store.repository.dto.DymallRecommendInfoResponseDTO;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopHybridDataTransformer$customSingleTransformers$8 extends FunctionReferenceImpl implements Function2<DymallRecommendInfoResponseDTO, String, C602990NeA> {
    public ShopHybridDataTransformer$customSingleTransformers$8(Object obj) {
        super(2, obj, C603010NeC.class, "transformFromDTO", "transformFromDTO(Lcom/bytedance/android/shopping/store/repository/dto/DymallRecommendInfoResponseDTO;Ljava/lang/String;)Lcom/bytedance/android/shopping/store/recommend/vo/DymallRecommendVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C602990NeA invoke(DymallRecommendInfoResponseDTO p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return C603010NeC.LIZ(p0);
    }
}
