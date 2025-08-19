package com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment;

import X.C1073380dvh;
import X.C1073490dvs;
import X.C1073510dvu;
import X.C413180G1x;
import X.C887790YlS;
import X.InterfaceC880830YaE;
import Y.ACListenerS34S0200000_21;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.alading.video.hotspot.hot_comment.view.AutoLooperRecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchHotSpotDiscussViewHolder extends AbsSearchViewHolder implements InterfaceC880830YaE {
    public static final /* synthetic */ int u = 0;
    public final Fragment h;
    public final AutoLooperRecyclerView i;
    public final DmtTextView j;
    public final View k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final SearchIntermediateViewModel f9343m;
    public Aweme n;
    public C887790YlS o;
    public C1073380dvh p;
    public final StaggeredGridLayoutManager q;
    public final C413180G1x r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9344t;

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
    }

    @Override // X.InterfaceC880830YaE
    public final void LLLII(boolean z) {
        String strLIZIZ;
        C1073380dvh c1073380dvh;
        ArrayList<Comment> arrayList;
        C1073510dvu c1073510dvuLJIIIZ;
        AutoLooperRecyclerView autoLooperRecyclerView = this.i;
        if (z) {
            autoLooperRecyclerView.LJJI();
            HashMap<String, ArrayList<Comment>> map = C1073490dvs.LIZ;
            C887790YlS c887790YlS = this.o;
            if (c887790YlS != null && (c1073510dvuLJIIIZ = c887790YlS.LJIIIZ()) != null) {
                strLIZIZ = c1073510dvuLJIIIZ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            ArrayList<Comment> arrayList2 = map.get(strLIZIZ);
            if (arrayList2 != null && !arrayList2.isEmpty() && (c1073380dvh = this.p) != null && (arrayList = c1073380dvh.a) != null) {
                ArrayList arrayList3 = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<Comment> it = arrayList.iterator();
                while (it.hasNext()) {
                    Comment next = it.next();
                    String text = next.getText();
                    if (text == null) {
                        text = "";
                    }
                    linkedHashMap.put(text, next);
                }
                Iterator<Comment> it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Comment next2 = it2.next();
                    if (linkedHashMap.get(next2.getText()) == null) {
                        arrayList3.add(next2);
                    }
                }
                AutoLooperRecyclerView autoLooperRecyclerView2 = this.i;
                int[] iArrFindLastVisibleItemPositions = this.q.findLastVisibleItemPositions(null);
                Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
                int iLJIJJLI = autoLooperRecyclerView2.LJIJJLI(iArrFindLastVisibleItemPositions);
                C1073380dvh c1073380dvh2 = this.p;
                if (c1073380dvh2 != null) {
                    int i = iLJIJJLI + 1;
                    c1073380dvh2.a.addAll(c1073380dvh2.LLILL(i), arrayList3);
                    c1073380dvh2.notifyItemRangeInserted(i, arrayList3.size());
                }
            }
            RecyclerView.Adapter adapter = this.i.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        autoLooperRecyclerView.stopScroll();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHotSpotDiscussViewHolder(Fragment fragment, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = fragment;
        this.i = (AutoLooperRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ktq);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksm);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_j_res_0x7f0a97e3);
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kss);
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        companion.getClass();
        this.f9343m = SearchIntermediateViewModel.Companion.LIZIZ((FragmentActivity) context);
        this.q = new StaggeredGridLayoutManager(2, 0);
        this.r = (C413180G1x) ViewModelProviders.of(fragment).get(C413180G1x.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS34S0200000_21(this, itemView, 17));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 447));
        this.f9344t = LazyKt__LazyJVMKt.lazy(new ALambdaS549S0200000_24(itemView, this, 54));
    }
}
