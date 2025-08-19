package com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.component;

import X.C20591915b8;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECLivePriceLabel extends BaseSlcContentViewManager<PriceView> {
    public PriceView H4;
    public Map<?, ?> I4;
    public Map<?, ?> J4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLivePriceLabel(SlcTemplateContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static float LJIILLIIL(C20591915b8 c20591915b8) {
        Integer numLIZ;
        if (c20591915b8 != null && (numLIZ = c20591915b8.LIZ()) != null) {
            return numLIZ.intValue();
        }
        return 10.0f;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
    public final View onCreateContentView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PriceView priceView = new PriceView(context, null, 0, 0);
        priceView.updatePrice(new ALambdaS891S0100000_7(this, 58));
        this.H4 = priceView;
        return priceView;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        if (getContentView() == null) {
            return;
        }
        getContentViewNotNull().updatePrice(new ALambdaS515S0200000_42((Map) props, (Map<String, ? extends Object>) this, (ECLivePriceLabel) 5));
    }
}
