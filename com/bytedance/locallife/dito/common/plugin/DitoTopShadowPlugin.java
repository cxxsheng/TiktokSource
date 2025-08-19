package com.bytedance.locallife.dito.common.plugin;

import X.C04AN;
import X.C1906380zbF;
import X.C1910470zhq;
import X.C1911960zkF;
import X.C961980b21;
import X.InterfaceC1912060zkP;
import Y.AObserverS267S0100000_37;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.locallife.dito.baseview.DitoStickLayout;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoTopShadowPlugin extends AbsDitoLifeCyclePlugin implements InterfaceC1912060zkP {
    public boolean d;
    public float e;
    public final Stack<Pair<String, Boolean>> f = new Stack<>();
    public final TransmitHandler g;
    public final Map<String, Pair<String, Boolean>> h;
    public final Lazy i;
    public final Lazy j;

    @Override // com.bytedance.locallife.dito.core.AbsDitoPlugin, X.InterfaceC1911430zjO
    public final String getName() {
        return "dito_top_shadow_plugin";
    }

    public DitoTopShadowPlugin() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DitoTopShadowPlugin_<init>_mainHandler");
        this.g = transmitHandler;
        this.h = new LinkedHashMap();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, BalanceExecutionNormalLow.ID));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 161));
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    public final void LJII() {
        super.LJII();
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null) {
            LJ().LJLILLLLZI().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 25));
            LJ().LJLJI().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 26));
        }
    }

    public final void LJIJJ() {
        boolean zBooleanValue;
        FrameLayout frameLayoutSV;
        DitoStickLayout ditoStickLayoutDW;
        Pair<String, Boolean> pairPeek;
        if (!this.f.empty() && (pairPeek = this.f.peek()) != null) {
            zBooleanValue = pairPeek.getSecond().booleanValue();
        } else {
            zBooleanValue = false;
        }
        View viewYV = null;
        if (zBooleanValue) {
            DitoFragment ditoFragmentLJFF = LJFF();
            if (ditoFragmentLJFF != null && (ditoStickLayoutDW = ditoFragmentLJFF.dW()) != null) {
                viewYV = (View) CollectionsKt___CollectionsKt.lastOrNull(C1910470zhq.LJ(ditoStickLayoutDW));
            }
            LJIJI(1.0f, viewYV);
            return;
        }
        if (this.f.empty() && this.d && this.e > 0.0f) {
            DitoFragment ditoFragmentLJFF2 = LJFF();
            if (ditoFragmentLJFF2 != null) {
                viewYV = ditoFragmentLJFF2.YV();
            }
            LJIJI(this.e, viewYV);
            return;
        }
        DitoFragment ditoFragmentLJFF3 = LJFF();
        if (ditoFragmentLJFF3 == null || (frameLayoutSV = ditoFragmentLJFF3.SV()) == null || !(frameLayoutSV.getBackground() instanceof C04AN)) {
            return;
        }
        frameLayoutSV.setBackground(null);
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILJJIL(C1906380zbF lifeData) {
        DitoStickLayout ditoStickLayoutDW;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().i.LIZJ("add_shadow_below_head", this);
        LJI().i.LIZJ("nav_bar_alpha_change", this);
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (ditoStickLayoutDW = ditoFragmentLJFF.dW()) != null) {
            ditoStickLayoutDW.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.j.getValue());
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILL(C1906380zbF lifeData) {
        DitoStickLayout ditoStickLayoutDW;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJI().i.LIZ("add_shadow_below_head", this);
        LJI().i.LIZ("nav_bar_alpha_change", this);
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF != null && (ditoStickLayoutDW = ditoFragmentLJFF.dW()) != null) {
            ditoStickLayoutDW.addOnLayoutChangeListener((View.OnLayoutChangeListener) this.j.getValue());
        }
    }

    public final void LJIJI(float f, View view) {
        FrameLayout frameLayoutSV;
        C961980b21 c961980b21;
        final int iArgb;
        if (view == null) {
            return;
        }
        boolean z = C1910470zhq.LIZ;
        Integer numLJIIIIZZ = C1910470zhq.LJIIIIZZ(view);
        if (numLJIIIIZZ != null) {
            int iIntValue = numLJIIIIZZ.intValue();
            DitoFragment ditoFragmentLJFF = LJFF();
            if (ditoFragmentLJFF != null && (frameLayoutSV = ditoFragmentLJFF.SV()) != null && (c961980b21 = (C961980b21) this.i.getValue()) != null) {
                if (f < 1.0f) {
                    int i = c961980b21.LIZ;
                    iArgb = Color.argb((int) (Color.alpha(i) * f), Color.red(i), Color.green(i), Color.blue(i));
                } else {
                    iArgb = c961980b21.LIZ;
                }
                final float f2 = c961980b21.LIZIZ;
                final float f3 = c961980b21.LIZJ;
                final float f4 = c961980b21.LIZLLL;
                final float f5 = iIntValue;
                frameLayoutSV.setBackground(new Drawable(iArgb, f2, f3, f4, f5) { // from class: X.04AN
                    public final float LIZ;
                    public final Paint LIZIZ;
                    public RectF LIZJ;

                    @Override // android.graphics.drawable.Drawable
                    public final int getOpacity() {
                        return -3;
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void setAlpha(int i2) {
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void setColorFilter(ColorFilter colorFilter) {
                        this.LIZIZ.setColorFilter(colorFilter);
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void draw(Canvas canvas) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        RectF rectF = this.LIZJ;
                        if (rectF != null) {
                            canvas.drawRect(rectF, this.LIZIZ);
                        }
                    }

                    @Override // android.graphics.drawable.Drawable
                    public final void setBounds(int i2, int i3, int i4, int i5) {
                        super.setBounds(i2, i3, i4, i5);
                        this.LIZJ = new RectF(i2, i3, i4, this.LIZ);
                    }

                    {
                        this.LIZ = f5;
                        Paint paint = new Paint();
                        this.LIZIZ = paint;
                        paint.setColor(0);
                        paint.setAntiAlias(true);
                        paint.setShadowLayer(f2, f3, f4, iArgb);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
                    }
                });
                frameLayoutSV.setLayerType(1, null);
            }
        }
    }

    @Override // X.InterfaceC1912060zkP
    public final boolean LJJIFFI(DitoViewModel viewModel, C1911960zkF ditoAction) {
        Number number;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(ditoAction, "ditoAction");
        String type = ditoAction.LIZ.getType();
        if (Intrinsics.areEqual(type, "add_shadow_below_head")) {
            this.d = true;
            return true;
        }
        if (Intrinsics.areEqual(type, "nav_bar_alpha_change")) {
            Map<String, Object> params = ditoAction.LIZ.getParams();
            Object obj = null;
            if (params != null) {
                obj = params.get("alpha");
            }
            if (!(obj instanceof Number) || (number = (Number) obj) == null) {
                number = 0;
            }
            this.e = number.floatValue();
            LJIJJ();
            return true;
        }
        return false;
    }
}
