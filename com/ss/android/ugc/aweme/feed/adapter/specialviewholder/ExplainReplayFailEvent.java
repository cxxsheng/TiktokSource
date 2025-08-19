package com.ss.android.ugc.aweme.feed.adapter.specialviewholder;

import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;

/* loaded from: classes16.dex */
public final class ExplainReplayFailEvent extends CommonMetricsEvent<ExplainReplayFailEvent> {
    public String LJJJJZ;
    public String LJJJJZI;
    public String LJJJLIIL;

    public ExplainReplayFailEvent() {
        super("explain_replay_fail_event");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIIJJI() {
        LIZLLL("enter_from", this.LJJJJZ);
        LIZLLL("aweme_id", this.LJJJJZI);
        LIZLLL("playback_data", this.LJJJLIIL);
    }
}
