package com.ss.android.ugc.aweme.external.ui;

import X.C1G59;
import X.C530450KkS;
import android.content.Context;
import com.ss.android.ugc.aweme.PreloadVESoImpl;
import com.ss.android.ugc.aweme.experiment.BootFinishOptLowDeviceAB;
import com.ss.android.ugc.aweme.external.AVLegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.moments.service.MomentsServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AVCameraInitTask extends AVLegoTask {
    public static final AtomicBoolean b = new AtomicBoolean();
    public final WorkType a;

    @Override // com.ss.android.ugc.aweme.lego.LegoTask
    public final WorkType type() {
        return this.a;
    }

    public /* synthetic */ AVCameraInitTask() {
        this(WorkType.BOOT_FINISH);
    }

    public AVCameraInitTask(WorkType workType) {
        Intrinsics.checkNotNullParameter(workType, "workType");
        this.a = workType;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
    public final void run(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!b.compareAndSet(false, true)) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        C1G59.LJIILIIL(c530450KkS, "camera preLoad so start");
        PreloadVESoImpl.LJFF.getValue().preLoadVESo();
        C1G59.LJIILIIL(c530450KkS, "camera preLoad so end");
        if (!((Boolean) BootFinishOptLowDeviceAB.LJIIL.getValue()).booleanValue()) {
            MomentsServiceImpl.LIZ.getValue().preDownloadMomentsModel();
        }
    }
}
