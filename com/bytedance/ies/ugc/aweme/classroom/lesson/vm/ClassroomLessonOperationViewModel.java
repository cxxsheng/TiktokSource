package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import X.AbstractC374180Eez;
import X.C0X0O;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.foundation.IHostExecutors;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostExecutors;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.ALambdaS133S0110000_20;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes14.dex */
public final class ClassroomLessonOperationViewModel extends AbstractC374180Eez<LessonOperationState> {
    public final ExecutorCoroutineDispatcher b;
    public final MutableSharedFlow<LessonOperationState> c;

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<LessonOperationState> Yk1() {
        return this.c;
    }

    @Override // X.AbstractC374180Eez
    public final CoroutineDispatcher Zk1() {
        return this.b;
    }

    public ClassroomLessonOperationViewModel() {
        IBaseHostExecutors iBaseHostExecutors = (IBaseHostExecutors) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostExecutors.class));
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = (iBaseHostExecutors == null || (executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = iBaseHostExecutors.singleThreadExecutors()) == null) ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor() : executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        Intrinsics.checkNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor);
        this.b = ExecutorsKt.from(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor);
        this.c = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);
    }

    public final void kl1(OrientationType fromOrientation) {
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        el1(new ALambdaS851S0100000_20(fromOrientation, BalanceExecutionNormalLow.ID));
    }

    public final void ll1(OrientationType fromOrientation) {
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        el1(new ALambdaS851S0100000_20(fromOrientation, 161));
    }

    public final void il1(OrientationType fromOrientation, boolean z) {
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        el1(new ALambdaS133S0110000_20(z, fromOrientation, 5));
    }

    public final void jl1(OrientationType fromOrientation, boolean z) {
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        el1(new ALambdaS133S0110000_20(fromOrientation, z, 6));
    }

    public static void gl1(ClassroomLessonOperationViewModel classroomLessonOperationViewModel, VideoHeightType heightType) {
        classroomLessonOperationViewModel.getClass();
        Intrinsics.checkNotNullParameter(heightType, "heightType");
        classroomLessonOperationViewModel.el1(new ALambdaS133S0110000_20(heightType, true, 4));
    }

    public final void hl1(LessonCategoryState category, OrientationType fromOrientation, LessonListSourceType nextSource) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(nextSource, "nextSource");
        Intrinsics.checkNotNullParameter(fromOrientation, "fromOrientation");
        el1(new ALambdaS294S0300000_20(category, fromOrientation, nextSource, 8));
    }
}
