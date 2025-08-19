package com.ss.android.ugc.aweme.collect;

import X.C082500Cm;
import X.C10OS;
import X.C163C;
import X.C163D;
import X.C163S;
import X.C163T;
import X.C1906420zbJ;
import X.C1908480zed;
import X.C1909740zgf;
import X.C1909870zgs;
import X.C1909890zgu;
import X.C1917810ztg;
import X.C1917880ztn;
import X.C19512111Fk;
import X.C2401111IsM;
import X.C979510bUI;
import X.InterfaceC1917800ztf;
import X.InterfaceC1917900ztp;
import X.InterfaceC19284810Pz;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoIconData;
import com.bytedance.ies.ugc.aweme.dito.data.DitoImageTextData;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageStatusData;
import com.bytedance.ies.ugc.aweme.dito.view.DitoNestedParentRecyclerView;
import com.bytedance.ies.ugc.aweme.dito.view.DitoToolbarData;
import com.bytedance.ies.ugc.aweme.poi.toolkit.fps.FpsKit;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collect.mob.VisibilityMonitor;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoCollectFragment extends DefaultDitoFragment implements C10OS, IProfileSubTabVisibleListener, InterfaceC1917800ztf {
    public static final /* synthetic */ int H0 = 0;
    public boolean W;

    /* renamed from: Y, reason: collision with root package name */
    public VisibilityMonitor f8943Y;
    public Map<String, ? extends Object> V = MapsKt__MapsKt.emptyMap();

    /* renamed from: X, reason: collision with root package name */
    public final Function1<Map<String, ? extends Object>, Fragment> f8942X = new ALambdaS921S0100000_37(this, 321);
    public final Lazy Z = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 288));

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final boolean EW() {
        return false;
    }

    @Override // X.InterfaceC19280410Oh
    public final /* synthetic */ void LJIJJ(Aweme aweme) {
    }

    @Override // X.C10OS
    public final void clearData() {
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/collect/DitoCollectFragment";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DitoCollectFragment";
    }

    @Override // X.C10OS
    public final View LJJLIIIJJIZ() {
        return this.l;
    }

    @Override // X.InterfaceC1917800ztf
    public final void TN() {
        HW();
    }

    static {
        new ArrayList();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final List<PoiCollectScenePlugin> fW() {
        return CollectionsKt__CollectionsJVMKt.listOf(new PoiCollectScenePlugin());
    }

    @Override // X.InterfaceC19280410Oh
    public final void yf() {
        if (getActivity() == null) {
            return;
        }
        sW();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void sW() {
        Bundle arguments = getArguments();
        if (arguments != null && !arguments.getBoolean("is_use_pager_style")) {
            GW();
        }
    }

    public final void GW() {
        if (PermissionKeeperBusinessService.LIZ().isEnable()) {
            C1917880ztn.LIZ.LIZIZ(getActivity(), this, cW(), ((Boolean) this.Z.getValue()).booleanValue());
        } else {
            HW();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        CopyOnWriteArrayList<InterfaceC1917800ztf> copyOnWriteArrayListValueAt;
        super.onDestroy();
        VisibilityMonitor visibilityMonitor = this.f8943Y;
        if (visibilityMonitor != null) {
            QmiHandler.removeMessages2(visibilityMonitor.LJFF, 0);
            ViewTreeObserver viewTreeObserver = visibilityMonitor.LIZ;
            if (viewTreeObserver.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, visibilityMonitor.LJI);
            }
        }
        synchronized (C1917880ztn.LIZ) {
            int size = C1917880ztn.LIZIZ.size();
            for (int i = 0; i < size; i++) {
                SparseArray<CopyOnWriteArrayList<InterfaceC1917800ztf>> sparseArray = C1917880ztn.LIZIZ;
                if (i < sparseArray.size() && (copyOnWriteArrayListValueAt = sparseArray.valueAt(i)) != null) {
                    if (copyOnWriteArrayListValueAt.contains(this)) {
                        copyOnWriteArrayListValueAt.remove(this);
                    }
                    if (copyOnWriteArrayListValueAt.isEmpty()) {
                        sparseArray.removeAt(i);
                    }
                }
            }
        }
    }

    public final void HW() {
        C1909740zgf c1909740zgf;
        C979510bUI c979510bUI = (C979510bUI) ViewModelProviders.of(requireActivity()).get(C979510bUI.class);
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            c979510bUI.getClass();
        } else {
            DitoViewModel ditoViewModel = (DitoViewModel) ((LinkedHashMap) c979510bUI.a).get(parentFragment);
            if (ditoViewModel != null && (c1909740zgf = ditoViewModel.l) != null) {
                Object obj = cW().z.get("page_key");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                Observable observable = (Observable) ((LinkedHashMap) c1909740zgf.LIZ).get(obj);
                if (observable != null) {
                    TypeIntrinsics.asMutableMap(c1909740zgf.LIZ).remove(obj);
                    DitoViewModel.LJIJ(cW(), null, null, null, null, observable, 15);
                    return;
                }
            }
        }
        C1908480zed c1908480zed = new C1908480zed(null);
        c1908480zed.LIZIZ.putAll(C163S.LIZ(cW()));
        c1908480zed.LIZIZ.put("cursor", 0);
        c1908480zed.LIZIZ.put("count", Integer.valueOf(C163T.LIZ(cW())));
        c1908480zed.LIZIZ.putAll(this.V);
        DitoViewModel.LJIJ(cW(), null, c1908480zed, null, null, null, 29);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final C1909870zgs vV() {
        PoiLoadingMode poiLoadingMode;
        String string;
        new DitoToolbarData(null, CollectionsKt__CollectionsJVMKt.listOf(new DitoImageTextData(0, new DitoIconData("ARROW_ICON", null), null, null, "quit", 0, 0)), null, null, false, "0", null);
        if (!Intrinsics.areEqual(cW().z.get("is_profile_explore_style"), ProfileManager.VERSION)) {
            cW().z.put("loading_mob_params", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "collection_poi"), TuplesKt.to("previous_enter_from", cW().z.get("enter_from")), TuplesKt.to("enter_method", "collection_poi")));
        }
        cW().z.put("default_load_more_top_padding_offset", -10);
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        PoiCollectRequest poiCollectRequest = new PoiCollectRequest(cW(), string2);
        C1906420zbJ c1906420zbJ = new C1906420zbJ(string2, 0L, 0L, 30);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new PoiCollectViewProvider());
        if (Intrinsics.areEqual(cW().z.get("is_profile_explore_style"), ProfileManager.VERSION)) {
            poiLoadingMode = PoiLoadingMode.FORCE_DOUBLE_BALL;
        } else {
            poiLoadingMode = PoiLoadingMode.LOCAL_LIFE_FULL_SCREEN;
        }
        C1909870zgs c1909870zgs = new C1909870zgs("poi_collect", poiCollectRequest, listMutableListOf, null, null, c1906420zbJ, null, new C1909890zgu(TuplesKt.to("default_status_view", new DitoPageStatusData(false, "", "", "", "", null, poiLoadingMode.getMode(), PoiSkinMode.AUTO_SKIN.getMode(), !Intrinsics.areEqual(cW().z.get("page_key"), "poi_collect_multi_tab"))), null, false, false, false, 1022), false, 261592);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("common_track_params")) != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    c1909870zgs.LJIIJ.put(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.col.dit30", "buditp", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return c1909870zgs;
    }

    @Override // X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        if (ProfileDarkBgExp.LIZIZ && TiktokSkinHelper.isNightMode()) {
            i = R.color.__res_0x7f060004;
        } else {
            i = R.color.__res_0x7f060049;
        }
        return c19512111Fk.createAlphaGradientDrawableV2(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i), (int) UIUtils.dip2Px(context, 90.0f));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.DefaultDitoFragment, com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void jW(Map<String, Function1<Map<String, ? extends Object>, Fragment>> pageProvider) {
        Intrinsics.checkNotNullParameter(pageProvider, "pageProvider");
        super.jW(pageProvider);
        pageProvider.put("poi_collection_tab", this.f8942X);
        pageProvider.put("groupon_collection_tab", this.f8942X);
        pageProvider.put("unused_order_tab", this.f8942X);
        pageProvider.put("poi_collect_mix_tab", this.f8942X);
        pageProvider.put("poi_collect_video_like_tab", this.f8942X);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment
    public final void oW(Bundle bundle) {
        Bundle arguments;
        String string;
        Bundle arguments2;
        String string2;
        String str;
        String string3;
        Bundle arguments3;
        Object string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        InterfaceC19284810Pz interfaceC19284810PzCollectionFolderService;
        InterfaceC19284810Pz interfaceC19284810PzCollectionFolderService2;
        InterfaceC1917900ztp interfaceC1917900ztpLLJLL = C2401111IsM.LIZIZ.LLJLL();
        if (interfaceC1917900ztpLLJLL != null) {
            interfaceC1917900ztpLLJLL.Ff0(NearbyHalfType.COMMON_HALF);
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = cW().z;
        Bundle arguments4 = getArguments();
        if (arguments4 == null) {
            arguments4 = new Bundle();
        }
        concurrentHashMap.put("ARGUMENTS", arguments4);
        ConcurrentHashMap<String, Object> concurrentHashMap2 = cW().z;
        Object obj = "";
        if ((!C163D.LIZIZ(cW()) || (interfaceC19284810PzCollectionFolderService2 = ProfileServiceImpl.LIZ().collectionFolderService()) == null || (string = interfaceC19284810PzCollectionFolderService2.LIZLLL(this, C163D.LIZ(cW()))) == null) && ((arguments = getArguments()) == null || (string = arguments.getString("enter_from")) == null)) {
            string = "";
        }
        concurrentHashMap2.put("enter_from", string);
        ConcurrentHashMap<String, Object> concurrentHashMap3 = cW().z;
        if ((!C163D.LIZIZ(cW()) || (interfaceC19284810PzCollectionFolderService = ProfileServiceImpl.LIZ().collectionFolderService()) == null || (string2 = interfaceC19284810PzCollectionFolderService.LJFF(this, C163D.LIZ(cW()))) == null) && ((arguments2 = getArguments()) == null || (string2 = arguments2.getString("enter_method")) == null)) {
            string2 = "";
        }
        concurrentHashMap3.put("enter_method", string2);
        Bundle arguments5 = getArguments();
        if (arguments5 != null && (string12 = arguments5.getString("sec_user_id")) != null) {
            cW().z.put("sec_user_id", string12);
        }
        Bundle arguments6 = getArguments();
        if (arguments6 != null && (string11 = arguments6.getString("uid")) != null) {
            cW().z.put("to_user_id", string11);
        }
        Bundle arguments7 = getArguments();
        if (arguments7 != null && (string10 = arguments7.getString("sort_type")) != null) {
            cW().z.put("sort_type", Integer.valueOf(Integer.parseInt(string10)));
        }
        ConcurrentHashMap<String, Object> concurrentHashMap4 = cW().z;
        Bundle arguments8 = getArguments();
        if (arguments8 != null && arguments8.getBoolean("is_as_profile_sub_tab", false)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        concurrentHashMap4.put("is_profile_explore_style", str);
        Bundle arguments9 = getArguments();
        if (arguments9 == null || (string3 = arguments9.getString("extra_params")) == null) {
            string3 = "";
        }
        Map<String, ? extends Object> linkedHashMap = (Map) GsonProtectorUtils.fromJson(cW().n, string3, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TD
        }.getType());
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.V = linkedHashMap;
        ConcurrentHashMap<String, Object> concurrentHashMap5 = cW().z;
        if (!this.V.containsKey("page_key") ? !((arguments3 = getArguments()) == null || (string4 = arguments3.getString("page_key")) == null) : (string4 = this.V.get("page_key")) != null) {
            obj = string4;
        }
        concurrentHashMap5.put("page_key", obj);
        Bundle arguments10 = getArguments();
        if (arguments10 != null && (string9 = arguments10.getString("tab_name")) != null) {
            cW().y.put("tab_name", string9);
        }
        Bundle arguments11 = getArguments();
        if (arguments11 != null && (string8 = arguments11.getString("previous_enter_method")) != null) {
            cW().y.put("previous_enter_method", string8);
        }
        Bundle arguments12 = getArguments();
        if (arguments12 != null && (string7 = arguments12.getString("previous_enter_from")) != null) {
            cW().y.put("previous_enter_from", string7);
        }
        Bundle arguments13 = getArguments();
        if (arguments13 != null && (string6 = arguments13.getString("life_track_params")) != null) {
            cW().y.put("life_track_params", string6);
        }
        Bundle arguments14 = getArguments();
        if (arguments14 != null && (string5 = arguments14.getString("life_extra_info")) != null) {
            cW().y.put("life_extra_info", string5);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener
    public final void Bf(boolean z, IProfileSubTabVisibleListener.VisibleChangeType changeType) {
        Bundle arguments;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        int i = C1917810ztg.LIZ[changeType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return;
        }
        if (z) {
            VisibilityMonitor visibilityMonitor = this.f8943Y;
            if (visibilityMonitor != null) {
                ((LinkedHashMap) visibilityMonitor.LJ).clear();
                visibilityMonitor.LIZ();
                ViewTreeObserver viewTreeObserver = visibilityMonitor.LIZ;
                if (viewTreeObserver.isAlive()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver, visibilityMonitor.LJI);
                }
            }
            if (changeType != IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE || (arguments = getArguments()) == null || !arguments.getBoolean("is_use_pager_style") || this.W) {
                return;
            }
            this.W = true;
            GW();
            return;
        }
        VisibilityMonitor visibilityMonitor2 = this.f8943Y;
        if (visibilityMonitor2 == null) {
            return;
        }
        QmiHandler.removeMessages2(visibilityMonitor2.LJFF, 0);
        ViewTreeObserver viewTreeObserver2 = visibilityMonitor2.LIZ;
        if (!viewTreeObserver2.isAlive()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver2, visibilityMonitor2.LJI);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.DitoFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ConcurrentHashMap<String, Object> concurrentHashMap;
        DitoNestedParentRecyclerView ditoNestedParentRecyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Window window = getWindow();
        if (window != null) {
            FpsKit fpsKit = FpsKit.INSTANCE;
            String str = ZV().LIZ;
            fpsKit.getClass();
            FpsKit.LIZ(this, window, str);
        }
        LinearLayout linearLayout = null;
        if (!Intrinsics.areEqual(cW().z.get("is_profile_explore_style"), ProfileManager.VERSION)) {
            if (this.A == null) {
                View view2 = getView();
                if (view2 != null) {
                    linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.f9w);
                }
                this.A = linearLayout;
            }
            LinearLayout linearLayout2 = this.A;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(R.color.__res_0x7f06013d);
            }
        }
        if (C163C.LJIIJ(cW())) {
            RecyclerView recyclerView = this.l;
            if ((recyclerView instanceof DitoNestedParentRecyclerView) && (ditoNestedParentRecyclerView = (DitoNestedParentRecyclerView) recyclerView) != null) {
                ditoNestedParentRecyclerView.setNeedForbidNestedScroll(true);
            }
        }
        if (C082500Cm.LIZ) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "getViewTreeObserver(...)");
            VisibilityMonitor visibilityMonitor = new VisibilityMonitor(viewTreeObserver);
            DitoViewModel ditoViewModelCW = cW();
            if (ditoViewModelCW != null && (concurrentHashMap = ditoViewModelCW.z) != null) {
                concurrentHashMap.put("visibility_monitor", visibilityMonitor);
            }
            ViewTreeObserver viewTreeObserver2 = visibilityMonitor.LIZ;
            if (viewTreeObserver2.isAlive()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnDrawListener(viewTreeObserver2, visibilityMonitor.LJI);
            }
            this.f8943Y = visibilityMonitor;
        }
    }
}
