package com.ss.android.ugc.aweme.familiar.friends_story.logic;

import X.AbstractC1025460cgP;
import X.InterfaceC972203kL;
import android.view.View;
import com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PerformanceLogicFactory implements IStoryFlowLogicFactory {
    public static PerformanceLogicFactory LIZJ() {
        return new PerformanceLogicFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final void LIZIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final AbstractC1025460cgP LIZ(final InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1025460cgP(context) { // from class: X.02rZ
            @Override // X.AbstractC1025460cgP
            public final void LIZ() {
            }

            @Override // X.AbstractC1025460cgP
            public final void LJII(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
    }
}
