package com.ss.android.ugc.aweme.poi.rate.ui;

import X.AbstractC336600D1j;
import X.C08HP;
import X.C1002310c54;
import X.C20778616Cn;
import X.C20799516Ko;
import X.C21629419e5;
import X.C411310Fxm;
import X.InterfaceC1512505pI;
import X.InterfaceC869940Xxl;
import Y.ACListenerS44S0100000_7;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.jedi.arch.IdentitySubscriber;
import com.bytedance.jedi.arch.JediView;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.arch.ext.list.ListListener;
import com.bytedance.jedi.arch.ext.list.ListMiddleware;
import com.bytedance.jedi.arch.lifecycleAwareLazy;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.rate.adapter.PoiOrderRateAdapter;
import com.ss.android.ugc.aweme.poi.rate.adapter.PoiOrderRateWithVideoViewHolder;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListState;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS457S0000000_42;
import kotlin.jvm.internal.ALambdaS128S0400000_7;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiSpuRateListFragment extends AbstractC336600D1j implements InterfaceC869940Xxl<PoiOrderRateWithVideoViewHolder> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f11743m = 0;
    public String e;
    public String f;
    public String h;
    public String j;
    public PoiOrderRateAdapter k;
    public final lifecycleAwareLazy l;
    public Map<Integer, View> d = new LinkedHashMap();
    public int g = 1;

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/rate/ui/PoiSpuRateListFragment";
    }

    @Override // X.AbstractC336600D1j, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiSpuRateListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public final PoiSpuRateListViewModel uV() {
        return (PoiSpuRateListViewModel) this.l.getValue();
    }

    public PoiSpuRateListFragment() {
        ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42(this, 55);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(PoiSpuRateListViewModel.class);
        ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(orCreateKotlinClass, 486);
        this.l = new lifecycleAwareLazy(this, aLambdaS873S0100000_42, new ALambdaS128S0400000_7(this, aLambdaS873S0100000_42, orCreateKotlinClass, aLambdaS979S0100000_42, 38));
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
    public final void onAnchorEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ != 21) {
            return;
        }
        Aweme aweme = (Aweme) event.LIZIZ;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        JediView.DefaultImpls.withState(this, uV(), new ALambdaS265S0300000_42(aweme, intRef, this, 10));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C08HP.LIZ("PoiSpuRateListFragment");
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.e = arguments.getString("poi_id");
            this.f = arguments.getString("spu_id");
            this.g = arguments.getInt("rate_aweme_type", 1);
            this.h = arguments.getString("previous_page");
            this.j = arguments.getString("supplier_id");
        }
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC869940Xxl
    public final void LJFF(RecyclerView.ViewHolder viewHolder) {
        C411310Fxm c411310Fxm;
        Aweme awemeLIZ;
        MultiTypeViewHolder multiTypeViewHolder = (MultiTypeViewHolder) viewHolder;
        if (multiTypeViewHolder != null && (c411310Fxm = ((C20778616Cn) multiTypeViewHolder.getItem()).LIZ) != null && (awemeLIZ = c411310Fxm.LIZ()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_rate_list");
            eventMapBuilderNewBuilder.appendParam("display", "dual");
            eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZ.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", awemeLIZ.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "rate_video");
            eventMapBuilderNewBuilder.appendParam("product_id", this.f);
            if (!TextUtils.isEmpty(this.h)) {
                eventMapBuilderNewBuilder.appendParam("previous_page", this.h);
            }
            if (!TextUtils.isEmpty(this.j)) {
                eventMapBuilderNewBuilder.appendParam("supplier_id", this.j);
            }
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("client_show", mapBuilder);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        builder.title(R.string.__res_0x7f116952);
        builder.desc(R.string.__res_0x7f1169b3);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS44S0100000_7(this, 76));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.y0f);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS44S0100000_7(this, 75));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("product_id", this.f);
        jSONObject.put("supplier_id", this.j);
        jSONObject.put("previous_page", this.h);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        PoiOrderRateAdapter poiOrderRateAdapter = new PoiOrderRateAdapter(this, (RecyclerView) _$_findCachedViewById(R.id.trt), uV().d, this, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        poiOrderRateAdapter.o = new InterfaceC1512505pI() { // from class: X.16KS
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                this.a.uV().d.loadMore();
            }
        };
        poiOrderRateAdapter.LLLLLJIL(R.string.__res_0x7f11226e);
        this.k = poiOrderRateAdapter;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.trt);
        recyclerView.setLayoutManager(new WrapGridLayoutManager(recyclerView.getContext(), 2));
        recyclerView.setHasFixedSize(true);
        PoiOrderRateAdapter poiOrderRateAdapter2 = this.k;
        PoiOrderRateAdapter poiOrderRateAdapter3 = null;
        if (poiOrderRateAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("poiOrderRateAdapter");
            poiOrderRateAdapter2 = null;
        }
        recyclerView.setAdapter(poiOrderRateAdapter2);
        ListMiddleware<PoiSpuRateListState, C20778616Cn, C20799516Ko> listMiddleware = uV().d;
        PoiOrderRateAdapter poiOrderRateAdapter4 = this.k;
        if (poiOrderRateAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("poiOrderRateAdapter");
        } else {
            poiOrderRateAdapter3 = poiOrderRateAdapter4;
        }
        boolean uniqueOnlyGlobal = JediView.DefaultImpls.getUniqueOnlyGlobal(this);
        final ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 431);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42(this, 51);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_422 = new ALambdaS979S0100000_42(this, 52);
        ListListener<C20778616Cn, IdentitySubscriber> listListener = new ListListener<C20778616Cn, IdentitySubscriber>(aLambdaS926S0100000_42, aLambdaS979S0100000_42, aLambdaS979S0100000_422) { // from class: X.16KR
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends C20778616Cn>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends C20778616Cn>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS926S0100000_42;
                this.LIZIZ = aLambdaS979S0100000_42;
                this.LIZJ = aLambdaS979S0100000_422;
            }
        };
        final ALambdaS926S0100000_42 aLambdaS926S0100000_422 = new ALambdaS926S0100000_42(this, 432);
        final ALambdaS979S0100000_42 aLambdaS979S0100000_423 = new ALambdaS979S0100000_42(this, 53);
        final AFLambdaS457S0000000_42 aFLambdaS457S0000000_42 = AFLambdaS457S0000000_42.get$arr$(22);
        listMiddleware.subscribe(this, poiOrderRateAdapter3, false, uniqueOnlyGlobal, listListener, new ListListener<C20778616Cn, IdentitySubscriber>(aLambdaS926S0100000_422, aLambdaS979S0100000_423, aFLambdaS457S0000000_42) { // from class: X.16KQ
            public final Function1<IdentitySubscriber, Unit> LIZ;
            public final Function2<IdentitySubscriber, Throwable, Unit> LIZIZ;
            public final Function2<IdentitySubscriber, List<? extends C20778616Cn>, Unit> LIZJ;

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, Throwable, Unit> getOnError() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function1<IdentitySubscriber, Unit> getOnLoading() {
                return this.LIZ;
            }

            @Override // com.bytedance.jedi.arch.ext.list.ListListener
            public final Function2<IdentitySubscriber, List<? extends C20778616Cn>, Unit> getOnSuccess() {
                return this.LIZJ;
            }

            {
                this.LIZ = aLambdaS926S0100000_422;
                this.LIZIZ = aLambdaS979S0100000_423;
                this.LIZJ = aFLambdaS457S0000000_42;
            }
        }, new ALambdaS979S0100000_42(this, 54), null, null, null);
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) _$_findCachedViewById(R.id.trt)).getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.16KP
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                if (i < 0) {
                    return 2;
                }
                PoiOrderRateAdapter poiOrderRateAdapter5 = this.LIZ.k;
                if (poiOrderRateAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("poiOrderRateAdapter");
                    poiOrderRateAdapter5 = null;
                }
                if (i >= poiOrderRateAdapter5.getBasicItemCount()) {
                    return 2;
                }
                PoiOrderRateAdapter poiOrderRateAdapter6 = this.LIZ.k;
                if (poiOrderRateAdapter6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("poiOrderRateAdapter");
                    poiOrderRateAdapter6 = null;
                }
                C20778616Cn c20778616Cn = (C20778616Cn) DiffableAdapter.DefaultImpls.getItem$default(poiOrderRateAdapter6, i, false, 2, null);
                if (c20778616Cn == null || c20778616Cn.LIZJ != 0) {
                    return 2;
                }
                return 1;
            }
        });
        uV().d.refresh();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28fc, viewGroup, false);
    }
}
