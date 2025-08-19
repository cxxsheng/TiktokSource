package com.ss.android.ugc.aweme.xsearch.commoditygrid;

import X.AbstractC2288941Ebp;
import X.C1181120gjT;
import X.C617840O5b;
import X.InterfaceC2290371Ee8;
import X.InterfaceC2290381Ee9;
import X.InterfaceC2290421EeD;
import X.InterfaceC2290581EeT;
import X.InterfaceC2290661Eeb;
import X.InterfaceC2290671Eec;
import X.InterfaceC2290681Eed;
import X.InterfaceC2290691Eee;
import X.InterfaceC2290701Eef;
import X.InterfaceC2290711Eeg;
import X.InterfaceC2290721Eeh;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.ILynxCommodityGrid;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CommodityGridData extends AbstractC2288941Ebp {
    public final CommodityGrid LIZJ;
    public InterfaceC2290691Eee LIZLLL;
    public ILynxCommodityGrid.ActiveArea LJ;
    public InterfaceC2290371Ee8 LJFF;
    public ILynxCommodityGrid.PlayConfig LJI;
    public int LJII;
    public InterfaceC2290721Eeh LJIIIIZZ;
    public InterfaceC2290421EeD LJIIIZ;
    public boolean LJIIJ;
    public InterfaceC2290681Eed LJIIJJI;
    public InterfaceC2290671Eec LJIIL;
    public InterfaceC2290661Eeb LJIILIIL;
    public boolean LJIILJJIL;
    public InterfaceC2290701Eef LJIILL;
    public C617840O5b LJIILLIIL;
    public boolean LJIIZILJ;
    public InterfaceC2290711Eeg LJIJ;
    public JavaOnlyArray LJIJI;
    public InterfaceC2290381Ee9 LJIJJ;
    public boolean LJIJJLI;
    public View.OnAttachStateChangeListener LJIL;
    public InterfaceC2290581EeT LJJ;
    public int LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public final Lazy LJJIII;

    public final void LIZ() {
        C1181120gjT.LIZ("SearchListData", "clear()");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHorizontalStyleChangeListener(");
        sb.append((Object) null);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290691Eee interfaceC2290691Eee = this.LIZLLL;
        if (interfaceC2290691Eee != null) {
            interfaceC2290691Eee.LJI();
        }
        this.LJ.clear();
        LJII(-1);
        LJFF(false);
        LIZLLL("left");
        LIZJ(0);
        this.LJIILLIIL = null;
        LIZIZ(true);
        this.LJIIZILJ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onIsAutoPlayChangeListener(");
        sb2.append(true);
        sb2.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb2));
        InterfaceC2290711Eeg interfaceC2290711Eeg = this.LJIJ;
        if (interfaceC2290711Eeg != null) {
            interfaceC2290711Eeg.LIZJ();
        }
        LJI(null);
        this.LJJI = 0;
        this.LJJIFFI = false;
        this.LJJII = false;
    }

    public CommodityGridData(CommodityGrid commodityGrid) {
        Intrinsics.checkNotNullParameter(commodityGrid, "commodityGrid");
        this.LIZJ = commodityGrid;
        this.LJ = new ILynxCommodityGrid.ActiveArea(0.0f, 0.0f, 0.0f, 0.0f);
        this.LJI = new ILynxCommodityGrid.PlayConfig(null, null, null, null);
        this.LJII = -1;
        this.LJIILJJIL = true;
        this.LJIIZILJ = true;
        this.LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(611));
    }

    public final void LIZIZ(boolean z) {
        this.LJIILJJIL = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIsActiveChangeListener(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290701Eef interfaceC2290701Eef = this.LJIILL;
        if (interfaceC2290701Eef != null) {
            interfaceC2290701Eef.LIZIZ(z);
        }
    }

    public final void LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorMarginChangeListener(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290661Eeb interfaceC2290661Eeb = this.LJIILIIL;
        if (interfaceC2290661Eeb != null) {
            interfaceC2290661Eeb.LIZJ(i);
        }
    }

    public final void LIZLLL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorTypeChangeListener(");
        sb.append(value);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290671Eec interfaceC2290671Eec = this.LJIIL;
        if (interfaceC2290671Eec != null) {
            interfaceC2290671Eec.LIZIZ(value);
        }
    }

    public final void LJ(boolean z) {
        this.LJIJJLI = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachStateChangeListener(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        if (z) {
            View.OnAttachStateChangeListener onAttachStateChangeListener = this.LJIL;
            if (onAttachStateChangeListener != null) {
                onAttachStateChangeListener.onViewAttachedToWindow(this.LIZJ.getView());
                return;
            }
            return;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener2 = this.LJIL;
        if (onAttachStateChangeListener2 == null) {
            return;
        }
        onAttachStateChangeListener2.onViewDetachedFromWindow(this.LIZJ.getView());
    }

    public final void LJFF(boolean z) {
        this.LJIIJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCanBounceListener(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290681Eed interfaceC2290681Eed = this.LJIIJJI;
        if (interfaceC2290681Eed != null) {
            interfaceC2290681Eed.LIZ(z);
        }
    }

    public final void LJI(ILynxCommodityGrid.ScrollAnchorInfo scrollAnchorInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollAnchorInfoChangeListener(");
        sb.append(scrollAnchorInfo);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290581EeT interfaceC2290581EeT = this.LJJ;
        if (interfaceC2290581EeT != null) {
            interfaceC2290581EeT.LJFF(scrollAnchorInfo);
        }
    }

    public final void LJII(int i) {
        this.LJII = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSessionIdChangedListener(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290721Eeh interfaceC2290721Eeh = this.LJIIIIZZ;
        if (interfaceC2290721Eeh != null) {
            interfaceC2290721Eeh.LIZ(i);
        }
    }
}
