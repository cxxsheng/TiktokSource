package com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes52.dex */
public final class DraftFeedbackMob$mobDraftFeedbackPopupClick$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ int $draftCnt;
    public final /* synthetic */ boolean $isAgree;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftFeedbackMob$mobDraftFeedbackPopupClick$1(int i, boolean z) {
        super(1);
        this.$draftCnt = i;
        this.$isAgree = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String str;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("draft_cnt", this.$draftCnt);
        if (this.$isAgree) {
            str = "agree";
        } else {
            str = "cancel";
        }
        creativeMobEvent.appendParam("click_type", str);
        return Unit.INSTANCE;
    }
}
