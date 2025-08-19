package com.ss.android.ugc.aweme.familiar.friends_story.logic;

import X.AbstractC1025460cgP;
import X.InterfaceC972203kL;
import android.view.View;
import com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes12.dex */
public final class StoryFlowDeleteLogicFactory implements IStoryFlowLogicFactory {
    public static StoryFlowDeleteLogicFactory LIZJ() {
        return new StoryFlowDeleteLogicFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final void LIZIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final AbstractC1025460cgP LIZ(final InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1025460cgP(context) { // from class: X.039o
            public final InterfaceC972203kL b;

            @Override // X.AbstractC1025460cgP
            public final void LIZJ() {
                EventBusWrapper.unregister(this);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "storyFlowContext");
                this.b = context;
            }

            @Override // X.AbstractC1025460cgP
            public final void LJII(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                EventBusWrapper.register(this);
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onVideoEvent(C21629419e5 event) {
                String str;
                InterfaceC986203mb interfaceC986203mbLIZIZ;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.LIZ == 2) {
                    Object obj = event.LIZIZ;
                    if ((obj instanceof String) && (str = (String) obj) != null && (interfaceC986203mbLIZIZ = this.b.LIZIZ()) != null) {
                        interfaceC986203mbLIZIZ.iD(str);
                    }
                }
            }
        };
    }
}
