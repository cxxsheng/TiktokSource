package com.bytedance.android.shopping.slice.elements.scrollx;

import X.C0DZ4;
import X.C357840Dtj;
import X.C359550DwU;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementView;
import com.bytedance.commerce.base.view.ViewKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS1S0103000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlcPDPScrollListViewManager extends C359550DwU {
    public Integer U4;

    @Override // X.C359550DwU, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final /* bridge */ /* synthetic */ void onAfterCreateView(View view) {
        onAfterCreateView((SlcListElementView) view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlcPDPScrollListViewManager(SlcTemplateContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C359550DwU
    /* renamed from: LJIIZILJ */
    public final void onAfterCreateView(SlcListElementView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterCreateView(view);
        view.setOverScrollMode(2);
    }

    @Override // X.C359550DwU, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        List<String> listLJIILLIIL;
        int iIntValue;
        boolean z;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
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
        Integer num = this.U4;
        if (num != null && num.intValue() == iIndexOf && (viewHolderFindViewHolderForAdapterPosition = getView().findViewHolderForAdapterPosition(iIndexOf)) != null && viewHolderFindViewHolderForAdapterPosition.itemView != null) {
            z2 = false;
        }
        if (z && z2) {
            if (getView().getWidth() > 0) {
                LJIJI(iIndexOf, iIntValue, iIntValue2);
            } else {
                CommonUtilKt.postFrameCallbackCompat(new ALambdaS1S0103000_7(this, iIndexOf, iIntValue, iIntValue2, 1));
            }
        }
    }

    public final void LJIJI(int i, int i2, int i3) {
        LinearLayoutManager linearLayoutManager;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = getView().findViewHolderForAdapterPosition(i);
        View view = null;
        if (viewHolderFindViewHolderForAdapterPosition != null) {
            view = viewHolderFindViewHolderForAdapterPosition.itemView;
        }
        if (view != null) {
            getView().smoothScrollBy(view.getLeft() - ((getView().getWidth() - view.getWidth()) / 2), 0);
        } else {
            if (i2 <= 0) {
                View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(ViewKt.getChildren(getView()), 0);
                if (view2 != null) {
                    i2 = view2.getWidth();
                } else {
                    i2 = C357840Dtj.LIZ(52);
                }
            }
            RecyclerView.LayoutManager layoutManager = getView().getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(i, (getView().getWidth() - i2) / 2);
            }
        }
        this.U4 = Integer.valueOf(i);
    }
}
