package com.ss.android.ugc.aweme.service.legacy;

import X.InterfaceC1320880kMt;
import X.InterfaceC1351310l9y;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import java.util.List;

/* loaded from: classes20.dex */
public interface ISearchLegacyService {
    void bindHotSearchImageViewHolder(RecyclerView.ViewHolder viewHolder, List<HotSearchItem> list);

    RecyclerView.ViewHolder createHotSearchImageViewHolder(ViewGroup viewGroup, String str, InterfaceC1320880kMt interfaceC1320880kMt, LifecycleOwner lifecycleOwner);

    InterfaceC1351310l9y getItemListChangeViewRefHolder();

    boolean isHotSearchImageViewHolder(RecyclerView.ViewHolder viewHolder);
}
