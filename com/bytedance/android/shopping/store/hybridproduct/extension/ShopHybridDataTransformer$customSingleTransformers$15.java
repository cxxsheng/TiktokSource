package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C0NV1;
import X.C0NV4;
import com.bytedance.android.shopping.store.home.entity.Module;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class ShopHybridDataTransformer$customSingleTransformers$15 extends FunctionReferenceImpl implements Function2<Module, String, C0NV4> {
    public ShopHybridDataTransformer$customSingleTransformers$15(Object obj) {
        super(2, obj, C0NV1.class, "transFromShopMemberModule", "transFromShopMemberModule(Lcom/bytedance/android/shopping/store/home/entity/Module;Ljava/lang/String;)Lcom/bytedance/android/shopping/store/repository/vo/ShopMemberVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final C0NV4 invoke(Module p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return C0NV1.LIZ(p0);
    }
}
