package com.bytedance.ies.ugc.aweme.dito.plugin;

import X.C04AM;
import X.C1906430zbK;
import X.C1911940zkD;
import X.C506430Jmo;
import X.C961970b20;
import X.InterfaceC1912050zkO;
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
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoTopShadowPlugin extends AbsDitoLifeCyclePlugin implements InterfaceC1912050zkO {
    public boolean d;
    public float e;
    public final Stack<Pair<String, Boolean>> f = new Stack<>();
    public final Map<String, Pair<String, Boolean>> g = new LinkedHashMap();
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 106));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 107));

    @Override // com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin, X.InterfaceC1911420zjN
    public final String getName() {
        return "dito_top_shadow_plugin";
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null) {
            LIZ().LJLIL().observe(ditoFragmentLIZIZ, new C506430Jmo(new ALambdaS921S0100000_37(this, 201)));
            LIZ().LJLILLLLZI().observe(ditoFragmentLIZIZ, new C506430Jmo(new ALambdaS921S0100000_37(this, 202)));
        }
    }

    public final void LJIILLIIL() {
        boolean zBooleanValue;
        FrameLayout frameLayoutRV;
        DitoStickLayout ditoStickLayoutAW;
        Pair<String, Boolean> pairPeek;
        if (!this.f.empty() && (pairPeek = this.f.peek()) != null) {
            zBooleanValue = pairPeek.getSecond().booleanValue();
        } else {
            zBooleanValue = false;
        }
        View viewWV = null;
        if (zBooleanValue) {
            DitoFragment ditoFragmentLIZIZ = LIZIZ();
            if (ditoFragmentLIZIZ != null && (ditoStickLayoutAW = ditoFragmentLIZIZ.aW()) != null) {
                viewWV = (View) CollectionsKt___CollectionsKt.lastOrNull((List) DitoUIUtils.INSTANCE.getChildren(ditoStickLayoutAW));
            }
            LJIILL(1.0f, viewWV);
            return;
        }
        if (this.f.empty() && this.d && this.e > 0.0f) {
            DitoFragment ditoFragmentLIZIZ2 = LIZIZ();
            if (ditoFragmentLIZIZ2 != null) {
                viewWV = ditoFragmentLIZIZ2.WV();
            }
            LJIILL(this.e, viewWV);
            return;
        }
        DitoFragment ditoFragmentLIZIZ3 = LIZIZ();
        if (ditoFragmentLIZIZ3 == null || (frameLayoutRV = ditoFragmentLIZIZ3.RV()) == null || !(frameLayoutRV.getBackground() instanceof C04AM)) {
            return;
        }
        frameLayoutRV.setBackground(null);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906430zbK lifeData) {
        DitoStickLayout ditoStickLayoutAW;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().i.LIZIZ("add_shadow_below_head", this);
        LJ().i.LIZIZ("nav_bar_alpha_change", this);
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null && (ditoStickLayoutAW = ditoFragmentLIZIZ.aW()) != null) {
            ditoStickLayoutAW.removeOnLayoutChangeListener((View.OnLayoutChangeListener) this.i.getValue());
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJJI(C1906430zbK lifeData) {
        DitoStickLayout ditoStickLayoutAW;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        LJ().i.LIZ("add_shadow_below_head", this);
        LJ().i.LIZ("nav_bar_alpha_change", this);
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null && (ditoStickLayoutAW = ditoFragmentLIZIZ.aW()) != null) {
            ditoStickLayoutAW.addOnLayoutChangeListener((View.OnLayoutChangeListener) this.i.getValue());
        }
    }

    public final void LJIILL(float f, View view) {
        FrameLayout frameLayoutRV;
        C961970b20 c961970b20;
        final int iArgb;
        if (view == null) {
            return;
        }
        DitoUIUtils.INSTANCE.getClass();
        Integer numLJI = DitoUIUtils.LJI(view);
        if (numLJI != null) {
            int iIntValue = numLJI.intValue();
            DitoFragment ditoFragmentLIZIZ = LIZIZ();
            if (ditoFragmentLIZIZ != null && (frameLayoutRV = ditoFragmentLIZIZ.RV()) != null && (c961970b20 = (C961970b20) this.h.getValue()) != null) {
                if (f < 1.0f) {
                    int i = c961970b20.LIZ;
                    iArgb = Color.argb((int) (Color.alpha(i) * f), Color.red(i), Color.green(i), Color.blue(i));
                } else {
                    iArgb = c961970b20.LIZ;
                }
                final float f2 = c961970b20.LIZIZ;
                final float f3 = c961970b20.LIZJ;
                final float f4 = c961970b20.LIZLLL;
                final float f5 = iIntValue;
                frameLayoutRV.setBackground(new Drawable(iArgb, f2, f3, f4, f5) { // from class: X.04AM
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
                frameLayoutRV.setLayerType(1, null);
            }
        }
    }

    @Override // X.InterfaceC1912050zkO
    public final boolean LJJIIZ(DitoViewModel viewModel, C1911940zkD ditoAction) {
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
            LJIILLIIL();
            return true;
        }
        return false;
    }
}
