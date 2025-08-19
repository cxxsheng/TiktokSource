package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab;

import X.C0Z12;
import X.C0Z4H;
import X.C0ZCK;
import X.C0ZCL;
import X.C0ZHL;
import X.C1168120gOV;
import X.C1170600gSV;
import X.C1178380gf3;
import X.C1180480giR;
import X.C1180500giT;
import X.C1180540giX;
import X.C1180550giY;
import X.C1180560giZ;
import X.C1182980gmT;
import Y.AObjectS53S0400000_26;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.gson.Gson;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchDynamicTabResponse;
import com.ss.android.ugc.aweme.discover.tabguide.TabGuideHelper;
import com.ss.android.ugc.aweme.discover.tabguide.TabImageViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab.DynamicTabModule;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.mob.RdSearchDynamicTabMonitorMobEvent;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideHighCpuOpt;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.model.GuideIconInfo;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class DynamicTabModule extends BaseModule {
    public Disposable d;
    public boolean e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, BuildConfig.VERSION_CODE));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 188));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 189));

    public static boolean J0(String str) {
        if (Intrinsics.areEqual(str, "tab_search") || Intrinsics.areEqual(str, "guide_search")) {
            return false;
        }
        C0ZCK.N3.getClass();
        if (C0ZCL.LIZ(str)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(final C0ZHL moduleContext) {
        C0Z12 c0z12;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Boolean boolValueOf = Boolean.valueOf(C1168120gOV.LIZ(moduleContext.LIZ));
        if (boolValueOf == null || !boolValueOf.booleanValue()) {
            C0Z12 c0z122 = null;
            if (DynamicTabCombineExp.LIZ()) {
                Fragment fragment = moduleContext.LIZIZ;
                final FragmentActivity fragmentActivity = moduleContext.LIZJ;
                final C1180540giX c1180540giX = (C1180540giX) ViewModelProviders.of(fragmentActivity).get(C1180540giX.class);
                Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof C0Z4H) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof C0Z4H)) {
                    next = null;
                }
                C0Z4H c0z4h = (C0Z4H) next;
                IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("dataFetchModule");
                if (iModuleLIZ instanceof C0Z12) {
                    c0z122 = (C0Z12) iModuleLIZ;
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (c0z122 != null) {
                    c0z122.LJLLILLLL(fragment, new Observer() { // from class: X.0giO
                        /* JADX WARN: Type inference failed for: r2v2, types: [T, X.0giT] */
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) throws JSONException, Resources.NotFoundException {
                            Object obj2;
                            SearchResultActivity searchResultActivity;
                            C0Z15 c0z15 = (C0Z15) obj;
                            if (c0z15.LIZ == RequestType.REFRESH) {
                                if (c0z15.LIZJ == LoadState.START) {
                                    Map<String, Object> map = c0z15.LJ;
                                    if (map != null) {
                                        obj2 = map.get("search_source");
                                    } else {
                                        obj2 = null;
                                    }
                                    String strValueOf = String.valueOf(obj2);
                                    this.a.getClass();
                                    if (DynamicTabModule.J0(strValueOf)) {
                                        if (C898990Z8k.LIZ) {
                                            this.a.e = true;
                                            Set<Integer> set = TabGuideHelper.LIZ;
                                            TabGuideHelper.LJI(c1180540giX);
                                            SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel = (SearchUpdateDynamicTabViewModel) this.a.f.getValue();
                                            if (searchUpdateDynamicTabViewModel != null) {
                                                searchUpdateDynamicTabViewModel.b.setValue(null);
                                            }
                                            Ref.ObjectRef<C1180500giT> objectRef2 = objectRef;
                                            ?? r2 = (T) new C1180500giT();
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            r2.LIZ = jCurrentTimeMillis;
                                            r2.LIZJ = jCurrentTimeMillis;
                                            objectRef2.element = r2;
                                        } else if (C331501Ag.LIZ) {
                                            FragmentActivity fragmentActivity2 = fragmentActivity;
                                            if ((fragmentActivity2 instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) fragmentActivity2) != null) {
                                                Lazy lazy = SearchTools.LIZ;
                                                SearchTools.LJJIII(searchResultActivity);
                                            }
                                        }
                                    }
                                } else {
                                    this.a.e = false;
                                }
                                LoadState loadState = c0z15.LIZJ;
                                if (loadState == LoadState.SUCCESS) {
                                    String strLJIIIIZZ = C897930Z4i.LJIIIIZZ(moduleContext);
                                    C1180760git c1180760git = new C1180760git(strLJIIIIZZ, strLJIIIIZZ, C1972707hK.LIZ.LJFF(strLJIIIIZZ));
                                    if (TabGuideHighCpuOpt.LIZ()) {
                                        C1174960gZX.LIZ(fragmentActivity).f = c1180760git;
                                        return;
                                    }
                                    TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                                    FragmentActivity fragmentActivity3 = fragmentActivity;
                                    tabGuideMobHelper.getClass();
                                    TabGuideMobHelper.LIZJ(c1180760git, fragmentActivity3);
                                    return;
                                }
                                if (loadState != LoadState.ERROR) {
                                    return;
                                }
                                if (TabGuideHighCpuOpt.LIZ()) {
                                    C1174960gZX.LIZ(fragmentActivity).f = new C1180760git(null, null, null);
                                    return;
                                }
                                TabGuideMobHelper tabGuideMobHelper2 = TabGuideMobHelper.LIZ;
                                C1180760git c1180760git2 = new C1180760git(null, null, null);
                                FragmentActivity fragmentActivity4 = fragmentActivity;
                                tabGuideMobHelper2.getClass();
                                TabGuideMobHelper.LIZJ(c1180760git2, fragmentActivity4);
                            }
                        }
                    });
                }
                if (c0z4h != null) {
                    c0z4h.LJJJJJ(fragment, new AObjectS53S0400000_26(moduleContext, objectRef, this, c1180540giX, 0));
                    return;
                }
                return;
            }
            Fragment fragment2 = moduleContext.LIZIZ;
            FragmentActivity fragmentActivity2 = moduleContext.LIZJ;
            C1180540giX c1180540giX2 = (C1180540giX) ViewModelProviders.of(fragmentActivity2).get(C1180540giX.class);
            IModule iModuleLIZ2 = moduleContext.LIZLLL.LIZ("dataFetchModule");
            if (!(iModuleLIZ2 instanceof C0Z12) || (c0z12 = (C0Z12) iModuleLIZ2) == null) {
                return;
            }
            c0z12.LJLLILLLL(fragment2, new AObjectS53S0400000_26(this, c1180540giX2, moduleContext, fragmentActivity2, 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public final void I0(SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel, SearchTabStatusViewModel searchTabStatusViewModel, C1180540giX c1180540giX, SearchDynamicTabResponse searchDynamicTabResponse, TabImageViewModel tabImageViewModel, C1180500giT tabExtra, String str, int i) {
        GuideIconInfo guideIconInfoLIZJ;
        List<TabFeedModel> listEmptyList;
        String imprId;
        GuideIconInfo guideIconInfoLIZJ2;
        List<IconInfo> iconList;
        Map<String, C1180550giY> mapLIZLLL;
        Integer numValueOf;
        ?? linkedHashMap;
        C1180550giY c1180550giY;
        int iIntValue;
        CachalotALog.LJ("DynamicTabModule", "handleDynamicTabSuccess");
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        final SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(D0());
        searchResultShowEventLJIIIZ.getClass();
        if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ, C1178380gf3.LIZIZ) && searchResultShowEventLJIIIZ.LJJJI == 0) {
            searchResultShowEventLJIIIZ.LJJJI = System.currentTimeMillis() - searchResultShowEventLJIIIZ.LIZIZ;
        }
        GuideIconInfo guideIconInfoLIZJ3 = null;
        if (searchTabStatusViewModel != null) {
            TabInfo value = searchTabStatusViewModel.Zk1().getValue();
            boolean z = true;
            if (value != null && value.LIZ == i) {
                C1180480giR c1180480giRLJJLJLI = searchDynamicTabResponse.LJJLJLI();
                Set<Integer> set = TabGuideHelper.LIZ;
                if (c1180480giRLJJLJLI != null) {
                    guideIconInfoLIZJ = c1180480giRLJJLJLI.LIZJ();
                } else {
                    guideIconInfoLIZJ = null;
                }
                TabGuideHelper.LJII(guideIconInfoLIZJ, str, c1180540giX, SyncSampleEntry.TYPE);
                if (tabImageViewModel != null) {
                    if (c1180480giRLJJLJLI != null) {
                        mapLIZLLL = c1180480giRLJJLJLI.LIZLLL();
                        numValueOf = Integer.valueOf(c1180480giRLJJLJLI.LIZIZ());
                    } else {
                        mapLIZLLL = null;
                        numValueOf = null;
                    }
                    if (mapLIZLLL == null) {
                        if (tabImageViewModel.a.getValue() != null) {
                            linkedHashMap = new LinkedHashMap();
                            Map<String, C1180550giY> value2 = tabImageViewModel.a.getValue();
                            if (value2 != null) {
                                for (Map.Entry<String, C1180550giY> entry : value2.entrySet()) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue().LIZ());
                                }
                            }
                        }
                    } else {
                        linkedHashMap = mapLIZLLL;
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        String str2 = (String) entry2.getKey();
                        C1180550giY c1180550giY2 = (C1180550giY) entry2.getValue();
                        c1180550giY2.LJIIJJI(str2);
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 1;
                        }
                        c1180550giY2.LJIIJ = iIntValue;
                    }
                    if (mapLIZLLL != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<Map.Entry<String, C1180550giY>> it = mapLIZLLL.entrySet().iterator();
                        while (it.hasNext()) {
                            C1180550giY value3 = it.next().getValue();
                            arrayList.add(C1180560giZ.LIZJ(value3));
                            value3.LJIIJJI = true;
                        }
                        TabGuideMobHelper.LIZ.getClass();
                        TabGuideMobHelper.LJI(str, SyncSampleEntry.TYPE, arrayList);
                    }
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Map.Entry entry3 = (Map.Entry) it2.next();
                            Object key = entry3.getKey();
                            Object value4 = entry3.getValue();
                            Map<String, C1180550giY> value5 = tabImageViewModel.a.getValue();
                            if (value5 != null) {
                                c1180550giY = value5.get(key);
                            } else {
                                c1180550giY = null;
                            }
                            if (!Intrinsics.areEqual(c1180550giY, value4)) {
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (z) {
                        tabImageViewModel.a.postValue(linkedHashMap);
                        Set<Integer> set2 = TabGuideHelper.LIZ;
                        ((Keva) TabGuideHelper.LJ.getValue()).storeString("tab_image_info", GsonProtectorUtils.toJson((Gson) TabGuideHelper.LIZJ.getValue(), (Object) linkedHashMap));
                    } else if (mapLIZLLL != null) {
                        for (Map.Entry<String, C1180550giY> entry4 : mapLIZLLL.entrySet()) {
                            String key2 = entry4.getKey();
                            C1180550giY tabImageInfo = entry4.getValue();
                            if (tabImageViewModel.c.containsKey(key2)) {
                                String str3 = tabImageViewModel.c.get(key2);
                                Intrinsics.checkNotNullParameter(tabImageInfo, "tabImageInfo");
                                TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
                                IconInfo iconInfoLIZJ = C1180560giZ.LIZJ(tabImageInfo);
                                tabGuideMobHelper.getClass();
                                TabGuideMobHelper.LIZIZ(iconInfoLIZJ, str, str3);
                            } else {
                                Intrinsics.checkNotNullParameter(tabImageInfo, "tabImageInfo");
                                TabGuideMobHelper tabGuideMobHelper2 = TabGuideMobHelper.LIZ;
                                IconInfo iconInfoLIZJ2 = C1180560giZ.LIZJ(tabImageInfo);
                                tabGuideMobHelper2.getClass();
                                TabGuideMobHelper.LIZ(iconInfoLIZJ2, str, null);
                            }
                        }
                    }
                }
                if (!this.e) {
                    CachalotALog.LJ("DynamicTabModule", "cancel handle dynamic tab, not before general search response");
                    RdSearchDynamicTabMonitorMobEvent rdSearchDynamicTabMonitorMobEvent = new RdSearchDynamicTabMonitorMobEvent();
                    Intrinsics.checkNotNullParameter(tabExtra, "tabExtra");
                    tabExtra.getClass();
                    rdSearchDynamicTabMonitorMobEvent.LJJI("is_prefetch", "0");
                    rdSearchDynamicTabMonitorMobEvent.LJJI("request_cost", String.valueOf(tabExtra.LIZIZ - tabExtra.LIZ));
                    rdSearchDynamicTabMonitorMobEvent.LJJI("response_cost", String.valueOf(tabExtra.LIZLLL - tabExtra.LIZJ));
                    rdSearchDynamicTabMonitorMobEvent.LJJI(PushMessageHelper.ERROR_TYPE, String.valueOf(102));
                    rdSearchDynamicTabMonitorMobEvent.post();
                    searchResultShowEventLJIIIZ.LJJJJI = 102;
                    if (c1180480giRLJJLJLI != null && (guideIconInfoLIZJ2 = c1180480giRLJJLJLI.LIZJ()) != null && (iconList = guideIconInfoLIZJ2.getIconList()) != null) {
                        for (IconInfo iconInfo : iconList) {
                            TabGuideMobHelper.LIZ.getClass();
                            TabGuideMobHelper.LIZIZ(iconInfo, str, "after_result");
                        }
                        return;
                    }
                    return;
                }
                if (c1180480giRLJJLJLI == null || (listEmptyList = c1180480giRLJJLJLI.LIZ()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (searchUpdateDynamicTabViewModel != null) {
                    LogPbBean logPb = searchDynamicTabResponse.getLogPb();
                    if (logPb != null) {
                        imprId = logPb.getImprId();
                    } else {
                        imprId = null;
                    }
                    searchUpdateDynamicTabViewModel.b.setValue(imprId);
                    if (c1180480giRLJJLJLI != null) {
                        guideIconInfoLIZJ3 = c1180480giRLJJLJLI.LIZJ();
                    }
                    searchUpdateDynamicTabViewModel.Zk1(listEmptyList, guideIconInfoLIZJ3);
                }
                if (!Intrinsics.areEqual(searchResultShowEventLJIIIZ, C1178380gf3.LIZIZ) && searchResultShowEventLJIIIZ.LJJJIL == 0) {
                    searchResultShowEventLJIIIZ.LJJJIL = System.currentTimeMillis() - searchResultShowEventLJIIIZ.LIZIZ;
                }
                searchResultShowEventLJIIIZ.LJJJJI = 0;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0giS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchResultShowEvent searchResultShowEvent = searchResultShowEventLJIIIZ;
                        searchResultShowEvent.getClass();
                        if (!Intrinsics.areEqual(searchResultShowEvent, C1178380gf3.LIZIZ) && searchResultShowEvent.LJJJJ == 0) {
                            searchResultShowEvent.LJJJJ = System.currentTimeMillis() - searchResultShowEvent.LIZIZ;
                        }
                    }
                });
                return;
            }
        }
        CachalotALog.LJ("DynamicTabModule", "cancel handle dynamic tab, switch tab before tab updated");
        C1170600gSV.LIZ(8, null);
        searchResultShowEventLJIIIZ.LJJJJI = 8;
    }
}
