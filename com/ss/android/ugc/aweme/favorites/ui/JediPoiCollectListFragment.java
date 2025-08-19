package com.ss.android.ugc.aweme.favorites.ui;

import X.AbstractC336600D1j;
import X.C05PK;
import X.C1020003s3;
import X.C20744015zf;
import X.C20786816Fr;
import X.C20799016Kj;
import X.C2224408gp;
import X.C2258008mF;
import X.InterfaceC1512505pI;
import Y.ACListenerS29S1100000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.adapter.PoiCollectListAdapter;
import com.ss.android.ugc.aweme.favorites.model.PoiCollectListState;
import com.ss.android.ugc.aweme.favorites.model.PoiCollectListViewModel;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public final class JediPoiCollectListFragment extends AbstractC336600D1j {
    public Map<Integer, View> d = new LinkedHashMap();
    public final lifecycleAwareLazy e;
    public PoiCollectListAdapter f;

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/JediPoiCollectListFragment";
    }

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "JediPoiCollectListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public final PoiCollectListViewModel uV() {
        return (PoiCollectListViewModel) this.e.getValue();
    }

    public JediPoiCollectListFragment() {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PoiCollectListViewModel.class);
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(orCreateKotlinClass, 194);
        this.e = new lifecycleAwareLazy(this, aLambdaS873S0100000_42, new ALambdaS163S0400000_46(this, aLambdaS873S0100000_42, orCreateKotlinClass, AFLambdaS457S0000000_42.get$arr$(17), 5));
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && getActivity() != null) {
            PoiCollectListViewModel poiCollectListViewModelUV = uV();
            if (!poiCollectListViewModelUV.b && !poiCollectListViewModelUV.c) {
                poiCollectListViewModelUV.d.refresh();
                poiCollectListViewModelUV.c = true;
            }
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe
    public final void onEvent(C20744015zf event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiCollectListAdapter poiCollectListAdapter = this.f;
        if (poiCollectListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            poiCollectListAdapter = null;
        }
        ArrayList arrayList = new ArrayList();
        poiCollectListAdapter.getClass();
        DiffableAdapter.DefaultImpls.submitList(poiCollectListAdapter, arrayList);
        PoiCollectListViewModel poiCollectListViewModelUV = uV();
        C20799016Kj c20799016Kj = poiCollectListViewModelUV.a;
        ((ArrayList) c20799016Kj.b).clear();
        c20799016Kj.c = 0;
        poiCollectListViewModelUV.d.refresh();
    }

    @Subscribe
    public final void onEvent(C20786816Fr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PoiCollectListAdapter poiCollectListAdapter = this.f;
        if (poiCollectListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            poiCollectListAdapter = null;
        }
        ArrayList arrayList = new ArrayList();
        poiCollectListAdapter.getClass();
        DiffableAdapter.DefaultImpls.submitList(poiCollectListAdapter, arrayList);
        PoiCollectListViewModel poiCollectListViewModelUV = uV();
        C20799016Kj c20799016Kj = poiCollectListViewModelUV.a;
        ((ArrayList) c20799016Kj.b).clear();
        c20799016Kj.c = 0;
        poiCollectListViewModelUV.d.refresh();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String stringExtra;
        String string;
        String string2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = new PoiCollectListAdapter(this, uV().d);
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            C2224408gp c2224408gp = (C2224408gp) ViewModelProviders.of(activity2).get(C2224408gp.class);
            c2224408gp.getClass();
            c2224408gp.a = stringExtra;
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.d6f);
        recyclerView.setOverScrollMode(2);
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05V3
            public final int a = 1;

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                outRect.bottom = this.a;
            }
        });
        PoiCollectListAdapter poiCollectListAdapter = this.f;
        PoiCollectListAdapter poiCollectListAdapter2 = null;
        if (poiCollectListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            poiCollectListAdapter = null;
        }
        recyclerView.setAdapter(poiCollectListAdapter);
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(getContext(), new ACListenerS40S0100000_2(this, 2019));
        DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
        builder.useDefaultLoadingView();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3337, (ViewGroup) null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("schema", "");
        } else {
            string = null;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("schema_text", "");
        } else {
            string2 = null;
        }
        if (!C1020003s3.LIZIZ(string) && !C1020003s3.LIZIZ(string2)) {
            if (viewInflate != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xwn);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (textView != null) {
                textView.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS29S1100000_2(this, string, 20));
                textView.setText(string2);
            }
        }
        Intrinsics.checkNotNull(viewInflate);
        builder.setEmptyView(viewInflate);
        builder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(builder);
        ListMiddleware<PoiCollectListState, C05PK, Payload> listMiddleware = uV().d;
        PoiCollectListAdapter poiCollectListAdapter3 = this.f;
        if (poiCollectListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            poiCollectListAdapter3 = null;
        }
        final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 219);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42(this, 38);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_422 = new ALambdaS979S0100000_42(this, 39);
        ListListener<C05PK, IdentitySubscriber> listListener = new ListListener<C05PK, IdentitySubscriber>(aLambdaS926S0100000_42, aLambdaS979S0100000_42, aLambdaS979S0100000_422) { // from class: X.16Kg
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends C05PK>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends C05PK>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS926S0100000_42;
                this.LIZIZ = aLambdaS979S0100000_42;
                this.LIZJ = aLambdaS979S0100000_422;
            }
        };
        final ALambdaS926S0100000_42 aLambdaS926S0100000_422 = new ALambdaS926S0100000_42(this, 221);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_423 = new ALambdaS979S0100000_42(this, 40);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_424 = new ALambdaS979S0100000_42(this, 41);
        listMiddleware.subscribe(this, poiCollectListAdapter3, false, getUniqueOnlyGlobal(), listListener, new ListListener<C05PK, IdentitySubscriber>(aLambdaS926S0100000_422, aLambdaS979S0100000_423, aLambdaS979S0100000_424) { // from class: X.16Kd
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends C05PK>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends C05PK>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS926S0100000_422;
                this.LIZIZ = aLambdaS979S0100000_423;
                this.LIZJ = aLambdaS979S0100000_424;
            }
        }, new ALambdaS979S0100000_42(this, 42), null, null, null);
        PoiCollectListAdapter poiCollectListAdapter4 = this.f;
        if (poiCollectListAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            poiCollectListAdapter2 = poiCollectListAdapter4;
        }
        poiCollectListAdapter2.o = new InterfaceC1512505pI() { // from class: com.ss.android.ugc.aweme.favorites.ui.JediPoiCollectListFragment$initEvent$8
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                JediPoiCollectListFragment jediPoiCollectListFragment = this.a;
                PoiCollectListViewModel poiCollectListViewModelUV = jediPoiCollectListFragment.uV();
                ALambdaS926S0100000_42 aLambdaS926S0100000_423 = new ALambdaS926S0100000_42(this.a, 223);
                jediPoiCollectListFragment.getClass();
                JediView.DefaultImpls.withState(jediPoiCollectListFragment, poiCollectListViewModelUV, aLambdaS926S0100000_423);
            }
        };
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d32bf, viewGroup, false);
    }
}
