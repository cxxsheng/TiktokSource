package com.bytedance.android.shopping.orderlist.list.slice.elements.oftenbuy;

import X.C0E26;
import X.C1885230z38;
import X.C325810CjA;
import X.C337890D6i;
import X.C361670Dzu;
import X.RunnableC337900D6j;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.list.SlcListElementAdapter;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class OrderListOftenBuyListViewManager extends BaseSlcViewManager<C325810CjA> {
    public final Function0<OrderListFragment> H4;
    public C337890D6i I4;
    public final OftenBuyListBindDataFixHelper J4;
    public final List<String> K4;

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C1885230z38 LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getView().dispatchHoverEvent(event)) {
            return new C1885230z38(this, true);
        }
        return null;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterInitView(SlcElement slcElement) {
        super.onAfterInitView(slcElement);
        if (slcElement == null) {
            return;
        }
        List<SlcElement> elements = slcElement.getElements();
        OrderListOftenBuyRecyclerView recyclerView = getView().getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setAdapter(new SlcListElementAdapter(getTemplateContext(), elements));
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C325810CjA c325810CjA = new C325810CjA(context, null, 0);
        OrderListOftenBuyRecyclerView recyclerView = c325810CjA.getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            this.I4 = new C337890D6i(recyclerView);
        }
        return c325810CjA;
    }

    public final void LJIILLIIL(int i) {
        OrderListViewModel orderListViewModelZV;
        C361670Dzu c361670Dzu;
        C0E26 c0e26;
        OrderListFragment orderListFragmentInvoke = this.H4.invoke();
        if (orderListFragmentInvoke != null && (orderListViewModelZV = orderListFragmentInvoke.zV()) != null && (c361670Dzu = orderListViewModelZV.b) != null && (c0e26 = c361670Dzu.LJFF) != null) {
            int i2 = c0e26.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append('_');
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            if (((ArrayList) this.K4).contains(strRelease)) {
                return;
            }
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZ("OrderListOftenBuyListViewManager", new ALambdaS105S1000000_7(strRelease, 71));
            ((ArrayList) this.K4).add(strRelease);
            ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(getView());
            if (slcViewManager != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("re_shop_show_track_");
                sb2.append(i);
                slcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction(StringBuilderCache.release(sb2), MapsKt__MapsKt.emptyMap()), getView(), slcViewManager.getDataCtx(), null);
            }
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterBindSelf(Map<String, ? extends Object> dataCtx) {
        SlcListElementAdapter slcListElementAdapter;
        Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
        super.onAfterBindSelf(dataCtx);
        OrderListOftenBuyRecyclerView recyclerView = getView().getRecyclerView();
        if (recyclerView == null) {
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if ((adapter instanceof SlcListElementAdapter) && (slcListElementAdapter = (SlcListElementAdapter) adapter) != null) {
            OftenBuyListBindDataFixHelper oftenBuyListBindDataFixHelper = this.J4;
            oftenBuyListBindDataFixHelper.getClass();
            oftenBuyListBindDataFixHelper.LIZJ = recyclerView;
            if (recyclerView.isComputingLayout()) {
                OftenBuyListBindDataFixHelper oftenBuyListBindDataFixHelper2 = this.J4;
                ALambdaS281S0300000_7 aLambdaS281S0300000_7 = new ALambdaS281S0300000_7(slcListElementAdapter, (SlcListElementAdapter) dataCtx, (Map<String, ? extends Object>) this, (OrderListOftenBuyListViewManager) 60);
                oftenBuyListBindDataFixHelper2.getClass();
                oftenBuyListBindDataFixHelper2.LIZLLL.offer(aLambdaS281S0300000_7);
                Lazy lazy = OrderCommonLog.LIZ;
                OrderCommonLog.LIZ("OftenBuyListBindDataFixHelper", new ALambdaS838S0100000_7(oftenBuyListBindDataFixHelper2, 865));
                if (!oftenBuyListBindDataFixHelper2.LJ) {
                    OrderCommonLog.LIZ("OftenBuyListBindDataFixHelper", AFLambdaS303S0000000_7.get$arr$(561));
                    oftenBuyListBindDataFixHelper2.LIZ();
                    return;
                } else {
                    OrderCommonLog.LIZ("OftenBuyListBindDataFixHelper", AFLambdaS303S0000000_7.get$arr$(562));
                    return;
                }
            }
            slcListElementAdapter.updateRawData(dataCtx);
            C337890D6i c337890D6i = this.I4;
            if (c337890D6i == null) {
                return;
            }
            c337890D6i.c = new ALambdaS891S0100000_7(this, 437);
            c337890D6i.a.removeOnScrollListener(c337890D6i);
            c337890D6i.a.addOnScrollListener(c337890D6i);
            TimonTransmit.android_view_View_post(c337890D6i.a, new RunnableC337900D6j(c337890D6i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderListOftenBuyListViewManager(SlcTemplateContext context, Function0<OrderListFragment> fragmentProvider) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentProvider, "fragmentProvider");
        this.H4 = fragmentProvider;
        this.J4 = new OftenBuyListBindDataFixHelper(fragmentProvider);
        this.K4 = new ArrayList();
    }
}
