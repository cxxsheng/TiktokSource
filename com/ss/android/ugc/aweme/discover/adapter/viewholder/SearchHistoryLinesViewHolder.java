package com.ss.android.ugc.aweme.discover.adapter.viewholder;

import X.C0BCT;
import X.C0YWN;
import X.C1165740gKf;
import X.C1165750gKg;
import X.C1168140gOX;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchHistoryLinesViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int d = 0;
    public final C1165740gKf a;
    public List<? extends SearchHistory> b;
    public final ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0gKf, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public SearchHistoryLinesViewHolder(View itemView, final C0BCT c0bct) {
        String enterSearchFrom;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = CollectionsKt__CollectionsKt.emptyList();
        ?? r1 = new RecyclerView.Adapter<C1165750gKg>() { // from class: X.0gKf
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                C0BCT c0bct2 = c0bct;
                int i2 = C1165750gKg.e;
                return new C1165750gKg(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3080, parent, false), c0bct2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
                final C1165750gKg viewholder = (C1165750gKg) viewHolder;
                Intrinsics.checkNotNullParameter(viewholder, "viewholder");
                final SearchHistory searchHistory = this.b.get(i);
                viewholder.b.setText(searchHistory.LIZLLL());
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewholder.itemView, new AbstractC1070060dqL() { // from class: X.0gKi
                    @Override // X.AbstractC1070060dqL
                    public final void LIZLLL(MotionEvent motionEvent, View view) {
                        C0BCT c0bct2 = viewholder.d;
                        if (c0bct2 != null) {
                            c0bct2.Lg(searchHistory, i);
                        }
                    }
                });
                viewholder.c = searchHistory;
            }
        };
        this.a = r1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ozl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setAdapter(r1);
        recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext()) { // from class: com.ss.android.ugc.aweme.discover.adapter.viewholder.SearchHistoryLinesViewHolder.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollVertically() {
                return false;
            }
        });
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0YWN.LIZ(context);
        SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI((FragmentActivity) itemView.getContext());
        if (searchEnterParamLJIJJLI != null) {
            enterSearchFrom = searchEnterParamLJIJJLI.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        if (TextUtils.equals(enterSearchFrom, "homepage_fresh")) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = UnitUtils.dp2px(12.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView, marginLayoutParams);
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4nh_res_0x7f0ac6c8), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ng_res_0x7f0ac6c7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
