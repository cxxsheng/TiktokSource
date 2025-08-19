package com.ss.android.ugc.aweme.pad_impl.channel.common.page;

import X.C109X;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager;

/* loaded from: classes33.dex */
public final class PadChannelGridFilterPageFragment$getMyLayoutManager$1 extends PadBaseGridLayoutManager {
    @Override // com.ss.android.ugc.aweme.pad_impl.channel.widget.PadBaseGridLayoutManager, androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        C109X.LIZLLL("PadChannelSecondPageFragment", "onLayoutCompleted");
    }

    public PadChannelGridFilterPageFragment$getMyLayoutManager$1(int i, Context context) {
        super(context, i, true, "pad_second_page");
    }
}
