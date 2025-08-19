package com.ss.android.ugc.aweme.recuserbiz.familiartab;

import X.AbstractC1025460cgP;
import X.InterfaceC972203kL;
import Y.AObjectS141S0100000_1;
import Y.AObjectS175S0100000_38;
import Y.AObjectS91S0200000_38;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory;
import com.ss.android.ugc.aweme.recuser.core.viewmodel.RecUserViewModel;
import com.ss.android.ugc.aweme.recuser.service.RecUserDataPreloader;
import com.ss.android.ugc.aweme.recuser.service.RecUserVMWrapper;
import com.ss.android.ugc.aweme.recuserbiz.familiartab.StoryFlowRecUserInserter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StoryFlowRecUserHorizontalLogicFactory implements IStoryFlowLogicFactory {
    public static StoryFlowRecUserHorizontalLogicFactory LIZJ() {
        return new StoryFlowRecUserHorizontalLogicFactory();
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final void LIZIZ(InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.familiar.story.IStoryFlowLogicFactory
    public final AbstractC1025460cgP LIZ(final InterfaceC972203kL context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AbstractC1025460cgP(context) { // from class: X.104h
            @Override // X.AbstractC1025460cgP
            public final void LIZ() {
                Map<String, RecUserVMWrapper> map = RecUserDataPreloader.LIZ;
                RecUserVMWrapper recUserVMWrapperLIZ = RecUserDataPreloader.LIZ();
                if (recUserVMWrapperLIZ != null) {
                    recUserVMWrapperLIZ.LIZIZ.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
                }
            }

            @Override // X.AbstractC1025460cgP
            public final void LIZJ() {
                Map<String, RecUserVMWrapper> map = RecUserDataPreloader.LIZ;
                RecUserVMWrapper recUserVMWrapperRemove = RecUserDataPreloader.LIZ.remove("story_waterfall_insert_rec_uer_horizontal_list");
                if (recUserVMWrapperRemove != null) {
                    recUserVMWrapperRemove.LIZIZ.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "storyListContext");
            }

            @Override // X.AbstractC1025460cgP
            public final void LJII(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                InterfaceC986203mb interfaceC986203mbLIZIZ = this.a.LIZIZ();
                if (interfaceC986203mbLIZIZ == null) {
                    return;
                }
                LifecycleOwner lifecycleOwner = this.a.getLifecycleOwner();
                if (StoryFlowRecUserInserter.LIZIZ() && lifecycleOwner != null) {
                    Map<String, RecUserVMWrapper> map = RecUserDataPreloader.LIZ;
                    AObjectS141S0100000_1 aObjectS141S0100000_1 = new AObjectS141S0100000_1(interfaceC986203mbLIZIZ, 64);
                    RecUserVMWrapper recUserVMWrapperLIZ = RecUserDataPreloader.LIZ();
                    if (recUserVMWrapperLIZ != null) {
                        recUserVMWrapperLIZ.LIZIZ().dl1(lifecycleOwner, new AObjectS91S0200000_38(recUserVMWrapperLIZ, new AObjectS141S0100000_1(aObjectS141S0100000_1, 63), 6));
                    }
                    AObjectS175S0100000_38 aObjectS175S0100000_38 = new AObjectS175S0100000_38(interfaceC986203mbLIZIZ, 199);
                    RecUserVMWrapper recUserVMWrapperLIZ2 = RecUserDataPreloader.LIZ();
                    if (recUserVMWrapperLIZ2 != null) {
                        AObjectS175S0100000_38 aObjectS175S0100000_382 = new AObjectS175S0100000_38(aObjectS175S0100000_38, 198);
                        RecUserViewModel recUserViewModelLIZIZ = recUserVMWrapperLIZ2.LIZIZ();
                        AObjectS91S0200000_38 aObjectS91S0200000_38 = new AObjectS91S0200000_38(recUserVMWrapperLIZ2, aObjectS175S0100000_382, 7);
                        recUserViewModelLIZIZ.getClass();
                        recUserViewModelLIZIZ.e.observe(lifecycleOwner, aObjectS91S0200000_38);
                    }
                }
            }
        };
    }
}
