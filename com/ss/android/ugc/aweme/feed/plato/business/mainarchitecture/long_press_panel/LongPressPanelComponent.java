package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.long_press_panel;

import X.InterfaceC1659530tB6;
import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.Serializable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LongPressPanelComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LongPressPanelComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        Pair pair;
        Long l;
        int i;
        Intent intent;
        Intent intent2;
        super.onResume();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Activity activityP = this.a.getActivityP();
        Serializable serializableExtra = null;
        if (activityP != null && (intent2 = activityP.getIntent()) != null) {
            serializableExtra = intent2.getSerializableExtra("lpp_extra");
        }
        if ((serializableExtra instanceof Pair) && (pair = (Pair) serializableExtra) != null) {
            Object first = pair.getFirst();
            if ((first instanceof String) && first != null) {
                Object second = pair.getSecond();
                if ((second instanceof Long) && (l = (Long) second) != null) {
                    long jLongValue = jCurrentTimeMillis - l.longValue();
                    if (Intrinsics.areEqual(first, "duet")) {
                        i = 3000;
                    } else if (Intrinsics.areEqual(first, "livesdk_co_play")) {
                        i = ReportExperiment.REPORT_RANDOM_MAX;
                    } else {
                        i = 0;
                    }
                    if (jLongValue < i) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("false_touch", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("from_page", "long_press"), TuplesKt.to("touch_type", first)), "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.long_press_panel.LongPressPanelComponent", "com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.long_press_panel.LongPressPanelComponent", "reportFalseTouchIfNeeded", "()V", "0");
                    }
                    Activity activityP2 = this.a.getActivityP();
                    if (activityP2 != null && (intent = activityP2.getIntent()) != null) {
                        intent.removeExtra("lpp_extra");
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressPanelComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }
}
