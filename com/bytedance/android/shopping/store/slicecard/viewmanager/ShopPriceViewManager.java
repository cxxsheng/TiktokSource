package com.bytedance.android.shopping.store.slicecard.viewmanager;

import X.C0E3R;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.facebook.yoga.YogaMeasureMode;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShopPriceViewManager extends BaseSlcContentViewManager<PriceView> {
    public int H4;
    public String I4;
    public int J4;
    public int K4;
    public final Lazy L4;
    public Float M4;
    public Integer N4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopPriceViewManager(SlcTemplateContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.K4 = 18;
        this.L4 = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(711));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        if (getContentView() == null) {
            return;
        }
        getContentViewNotNull().updatePrice(new ALambdaS480S0200000_7(this, (ShopPriceViewManager) props, (Map<String, ? extends Object>) 169));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
    public final View onCreateContentView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PriceView priceView = new PriceView(context, null, 0, 0);
        priceView.setLines(1);
        priceView.setLineSpacing(SlcDimensExtensionsKt.slcDp((Number) 2, getTemplateContext().getTemplateDisplayMetrics()), 1.0f);
        priceView.setEllipsize(TextUtils.TruncateAt.END);
        priceView.updatePrice(new ALambdaS112S0101000_7(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060b2f), 13));
        return priceView;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final long measure(float f, YogaMeasureMode widthMode, float f2, YogaMeasureMode heightMode) {
        int i;
        Intrinsics.checkNotNullParameter(widthMode, "widthMode");
        Intrinsics.checkNotNullParameter(heightMode, "heightMode");
        int iRound = Math.round(f2);
        int i2 = C0E3R.LIZ[heightMode.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                i = 0;
            } else {
                i = 1073741824;
            }
        } else {
            i = Integer.MIN_VALUE;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, i);
        this.M4 = Float.valueOf(f);
        this.N4 = Integer.valueOf(iMakeMeasureSpec);
        return super.measure(f, widthMode, f2, heightMode);
    }
}
