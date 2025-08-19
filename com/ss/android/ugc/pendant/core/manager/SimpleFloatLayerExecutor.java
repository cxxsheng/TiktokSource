package com.ss.android.ugc.pendant.core.manager;

import X.C1102220egD;
import X.C1127740fLN;
import X.C1128120fLz;
import X.C1128980fNN;
import X.C1129010fNQ;
import X.C1129030fNS;
import X.C1129130fNc;
import X.InterfaceC1128130fM0;
import X.InterfaceC1128610fMm;
import X.InterfaceC1129050fNU;
import X.InterfaceC1129060fNV;
import X.InterfaceC1129150fNe;
import X.InterfaceC1129240fNn;
import android.app.Activity;
import android.graphics.PointF;
import android.view.View;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.pendant.core.manager.SimpleFloatLayerExecutor;
import com.ss.android.ugc.pendant.core.model.FloatLayerState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SimpleFloatLayerExecutor implements InterfaceC1129050fNU {
    public final InterfaceC1129060fNV LIZ;
    public final String LIZIZ;
    public final FloatLayerState LIZJ;
    public final String LIZLLL;
    public final Function1<PointF, Unit> LJ;
    public final C1128120fLz LJFF;
    public final C1129130fNc LJI;
    public final InterfaceC1129150fNe LJII;

    @Override // X.InterfaceC1128170fM4
    public final C1128120fLz LIZJ(Activity activity) {
        return null;
    }

    @Override // X.InterfaceC1129050fNU
    public final void LJFF(Activity activity, InterfaceC1128610fMm layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
    }

    @Override // X.InterfaceC1129050fNU
    public final InterfaceC1129150fNe LJIIJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1129050fNU
    public final C1129130fNc LJIILL() {
        return this.LJI;
    }

    @Override // X.InterfaceC1129050fNU
    public final InterfaceC1129060fNV getConfig() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1129050fNU
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1129050fNU
    public final FloatLayerState getStage() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1128170fM4
    public final C1129130fNc LJIILIIL() {
        return LJIILL();
    }

    @Override // X.InterfaceC1128170fM4
    public final List<C1128120fLz> LJIILJJIL() {
        return new ArrayList();
    }

    public SimpleFloatLayerExecutor(InterfaceC1129060fNV config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        config.getType();
        this.LIZIZ = C1129030fNS.LIZ("pendant", config.getName());
        this.LIZJ = FloatLayerState.ON_PENDING;
        this.LIZLLL = "SimpleFloatLayerExecutor";
        ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(this, 287);
        this.LJ = aLambdaS909S0100000_25;
        this.LJFF = new C1128120fLz(new InterfaceC1128130fM0() { // from class: X.0fNm
            @Override // X.InterfaceC1128130fM0
            public final void release() {
            }

            @Override // X.InterfaceC1128130fM0
            public final View getView() {
                return new View(UGFileUtilsKt.getContext());
            }
        }, new FloatViewLayout(UGFileUtilsKt.getContext()), aLambdaS909S0100000_25);
        C1129130fNc c1129130fNc = new C1129130fNc(config, new InterfaceC1129240fNn<Object>() { // from class: X.0fNb
            @Override // X.InterfaceC1129240fNn
            public final void LIZ(Object oldValue, Object newValue, String propertyName) {
                Intrinsics.checkNotNullParameter(propertyName, "propertyName");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                if (Intrinsics.areEqual(propertyName, "positionChange")) {
                    PointF pointF = null;
                    if (!(oldValue instanceof PointF)) {
                        oldValue = null;
                    }
                    if (newValue instanceof PointF) {
                        pointF = (PointF) newValue;
                    }
                    String str = this.LIZ.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("positionChange：");
                    sb.append(this.LIZ.LIZ.getName());
                    sb.append(' ');
                    sb.append(oldValue);
                    sb.append(" newPosition ");
                    sb.append(pointF);
                    C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
                    if (pointF != null && !Intrinsics.areEqual(oldValue, pointF)) {
                        if (Intrinsics.areEqual(this.LIZ.LIZ.LJ(), Boolean.TRUE)) {
                            this.LIZ.LIZ.getType();
                            if (!Intrinsics.areEqual(((LinkedHashMap) C1129110fNa.LIZ).get("pendant"), pointF)) {
                                this.LIZ.LIZ.getType();
                                C1129110fNa.LIZIZ("pendant", this.LIZ.LIZ.getName(), pointF);
                            }
                        }
                        SimpleFloatLayerExecutor simpleFloatLayerExecutor = this.LIZ;
                        if (simpleFloatLayerExecutor.LIZJ == FloatLayerState.ON_SHOWED) {
                            String str2 = simpleFloatLayerExecutor.LIZLLL;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("view position：newPosition ");
                            sb2.append(pointF);
                            C1102220egD.LIZJ(str2, StringBuilderCache.release(sb2));
                        }
                        SimpleFloatLayerExecutor simpleFloatLayerExecutor2 = this.LIZ;
                        InterfaceC1129150fNe interfaceC1129150fNe = simpleFloatLayerExecutor2.LJII;
                        if (interfaceC1129150fNe != null) {
                            interfaceC1129150fNe.LLLFF(simpleFloatLayerExecutor2.LJFF);
                        }
                    }
                }
            }
        });
        this.LJI = c1129130fNc;
        this.LJII = C1129010fNQ.LIZ(c1129130fNc);
    }

    @Override // X.InterfaceC1129050fNU
    public final boolean LIZLLL(InterfaceC1128610fMm layerContext) {
        InterfaceC1129150fNe interfaceC1129150fNe;
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.LJI.LIZIZ.LJI();
        C1127740fLN c1127740fLNLIZ = layerContext.LIZ();
        if (c1127740fLNLIZ != null && Intrinsics.areEqual(c1127740fLNLIZ.LIZ("PinchMode"), Boolean.TRUE)) {
            return false;
        }
        this.LJI.LIZIZ.LIZJ();
        C1127740fLN c1127740fLNLIZ2 = layerContext.LIZ();
        if ((c1127740fLNLIZ2 != null && Intrinsics.areEqual(c1127740fLNLIZ2.LIZ("TeenagerMode"), Boolean.TRUE)) || (interfaceC1129150fNe = this.LJII) == null || !interfaceC1129150fNe.LIZLLL(layerContext)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1129050fNU
    public final void LJIIZILJ(Activity activity, C1128980fNN layerContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        InterfaceC1129150fNe interfaceC1129150fNe = this.LJII;
        if (interfaceC1129150fNe != null) {
            interfaceC1129150fNe.LJJJZ(activity, this.LJFF);
        }
    }

    @Override // X.InterfaceC1129050fNU
    public final void LJI(InterfaceC1128610fMm layerContext, Function0<Unit> hideCallBack) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(hideCallBack, "hideCallBack");
        String str = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide: ");
        sb.append(this.LJI.LIZIZ.getName());
        C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
        InterfaceC1129150fNe interfaceC1129150fNe = this.LJII;
        if (interfaceC1129150fNe != null) {
            interfaceC1129150fNe.LLLLJ(layerContext, this.LJFF, hideCallBack);
        }
    }

    @Override // X.InterfaceC1129050fNU
    public final void LJ(InterfaceC1128610fMm layerContext, boolean z, Function0<Unit> showCallback) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(showCallback, "showCallback");
        String str = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show: ");
        sb.append(this.LJI.LIZIZ.getName());
        C1102220egD.LIZJ(str, StringBuilderCache.release(sb));
        if (z) {
            InterfaceC1129150fNe interfaceC1129150fNe = this.LJII;
            if (interfaceC1129150fNe != null) {
                interfaceC1129150fNe.LJJLJ(layerContext, this.LJFF, showCallback);
                return;
            }
            return;
        }
        InterfaceC1129150fNe interfaceC1129150fNe2 = this.LJII;
        if (interfaceC1129150fNe2 == null) {
            return;
        }
        interfaceC1129150fNe2.LLLLLIL(layerContext, this.LJFF, showCallback);
    }
}
