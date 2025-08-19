package com.ss.android.ugc.aweme.discover.commodity.holder.selects;

import X.C015G;
import X.C0YN2;
import X.C0ZEB;
import X.C0ZF0;
import X.C0ZK9;
import X.C1171300gTd;
import X.C1176270gbe;
import X.C1178790gfi;
import X.C1181590gkE;
import X.C1182650glw;
import X.C1182760gm7;
import X.C1182930gmO;
import X.C1187770guC;
import X.C1188020gub;
import X.C899580ZAr;
import X.C938603ev;
import X.InterfaceC1182630glu;
import X.InterfaceC1182950gmQ;
import X.InterfaceC1182960gmR;
import Y.ASListenerS16S0100000_26;
import Y.ASListenerS2S0300000_26;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.status.UIInfoStatus;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardDialog;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public class SelectStatusViewModel extends ViewModel implements C0ZF0, C0ZK9 {
    public static final float o = C938603ev.LIZ(375);
    public String a;
    public WeakReference<InterfaceC1182630glu> c;
    public SearchKeywordViewModel e;
    public WeakReference<InterfaceC1182950gmQ> g;
    public SearchResultParam h;
    public boolean i;
    public ASListenerS16S0100000_26 j;
    public ASListenerS2S0300000_26 k;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<CachalotContext> f9388m;
    public Function0<String> n;
    public int b = 1;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(158));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS324S0000000_26.get$arr$(159));
    public boolean l = true;

    @Override // X.C0ZF0
    public final void GH0() {
    }

    @Override // X.C0ZK9
    public final void d60() {
    }

    @Override // X.C0ZFY
    public final void dV() {
        this.l = true;
    }

    @Override // X.C0ZK9
    public final void iT0() {
    }

    @Override // X.C0ZK9
    public final WeakReference<InterfaceC1182950gmQ> WK0() {
        return this.g;
    }

    @Override // X.C0ZK9
    public final UIInfoStatus Lw() {
        return ((C1182760gm7) this.d.getValue()).LIZ;
    }

    @Override // X.C0ZF0
    public final void LJJIIZ() {
        String searchFrom;
        SearchResultParam searchResultParam = this.h;
        if (searchResultParam != null) {
            searchFrom = searchResultParam.getSearchFrom();
        } else {
            searchFrom = null;
        }
        if (!Intrinsics.areEqual(searchFrom, "tab_search")) {
            this.l = true;
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        CachalotContext cachalotContext;
        super.onCleared();
        WeakReference<CachalotContext> weakReference = this.f9388m;
        if (weakReference != null && (cachalotContext = weakReference.get()) != null) {
            C0ZEB.LIZJ(cachalotContext, this);
        }
    }

    @Override // X.C0ZK9
    public final void LJJJJI() {
        Iterator it = ((List) this.f.getValue()).iterator();
        while (it.hasNext()) {
            InterfaceC1182960gmR interfaceC1182960gmR = (InterfaceC1182960gmR) ((Reference) it.next()).get();
            if (interfaceC1182960gmR != null) {
                interfaceC1182960gmR.LJJJJI();
            }
        }
    }

    public final int Yk1() {
        InterfaceC1182630glu interfaceC1182630glu;
        View viewLIZLLL;
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        View viewQ;
        View bottomSheetView;
        WeakReference<InterfaceC1182630glu> weakReference = this.c;
        if (weakReference != null && (interfaceC1182630glu = weakReference.get()) != null && (viewLIZLLL = interfaceC1182630glu.LIZLLL()) != null) {
            WeakReference<InterfaceC1182950gmQ> weakReference2 = this.g;
            if (weakReference2 != null && (interfaceC1182950gmQ = weakReference2.get()) != null && (viewQ = interfaceC1182950gmQ.q()) != null) {
                if (C1182930gmO.LIZ(viewLIZLLL).isKiwiFruitMode() && (bottomSheetView = C1182930gmO.LIZ(viewLIZLLL).getBottomSheetView(viewLIZLLL)) != null) {
                    viewLIZLLL = bottomSheetView;
                }
                return viewLIZLLL.getHeight() - ((C0YN2.LIZLLL(viewQ)[1] - C0YN2.LIZLLL(viewLIZLLL)[1]) + viewQ.getHeight());
            }
            return viewLIZLLL.getHeight();
        }
        return 0;
    }

    @Override // X.C0ZK9
    public final void GK0(String str) {
        this.a = str;
    }

    @Override // X.C0ZK9
    public final void az(int i) {
        this.b = i;
    }

    @Override // X.C0ZK9
    public final void AQ(WeakReference<InterfaceC1182950gmQ> weakReference) {
        if (weakReference == null) {
            return;
        }
        this.g = weakReference;
    }

    @Override // X.C0ZK9
    public final void dv0(Function0<String> getter) {
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.n = getter;
    }

    @Override // X.C0ZK9
    public final void Ku(String str) {
        C1182760gm7 c1182760gm7 = (C1182760gm7) this.d.getValue();
        c1182760gm7.getClass();
        UIInfoStatus uIInfoStatus = new UIInfoStatus();
        uIInfoStatus.setFormat(str);
        c1182760gm7.LIZ = uIInfoStatus;
    }

    @Override // X.C0ZK9
    public final void A9(Integer num) {
        Iterator it = ((List) this.f.getValue()).iterator();
        while (it.hasNext()) {
            InterfaceC1182960gmR interfaceC1182960gmR = (InterfaceC1182960gmR) ((Reference) it.next()).get();
            if (interfaceC1182960gmR != null) {
                interfaceC1182960gmR.A9(num);
            }
        }
    }

    public final boolean bl1(float f) {
        WeakReference<InterfaceC1182950gmQ> weakReference;
        View viewLJI;
        InterfaceC1182630glu interfaceC1182630glu;
        if (C015G.LIZ() && (weakReference = this.g) != null && weakReference.get() != null) {
            int iYk1 = Yk1();
            WeakReference<InterfaceC1182630glu> weakReference2 = this.c;
            if (weakReference2 != null && (interfaceC1182630glu = weakReference2.get()) != null) {
                viewLJI = interfaceC1182630glu.LJI();
            } else {
                viewLJI = null;
            }
            if (iYk1 >= f && viewLJI != null) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void dl1(float f) {
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        View viewO;
        InterfaceC1182950gmQ interfaceC1182950gmQ2;
        WeakReference<InterfaceC1182950gmQ> weakReference = this.g;
        int height = 0;
        if (weakReference != null && (interfaceC1182950gmQ2 = weakReference.get()) != null && interfaceC1182950gmQ2.k()) {
            if (bl1(f)) {
                cl1(f, 0, true);
            }
        } else {
            WeakReference<InterfaceC1182950gmQ> weakReference2 = this.g;
            if (weakReference2 != null && (interfaceC1182950gmQ = weakReference2.get()) != null && (viewO = interfaceC1182950gmQ.o()) != null) {
                height = viewO.getHeight();
            }
            cl1(f, -height, true);
        }
    }

    @Override // X.C0ZK9
    public final void sb(int i) {
        Iterator it = ((List) this.f.getValue()).iterator();
        while (it.hasNext()) {
            InterfaceC1182960gmR interfaceC1182960gmR = (InterfaceC1182960gmR) ((Reference) it.next()).get();
            if (interfaceC1182960gmR != null) {
                interfaceC1182960gmR.sb(i);
            }
        }
    }

    public final void Zk1(ViewModel searchKeywordViewModel, InterfaceC1182630glu selectsHost) {
        Intrinsics.checkNotNullParameter(searchKeywordViewModel, "searchKeywordViewModel");
        Intrinsics.checkNotNullParameter(selectsHost, "selectsHost");
        al1((SearchKeywordViewModel) searchKeywordViewModel, selectsHost);
    }

    public final void al1(SearchKeywordViewModel searchKeywordViewModel, InterfaceC1182630glu selectsHost) {
        Intrinsics.checkNotNullParameter(searchKeywordViewModel, "searchKeywordViewModel");
        Intrinsics.checkNotNullParameter(selectsHost, "selectsHost");
        this.e = searchKeywordViewModel;
        this.c = new WeakReference<>(selectsHost);
    }

    public final void el1(boolean z, SearchResultParam searchResultParam) throws JSONException {
        boolean zIsFromCommodityGuideSearch;
        SearchKeywordViewModel searchKeywordViewModel;
        NextLiveData<C899580ZAr> nextLiveDataYk1;
        C899580ZAr value;
        String str;
        String strInvoke;
        String str2;
        SearchEnterParam searchEnterParam;
        InterfaceC1182630glu interfaceC1182630glu;
        UIInfoStatus uIInfoStatusLw;
        InterfaceC1182630glu interfaceC1182630glu2;
        Fragment fragment;
        String passThrough;
        Map<String, Object> ecomBtmMap;
        boolean z2;
        SearchResultParam searchResultParam2;
        List<String> arrayList;
        SearchResultParam searchResultParam3;
        List<String> arrayList2;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        SearchResultParam searchResultParam4 = this.h;
        if (searchResultParam4 != null) {
            zIsFromCommodityGuideSearch = searchResultParam4.isFromCommodityGuideSearch();
        } else {
            zIsFromCommodityGuideSearch = false;
        }
        if ((zIsFromCommodityGuideSearch && !TextUtils.isEmpty(null)) || (searchKeywordViewModel = this.e) == null || (nextLiveDataYk1 = searchKeywordViewModel.Yk1()) == null || (value = nextLiveDataYk1.getValue()) == null || (str = value.LIZ) == null) {
            return;
        }
        Function0<String> function0 = this.n;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        searchResultParam.setOriginSearchId(strInvoke);
        if (!z) {
            str2 = "tab_search";
        } else {
            str2 = "by_sort";
        }
        searchResultParam.setSearchFrom(str2);
        searchResultParam.setKeyword(str);
        SearchResultParam searchResultParam5 = this.h;
        if (searchResultParam5 != null) {
            searchEnterParam = searchResultParam5.getSearchEnterParam();
        } else {
            searchEnterParam = null;
        }
        if (C1178790gfi.LIZIZ(searchEnterParam) && (searchResultParam3 = this.h) != null && searchResultParam3.getKeywordList() != null) {
            SearchResultParam searchResultParam6 = this.h;
            if (searchResultParam6 == null || (arrayList2 = searchResultParam6.getKeywordList()) == null) {
                arrayList2 = new ArrayList<>();
            }
            searchResultParam.setKeywordList(arrayList2);
        }
        if (searchResultParam.fromHangingWordSearch() && (searchResultParam2 = this.h) != null && searchResultParam2.getKeywordList() != null) {
            SearchResultParam searchResultParam7 = this.h;
            if (searchResultParam7 == null || (arrayList = searchResultParam7.getKeywordList()) == null) {
                arrayList = new ArrayList<>();
            }
            searchResultParam.setKeywordList(arrayList);
        }
        searchResultParam.getCommodityResultParam().setOriginSearchId(searchResultParam.getOriginSearchId());
        WeakReference<InterfaceC1182630glu> weakReference = this.c;
        if (weakReference != null && (interfaceC1182630glu2 = weakReference.get()) != null && (fragment = interfaceC1182630glu2.getFragment()) != null) {
            if (!fragment.isDetached() && fragment.getActivity() != null) {
                SelectInfo selectInfo = C1187770guC.LIZIZ(fragment).a;
                if (selectInfo == null || (passThrough = selectInfo.getPassThrough()) == null) {
                    passThrough = "";
                }
                searchResultParam.getCommodityResultParam().setSearchFromSort(z);
                CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
                SearchResultParam searchResultParam8 = this.h;
                if (searchResultParam8 != null) {
                    ecomBtmMap = searchResultParam8.getEcomBtmMap();
                } else {
                    ecomBtmMap = null;
                }
                commodityResultParam.setEcomBtmMap(ecomBtmMap);
                ArrayList arrayList3 = new ArrayList();
                if (C1181590gkE.LIZ && C1182650glw.LIZ(fragment) != null) {
                    arrayList3.addAll(C1188020gub.Zk1(C1187770guC.LIZIZ(fragment)));
                }
                SelectStatusHelper selectStatusHelper = C1187770guC.LIZIZ(fragment).l;
                GoodFilterBoardDialog goodFilterBoardDialog = C1187770guC.LIZIZ(fragment).h;
                if (goodFilterBoardDialog != null && goodFilterBoardDialog.isShowing()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String strLIZLLL = selectStatusHelper.LIZLLL(null, !z2);
                CommodityResultParam commodityResultParam2 = searchResultParam.getCommodityResultParam();
                Intrinsics.checkNotNullExpressionValue(commodityResultParam2, "getCommodityResultParam(...)");
                searchResultParam.getCommodityResultParam().setSortParams(C1171300gTd.LIZ(strLIZLLL, commodityResultParam2, searchResultParam, C1176270gbe.LJIIZILJ, searchResultParam.getOriginSearchId(), passThrough, arrayList3));
                searchResultParam.getCommodityResultParam().setFilterOptionTotalList(C1187770guC.LIZIZ(fragment).l.getFilterTotalListForMob());
                searchResultParam.setRebackParams(C1187770guC.LIZIZ(fragment).l.LJFF());
            } else {
                return;
            }
        }
        if (searchResultParam.getCommodityResultParam().getClearLastFormat() && (uIInfoStatusLw = Lw()) != null) {
            uIInfoStatusLw.setFormat(null);
        }
        searchResultParam.setNeedCorrect(this.b);
        if (zIsFromCommodityGuideSearch) {
            searchResultParam.getCommodityResultParam().setNeedAppendGuideSearchWord(Boolean.valueOf(zIsFromCommodityGuideSearch));
            searchResultParam.getCommodityResultParam().setGuideSearchWord(null);
            searchResultParam.setIsFromCommodityGuideSearch(zIsFromCommodityGuideSearch);
        }
        String str3 = searchResultParam.scrollTo;
        if (str3 != null) {
            if (Intrinsics.areEqual(str3, "to_filter")) {
                dl1(o);
            } else if (Intrinsics.areEqual(searchResultParam.scrollTo, "to_sort")) {
                cl1(o, 0, false);
            }
        } else if (Intrinsics.areEqual(searchResultParam.getSearchFrom(), "tab_search")) {
            dl1(o);
        } else {
            cl1(o, 0, false);
        }
        WeakReference<InterfaceC1182630glu> weakReference2 = this.c;
        if (weakReference2 != null && (interfaceC1182630glu = weakReference2.get()) != null) {
            interfaceC1182630glu.LIZJ(searchResultParam);
        }
        Iterator it = ((List) this.f.getValue()).iterator();
        while (it.hasNext()) {
            InterfaceC1182960gmR interfaceC1182960gmR = (InterfaceC1182960gmR) ((Reference) it.next()).get();
            if (interfaceC1182960gmR != null) {
                interfaceC1182960gmR.D();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1(float r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel.cl1(float, int, boolean):void");
    }
}
