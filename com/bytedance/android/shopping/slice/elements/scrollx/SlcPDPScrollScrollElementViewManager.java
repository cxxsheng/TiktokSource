package com.bytedance.android.shopping.slice.elements.scrollx;

import X.C0DZ4;
import android.view.View;
import android.widget.HorizontalScrollView;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.commerce.base.view.ViewKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS1S0103000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

@Deprecated(message = "使用 list 版本")
/* loaded from: classes53.dex */
public final class SlcPDPScrollScrollElementViewManager extends SlcScrollElementViewManager {
    public Integer P4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlcPDPScrollScrollElementViewManager(SlcTemplateContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [android.view.View] */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        List<String> listLJIILLIIL;
        int iIntValue;
        boolean z;
        Intrinsics.checkNotNullParameter(props, "props");
        String strLJIILL = C0DZ4.LJIILL(props.get("spec_id"));
        if (strLJIILL == null || (listLJIILLIIL = C0DZ4.LJIILLIIL(props.get("spec_ids"))) == null) {
            return;
        }
        Integer numLJII = C0DZ4.LJII(props.get("view_width"));
        int iIntValue2 = -1;
        if (numLJII != null) {
            iIntValue = numLJII.intValue();
        } else {
            iIntValue = -1;
        }
        Integer numLJII2 = C0DZ4.LJII(props.get("offset"));
        if (numLJII2 != null) {
            iIntValue2 = numLJII2.intValue();
        }
        int iIndexOf = ((ArrayList) listLJIILLIIL).indexOf(strLJIILL);
        boolean z2 = true;
        if (iIndexOf >= 0) {
            z = true;
        } else {
            z = false;
        }
        Integer num = this.P4;
        if (num != null && num.intValue() == iIndexOf) {
            z2 = false;
        }
        if (z && z2) {
            if (getView().getWidth() > 0) {
                LJIL(iIndexOf, iIntValue, iIntValue2);
            } else {
                CommonUtilKt.postFrameCallbackCompat(new ALambdaS1S0103000_7(this, iIndexOf, iIntValue, iIntValue2, 2));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v16, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v19, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
    public final void LJIL(int i, int i2, int i3) {
        int width;
        int iCoerceAtLeast;
        List<View> children;
        if (i2 <= 0) {
            View view = (View) CollectionsKt___CollectionsKt.getOrNull(ViewKt.getChildren(getView()), 0);
            if (view != null && (children = ViewKt.getChildren(view)) != null) {
                width = 0;
                int i4 = 0;
                for (Object obj : children) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View view2 = (View) obj;
                    if (i4 < i) {
                        width += view2.getWidth();
                        if (i4 != 0) {
                            width += i3;
                        }
                    } else if (i4 == i) {
                        width += view2.getWidth() / 2;
                    }
                    i4 = i5;
                }
            }
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(SlcDimensExtensionsKt.slcDp(Integer.valueOf((i * 52) + 22), getTemplateContext().getRenderContext().getDisplayMetrics()) - (getView().getWidth() / 2), 0);
            VType view3 = getView();
            Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
            ((HorizontalScrollView) view3).smoothScrollTo(iCoerceAtLeast, 0);
            this.P4 = Integer.valueOf(i);
        }
        width = 0;
        if (i2 > 0 && i3 > 0) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(SlcDimensExtensionsKt.slcDp(Integer.valueOf((i2 * i) + i3), getTemplateContext().getRenderContext().getDisplayMetrics()) - (getView().getWidth() / 2), 0);
        }
        VType view32 = getView();
        Intrinsics.checkNotNull(view32, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        ((HorizontalScrollView) view32).smoothScrollTo(iCoerceAtLeast, 0);
        this.P4 = Integer.valueOf(i);
        if (width > 0) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(width - (getView().getWidth() / 2), 0);
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(SlcDimensExtensionsKt.slcDp(Integer.valueOf((i * 52) + 22), getTemplateContext().getRenderContext().getDisplayMetrics()) - (getView().getWidth() / 2), 0);
        }
        VType view322 = getView();
        Intrinsics.checkNotNull(view322, "null cannot be cast to non-null type android.widget.HorizontalScrollView");
        ((HorizontalScrollView) view322).smoothScrollTo(iCoerceAtLeast, 0);
        this.P4 = Integer.valueOf(i);
    }
}
