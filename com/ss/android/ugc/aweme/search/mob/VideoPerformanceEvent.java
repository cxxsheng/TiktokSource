package com.ss.android.ugc.aweme.search.mob;

import android.os.SystemClock;

/* loaded from: classes15.dex */
public final class VideoPerformanceEvent extends BaseMobEvent<VideoPerformanceEvent> {
    public long LJJIFFI;
    public long LJJII;

    public VideoPerformanceEvent() {
        super("search_video_play_performance");
    }

    @Override // X.AbstractC20793016Ib
    public final void LJIJI() {
        this.LJJIFFI = 0L;
        this.LJJII = 0L;
    }

    public final void LJJJJI() {
        if (this.LJJIFFI == 0) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.LJJII = jUptimeMillis;
        LJJI("video_ready_cost", String.valueOf(jUptimeMillis - this.LJJIFFI));
    }

    public final VideoPerformanceEvent LJJJJIZL() {
        if (this.LJJIFFI != 0 && this.LJJII != 0) {
            LJJI("video_render_cost", String.valueOf(SystemClock.uptimeMillis() - this.LJJIFFI));
            return this;
        }
        return null;
    }
}
