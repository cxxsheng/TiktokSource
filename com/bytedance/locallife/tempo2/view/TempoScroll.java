package com.bytedance.locallife.tempo2.view;

import X.C1869390yda;
import X.C1870960yg7;
import X.C1873020yjR;
import X.C1873100yjZ;
import X.C1873220yjl;
import X.C1873590ykM;
import X.InterfaceC1873630ykQ;
import X.InterfaceC1873680ykV;
import X.InterfaceC1873690ykW;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.locallife.tempo2.view.TempoScroll;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class TempoScroll {
    public double LIZ;
    public String LIZIZ;
    public final C1873100yjZ LIZJ;
    public final C1873020yjR LIZLLL;
    public final LinearLayout LJ;
    public NodeViewHolder LJFF;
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
    public InterfaceC1873630ykQ LJIIZILJ;
    public InterfaceC1873680ykV LJIJ;
    public InterfaceC1873690ykW LJIJI;
    public final GradientDrawable LJIJJ;
    public final GradientDrawable LJIJJLI;
    public Integer LJIL;
    public Long LJJ;
    public View LJJI;
    public boolean LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public boolean LJJIIJ;

    public final void LIZLLL(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ = value;
        this.LJ.setOrientation(!Intrinsics.areEqual(value, "horizontal") ? 1 : 0);
    }

    public final void LJ(final ViewGroup viewGroup) {
        if (viewGroup != null && !Intrinsics.areEqual(this.LJJI, viewGroup)) {
            this.LJJI = viewGroup;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            ExtKt.LIZIZ(viewGroup, this.LIZLLL, null);
            if (!Intrinsics.areEqual(this.LJ.getParent(), this.LIZLLL)) {
                ExtKt.LIZIZ(this.LIZLLL, this.LJ, null);
            }
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0yjm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i;
                    int i2;
                    int i3;
                    int i4;
                    TempoScroll tempoScroll = this.a;
                    ViewGroup viewGroup2 = viewGroup;
                    tempoScroll.LJJIFFI = true;
                    C1873220yjl contentPosition = tempoScroll.LIZLLL.getContentPosition();
                    if (contentPosition != null) {
                        i = contentPosition.LIZIZ;
                    } else {
                        i = 0;
                    }
                    tempoScroll.LJJII = i;
                    C1873220yjl contentPosition2 = tempoScroll.LIZLLL.getContentPosition();
                    if (contentPosition2 != null) {
                        i2 = contentPosition2.LIZ;
                    } else {
                        i2 = 0;
                    }
                    tempoScroll.LJJIII = i2;
                    if (Intrinsics.areEqual(tempoScroll.LIZIZ, "vertical")) {
                        i3 = ((int) tempoScroll.LIZ) + tempoScroll.LJJII;
                    } else {
                        i3 = tempoScroll.LJJII;
                    }
                    viewGroup2.setScrollY(i3);
                    if (Intrinsics.areEqual(tempoScroll.LIZIZ, "vertical")) {
                        i4 = tempoScroll.LJJIII;
                    } else {
                        i4 = ((int) tempoScroll.LIZ) + tempoScroll.LJJIII;
                    }
                    viewGroup2.setScrollX(i4);
                    tempoScroll.LJJIFFI = false;
                }
            });
        }
    }

    public TempoScroll(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = "horizontal";
        C1873100yjZ c1873100yjZ = new C1873100yjZ(context, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1873100yjZ, new ViewGroup.LayoutParams(-2, -2));
        this.LIZJ = c1873100yjZ;
        C1873020yjR c1873020yjR = new C1873020yjR(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1873020yjR, new ViewGroup.LayoutParams(-2, -2));
        this.LIZLLL = c1873020yjR;
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-2, -2));
        linearLayout.setOrientation(!Intrinsics.areEqual(this.LIZIZ, "horizontal") ? 1 : 0);
        linearLayout.setBaselineAligned(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClipChildren(false);
        this.LJ = linearLayout;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(132));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 259));
        this.LJIIIIZZ = true;
        this.LJIIJ = C1870960yg7.LIZJ(0);
        this.LJIIJJI = C1870960yg7.LIZJ(8);
        this.LJIIL = C1870960yg7.LIZJ(40);
        this.LJIILIIL = C1870960yg7.LIZJ(4);
        this.LJIILJJIL = C1873590ykM.LIZ;
        this.LJIILL = C1873590ykM.LIZIZ;
        this.LJIILLIIL = C1870960yg7.LIZJ(20);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius((float) this.LJIILIIL);
        this.LJIJJ = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius((float) this.LJIILIIL);
        this.LJIJJLI = gradientDrawable2;
        this.LJIL = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bb  */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.Long] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.ViewGroup r8, java.lang.Integer r9) {
        /*
            r7 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7.LJIL = r9
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r7.LJJ = r0
            if (r9 == 0) goto L55
            int r0 = r9.intValue()
            r5 = 1
            if (r0 != r5) goto L55
            java.lang.Integer r0 = r7.LJIL
            if (r0 == 0) goto L55
            int r0 = r0.intValue()
            if (r0 != r5) goto L55
            boolean r0 = r7.LJJIIJ
            if (r0 != 0) goto L55
            X.0yjR r0 = r7.LIZLLL
            X.0yjl r4 = r0.getContentPosition()
            java.lang.String r1 = r7.LIZIZ
            java.lang.String r0 = "horizontal"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5d
            android.view.View r0 = r7.LJJI
            if (r0 == 0) goto L5b
            int r3 = r0.getScrollX()
        L40:
            if (r4 == 0) goto L58
            int r2 = r4.LIZ
            int r1 = r4.LIZJ
        L46:
            android.view.View r0 = r7.LJJI
            if (r0 == 0) goto L56
            int r0 = r0.getWidth()
        L4e:
            if (r3 < r2) goto L53
            int r3 = r3 + r0
            if (r3 <= r1) goto Lbb
        L53:
            r7.LJJIIJ = r5
        L55:
            return
        L56:
            r0 = 0
            goto L4e
        L58:
            r2 = 0
            r1 = 0
            goto L46
        L5b:
            r3 = 0
            goto L40
        L5d:
            android.view.View r0 = r7.LJJI
            if (r0 == 0) goto Lb9
            int r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r0)
        L65:
            if (r4 == 0) goto Lb6
            int r2 = r4.LIZIZ
            int r1 = r4.LIZLLL
        L6b:
            android.view.View r0 = r7.LJJI
            if (r0 == 0) goto Lb4
            int r0 = r0.getHeight()
        L73:
            if (r3 < r2) goto L78
            int r3 = r3 + r0
            if (r3 <= r1) goto Lbb
        L78:
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            java.lang.Integer r0 = r7.LJIL
            if (r0 == 0) goto Lb2
            int r0 = r0.intValue()
            if (r0 != r5) goto Lb2
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = r7.LJJ
            if (r0 == 0) goto Laf
            long r0 = r0.longValue()
        L93:
            long r3 = r3 - r0
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            r6.element = r0
            r1 = 10
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb2
            r2 = 0
        La1:
            kotlin.jvm.internal.ALambdaS94S0210000_37 r1 = new kotlin.jvm.internal.ALambdaS94S0210000_37
            r0 = 3
            r1.<init>(r2, r7, r6, r0)
            java.lang.String r0 = "TempoScroll"
            X.C1869390yda.LIZ(r0, r1)
            if (r2 == 0) goto Lbb
            goto L53
        Laf:
            r0 = 0
            goto L93
        Lb2:
            r2 = 1
            goto La1
        Lb4:
            r0 = 0
            goto L73
        Lb6:
            r2 = 0
            r1 = 0
            goto L6b
        Lb9:
            r3 = 0
            goto L65
        Lbb:
            r5 = 0
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.view.TempoScroll.LIZJ(android.view.ViewGroup, java.lang.Integer):void");
    }

    public final void LIZ(ViewGroup viewGroup, Canvas canvas) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (canvas == null) {
            return;
        }
        if (!this.LJIIIZ) {
            viewGroup.getOverlay().remove(this.LJIJJ);
            viewGroup.getOverlay().remove(this.LJIJJLI);
            return;
        }
        viewGroup.getOverlay().add(this.LJIJJ);
        viewGroup.getOverlay().add(this.LJIJJLI);
        if (Intrinsics.areEqual(this.LIZIZ, "horizontal")) {
            double width = (viewGroup.getWidth() - this.LJIIL) / 2;
            this.LJIJJ.setBounds((int) (viewGroup.getScrollX() + width), (int) ((viewGroup.getHeight() - this.LJIIJJI) - this.LJIIJ), (int) (this.LJIIL + viewGroup.getScrollX() + width), (int) (viewGroup.getHeight() - this.LJIIJ));
        } else {
            double height = (viewGroup.getHeight() - this.LJIIL) / 2;
            this.LJIJJ.setBounds((int) ((viewGroup.getWidth() - this.LJIIJJI) - this.LJIIJ), (int) (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewGroup) + height), (int) (viewGroup.getWidth() - this.LJIIJ), (int) (this.LJIIL + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewGroup) + height));
        }
        double d = this.LJIILLIIL;
        if (Intrinsics.areEqual(this.LIZIZ, "horizontal")) {
            if (viewGroup.getChildAt(0).getWidth() - viewGroup.getWidth() <= 0) {
                return;
            }
            double scrollX = (viewGroup.getScrollX() / r2) * (this.LJIIL - this.LJIILLIIL);
            this.LJIJJLI.setBounds((int) (this.LJIJJ.getBounds().left + scrollX), this.LJIJJ.getBounds().top, (int) (this.LJIJJ.getBounds().left + scrollX + d), this.LJIJJ.getBounds().bottom);
            return;
        }
        if (viewGroup.getChildAt(0).getHeight() - viewGroup.getHeight() <= 0) {
            return;
        }
        double dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(viewGroup) / r2) * (this.LJIIL - this.LJIILLIIL);
        this.LJIJJLI.setBounds(this.LJIJJ.getBounds().left, (int) (this.LJIJJ.getBounds().top + dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), this.LJIJJ.getBounds().right, (int) (this.LJIJJ.getBounds().top + dCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY + d));
    }

    public final void LIZIZ(final int i, final int i2, final int i3, final int i4, View scrollView, ViewGroup viewGroup) {
        final Integer numValueOf;
        final Integer numValueOf2;
        final Integer numValueOf3;
        final Integer numValueOf4;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        if (!Intrinsics.areEqual(this.LJJI, scrollView)) {
            this.LJJI = scrollView;
        }
        if (this.LJJIFFI) {
            return;
        }
        QmiHandler.removeCallbacks2((Handler) this.LJI.getValue(), (Runnable) this.LJII.getValue());
        View view = this.LJJI;
        Float fValueOf4 = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getWidth());
        } else {
            numValueOf = null;
        }
        View view2 = this.LJJI;
        if (view2 != null) {
            numValueOf2 = Integer.valueOf(view2.getHeight());
        } else {
            numValueOf2 = null;
        }
        C1873220yjl contentPosition = this.LIZLLL.getContentPosition();
        if (contentPosition != null) {
            numValueOf3 = Integer.valueOf(contentPosition.LIZJ - contentPosition.LIZ);
        } else {
            numValueOf3 = null;
        }
        C1873220yjl contentPosition2 = this.LIZLLL.getContentPosition();
        if (contentPosition2 != null) {
            numValueOf4 = Integer.valueOf(contentPosition2.LIZLLL - contentPosition2.LIZIZ);
        } else {
            numValueOf4 = null;
        }
        C1869390yda.LIZ("TempoScroll", new Function0<String>() { // from class: com.bytedance.locallife.tempo2.view.TempoScroll$listenScrolling$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scrollX:");
                sb.append(i);
                sb.append(",scrollY:");
                sb.append(i2);
                sb.append(",oldScrollX:");
                sb.append(i3);
                sb.append(",oldScrollY:");
                sb.append(i4);
                sb.append(",viewWidth:");
                sb.append(numValueOf);
                sb.append(",viewHeight:");
                sb.append(numValueOf2);
                sb.append(",scrollViewWidth:");
                sb.append(numValueOf3);
                sb.append(",scrollViewHeight:");
                sb.append(numValueOf4);
                return StringBuilderCache.release(sb);
            }
        });
        InterfaceC1873630ykQ interfaceC1873630ykQ = this.LJIIZILJ;
        if (interfaceC1873630ykQ != null) {
            float fLIZ = C1870960yg7.LIZ(Integer.valueOf(i));
            float fLIZ2 = C1870960yg7.LIZ(Integer.valueOf(i2));
            float fLIZ3 = C1870960yg7.LIZ(Integer.valueOf(i3));
            float fLIZ4 = C1870960yg7.LIZ(Integer.valueOf(i4));
            if (numValueOf != null) {
                fValueOf = Float.valueOf(C1870960yg7.LIZ(numValueOf));
            } else {
                fValueOf = null;
            }
            if (numValueOf2 != null) {
                fValueOf2 = Float.valueOf(C1870960yg7.LIZ(numValueOf2));
            } else {
                fValueOf2 = null;
            }
            if (numValueOf3 != null) {
                fValueOf3 = Float.valueOf(C1870960yg7.LIZ(numValueOf3));
            } else {
                fValueOf3 = null;
            }
            if (numValueOf4 != null) {
                fValueOf4 = Float.valueOf(C1870960yg7.LIZ(numValueOf4));
            }
            interfaceC1873630ykQ.LIZ(fLIZ, fLIZ2, fLIZ3, fLIZ4, fValueOf, fValueOf2, fValueOf3, fValueOf4);
        }
        ((Handler) this.LJI.getValue()).postDelayed((Runnable) this.LJII.getValue(), 48L);
    }
}
