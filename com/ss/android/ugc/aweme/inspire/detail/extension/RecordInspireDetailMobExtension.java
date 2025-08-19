package com.ss.android.ugc.aweme.inspire.detail.extension;

import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.inspire.detail.model.RecordInspireDetailFeedParam;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS62S0100100_38;

/* loaded from: classes33.dex */
public final class RecordInspireDetailMobExtension extends DetailFeedMobExtension<RecordInspireDetailFeedParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: com.ss.android.ugc.aweme.inspire.detail.extension.RecordInspireDetailMobExtension.stayTimeEvent.1
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
                CreativeMonitorExperiment.LJII("record_inspiration_tab_standing_time", new ALambdaS62S0100100_38(j, RecordInspireDetailMobExtension.this, 7));
            }
        };
    }
}
