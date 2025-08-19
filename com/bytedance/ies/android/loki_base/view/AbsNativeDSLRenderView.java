package com.bytedance.ies.android.loki_base.view;

import X.C1519400pX5;
import X.C1553790qQY;
import X.C1673790tY6;
import X.InterfaceC21510018zv;
import android.view.View;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.init_params.LokiNativeDSLInitParams;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public abstract class AbsNativeDSLRenderView {
    public final LokiNativeDSLInitParams LIZ;

    public abstract void destroy();

    public abstract String getTAG();

    public abstract void load(Function1<? super View, Unit> function1);

    public abstract void onHide();

    public abstract void onShow();

    public abstract View realView();

    public abstract void setTAG(String str);

    public AbsNativeDSLRenderView(LokiNativeDSLInitParams initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
    }

    public final void logError(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Lazy lazy = LokiLogger.LIZ;
        LokiLogger.LIZIZ(getTAG(), errorMsg, null);
    }

    public void triggerDSLRenderDowngrade(String errorMsg) {
        InterfaceC21510018zv interfaceC21510018zv;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LokiComponentContextHolder contextHolder = this.LIZ.getContextHolder();
        C1519400pX5 c1519400pX5 = contextHolder.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            contextHolder.LJ.LJIIIIZZ().LJI(interfaceC21510018zv, new C1673790tY6(-100, 1, errorMsg));
        }
        C1553790qQY c1553790qQYLIZLLL = contextHolder.LJ.LIZLLL();
        if (c1553790qQYLIZLLL != null) {
            c1553790qQYLIZLLL.LIZIZ(-100, this.LIZ.getContextHolder().LJFF.getComponentType(), errorMsg, this.LIZ.getContextHolder().LJFF.getComponentId());
        }
    }
}
