package com.ss.android.ugc.aweme.anchor;

import X.C1017930cUG;
import X.C106I;
import X.C106W;
import X.C108X;
import X.C10I6;
import X.C19262910Ho;
import X.C19263910Hy;
import X.C849740XEz;
import X.InterfaceC1017920cUF;
import X.InterfaceC19263810Hx;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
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
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AnchorSelectionFragment extends C19262910Ho implements C10I6, InterfaceC19263810Hx, InterfaceC1017920cUF {
    public C108X f;
    public C19263910Hy g;
    public C849740XEz h;
    public LoadMoreAdapter<RecyclerView.ViewHolder> j;
    public View k;
    public Map<Integer, View> e = new LinkedHashMap();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(41));

    @Override // X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/anchor/AnchorSelectionFragment";
    }

    @Override // X.C19262910Ho, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnchorSelectionFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Object> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // X.InterfaceC19263810Hx
    public final void S00() {
        _$_findCachedViewById(R.id.c_f_res_0x7f0a1949).setVisibility(0);
    }

    @Override // X.InterfaceC19263810Hx
    public final void Ux0() {
        _$_findCachedViewById(R.id.c_f_res_0x7f0a1949).setVisibility(8);
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.j;
        boolean z = false;
        if (loadMoreAdapter != null && loadMoreAdapter.a == 0) {
            z = true;
        }
        return !z;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        C19263910Hy c19263910Hy = this.g;
        if (c19263910Hy != null) {
            c19263910Hy.unBindView();
            c19263910Hy.unBindModel();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.e.clear();
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.j;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(1);
        }
    }

    public final IAnchorAdapterService uV() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAnchorAdapterService) value;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        C19263910Hy c19263910Hy = this.g;
        if (c19263910Hy != null) {
            c19263910Hy.sendRequest(4);
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pxk)).setVisibility(8);
        _$_findCachedViewById(R.id.obw).setVisibility(0);
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.pym)).setRefreshing(false);
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.j;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.j;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(z ? 1 : 0);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.j;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(2);
        }
    }

    @Override // X.InterfaceC19263810Hx
    public final void Ah(int i) {
        int itemCount;
        C849740XEz c849740XEz = this.h;
        if (c849740XEz != null) {
            itemCount = c849740XEz.getItemCount();
        } else {
            itemCount = 0;
        }
        C849740XEz c849740XEz2 = this.h;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyItemRangeChanged(i, itemCount);
        }
    }

    @Override // X.C10I6
    public final void oP(String title) {
        TextView textView;
        Intrinsics.checkNotNullParameter(title, "title");
        View view = this.k;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.txt_title)) != null) {
            textView.setText(title);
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

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pxk)).setVisibility(8);
        _$_findCachedViewById(R.id.obw).setVisibility(0);
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.pym)).setRefreshing(false);
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.j;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // X.C19262910Ho, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        C106W c106w;
        C106W c106w2;
        String shootWay;
        int I;
        String strLLILZIL;
        C106W c106w3;
        int iT;
        String strLLILZLL;
        boolean zC;
        String string;
        C106W c106w4;
        C849740XEz c849740XEzLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String string2;
        TextView textView;
        C106W c106w5;
        C106W c106w6;
        super.onActivityCreated(bundle);
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof C106W) {
            c106w = (C106W) activity;
        } else {
            c106w = null;
        }
        int type = C19262910Ho.d.getTYPE();
        KeyEventDispatcher.Component activity2 = getActivity();
        if (activity2 instanceof C106W) {
            c106w2 = (C106W) activity2;
        } else {
            c106w2 = null;
        }
        if (c106w2 == null || (shootWay = c106w2.getShootWay()) == null) {
            shootWay = "";
        }
        if (c106w != null) {
            I = c106w.I();
        } else {
            I = -1;
        }
        if (c106w == null || (strLLILZIL = c106w.LLILZIL()) == null) {
            strLLILZIL = "";
        }
        KeyEventDispatcher.Component activity3 = getActivity();
        if (activity3 instanceof C106W) {
            c106w3 = (C106W) activity3;
        } else {
            c106w3 = null;
        }
        if (c106w3 != null) {
            iT = c106w3.T();
        } else {
            iT = 0;
        }
        KeyEventDispatcher.Component activity4 = getActivity();
        if (!(activity4 instanceof C106W) || (c106w6 = (C106W) activity4) == null || (strLLILZLL = c106w6.LLILZLL()) == null) {
            strLLILZLL = "";
        }
        KeyEventDispatcher.Component activity5 = getActivity();
        if ((activity5 instanceof C106W) && (c106w5 = (C106W) activity5) != null) {
            zC = c106w5.c();
        } else {
            zC = false;
        }
        this.f = new C108X(type, I, shootWay, iT, strLLILZIL, strLLILZLL, zC);
        C19263910Hy c19263910Hy = new C19263910Hy();
        this.g = c19263910Hy;
        c19263910Hy.LJJ(this);
        C19263910Hy c19263910Hy2 = this.g;
        if (c19263910Hy2 != null) {
            c19263910Hy2.bindModel(this.f);
        }
        C19263910Hy c19263910Hy3 = this.g;
        if (c19263910Hy3 != null) {
            c19263910Hy3.a = this;
        }
        ((DmtLoadingLayout) _$_findCachedViewById(R.id.pxk)).setVisibility(0);
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.pym)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.10Hp
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                C19263910Hy c19263910Hy4 = this.a.g;
                if (c19263910Hy4 != null) {
                    c19263910Hy4.sendRequest(1);
                }
            }
        });
        ((ViewStub) _$_findCachedViewById(R.id.zbg)).setLayoutResource(uV().LIZJ(C19262910Ho.d).LIZIZ());
        View viewInflate = ((ViewStub) _$_findCachedViewById(R.id.zbg)).inflate();
        this.k = viewInflate;
        if (viewInflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.txt_title)) != null) {
            textView.setText("");
        }
        View view = this.k;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i6p)) != null) {
            Context context = getContext();
            if (context != null) {
                string2 = context.getString(R.string.__res_0x7f110bd2);
            } else {
                string2 = null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(string2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1439));
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id._3o5_res_0x7f0ac0bc);
        Context context2 = getContext();
        if (context2 != null) {
            string = context2.getString(uV().LIZJ(C19262910Ho.d).LIZ());
        } else {
            string = null;
        }
        textView2.setText(string);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c_f_res_0x7f0a1949), new ACListenerS40S0100000_2(this, 1440));
        KeyEventDispatcher.Component activity6 = getActivity();
        if (activity6 instanceof C106W) {
            c106w4 = (C106W) activity6;
        } else {
            c106w4 = null;
        }
        C106I c106iLIZIZ = uV().LIZIZ(C19262910Ho.d, c106w4);
        if (c106iLIZIZ != null) {
            c849740XEzLIZLLL = c106iLIZIZ.LIZLLL();
        } else {
            c849740XEzLIZLLL = null;
        }
        this.h = c849740XEzLIZLLL;
        this.j = LoadMoreAdapter.LLLLIL(c849740XEzLIZLLL, null);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setAdapter(this.j);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setItemAnimator(null);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setOnFlingListener(new C1017930cUG((RecyclerView) _$_findCachedViewById(R.id.recycler_view), this));
        C19263910Hy c19263910Hy4 = this.g;
        if (c19263910Hy4 != null) {
            c19263910Hy4.sendRequest(1);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Object> list, boolean z) {
        C849740XEz c849740XEz;
        if (list != null && !list.isEmpty() && (c849740XEz = this.h) != null) {
            c849740XEz.setItems(list);
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.j;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(z ? 1 : 0);
        }
        C849740XEz c849740XEz2 = this.h;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
        uV().LIZ(C19262910Ho.d).LIZ();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Object> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            _$_findCachedViewById(R.id.recycler_view).setVisibility(0);
            ((DmtLoadingLayout) _$_findCachedViewById(R.id.pxk)).setVisibility(8);
            ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.pym)).setRefreshing(false);
            _$_findCachedViewById(R.id.obw).setVisibility(8);
            C849740XEz c849740XEz = this.h;
            if (c849740XEz != null) {
                c849740XEz.setItems(list);
            }
            LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.j;
            if (loadMoreAdapter != null) {
                loadMoreAdapter.LLLLJI(z ? 1 : 0);
            }
            C849740XEz c849740XEz2 = this.h;
            if (c849740XEz2 != null) {
                c849740XEz2.notifyDataSetChanged();
            }
            uV().LIZ(C19262910Ho.d).LIZJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d00d0, viewGroup, false);
    }
}
