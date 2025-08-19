package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C604720Ngx;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopHybridDataTransformer$customSingleTransformers$19 extends FunctionReferenceImpl implements Function2<String, String, ShopSlcProductItemV2> {
    public ShopHybridDataTransformer$customSingleTransformers$19(Object obj) {
        super(2, obj, C604720Ngx.class, "transFromRawData", "transFromRawData(Ljava/lang/String;Ljava/lang/String;)Lcom/bytedance/android/ec/store/repository/vo/ShopSlcProductItemV2;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final ShopSlcProductItemV2 invoke(String p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return C604720Ngx.LIZ(p0, str);
    }
}
