package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar;

import X.C0YZN;
import X.C0Z12;
import X.C0Z1B;
import X.C0Z2H;
import X.C0Z4H;
import X.C0Z8Z;
import X.C0ZDW;
import X.C0ZHL;
import X.C1168140gOX;
import X.C1172030gUo;
import X.C1178580gfN;
import X.C1182980gmT;
import X.C1184710gpG;
import X.C1184720gpH;
import X.C2020907p6;
import X.C223600mt;
import X.C874120YAt;
import X.C877210YMq;
import X.C888640Ymp;
import X.C897930Z4i;
import X.C898510Z6o;
import X.C899580ZAr;
import X.C899600ZAt;
import X.C900160ZCx;
import X.C900880ZFr;
import X.InterfaceC1179700ghB;
import X.InterfaceC883580Yef;
import X.InterfaceC897950Z4k;
import X.InterfaceC899590ZAs;
import Y.AObjectS159S0100000_21;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.absettings.SearchGuideSearchBindSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchGuideSearchShowExperiment;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.GlobalConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar.GuideSearchModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultSessionFinishMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class GuideSearchModule extends BaseModule implements InterfaceC883580Yef, InterfaceC1179700ghB {
    public GuideSearchHeadView e;
    public C899600ZAt f;
    public boolean g;
    public boolean h;
    public final C2020907p6 d = new C2020907p6(0);
    public final HashSet<Function1<Integer, Unit>> i = new HashSet<>();

    public final void K0() {
        AppBarLayout.LayoutParams layoutParams;
        J0(false);
        boolean z = C223600mt.LIZ;
        if (!C223600mt.LIZ) {
            GuideSearchHeadView guideSearchHeadView = this.e;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (guideSearchHeadView != null) {
                layoutParams2 = guideSearchHeadView.getLayoutParams();
            }
            if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.setScrollFlags(20);
                GuideSearchHeadView guideSearchHeadView2 = this.e;
                if (guideSearchHeadView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(guideSearchHeadView2, layoutParams);
                }
            }
        }
    }

    @Override // X.InterfaceC883580Yef
    public final void M(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.add(listener);
    }

    public final void J0(boolean z) {
        ViewTreeObserver viewTreeObserver;
        int measuredHeight;
        if (z) {
            GuideSearchHeadView guideSearchHeadView = this.e;
            if (guideSearchHeadView != null) {
                guideSearchHeadView.setVisibility(0);
            }
            GuideSearchHeadView guideSearchHeadView2 = this.e;
            if (guideSearchHeadView2 != null) {
                viewTreeObserver = guideSearchHeadView2.getViewTreeObserver();
            } else {
                viewTreeObserver = null;
            }
            GuideSearchHeadView guideSearchHeadView3 = this.e;
            if (guideSearchHeadView3 != null && guideSearchHeadView3.isAttachedToWindow()) {
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0ZAq
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        int height;
                        ViewTreeObserver viewTreeObserver2;
                        GuideSearchHeadView guideSearchHeadView4 = this.a.e;
                        if (guideSearchHeadView4 != null && (viewTreeObserver2 = guideSearchHeadView4.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        GuideSearchModule guideSearchModule = this.a;
                        Iterator<Function1<Integer, Unit>> it = guideSearchModule.i.iterator();
                        while (it.hasNext()) {
                            Function1<Integer, Unit> next = it.next();
                            GuideSearchHeadView guideSearchHeadView5 = guideSearchModule.e;
                            if (guideSearchHeadView5 != null) {
                                height = guideSearchHeadView5.getHeight();
                            } else {
                                height = 0;
                            }
                            next.invoke(Integer.valueOf(height));
                        }
                    }
                };
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
                    return;
                }
                return;
            }
            Iterator<Function1<Integer, Unit>> it = this.i.iterator();
            while (it.hasNext()) {
                Function1<Integer, Unit> next = it.next();
                GuideSearchHeadView guideSearchHeadView4 = this.e;
                if (guideSearchHeadView4 != null) {
                    measuredHeight = guideSearchHeadView4.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                next.invoke(Integer.valueOf(measuredHeight));
            }
            return;
        }
        GuideSearchHeadView guideSearchHeadView5 = this.e;
        if (guideSearchHeadView5 != null) {
            guideSearchHeadView5.setVisibility(8);
        }
        Iterator<Function1<Integer, Unit>> it2 = this.i.iterator();
        while (it2.hasNext()) {
            it2.next().invoke(0);
        }
    }

    public final void L0(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        AppBarLayout.LayoutParams layoutParams2;
        if (SearchGuideSearchShowExperiment.LIZ() && z && this.h) {
            J0(false);
        } else {
            J0(true);
        }
        if (!C223600mt.LIZ) {
            GuideSearchHeadView guideSearchHeadView = this.e;
            if (guideSearchHeadView != null) {
                layoutParams = guideSearchHeadView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof AppBarLayout.LayoutParams) && (layoutParams2 = (AppBarLayout.LayoutParams) layoutParams) != null) {
                layoutParams2.setScrollFlags(21);
                GuideSearchHeadView guideSearchHeadView2 = this.e;
                if (guideSearchHeadView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(guideSearchHeadView2, layoutParams2);
                }
            }
        }
        GuideSearchHeadView guideSearchHeadView3 = this.e;
        if (guideSearchHeadView3 != null) {
            Function0<Unit> trendingShowMobFunc = guideSearchHeadView3.getTrendingShowMobFunc();
            if (trendingShowMobFunc != null) {
                trendingShowMobFunc.invoke();
            }
            guideSearchHeadView3.setTrendingShowMobFunc(null);
            Function0<Unit> trendingWordsMaskShowMobFunc = guideSearchHeadView3.getTrendingWordsMaskShowMobFunc();
            if (trendingWordsMaskShowMobFunc != null) {
                trendingWordsMaskShowMobFunc.invoke();
            }
            guideSearchHeadView3.setTrendingWordsMaskShowMobFunc(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.ViewGroup, android.widget.FrameLayout] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0ZHL c0zhlB0 = B0();
        Object obj = null;
        if (c0zhlB0 != null) {
            Iterator it = c0zhlB0.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 instanceof InterfaceC899590ZAs) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC899590ZAs)) {
                next2 = null;
            }
            InterfaceC899590ZAs interfaceC899590ZAs = (InterfaceC899590ZAs) next2;
            if (interfaceC899590ZAs != null) {
                GuideSearchHeadView guideSearchHeadView = new GuideSearchHeadView(c0zhlB0.LIZ);
                guideSearchHeadView.k = Integer.valueOf(C0YZN.LIZ(c0zhlB0));
                this.e = guideSearchHeadView;
                guideSearchHeadView.setItemClickListener(this);
                if (C223600mt.LIZ) {
                    ?? frameLayout = new FrameLayout(c0zhlB0.LIZ);
                    frameLayout.addView(guideSearchHeadView, new ViewGroup.LayoutParams(-1, -2));
                    guideSearchHeadView = frameLayout;
                }
                interfaceC899590ZAs.c0(guideSearchHeadView, 21);
                K0();
            }
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            Iterator it2 = c0zhlB02.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next instanceof C0Z4H) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C0Z4H) {
                obj = next;
            }
            C0Z4H c0z4h = (C0Z4H) obj;
            if (c0z4h != null) {
                c0z4h.LJJJJJ(c0zhlB02.LIZIZ, new AObjectS159S0100000_21(this, 247));
                c0z4h.LJJIIZI(c0zhlB02.LIZIZ, new AObjectS159S0100000_21(this, 248));
            }
        }
    }

    public final void I0(C1184720gpH<C898510Z6o> c1184720gpH) {
        PageConfig pageConfig;
        String str;
        C898510Z6o c898510Z6o;
        GlobalConfig globalConfig;
        List<GuideSearchWord> guideSearchWordList;
        C898510Z6o c898510Z6o2;
        BusinessConfig businessConfig;
        String editText;
        C0Z2H c0z2h;
        ChunkStreamSignal chunkStreamSignal;
        C0Z2H c0z2h2;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            C0ZHL c0zhlB02 = B0();
            String str2 = null;
            if (c0zhlB02 != null) {
                pageConfig = c0zhlB02.LJ;
            } else {
                pageConfig = null;
            }
            if ((pageConfig instanceof C0Z2H) && (c0z2h2 = (C0Z2H) pageConfig) != null) {
                str = c0z2h2.LIZLLL;
            } else {
                str = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(str, "general");
            if (!SearchGuideSearchShowExperiment.LIZ() && (c1184720gpH instanceof C1184710gpG) && (chunkStreamSignal = ((C1184710gpG) c1184720gpH).LJ) != ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_HIT && chunkStreamSignal != ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_MISS) {
                return;
            }
            if (((Boolean) SearchGuideSearchBindSettings.LIZIZ.getValue()).booleanValue() && zAreEqual && c1184720gpH.LIZLLL == ResponseType.COMMON) {
                return;
            }
            SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(c0zhlB0.LIZJ);
            if (searchEnterParamLJIJJLI != null && TextUtils.equals(searchEnterParamLJIJJLI.getEnterSearchFrom(), "homepage_fresh")) {
                return;
            }
            SearchResultParam searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB0);
            if ((searchResultParamLJIIIZ == null || !searchResultParamLJIIIZ.fromGuideSearch() || Intrinsics.areEqual(searchResultParamLJIIIZ.getEnterMethod(), "switch_tab")) && (c898510Z6o = c1184720gpH.LIZIZ) != null && (globalConfig = c898510Z6o.b) != null && (guideSearchWordList = globalConfig.getGuideSearchWordList()) != null && (c898510Z6o2 = c1184720gpH.LIZIZ) != null && (businessConfig = c898510Z6o2.c) != null) {
                GuideSearchWordsExtra guideSearchWordsExtra = businessConfig.getGuideSearchWordsExtra();
                GuideSearchHeadView guideSearchHeadView = this.e;
                if (guideSearchHeadView != null) {
                    guideSearchHeadView.LJIIJ();
                }
                if (Intrinsics.areEqual(globalConfig.getHiddenFilter(), Boolean.TRUE)) {
                    K0();
                    return;
                }
                if (this.f == null) {
                    this.f = new C899600ZAt(c0zhlB0.LIZJ);
                }
                C899600ZAt c899600ZAt = this.f;
                if (c899600ZAt != null) {
                    editText = c899600ZAt.getEditText();
                } else {
                    editText = "";
                }
                this.g = true;
                this.h = Intrinsics.areEqual(globalConfig.getHideGuideSearchWords(), ProfileManager.VERSION);
                GuideSearchHeadView guideSearchHeadView2 = this.e;
                if (guideSearchHeadView2 != null) {
                    PageConfig pageConfig2 = c0zhlB0.LJ;
                    if ((pageConfig2 instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig2) != null) {
                        str2 = c0z2h.LIZJ;
                    }
                    guideSearchHeadView2.LIZLLL(guideSearchWordList, guideSearchWordsExtra, null, editText, str2, Intrinsics.areEqual(globalConfig.getHideGuideSearchWords(), ProfileManager.VERSION), zAreEqual);
                }
                if ((SearchGuideSearchShowExperiment.LIZ() && !zAreEqual) || !SearchGuideSearchShowExperiment.LIZ()) {
                    if (SearchGuideSearchShowExperiment.LIZ()) {
                        L0(true);
                    } else {
                        L0(zAreEqual);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1179700ghB
    public final void Cl(GuideSearchWord guideSearchWord, GuideSearchWordsExtra guideSearchWordsExtra, FilterOption filterOption) {
        FragmentActivity fragmentActivity;
        ActivityResultCaller activityResultCaller;
        InterfaceC897950Z4k interfaceC897950Z4k;
        SearchResultParam searchResultParamUT;
        Fragment fragment;
        String editText;
        String str;
        ActivityResultCaller activityResultCaller2;
        Object obj;
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC897950Z4k interfaceC897950Z4k2;
        SearchCommonMobParam searchCommonMobParamLIZ;
        Intrinsics.checkNotNullParameter(guideSearchWord, "guideSearchWord");
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null) {
            C0ZDW c0zdwLIZ = C888640Ymp.LIZ(fragmentActivity);
            if (this.f == null) {
                this.f = new C899600ZAt(fragmentActivity);
            }
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null) {
                activityResultCaller = c0zhlB03.LIZIZ;
            } else {
                activityResultCaller = null;
            }
            if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null && (searchResultParamUT = interfaceC897950Z4k.UT()) != null) {
                C900880ZFr c900880ZFr = (C900880ZFr) ViewModelProviders.of(fragmentActivity).get(C900880ZFr.class);
                SearchResultSessionFinishMobEvent searchResultSessionFinishMobEvent = SearchResultSessionFinishMobEvent.LJJIFFI;
                C0ZHL c0zhlB04 = B0();
                if (c0zhlB04 != null) {
                    fragment = c0zhlB04.LIZIZ;
                } else {
                    fragment = null;
                }
                searchResultSessionFinishMobEvent.logSearchSessionFinish(searchResultParamUT, null, fragment);
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ != null && iSearchBusinessServiceLIZIZ.LJJIII() != null) {
                    SearchResultSessionFinishMobEvent.LJJII = System.currentTimeMillis();
                }
                C899600ZAt c899600ZAt = this.f;
                if (c899600ZAt != null) {
                    editText = c899600ZAt.getEditText();
                } else {
                    editText = "";
                }
                String strLIZJ = C900160ZCx.LIZJ(guideSearchWord, guideSearchWordsExtra, editText);
                String guideSearchBaseWord = searchResultParamUT.getGuideSearchBaseWord();
                Intrinsics.checkNotNullExpressionValue(guideSearchBaseWord, "getGuideSearchBaseWord(...)");
                String strLIZ = C900160ZCx.LIZ(guideSearchWord, guideSearchWordsExtra, guideSearchBaseWord);
                FilterOption value = c900880ZFr.b.getValue();
                SearchHistory searchHistory = new SearchHistory(strLIZJ, 0);
                searchHistory.LJIJJLI("guide_search");
                if (this.d.LIZ) {
                    if (C1168140gOX.LJII(searchResultParamUT.getSearchEnterParam())) {
                        SearchHistoryManager.LJ(searchResultParamUT.getSearchEnterParam()).LJI(searchHistory);
                    } else {
                        SearchHistoryManager.LJI(ProfileManager.VERSION).LJI(searchHistory);
                    }
                }
                SearchResultParam searchResultParam = new SearchResultParam();
                searchResultParam.setKeyword(strLIZJ);
                searchResultParam.setEnterMethod("guide_search");
                searchResultParam.setGuideSearchBaseWord(strLIZ);
                searchResultParam.setSearchFrom("guide_search");
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                if (iSearchCommonMobParamProviderLIZ != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) != null) {
                    str = searchCommonMobParamLIZ.LIZ;
                } else {
                    str = null;
                }
                searchResultParam.setQrecImprId(str);
                searchResultParam.setQrecQueryId(guideSearchWord.getId());
                Intrinsics.checkNotNull(searchResultParam);
                C900160ZCx.LIZLLL(guideSearchWordsExtra, searchResultParamUT, searchResultParam);
                searchResultParam.setDoubleColumnMode(searchResultParamUT.getDoubleColumnMode());
                searchResultParam.setDoubleColumnModeScene(searchResultParamUT.getDoubleColumnModeScene());
                C0ZHL c0zhlB05 = B0();
                if (c0zhlB05 != null) {
                    activityResultCaller2 = c0zhlB05.LIZIZ;
                } else {
                    activityResultCaller2 = null;
                }
                if ((activityResultCaller2 instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k2 = (InterfaceC897950Z4k) activityResultCaller2) != null) {
                    interfaceC897950Z4k2.vQ(searchResultParam);
                }
                c900880ZFr.d.setValue(searchResultParam);
                String strLIZIZ = C900160ZCx.LIZIZ(guideSearchWord, guideSearchWordsExtra, editText);
                if (strLIZIZ != null) {
                    C900880ZFr.Yk1(c900880ZFr, strLIZIZ, 6);
                }
                if (value != null && value.hasSelection()) {
                    searchResultParam.setFilterOption(value);
                } else if (filterOption != null) {
                    searchResultParam.setFilterOption(filterOption);
                }
                C0ZHL c0zhlB06 = B0();
                if (c0zhlB06 != null) {
                    searchResultParam.setIndex(C0YZN.LIZ(c0zhlB06));
                }
                if (C0Z8Z.LIZ()) {
                    C899600ZAt c899600ZAt2 = this.f;
                    if (c899600ZAt2 != null) {
                        String keyword = searchResultParam.getKeyword();
                        Intrinsics.checkNotNullExpressionValue(keyword, "getKeyword(...)");
                        c899600ZAt2.LIZ(new C899580ZAr(keyword, null, null, 6));
                    }
                } else {
                    C899600ZAt c899600ZAt3 = this.f;
                    if (c899600ZAt3 != null) {
                        String guideSearchBaseWord2 = searchResultParam.getGuideSearchBaseWord();
                        Intrinsics.checkNotNullExpressionValue(guideSearchBaseWord2, "getGuideSearchBaseWord(...)");
                        String keyword2 = searchResultParam.getKeyword();
                        Intrinsics.checkNotNullExpressionValue(keyword2, "getKeyword(...)");
                        obj = null;
                        c899600ZAt3.LIZ(new C899580ZAr(guideSearchBaseWord2, null, keyword2, 2));
                    }
                    C0Z1B.LIZIZ(fragmentActivity, new ALambdaS494S0200000_21(guideSearchWord, c0zdwLIZ, 35));
                    C1182980gmT.LIZ.getClass();
                    C1182980gmT.LJIIJJI(2, null, null, 0L);
                    c0zhlB0 = B0();
                    if (c0zhlB0 == null && (c874120YAt = c0zhlB0.LIZLLL) != null) {
                        Iterator<T> it = c874120YAt.LIZIZ().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (next instanceof C0Z12) {
                                    break;
                                }
                            } else {
                                next = obj;
                                break;
                            }
                        }
                        if (next instanceof C0Z12) {
                            obj = next;
                        }
                        C0Z12 c0z12 = (C0Z12) obj;
                        if (c0z12 != null) {
                            HashMap<String, Object> map = new HashMap<>();
                            map.put("search_source", "guide_search");
                            map.put("keyword", strLIZJ);
                            C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.CLICK_GUIDE_SEARCH_WORD);
                            c1172030gUo.LIZLLL(strLIZJ);
                            c1172030gUo.LJ("guide_search");
                            c0z12.c(map, c1172030gUo.LIZIZ());
                            return;
                        }
                        return;
                    }
                }
                obj = null;
                C0Z1B.LIZIZ(fragmentActivity, new ALambdaS494S0200000_21(guideSearchWord, c0zdwLIZ, 35));
                C1182980gmT.LIZ.getClass();
                C1182980gmT.LJIIJJI(2, null, null, 0L);
                c0zhlB0 = B0();
                if (c0zhlB0 == null) {
                }
            }
        }
    }
}
