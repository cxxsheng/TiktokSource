package com.bytedance.android.shopping.inflow.promo.ui.vh.live;

import X.C343060DQf;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FeedLiveSimpleVH extends FeedLiveVH {
    public static final /* synthetic */ int g = 0;
    public final List<FeedCard> e;
    public final RecyclerView f;

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.live.FeedLiveVH, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.live.FeedLiveVH, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final /* bridge */ /* synthetic */ void onBind(FeedCard feedCard) {
        onBind(feedCard);
    }

    @Override // com.bytedance.android.shopping.inflow.promo.ui.vh.live.FeedLiveVH
    /* renamed from: j2 */
    public final void onBind(FeedCard item) {
        JediBaseSingleTypeAdapter jediBaseSingleTypeAdapter;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item);
        RecyclerView.Adapter adapter = this.f.getAdapter();
        if ((adapter instanceof C343060DQf) && (jediBaseSingleTypeAdapter = (JediBaseSingleTypeAdapter) adapter) != null) {
            DiffableAdapter.DefaultImpls.submitList(jediBaseSingleTypeAdapter, this.e);
        }
    }

    public FeedLiveSimpleVH(final LifecycleOwner lifecycleOwner, View view, List list) {
        super(view);
        this.e = list;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.woj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()) { // from class: com.bytedance.android.shopping.inflow.promo.ui.vh.live.FeedLiveSimpleVH.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                if (FeedLiveSimpleVH.this.e.size() > 4) {
                    return true;
                }
                return false;
            }
        });
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05T8
            public final int a = C357840Dtj.LIZIZ(12);

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.set(0, 0, this.a, 0);
            }
        });
        JediBaseSingleTypeAdapter<FeedCard> jediBaseSingleTypeAdapter = new JediBaseSingleTypeAdapter<FeedCard>(lifecycleOwner) { // from class: X.0DQf
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(lifecycleOwner, null, 6);
                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
            }

            @Override // com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter
            public final JediViewHolder LLLLLLJ(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i = C343030DQc.h;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d346e, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C343030DQc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        };
        jediBaseSingleTypeAdapter.setShowFooter(false);
        recyclerView.setAdapter(jediBaseSingleTypeAdapter);
    }
}
