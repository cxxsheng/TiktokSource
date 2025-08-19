package com.ss.android.ugc.aweme.xsearch.searchlist;

import X.AbstractC2288921Ebn;
import X.C0YD0;
import X.C0YI8;
import X.C1102804Cx;
import X.C1181120gjT;
import X.C876030YIc;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.view.UIComponent;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListBounceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS93S0201000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class SearchListAdapter extends AbstractC2288921Ebn<SearchListData> {
    public final UIList b;
    public final SearchListData c;

    @Override // X.AbstractC2288921Ebn
    public final void LLLLIL(ListViewHolder listViewHolder) {
        if (listViewHolder != null) {
            LLLLLJIL(listViewHolder, listViewHolder.getAdapterPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.itemView.setTag(R.id.xf2, -1);
    }

    public final void LLLLLILLIL(int i) {
        LynxContext lynxContext = this.b.getLynxContext();
        if (lynxContext != null) {
            if (lynxContext.getContextData() == null) {
                lynxContext.setContextData(MapsKt__MapsKt.hashMapOf(TuplesKt.to("sessionId", Integer.valueOf(i))));
                return;
            }
            HashMap contextData = lynxContext.getContextData();
            Intrinsics.checkNotNullExpressionValue(contextData, "getContextData(...)");
            contextData.put("sessionId", Integer.valueOf(i));
        }
    }

    public final void LLLLLIL(int i) {
        int iLIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setChildSessionIdToComponent(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListAdapter", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initChildSessionId(");
        sb2.append(i);
        sb2.append(')');
        C1181120gjT.LIZLLL("SearchListAdapter", StringBuilderCache.release(sb2));
        int i2 = this.c.LJII;
        C876030YIc c876030YIc = C876030YIc.LIZ;
        C0YD0 c0yd0LIZIZ = c876030YIc.LIZIZ(i2);
        if (c0yd0LIZIZ != null) {
            Integer num = (Integer) ((LinkedHashMap) c0yd0LIZIZ.LJIIIZ).get(Integer.valueOf(i));
            if (num != null) {
                iLIZLLL = num.intValue();
            } else {
                iLIZLLL = c876030YIc.LIZLLL(new C0YD0(c0yd0LIZIZ.LIZ));
            }
            C0YD0 c0yd0LIZIZ2 = c876030YIc.LIZIZ(iLIZLLL);
            if (c0yd0LIZIZ2 != null) {
                Integer numValueOf = Integer.valueOf(i2);
                c0yd0LIZIZ2.LJII = numValueOf;
                C0YD0.LJIIJ(numValueOf, c0yd0LIZIZ2.LJIILIIL);
                if (c0yd0LIZIZ2.LIZLLL == null) {
                    C0YI8 c0yi8 = ItemMobParam.LJLIL;
                    ItemMobParam itemMobParam = c0yd0LIZIZ.LIZLLL;
                    c0yi8.getClass();
                    c0yd0LIZIZ2.LIZLLL = C0YI8.LIZ(itemMobParam);
                }
                c0yd0LIZIZ2.LJIIJ = c0yd0LIZIZ.LJIIJ;
                c0yd0LIZIZ2.LJIIJJI = c0yd0LIZIZ.LJIIJJI;
                c0yd0LIZIZ2.LJIIL = i;
                c0yd0LIZIZ2.LJIJ = Integer.valueOf(i);
                c0yd0LIZIZ2.LJIILL = c0yd0LIZIZ.LJIILL;
                c0yd0LIZIZ2.LJIJJLI = c0yd0LIZIZ.LJIJJLI;
            }
            ((ArrayList) c0yd0LIZIZ.LJIIIIZZ).add(Integer.valueOf(iLIZLLL));
            c0yd0LIZIZ.LJIIIZ.put(Integer.valueOf(i), Integer.valueOf(iLIZLLL));
            Integer numValueOf2 = Integer.valueOf(iLIZLLL);
            if (numValueOf2 != null) {
                LLLLLILLIL(numValueOf2.intValue());
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter
    public void bindViewHolderOnNewArch(ListViewHolder listViewHolder, int i) {
        LLLLLIL(i);
        super.bindViewHolderOnNewArch(listViewHolder, i);
        if (listViewHolder != null) {
            LLLLL(listViewHolder, i);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter
    public void onBindViewHolder(ListViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder(");
        sb.append(holder);
        sb.append(", ");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListAdapter", StringBuilderCache.release(sb));
        LLLLLIL(i);
        super.onBindViewHolder(holder, i);
        LLLLL(holder, i);
    }

    @Override // X.AbstractC2288921Ebn, com.lynx.tasm.behavior.ui.list.UIListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final ListViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        int iLIZ;
        Float preferItemWidth;
        Intrinsics.checkNotNullParameter(parent, "parent");
        ListViewHolder listViewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, i);
        Intrinsics.checkNotNullExpressionValue(listViewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
        ViewGroup.LayoutParams layoutParams = listViewHolderOnCreateViewHolder.itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
        }
        ILynxSearchList.HorizontalStyle horizontalStyle = this.c.LIZLLL;
        if (horizontalStyle != null && (preferItemWidth = horizontalStyle.getPreferItemWidth()) != null) {
            iLIZ = C1102804Cx.LIZ(parent.getContext(), preferItemWidth.floatValue());
        } else {
            iLIZ = 400;
        }
        listViewHolderOnCreateViewHolder.setEstimatedWidth(iLIZ);
        return listViewHolderOnCreateViewHolder;
    }

    public final void LLLLL(ListViewHolder listViewHolder, int i) {
        Object obj;
        int iIntValue;
        UIComponent uIComponent;
        HashMap contextData;
        LynxContext lynxContext = this.b.getLynxContext();
        Integer num = null;
        if (lynxContext != null && (contextData = lynxContext.getContextData()) != null) {
            obj = contextData.get("sessionId");
        } else {
            obj = null;
        }
        if (obj instanceof Integer) {
            num = (Integer) obj;
        }
        if (num != null && (iIntValue = num.intValue()) != -1 && (uIComponent = listViewHolder.getUIComponent()) != null) {
            listViewHolder.itemView.setTag(R.id.xf2, Integer.valueOf(iIntValue));
            if (uIComponent.getChildCount() > 0) {
                LynxBaseUI childAt = uIComponent.getChildAt(0);
                EventEmitter eventEmitter = childAt.getLynxContext().getEventEmitter();
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(childAt.getSign(), "updateSessionId");
                lynxDetailEvent.addDetail("sessionId", String.valueOf(iIntValue));
                eventEmitter.sendCustomEvent(lynxDetailEvent);
            }
        }
        C1181120gjT.LIZLLL("SearchListAdapter", "removeTemporarySessionId()");
        LLLLLILLIL(-1);
        LLLLLJIL(listViewHolder, i);
    }

    public final void LLLLLJIL(ListViewHolder listViewHolder, int i) {
        UIComponent uIComponent;
        int i2;
        JavaOnlyArray javaOnlyArray = this.c.LJJ;
        if (javaOnlyArray == null || !javaOnlyArray.contains(Integer.valueOf(i)) || this.c.LJJIIZI || (uIComponent = listViewHolder.getUIComponent()) == null) {
            return;
        }
        if (uIComponent.getWidth() == 0 && (i2 = this.c.LJJIIJZLJL) > 0) {
            uIComponent.setWidth(i2);
        }
        View itemView = listViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SearchListBounceManager.BounceViewPreDrawListener bounceViewPreDrawListener = new SearchListBounceManager.BounceViewPreDrawListener(itemView, new ALambdaS93S0201000_49(this, i, uIComponent, 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(itemView.getViewTreeObserver(), bounceViewPreDrawListener);
        itemView.addOnAttachStateChangeListener(bounceViewPreDrawListener);
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((ListViewHolder) viewHolder, i, (List<Object>) list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchListAdapter(UIList list, AppearEventCourier eventManager, SearchListData searchListData) {
        super(list, eventManager, searchListData);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(searchListData, "searchListData");
        this.b = list;
        this.c = searchListData;
    }
}
