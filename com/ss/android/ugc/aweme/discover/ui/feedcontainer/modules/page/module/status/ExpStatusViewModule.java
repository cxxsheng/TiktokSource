package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.status;

import X.C086500Ea;
import X.C098S;
import X.C0Y04;
import X.C0Y0L;
import X.C0YSH;
import X.C0Z14;
import X.C0Z4H;
import X.C0Z65;
import X.C0ZA6;
import X.C0ZA7;
import X.C0ZAB;
import X.C0ZAD;
import X.C0ZAE;
import X.C0ZAF;
import X.C0ZAG;
import X.C0ZAH;
import X.C0ZAN;
import X.C0ZFX;
import X.C0ZHL;
import X.C1165780gKj;
import X.C1175810gau;
import X.C1178160geh;
import X.C1183620gnV;
import X.C2259708mW;
import X.C869740XxR;
import X.C890840YqN;
import X.C898510Z6o;
import X.C938603ev;
import X.InterfaceC1178310gew;
import X.InterfaceC862090Xl6;
import X.InterfaceC890040Yp5;
import X.InterfaceC891850Ys0;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feed.ExpCachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ExpStatusViewModule extends StatusViewModule implements C0ZAN {
    public final C0ZAD A;
    public final C0ZAB B;
    public boolean n;
    public C0Z4H<C898510Z6o> o;
    public Drawable p;
    public DmtTextLoadingLayout q;
    public ExpCachalotFeedViewModule r;
    public C0Z65 s;

    /* renamed from: t, reason: collision with root package name */
    public C0ZA6 f9529t;
    public InterfaceC862090Xl6 u;
    public boolean v;
    public final long w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        C1183620gnV.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        ((C0ZAH) this.z.getValue()).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        U0();
    }

    public final void U0() {
        Fragment fragment;
        SearchResultParam searchResultParam;
        String searchFrom;
        C0ZHL c0zhlB0 = B0();
        Fragment fragment2 = null;
        if (c0zhlB0 != null) {
            fragment = c0zhlB0.LIZIZ;
        } else {
            fragment = null;
        }
        C0Z14 c0z14LIZ = C0YSH.LIZ(fragment);
        if (c0z14LIZ != null && (searchResultParam = c0z14LIZ.a) != null && (searchFrom = searchResultParam.getSearchFrom()) != null) {
            C0ZHL c0zhlB02 = B0();
            if (c0zhlB02 != null) {
                fragment2 = c0zhlB02.LIZIZ;
            }
            SearchFluencyMonitor searchFluencyMonitorLIZ = C890840YqN.LIZ(fragment2);
            if (searchFluencyMonitorLIZ != null) {
                HashMap map = new HashMap();
                map.put("exp_enter_from", searchFrom);
                searchFluencyMonitorLIZ.a.putAll(map);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, X.InterfaceC894620YwT
    public final void showLoading() {
        boolean z = C086500Ea.LIZ;
        if (C086500Ea.LIZ) {
            InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L0 = L0();
            if (interfaceC891850Ys0L0 != null && interfaceC891850Ys0L0.getItemCount() > 0) {
                DmtTextLoadingLayout dmtTextLoadingLayout = this.q;
                if (dmtTextLoadingLayout != null) {
                    dmtTextLoadingLayout.setBoxViewBackground(this.p);
                }
            } else {
                DmtTextLoadingLayout dmtTextLoadingLayout2 = this.q;
                if (dmtTextLoadingLayout2 != null) {
                    dmtTextLoadingLayout2.setBoxViewBackground(null);
                }
            }
        }
        super.showLoading();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0ZAD] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0ZAB] */
    public ExpStatusViewModule(StatusViewConfig statusViewConfig) {
        super(statusViewConfig);
        this.n = false;
        this.v = true;
        this.w = 250L;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 713));
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(this, 717));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(331));
        this.A = new InterfaceC1178310gew() { // from class: X.0ZAD
            @Override // X.InterfaceC1178310gew
            public final int getContainerHeight() {
                Fragment fragment;
                View view;
                C0ZHL c0zhlB0 = this.LIZ.B0();
                if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (view = fragment.getView()) != null) {
                    return view.getHeight();
                }
                return 0;
            }

            @Override // X.InterfaceC1178310gew
            public final void LIZ(FilterOption filterOption) {
                SearchResultParam searchResultParamLJIIIZ;
                Fragment fragment;
                Fragment fragment2;
                Fragment fragment3;
                SearchResultParam searchResultParamLJIIIZ2;
                SearchResultParam searchResultParam;
                Intrinsics.checkNotNullParameter(filterOption, "filterOption");
                SearchResultSessionFinishMobEvent searchResultSessionFinishMobEvent = SearchResultSessionFinishMobEvent.LJJIFFI;
                C0ZHL c0zhlB0 = this.LIZ.B0();
                Fragment fragment4 = null;
                if (c0zhlB0 != null) {
                    searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0);
                } else {
                    searchResultParamLJIIIZ = null;
                }
                C0ZHL c0zhlB02 = this.LIZ.B0();
                if (c0zhlB02 != null) {
                    fragment = c0zhlB02.LIZIZ;
                } else {
                    fragment = null;
                }
                searchResultSessionFinishMobEvent.logSearchSessionFinish(searchResultParamLJIIIZ, null, fragment);
                C0ZHL c0zhlB03 = this.LIZ.B0();
                if (c0zhlB03 != null) {
                    fragment2 = c0zhlB03.LIZIZ;
                } else {
                    fragment2 = null;
                }
                Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment");
                fragment2.getClass();
                C0ZHL c0zhlB04 = this.LIZ.B0();
                if (c0zhlB04 != null) {
                    fragment3 = c0zhlB04.LIZIZ;
                } else {
                    fragment3 = null;
                }
                Intrinsics.checkNotNull(fragment3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment");
                fragment3.getClass();
                C0ZHL c0zhlB05 = this.LIZ.B0();
                if (c0zhlB05 != null) {
                    fragment4 = c0zhlB05.LIZIZ;
                }
                C0Z14 c0z14LIZ = C0YSH.LIZ(fragment4);
                if (c0z14LIZ != null && (searchResultParam = c0z14LIZ.a) != null) {
                    searchResultParam.setSearchFrom("tab_search");
                }
                C1176270gbe.LJI(false);
                C0ZHL c0zhlB06 = this.LIZ.B0();
                if (c0zhlB06 != null && (searchResultParamLJIIIZ2 = C897930Z4i.LJIIIZ(c0zhlB06)) != null) {
                    searchResultParamLJIIIZ2.setFilterOption(filterOption);
                }
                C0Z4H<C898510Z6o> c0z4h = this.LIZ.o;
                if (c0z4h != null) {
                    c0z4h.LJJLIIIJL(new C1172030gUo(SearchRequestTrigger.EXP_FILTER_CHANGE).LIZIZ(), new HashMap());
                }
            }
        };
        this.B = new C0Y04() { // from class: X.0ZAB
            @Override // X.C0Y04
            public final void LLLIIIIL() {
                AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ;
                InterfaceC862090Xl6 interfaceC862090Xl6 = this.LIZ.u;
                if (interfaceC862090Xl6 != null) {
                    abstractC1023460cdBLJIIZILJ = interfaceC862090Xl6.LJIIZILJ();
                } else {
                    abstractC1023460cdBLJIIZILJ = null;
                }
                C562600LvD.LIZ = abstractC1023460cdBLJIIZILJ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public final C2259708mW I0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C086500Ea.LIZ) {
            C2259708mW c2259708mW = new C2259708mW(context);
            DmtTextLoadingLayout dmtTextLoadingLayout = new DmtTextLoadingLayout(c2259708mW.getContext(), null);
            this.q = dmtTextLoadingLayout;
            dmtTextLoadingLayout.setVisibility(8);
            int iLIZ = (int) C938603ev.LIZ(55);
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.setErrorViewStatus(K0());
            builderCreateDefaultBuilder.setEmptyView(J0());
            builderCreateDefaultBuilder.LJIIIZ(this.q);
            builderCreateDefaultBuilder.LJIIJ(new FrameLayout.LayoutParams(iLIZ, iLIZ, 17));
            c2259708mW.setBuilder(builderCreateDefaultBuilder);
            return c2259708mW;
        }
        return super.I0(context);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        C0Z65 c0z65;
        Object next3;
        Object next4;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof ExpCachalotFeedViewModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof ExpCachalotFeedViewModule)) {
            next = null;
        }
        this.r = (ExpCachalotFeedViewModule) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0ZA6) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0ZA6)) {
            next2 = null;
        }
        this.f9529t = (C0ZA6) next2;
        ExpCachalotFeedViewModule expCachalotFeedViewModule = this.r;
        if (expCachalotFeedViewModule != null) {
            c0z65 = expCachalotFeedViewModule.f;
        } else {
            c0z65 = null;
        }
        this.s = c0z65;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof InterfaceC862090Xl6)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof InterfaceC862090Xl6)) {
            next3 = null;
        }
        this.u = (InterfaceC862090Xl6) next3;
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 == null || (next4 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof C0Z4H) {
            obj = next4;
        }
        C0Z4H<C898510Z6o> c0z4h = (C0Z4H) obj;
        this.o = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 298));
        }
        this.p = ContextCompat.getDrawable(moduleContext.LIZ, R.drawable.__res_0x7f0856ef);
    }

    public final void T0(final C0ZAE skipPreviewedData) {
        List<FeedStructModel> flatList;
        BusinessDataItem businessDataItem;
        Integer type;
        Object data;
        List<Aweme> listEmptyList;
        int size;
        SearchResultActivity searchResultActivity;
        SearchResultFragment searchResultFragmentO4;
        C1175810gau c1175810gauVW;
        TextView textView;
        List<FeedStructModel> flatList2;
        FeedStructModel feedStructModel;
        Boolean boolValueOf;
        Integer type2;
        Intrinsics.checkNotNullParameter(skipPreviewedData, "skipPreviewedData");
        List<String> list = skipPreviewedData.LIZ.c;
        if (list != null && !list.isEmpty()) {
            this.n = true;
            FeedModel feedModelLJIJJLI = skipPreviewedData.LIZIZ.LJIJJLI();
            if (feedModelLJIJJLI != null && (flatList = feedModelLJIJJLI.getFlatList()) != null) {
                int i = 0;
                int i2 = 0;
                for (Object obj : flatList) {
                    int i3 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    FeedStructModel feedStructModel2 = (FeedStructModel) obj;
                    Intrinsics.checkNotNullParameter(feedStructModel2, "feedStructModel");
                    BusinessDataItem businessDataItem2 = feedStructModel2.getBusinessDataItem();
                    if ((businessDataItem2 != null && (type2 = businessDataItem2.getType()) != null && type2.intValue() == 999) || ((businessDataItem = feedStructModel2.getBusinessDataItem()) != null && (type = businessDataItem.getType()) != null && type.intValue() == 12)) {
                        BusinessDataItem businessDataItem3 = feedStructModel2.getBusinessDataItem();
                        if (businessDataItem3 != null) {
                            data = businessDataItem3.getData();
                        } else {
                            data = null;
                        }
                        if (data instanceof SearchDynamicPatch) {
                            listEmptyList = ((DynamicPatch) data).getAwemeList();
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                        } else if (data instanceof C0Y0L) {
                            C869740XxR c869740XxR = (C869740XxR) data;
                            if (c869740XxR.LIZ() != null) {
                                listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(c869740XxR.LIZ());
                            } else {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                        } else {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        if (listEmptyList.isEmpty()) {
                            skipPreviewedData.LIZ.c = CollectionsKt__CollectionsKt.emptyList();
                            return;
                        }
                        for (Aweme aweme : listEmptyList) {
                            List<String> list2 = skipPreviewedData.LIZ.c;
                            if (list2 != null) {
                                size = list2.size();
                            } else {
                                size = 0;
                            }
                            if (i2 < size) {
                                i2++;
                                if (aweme.getAid() != null) {
                                    List<String> list3 = skipPreviewedData.LIZ.c;
                                    if (list3 != null) {
                                        boolValueOf = Boolean.valueOf(CollectionsKt___CollectionsKt.contains(list3, aweme.getAid()));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (C098S.LIZ(boolValueOf)) {
                                    }
                                }
                                skipPreviewedData.LIZ.c = CollectionsKt__CollectionsKt.emptyList();
                                return;
                            }
                            FeedModel feedModelLJIJJLI2 = skipPreviewedData.LIZIZ.LJIJJLI();
                            if (feedModelLJIJJLI2 != null && (flatList2 = feedModelLJIJJLI2.getFlatList()) != null && (feedStructModel = flatList2.get(i)) != null) {
                                if (C0ZA7.LIZJ) {
                                    skipPreviewedData.LIZIZ.LJJIJIIJI(feedStructModel, skipPreviewedData.LIZLLL);
                                } else if (C0ZA7.LIZIZ) {
                                    skipPreviewedData.LIZIZ.O(feedStructModel, new C0ZFX() { // from class: X.0ZAK
                                        @Override // X.C0ZFX
                                        public final int LIZ(int i4) {
                                            return skipPreviewedData.LIZLLL;
                                        }
                                    });
                                }
                            }
                            skipPreviewedData.LIZ.c = CollectionsKt__CollectionsKt.emptyList();
                            Activity activity = skipPreviewedData.LJI;
                            if (!(activity instanceof SearchResultActivity) || (searchResultActivity = (SearchResultActivity) activity) == null || (searchResultFragmentO4 = searchResultActivity.o4()) == null || (c1175810gauVW = searchResultFragmentO4.VW()) == null) {
                                return;
                            }
                            C0ZAH c0zah = skipPreviewedData.LJII;
                            int i4 = skipPreviewedData.LJIIIIZZ;
                            String text = skipPreviewedData.LJIIIZ;
                            int i5 = skipPreviewedData.LJ;
                            int i6 = skipPreviewedData.LJFF;
                            long j = skipPreviewedData.LJIIJ;
                            if (c1175810gauVW.getContext() == null || !Objects.equals(c1175810gauVW.CV(i4), c1175810gauVW.CV(c1175810gauVW.w))) {
                                return;
                            }
                            Context context = c1175810gauVW.getContext();
                            c0zah.getClass();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(text, "text");
                            c0zah.LIZ();
                            c0zah.setContentView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d31e4, (ViewGroup) null));
                            View contentView = c0zah.getContentView();
                            if (contentView != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.text)) != null) {
                                textView.setText(text);
                            }
                            c0zah.setAnimationStyle(R.style.__res_0x7f120aab);
                            c0zah.LIZ = UIUtils.getScreenWidth(context);
                            DmtTabLayout anchorView = c1175810gauVW.f2986m;
                            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorView, iArr);
                            c0zah.getContentView().measure(0, 0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c0zah, anchorView, 0, ((c0zah.LIZ / 2) - (c0zah.getContentView().getMeasuredWidth() / 2)) + i5, iArr[1] + anchorView.getHeight() + i6);
                            c0zah.LIZIZ.postDelayed(c0zah.LIZJ, j);
                            return;
                        }
                    }
                    i = i3;
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        ExpCachalotFeedViewModule expCachalotFeedViewModule = this.r;
        if (expCachalotFeedViewModule != null) {
            expCachalotFeedViewModule.f(InterfaceC890040Yp5.class, new ALambdaS852S0100000_21(this, 714));
        }
        ExpCachalotFeedViewModule expCachalotFeedViewModule2 = this.r;
        if (expCachalotFeedViewModule2 != null) {
            expCachalotFeedViewModule2.f(InterfaceC1178310gew.class, new ALambdaS852S0100000_21(this, 715));
        }
        ExpCachalotFeedViewModule expCachalotFeedViewModule3 = this.r;
        if (expCachalotFeedViewModule3 != null) {
            expCachalotFeedViewModule3.f(C0Y04.class, new ALambdaS852S0100000_21(this, 716));
        }
        if (!C0ZA7.LIZ) {
            SearchTabStatusViewModel searchTabStatusViewModel = (SearchTabStatusViewModel) this.x.getValue();
            C1178160geh c1178160geh = (C1178160geh) this.y.getValue();
            C0ZAH c0zah = (C0ZAH) this.z.getValue();
            C0ZHL c0zhlB0 = B0();
            if (c0zhlB0 != null) {
                fragment = c0zhlB0.LIZIZ;
            } else {
                fragment = null;
            }
            Intrinsics.checkNotNull(fragment);
            C0ZAG.LIZ(new C0ZAF(searchTabStatusViewModel, c1178160geh, c0zah, fragment, C1165780gKj.LIZIZ("image")), this);
        }
        if (C0ZA7.LIZJ) {
            C0Z65 c0z65 = this.s;
            if (c0z65 != null) {
                c0z65.l();
                return;
            }
            return;
        }
        C0Z65 c0z652 = this.s;
        if (c0z652 != null) {
            c0z652.A();
        }
        C0Z65 c0z653 = this.s;
        if (c0z653 == null) {
            return;
        }
        c0z653.C();
    }
}
