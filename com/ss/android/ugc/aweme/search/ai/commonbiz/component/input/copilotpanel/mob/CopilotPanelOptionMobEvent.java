package com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel.mob;

import com.ss.android.ugc.aweme.search.ai.commonbiz.component.input.copilotpanel.mob.CopilotPanelOptionMobEvent;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class CopilotPanelOptionMobEvent<T extends CopilotPanelOptionMobEvent<T>> extends BaseSearchMobEvent<T> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CopilotPanelOptionMobEvent(String event) {
        super(event);
        Intrinsics.checkNotNullParameter(event, "event");
    }
}
