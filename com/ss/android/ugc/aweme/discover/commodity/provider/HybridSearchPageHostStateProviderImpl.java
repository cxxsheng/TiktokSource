package com.ss.android.ugc.aweme.discover.commodity.provider;

import X.C03JZ;
import X.C0Z8X;
import X.C1178380gf3;
import X.C1182980gmT;
import X.C1183050gma;
import X.C877770YOu;
import X.InterfaceC1174790gZG;
import X.InterfaceC1174800gZH;
import X.InterfaceC1175240gZz;
import X.InterfaceC1178390gf4;
import X.InterfaceC1181750gkU;
import X.InterfaceC1181790gkY;
import X.InterfaceC1181990gks;
import X.InterfaceC1182210glE;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.api.AddressComponent;
import com.ss.android.ugc.aweme.discover.commodity.util.ICommodityTabScrollListener;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.tab.SearchCommodityTabResponse;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class HybridSearchPageHostStateProviderImpl implements InterfaceC1181990gks {
    public final SearchResultFragment LIZ;
    public final Lazy LIZIZ;

    @Override // X.InterfaceC1181990gks
    public final void LIZ() {
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1174800gZH LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final void LJ() {
    }

    @Override // X.InterfaceC1181990gks
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC1181990gks
    public final boolean LJIILIIL() {
        return false;
    }

    @Override // X.InterfaceC1181990gks
    public final int[] LJIILLIIL() {
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1182210glE LJIJ() {
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final LiveData<String> LJIJI() {
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final void LJIJJ(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1181790gkY LJIJJLI() {
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final void LJIL(AddressComponent addressComponent) {
    }

    @Override // X.InterfaceC1181990gks
    public final void LJJ(boolean z) {
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1175240gZz LJII() {
        final SearchResultFragment searchResultFragment = this.LIZ;
        return new InterfaceC1175240gZz(searchResultFragment) { // from class: X.0gZq
            public final SearchResultFragment LIZ;

            @Override // X.InterfaceC1175240gZz
            public final LiveData<Boolean> LIZ() {
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final void Oc() {
            }

            @Override // X.InterfaceC1175240gZz
            public final void Pc(List<? extends TabFeedModel> tabFromServer, SearchCommodityTabResponse searchCommodityTabResponse) {
                Intrinsics.checkNotNullParameter(tabFromServer, "tabFromServer");
                Intrinsics.checkNotNullParameter(searchCommodityTabResponse, "searchCommodityTabResponse");
            }

            @Override // X.InterfaceC1175240gZz
            public final void Qc(boolean z) {
            }

            @Override // X.InterfaceC1175240gZz
            public final void Te(int i) {
            }

            @Override // X.InterfaceC1175240gZz
            public final void Uc(boolean z) {
            }

            @Override // X.InterfaceC1175240gZz
            public final C0ZJ9 Tc() {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    return C1163990gHq.LIZ(activity);
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final String D9() {
                NextLiveData<String> nextLiveData;
                SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModelLIZIZ = LIZIZ();
                if (searchUpdateDynamicTabViewModelLIZIZ != null && (nextLiveData = searchUpdateDynamicTabViewModelLIZIZ.c) != null) {
                    return nextLiveData.getValue();
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final String Kc() {
                NextLiveData<String> nextLiveData;
                SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModelLIZIZ = LIZIZ();
                if (searchUpdateDynamicTabViewModelLIZIZ != null && (nextLiveData = searchUpdateDynamicTabViewModelLIZIZ.b) != null) {
                    return nextLiveData.getValue();
                }
                return null;
            }

            public final SearchUpdateDynamicTabViewModel LIZIZ() {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    return (SearchUpdateDynamicTabViewModel) ViewModelProviders.of(activity).get(SearchUpdateDynamicTabViewModel.class);
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final Integer LJJIJIIJIL() {
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                if (iSearchCommonMobParamProviderLIZ != null) {
                    return Integer.valueOf(iSearchCommonMobParamProviderLIZ.LJJIJIIJIL());
                }
                return null;
            }

            @Override // X.InterfaceC1175240gZz
            public final String Lc() {
                C0ZDW c0zdwLIZ;
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null || (c0zdwLIZ = C888640Ymp.LIZ(activity)) == null) {
                    return null;
                }
                return c0zdwLIZ.a;
            }

            @Override // X.InterfaceC1175240gZz
            public final List<TabFeedModel> Rc() {
                NextLiveData<List<TabFeedModel>> nextLiveData;
                SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModelLIZIZ = LIZIZ();
                if (searchUpdateDynamicTabViewModelLIZIZ != null && (nextLiveData = searchUpdateDynamicTabViewModelLIZIZ.a) != null) {
                    return nextLiveData.getValue();
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(searchResultFragment, "searchFragment");
                this.LIZ = searchResultFragment;
            }

            @Override // X.InterfaceC1175240gZz
            public final TabFeedModel Nc(int i) {
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    return C1163990gHq.LIZ(activity).al1(i);
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
            @Override // X.InterfaceC1175240gZz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Boolean Mc(java.lang.String r3) {
                /*
                    r2 = this;
                    java.lang.String r0 = "tabType"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    com.ss.android.ugc.aweme.discover.ui.SearchResultFragment r0 = r2.LIZ
                    androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                    if (r0 == 0) goto L27
                    androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
                    java.lang.Class<X.0ZCB> r0 = X.C0ZCB.class
                    androidx.lifecycle.ViewModel r0 = r1.get(r0)
                    X.0ZCB r0 = (X.C0ZCB) r0
                    if (r0 == 0) goto L27
                    boolean r1 = r0.Yk1(r3)
                    r0 = 1
                    if (r1 != r0) goto L27
                L22:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    return r0
                L27:
                    r0 = 0
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1175150gZq.Mc(java.lang.String):java.lang.Boolean");
            }

            @Override // X.InterfaceC1175240gZz
            public final void Sc(String str, boolean z) {
                C0ZCB c0zcb;
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null && (c0zcb = (C0ZCB) ViewModelProviders.of(activity).get(C0ZCB.class)) != null) {
                    c0zcb.Zk1(str, z);
                }
            }
        };
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1181750gkU LJIIIIZZ() {
        final SearchResultFragment searchResultFragment = this.LIZ;
        return new InterfaceC1181750gkU(searchResultFragment) { // from class: X.0gVE
            public final SearchResultFragment LIZ;

            @Override // X.InterfaceC1181750gkU
            public final void LIZ() {
            }

            @Override // X.InterfaceC1181750gkU
            public final void LIZLLL() {
                C1176270gbe.LJIIJ = true;
            }

            @Override // X.InterfaceC1181750gkU
            public final boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC1181750gkU
            public final int LJII() {
                return C1176270gbe.LJIIL;
            }

            @Override // X.InterfaceC1181750gkU
            public final void LIZJ(int i) {
                C1176270gbe.LJIIL = i;
            }

            @Override // X.InterfaceC1181750gkU
            public final void LJFF(int i) {
                C1176270gbe.LJIIL = i;
            }

            @Override // X.InterfaceC1181750gkU
            public final void LJI(String searchId) {
                Intrinsics.checkNotNullParameter(searchId, "searchId");
                C1176270gbe.LJIILL = searchId;
            }

            {
                Intrinsics.checkNotNullParameter(searchResultFragment, "searchFragment");
                this.LIZ = searchResultFragment;
            }

            @Override // X.InterfaceC1181750gkU
            public final void LIZIZ(String preSearchId) {
                Intrinsics.checkNotNullParameter(preSearchId, "preSearchId");
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    C888640Ymp.LIZ(activity).c = preSearchId;
                }
            }
        };
    }

    @Override // X.InterfaceC1181990gks
    public final InterfaceC1178390gf4 LJIIIZ() {
        return new HybridSearchAmbientProviderImpl(this.LIZ);
    }

    @Override // X.InterfaceC1181990gks
    public final int LJIIJ() {
        return this.LIZ.hashCode();
    }

    @Override // X.InterfaceC1181990gks
    public final View LJIIL() {
        return this.LIZ.getView();
    }

    @Override // X.InterfaceC1181990gks
    public final String LJI() {
        if (C0Z8X.LIZ(this.LIZ.getContext())) {
            return "dark";
        }
        return "light";
    }

    @Override // X.InterfaceC1181990gks
    public final ICommodityTabScrollListener LJIILJJIL() {
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            return iCommodityBusinessServiceLIZ.LJJJI(this.LIZ.getActivity());
        }
        return null;
    }

    @Override // X.InterfaceC1181990gks
    public final boolean LJIILL() {
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Integer> nextLiveDataYl1;
        Integer value;
        SearchIntermediateViewModel searchIntermediateViewModel = (SearchIntermediateViewModel) this.LIZIZ.getValue();
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null && (value = nextLiveDataYl1.getValue()) != null && value.intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1181990gks
    public final void LJFF(SearchResultParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.lW(param);
    }

    public HybridSearchPageHostStateProviderImpl(SearchResultFragment searchFragment) {
        Intrinsics.checkNotNullParameter(searchFragment, "searchFragment");
        this.LIZ = searchFragment;
        ECSearchBizScene eCSearchBizScene = ECSearchBizScene.HYBRID_SEARCH;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 100));
    }

    @Override // X.InterfaceC1181990gks
    public final void LIZIZ(Function2 syncFun) {
        Long lValueOf;
        int i;
        long j;
        Intrinsics.checkNotNullParameter(syncFun, "syncFun");
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1183050gma c1183050gma = C1178380gf3.LIZ;
        SearchResultShowEvent searchResultShowEventLJIILIIL = c1182980gmT.LJIILIIL(c1183050gma);
        C1182980gmT.LJII(c1183050gma);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventTrackerDebug start = ");
        Integer numValueOf = null;
        if (searchResultShowEventLJIILIIL != null) {
            lValueOf = Long.valueOf(searchResultShowEventLJIILIIL.LIZIZ);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", trigger = ");
        if (searchResultShowEventLJIILIIL != null) {
            numValueOf = Integer.valueOf(searchResultShowEventLJIILIIL.LJJJLL);
        }
        sb.append(numValueOf);
        Logger.d("SrpProxyDebug", StringBuilderCache.release(sb));
        if (searchResultShowEventLJIILIIL != null) {
            i = searchResultShowEventLJIILIIL.LJJJLL;
        } else {
            i = -1;
        }
        Integer numValueOf2 = Integer.valueOf(i);
        if (searchResultShowEventLJIILIIL != null) {
            j = searchResultShowEventLJIILIIL.LIZIZ;
        } else {
            j = -1;
        }
        syncFun.invoke(numValueOf2, Long.valueOf(j));
    }

    @Override // X.InterfaceC1181990gks
    public final void LIZJ(LifecycleOwner lifecycleOwner, InterfaceC1174790gZG listener) {
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Integer> nextLiveDataYl1;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SearchIntermediateViewModel searchIntermediateViewModel = (SearchIntermediateViewModel) this.LIZIZ.getValue();
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
            nextLiveDataYl1.observe(lifecycleOwner, new C03JZ(new ALambdaS910S0100000_26(listener, 43)));
        }
    }
}
