package com.bytedance.ies.ugc.aweme.classroom.course.video.gesture;

import X.AbstractC374180Eez;
import X.C842630Wuo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes14.dex */
public final class VideoPlayerPhysicalParametersViewModel extends AbstractC374180Eez<C842630Wuo> {
    public final MutableSharedFlow<C842630Wuo> b = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<C842630Wuo> Yk1() {
        return this.b;
    }

    public final void gl1(final float f, final float f2, final boolean z) {
        try {
            el1(new Function0<C842630Wuo>() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.VideoPlayerPhysicalParametersViewModel$changeVolume$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ C842630Wuo invoke() {
                    PhysicalParametersType physicalParametersType;
                    float f3 = f;
                    float f4 = f2;
                    if (z) {
                        physicalParametersType = PhysicalParametersType.VOLUME_BY_TOUCH;
                    } else {
                        physicalParametersType = PhysicalParametersType.VOLUME_BY_KEY_EVENT;
                    }
                    return new C842630Wuo(f3, f4, physicalParametersType);
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.cou6.vi.ges.vid104", "chavo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
