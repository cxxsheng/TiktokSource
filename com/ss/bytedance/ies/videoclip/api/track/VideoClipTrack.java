package com.ss.bytedance.ies.videoclip.api.track;

import com.ss.bytedance.ies.videoclip.api.segment.VideoClipSegment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class VideoClipTrack {
    public final List<VideoClipSegment> segments;

    public final List<VideoClipSegment> getSegments() {
        return this.segments;
    }

    public final void addSegment(VideoClipSegment videoClipSegment) {
        this.segments.add(videoClipSegment);
    }

    public VideoClipTrack(List<VideoClipSegment> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        this.segments = arrayList;
    }
}
