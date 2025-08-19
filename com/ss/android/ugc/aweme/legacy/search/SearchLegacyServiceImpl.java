package com.ss.android.ugc.aweme.legacy.search;

import X.C1320810kMm;
import X.C1320820kMn;
import X.C1320860kMr;
import X.InterfaceC1320880kMt;
import X.InterfaceC1351310l9y;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.ui.search.ItemListChangeViewRefHolder;
import com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public class SearchLegacyServiceImpl implements ISearchLegacyService {
    @Override // com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService
    public InterfaceC1351310l9y getItemListChangeViewRefHolder() {
        return ItemListChangeViewRefHolder.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService
    public boolean isHotSearchImageViewHolder(RecyclerView.ViewHolder viewHolder) {
        return viewHolder instanceof C1320860kMr;
    }

    @Override // com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService
    public void bindHotSearchImageViewHolder(RecyclerView.ViewHolder viewHolder, List<HotSearchItem> list) {
        String str;
        String str2;
        if (viewHolder instanceof C1320860kMr) {
            C1320860kMr c1320860kMr = (C1320860kMr) viewHolder;
            c1320860kMr.getClass();
            if (!CollectionUtils.isEmpty(list) && !list.equals(C1320810kMm.LIZ)) {
                ArrayList arrayList = new ArrayList(c1320860kMr.h);
                ((ArrayList) c1320860kMr.h).clear();
                boolean z = true;
                for (int i = 0; i < Math.min(list.size(), 6); i++) {
                    HotSearchItem hotSearchItem = list.get(i);
                    if (arrayList.size() != 6 || hotSearchItem != arrayList.get(i)) {
                        z = false;
                    }
                    ((ArrayList) c1320860kMr.h).add(hotSearchItem);
                }
                if (!z) {
                    C1320820kMn c1320820kMn = c1320860kMr.g;
                    List<HotSearchItem> list2 = c1320860kMr.h;
                    c1320820kMn.getClass();
                    if (!CollectionUtils.isEmpty(list2)) {
                        if (c1320820kMn.a == null) {
                            c1320820kMn.a = new ArrayList();
                        }
                        ((ArrayList) c1320820kMn.a).clear();
                        ((ArrayList) c1320820kMn.a).addAll(list2);
                    }
                    c1320860kMr.g.notifyDataSetChanged();
                    if (System.currentTimeMillis() - c1320860kMr.k >= 2000) {
                        c1320860kMr.k = System.currentTimeMillis();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("action_type", "show");
                        if (TextUtils.equals("hot_search_section_discovery", c1320860kMr.i)) {
                            str = "discovery";
                        } else {
                            str = c1320860kMr.i;
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageViewHolder", "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageViewHolder", "mobShowEvent", "()V", "0");
                        int i2 = 0;
                        while (i2 < ((ArrayList) c1320860kMr.h).size()) {
                            HotSearchItem hotSearchItem2 = (HotSearchItem) ((ArrayList) c1320860kMr.h).get(i2);
                            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder2.appendParam("action_type", "show");
                            eventMapBuilderNewBuilder2.appendParam("key_word", hotSearchItem2.getWord());
                            if (hotSearchItem2.getType() == 1) {
                                str2 = "tag";
                            } else {
                                str2 = "general_word";
                            }
                            eventMapBuilderNewBuilder2.appendParam("key_word_type", str2);
                            i2++;
                            eventMapBuilderNewBuilder2.appendParam("order", i2);
                            eventMapBuilderNewBuilder2.appendParam("enter_from", c1320860kMr.i);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_keyword", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageViewHolder", "com.ss.android.ugc.aweme.legacy.discover.adapter.HotSearchImageViewHolder", "mobShowEvent", "()V", "0");
                        }
                    }
                    c1320860kMr.i2(false);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.service.legacy.ISearchLegacyService
    public RecyclerView.ViewHolder createHotSearchImageViewHolder(ViewGroup viewGroup, String str, InterfaceC1320880kMt interfaceC1320880kMt, LifecycleOwner lifecycleOwner) {
        int i = C1320860kMr.f3165m;
        return new C1320860kMr(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d314a, viewGroup, false), str, interfaceC1320880kMt, lifecycleOwner);
    }
}
