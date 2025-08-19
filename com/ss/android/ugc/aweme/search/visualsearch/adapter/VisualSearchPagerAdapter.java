package com.ss.android.ugc.aweme.search.visualsearch.adapter;

import X.AbstractC1190590gyk;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.visualsearch.fragment.VisualSearchTabModuleFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualSearchPagerAdapter extends FragmentStateAdapter {
    public final FragmentActivity a;
    public final Lazy b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<SearchData> list;
        AbstractC1190590gyk abstractC1190590gyk = (AbstractC1190590gyk) this.b.getValue();
        if (abstractC1190590gyk != null && (list = abstractC1190590gyk.a) != null) {
            return ((ArrayList) list).size();
        }
        return 0;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        List<SearchData> list;
        Object orNull;
        AbstractC1190590gyk abstractC1190590gyk = (AbstractC1190590gyk) this.b.getValue();
        if (abstractC1190590gyk != null && (list = abstractC1190590gyk.a) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            return orNull.hashCode();
        }
        return super.getItemId(i);
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final boolean containsItem(long j) {
        List<SearchData> list;
        AbstractC1190590gyk abstractC1190590gyk = (AbstractC1190590gyk) this.b.getValue();
        if (abstractC1190590gyk == null || (list = abstractC1190590gyk.a) == null) {
            return false;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().hashCode() == j) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        SearchData searchData;
        List<SearchData> list;
        AbstractC1190590gyk abstractC1190590gyk = (AbstractC1190590gyk) this.b.getValue();
        if (abstractC1190590gyk != null && (list = abstractC1190590gyk.a) != null) {
            searchData = (SearchData) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            searchData = null;
        }
        Intrinsics.checkNotNull(searchData);
        searchData.setPosition(i);
        VisualSearchTabModuleFragment visualSearchTabModuleFragment = new VisualSearchTabModuleFragment();
        visualSearchTabModuleFragment.H = searchData;
        visualSearchTabModuleFragment.y = i;
        visualSearchTabModuleFragment.A = i;
        Bundle bundle = new Bundle();
        SearchResultParam searchResultParam = new SearchResultParam();
        searchResultParam.setKeyword(searchData.getKeyword());
        String searchSource = searchData.getSearchSource();
        String str = "normal_search";
        if (searchSource == null) {
            searchSource = "normal_search";
        }
        searchResultParam.setSearchFrom(searchSource);
        String searchSource2 = searchData.getSearchSource();
        if (searchSource2 != null) {
            str = searchSource2;
        }
        searchResultParam.setEnterMethod(str);
        searchResultParam.setIsDirectJump(true);
        bundle.putSerializable("search_key", searchResultParam);
        visualSearchTabModuleFragment.setArguments(bundle);
        return visualSearchTabModuleFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisualSearchPagerAdapter(FragmentActivity activity, FragmentManager fragmentManager, Lifecycle lifeCycle) {
        super(fragmentManager, lifeCycle);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        this.a = activity;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1026));
    }
}
