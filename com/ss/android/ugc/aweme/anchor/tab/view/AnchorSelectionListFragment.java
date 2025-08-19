package com.ss.android.ugc.aweme.anchor.tab.view;

import X.AbstractC1019390cWc;
import X.C1017930cUG;
import X.C108X;
import X.C19262910Ho;
import X.C19263110Hq;
import X.C849740XEz;
import X.InterfaceC1017920cUF;
import X.InterfaceC19263310Hs;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.commercialize.anchor.IAnchorAdapterService;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AnchorSelectionListFragment extends AbstractC1019390cWc implements InterfaceC1017920cUF, InterfaceC19263310Hs {
    public static final /* synthetic */ int k = 0;
    public C849740XEz g;
    public LoadMoreAdapter<RecyclerView.ViewHolder> h;
    public Map<Integer, View> e = new LinkedHashMap();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(42));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 40));

    @Override // X.AbstractC1019390cWc, X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/anchor/tab/view/AnchorSelectionListFragment";
    }

    @Override // X.AbstractC1019390cWc, X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorSelectionListFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    @Override // X.InterfaceC19263310Hs
    public final void showLoadMoreLoading() {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.h;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
            loadMoreAdapter = null;
        }
        loadMoreAdapter.LLLLJI(1);
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.h;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
            loadMoreAdapter = null;
        }
        if (loadMoreAdapter.a != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        C19263110Hq c19263110Hq = (C19263110Hq) this.j.getValue();
        if (c19263110Hq != null) {
            c19263110Hq.LIZIZ.LJIL(4);
        }
    }

    @Override // X.AbstractC1019390cWc
    public final void refresh() {
        boolean z;
        List<? extends Object> listEmptyList;
        boolean z2;
        C19263110Hq c19263110Hq = (C19263110Hq) this.j.getValue();
        if (c19263110Hq != null) {
            InterfaceC19263310Hs interfaceC19263310Hs = c19263110Hq.LIZ;
            C108X c108xLJJJIL = c19263110Hq.LIZIZ.LJJJIL();
            if (c108xLJJJIL != null) {
                z = c108xLJJJIL.f3862m;
            } else {
                z = true;
            }
            interfaceC19263310Hs.tl(z);
            InterfaceC19263310Hs interfaceC19263310Hs2 = c19263110Hq.LIZ;
            C108X c108xLJJJIL2 = c19263110Hq.LIZIZ.LJJJIL();
            if (c108xLJJJIL2 == null || (listEmptyList = c108xLJJJIL2.i) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            interfaceC19263310Hs2.LLJJJJ(listEmptyList);
            InterfaceC19263310Hs interfaceC19263310Hs3 = c19263110Hq.LIZ;
            C108X c108xLJJJIL3 = c19263110Hq.LIZIZ.LJJJIL();
            if (c108xLJJJIL3 != null) {
                z2 = c108xLJJJIL3.l;
            } else {
                z2 = false;
            }
            interfaceC19263310Hs3.qg(z2);
        }
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.pym)).setRefreshing(false);
    }

    @Override // X.InterfaceC19263310Hs
    public final void qg(boolean z) {
        handleHasMore(z);
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.h;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
            loadMoreAdapter = null;
        }
        loadMoreAdapter.LLLLJI(z ? 1 : 0);
    }

    @Override // X.InterfaceC19263310Hs
    public final void showLoadMoreError(Exception exc) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.h;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
            loadMoreAdapter = null;
        }
        loadMoreAdapter.LLLLJI(2);
    }

    @Override // X.InterfaceC19263310Hs
    public final void Ah(int i) {
        C849740XEz c849740XEz = this.g;
        C849740XEz c849740XEz2 = null;
        if (c849740XEz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMultiTypeAdapter");
            c849740XEz = null;
        }
        int itemCount = c849740XEz.getItemCount();
        C849740XEz c849740XEz3 = this.g;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMultiTypeAdapter");
        } else {
            c849740XEz2 = c849740XEz3;
        }
        c849740XEz2.notifyItemRangeChanged(i, itemCount);
    }

    @Override // X.InterfaceC19263310Hs
    public final void LLJJJJ(List<? extends Object> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        C849740XEz c849740XEz = this.g;
        C849740XEz c849740XEz2 = null;
        if (c849740XEz == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMultiTypeAdapter");
            c849740XEz = null;
        }
        c849740XEz.setItems(items);
        C849740XEz c849740XEz3 = this.g;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMultiTypeAdapter");
        } else {
            c849740XEz2 = c849740XEz3;
        }
        c849740XEz2.notifyDataSetChanged();
    }

    @Override // X.InterfaceC19263310Hs
    public final void tl(boolean z) {
        if (z) {
            _$_findCachedViewById(R.id.c_f_res_0x7f0a1949).setVisibility(0);
        } else {
            _$_findCachedViewById(R.id.c_f_res_0x7f0a1949).setVisibility(8);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C19262910Ho, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        String string;
        super.onActivityCreated(bundle);
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.pym)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.10Ht
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                C19263110Hq c19263110Hq = (C19263110Hq) this.a.j.getValue();
                if (c19263110Hq != null) {
                    c19263110Hq.LIZIZ.LJIL(1);
                }
            }
        });
        TextView textView = (TextView) _$_findCachedViewById(R.id._3o5_res_0x7f0ac0bc);
        Context context = getContext();
        if (context != null) {
            Object value = this.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            string = context.getString(((IAnchorAdapterService) value).LIZJ(C19262910Ho.d).LIZ());
        } else {
            string = null;
        }
        textView.setText(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c_f_res_0x7f0a1949), new ACListenerS40S0100000_2(this, 1437));
        Object value2 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        C849740XEz c849740XEzLIZLLL = ((IAnchorAdapterService) value2).LIZIZ(C19262910Ho.d, this.c).LIZLLL();
        this.g = c849740XEzLIZLLL;
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapterLLLLIL = LoadMoreAdapter.LLLLIL(c849740XEzLIZLLL, null);
        Intrinsics.checkNotNullExpressionValue(loadMoreAdapterLLLLIL, "create(...)");
        this.h = loadMoreAdapterLLLLIL;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.h;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
            loadMoreAdapter = null;
        }
        recyclerView.setAdapter(loadMoreAdapter);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setItemAnimator(null);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setOnFlingListener(new C1017930cUG((RecyclerView) _$_findCachedViewById(R.id.recycler_view), this));
        refresh();
    }

    @Override // X.InterfaceC19263310Hs
    public final void onLoadMoreResult(List<? extends Object> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        C849740XEz c849740XEz = null;
        if (!list.isEmpty()) {
            C849740XEz c849740XEz2 = this.g;
            if (c849740XEz2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mMultiTypeAdapter");
                c849740XEz2 = null;
            }
            c849740XEz2.setItems(list);
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.h;
        if (loadMoreAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreAdapter");
            loadMoreAdapter = null;
        }
        loadMoreAdapter.LLLLJI(z ? 1 : 0);
        C849740XEz c849740XEz3 = this.g;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mMultiTypeAdapter");
        } else {
            c849740XEz = c849740XEz3;
        }
        c849740XEz.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1270, viewGroup, false);
    }
}
