package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more;

import X.C0XH9;
import X.C1017930cUG;
import X.C20227113yU;
import X.C20228813yl;
import X.InterfaceC1017920cUF;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.model.HomePageLandingParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class MiniAppLandingPageMoreFragment extends Fragment implements C0XH9<LandingPageMiniAppInfo>, InterfaceC1017920cUF, SceneInterface {
    public static final /* synthetic */ int r = 0;
    public com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b d;
    public C20227113yU e;
    public BaseListPresenter<m> f;
    public LoadMoreAdapter<RecyclerView.ViewHolder> g;
    public GridLayoutManager h;
    public RecyclerView j;

    /* renamed from: m, reason: collision with root package name */
    public HomePageLandingParam f11258m;
    public boolean o;
    public final String c = "MiniAppLandingPageMoreFragment";
    public int k = 1;
    public String l = "";
    public boolean n = true;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(697));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(640));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp_impl/landingpage/v2/more/MiniAppLandingPageMoreFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MiniAppLandingPageMoreFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<LandingPageMiniAppInfo> list, boolean z) {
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

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        uV();
    }

    public static final class b implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ ArrayList<C20228813yl> b;

        public b(ArrayList<C20228813yl> arrayList) {
            this.b = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = MiniAppLandingPageMoreFragment.this;
            RecyclerView recyclerView = miniAppLandingPageMoreFragment.j;
            if (recyclerView != null) {
                ArrayList<C20228813yl> arrayList = this.b;
                if (recyclerView.computeVerticalScrollRange() > recyclerView.getHeight()) {
                    arrayList.add(com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b.j);
                    C20227113yU c20227113yU = miniAppLandingPageMoreFragment.e;
                    if (c20227113yU != null) {
                        c20227113yU.LJIIIZ(arrayList);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        m model;
        BaseListPresenter<m> baseListPresenter = this.f;
        if (baseListPresenter != null && (model = baseListPresenter.getModel()) != null) {
            return model.isHasMore();
        }
        return false;
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        BaseListPresenter<m> baseListPresenter = this.f;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(4);
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        RecyclerView recyclerView = this.j;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        C20227113yU c20227113yU = this.e;
        if (c20227113yU != null) {
            c20227113yU.LJ();
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (hasMore()) {
            LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
            if (loadMoreAdapter != null) {
                loadMoreAdapter.LLLLJI(1);
                return;
            }
            return;
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter2 = this.g;
        if (loadMoreAdapter2 == null) {
            return;
        }
        loadMoreAdapter2.LLLLJI(0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        BaseListPresenter<m> baseListPresenter = this.f;
        if (baseListPresenter != null) {
            baseListPresenter.unBindModel();
        }
        BaseListPresenter<m> baseListPresenter2 = this.f;
        if (baseListPresenter2 != null) {
            baseListPresenter2.unBindView();
        }
        C20227113yU c20227113yU = this.e;
        if (c20227113yU != null) {
            synchronized (c20227113yU) {
                c20227113yU.LIZ.clear();
            }
        }
    }

    public final void uV() {
        if (getUserVisibleHint() && this.o) {
            BaseListPresenter<m> baseListPresenter = this.f;
            if (baseListPresenter != null) {
                baseListPresenter.sendRequest(1);
            }
            RecyclerView recyclerView = this.j;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new l(this));
            }
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(z ? 1 : 0);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            uV();
        }
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        RecyclerView recyclerView = this.j;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int i;
        String string;
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        boolean z = true;
        if (arguments != null) {
            i = arguments.getInt("from_source", 1);
        } else {
            i = 1;
        }
        this.k = i;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string = arguments2.getString("log_extra")) == null) {
            string = "";
        }
        this.l = string;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            z = arguments3.getBoolean("isRecentUsed", true);
        }
        this.n = z;
        Bundle arguments4 = getArguments();
        HomePageLandingParam homePageLandingParam = null;
        if (arguments4 != null) {
            serializable = arguments4.getSerializable("homepage_param_dict");
        } else {
            serializable = null;
        }
        if (serializable instanceof HomePageLandingParam) {
            homePageLandingParam = (HomePageLandingParam) serializable;
        }
        this.f11258m = homePageLandingParam;
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<LandingPageMiniAppInfo> list, boolean z) {
        int i;
        if (list != null && !CollectionUtils.isEmpty(list)) {
            ArrayList<C20228813yl> arrayList = new ArrayList<>();
            if (this.n) {
                i = 1001;
            } else {
                i = 1002;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C20228813yl(0, (LandingPageMiniAppInfo) it.next(), i));
            }
            if (!z) {
                arrayList.add(com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b.j);
            }
            C20227113yU c20227113yU = this.e;
            if (c20227113yU != null) {
                c20227113yU.LJIIIZ(arrayList);
            }
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<LandingPageMiniAppInfo> list, boolean z) {
        int i;
        RecyclerView recyclerView;
        if (list == null) {
            RecyclerView recyclerView2 = this.j;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
                return;
            }
            return;
        }
        RecyclerView recyclerView3 = this.j;
        if (recyclerView3 != null) {
            recyclerView3.setVisibility(0);
        }
        ArrayList<C20228813yl> arrayList = new ArrayList<>();
        if (this.n) {
            i = 1001;
        } else {
            i = 1002;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C20228813yl(0, (LandingPageMiniAppInfo) it.next(), i));
        }
        C20227113yU c20227113yU = this.e;
        if (c20227113yU != null) {
            c20227113yU.LJIIIZ(arrayList);
        }
        if (!z && (recyclerView = this.j) != null) {
            TimonTransmit.android_view_View_post(recyclerView, new b(arrayList));
        }
        LoadMoreAdapter<RecyclerView.ViewHolder> loadMoreAdapter = this.g;
        if (loadMoreAdapter != null) {
            loadMoreAdapter.LLLLJI(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BaseListPresenter<m> baseListPresenter = new BaseListPresenter<>();
        this.f = baseListPresenter;
        if (this.n) {
            i = 1001;
        } else {
            i = 1002;
        }
        baseListPresenter.bindModel(new m(i, this.k));
        BaseListPresenter<m> baseListPresenter2 = this.f;
        if (baseListPresenter2 != null) {
            baseListPresenter2.LJJ(this);
        }
        this.e = new C20227113yU();
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vq4);
        this.j = recyclerView;
        if (recyclerView != null) {
            recyclerView.setVisibility(4);
        }
        RecyclerView recyclerView2 = this.j;
        if (recyclerView2 != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C20227113yU c20227113yU = this.e;
            Intrinsics.checkNotNull(c20227113yU);
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b bVar = new com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b(context, c20227113yU, this.k, this.l, this.f11258m, this.n, new h(this));
            this.d = bVar;
            C20227113yU c20227113yU2 = this.e;
            if (c20227113yU2 != null) {
                Intrinsics.checkNotNull(bVar);
                c20227113yU2.LIZIZ = bVar;
                c20227113yU2.LIZJ = recyclerView2;
                c20227113yU2.LIZLLL = true;
            }
            this.g = LoadMoreAdapter.LLLLIL(this.d, new i(view));
            GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 4);
            this.h = gridLayoutManager;
            recyclerView2.setLayoutManager(gridLayoutManager);
            recyclerView2.setAdapter(this.g);
            recyclerView2.setOnFlingListener(new C1017930cUG(recyclerView2, this));
            GridLayoutManager gridLayoutManager2 = this.h;
            if (gridLayoutManager2 != null) {
                gridLayoutManager2.setSpanSizeLookup(new j(this));
            }
            recyclerView2.addItemDecoration(new k(this, view.getContext()));
        }
        this.o = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12ab, viewGroup, false);
    }

    /* loaded from: classes20.dex */
    public static final class a {
        public static MiniAppLandingPageMoreFragment LIZ(boolean z, int i, String logExtra, HomePageLandingParam homePageLandingParam) {
            Intrinsics.checkNotNullParameter(logExtra, "logExtra");
            MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment = new MiniAppLandingPageMoreFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("from_source", i);
            bundle.putString("log_extra", logExtra);
            bundle.putSerializable("homepage_param_dict", homePageLandingParam);
            bundle.putBoolean("isRecentUsed", z);
            miniAppLandingPageMoreFragment.setArguments(bundle);
            return miniAppLandingPageMoreFragment;
        }
    }
}
