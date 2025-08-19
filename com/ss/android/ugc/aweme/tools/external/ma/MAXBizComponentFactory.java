package com.ss.android.ugc.aweme.tools.external.ma;

import X.C0O4J;
import X.C2248641Ct1;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.tetris.State;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public final class MAXBizComponentFactory implements IBaseComponentFactory {
    public static volatile MAXBizComponentFactory LIZ;

    public static MAXBizComponentFactory LIZJ() {
        if (LIZ == null) {
            synchronized (MAXBizComponentFactory.class) {
                if (LIZ == null) {
                    LIZ = new MAXBizComponentFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final int order() {
        return ReportExperiment.REPORT_RANDOM_MAX;
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final C0O4J<State> LIZ() {
        return new MAXBizComponent();
    }

    @Override // com.ss.android.ugc.aweme.tetris.IBaseComponentFactory
    public final boolean LIZIZ() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C2248641Ct1.LIZIZ(new ALambdaS875S0100000_44(booleanRef, 548));
        if (booleanRef.element && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().enableXBizLocalCheck()) {
            return true;
        }
        return false;
    }
}
