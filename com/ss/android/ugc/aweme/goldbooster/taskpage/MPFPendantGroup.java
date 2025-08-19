package com.ss.android.ugc.aweme.goldbooster.taskpage;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrComponent;
import com.ss.android.ugc.aweme.goldbooster.client_ai.DylitePendantOhrPredictExperiment;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class MPFPendantGroup extends BaseComponentGroup<ViewModel> {
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(301));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
    public final String LIZLLL() {
        return "MPFPendantGroup";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponentGroup
    @Deprecated(message = "存在重构实验，新增component需要在该方法add，也要实现IBaseComponentFactory")
    public final void LIZJ() {
        if (DylitePendantOhrPredictExperiment.LIZIZ()) {
            LIZ(new DylitePendantOhrComponent());
        }
    }

    public final DylitePendantOhrComponent LJ() {
        return (DylitePendantOhrComponent) this.f.getValue();
    }
}
