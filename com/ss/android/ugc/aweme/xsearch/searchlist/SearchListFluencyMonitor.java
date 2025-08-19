package com.ss.android.ugc.aweme.xsearch.searchlist;

import X.InterfaceC2290431EeE;
import X.InterfaceC2290441EeF;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.monitor.SearchFluencyMonitor;
import com.ss.android.ugc.aweme.xsearch.searchlist.SearchListFluencyMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SearchListFluencyMonitor implements InterfaceC2290431EeE {
    public final SearchListData a;
    public final XSearchList b;
    public final String c;
    public final Lazy d;
    public Function0<Unit> e;

    @Override // X.InterfaceC2290431EeE
    public final void destroy() {
    }

    public SearchListFluencyMonitor(SearchListData searchListData, XSearchList xSearchList) {
        Intrinsics.checkNotNullParameter(searchListData, "searchListData");
        Intrinsics.checkNotNullParameter(xSearchList, "xSearchList");
        this.a = searchListData;
        this.b = xSearchList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_list_");
        sb.append(hashCode());
        this.c = StringBuilderCache.release(sb);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1177));
        searchListData.LJIIZILJ = new InterfaceC2290441EeF() { // from class: X.1EeI
            @Override // X.InterfaceC2290441EeF
            public final void onChange(String str) {
                boolean z;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                Function0<Unit> function0Cl1 = null;
                String str2 = null;
                if (z) {
                    SearchListFluencyMonitor searchListFluencyMonitor = this.LIZ;
                    Function0<Unit> function0 = searchListFluencyMonitor.e;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    searchListFluencyMonitor.e = null;
                    return;
                }
                SearchListFluencyMonitor searchListFluencyMonitor2 = this.LIZ;
                Function0<Unit> function02 = searchListFluencyMonitor2.e;
                if (function02 != null) {
                    function02.invoke();
                }
                searchListFluencyMonitor2.e = null;
                SearchListFluencyMonitor searchListFluencyMonitor3 = this.LIZ;
                SearchFluencyMonitor searchFluencyMonitor = (SearchFluencyMonitor) searchListFluencyMonitor3.d.getValue();
                if (searchFluencyMonitor != null) {
                    RecyclerView recyclerView = this.LIZ.b.getRecyclerView();
                    Intrinsics.checkNotNullExpressionValue(recyclerView, "getRecyclerView(...)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append('_');
                    C0YD0 c0yd0 = this.LIZ.a.LIZ;
                    if (c0yd0 != null) {
                        str2 = c0yd0.LJIILL;
                    }
                    sb2.append(str2);
                    function0Cl1 = searchFluencyMonitor.cl1(recyclerView, StringBuilderCache.release(sb2));
                }
                searchListFluencyMonitor3.e = function0Cl1;
            }
        };
    }
}
