package com.ss.android.ugc.aweme.poi.ugc;

import X.C1903390zWQ;
import X.C1906420zbJ;
import X.C1907420zcv;
import X.C1908130ze4;
import X.C1908480zed;
import X.C1909670zgY;
import X.C1909870zgs;
import X.C1909890zgu;
import X.C2401111IsM;
import X.InterfaceC1907430zcw;
import Y.ASListenerS25S0100000_37;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dito.plugin.DitoParamsPlugin;
import com.ss.android.ugc.aweme.newdetail.PoiDetailViewProvider;
import com.ss.android.ugc.aweme.newdetail.plugin.JatoHardwareBoostPlugin;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchSortBy;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.BaseUgcRateListFragment;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSceneType;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class BaseUgcRateListFragment extends DefaultDitoFragment {
    public long H0;
    public PoiBundle L0;
    public C1907420zcv V0;
    public FpsMonitor W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f11752X;

    /* renamed from: Y, reason: collision with root package name */
    public String f11753Y;
    public PoiUgcSearchOption V = new PoiUgcSearchOption(PoiUgcSearchOptionType.SORT_BY.getValue(), PoiUgcSearchSortBy.SERVER_DEFAULT.getValue(), 0, 0);
    public final String Z = "poi_ugc_rate_list";
    public final Lazy P0 = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(354));

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/ugc/BaseUgcRateListFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseUgcRateListFragment";
    }

    public Pair<String, Object> HW() {
        return new Pair<>("default_status_view", null);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public List<AbsDitoPlugin> fW() {
        return CollectionsKt__CollectionsKt.mutableListOf(new JatoHardwareBoostPlugin(), new DitoParamsPlugin());
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void nW() {
        DitoUgcRateListActivity ditoUgcRateListActivity;
        super.nW();
        FragmentActivity activity = getActivity();
        if ((activity instanceof DitoUgcRateListActivity) && (ditoUgcRateListActivity = (DitoUgcRateListActivity) activity) != null) {
            ditoUgcRateListActivity.b = "click_exit";
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void kW() {
        super.kW();
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS25S0100000_37(this, 16));
        }
        Window window = getWindow();
        if (window == null) {
            return;
        }
        C1907420zcv c1907420zcv = new C1907420zcv(window);
        this.V0 = c1907420zcv;
        c1907420zcv.LJFF = new InterfaceC1907430zcw() { // from class: X.0zct
            @Override // X.InterfaceC1907430zcw
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1907430zcw
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1907430zcw
            public final void LIZ() {
                RecyclerView.LayoutManager layoutManager;
                RecyclerView recyclerView2;
                RecyclerView.Adapter adapter;
                int iIntValue;
                RecyclerView.ViewHolder childViewHolder;
                BaseDitoView baseDitoView;
                RecyclerView recyclerView3 = this.LIZ.l;
                if (recyclerView3 != null && !recyclerView3.canScrollVertically(1)) {
                    RecyclerView recyclerView4 = this.LIZ.l;
                    int iIntValue2 = -1;
                    if (recyclerView4 != null && !recyclerView4.canScrollVertically(-1)) {
                        this.LIZ.cW().z.put("has_user_scroll", Boolean.TRUE);
                        RecyclerView recyclerView5 = this.LIZ.l;
                        if (recyclerView5 != null && (layoutManager = recyclerView5.getLayoutManager()) != null && (recyclerView2 = this.LIZ.l) != null && (adapter = recyclerView2.getAdapter()) != null) {
                            androidx.core.util.Pair<Integer, Integer> pairLIZ = C0MF7.LIZ(this.LIZ.l);
                            Integer num = pairLIZ.first;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            Integer num2 = pairLIZ.second;
                            if (num2 != null) {
                                iIntValue2 = num2.intValue();
                            }
                            if (iIntValue >= 0 && iIntValue2 > 0 && iIntValue2 < adapter.getItemCount() && iIntValue <= iIntValue2) {
                                int i = iIntValue;
                                while (true) {
                                    View childAt = layoutManager.getChildAt(i - iIntValue);
                                    if (childAt != null) {
                                        BaseUgcRateListFragment baseUgcRateListFragment = this.LIZ;
                                        Rect rect = new Rect();
                                        childAt.getGlobalVisibleRect(rect);
                                        if (rect.top + childAt.getHeight() <= ScreenUtil.INSTANCE.getScreenHeight()) {
                                            RecyclerView recyclerView6 = baseUgcRateListFragment.l;
                                            if (recyclerView6 != null) {
                                                childViewHolder = recyclerView6.getChildViewHolder(childAt);
                                            } else {
                                                childViewHolder = null;
                                            }
                                            if ((childViewHolder instanceof AbstractC1910230zhS) && (baseDitoView = ((AbstractC1910230zhS) childViewHolder).b) != null) {
                                                baseDitoView.LJJJJZ();
                                            }
                                        }
                                    }
                                    if (i != iIntValue2) {
                                        i++;
                                    } else {
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (C2401111IsM.LIZIZ.LLLFFI()) {
            C1907420zcv c1907420zcv = this.V0;
            if (c1907420zcv != null) {
                C1908130ze4 l = new InterfaceC1907430zcw() { // from class: X.0ze4
                    @Override // X.InterfaceC1907430zcw
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1907430zcw
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1907430zcw
                    public final void LIZJ() {
                    }
                };
                Intrinsics.checkNotNullParameter(l, "l");
                c1907420zcv.LJFF = l;
            }
            C1907420zcv c1907420zcv2 = this.V0;
            if (c1907420zcv2 != null) {
                c1907420zcv2.LIZ.setCallback(c1907420zcv2.LJI);
            }
            this.V0 = null;
            this.W = null;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public void sW() {
        Map<? extends String, ? extends Object> map;
        C1908480zed c1908480zed = new C1908480zed(null);
        c1908480zed.LIZIZ.putAll(GW(this.L0));
        Object obj = cW().z.get("request_params");
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            c1908480zed.LIZIZ.putAll(map);
        }
        DitoViewModel.LJIJ(cW(), null, c1908480zed, null, null, null, 29);
        OV().LJJJJZ(1, "initialRequest").setValue(new JSONObject());
        ConcurrentHashMap<String, Object> concurrentHashMap = cW().z;
        PoiUgcSearchOption poiUgcSearchOption = this.V;
        if (poiUgcSearchOption == null) {
            poiUgcSearchOption = new PoiUgcSearchOption(0, 0, 0, 0L);
        }
        concurrentHashMap.put("current_search_option", poiUgcSearchOption);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final C1909870zgs vV() {
        boolean z;
        long jElapsedRealtime;
        Pair pair;
        Long lValueOf = Long.valueOf(this.H0);
        long jElapsedRealtime2 = 0;
        if (lValueOf.longValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jElapsedRealtime = lValueOf.longValue();
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        String str = this.Z;
        String str2 = this.f11753Y;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorUUID");
            str2 = null;
        }
        DitoUgcApi ditoUgcApi = new DitoUgcApi(str2, false);
        String str3 = this.f11753Y;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("monitorUUID");
            str3 = null;
        }
        if (this.H0 != 0) {
            jElapsedRealtime2 = SystemClock.elapsedRealtime() - this.H0;
        }
        C1906420zbJ c1906420zbJ = new C1906420zbJ(str3, jElapsedRealtime, jElapsedRealtime2, 24);
        PoiBundle poiBundle = this.L0;
        if (poiBundle != null && poiBundle.ugcSceneType == UgcSceneType.POI_UGC_LIST.getValue()) {
            pair = new Pair("default_nav_toolbar", null);
        } else {
            pair = null;
        }
        return new C1909870zgs(str, ditoUgcApi, CollectionsKt__CollectionsKt.mutableListOf(new PoiRateViewProvider(), new PoiDetailViewProvider()), null, null, c1906420zbJ, null, new C1909890zgu(HW(), pair, false, false, false, 1020), false, 261592);
    }

    public Map<String, Object> GW(PoiBundle poiBundle) {
        return new LinkedHashMap();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public void CV(C1909670zgY requestBean) {
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        super.CV(requestBean);
        this.f11752X = true;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public void oW(Bundle bundle) {
        long jElapsedRealtime;
        Bundle arguments = getArguments();
        if (arguments != null) {
            jElapsedRealtime = arguments.getLong("activity_create_timestamp", 0L);
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.H0 = jElapsedRealtime;
        this.W = FpsMonitorFactory.Companion.create(this.Z);
        String strLIZIZ = C1903390zWQ.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toString(...)");
        }
        this.f11753Y = strLIZIZ;
        C1903390zWQ.LIZ();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        try {
            Result.m1866constructorimpl(Unit.INSTANCE);
            return viewOnCreateView;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.bas135", "afra3ref6tag", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return viewOnCreateView;
        }
    }
}
