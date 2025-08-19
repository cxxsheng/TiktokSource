package com.ss.android.ugc.aweme.familiar.friends_story.logic;

import X.AbstractC1025460cgP;
import X.C985703mW;
import X.InterfaceC972203kL;
import com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryFlowPublishInsertLogicFactory implements IStoryFlowLogicFactory {
    public static StoryFlowPublishInsertLogicFactory LIZJ() {
        return new StoryFlowPublishInsertLogicFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final void LIZIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final AbstractC1025460cgP LIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C985703mW(context);
    }
}
