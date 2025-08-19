package com.ss.android.ugc.aweme.dsp.playpage.event;

import X.C2192031Aju;
import com.ss.android.ugc.aweme.dsp.common.BaseMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class StayDspPlayerEvent extends BaseMobEvent {
    public static final C2192031Aju Companion = new Object() { // from class: X.1Aju
    };
    public long pageDuration;
    public final String eventName = "stay_dsp_player";
    public String enterFrom = "";
    public String page = "dsp_player";
    public String openMethod = "";

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.BaseMobEvent
    public String getEventName() {
        return this.eventName;
    }

    public final String getOpenMethod() {
        return this.openMethod;
    }

    public final String getPage() {
        return this.page;
    }

    public final long getPageDuration() {
        return this.pageDuration;
    }

    public final void setPageDuration(long j) {
        this.pageDuration = j;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setOpenMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.openMethod = str;
    }

    public final void setPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.page = str;
    }
}
