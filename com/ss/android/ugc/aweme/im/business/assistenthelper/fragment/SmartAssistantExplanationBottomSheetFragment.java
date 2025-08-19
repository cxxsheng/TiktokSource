package com.ss.android.ugc.aweme.im.business.assistenthelper.fragment;

import X.C1293204v1;
import X.C1293404v3;
import X.C1293504v4;
import X.C1293604v5;
import X.C1865690yXc;
import Y.ACListenerS16S0200000_2;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.SmartAssistantExplanationSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SmartAssistantExplanationBottomSheetFragment extends ImHintDialogFragment {
    public static final C1293604v5 Companion = new Object() { // from class: X.04v5
    };
    public DuxImageView ivClose;
    public RecyclerView rvExplanations;
    public DuxTextView tvSubtitle;
    public DuxTextView tvTitle;
    public View viewSubtitleClick;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/assistenthelper/fragment/SmartAssistantExplanationBottomSheetFragment";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.ImHintDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SmartAssistantExplanationBottomSheetFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DuxImageView duxImageView = this.ivClose;
        RecyclerView recyclerView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            duxImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 612));
        C1293204v1 c1293204v1 = (C1293204v1) SmartAssistantExplanationSettings.LIZIZ.getValue();
        DuxTextView duxTextView = this.tvTitle;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            duxTextView = null;
        }
        duxTextView.setText(c1293204v1.LIZLLL());
        DuxTextView duxTextView2 = this.tvSubtitle;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvSubtitle");
            duxTextView2 = null;
        }
        duxTextView2.setText(c1293204v1.LIZIZ());
        View view2 = this.viewSubtitleClick;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewSubtitleClick");
            view2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(view2, c1293204v1, 613));
        RecyclerView recyclerView2 = this.rvExplanations;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvExplanations");
            recyclerView2 = null;
        }
        final List<C1293404v3> listLIZ = c1293204v1.LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        recyclerView2.setAdapter(new RecyclerView.Adapter<C1293504v4>(listLIZ) { // from class: X.04v2
            public final List<C1293404v3> a;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(listLIZ, "items");
                this.a = listLIZ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a51, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1293504v4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C1293504v4 holder = (C1293504v4) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1293404v3 item = this.a.get(i);
                holder.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                holder.a.setText(item.LIZIZ());
                holder.b.setText(item.LIZ());
            }
        });
        RecyclerView recyclerView3 = this.rvExplanations;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvExplanations");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView recyclerView4 = this.rvExplanations;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvExplanations");
        } else {
            recyclerView = recyclerView4;
        }
        AhaUtil.Companion.getClass();
        final int iLIZ = C1865690yXc.LIZ(4.0f);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZ) { // from class: X.05RB
            public final int a;

            {
                this.a = iLIZ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view3, parent, state);
                int childLayoutPosition = parent.getChildLayoutPosition(view3);
                RecyclerView.Adapter adapter = parent.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (childLayoutPosition == 0) {
                    outRect.top = this.a;
                }
                if (childLayoutPosition == itemCount - 1) {
                    outRect.bottom = this.a;
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1c78, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_close);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.ivClose = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.tvTitle = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_subtitle);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.tvSubtitle = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4sp_res_0x7f0ac79b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.viewSubtitleClick = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wnf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.rvExplanations = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }
}
