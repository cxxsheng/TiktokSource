package com.bytedance.android.shopping.mall.homepage;

import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECMallFragment$firstScreenFetch$2 extends FunctionReferenceImpl implements Function2<HomePageDTO, Boolean, Unit> {
    public ECMallFragment$firstScreenFetch$2(Object obj) {
        super(2, obj, ECMallFragment.class, "checkHeaderCardType", "checkHeaderCardType(Lcom/bytedance/android/shopping/api/mall/model/HomePageDTO;Z)V", 0);
    }

    public final void invoke(HomePageDTO homePageDTO, boolean z) {
        ((ECMallFragment) this.receiver).wV(homePageDTO, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(HomePageDTO homePageDTO, Boolean bool) {
        invoke(homePageDTO, bool.booleanValue());
        return Unit.INSTANCE;
    }
}
