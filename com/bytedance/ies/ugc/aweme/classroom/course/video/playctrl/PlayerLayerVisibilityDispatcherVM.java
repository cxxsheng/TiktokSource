package com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl;

import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import kotlin.jvm.internal.ALambdaS30S0010000_20;
import kotlin.jvm.internal.ALambdaS9S0120000_20;

/* loaded from: classes14.dex */
public final class PlayerLayerVisibilityDispatcherVM extends BaseStateViewModel<PlayerLayerVisibilityState> {
    public final PlayerLayerVisibilityState c = new PlayerLayerVisibilityState(false, false, new CompleteLayerShow(false, false, null));

    @Override // com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel
    public final PlayerLayerVisibilityState gl1() {
        return this.c;
    }

    public final void kl1(boolean z) {
        il1(new ALambdaS30S0010000_20(z, 2));
    }

    public final void ll1(boolean z) {
        il1(new ALambdaS30S0010000_20(z, 3));
    }

    public final void jl1(boolean z, LessonState lessonState) {
        il1(new ALambdaS9S0120000_20(true, z, lessonState, 0));
    }
}
