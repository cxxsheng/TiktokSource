package com.ss.android.ugc.aweme.anniex;

import X.C878750YSo;
import X.C893560Yul;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.commodity.holder.anniex.ECCommodityDynamicCard;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public interface ICommodityAnniexService {
    public static final C878750YSo LIZ = C878750YSo.LIZ;

    C893560Yul LJJII(RecyclerView.ViewHolder viewHolder);

    boolean LJJIII(RecyclerView recyclerView, int i, SearchAggregateCommodity searchAggregateCommodity);

    DynamicDocument LJJIIJ(Context context, String str, Fragment fragment, RecyclerView recyclerView);

    DynamicDocument LJJIIJZLJL(Context context, String str, Fragment fragment, RecyclerView recyclerView);

    ECCommodityDynamicCard LJJIIZ(DynamicDocument dynamicDocument, ECViewHolderParam eCViewHolderParam, boolean z);

    void LJJIIZI(RecyclerView recyclerView, int i, JSONObject jSONObject);

    void LJJIJ(RecyclerView recyclerView, int i, Long l);

    void LJJIJIIJI(RecyclerView recyclerView, int i);
}
