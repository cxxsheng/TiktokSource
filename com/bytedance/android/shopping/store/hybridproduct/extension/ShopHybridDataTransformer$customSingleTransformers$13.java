package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C2347321Gnn;
import X.C2347331Gno;
import X.C2347341Gnp;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopHybridDataTransformer$customSingleTransformers$13 extends FunctionReferenceImpl implements Function2<C2347331Gno, String, C2347341Gnp> {
    public ShopHybridDataTransformer$customSingleTransformers$13(Object obj) {
        super(2, obj, C2347321Gnn.class, "transFromDTO", "transFromDTO(Lcom/bytedance/android/shopping/store/hybridproduct/dto/ECShopNoProductDTO;Ljava/lang/String;)Lcom/bytedance/android/shopping/store/hybridproduct/vo/ECShopNoProductVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C2347341Gnp invoke(C2347331Gno p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return C2347321Gnn.LIZ(p0);
    }
}
