package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed;

import X.AbstractC887460Ykv;
import X.C0Y14;
import X.C0Z4H;
import X.C0Z4Z;
import X.C0Z65;
import X.C0Z6I;
import X.C0Z7F;
import X.C0ZHL;
import X.C0ZHR;
import X.C1169060gQ1;
import X.C1170960gT5;
import X.C1184720gpH;
import X.C20073713Zk;
import X.C2380391I0c;
import X.C623902Os;
import X.C868620Xvd;
import X.C870190XyA;
import X.C874120YAt;
import X.C880410YYy;
import X.C880420YYz;
import X.C882040YcB;
import X.C888560Ymh;
import X.C891510YrS;
import X.C893920YvL;
import X.C897750Z3q;
import X.C897850Z4a;
import X.C897860Z4b;
import X.C897930Z4i;
import X.C898510Z6o;
import X.C898960Z8h;
import X.InterfaceC1171870gUY;
import X.InterfaceC887430Yks;
import X.InterfaceC897900Z4f;
import X.InterfaceC897920Z4h;
import Y.ACallableS413S0100000_26;
import Y.AObjectS77S0200000_21;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.vm.SearchActivityListenViewChangeVm;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeAutoExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreFixSpanCountAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.absettings.ViewModuleNoReflectOpt;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.model.ActivityTag;
import com.ss.android.ugc.aweme.discover.model.SearchFilterStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.GlobalConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildContainerConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchCachalotInitLayoutAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchRecyclerViewAnimAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.activity.SearchResultPageRootLayout;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchFragmentAddressService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.JatoSearchTool;
import com.ss.android.ugc.aweme.search.performance.JatoTrigger;
import com.ss.android.ugc.aweme.search.performance.async.AsyncLoadSetting;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SearchRoutePageReportHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import com.ss.ugc.android.cachalot.common.async.core.AsyncCacheExtension;
import com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager;
import com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView;
import com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy;
import com.ss.ugc.android.cachalot.core.async.PreloadTriggerSource;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class GeneralCachalotFeedViewModule extends C0Z6I implements InterfaceC1171870gUY, InterfaceC897900Z4f {
    public final Lazy A;
    public final C893920YvL B;
    public final C897850Z4a C;
    public int v;
    public C0Z4H<C898510Z6o> w;
    public final Lazy x;
    public SearchRoutePageReportHelper y;
    public final Lazy z;

    public String Z0() {
        return "a1128.b9768";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final void clearData() {
        super.clearData();
    }

    @Override // X.InterfaceC1171870gUY
    public final int g() {
        return this.v;
    }

    public GeneralCachalotFeedViewModule() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public int vL() {
        return SearchLoadMoreRemainsAB.LIZ("general");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public int tQ() {
        return ((Number) SearchLoadMoreFixSpanCountAB.LIZ.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final Integer M0() {
        if (((Boolean) SearchCachalotInitLayoutAB.LIZ.getValue()).booleanValue()) {
            return Integer.valueOf(R.layout.__res_0x7f0d30f2);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void Q0() {
        TransmitHandler transmitHandler = JatoSearchTool.LIZ;
        JatoSearchTool.LIZ(new int[]{2, 8}, 500L, JatoTrigger.ON_SHOW_LOAD_MORE_RESULT);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void S0() {
        super.S0();
        JatoSearchTool.LIZIZ(8, 16, 1);
        C870190XyA.LJ = false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void I0() {
        String strLJI;
        C0Z65 c0z65;
        if (SearchRecyclerViewAnimAB.LIZ()) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                strLJI = C897930Z4i.LJI(c0zhlB0);
            } else {
                strLJI = null;
            }
            if (Intrinsics.areEqual(strLJI, "general_search") && (c0z65 = this.f) != null) {
                c0z65.l();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final void Z() {
        String strLJI;
        C0Z65 c0z65;
        if (SearchRecyclerViewAnimAB.LIZ()) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                strLJI = C897930Z4i.LJI(c0zhlB0);
            } else {
                strLJI = null;
            }
            if (Intrinsics.areEqual(strLJI, "general_search") && (c0z65 = this.f) != null) {
                c0z65.C();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        RecyclerView recyclerView;
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        View viewLJJIJL = LJJIJL();
        if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
            SearchViewCheckShowService.LJI().LIZIZ(recyclerView);
        }
        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
        if (iCommerceNationalTaskServiceLJJIIJZLJL != null) {
            iCommerceNationalTaskServiceLJJIIJZLJL.LJIILL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        Fragment fragment;
        RecyclerView recyclerView;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        View viewLJJIJL = LJJIJL();
        if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
            SearchViewCheckShowService.LJI().LJFF(recyclerView);
        }
        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
        if (iCommerceNationalTaskServiceLJJIIJZLJL != null) {
            iCommerceNationalTaskServiceLJJIIJZLJL.LJJIFFI();
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            ECSearchFragmentAddressService.INSTANCE.setCurPage(fragment);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroyView() {
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onDestroyView", "business");
        super.onDestroyView();
        SceneContextTracker.pop(zPush);
        q.a.LIZ.LIZ("key_container_search_mix");
        ((HashMap) C868620Xvd.LIZ.LIZ).clear();
        C20073713Zk c20073713Zk = C0Y14.LIZ;
        if (c20073713Zk != null) {
            c20073713Zk.release();
        }
        C0Y14.LIZ = null;
        ((Map) SearchCardMobHelper.LIZ.getValue()).clear();
        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
        if (iCommerceNationalTaskServiceLJJIIJZLJL != null) {
            iCommerceNationalTaskServiceLJJIIJZLJL.LJIJJLI();
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            ECSearchFragmentAddressService.INSTANCE.remove(fragment);
        }
        ((ArrayList) C897860Z4b.LIZ).remove(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007d A[PHI: r11
      0x007d: PHI (r11v2 boolean) = (r11v1 boolean), (r11v4 boolean) binds: [B:24:0x007a, B:19:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig<com.ss.ugc.android.cachalot.core.model.FeedStructModel> Xg() {
        /*
            r14 = this;
            com.ss.android.ugc.aweme.search.performance.async.AsyncLoadSetting r6 = X.C882040YcB.LIZ
            boolean r0 = r6.getEnableAsyncBind()
            r5 = 0
            if (r0 != 0) goto La
            return r5
        La:
            r2 = r14
            X.0ZHL r0 = r2.B0()
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig r0 = r0.LJ
            if (r0 == 0) goto L7f
            java.lang.String r1 = r0.LIZ
        L17:
            java.lang.String r0 = "general_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule$asyncConfig$bindConfig$1 r8 = new com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule$asyncConfig$bindConfig$1
            r8.<init>()
            com.ss.ugc.android.cachalot.core.async.IAsyncPrefetchStrategy r4 = X.C891510YrS.LIZ()
            X.0ZHL r1 = r2.B0()
            if (r1 == 0) goto L2e
            androidx.fragment.app.Fragment r5 = r1.LIZIZ
        L2e:
            java.lang.String r1 = "preloadStrategy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r3 = "cachalot_general"
            java.lang.String r2 = "SearchAsyncRender"
            java.lang.String r1 = "open async bind"
            X.C1181120gjT.LIZLLL(r2, r1)
            X.0YwO r1 = new X.0YwO
            r1.<init>(r5, r3)
            boolean r11 = r6.getOpenPrefetch()
            X.1EmV r3 = new X.1EmV
            r12 = 0
            r13 = 34
            r7 = r3
            r9 = r4
            r10 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13)
            com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig r2 = new com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig
            boolean r4 = r6.getCompatPrefetchInMainThread()
            com.ss.ugc.android.cachalot.core.async.Mode r5 = r6.getViewHolderCreateMode()
            com.ss.android.ugc.aweme.search.performance.async.SearchGeneralDisableLynxRVPrefetch r1 = com.ss.android.ugc.aweme.search.performance.async.SearchGeneralDisableLynxRVPrefetch.INSTANCE
            boolean r6 = r1.isRVPrefetchDisable()
            float r7 = X.C201100jG.LIZ
            float r8 = X.C201200jH.LIZ
            boolean r9 = X.C224300n0.LIZ
            boolean r10 = X.C224400n1.LIZ
            r13 = 1
            if (r0 == 0) goto L79
            boolean r1 = X.C230700o2.LIZ
            if (r1 == 0) goto L79
            r11 = 1
        L70:
            boolean r0 = X.C230600o1.LIZ
            if (r0 == 0) goto L7d
            r12 = 1
        L75:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r2
        L79:
            r11 = 0
            if (r0 == 0) goto L7d
            goto L70
        L7d:
            r12 = 0
            goto L75
        L7f:
            r1 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule.Xg():com.ss.ugc.android.cachalot.core.async.CachalotAsyncConfig");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final /* bridge */ /* synthetic */ void LJJIIJ(Object obj) {
        LJJIIJ((C898510Z6o) obj);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void X0(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.G();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    /* renamed from: P0 */
    public final void LJJIIJ(C898510Z6o data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJJIIJ(data);
        SearchRecomWordModel searchRecomWordModel = (SearchRecomWordModel) this.z.getValue();
        if (searchRecomWordModel != null) {
            Function0<Unit> function0 = searchRecomWordModel.j;
            if (function0 != null) {
                function0.invoke();
            }
            searchRecomWordModel.j = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Z4a] */
    public GeneralCachalotFeedViewModule(FeedViewConfig feedViewConfig) {
        super(feedViewConfig);
        this.v = -1;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 662));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 664));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 663));
        this.B = new C893920YvL();
        this.C = new InterfaceC897920Z4h() { // from class: X.0Z4a
            @Override // X.InterfaceC897920Z4h
            public final String getSearchId() {
                C0ZHL c0zhlB0 = this.LIZ.B0();
                if (c0zhlB0 != null) {
                    return C897930Z4i.LJIIIIZZ(c0zhlB0);
                }
                return null;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        ?? next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        C0Z4H<C898510Z6o> c0z4h = null;
        if (c874120YAt != null) {
            Iterator it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next == 0 || (next instanceof C0Z4H)) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            if (next instanceof C0Z4H) {
                c0z4h = next;
            }
            c0z4h = c0z4h;
        }
        this.w = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 16));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public void U0(C0ZHL moduleContext) {
        String strZ0;
        BuildContainerConfig buildContainerConfigLIZJ;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        C0ZHR c0zhrLIZJ = C897930Z4i.LIZJ(moduleContext);
        if (c0zhrLIZJ == null || (buildContainerConfigLIZJ = c0zhrLIZJ.LIZJ()) == null || (strZ0 = buildContainerConfigLIZJ.getBtmId()) == null) {
            strZ0 = Z0();
        }
        BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(moduleContext.LIZIZ), strZ0, true, false, false, null));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void u(C0ZHL moduleContext) {
        FeedRecyclerView feedRecyclerView;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (SearchMaskMobConfig.LIZLLL()) {
            final View viewLJJIJL = LJJIJL();
            if ((viewLJJIJL instanceof FeedRecyclerView) && (feedRecyclerView = (FeedRecyclerView) viewLJJIJL) != null) {
                feedRecyclerView.LIZIZ(new C0Z7F() { // from class: X.0YP3
                    @Override // X.C0Z7F
                    public final void LIZ(RecyclerView.ViewHolder holder) {
                        BaseFlowFeed baseFlowFeed;
                        Aweme aweme;
                        final String aid;
                        BusinessDataItem businessDataItem;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        GeneralCachalotFeedViewModule generalCachalotFeedViewModule = this.LIZ;
                        generalCachalotFeedViewModule.getClass();
                        FeedStructModel feedStructModelL0 = generalCachalotFeedViewModule.L0(holder.getAdapterPosition());
                        Object data = null;
                        if (feedStructModelL0 != null && (businessDataItem = feedStructModelL0.getBusinessDataItem()) != null) {
                            data = businessDataItem.getData();
                        }
                        if ((data instanceof SearchMixFeed) && (baseFlowFeed = (BaseFlowFeed) data) != null && (aweme = baseFlowFeed.getAweme()) != null && (aid = aweme.getAid()) != null) {
                            View view = viewLJJIJL;
                            final GeneralCachalotFeedViewModule generalCachalotFeedViewModule2 = this.LIZ;
                            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0YP1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    SearchActivityListenViewChangeVm searchActivityListenViewChangeVm = (SearchActivityListenViewChangeVm) generalCachalotFeedViewModule2.A.getValue();
                                    if (searchActivityListenViewChangeVm != null) {
                                        String aid2 = aid;
                                        Intrinsics.checkNotNullParameter(aid2, "aid");
                                        LinkedHashSet<String> value = searchActivityListenViewChangeVm.Yk1().getValue();
                                        if (value == null) {
                                            value = new LinkedHashSet<>();
                                        }
                                        value.remove(aid2);
                                        searchActivityListenViewChangeVm.Yk1().setValue(value);
                                    }
                                }
                            });
                        }
                    }

                    @Override // X.C0Z7F
                    public final void LIZIZ(RecyclerView.ViewHolder holder) {
                        BaseFlowFeed baseFlowFeed;
                        Aweme aweme;
                        final String aid;
                        BusinessDataItem businessDataItem;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        GeneralCachalotFeedViewModule generalCachalotFeedViewModule = this.LIZ;
                        generalCachalotFeedViewModule.getClass();
                        FeedStructModel feedStructModelL0 = generalCachalotFeedViewModule.L0(holder.getAdapterPosition());
                        Object data = null;
                        if (feedStructModelL0 != null && (businessDataItem = feedStructModelL0.getBusinessDataItem()) != null) {
                            data = businessDataItem.getData();
                        }
                        if ((data instanceof SearchMixFeed) && (baseFlowFeed = (BaseFlowFeed) data) != null && (aweme = baseFlowFeed.getAweme()) != null && (aid = aweme.getAid()) != null) {
                            View view = viewLJJIJL;
                            final GeneralCachalotFeedViewModule generalCachalotFeedViewModule2 = this.LIZ;
                            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0YP2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    SearchActivityListenViewChangeVm searchActivityListenViewChangeVm = (SearchActivityListenViewChangeVm) generalCachalotFeedViewModule2.A.getValue();
                                    if (searchActivityListenViewChangeVm != null) {
                                        String aid2 = aid;
                                        Intrinsics.checkNotNullParameter(aid2, "aid");
                                        LinkedHashSet<String> value = searchActivityListenViewChangeVm.Yk1().getValue();
                                        if (value == null) {
                                            value = new LinkedHashSet<>();
                                        }
                                        value.add(aid2);
                                        if (value.size() > 10) {
                                            value.remove(CollectionsKt___CollectionsKt.first(value));
                                        }
                                        searchActivityListenViewChangeVm.Yk1().setValue(value);
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    public final void a1(int i) {
        AsyncVhManager<FeedStructModel> asyncVhManagerLLZZZIL;
        AsyncLoadSetting asyncLoadSetting = C882040YcB.LIZ;
        if (asyncLoadSetting.getEnableAsyncBind()) {
            C0Z65 c0z65 = this.f;
            if (c0z65 != null) {
                asyncVhManagerLLZZZIL = c0z65.LLZZZIL();
            } else {
                asyncVhManagerLLZZZIL = null;
            }
            if (i == 1) {
                if (asyncLoadSetting.getDoubleColumnConfig().LIZJ()) {
                    if (asyncVhManagerLLZZZIL != null) {
                        asyncVhManagerLLZZZIL.LJFF();
                    } else {
                        return;
                    }
                } else if (asyncVhManagerLLZZZIL == null) {
                    return;
                } else {
                    asyncVhManagerLLZZZIL.LJ();
                }
            } else if (asyncLoadSetting.getSingleColumnConfig().LIZJ()) {
                if (asyncVhManagerLLZZZIL == null) {
                    return;
                } else {
                    asyncVhManagerLLZZZIL.LJFF();
                }
            } else if (asyncVhManagerLLZZZIL == null) {
                return;
            } else {
                asyncVhManagerLLZZZIL.LJ();
            }
            IAsyncPrefetchStrategy preloadStrategy = C891510YrS.LIZ();
            Intrinsics.checkNotNullParameter(preloadStrategy, "preloadStrategy");
            AsyncBindManager<FeedStructModel> asyncBindManager = asyncVhManagerLLZZZIL.LJI;
            if (asyncBindManager != null) {
                asyncBindManager.LJI = preloadStrategy;
                PreloadTriggerSource preloadTrigger = preloadStrategy.getPreloadTrigger();
                if (preloadTrigger != null) {
                    preloadTrigger.subscribe(asyncBindManager);
                }
                AsyncCacheExtension<FeedStructModel> asyncCacheExtension = asyncBindManager.LJIIIIZZ;
                asyncCacheExtension.getClass();
                asyncCacheExtension.LIZLLL = preloadStrategy;
            }
            asyncVhManagerLLZZZIL.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        Context context;
        View viewFindViewById;
        SearchResultPageRootLayout searchResultPageRootLayout;
        Activity activity;
        Fragment fragment;
        Context context2;
        SearchResultPageRootLayout searchResultPageRootLayout2;
        Activity activity2;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        View viewFindViewById2 = null;
        if (z) {
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
                ECSearchFragmentAddressService.INSTANCE.setCurPage(fragment);
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null) {
                    context2 = c0zhlB02.LIZ;
                } else {
                    context2 = null;
                }
                if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null) {
                    viewFindViewById2 = activity2.findViewById(R.id.f_);
                }
                if ((viewFindViewById2 instanceof SearchResultPageRootLayout) && (searchResultPageRootLayout2 = (SearchResultPageRootLayout) viewFindViewById2) != null) {
                    searchResultPageRootLayout2.setTraceCollector((C2380391I0c) ViewModelProviders.of(fragment).get(C2380391I0c.class));
                    return;
                }
                return;
            }
            return;
        }
        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
        if (iCommerceNationalTaskServiceLJJIIJZLJL != null) {
            iCommerceNationalTaskServiceLJJIIJZLJL.LJIJJLI();
        }
        C0ZHL c0zhlB03 = B0();
        if (c0zhlB03 != null) {
            context = c0zhlB03.LIZ;
        } else {
            context = null;
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            viewFindViewById = activity.findViewById(R.id.f_);
        } else {
            viewFindViewById = null;
        }
        if (!(viewFindViewById instanceof SearchResultPageRootLayout) || (searchResultPageRootLayout = (SearchResultPageRootLayout) viewFindViewById) == null) {
            return;
        }
        searchResultPageRootLayout.setTraceCollector(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void O0(final X.C0ZHL r6) {
        /*
            r5 = this;
            java.lang.String r0 = "moduleContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            super.O0(r6)
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<X.0gSM> r0 = X.C0Z83.LIZ
            java.util.Iterator r1 = r0.iterator()
        Le:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L20
            java.lang.Object r0 = r1.next()
            X.0gSM r0 = (X.InterfaceC1170510gSM) r0
            if (r0 == 0) goto Le
            r0.LJI()
            goto Le
        L20:
            r0 = 1
            X.C897910Z4g.LIZ = r0
            kotlin.Lazy<com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi> r0 = com.ss.android.ugc.aweme.utils.SearchRoutePageReportHelper.LJ
            androidx.fragment.app.FragmentActivity r4 = r6.LIZJ
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy<com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi> r1 = com.ss.android.ugc.aweme.utils.SearchRoutePageReportHelper.LJ
            java.lang.Object r0 = r1.getValue()
            java.lang.String r3 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi r0 = (com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi) r0
            boolean r0 = r0.LJJJJLI(r4)
            r2 = 0
            if (r0 == 0) goto La6
            java.lang.Object r1 = r1.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi r1 = (com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi) r1
            android.content.Intent r0 = r4.getIntent()
            java.lang.String r0 = r1.LJIIJ(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La6
            com.ss.android.ugc.aweme.utils.SearchRoutePageReportHelper r0 = new com.ss.android.ugc.aweme.utils.SearchRoutePageReportHelper
            r0.<init>(r4)
        L5c:
            r5.y = r0
            X.0Z65 r1 = r5.f
            if (r1 == 0) goto L6a
            X.0Ymq r0 = new X.0Ymq
            r0.<init>()
            r1.J(r0)
        L6a:
            com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager r0 = r5.LLZZZIL()
            if (r0 == 0) goto La4
            com.ss.ugc.android.cachalot.common.async.pipeline.AsyncBindManager<T> r0 = r0.LJI
            if (r0 == 0) goto La4
            com.ss.ugc.android.cachalot.core.async.IPreloadResultListener r1 = r0.LJIIJ
        L76:
            boolean r0 = r1 instanceof X.C2295541EmT
            if (r0 == 0) goto L88
            X.1EmT r1 = (X.C2295541EmT) r1
            if (r1 == 0) goto L88
            X.0Z65 r0 = r5.f
            if (r0 == 0) goto L86
            X.1EKV r2 = r0.k()
        L86:
            r1.LIZIZ = r2
        L88:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.GeneralSearchLoadmoreReRankExperiment.LIZIZ()
            if (r0 == 0) goto La3
            X.1I2F r2 = new X.1I2F
            r2.<init>()
            X.0Z4a r1 = r5.C
            java.lang.String r0 = "searchIdProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZLLL = r1
            X.0Z65 r0 = r5.f
            if (r0 == 0) goto La3
            r0.d(r2)
        La3:
            return
        La4:
            r1 = r2
            goto L76
        La6:
            r0 = r2
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.GeneralCachalotFeedViewModule.O0(X.0ZHL):void");
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void R0(C898510Z6o c898510Z6o) {
        List<FeedStructModel> flatList;
        ActivityTag activityTag;
        SearchResultParam searchResultParamLJIIIZ;
        String strLJ;
        Fragment fragment;
        String str;
        BusinessConfig businessConfig;
        FlatFeedModelToListHelper flatFeedModelToListHelperLJIIIIZZ;
        super.R0(c898510Z6o);
        TransmitHandler transmitHandler = JatoSearchTool.LIZ;
        JatoSearchTool.LIZ(new int[]{2, 8, 16, 1}, 1000L, JatoTrigger.ON_REFRESH);
        if (c898510Z6o != null && (flatFeedModelToListHelperLJIIIIZZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6o)) != null) {
            C898960Z8h.LIZ(flatFeedModelToListHelperLJIIIIZZ);
        }
        String searchFrom = null;
        if (c898510Z6o != null && (flatList = c898510Z6o.getFlatList()) != null && !flatList.isEmpty()) {
            if (c898510Z6o != null && (businessConfig = c898510Z6o.c) != null) {
                activityTag = businessConfig.getActivityTag();
            } else {
                activityTag = null;
            }
            String str2 = "";
            if (activityTag != null) {
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null) {
                    fragment = c0zhlB0.LIZIZ;
                } else {
                    fragment = null;
                }
                C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
                if (c880420YYzLIZ == null || (str = c880420YYzLIZ.a) == null) {
                    str = "";
                }
                activityTag.setSearchId(str);
            }
            EventBusWrapper.post(new C0Z4Z(activityTag));
            ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null && (strLJ = C897930Z4i.LJ(c0zhlB02)) != null) {
                str2 = strLJ;
            }
            iCommerceNationalTaskServiceLJJIIJZLJL.LJII(str2);
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB03)) != null) {
                searchFrom = searchResultParamLJIIIZ.getSearchFrom();
            }
            if (TextUtils.equals(searchFrom, "click_recom")) {
                C1170960gT5.LIZLLL("result_click", "general_search");
                return;
            } else {
                C1170960gT5.LIZLLL("result", "general_search");
                return;
            }
        }
        EventBusWrapper.post(new C0Z4Z(null));
    }

    @Override // X.InterfaceC897900Z4f
    public final void LJJLIL(long j, long j2) {
        C0Z65 c0z65 = this.f;
        if (c0z65 != null) {
            c0z65.Q();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public /* bridge */ /* synthetic */ void LLLF(Object obj, C1184720gpH c1184720gpH) {
        T0((C898510Z6o) obj, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final void LLIZLLLIL(int i, Function1<? super FeedModel, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.LLIZLLLIL(i, handler);
        a1(i);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public void T0(C898510Z6o data, C1184720gpH<C898510Z6o> c1184720gpH) {
        InterfaceC887430Yks interfaceC887430Yks;
        Intrinsics.checkNotNullParameter(data, "data");
        SearchRecomWordModel searchRecomWordModel = (SearchRecomWordModel) this.z.getValue();
        if (searchRecomWordModel != null) {
            searchRecomWordModel.j = null;
        }
        if (OptimizeAutoExperiment.LIZ() && (interfaceC887430Yks = (InterfaceC887430Yks) this.x.getValue()) != null) {
            interfaceC887430Yks.j0(true);
        }
        super.T0(data, c1184720gpH);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final void I(AbstractC887460Ykv<?> card, int i) {
        Intrinsics.checkNotNullParameter(card, "card");
        super.I(card, i);
        SearchRoutePageReportHelper searchRoutePageReportHelper = this.y;
        if (searchRoutePageReportHelper != null && !searchRoutePageReportHelper.LIZ) {
            QmiHandler.removeCallbacks2((Handler) searchRoutePageReportHelper.LIZLLL.getValue(), (Runnable) searchRoutePageReportHelper.LIZJ.getValue());
            ((Handler) searchRoutePageReportHelper.LIZLLL.getValue()).postDelayed((Runnable) searchRoutePageReportHelper.LIZJ.getValue(), 300L);
        }
        if (C888560Ymh.LIZ) {
            this.v = RangesKt___RangesKt.coerceAtLeast(this.v, i);
        } else {
            this.v = i;
        }
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onViewCreated(View view, Bundle bundle) {
        Context context;
        SearchEnterParam searchEnterParam;
        SearchResultParam searchResultParamLJIIIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        TransmitHandler transmitHandler = JatoSearchTool.LIZ;
        RecyclerViewAbstract recyclerViewAbstractE = e();
        if (recyclerViewAbstractE != null) {
            ((C897750Z3q) recyclerViewAbstractE).LJIILLIIL(JatoSearchTool.LJII);
        }
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Y0(context2, view);
        a1(this.r);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (context = c0zhlB0.LIZ) != null) {
            C0ZHL c0zhlB02 = B0();
            String targetTabName = null;
            if (c0zhlB02 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB02)) != null) {
                searchEnterParam = searchResultParamLJIIIZ.getSearchEnterParam();
                if (searchEnterParam != null) {
                    targetTabName = searchEnterParam.getTargetTabName();
                }
            } else {
                searchEnterParam = null;
            }
            if (Intrinsics.areEqual(targetTabName, "general")) {
                SearchLifeService.LJIIJ().LJ(context, searchEnterParam, AFLambdaS379S0000000_21.get$arr$(105));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean zPush = SceneContextTracker.push(this, "onCreateView", "business");
        super.onCreateView(inflater, viewGroup, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        Context context = null;
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            context = c0zhlB02.LIZ;
        }
        if (!((Boolean) ViewModuleNoReflectOpt.LIZ.getValue()).booleanValue() && fragmentActivity != null) {
            try {
                Object objLIZIZ = C623902Os.LIZIZ(fragmentActivity.getBaseContext(), "mThemeResource");
                Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) objLIZIZ).intValue();
                Object objLIZIZ2 = C623902Os.LIZIZ(fragmentActivity, "mThemeId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("originThemeResId= ");
                sb.append(iIntValue);
                sb.append(" , themeResIdObj= ");
                sb.append(objLIZIZ2);
                sb.append(" , context= ");
                sb.append(context);
                CachalotALog.LJ("GeneralCachalotFeedViewModule", StringBuilderCache.release(sb));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.f.gen36", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        Class[] clsArr = {C898510Z6o.class, GlobalDoodleConfig.class, GlobalConfig.class, BusinessConfig.class, SearchFilterStruct.class, SearchMixFeed.class, DynamicCardData.class};
        if (!ArraysKt___ArraysKt.contains(new Integer[]{24, 25}, Integer.valueOf(Build.VERSION.SDK_INT))) {
            Task.callInBackground(new ACallableS413S0100000_26(clsArr, 7));
        }
        C1169060gQ1.LIZIZ("VERTICAL_FRAGMENT", clsArr);
        ((ArrayList) C897860Z4b.LIZ).add(this);
    }
}
