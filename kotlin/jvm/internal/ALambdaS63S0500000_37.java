package kotlin.jvm.internal;

import X.C1911940zkD;
import X.C1911960zkF;
import X.C1915450zps;
import X.C1915460zpt;
import android.view.View;
import com.bytedance.ies.ugc.aweme.cube.CubeContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.aweme.dito.provider.handler.DitoLocateActionHandler;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class ALambdaS63S0500000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS63S0500000_37 aLambdaS63S0500000_37) {
        ((AbstractInteractBehavior) aLambdaS63S0500000_37.l0).LJIIIZ();
        ((DitoLocateActionHandler) aLambdaS63S0500000_37.l4).LIZLLL((C1911940zkD) aLambdaS63S0500000_37.l1, (C1915450zps) aLambdaS63S0500000_37.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS63S0500000_37 aLambdaS63S0500000_37) {
        ((com.bytedance.locallife.dito.interact.AbstractInteractBehavior) aLambdaS63S0500000_37.l0).LJIIIZ();
        ((com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler) aLambdaS63S0500000_37.l4).LIZLLL((C1911960zkF) aLambdaS63S0500000_37.l1, (C1915460zpt) aLambdaS63S0500000_37.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS63S0500000_37 aLambdaS63S0500000_37) {
        IPoiLynxKitDelegate cubeInst = ((CubeContainerView) aLambdaS63S0500000_37.l4).getCubeInst();
        if (cubeInst != null) {
            cubeInst.updateGlobalProps((Map) aLambdaS63S0500000_37.l0, (CubeInternalSchemaModel) aLambdaS63S0500000_37.l3);
        }
        IPoiLynxKitDelegate cubeInst2 = ((CubeContainerView) aLambdaS63S0500000_37.l4).getCubeInst();
        if (cubeInst2 != null) {
            cubeInst2.load((CubeInternalSchemaModel) aLambdaS63S0500000_37.l2, (Function1) aLambdaS63S0500000_37.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS63S0500000_37 aLambdaS63S0500000_37) {
        com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate cubeInst = ((com.bytedance.locallife.cube.view.CubeContainerView) aLambdaS63S0500000_37.l4).getCubeInst();
        if (cubeInst != null) {
            cubeInst.updateGlobalProps((Map) aLambdaS63S0500000_37.l0, (com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS63S0500000_37.l3);
        }
        com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate cubeInst2 = ((com.bytedance.locallife.cube.view.CubeContainerView) aLambdaS63S0500000_37.l4).getCubeInst();
        if (cubeInst2 != null) {
            cubeInst2.load((com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS63S0500000_37.l2, (Function1) aLambdaS63S0500000_37.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0500000_37(Integer num, Integer num2, com.bytedance.locallife.dito.interact.AbstractInteractBehavior<? extends View> abstractInteractBehavior, com.bytedance.locallife.dito.common.provider.handler.DitoLocateActionHandler ditoLocateActionHandler, C1911960zkF c1911960zkF, C1915460zpt c1915460zpt) {
        super(0);
        this.$t = c1915460zpt;
        this.l3 = num;
        this.l0 = num2;
        this.l4 = abstractInteractBehavior;
        this.l1 = ditoLocateActionHandler;
        this.l2 = c1911960zkF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0500000_37(Integer num, Integer num2, AbstractInteractBehavior<? extends View> abstractInteractBehavior, DitoLocateActionHandler ditoLocateActionHandler, C1911940zkD c1911940zkD, C1915450zps c1915450zps) {
        super(0);
        this.$t = c1915450zps;
        this.l3 = num;
        this.l0 = num2;
        this.l4 = abstractInteractBehavior;
        this.l1 = ditoLocateActionHandler;
        this.l2 = c1911940zkD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0500000_37(CubeContainerView cubeContainerView, CubeContainerView cubeContainerView2, Map<String, Object> map, CubeInternalSchemaModel cubeInternalSchemaModel, CubeInternalSchemaModel cubeInternalSchemaModel2, Function1<? super LynxLoadConfig, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l4 = cubeContainerView;
        this.l0 = cubeContainerView2;
        this.l3 = map;
        this.l2 = cubeInternalSchemaModel;
        this.l1 = cubeInternalSchemaModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS63S0500000_37(com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView, com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView2, Map<String, Object> map, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel2, Function1<? super com.bytedance.locallife.cube.api.config.LynxLoadConfig, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l4 = cubeContainerView;
        this.l0 = cubeContainerView2;
        this.l3 = map;
        this.l2 = cubeInternalSchemaModel;
        this.l1 = cubeInternalSchemaModel2;
    }
}
