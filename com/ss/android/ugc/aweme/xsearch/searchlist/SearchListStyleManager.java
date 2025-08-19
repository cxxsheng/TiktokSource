package com.ss.android.ugc.aweme.xsearch.searchlist;

import X.AnonymousClass0135;
import X.C1102804Cx;
import X.C1181120gjT;
import X.C1363440lTX;
import X.C887910Yle;
import X.InterfaceC2290401EeB;
import X.InterfaceC2290431EeE;
import X.InterfaceC2290591EeU;
import X.InterfaceC2290601EeV;
import X.InterfaceC2290731Eei;
import X.InterfaceC2290741Eej;
import X.InterfaceC2290751Eek;
import Y.ASListenerS0S1103000_49;
import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.ss.android.ugc.aweme.widget.span.pager.PagerSnapAlignHelper;
import com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SearchListStyleManager implements InterfaceC2290591EeU, InterfaceC2290741Eej, InterfaceC2290731Eei, InterfaceC2290601EeV, InterfaceC2290401EeB, InterfaceC2290751Eek, InterfaceC2290431EeE {
    public final SearchListData a;
    public final XSearchList b;
    public final Lazy c;

    @Override // X.InterfaceC2290431EeE
    public final void destroy() {
    }

    public final PagerSnapAlignHelper LJII() {
        return (PagerSnapAlignHelper) this.a.LJJIJ.getValue();
    }

    public final String LJI() {
        C1181120gjT.LIZLLL("SearchListStyleManager", "alignTypeToString()");
        int i = LJII().LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "none";
                }
                return "right";
            }
            return "center";
        }
        return "left";
    }

    @Override // X.InterfaceC2290731Eei
    public final void LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorMarginChange(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        LJII().LIZJ(i);
    }

    @Override // X.InterfaceC2290401EeB
    public final void LIZLLL(JavaOnlyArray javaOnlyArray) {
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFullSpansChange(");
        sb.append(javaOnlyArray);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        C887910Yle c887910Yle = (C887910Yle) this.c.getValue();
        SearchListData searchListData = this.a;
        c887910Yle.d = searchListData.LJIIJJI;
        JavaOnlyArray javaOnlyArray2 = searchListData.LJJ;
        if (javaOnlyArray2 != null) {
            Intrinsics.checkNotNull(javaOnlyArray2);
            size = javaOnlyArray2.size();
        } else {
            size = 0;
        }
        c887910Yle.e = size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2290751Eek
    public final void LIZ(boolean z) {
        int size;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCanBounceChange(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        C887910Yle c887910Yle = (C887910Yle) this.c.getValue();
        SearchListData searchListData = this.a;
        c887910Yle.d = searchListData.LJIIJJI;
        JavaOnlyArray javaOnlyArray = searchListData.LJJ;
        if (javaOnlyArray != null) {
            Intrinsics.checkNotNull(javaOnlyArray);
            size = javaOnlyArray.size();
        } else {
            size = 0;
        }
        c887910Yle.e = size;
        if (AnonymousClass0135.LIZ == 1 && (((RecyclerView) this.b.getView()).getEdgeEffectFactory() instanceof C1363440lTX)) {
            RecyclerView.EdgeEffectFactory edgeEffectFactory = ((RecyclerView) this.b.getView()).getEdgeEffectFactory();
            Intrinsics.checkNotNull(edgeEffectFactory, "null cannot be cast to non-null type com.ss.android.ugc.aweme.xsearch.base.list.HorizontalBounceEffectFactory");
            ((C1363440lTX) edgeEffectFactory).LIZ = z;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC2290741Eej
    public final void LIZIZ(String anchorType) {
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorTypeChange(");
        sb.append(anchorType);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        switch (anchorType.hashCode()) {
            case -1364013995:
                if (anchorType.equals("center")) {
                    LJII().LIZLLL(1);
                    break;
                }
                break;
            case 3317767:
                if (anchorType.equals("left")) {
                    LJII().LIZLLL(0);
                    break;
                }
                break;
            case 3387192:
                if (anchorType.equals("none")) {
                    LJII().LIZLLL(3);
                    break;
                }
                break;
            case 108511772:
                if (anchorType.equals("right")) {
                    LJII().LIZLLL(2);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    @Override // X.InterfaceC2290591EeU
    public final void LJFF(ILynxSearchList.HorizontalStyle horizontalStyle) {
        Context context;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHorizontalStyleChange(");
        sb.append(horizontalStyle);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        if (horizontalStyle == null || (context = this.b.getView().getContext()) == null) {
            return;
        }
        if (((RecyclerView) this.b.getView()).getItemDecorationCount() <= 0) {
            ((RecyclerView) this.b.getView()).addItemDecoration((RecyclerView.ItemDecoration) this.c.getValue());
        }
        C887910Yle c887910Yle = (C887910Yle) this.c.getValue();
        c887910Yle.a = UIUtils.dip2Px(context, horizontalStyle.getItemSpace());
        c887910Yle.f = C1102804Cx.LIZ(context, horizontalStyle.getLeftMargin());
        c887910Yle.g = C1102804Cx.LIZ(context, horizontalStyle.getRightMargin());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [android.view.View] */
    @Override // X.InterfaceC2290601EeV
    public final void LJ(ILynxSearchList.ScrollAnchorInfo scrollAnchorInfo) {
        Integer index;
        int anchorMargin;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollAnchorInfoChange(");
        sb.append(scrollAnchorInfo);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        if (scrollAnchorInfo != null && (index = scrollAnchorInfo.getIndex()) != null) {
            int iIntValue = index.intValue();
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) this.b.getView()).getLayoutManager();
            if (layoutManager == null) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("extractAnchorType(");
            sb2.append(scrollAnchorInfo);
            sb2.append(')');
            C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb2));
            String anchorType = scrollAnchorInfo.getAnchorType();
            if (anchorType == null) {
                anchorType = LJI();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("extractAnchorMargin(");
            sb3.append(scrollAnchorInfo);
            sb3.append(')');
            C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb3));
            if (Integer.valueOf(scrollAnchorInfo.getAnchorMargin()) != null) {
                anchorMargin = scrollAnchorInfo.getAnchorMargin();
            } else {
                anchorMargin = LJII().LIZIZ;
            }
            String strLJI = LJI();
            int i = LJII().LIZIZ;
            this.a.LIZLLL(anchorType);
            this.a.LIZJ(anchorMargin);
            final Context context = this.b.getView().getContext();
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.1EeQ
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                    return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                }
            };
            ((RecyclerView) this.b.getView()).addOnScrollListener(new ASListenerS0S1103000_49(this, strLJI, i, 1));
            linearSmoothScroller.setTargetPosition(iIntValue);
            layoutManager.startSmoothScroll(linearSmoothScroller);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchListStyleManager(SearchListData searchListData, XSearchList xSearchList) {
        Intrinsics.checkNotNullParameter(searchListData, "searchListData");
        Intrinsics.checkNotNullParameter(xSearchList, "xSearchList");
        this.a = searchListData;
        this.b = xSearchList;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(623));
        C1181120gjT.LIZLLL("SearchListStyleManager", "init()");
        searchListData.LJ = this;
        searchListData.LJIILJJIL = this;
        searchListData.LJIILLIIL = this;
        searchListData.LJJIIJ = this;
        searchListData.LJJI = this;
        searchListData.LJIIL = this;
        T view = xSearchList.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        RecyclerView view2 = (RecyclerView) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attachToRecyclerView(");
        sb.append(view2);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        view2.setLayoutManager(new LinearLayoutManager(view2.getContext(), 0, false));
        LJII().attachToRecyclerView(view2);
        if (AnonymousClass0135.LIZ == 1) {
            view2.setEdgeEffectFactory(new C1363440lTX());
        }
    }
}
