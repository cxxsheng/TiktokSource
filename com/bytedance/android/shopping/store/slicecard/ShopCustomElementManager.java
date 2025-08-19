package com.bytedance.android.shopping.store.slicecard;

import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;

/* loaded from: classes7.dex */
public final class ShopCustomElementManager {
    public static void LIZ() {
        SliceRender sliceRender = SliceRender.INSTANCE;
        sliceRender.registerCustomElement("ECShopTagList", AFLambdaS368S0000000_14.get$arr$(172));
        sliceRender.registerCustomElement("ECShopPrice", AFLambdaS359S0000000_7.get$arr$(309));
        sliceRender.registerCustomElement("ECShopScrollText", AFLambdaS368S0000000_14.get$arr$(173));
        sliceRender.registerCustomElement("ECShopScrollTagList", AFLambdaS368S0000000_14.get$arr$(174));
        sliceRender.registerCustomElement("ECShopLivePlayer", AFLambdaS368S0000000_14.get$arr$(175));
        sliceRender.registerCustomElement("ECShopMarquee", AFLambdaS368S0000000_14.get$arr$(176));
    }
}
