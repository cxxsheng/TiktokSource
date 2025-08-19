package com.ss.android.ugc.aweme.search.filter.component;

import X.AbstractC1186690gsS;
import X.AbstractC880060YXp;
import X.AbstractViewOnClickListenerC1187620gtx;
import X.C1187020gsz;
import X.C1187230gtK;
import X.InterfaceC1186810gse;
import X.InterfaceC1187200gtH;
import X.InterfaceC1188230guw;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterBoardView$adapter$1 extends AbstractC880060YXp<RenderItem> {
    public final Lazy b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new Function0<List<Pair<? extends String, ? extends InterfaceC1187200gtH>>>() { // from class: com.ss.android.ugc.aweme.search.filter.component.FilterBoardView$adapter$1$componentArray$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<Pair<? extends String, ? extends InterfaceC1187200gtH>> invoke() {
            Map map = (Map) this.this$0.b.getValue();
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new Pair(entry.getKey(), entry.getValue()));
            }
            return arrayList;
        }
    });
    public final /* synthetic */ FilterBoardView d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
    }

    public FilterBoardView$adapter$1(FilterBoardView filterBoardView) {
        this.d = filterBoardView;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(filterBoardView, 888));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        RenderItem renderItem;
        String componentId;
        List<? extends T> list = this.a;
        int i2 = -1;
        if (list != 0 && (renderItem = (RenderItem) list.get(i)) != null && (componentId = renderItem.getComponentId()) != null) {
            int i3 = 0;
            for (Object obj : (List) this.c.getValue()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (Intrinsics.areEqual(((Pair) obj).getFirst(), componentId)) {
                    i2 = i3;
                }
                i3 = i4;
            }
        }
        return i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx;
        String strW0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        C1187020gsz c1187020gsz;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        String dataId = null;
        if ((holder instanceof C1187020gsz) && (c1187020gsz = (C1187020gsz) holder) != null) {
            abstractViewOnClickListenerC1187620gtx = c1187020gsz.a;
        } else {
            abstractViewOnClickListenerC1187620gtx = null;
        }
        if (abstractViewOnClickListenerC1187620gtx instanceof C1187230gtK) {
            C1187230gtK c1187230gtK = (C1187230gtK) abstractViewOnClickListenerC1187620gtx;
            Map<String, Boolean> deduplicationDropdownComponentMap = this.d.A;
            c1187230gtK.getClass();
            Intrinsics.checkNotNullParameter(deduplicationDropdownComponentMap, "deduplicationDropdownComponentMap");
            FilterViewModel filterViewModel = c1187230gtK.b;
            if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                strW0 = mob.w0();
            } else {
                strW0 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strW0);
            sb.append('_');
            RenderItem renderItemLIZ = c1187230gtK.LIZ();
            if (renderItemLIZ != null) {
                dataId = renderItemLIZ.getDataId();
            }
            sb.append(dataId);
            String strRelease = StringBuilderCache.release(sb);
            Boolean bool = deduplicationDropdownComponentMap.get(strRelease);
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                deduplicationDropdownComponentMap.put(strRelease, bool2);
                c1187230gtK.LJJIZ();
                return;
            }
            return;
        }
        if (abstractViewOnClickListenerC1187620gtx == null) {
            return;
        }
        abstractViewOnClickListenerC1187620gtx.LJII();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        final AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i >= 0 && i <= ((List) this.c.getValue()).size() - 1) {
            abstractViewOnClickListenerC1187620gtxLIZ = ((InterfaceC1187200gtH) ((Pair) ((List) this.c.getValue()).get(i)).getSecond()).LIZ(parent);
        } else {
            final LinearLayout linearLayout = new LinearLayout(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(0, 0));
            linearLayout.setVisibility(8);
            abstractViewOnClickListenerC1187620gtxLIZ = new AbstractC1186690gsS(linearLayout) { // from class: X.0gtF
                public static final /* synthetic */ int f = 0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(linearLayout);
                    Intrinsics.checkNotNullParameter(linearLayout, "itemView");
                }
            };
        }
        return new C1187020gsz(abstractViewOnClickListenerC1187620gtxLIZ) { // from class: X.0gtG
        };
    }

    @Override // X.AbstractC880060YXp
    public final void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) {
        int size;
        C1187020gsz c1187020gsz;
        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx;
        View view;
        Long minInterval;
        Long maxInterval;
        C1187020gsz c1187020gsz2;
        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx2;
        RenderItem renderItem = (RenderItem) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (renderItem != null) {
            FilterBoardView filterBoardView = this.d;
            FilterViewModel filterViewModel = filterBoardView.b;
            Integer uiMode = null;
            if (filterViewModel != null) {
                renderItem.getFilterLogParams().LJIJ(String.valueOf(i));
                RenderItem.FilterLogParams filterLogParams = renderItem.getFilterLogParams();
                filterLogParams.LJIIJJI(renderItem.getText());
                filterLogParams.LJIIL(renderItem.getDataId());
                filterLogParams.setFilterOptionType(renderItem.getComponentType());
                filterLogParams.LJIJ(String.valueOf(i));
                filterLogParams.LJIILL();
                BusinessItem businessItem = renderItem.getBusinessItem();
                if (businessItem != null) {
                    minInterval = businessItem.getMinInterval();
                } else {
                    minInterval = null;
                }
                filterLogParams.LJIIZILJ(minInterval);
                BusinessItem businessItem2 = renderItem.getBusinessItem();
                if (businessItem2 != null) {
                    maxInterval = businessItem2.getMaxInterval();
                } else {
                    maxInterval = null;
                }
                filterLogParams.LJIILLIIL(maxInterval);
                RenderItem renderItemLIZ = filterBoardView.LIZ();
                if (renderItemLIZ != null) {
                    uiMode = renderItemLIZ.getUiMode();
                }
                renderItem.setUiMode(uiMode);
                filterBoardView.LJJJJLI(renderItem);
                if ((holder instanceof C1187020gsz) && (c1187020gsz2 = (C1187020gsz) holder) != null && (abstractViewOnClickListenerC1187620gtx2 = c1187020gsz2.a) != null) {
                    abstractViewOnClickListenerC1187620gtx2.LJIJI(filterViewModel, renderItem);
                }
            }
            Collection collection = this.a;
            if (collection != null) {
                size = collection.size();
            } else {
                size = 0;
            }
            int i2 = size - 1;
            if ((holder instanceof C1187020gsz) && (c1187020gsz = (C1187020gsz) holder) != null && (abstractViewOnClickListenerC1187620gtx = c1187020gsz.a) != null && (view = abstractViewOnClickListenerC1187620gtx.a) != null) {
                this.d.LJJJLL(i, i2, view);
            }
        }
    }
}
