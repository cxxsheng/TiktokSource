package com.ss.android.ugc.aweme.xsearch.commoditygrid;

import X.C1181120gjT;
import X.C2290531EeO;
import X.C887910Yle;
import X.InterfaceC2290381Ee9;
import X.InterfaceC2290421EeD;
import X.InterfaceC2290581EeT;
import X.InterfaceC2290661Eeb;
import X.InterfaceC2290671Eec;
import X.InterfaceC2290681Eed;
import X.InterfaceC2290691Eee;
import Y.ASListenerS0S1103000_49;
import android.content.Context;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.ss.android.ugc.aweme.widget.span.pager.PagerSnapAlignHelper;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.ILynxCommodityGrid;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CommodityGridStyleManager implements InterfaceC2290691Eee, InterfaceC2290671Eec, InterfaceC2290661Eeb, InterfaceC2290581EeT, InterfaceC2290381Ee9, InterfaceC2290681Eed, InterfaceC2290421EeD {
    public final CommodityGridData LIZ;
    public final CommodityGrid LIZIZ;
    public final Lazy LIZJ;

    public final PagerSnapAlignHelper LJIIIIZZ() {
        return (PagerSnapAlignHelper) this.LIZ.LJJIII.getValue();
    }

    @Override // X.InterfaceC2290691Eee
    public final void LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHorizontalStyleChange11(");
        sb.append((Object) null);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
    }

    public final String LJII() {
        C1181120gjT.LIZLLL("SearchListStyleManager", "alignTypeToString()");
        int i = LJIIIIZZ().LIZ;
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

    @Override // X.InterfaceC2290681Eed
    public final void LIZ(boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCanBounceChange(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        C887910Yle c887910Yle = (C887910Yle) this.LIZJ.getValue();
        CommodityGridData commodityGridData = this.LIZ;
        c887910Yle.d = commodityGridData.LJIIJ;
        if (commodityGridData.LJIJI != null) {
            i = 1;
        } else {
            i = 0;
        }
        c887910Yle.e = i;
    }

    @Override // X.InterfaceC2290661Eeb
    public final void LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorMarginChange(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        LJIIIIZZ().LIZJ(i);
    }

    @Override // X.InterfaceC2290381Ee9
    public final void LIZLLL(JavaOnlyArray javaOnlyArray) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFullSpansChange(");
        sb.append(javaOnlyArray);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        C887910Yle c887910Yle = (C887910Yle) this.LIZJ.getValue();
        CommodityGridData commodityGridData = this.LIZ;
        c887910Yle.d = commodityGridData.LJIIJ;
        if (commodityGridData.LJIJI != null) {
            i = 1;
        } else {
            i = 0;
        }
        c887910Yle.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View] */
    @Override // X.InterfaceC2290421EeD
    public final void LJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCommodityColumnsChange(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        RecyclerView recyclerView = (RecyclerView) this.LIZIZ.getView();
        Context context = this.LIZIZ.getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        recyclerView.setLayoutManager(new C2290531EeO(context, i));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC2290671Eec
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
                    LJIIIIZZ().LIZLLL(1);
                    break;
                }
                break;
            case 3317767:
                if (anchorType.equals("left")) {
                    LJIIIIZZ().LIZLLL(0);
                    break;
                }
                break;
            case 3387192:
                if (anchorType.equals("none")) {
                    LJIIIIZZ().LIZLLL(3);
                    break;
                }
                break;
            case 108511772:
                if (anchorType.equals("right")) {
                    LJIIIIZZ().LIZLLL(2);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [android.view.View] */
    @Override // X.InterfaceC2290581EeT
    public final void LJFF(ILynxCommodityGrid.ScrollAnchorInfo scrollAnchorInfo) {
        Integer index;
        int anchorMargin;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollAnchorInfoChange(");
        sb.append(scrollAnchorInfo);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        if (scrollAnchorInfo != null && (index = scrollAnchorInfo.getIndex()) != null) {
            int iIntValue = index.intValue();
            RecyclerView.LayoutManager layoutManager = ((RecyclerView) this.LIZIZ.getView()).getLayoutManager();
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
                anchorType = LJII();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("extractAnchorMargin(");
            sb3.append(scrollAnchorInfo);
            sb3.append(')');
            C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb3));
            if (Integer.valueOf(scrollAnchorInfo.getAnchorMargin()) != null) {
                anchorMargin = scrollAnchorInfo.getAnchorMargin();
            } else {
                anchorMargin = LJIIIIZZ().LIZIZ;
            }
            String strLJII = LJII();
            int i = LJIIIIZZ().LIZIZ;
            this.LIZ.LIZLLL(anchorType);
            this.LIZ.LIZJ(anchorMargin);
            final Context context = this.LIZIZ.getView().getContext();
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.1EeP
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public final int calculateDtToFit(int i2, int i3, int i4, int i5, int i6) {
                    return (i4 + ((i5 - i4) / 2)) - (i2 + ((i3 - i2) / 2));
                }
            };
            ((RecyclerView) this.LIZIZ.getView()).addOnScrollListener(new ASListenerS0S1103000_49(this, strLJII, i, 0));
            linearSmoothScroller.setTargetPosition(iIntValue);
            layoutManager.startSmoothScroll(linearSmoothScroller);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommodityGridStyleManager(CommodityGridData commodityGridData, CommodityGrid commodityGrid) {
        Intrinsics.checkNotNullParameter(commodityGridData, "commodityGridData");
        Intrinsics.checkNotNullParameter(commodityGrid, "commodityGrid");
        this.LIZ = commodityGridData;
        this.LIZIZ = commodityGrid;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(612));
        C1181120gjT.LIZLLL("SearchListStyleManager", "init()");
        commodityGridData.LIZLLL = this;
        commodityGridData.LJIIL = this;
        commodityGridData.LJIILIIL = this;
        commodityGridData.LJJ = this;
        commodityGridData.LJIJJ = this;
        commodityGridData.LJIIJJI = this;
        commodityGridData.LJIIIZ = this;
        T view = commodityGrid.getView();
        Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
        RecyclerView view2 = (RecyclerView) view;
        Intrinsics.checkNotNullParameter(view2, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attachToRecyclerView(");
        sb.append(view2);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListStyleManager", StringBuilderCache.release(sb));
        Context context = view2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view2.setLayoutManager(new C2290531EeO(context, 2));
        LJIIIIZZ().attachToRecyclerView(view2);
    }
}
