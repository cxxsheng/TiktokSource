package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C597950NQo;
import X.C597960NQp;
import com.bytedance.android.shopping.store.repository.dto.DividingLineDTO;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopHybridDataTransformer$customSingleTransformers$9 extends FunctionReferenceImpl implements Function2<DividingLineDTO, String, C597950NQo> {
    public ShopHybridDataTransformer$customSingleTransformers$9(Object obj) {
        super(2, obj, C597960NQp.class, "transFromDTO", "transFromDTO(Lcom/bytedance/android/shopping/store/repository/dto/DividingLineDTO;Ljava/lang/String;)Lcom/bytedance/android/shopping/store/recommend/vo/DividingLineVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C597950NQo invoke(DividingLineDTO p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return C597960NQp.LIZ(p0);
    }
}
