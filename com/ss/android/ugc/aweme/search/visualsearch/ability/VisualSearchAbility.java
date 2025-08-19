package com.ss.android.ugc.aweme.search.visualsearch.ability;

import X.C1190490gya;
import X.C1190610gym;
import X.C1190620gyn;
import X.C1190630gyo;
import X.C1194790h5W;
import X.C500380Jd3;
import X.C601602Gd;
import X.C837900WnB;
import X.C881260Yav;
import X.C899580ZAr;
import X.InterfaceC1190580gyj;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.newhubble.ability.EventType;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS40S0001000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualSearchAbility extends C1190620gyn implements InterfaceC1190580gyj {
    public C1190490gya c;
    public VisualSearchViewModel d;
    public VisualSearchResultViewModel e;
    public ViewPager2 f;
    public SearchKeywordViewModel g;
    public SearchEditTextViewModel h;
    public final MutableLiveData<C1190610gym> i = new MutableLiveData<>();

    @Override // X.InterfaceC1190580gyj
    public final void LIZJ() {
        List<SearchData> list;
        SearchData searchData;
        RecyclerView.Adapter adapter;
        List<SearchData> list2;
        ViewPager2 viewPager2 = this.f;
        if (viewPager2 != null) {
            int currentItem = viewPager2.getCurrentItem();
            C1190490gya c1190490gya = this.c;
            if (c1190490gya != null && (list = c1190490gya.a) != null && (searchData = (SearchData) CollectionsKt___CollectionsKt.getOrNull(list, currentItem)) != null) {
                SearchData searchDataCopy = searchData.copy();
                C1190490gya c1190490gya2 = this.c;
                if (c1190490gya2 != null && (list2 = c1190490gya2.a) != null) {
                    C601602Gd.LIZLLL(list2, new ALambdaS40S0001000_26(currentItem, 3));
                }
                C1190490gya c1190490gya3 = this.c;
                if (c1190490gya3 != null) {
                    c1190490gya3.Yk1(searchDataCopy);
                }
                LIZIZ(searchDataCopy);
                ViewPager2 viewPager22 = this.f;
                if (viewPager22 != null && (adapter = viewPager22.getAdapter()) != null) {
                    adapter.notifyDataSetChanged();
                }
                LJIIIZ(new C1190610gym(EventType.REFRESH_CURRENT_PAGE, searchDataCopy));
            }
        }
    }

    @Override // X.InterfaceC1190580gyj
    public final void LIZIZ(SearchData data) {
        NextLiveData<String> nextLiveDataYk1;
        NextLiveData<C899580ZAr> nextLiveDataYk12;
        Intrinsics.checkNotNullParameter(data, "data");
        SearchKeywordViewModel searchKeywordViewModel = this.g;
        if (searchKeywordViewModel != null && (nextLiveDataYk12 = searchKeywordViewModel.Yk1()) != null) {
            String keyword = data.getKeyword();
            String correctKeyword = data.getCorrectKeyword();
            if (correctKeyword == null) {
                correctKeyword = "";
            }
            nextLiveDataYk12.setValue(new C899580ZAr(keyword, correctKeyword, null, 4));
        }
        SearchEditTextViewModel searchEditTextViewModel = this.h;
        if (searchEditTextViewModel != null && (nextLiveDataYk1 = searchEditTextViewModel.Yk1()) != null) {
            nextLiveDataYk1.setValue(data.getKeyword());
        }
    }

    @Override // X.C1190620gyn, X.InterfaceC1190660gyr
    public final void LJI(C1190630gyo abilityContext) {
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        this.a = abilityContext;
        this.c = C881260Yav.LIZ(abilityContext.LIZIZ);
        this.d = C1194790h5W.LIZ(abilityContext.LIZIZ);
        this.e = C837900WnB.LIZ(abilityContext.LIZIZ);
        this.g = (SearchKeywordViewModel) ViewModelProviders.of(abilityContext.LIZIZ).get(SearchKeywordViewModel.class);
        this.h = (SearchEditTextViewModel) ViewModelProviders.of(abilityContext.LIZIZ).get(SearchEditTextViewModel.class);
    }

    public final void LJIIIZ(C1190610gym c1190610gym) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            this.i.setValue(c1190610gym);
        } else {
            this.i.postValue(c1190610gym);
        }
    }

    @Override // X.InterfaceC1190580gyj
    public final void LJIIIIZZ(SearchData data) {
        RecyclerView.Adapter adapter;
        List<SearchData> list;
        NextLiveData<String> nextLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        VisualSearchViewModel visualSearchViewModel = this.d;
        if (visualSearchViewModel != null && (nextLiveData = visualSearchViewModel.s) != null) {
            nextLiveData.setValue(C500380Jd3.LIZ());
        }
        LJIIIZ(new C1190610gym(EventType.PRE_START_NEW_SEARCH, data));
        C1190490gya c1190490gya = this.c;
        if (c1190490gya != null && (list = c1190490gya.a) != null) {
            ((ArrayList) list).clear();
        }
        C1190490gya c1190490gya2 = this.c;
        if (c1190490gya2 != null) {
            c1190490gya2.Yk1(data);
        }
        ViewPager2 viewPager2 = this.f;
        if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        ViewPager2 viewPager22 = this.f;
        if (viewPager22 != null) {
            viewPager22.setCurrentItem(0, false);
        }
        LIZIZ(data);
        LJIIIZ(new C1190610gym(EventType.START_NEW_SEARCH, data));
    }

    @Override // X.InterfaceC1190580gyj
    public final void LJFF(SearchData data) {
        C1190490gya c1190490gya;
        List<SearchData> list;
        int size;
        int currentItem;
        int size2;
        List<SearchData> list2;
        List<SearchData> list3;
        RecyclerView.Adapter adapter;
        List<SearchData> list4;
        SearchData searchData;
        com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<Boolean> nextLiveDataIsHistoricalRecord;
        VisualSearchResultViewModel visualSearchResultViewModel;
        Intrinsics.checkNotNullParameter(data, "data");
        String searchSource = data.getSearchSource();
        boolean z = true;
        if (searchSource != null && searchSource.length() != 0 && (visualSearchResultViewModel = this.e) != null) {
            visualSearchResultViewModel.j = data.getSearchSource();
        }
        C1190490gya c1190490gya2 = this.c;
        if ((c1190490gya2 == null || (list4 = c1190490gya2.a) == null || (searchData = (SearchData) CollectionsKt___CollectionsKt.lastOrNull((List) list4)) == null || (nextLiveDataIsHistoricalRecord = searchData.isHistoricalRecord()) == null || !Intrinsics.areEqual(nextLiveDataIsHistoricalRecord.getValue(), Boolean.TRUE)) && (c1190490gya = this.c) != null && (list = c1190490gya.a) != null && (!((ArrayList) list).isEmpty())) {
            ((SearchData) CollectionsKt___CollectionsKt.last((List) list)).isHistoricalRecord().setValue(Boolean.TRUE);
        }
        C1190490gya c1190490gya3 = this.c;
        if (c1190490gya3 != null) {
            c1190490gya3.Yk1(data);
        }
        ViewPager2 viewPager2 = this.f;
        if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        C1190490gya c1190490gya4 = this.c;
        if (c1190490gya4 != null && (list3 = c1190490gya4.a) != null) {
            size = ((ArrayList) list3).size() - 1;
        } else {
            size = 0;
        }
        ViewPager2 viewPager22 = this.f;
        if (viewPager22 != null) {
            currentItem = viewPager22.getCurrentItem();
        } else {
            currentItem = 0;
        }
        ViewPager2 viewPager23 = this.f;
        if (viewPager23 != null) {
            C1190490gya c1190490gya5 = this.c;
            if (c1190490gya5 != null && (list2 = c1190490gya5.a) != null) {
                size2 = ((ArrayList) list2).size() - 1;
            } else {
                size2 = 0;
            }
            if (size - currentItem >= 3) {
                z = false;
            }
            viewPager23.setCurrentItem(size2, z);
        }
        LIZIZ(data);
        LJIIIZ(new C1190610gym(EventType.APPEND_SEARCH, data));
    }

    @Override // X.InterfaceC1190580gyj
    public final void LIZLLL(LifecycleOwner lifecycleOwner, Observer<C1190610gym> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.i.observe(lifecycleOwner, observer);
    }

    @Override // X.C1190620gyn, X.InterfaceC1190650gyq
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xfr);
    }
}
