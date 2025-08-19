package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C0NQK;
import X.C0NQW;
import com.bytedance.android.shopping.store.hybridproduct.dto.ECShopFooterDTO;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopHybridDataTransformer$customSingleTransformers$10 extends FunctionReferenceImpl implements Function2<ECShopFooterDTO, String, C0NQK> {
    public ShopHybridDataTransformer$customSingleTransformers$10(Object obj) {
        super(2, obj, C0NQW.class, "transFromDTO", "transFromDTO(Lcom/bytedance/android/shopping/store/hybridproduct/dto/ECShopFooterDTO;Ljava/lang/String;)Lcom/bytedance/android/shopping/store/hybridproduct/vo/ECShopFooterVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C0NQK invoke(ECShopFooterDTO p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C0NQK c0nqk = new C0NQK();
        c0nqk.a = p0.getText();
        p0.getTextColor();
        p0.getFontSize();
        return c0nqk;
    }
}
