package com.ss.android.ugc.aweme.teen.search.fragment;

import X.C03B7;
import X.C09GY;
import X.C0XUE;
import X.C1295300jhd;
import X.C1310130k5Y;
import X.C1310450k64;
import X.C1315180kDh;
import X.C23598096j;
import X.C512670Jws;
import X.InterfaceC1017920cUF;
import X.InterfaceC1067450dm8;
import X.InterfaceC1311010k6y;
import X.InterfaceC1512505pI;
import Y.ACListenerS65S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralFeedOpenHelper;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.aweme.teen.search.general.player.GeneralSearchNetworkCheckHelper;
import com.ss.android.ugc.aweme.teen.search.general.quick.container.TeenGeneralSearchModule;
import com.ss.android.ugc.aweme.teen.search.general.recyclerview.GeneralFeedRecyclerViewHelper;
import com.ss.android.ugc.aweme.teen.search.viewmodel.TeenSearchViewModel;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class TeenSearchResultGeneralFragment extends TeenAmeBaseFragment implements InterfaceC1067450dm8, InterfaceC1311010k6y {
    public static final /* synthetic */ int q = 0;
    public Map<Integer, View> g = new LinkedHashMap();
    public final Lazy h = UiExtKt.LJJI(new ALambdaS858S0100000_27(this, 228));
    public final Lazy j = UiExtKt.LJJI(new ALambdaS843S0100000_12(this, 333));
    public final Lazy k = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 903));
    public final Lazy l = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 901));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13007m = UiExtKt.LJJI(new ALambdaS858S0100000_27(this, 229));
    public final Lazy n = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 902));
    public final Lazy o = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(634));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 900));

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/search/fragment/TeenSearchResultGeneralFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenSearchResultGeneralFragment";
    }

    @Override // X.InterfaceC1311010k6y
    public final String getSubScene() {
        return "MixList";
    }

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    public final TeenSearchGeneralViewModel AV() {
        return (TeenSearchGeneralViewModel) this.h.getValue();
    }

    public final TeenSearchViewModel BV() {
        return (TeenSearchViewModel) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    public final C1310130k5Y zV() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.jxb);
        if (recyclerView != null) {
            adapter = recyclerView.getAdapter();
        } else {
            adapter = null;
        }
        if (!(adapter instanceof C1310130k5Y)) {
            return null;
        }
        return (C1310130k5Y) adapter;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public final void initActions() {
        MutableLiveData mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        vV(new ALambdaS912S0100000_28(this, 576));
        TeenSearchViewModel teenSearchViewModelBV = BV();
        Serializable map = null;
        if (teenSearchViewModelBV != null) {
            mutableLiveData = teenSearchViewModelBV.g;
        } else {
            mutableLiveData = null;
        }
        C0XUE.LIZ(this, mutableLiveData, new ALambdaS912S0100000_28(this, 577));
        TeenSearchGeneralViewModel teenSearchGeneralViewModelAV = AV();
        if (teenSearchGeneralViewModelAV != null) {
            LiveData liveData = teenSearchGeneralViewModelAV.a;
            Bundle arguments = getArguments();
            if (arguments != null) {
                map = arguments.getSerializable("mob_map");
            }
            if (!(map instanceof HashMap) || map == null) {
                map = new HashMap();
            }
            liveData.setValue(map);
            C0XUE.LIZ(this, teenSearchGeneralViewModelAV.r, new ALambdaS912S0100000_28(this, 580));
            C0XUE.LIZ(this, teenSearchGeneralViewModelAV.l, new ALambdaS912S0100000_28(this, 581));
            teenSearchGeneralViewModelAV.n.observe(getViewLifecycleOwner(), new C512670Jws(new ALambdaS912S0100000_28(this, 582)));
        }
        TeenSearchGeneralFeedOpenHelper teenSearchGeneralFeedOpenHelper = (TeenSearchGeneralFeedOpenHelper) this.l.getValue();
        if (teenSearchGeneralFeedOpenHelper != null) {
            teenSearchGeneralFeedOpenHelper.LJI();
        }
        TeenSearchViewModel teenSearchViewModelBV2 = BV();
        if (teenSearchViewModelBV2 != null && (mutableLiveData3 = teenSearchViewModelBV2.e) != null) {
            mutableLiveData3.observe(this, new C512670Jws(new ALambdaS912S0100000_28(this, 578)));
        }
        TeenSearchViewModel teenSearchViewModelBV3 = BV();
        if (teenSearchViewModelBV3 != null && (mutableLiveData2 = teenSearchViewModelBV3.d) != null) {
            mutableLiveData2.observe(this, new C512670Jws(new ALambdaS912S0100000_28(this, 579)));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        getLifecycle().addObserver(new GeneralSearchNetworkCheckHelper(context, this));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        String str;
        String str2;
        String strAl1;
        MutableLiveData<HashMap<String, String>> mutableLiveData;
        HashMap<String, String> value;
        Intrinsics.checkNotNullParameter(params, "params");
        TeenSearchGeneralViewModel teenSearchGeneralViewModelAV = AV();
        String strBl1 = null;
        if (teenSearchGeneralViewModelAV != null && (mutableLiveData = teenSearchGeneralViewModelAV.a) != null && (value = mutableLiveData.getValue()) != null) {
            str = value.get("enter_from");
        } else {
            str = null;
        }
        params.LIZJ(str, "previous_page", false, "default");
        params.LIZJ("general_search", "enter_from", false, "default");
        TeenSearchGeneralViewModel teenSearchGeneralViewModelAV2 = AV();
        if (teenSearchGeneralViewModelAV2 != null) {
            str2 = teenSearchGeneralViewModelAV2.i;
        } else {
            str2 = null;
        }
        params.LIZJ(str2, "search_id", false, "default");
        TeenSearchGeneralViewModel teenSearchGeneralViewModelAV3 = AV();
        if (teenSearchGeneralViewModelAV3 != null) {
            strAl1 = teenSearchGeneralViewModelAV3.al1();
        } else {
            strAl1 = null;
        }
        params.LIZJ(strAl1, "search_keyword", false, "default");
        TeenSearchGeneralViewModel teenSearchGeneralViewModelAV4 = AV();
        if (teenSearchGeneralViewModelAV4 != null) {
            strBl1 = teenSearchGeneralViewModelAV4.bl1();
        }
        params.LIZJ(strBl1, "search_method", false, "default");
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public final void initViews(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyViewStatus(((DmtDefaultStatus.Builder) this.p.getValue()).build());
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS65S0100000_28(this, 87));
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.jxc);
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        NestedScrollingRecyclerView nestedScrollingRecyclerView = (NestedScrollingRecyclerView) _$_findCachedViewById(R.id.jxb);
        if (nestedScrollingRecyclerView != null) {
            nestedScrollingRecyclerView.setLayoutManager(new LinearLayoutManager(nestedScrollingRecyclerView.getContext()));
            ((GeneralFeedRecyclerViewHelper) this.o.getValue()).LIZIZ(nestedScrollingRecyclerView, (C1310450k64) this.k.getValue(), AFLambdaS326S0000000_28.get$arr$(635));
            C1310130k5Y c1310130k5YZV = zV();
            if (c1310130k5YZV != null) {
                c1310130k5YZV.o = new InterfaceC1512505pI() { // from class: X.0k63
                    @Override // X.InterfaceC1512505pI
                    public final void loadMore() {
                        TeenSearchGeneralViewModel teenSearchGeneralViewModelAV = this.a.AV();
                        if (teenSearchGeneralViewModelAV != null) {
                            teenSearchGeneralViewModelAV.q = teenSearchGeneralViewModelAV.u;
                            teenSearchGeneralViewModelAV.cl1();
                        }
                    }
                };
            }
            C1315180kDh.LIZ(nestedScrollingRecyclerView, new InterfaceC1017920cUF() { // from class: X.0k5y
                @Override // X.InterfaceC1017920cUF
                public final boolean hasMore() {
                    TeenSearchGeneralViewModel teenSearchGeneralViewModelAV = this.a.AV();
                    if (teenSearchGeneralViewModelAV != null) {
                        return teenSearchGeneralViewModelAV.e;
                    }
                    return false;
                }

                @Override // X.InterfaceC1017920cUF
                public final void preload() {
                    TeenSearchGeneralViewModel teenSearchGeneralViewModelAV = this.a.AV();
                    if (teenSearchGeneralViewModelAV != null) {
                        teenSearchGeneralViewModelAV.q = teenSearchGeneralViewModelAV.u;
                        teenSearchGeneralViewModelAV.cl1();
                    }
                }

                @Override // X.InterfaceC1017920cUF
                public final void handleHasMore(boolean z) {
                    C1310130k5Y c1310130k5YZV2 = this.a.zV();
                    if (c1310130k5YZV2 != null) {
                        c1310130k5YZV2.LLLLLLLLLL();
                    }
                }
            });
            nestedScrollingRecyclerView.setHasFixedSize(true);
            nestedScrollingRecyclerView.setItemAnimator(null);
            if (C1295300jhd.LIZ()) {
                NestedScrollingRecyclerView nestedScrollingRecyclerView2 = (NestedScrollingRecyclerView) _$_findCachedViewById(R.id.jxb);
                if (nestedScrollingRecyclerView2 != null) {
                    TimonTransmit.android_view_View_post(nestedScrollingRecyclerView2, new C09GY(nestedScrollingRecyclerView2));
                }
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    View viewFindViewById = activity.findViewById(R.id.jxb);
                    if (viewFindViewById != null) {
                        viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f060007));
                    }
                    ScrollSwitchViewModel.Companion.get(activity).getScreenOrientation().observe(activity, new C512670Jws(new ALambdaS912S0100000_28(this, 583)));
                }
            }
        }
        C23598096j.LIZ(this, new TeenGeneralSearchModule());
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36f1, viewGroup, false);
    }
}
