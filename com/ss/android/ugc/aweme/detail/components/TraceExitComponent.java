package com.ss.android.ugc.aweme.detail.components;

import X.C2002107m4;
import X.InterfaceC1659530tB6;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TraceExitComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "TraceExitComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        Fragment fragmentP;
        String eventType;
        if (!AppMonitor.INSTANCE.isAppBackground() || (fragmentP = this.a.getFragmentP()) == null || !fragmentP.getUserVisibleHint() || (eventType = this.a.getFeedParamP().getEventType()) == null || !Intrinsics.areEqual(eventType, "homepage_hot")) {
            return;
        }
        Aweme awemeAl1 = C2002107m4.al1(LJJLIIJ());
        Aweme currentItem = this.a.feedDataContext().getCurrentItem();
        if (Intrinsics.areEqual(awemeAl1, currentItem) && currentItem != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            String groupIdForMob = currentItem.getGroupIdForMob();
            if (groupIdForMob == null) {
                groupIdForMob = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
            eventMapBuilderNewBuilder.appendParam("author_id", currentItem.getAuthorUid());
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("session_terminate", mapBuilder, "com.ss.android.ugc.aweme.detail.components.TraceExitComponent", "com.ss.android.ugc.aweme.detail.components.TraceExitComponent", "traceWatchingVideo", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TraceExitComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
