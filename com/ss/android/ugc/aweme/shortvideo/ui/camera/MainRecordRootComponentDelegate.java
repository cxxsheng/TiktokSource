package com.ss.android.ugc.aweme.shortvideo.ui.camera;

import X.AbstractC684070Qle;
import X.C690140QvR;
import X.C690190QvW;
import X.InterfaceC680210QfQ;
import X.InterfaceC688720Qt9;
import X.InterfaceC690160QvT;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.performance.ScheduleType;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class MainRecordRootComponentDelegate implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final InterfaceC688720Qt9 b;
    public final ScheduleType c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public MainRecordRootComponentDelegate(ObjectContainer diContainer, InterfaceC688720Qt9 switchRootApiComponent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(switchRootApiComponent, "switchRootApiComponent");
        this.a = diContainer;
        this.b = switchRootApiComponent;
        this.c = ScheduleType.DEFAULT;
    }

    public final void LIZ(AbstractC684070Qle cameraRoot, final Function0<Unit> show) {
        Intrinsics.checkNotNullParameter(cameraRoot, "cameraRoot");
        Intrinsics.checkNotNullParameter(show, "show");
        PerfStepMonitor perfStepMonitor = PerfStepMonitor.LIZ;
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(283));
        C690190QvW c690190QvW = new C690190QvW("record");
        List<InterfaceC690160QvT> list = C690140QvR.LIZ;
        C690140QvR.LIZLLL = c690190QvW;
        C690140QvR.LIZJ(ScheduleType.ACTIVITY_CREATED);
        if (Intrinsics.areEqual(this.b.Q1(), cameraRoot)) {
            final ScheduleType scheduleType = this.c;
            if (scheduleType.compareTo(C690140QvR.LIZIZ) <= 0) {
                show.invoke();
            } else {
                C690140QvR.LIZ.add(new InterfaceC690160QvT() { // from class: X.0QvM
                    @Override // X.InterfaceC690160QvT
                    public final void LIZ(ScheduleType state) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        if (scheduleType == state) {
                            show.invoke();
                        }
                    }
                });
            }
        }
        perfStepMonitor.path("creative_tools_pref_path_record_first_frame", AFLambdaS371S0000000_16.get$arr$(284));
    }
}
