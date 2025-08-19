package com.ss.bytedance.ies.videoclip.api.segment;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.bytedance.ies.videoclip.api.configuration.IESVideoClipAudioConfiguration;
import com.ss.bytedance.ies.videoclip.api.resource.IResource;
import com.ss.bytedance.ies.videoclip.api.track.VideoConfiguration;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class VideoClipSegment {
    public final long alignOffset;
    public final IESVideoClipAudioConfiguration audioConfig;
    public final CMTime duration;
    public final IResource resource;
    public CMTime sourceStartTime;
    public final CMTime startTime;
    public final VideoConfiguration videoConfig;

    private Object[] getObjects() {
        return new Object[]{this.startTime, this.duration, this.resource, Long.valueOf(this.alignOffset), this.sourceStartTime, this.audioConfig, this.videoConfig};
    }

    public final VideoClipSegment copy(CMTime cMTime, CMTime cMTime2, IResource iResource, long j, CMTime cMTime3, IESVideoClipAudioConfiguration iESVideoClipAudioConfiguration, VideoConfiguration videoConfiguration) {
        return new VideoClipSegment(cMTime, cMTime2, iResource, j, cMTime3, iESVideoClipAudioConfiguration, videoConfiguration);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoClipSegment) {
            return CheckNpe.checkEqual(((VideoClipSegment) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VideoClipSegment:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getAlignOffset() {
        return this.alignOffset;
    }

    public final IESVideoClipAudioConfiguration getAudioConfig() {
        return this.audioConfig;
    }

    public final CMTime getDuration() {
        return this.duration;
    }

    public final IResource getResource() {
        return this.resource;
    }

    public final CMTime getSourceStartTime() {
        return this.sourceStartTime;
    }

    public final CMTime getStartTime() {
        return this.startTime;
    }

    public final VideoConfiguration getVideoConfig() {
        return this.videoConfig;
    }

    public final void setSourceStartTime(CMTime cMTime) {
        this.sourceStartTime = cMTime;
    }

    public VideoClipSegment(CMTime cMTime, CMTime cMTime2, IResource iResource, long j, CMTime cMTime3, IESVideoClipAudioConfiguration iESVideoClipAudioConfiguration, VideoConfiguration videoConfiguration) {
        this.startTime = cMTime;
        this.duration = cMTime2;
        this.resource = iResource;
        this.alignOffset = j;
        this.sourceStartTime = cMTime3;
        this.audioConfig = iESVideoClipAudioConfiguration;
        this.videoConfig = videoConfiguration;
    }
}
