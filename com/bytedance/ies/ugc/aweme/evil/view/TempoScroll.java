package com.bytedance.ies.ugc.aweme.evil.view;

import X.AbstractC1870930yg4;
import X.C1868950ycs;
import X.C1873030yjS;
import X.C1873090yjY;
import X.C1873210yjk;
import X.C1873580ykL;
import X.InterfaceC1873650ykS;
import X.InterfaceC1873660ykT;
import X.InterfaceC1873670ykU;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.view.TempoScroll;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class TempoScroll {
    public double LIZ;
    public String LIZIZ;
    public final C1873090yjY LIZJ;
    public final C1873030yjS LIZLLL;
    public final LinearLayout LJ;
    public AbstractC1870930yg4 LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public double LJIIJ;
    public double LJIIJJI;
    public double LJIIL;
    public double LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public double LJIILLIIL;
    public InterfaceC1873650ykS LJIIZILJ;
    public InterfaceC1873660ykT LJIJ;
    public InterfaceC1873670ykU LJIJI;
    public final GradientDrawable LJIJJ;
    public final GradientDrawable LJIJJLI;
    public Integer LJIL;
    public View LJJ;
    public boolean LJJI;
    public int LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public int LJJIIJ;
    public boolean LJJIIJZLJL;

    public final void LIZJ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ = value;
        this.LJ.setOrientation(!Intrinsics.areEqual(value, "horizontal") ? 1 : 0);
    }

    public final void LIZLLL(final ViewGroup viewGroup) {
        if (viewGroup != null && !Intrinsics.areEqual(this.LJJ, viewGroup)) {
            this.LJJ = viewGroup;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            ExtKt.LIZIZ(viewGroup, this.LIZLLL, null);
            if (!Intrinsics.areEqual(this.LJ.getParent(), this.LIZLLL)) {
                ExtKt.LIZIZ(this.LIZLLL, this.LJ, null);
            }
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0yjn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    int i2;
                    TempoScroll tempoScroll = this.a;
                    tempoScroll.LJJI = true;
                    C1873210yjk contentPosition = tempoScroll.LIZLLL.getContentPosition();
                    if (contentPosition != null) {
                        i = contentPosition.LIZIZ;
                    } else {
                        i = 0;
                    }
                    tempoScroll.LJJIFFI = i;
                    TempoScroll tempoScroll2 = this.a;
                    C1873210yjk contentPosition2 = tempoScroll2.LIZLLL.getContentPosition();
                    if (contentPosition2 != null) {
                        i2 = contentPosition2.LIZ;
                    } else {
                        i2 = 0;
                    }
                    tempoScroll2.LJJII = i2;
                    if (Intrinsics.areEqual(this.a.LIZIZ, "vertical")) {
                        TempoScroll tempoScroll3 = this.a;
                        tempoScroll3.LJJIII = ((int) tempoScroll3.LIZ) + tempoScroll3.LJJIFFI;
                        tempoScroll3.LJJIIJ = tempoScroll3.LJJII;
                    } else {
                        TempoScroll tempoScroll4 = this.a;
                        tempoScroll4.LJJIIJ = ((int) tempoScroll4.LIZ) + tempoScroll4.LJJII;
                        tempoScroll4.LJJIII = tempoScroll4.LJJIFFI;
                    }
                    viewGroup.setScrollY(this.a.LJJIII);
                    viewGroup.setScrollX(this.a.LJJIIJ);
                    this.a.LJJI = false;
                }
            });
        }
    }

    public TempoScroll(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = "horizontal";
        C1873090yjY c1873090yjY = new C1873090yjY(context, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1873090yjY, new ViewGroup.LayoutParams(-2, -2));
        this.LIZJ = c1873090yjY;
        C1873030yjS c1873030yjS = new C1873030yjS(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1873030yjS, new ViewGroup.LayoutParams(-2, -2));
        this.LIZLLL = c1873030yjS;
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, -2));
        linearLayout.setOrientation(!Intrinsics.areEqual(this.LIZIZ, "horizontal") ? 1 : 0);
        linearLayout.setBaselineAligned(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClipChildren(false);
        this.LJ = linearLayout;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(113));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 136));
        this.LJIIIIZZ = true;
        this.LJIIJ = C1868950ycs.LIZIZ(0);
        this.LJIIJJI = C1868950ycs.LIZIZ(8);
        this.LJIIL = C1868950ycs.LIZIZ(40);
        this.LJIILIIL = C1868950ycs.LIZIZ(4);
        this.LJIILJJIL = C1873580ykL.LIZ;
        this.LJIILL = C1873580ykL.LIZIZ;
        this.LJIILLIIL = C1868950ycs.LIZIZ(20);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((float) this.LJIILIIL);
        this.LJIJJ = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius((float) this.LJIILIIL);
        this.LJIJJLI = gradientDrawable2;
        this.LJIL = 1;
    }

    public final void LIZ(ViewGroup drawScrollbar, Canvas canvas) {
        Intrinsics.checkNotNullParameter(drawScrollbar, "$this$drawScrollbar");
        if (canvas != null) {
            if (!this.LJIIIZ) {
                drawScrollbar.getOverlay().remove(this.LJIJJ);
                drawScrollbar.getOverlay().remove(this.LJIJJLI);
                return;
            }
            drawScrollbar.getOverlay().add(this.LJIJJ);
            drawScrollbar.getOverlay().add(this.LJIJJLI);
            if (Intrinsics.areEqual(this.LIZIZ, "horizontal")) {
                double width = (drawScrollbar.getWidth() - this.LJIIL) / 2;
                this.LJIJJ.setBounds((int) (drawScrollbar.getScrollX() + width), (int) ((drawScrollbar.getHeight() - this.LJIIJJI) - this.LJIIJ), (int) (this.LJIIL + drawScrollbar.getScrollX() + width), (int) (drawScrollbar.getHeight() - this.LJIIJ));
            } else {
                double height = (drawScrollbar.getHeight() - this.LJIIL) / 2;
                this.LJIJJ.setBounds((int) ((drawScrollbar.getWidth() - this.LJIIJJI) - this.LJIIJ), (int) (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(drawScrollbar) + height), (int) (drawScrollbar.getWidth() - this.LJIIJ), (int) (this.LJIIL + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(drawScrollbar) + height));
            }
            double d = this.LJIILLIIL;
            if (Intrinsics.areEqual(this.LIZIZ, "horizontal")) {
                View childAt = drawScrollbar.getChildAt(0);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(0)");
                if (childAt.getWidth() - drawScrollbar.getWidth() <= 0) {
                    return;
                }
                double scrollX = (drawScrollbar.getScrollX() / r2) * (this.LJIIL - this.LJIILLIIL);
                this.LJIJJLI.setBounds((int) (this.LJIJJ.getBounds().left + scrollX), this.LJIJJ.getBounds().top, (int) (this.LJIJJ.getBounds().left + scrollX + d), this.LJIJJ.getBounds().bottom);
                return;
            }
            View childAt2 = drawScrollbar.getChildAt(0);
            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(0)");
            if (childAt2.getHeight() - drawScrollbar.getHeight() <= 0) {
                return;
            }
            double dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(drawScrollbar) / r2) * (this.LJIIL - this.LJIILLIIL);
            this.LJIJJLI.setBounds(this.LJIJJ.getBounds().left, (int) (this.LJIJJ.getBounds().top + dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), this.LJIJJ.getBounds().right, (int) (this.LJIJJ.getBounds().top + dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + d));
        }
    }

    public final void LIZIZ(int i, int i2, int i3, int i4, ViewGroup listenScrolling) {
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
        int i5;
        int i6;
        int height;
        Integer num;
        int scrollX;
        int i7;
        int i8;
        int width;
        Integer num2;
        Intrinsics.checkNotNullParameter(listenScrolling, "$this$listenScrolling");
        if (this.LJJI) {
            return;
        }
        C1873210yjk contentPosition = this.LIZLLL.getContentPosition();
        if (Intrinsics.areEqual(this.LIZIZ, "horizontal")) {
            View view = this.LJJ;
            if (view != null) {
                scrollX = view.getScrollX();
            } else {
                scrollX = 0;
            }
            if (contentPosition != null) {
                i7 = contentPosition.LIZ;
                i8 = contentPosition.LIZJ;
            } else {
                i7 = 0;
                i8 = 0;
            }
            View view2 = this.LJJ;
            if (view2 != null) {
                width = view2.getWidth();
            } else {
                width = 0;
            }
            if ((scrollX < i7 || scrollX + width > i8) && ((num2 = this.LJIL) == null || num2.intValue() != 1)) {
                this.LJJIIJZLJL = true;
            } else {
                this.LJJIIJZLJL = false;
            }
        } else {
            View view3 = this.LJJ;
            if (view3 != null) {
                iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view3);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
            }
            if (contentPosition != null) {
                i5 = contentPosition.LIZIZ;
                i6 = contentPosition.LIZLLL;
            } else {
                i5 = 0;
                i6 = 0;
            }
            View view4 = this.LJJ;
            if (view4 != null) {
                height = view4.getHeight();
            } else {
                height = 0;
            }
            if ((iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY < i5 || iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + height > i6) && ((num = this.LJIL) == null || num.intValue() != 1)) {
                this.LJJIIJZLJL = true;
            } else {
                this.LJJIIJZLJL = false;
            }
        }
        QmiHandler.removeCallbacks2((Handler) this.LJI.getValue(), (Runnable) this.LJII.getValue());
        InterfaceC1873650ykS interfaceC1873650ykS = this.LJIIZILJ;
        if (interfaceC1873650ykS != null) {
            interfaceC1873650ykS.invoke();
        }
        ((Handler) this.LJI.getValue()).postDelayed((Runnable) this.LJII.getValue(), 48L);
    }
}
