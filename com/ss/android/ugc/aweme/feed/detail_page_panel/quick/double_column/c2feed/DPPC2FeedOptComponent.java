package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed;

import X.C1229410hzM;
import X.C1229530hzY;
import X.C1B63;
import X.C1B8J;
import X.C2204131B8e;
import X.C859003Hd;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS10S0202000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DPPC2FeedOptComponent extends C1B8J {
    public final DetailPagePanelParams b;

    public DPPC2FeedOptComponent(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.b = params;
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        RecyclerView recyclerView;
        C1229530hzY c1229530hzYLIZLLL;
        QLiveData<DetailPagePanelFlow> qLiveData;
        DetailPagePanelFlow value;
        Integer numLIZ;
        QArchLiveData<DetailPagePanelLifecycle> qArchLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        System.currentTimeMillis();
        Fragment fragment = this.b.a;
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null && (c1229530hzYLIZLLL = C1229410hzM.LIZLLL(this.b.feedItemFragment)) != null && (qLiveData = c1229530hzYLIZLLL.l) != null && (value = qLiveData.getValue()) != null && (numLIZ = C2204131B8e.LIZ("static_video")) != null) {
            int iIntValue = numLIZ.intValue();
            Integer numLIZ2 = C2204131B8e.LIZ("static_photo");
            if (numLIZ2 != null) {
                int iIntValue2 = numLIZ2.intValue();
                Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)}).iterator();
                while (it.hasNext()) {
                    recyclerView.getRecycledViewPool().setMaxRecycledViews(((Number) it.next()).intValue(), 6);
                }
                if (!((ArrayList) value.nl1()).isEmpty()) {
                    List listSubList = ((ArrayList) value.nl1()).subList(0, Math.min(((ArrayList) value.nl1()).size(), 6));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listSubList) {
                        if (((Aweme) obj).getAwemeType() == 68) {
                            arrayList.add(obj);
                        }
                    }
                    int size = arrayList.size();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listSubList) {
                        Aweme aweme = (Aweme) obj2;
                        if (aweme.getAwemeType() != 101 && aweme.getAwemeType() != 68 && aweme.getAwemeType() != 145) {
                            arrayList2.add(obj2);
                        }
                    }
                    int size2 = arrayList2.size();
                    if (size2 > 0) {
                        LJJIIJZLJL(recyclerView, iIntValue, size2);
                    }
                    if (size > 0) {
                        LJJIIJZLJL(recyclerView, iIntValue2, size);
                        return;
                    }
                    return;
                }
                DetailPagePanelViewModel detailPagePanelViewModelLIZ = C1229410hzM.LIZ(fragment);
                if (detailPagePanelViewModelLIZ != null && (qArchLiveData = detailPagePanelViewModelLIZ.b) != null) {
                    qArchLiveData.observe(fragment, new C859003Hd(new ALambdaS10S0202000_26(this, recyclerView, iIntValue, iIntValue2, 1)));
                }
            }
        }
    }

    public static void LJJIIJZLJL(RecyclerView recyclerView, int i, int i2) {
        RecyclerView.ViewHolder viewHolderCreateViewHolder;
        int i3 = 1;
        if (1 > i2) {
            return;
        }
        while (true) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                viewHolderCreateViewHolder = adapter.createViewHolder(recyclerView, i);
            } else {
                viewHolderCreateViewHolder = null;
            }
            recyclerView.getRecycledViewPool().putRecycledView(viewHolderCreateViewHolder);
            if (i3 != i2) {
                i3++;
            } else {
                return;
            }
        }
    }
}
