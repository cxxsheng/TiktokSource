package com.mp4parser.streaming.extensions;

import com.mp4parser.streaming.TrackExtension;

/* loaded from: classes41.dex */
public class TrackIdTrackExtension implements TrackExtension {
    public long trackId;

    public long getTrackId() {
        return this.trackId;
    }

    public TrackIdTrackExtension(long j) {
        this.trackId = j;
    }
}
