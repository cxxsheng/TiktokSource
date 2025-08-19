package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient;

import X.AbstractC887460Ykv;
import X.C0YQD;
import X.C0Z2H;
import X.C0Z44;
import X.C0Z4H;
import X.C0ZCK;
import X.C0ZHL;
import X.C0ZIH;
import X.C0ZIJ;
import X.C0ZIQ;
import X.C1177030gcs;
import X.C210700ko;
import X.C860140Xhx;
import X.C898070Z4w;
import X.C898510Z6o;
import X.C901620ZIn;
import X.InterfaceC1177480gdb;
import X.InterfaceC899590ZAs;
import X.InterfaceC900500ZEf;
import X.InterfaceC901590ZIk;
import Y.AObjectS77S0200000_21;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.absettings.AmbientSwitchTabSetResultContainerFix;
import com.ss.android.ugc.aweme.discover.absettings.AmbientUnreigsterAppBarLayouChangeFix;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.SearchAmbientController;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.scrollcontroller.SearchScrollViewController;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public class SearchAmbientModule extends BaseModule implements InterfaceC900500ZEf {
    public final SearchAmbientConfig d;

    /* renamed from: m, reason: collision with root package name */
    public SearchScrollViewController f9515m;
    public SearchBackgroundConfig q;
    public SearchImmersiveConfig r;
    public boolean s;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 639));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 632));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 637));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 633));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 644));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 636));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 634));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 635));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 646));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 645));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 638));

    @Override // X.InterfaceC900500ZEf
    public final SearchScrollViewController d() {
        return this.f9515m;
    }

    @Override // X.InterfaceC900500ZEf
    public final SearchBackgroundConfig LLLZIL() {
        return O0();
    }

    public final boolean L0() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    @Override // X.InterfaceC900500ZEf
    public final FrameLayout LJZ() {
        return (FrameLayout) this.n.getValue();
    }

    @Override // X.InterfaceC900500ZEf
    public final C1177030gcs LLIIIL() {
        SearchAmbientController searchAmbientControllerK0 = K0();
        if (searchAmbientControllerK0 != null) {
            return searchAmbientControllerK0.Yk1();
        }
        return null;
    }

    @Override // X.InterfaceC900500ZEf
    public final FrameLayout LLLLIILLL() {
        return (FrameLayout) this.p.getValue();
    }

    @Override // X.InterfaceC900500ZEf
    public final FrameLayout LLLZ() {
        return (FrameLayout) this.o.getValue();
    }

    public final SearchAmbientController K0() {
        FragmentActivity fragmentActivity;
        String strP0;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null || (fragmentActivity = c0zhlB0.LIZJ) == null || (strP0 = P0()) == null) {
            return null;
        }
        InterfaceC901590ZIk interfaceC901590ZIkLIZ = C0ZIQ.LIZ(fragmentActivity, strP0);
        if (!(interfaceC901590ZIkLIZ instanceof SearchAmbientController)) {
            return null;
        }
        return (SearchAmbientController) interfaceC901590ZIkLIZ;
    }

    public final String N0() {
        PageConfig pageConfig;
        C0Z2H c0z2h;
        TabFeedModel tabFeedModel;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            pageConfig = c0zhlB0.LJ;
        } else {
            pageConfig = null;
        }
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (tabFeedModel = c0z2h.LJ) == null) {
            return null;
        }
        return tabFeedModel.tabType;
    }

    public final String P0() {
        PageConfig pageConfig;
        C0Z2H c0z2h;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            pageConfig = c0zhlB0.LJ;
        } else {
            pageConfig = null;
        }
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null) {
            return null;
        }
        return c0z2h.LIZLLL;
    }

    public final String M0() {
        String str;
        C0Z2H c0z2h;
        C0ZHL c0zhlB0 = B0();
        PageConfig pageConfig = null;
        if (c0zhlB0 != null) {
            pageConfig = c0zhlB0.LJ;
        }
        if (!(pageConfig instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig) == null || (str = c0z2h.LIZLLL) == null) {
            str = "default";
        }
        if (Intrinsics.areEqual(str, "general")) {
            return "search_mix_feed";
        }
        return str;
    }

    public final SearchBackgroundConfig O0() {
        SearchBackgroundConfig searchBackgroundConfig;
        FragmentActivity fragmentActivity;
        if (C860140Xhx.LIZ() && (searchBackgroundConfig = this.q) == null && C210700ko.LIZ != 1) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                fragmentActivity = c0zhlB0.LIZJ;
            } else {
                fragmentActivity = null;
            }
            return C0ZIJ.LIZ(fragmentActivity, searchBackgroundConfig, N0());
        }
        return this.q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x00e6, code lost:
    
        if (r0.guideSearchWordList != null) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S0() {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientModule.S0():void");
    }

    public final void Q0(SearchBackgroundConfig searchBackgroundConfig) {
        this.q = searchBackgroundConfig;
        S0();
    }

    @Subscribe
    public final void onSearchBgConfigChangeEvent(C901620ZIn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Q0(event.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z4H c0z4h = (C0Z4H) this.e.getValue();
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 9));
        }
        C0Z4H c0z4h2 = (C0Z4H) this.e.getValue();
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 10));
        }
    }

    public final void I0(List<FeedStructModel> list) {
        Object data;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                BusinessDataItem businessDataItem = ((FeedStructModel) it.next()).getBusinessDataItem();
                SearchCardUiInfo uiInfo = null;
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if (data instanceof DynamicCardData) {
                    uiInfo = ((DynamicCardData) data).getUiInfo();
                } else if (data instanceof SearchMixFeed) {
                    uiInfo = ((SearchMixFeed) data).uiInfo;
                }
                arrayList.add(uiInfo);
            }
            SearchScrollViewController searchScrollViewController = this.f9515m;
            if (searchScrollViewController != null) {
                searchScrollViewController.hl1(arrayList);
            }
        }
    }

    public SearchAmbientModule(SearchAmbientConfig searchAmbientConfig) {
        this.d = searchAmbientConfig;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        FragmentActivity fragmentActivity;
        AppBarLayout appBarLayoutPa;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl1;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl12;
        ScrollHeadBgHelper scrollHeadBgHelper;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperTl13;
        AppBarLayout appBarLayoutLJIILL;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(fragmentActivity);
            if (searchImmersiveHelperLIZ != null) {
                searchImmersiveHelperLIZ.nl1(fragmentActivity, new ALambdaS852S0100000_21(this, 647), new ALambdaS852S0100000_21(this, 648));
            }
            if (SearchAmbientRefactorAB.LIZ()) {
                return;
            }
            InterfaceC1177480gdb interfaceC1177480gdbLIZ = C0Z44.LIZ(fragmentActivity, M0());
            if (z) {
                ScrollBackgroundManager scrollBackgroundManagerLIZIZ = C0ZIJ.LIZIZ(fragmentActivity);
                scrollBackgroundManagerLIZIZ.bl1(fragmentActivity, interfaceC1177480gdbLIZ);
                if (AmbientSwitchTabSetResultContainerFix.LIZ() && (scrollHeadBgHelper = scrollBackgroundManagerLIZIZ.e) != null && (searchBoxHeaderAmbientHelperTl13 = scrollHeadBgHelper.tl1()) != null) {
                    InterfaceC899590ZAs interfaceC899590ZAs = (InterfaceC899590ZAs) this.f.getValue();
                    if (interfaceC899590ZAs != null) {
                        appBarLayoutLJIILL = interfaceC899590ZAs.LJIILL();
                    } else {
                        appBarLayoutLJIILL = null;
                    }
                    searchBoxHeaderAmbientHelperTl13.LJIJ = appBarLayoutLJIILL;
                }
                ScrollHeadBgHelper scrollHeadBgHelper2 = scrollBackgroundManagerLIZIZ.e;
                if (scrollHeadBgHelper2 != null && (searchBoxHeaderAmbientHelperTl12 = scrollHeadBgHelper2.tl1()) != null) {
                    searchBoxHeaderAmbientHelperTl12.LIZIZ = (FrameLayout) this.n.getValue();
                }
                ScrollHeadBgHelper scrollHeadBgHelper3 = scrollBackgroundManagerLIZIZ.e;
                if (scrollHeadBgHelper3 != null && (searchBoxHeaderAmbientHelperTl1 = scrollHeadBgHelper3.tl1()) != null) {
                    searchBoxHeaderAmbientHelperTl1.LIZJ = (FrameLayout) this.o.getValue();
                }
                LJJL(O0(), false, true, false);
                interfaceC1177480gdbLIZ.Va();
                return;
            }
            ScrollHeadBgHelper scrollHeadBgHelper4 = C0ZIJ.LIZIZ(fragmentActivity).e;
            if (scrollHeadBgHelper4 == null) {
                return;
            }
            interfaceC1177480gdbLIZ.Ye(scrollHeadBgHelper4);
            if (!((Boolean) AmbientUnreigsterAppBarLayouChangeFix.LIZ.getValue()).booleanValue() || (appBarLayoutPa = interfaceC1177480gdbLIZ.Pa()) == null) {
                return;
            }
            appBarLayoutPa.removeOnLayoutChangeListener(scrollHeadBgHelper4.u);
        }
    }

    public final void R0(boolean z, C898510Z6o c898510Z6o) {
        JsonElement jsonElement;
        if (z) {
            Gson gson = C898070Z4w.LIZ;
            Intrinsics.checkNotNullParameter(c898510Z6o, "<this>");
            try {
                JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
                if (businessConfigJson != null && (jsonElement = businessConfigJson.get("search_background_update")) != null) {
                    Object objFromJson = C898070Z4w.LIZ.fromJson(jsonElement, (Class<Object>) Boolean.TYPE);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    if (!((Boolean) objFromJson).booleanValue()) {
                        return;
                    }
                } else {
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.fee10", "bau", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        Q0(C898070Z4w.LIZ(c898510Z6o));
        this.r = C898070Z4w.LJIIIZ(c898510Z6o);
        LJJL(O0(), true, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a2  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r17, android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientModule.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJL(com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig r16, boolean r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.ambient.SearchAmbientModule.LJJL(com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig, boolean, boolean, boolean):void");
    }

    public C0ZIH J0(RecyclerViewAbstract rvAbstract, InterfaceC899590ZAs interfaceC899590ZAs, C0ZCK c0zck, SearchScrollViewController controller, Function1<? super Integer, ? extends AbstractC887460Ykv<?>> findCardByPosition) {
        Intrinsics.checkNotNullParameter(rvAbstract, "rvAbstract");
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(findCardByPosition, "findCardByPosition");
        return new SearchMixAmbientAdapter(rvAbstract, interfaceC899590ZAs, c0zck, controller, findCardByPosition);
    }
}
