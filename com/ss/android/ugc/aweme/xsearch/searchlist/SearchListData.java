package com.ss.android.ugc.aweme.xsearch.searchlist;

import X.AbstractC2288941Ebp;
import X.C1181120gjT;
import X.C617840O5b;
import X.InterfaceC2288871Ebi;
import X.InterfaceC2290391EeA;
import X.InterfaceC2290401EeB;
import X.InterfaceC2290441EeF;
import X.InterfaceC2290591EeU;
import X.InterfaceC2290601EeV;
import X.InterfaceC2290731Eei;
import X.InterfaceC2290741Eej;
import X.InterfaceC2290751Eek;
import X.InterfaceC2290761Eel;
import X.InterfaceC2290771Eem;
import X.InterfaceC2290781Een;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyArray;
import com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SearchListData extends AbstractC2288941Ebp {
    public final XSearchList LIZJ;
    public ILynxSearchList.HorizontalStyle LIZLLL;
    public InterfaceC2290591EeU LJ;
    public ILynxSearchList.ActiveArea LJFF;
    public InterfaceC2290391EeA LJI;
    public int LJII;
    public InterfaceC2290781Een LJIIIIZZ;
    public RecyclerView.OnChildAttachStateChangeListener LJIIIZ;
    public List<ILynxSearchList.CardData> LJIIJ;
    public boolean LJIIJJI;
    public InterfaceC2290751Eek LJIIL;
    public String LJIILIIL;
    public InterfaceC2290741Eej LJIILJJIL;
    public int LJIILL;
    public InterfaceC2290731Eei LJIILLIIL;
    public InterfaceC2290441EeF LJIIZILJ;
    public boolean LJIJ;
    public InterfaceC2290761Eel LJIJI;
    public C617840O5b LJIJJ;
    public boolean LJIJJLI;
    public InterfaceC2290771Eem LJIL;
    public JavaOnlyArray LJJ;
    public InterfaceC2290401EeB LJJI;
    public boolean LJJIFFI;
    public View.OnAttachStateChangeListener LJJII;
    public InterfaceC2288871Ebi LJJIII;
    public InterfaceC2290601EeV LJJIIJ;
    public int LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public final Lazy LJJIJ;
    public int LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public boolean LJJIJIL;
    public boolean LJJIJL;
    public boolean LJJIJLIJ;

    public final void LIZ() {
        C1181120gjT.LIZ("SearchListData", "clear()");
        LJI(null);
        this.LJFF.clear();
        LJIIIIZZ(-1);
        LJFF(false);
        LIZLLL("left");
        LIZJ(0);
        this.LJIJJ = null;
        LIZIZ(true);
        this.LJIJJLI = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIsAutoPlayChangeListener(");
        sb.append(true);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290771Eem interfaceC2290771Eem = this.LJIL;
        if (interfaceC2290771Eem != null) {
            interfaceC2290771Eem.LIZJ();
        }
        LJII(null);
        this.LJJIIJZLJL = 0;
        this.LJJIIZ = false;
        this.LJJIIZI = false;
    }

    public SearchListData(XSearchList xSearchList) {
        Intrinsics.checkNotNullParameter(xSearchList, "xSearchList");
        this.LIZJ = xSearchList;
        this.LJFF = new ILynxSearchList.ActiveArea(0.0f, 0.0f, 0.0f, 0.0f);
        this.LJII = -1;
        this.LJIILIIL = "left";
        this.LJIJ = true;
        this.LJIJJLI = true;
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(622));
    }

    public final void LIZIZ(boolean z) {
        this.LJIJ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIsActiveChangeListener(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290761Eel interfaceC2290761Eel = this.LJIJI;
        if (interfaceC2290761Eel != null) {
            interfaceC2290761Eel.LIZIZ(z);
        }
    }

    public final void LIZJ(int i) {
        this.LJIILL = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorMarginChangeListener(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290731Eei interfaceC2290731Eei = this.LJIILLIIL;
        if (interfaceC2290731Eei != null) {
            interfaceC2290731Eei.LIZJ(i);
        }
    }

    public final void LIZLLL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIILIIL = value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorTypeChangeListener(");
        sb.append(value);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290741Eej interfaceC2290741Eej = this.LJIILJJIL;
        if (interfaceC2290741Eej != null) {
            interfaceC2290741Eej.LIZIZ(value);
        }
    }

    public final void LJ(boolean z) {
        this.LJJIFFI = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachStateChangeListener(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        if (z) {
            View.OnAttachStateChangeListener onAttachStateChangeListener = this.LJJII;
            if (onAttachStateChangeListener != null) {
                onAttachStateChangeListener.onViewAttachedToWindow(this.LIZJ.getView());
                return;
            }
            return;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener2 = this.LJJII;
        if (onAttachStateChangeListener2 == null) {
            return;
        }
        onAttachStateChangeListener2.onViewDetachedFromWindow(this.LIZJ.getView());
    }

    public final void LJFF(boolean z) {
        this.LJIIJJI = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCanBounceListener(");
        sb.append(z);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290751Eek interfaceC2290751Eek = this.LJIIL;
        if (interfaceC2290751Eek != null) {
            interfaceC2290751Eek.LIZ(z);
        }
    }

    public final void LJI(ILynxSearchList.HorizontalStyle horizontalStyle) {
        this.LIZLLL = horizontalStyle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHorizontalStyleChangeListener(");
        sb.append(horizontalStyle);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290591EeU interfaceC2290591EeU = this.LJ;
        if (interfaceC2290591EeU != null) {
            interfaceC2290591EeU.LJFF(horizontalStyle);
        }
    }

    public final void LJII(ILynxSearchList.ScrollAnchorInfo scrollAnchorInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollAnchorInfoChangeListener(");
        sb.append(scrollAnchorInfo);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290601EeV interfaceC2290601EeV = this.LJJIIJ;
        if (interfaceC2290601EeV != null) {
            interfaceC2290601EeV.LJ(scrollAnchorInfo);
        }
    }

    public final void LJIIIIZZ(int i) {
        this.LJII = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSessionIdChangedListener(");
        sb.append(i);
        sb.append(')');
        C1181120gjT.LIZ("SearchListData", StringBuilderCache.release(sb));
        InterfaceC2290781Een interfaceC2290781Een = this.LJIIIIZZ;
        if (interfaceC2290781Een != null) {
            interfaceC2290781Een.LIZ(i);
        }
    }
}
