package com.ss.android.ugc.aweme.mate.obd.ui;

import X.AbstractC1025460cgP;
import X.InterfaceC972203kL;
import com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MateObdStoryFlowLogicFactory implements IStoryFlowLogicFactory {
    public static MateObdStoryFlowLogicFactory LIZJ() {
        return new MateObdStoryFlowLogicFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final void LIZIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final AbstractC1025460cgP LIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new MateObdStoryFlowLogic(context);
    }
}
