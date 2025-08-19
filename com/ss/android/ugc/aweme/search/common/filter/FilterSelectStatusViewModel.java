package com.ss.android.ugc.aweme.search.common.filter;

import X.C015G;
import X.C0YN2;
import X.C1171180gTR;
import X.C1171300gTd;
import X.C1181590gkE;
import X.C1182650glw;
import X.C1187770guC;
import X.C1188020gub;
import X.C938603ev;
import X.InterfaceC1182630glu;
import X.InterfaceC1182950gmQ;
import Y.ASListenerS16S0100000_26;
import Y.ASListenerS2S0300000_26;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.filter.good.GoodFilterBoardDialog;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterSelectStatusViewModel extends ViewModel {
    public static final float l = C938603ev.LIZ(375);
    public WeakReference<InterfaceC1182630glu> a;
    public InterfaceC1182630glu b;
    public WeakReference<InterfaceC1182950gmQ> c;
    public ASListenerS16S0100000_26 e;
    public List<RenderLine> f;
    public ASListenerS2S0300000_26 g;
    public String h;
    public ECSearchParam j;
    public Function0<String> k;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(662));
    public final int i = 1;

    public final int Yk1() {
        View viewLIZLLL;
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        View viewQ;
        InterfaceC1182630glu interfaceC1182630glu = this.b;
        if (interfaceC1182630glu != null && (viewLIZLLL = interfaceC1182630glu.LIZLLL()) != null) {
            WeakReference<InterfaceC1182950gmQ> weakReference = this.c;
            if (weakReference != null && (interfaceC1182950gmQ = weakReference.get()) != null && (viewQ = interfaceC1182950gmQ.q()) != null) {
                return viewLIZLLL.getHeight() - ((C0YN2.LIZLLL(viewQ)[1] - C0YN2.LIZLLL(viewLIZLLL)[1]) + viewQ.getHeight());
            }
            return viewLIZLLL.getHeight();
        }
        return 0;
    }

    public final boolean Zk1(float f) {
        WeakReference<InterfaceC1182950gmQ> weakReference;
        View viewLJI;
        if (C015G.LIZ() && (weakReference = this.c) != null && weakReference.get() != null) {
            int iYk1 = Yk1();
            InterfaceC1182630glu interfaceC1182630glu = this.b;
            if (interfaceC1182630glu != null) {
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

    public final void bl1(float f) {
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        View viewO;
        InterfaceC1182950gmQ interfaceC1182950gmQ2;
        WeakReference<InterfaceC1182950gmQ> weakReference = this.c;
        int height = 0;
        if (weakReference != null && (interfaceC1182950gmQ2 = weakReference.get()) != null && interfaceC1182950gmQ2.k()) {
            if (Zk1(f)) {
                al1(f, 0, true);
            }
        } else {
            WeakReference<InterfaceC1182950gmQ> weakReference2 = this.c;
            if (weakReference2 != null && (interfaceC1182950gmQ = weakReference2.get()) != null && (viewO = interfaceC1182950gmQ.o()) != null) {
                height = viewO.getHeight();
            }
            al1(f, -height, true);
        }
    }

    public final void cl1(boolean z, SearchResultParam searchResultParam) {
        String strInvoke;
        String str;
        InterfaceC1182630glu interfaceC1182630glu;
        InterfaceC1182630glu interfaceC1182630glu2;
        Fragment fragment;
        String passThrough;
        boolean z2;
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Function0<String> function0 = this.k;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        this.h = strInvoke;
        if (!z) {
            str = "tab_search";
        } else {
            str = "by_sort";
        }
        searchResultParam.setSearchFrom(str);
        searchResultParam.setOriginSearchId(this.h);
        searchResultParam.getCommodityResultParam().setOriginSearchId(this.h);
        WeakReference<InterfaceC1182630glu> weakReference = this.a;
        if (weakReference != null && (interfaceC1182630glu2 = weakReference.get()) != null && (fragment = interfaceC1182630glu2.getFragment()) != null && !fragment.isDetached() && fragment.isAdded()) {
            SelectInfo selectInfo = C1187770guC.LIZIZ(fragment).a;
            if (selectInfo == null || (passThrough = selectInfo.getPassThrough()) == null) {
                passThrough = "";
            }
            ArrayList arrayList = new ArrayList();
            if (C1181590gkE.LIZ && C1182650glw.LIZ(fragment) != null) {
                arrayList.addAll(C1188020gub.Zk1(C1187770guC.LIZIZ(fragment)));
            }
            SelectStatusHelper selectStatusHelper = C1187770guC.LIZIZ(fragment).l;
            GoodFilterBoardDialog goodFilterBoardDialog = C1187770guC.LIZIZ(fragment).h;
            if (goodFilterBoardDialog != null && goodFilterBoardDialog.isShowing()) {
                z2 = true;
            } else {
                z2 = false;
            }
            String strLIZLLL = selectStatusHelper.LIZLLL(null, !z2);
            CommodityResultParam commodityResultParam = searchResultParam.getCommodityResultParam();
            Intrinsics.checkNotNullExpressionValue(commodityResultParam, "getCommodityResultParam(...)");
            searchResultParam.getCommodityResultParam().setSortParams(C1171300gTd.LIZ(strLIZLLL, commodityResultParam, searchResultParam, C1171180gTR.LJ, this.h, passThrough, arrayList));
            searchResultParam.getCommodityResultParam().setFilterOptionTotalList(C1187770guC.LIZIZ(fragment).l.getFilterTotalListForMob());
            searchResultParam.setRebackParams(C1187770guC.LIZIZ(fragment).l.LJFF());
        }
        searchResultParam.setNeedCorrect(this.i);
        String str2 = searchResultParam.scrollTo;
        if (str2 != null) {
            if (Intrinsics.areEqual(str2, "to_filter")) {
                bl1(l);
            } else if (Intrinsics.areEqual(searchResultParam.scrollTo, "to_sort")) {
                al1(l, 0, false);
            }
        } else if (Intrinsics.areEqual(searchResultParam.getSearchFrom(), "tab_search")) {
            bl1(l);
        } else {
            al1(l, 0, false);
        }
        WeakReference<InterfaceC1182630glu> weakReference2 = this.a;
        if (weakReference2 != null && (interfaceC1182630glu = weakReference2.get()) != null) {
            interfaceC1182630glu.LIZJ(searchResultParam);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(float r9, int r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel.al1(float, int, boolean):void");
    }
}
