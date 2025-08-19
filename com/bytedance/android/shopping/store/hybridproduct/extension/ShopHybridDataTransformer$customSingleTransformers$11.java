package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C0NQL;
import X.C0NQU;
import X.C0NQX;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopHybridDataTransformer$customSingleTransformers$11 extends FunctionReferenceImpl implements Function2<C0NQU, String, C0NQL> {
    public ShopHybridDataTransformer$customSingleTransformers$11(Object obj) {
        super(2, obj, C0NQX.class, "transFromDTO", "transFromDTO(Lcom/bytedance/android/shopping/store/hybridproduct/dto/ECShopRecommendWindowEntranceDTO;Ljava/lang/String;)Lcom/bytedance/android/shopping/store/hybridproduct/vo/ECShopRecommendWindowEntranceVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C0NQL invoke(C0NQU p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C0NQL c0nql = new C0NQL();
        c0nql.a = p0.LIZ();
        return c0nql;
    }
}
