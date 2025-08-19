package com.ss.android.ugc.aweme.lvideo.filter;

import X.C09HJ;
import X.C09LK;
import X.C09LP;
import X.C15WW;
import X.C1697090u9g;
import X.C19404910pA;
import X.C19405010pB;
import X.C19862812gp;
import X.C19863012gr;
import X.C1G07;
import X.C1G0B;
import X.C853520XTn;
import X.InterfaceC880270YYk;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.analysis.AnalysisProvider;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterFragment;
import com.ss.android.ugc.aweme.lvideo.filter.viewbinder.CardEventType;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.lvideo.theater.utils.TrackUtils;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.AlbumInfoStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.flow.FlowKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public final class TheaterFilterFragment extends Fragment implements SceneInterface {
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C09HJ.class), new ALambdaS845S0100000_14(new ALambdaS836S0100000_5(this, 20), (Function0<Unit>) 920), null);
    public Observer<BreakPointUpdate> e;
    public int f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11133m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/lvideo/filter/TheaterFilterFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TheaterFilterFragment";
    }

    public final String uV() {
        return (String) this.h.getValue();
    }

    public final int vV() {
        return ((Number) this.l.getValue()).intValue();
    }

    public final C09HJ wV() {
        return (C09HJ) this.d.getValue();
    }

    public final TheaterFilterViewModel xV() {
        return (TheaterFilterViewModel) this.o.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ((InterfaceC880270YYk) this.n.getValue()).gD();
        ((OScrollStateHelper) this.q.getValue()).LJIILIIL();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.e;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        super.onDestroyView();
        ((LinkedHashMap) this.c).clear();
    }

    public TheaterFilterFragment() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        this.f = DuxWindowAdaptManager.LJI(null).LIZJ;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 483));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 484));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 328));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 327));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 486));
        this.f11133m = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(765));
        this.n = LVTServiceImpl.LJJI().LJIIZILJ(this);
        this.o = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(TheaterFilterViewModel.class), new ALambdaS845S0100000_14(new ALambdaS836S0100000_5(this, 21), (Function0<Unit>) 921), null);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 485));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 499));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.12gp, X.12gr, java.lang.Object] */
    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        final String string;
        String string2;
        super.onCreate(bundle);
        C1G0B c1g0b = new C1G0B();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("filter_page_id")) == null) {
            string = "";
        }
        if (arguments == null || (string2 = arguments.getString("from_page")) == null) {
            string2 = "lvideo_page";
        }
        ?? r2 = new C19862812gp<C19863012gr>(string) { // from class: X.12gr
            @Override // X.C19862812gp
            public final void LIZIZ() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, LJ(Scene.SCENE_SERVICE));
                jSONObject.put("is_success", LJ("is_success"));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("total_cost", LJ("total_cost"));
                jSONObject2.put("ui_duration", LJ("ui_duration"));
                jSONObject2.put("net_duration", LJ("net_duration"));
                jSONObject2.put("net_filter_duration", LJ("net_filter_duration"));
                jSONObject2.put("net_filter_list_duration", LJ("net_filter_list_duration"));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("from_page", LJ("from_page"));
                jSONObject3.put("filter_page_id", LJ("filter_page_id"));
                ApmAgent.monitorEvent("lvideo_page_monitor", jSONObject, jSONObject2, jSONObject3);
                super.LIZIZ();
            }

            {
                Intrinsics.checkNotNullParameter(string, "id");
            }
        };
        r2.LIZ(string, "filter_page_id");
        r2.LIZ("theater_filter", Scene.SCENE_SERVICE);
        Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
        r2.LIZ(string2, "from_page");
        Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.ml.video.performance.BaseLVideoEvent");
        c1g0b.a = r2;
        r2.LIZJ = System.currentTimeMillis();
        getLifecycle().addObserver(c1g0b);
        wV().Zk1(getArguments());
    }

    public final void onCardEvent(CardEventType type, C09LK model) {
        String str;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LIZ.resourceType == 1) {
            str = "mini_program";
        } else {
            str = "long_video";
        }
        int i = C09LP.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                String str2 = (String) this.k.getValue();
                String json = GsonUtil.toJson(model.LIZIZ);
                xV().getClass();
                String strUV = uV();
                AlbumInfoStruct albumInfoStruct = model.LIZ;
                String str3 = albumInfoStruct.awemeId;
                int i2 = albumInfoStruct.groupSource;
                String str4 = albumInfoStruct.albumId;
                int i3 = albumInfoStruct.label;
                TrackUtils.LJIIJ(null, str2, "lvideo_filter_page", strUV, null, true, str3, Integer.valueOf(i2), null, str4, null, Integer.valueOf(i3), json, wV().a, null, null, wV().b, wV().c, wV().d, wV().e, model.LIZ.payInfo, null, str, 4295216);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        String str5 = (String) this.k.getValue();
        String json2 = GsonUtil.toJson(model.LIZIZ);
        xV().getClass();
        String strUV2 = uV();
        AlbumInfoStruct albumInfoStruct2 = model.LIZ;
        String str6 = albumInfoStruct2.awemeId;
        int i4 = albumInfoStruct2.groupSource;
        String str7 = albumInfoStruct2.albumId;
        int i5 = albumInfoStruct2.label;
        Set<Map.Entry<String, C15WW>> setEntrySet = xV().a.LIZLLL.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((C15WW) ((Map.Entry) it.next()).getValue()).LIZJ());
        }
        Iterator it2 = arrayList.iterator();
        String strRelease = "";
        int i6 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str8 = (String) next;
            if (i6 == 0) {
                sb = StringBuilderCache.get();
                sb.append(strRelease);
            } else {
                sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(',');
            }
            sb.append(str8);
            strRelease = StringBuilderCache.release(sb);
            i6 = i7;
        }
        String str9 = strRelease;
        TrackUtils.LJIIIZ(null, str5, "lvideo_filter_page", strUV2, null, str9, null, null, true, str6, Integer.valueOf(i4), null, str7, null, Integer.valueOf(i5), json2, null, null, model.LIZ.payInfo, str, 207056);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C853520XTn.LJIIIZ(fragmentActivityRequireActivity, !C19404910pA.LIZ(getContext()));
        final RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(C19405010pB.LIZIZ(contextRequireContext), 3);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.09LT
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                if (!(((ListAdapter) this.LIZ.p.getValue()).getCurrentList().get(i) instanceof C09LM) && !(((ListAdapter) this.LIZ.p.getValue()).getCurrentList().get(i) instanceof C09LL)) {
                    return 1;
                }
                return 3;
            }
        });
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter((RecyclerView.Adapter) this.p.getValue());
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05RZ
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                float f = 8;
                outRect.left = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                outRect.top = 0;
                outRect.bottom = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                outRect.right = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        });
        IPadUIService.Companion companion = IPadUIService.LIZ;
        if (companion.getInstance().LIZ()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            BreakPointConfig breakPointConfig = new BreakPointConfig((Fragment) this);
            breakPointConfig.setOrientation(3);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.09Le
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    TheaterFilterFragment theaterFilterFragment = this.a;
                    int i = theaterFilterFragment.f;
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    if (i != DuxWindowAdaptManager.LJI(null).LIZJ) {
                        theaterFilterFragment.f = DuxWindowAdaptManager.LJI(null).LIZJ;
                        RecyclerView recyclerView2 = (RecyclerView) theaterFilterFragment._$_findCachedViewById(R.id.recycler_view);
                        if (recyclerView2 != null) {
                            IPadUIService.LIZ.getInstance().LJIILL(recyclerView2, true);
                        }
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            this.e = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
            RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.recycler_view);
            if (recyclerView2 != null) {
                companion.getInstance().LJIILL(recyclerView2, false);
            }
        }
        if (ViewCompat.isAttachedToWindow(recyclerView)) {
            ((OScrollStateHelper) this.q.getValue()).LIZJ(recyclerView);
        } else {
            recyclerView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0WlC
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view2) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view2) {
                    recyclerView.removeOnAttachStateChangeListener(this);
                    ((OScrollStateHelper) this.q.getValue()).LIZJ(recyclerView);
                }
            });
        }
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(C19405010pB.LIZIZ(contextRequireContext2));
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 409));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ((CoordinatorLayout) _$_findCachedViewById(R.id.p_0_res_0x7f0a6c30)).requestDisallowInterceptTouchEvent(true);
        AnalysisStayTimeFragmentComponent analysisStayTimeFragmentComponent = new AnalysisStayTimeFragmentComponent(this, true, false, (AnalysisProvider) this.f11133m.getValue());
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        mapCreateMapBuilder.put("enter_from", "lvideo_filter_page");
        mapCreateMapBuilder.put("previous_page", uV());
        analysisStayTimeFragmentComponent.f = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "lvideo_filter_page");
        eventMapBuilderNewBuilder.appendParam("previous_page", uV());
        eventMapBuilderNewBuilder.appendParam("tab_name", (String) this.j.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_filter_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterFragment", "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterFragment", "initPageTracker", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "lvideo_filter_page");
        eventMapBuilderNewBuilder2.appendParam("previous_page", uV());
        Map<String, String> mapLJII = C1697090u9g.LJII("lvideo_filter_page", "enter_lvideo_page", null, null, null, Boolean.FALSE);
        if (mapLJII != null) {
            for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                eventMapBuilderNewBuilder2.appendParam(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_lvideo_page", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterFragment", "com.ss.android.ugc.aweme.lvideo.filter.TheaterFilterFragment", "onEnterFilterPageEvent", "()V", "0");
        TheaterFilterViewModel theaterFilterViewModelXV = xV();
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(theaterFilterViewModelXV.c, new TheaterFilterFragment$observeUIState$1$1(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(theaterFilterViewModelXV.d, new TheaterFilterFragment$observeUIState$1$2(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(theaterFilterViewModelXV.e, new TheaterFilterFragment$observeUIState$1$3(this, null)), LifecycleOwnerKt.getLifecycleScope(this));
        xV().Yk1(vV(), (String) this.g.getValue());
        ((InterfaceC880270YYk) this.n.getValue()).f00(MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "lvideo_filter_page"), TuplesKt.to("previous_page", uV()), TuplesKt.to("is_landscape_status", "0")));
        ((InterfaceC880270YYk) this.n.getValue()).vT();
        EventBusWrapper.post(new C1G07("page_ui_end"));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup != null) {
            return C19405010pB.LIZJ(R.layout.__res_0x7f0d236b, viewGroup);
        }
        return null;
    }
}
