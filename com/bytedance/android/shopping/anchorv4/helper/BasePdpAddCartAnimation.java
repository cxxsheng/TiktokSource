package com.bytedance.android.shopping.anchorv4.helper;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.helios.statichook.window.WindowViewHook;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public abstract class BasePdpAddCartAnimation {
    public final Context LIZ;
    public Point LIZIZ;
    public Point LIZJ;
    public String LIZLLL;
    public final WindowManager LJ;

    public abstract ECDraweeView LIZ();

    public abstract WindowManager.LayoutParams LIZIZ();

    public abstract void LIZLLL(View view, Function0<Unit> function0);

    public BasePdpAddCartAnimation(Context context) {
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = new Point();
        this.LIZJ = new Point();
        Object systemService = context.getSystemService("window");
        if (systemService instanceof WindowManager) {
            windowManager = (WindowManager) systemService;
        } else {
            windowManager = null;
        }
        this.LJ = windowManager;
    }

    public final void LIZJ(Function0<Unit> function0) {
        ECDraweeView eCDraweeViewLIZ = LIZ();
        WindowManager.LayoutParams layoutParamsLIZIZ = LIZIZ();
        WindowManager windowManager = this.LJ;
        if (windowManager != null) {
            WindowViewHook.onWindowViewAdded(new Object[]{eCDraweeViewLIZ, layoutParamsLIZIZ});
            windowManager.addView(eCDraweeViewLIZ, layoutParamsLIZIZ);
        }
        LIZLLL(eCDraweeViewLIZ, new ALambdaS281S0300000_7((Function0) function0, (Function0<Unit>) eCDraweeViewLIZ, (View) this, (BasePdpAddCartAnimation) 19));
    }

    public final void LJ(int i, int i2, View view) {
        WindowManager.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if ((layoutParams2 instanceof WindowManager.LayoutParams) && (layoutParams = (WindowManager.LayoutParams) layoutParams2) != null) {
            layoutParams.x = i;
            layoutParams.y = i2;
            WindowManager windowManager = this.LJ;
            if (windowManager != null) {
                windowManager.updateViewLayout(view, layoutParams);
            }
        }
    }
}
