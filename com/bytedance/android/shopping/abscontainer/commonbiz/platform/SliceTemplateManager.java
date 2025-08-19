package com.bytedance.android.shopping.abscontainer.commonbiz.platform;

import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;

/* loaded from: classes53.dex */
public final class SliceTemplateManager {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ() {
        if (LIZ.compareAndSet(false, true)) {
            SliceRender sliceRender = SliceRender.INSTANCE;
            sliceRender.registerCustomElement("ECBuyNowCounter", AFLambdaS359S0000000_7.get$arr$(59));
            sliceRender.registerCustomElement("ECBuyNowMarquee", AFLambdaS359S0000000_7.get$arr$(60));
            sliceRender.registerCustomElement("ECBuyNowCountDown", AFLambdaS359S0000000_7.get$arr$(61));
            sliceRender.registerCustomElement("SkuTagFlowLayout", AFLambdaS359S0000000_7.get$arr$(62));
            sliceRender.registerCustomElement("CircleLoadingView", AFLambdaS359S0000000_7.get$arr$(63));
            sliceRender.registerCustomElement("SkuMarqueeView", AFLambdaS359S0000000_7.get$arr$(64));
        }
    }
}
