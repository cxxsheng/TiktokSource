package com.ss.android.ugc.aweme.search.filter.component;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterSingleSelectPanel;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterSingleSelectView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class FilterSingleSelectView extends BaseFilterSubBoardView {

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12125t;

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final View LJJJ() {
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            ((FilterSingleSelectPanel) this.f12125t.getValue()).LIZ(renderItemLIZ);
        }
        return ((FilterSingleSelectPanel) this.f12125t.getValue()).LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView, X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void onPutCachedPool() {
        super.onPutCachedPool();
        if (this.b == null) {
            return;
        }
        FilterSingleSelectPanel filterSingleSelectPanel = (FilterSingleSelectPanel) this.f12125t.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(filterSingleSelectPanel.LJ);
        filterSingleSelectPanel.LJFF.setData(new ArrayList());
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIIZ(List<? extends SelectItemStatus> subSelectItemStatus) {
        Intrinsics.checkNotNullParameter(subSelectItemStatus, "subSelectItemStatus");
        super.LJIIIZ(subSelectItemStatus);
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            LJIIJ(renderItemLIZ);
        }
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public void LJIIJ(RenderItem renderItem) {
        RenderItem renderItem2;
        RenderItem renderItem3;
        boolean z;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        String text = null;
        boolean z2 = false;
        String dataId = null;
        String text2 = null;
        for (SelectItemStatus selectItemStatus : renderItem.getSubSelectStatus()) {
            if (selectItemStatus.getText() != null) {
                text2 = selectItemStatus.getText();
                dataId = selectItemStatus.getDataId();
                z2 = true;
            }
        }
        LJIILIIL(z2);
        super.LJIIJ(renderItem);
        GoodFilterSingleSelectView goodFilterSingleSelectView = (GoodFilterSingleSelectView) this;
        RenderItem renderItemLIZ = goodFilterSingleSelectView.LIZ();
        if (renderItemLIZ != null && renderItemLIZ.getNewStyleWithTab()) {
            if (z2) {
                if (dataId != null && dataId.equals("sort_by_price_asc")) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    TextView textView = goodFilterSingleSelectView.k;
                    if (textView != null) {
                        goodFilterSingleSelectView.LJJIII(textView, "价格");
                    }
                    DuxImageView duxImageView = goodFilterSingleSelectView.u;
                    if (duxImageView != null) {
                        duxImageView.setVisibility(0);
                    }
                    DuxImageView duxImageView2 = goodFilterSingleSelectView.u;
                    if (duxImageView2 != null) {
                        duxImageView2.setImageResource(R.drawable.__res_0x7f081b85);
                    }
                } else if (dataId != null) {
                    if (dataId.equals("sort_by_price_desc")) {
                        TextView textView2 = goodFilterSingleSelectView.k;
                        if (textView2 != null) {
                            goodFilterSingleSelectView.LJJIII(textView2, "价格");
                        }
                        DuxImageView duxImageView3 = goodFilterSingleSelectView.u;
                        if (duxImageView3 != null) {
                            duxImageView3.setVisibility(0);
                        }
                        DuxImageView duxImageView4 = goodFilterSingleSelectView.u;
                        if (duxImageView4 != null) {
                            duxImageView4.setImageResource(R.drawable.__res_0x7f081b86);
                        }
                    } else if (dataId.equals("sort_by_general")) {
                        TextView textView3 = goodFilterSingleSelectView.k;
                        if (textView3 != null) {
                            goodFilterSingleSelectView.LJJIII(textView3, text2);
                        }
                        DuxImageView duxImageView5 = goodFilterSingleSelectView.u;
                        if (duxImageView5 != null) {
                            duxImageView5.setVisibility(8);
                        }
                    }
                }
            } else {
                TextView textView4 = goodFilterSingleSelectView.k;
                if (textView4 != null) {
                    List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                    if (childrenComponent != null && (renderItem3 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent)) != null) {
                        text = renderItem3.getText();
                    }
                    goodFilterSingleSelectView.LJJIII(textView4, text);
                }
                DuxImageView duxImageView6 = goodFilterSingleSelectView.u;
                if (duxImageView6 != null) {
                    duxImageView6.setVisibility(8);
                }
            }
        } else if (z2) {
            TextView textView5 = goodFilterSingleSelectView.k;
            if (textView5 != null) {
                goodFilterSingleSelectView.LJJIII(textView5, text2);
            }
        } else {
            TextView textView6 = goodFilterSingleSelectView.k;
            if (textView6 != null) {
                List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
                if (childrenComponent2 != null && (renderItem2 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent2)) != null) {
                    text = renderItem2.getText();
                }
                goodFilterSingleSelectView.LJJIII(textView6, text);
            }
        }
        ((FilterSingleSelectPanel) this.f12125t.getValue()).LIZ(renderItem);
        LJJJJJ(renderItem);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterSingleSelectView(View root, SmartImageView smartImageView, SmartImageView smartImageView2, SmartImageView smartImageView3, TextView textView) {
        super(root, smartImageView, smartImageView2, smartImageView3, textView, 64);
        Intrinsics.checkNotNullParameter(root, "root");
        this.f12125t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 893));
    }
}
