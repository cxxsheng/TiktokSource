package com.ss.android.ugc.aweme.familiar.friends_story.logic;

import X.AbstractC1025460cgP;
import X.InterfaceC972203kL;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryAbilityInjectionLogicFactory implements IStoryFlowLogicFactory {
    public static StoryAbilityInjectionLogicFactory LIZJ() {
        return new StoryAbilityInjectionLogicFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final void LIZIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final AbstractC1025460cgP LIZ(final InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1025460cgP(context) { // from class: X.03E3
            public final InterfaceC972203kL b;

            @Override // X.AbstractC1025460cgP
            public final void LIZ() {
                LifecycleOwner lifecycleOwner = this.b.getLifecycleOwner();
                if (lifecycleOwner == null) {
                    return;
                }
                C1025110cfq.LJII(lifecycleOwner);
            }

            @Override // X.AbstractC1025460cgP
            public final void LIZJ() {
                LifecycleOwner lifecycleOwner = this.b.getLifecycleOwner();
                if (lifecycleOwner == null) {
                    return;
                }
                C1025110cfq.LIZ(lifecycleOwner);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.b = context;
            }
        };
    }
}
