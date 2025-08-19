package com.ss.bytedance.ies.videoclip.api.configuration;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class IESVideoClipAudioConfiguration {
    public VolumeEdge endVolumeEdge;
    public final List<IESVideoClipAudioProcessorNode> nodes;
    public VolumeEdge startVolumeEdge;
    public float volume;
    public List<VolumeEdge> volumeEdges;

    public static class VolumeEdge {
        public float endVolume;
        public float startVolume;
        public CMTimeRange timeRange;

        public VolumeEdge() {
        }

        public float getEndVolume() {
            return this.endVolume;
        }

        public float getStartVolume() {
            return this.startVolume;
        }

        public CMTimeRange getTimeRange() {
            return this.timeRange;
        }

        public CMTime getDuration() {
            CMTimeRange cMTimeRange = this.timeRange;
            if (cMTimeRange != null) {
                return cMTimeRange.getDuration();
            }
            return CMTime.CMTimeZero;
        }

        public void setEndVolume(float f) {
            this.endVolume = f;
        }

        public void setStartVolume(float f) {
            this.startVolume = f;
        }

        public void setTimeRange(CMTimeRange cMTimeRange) {
            this.timeRange = cMTimeRange;
        }

        public void setDuration(CMTime cMTime) {
            this.timeRange = new CMTimeRange(CMTime.CMTimeZero, cMTime);
        }

        public float getVolume(CMTime cMTime) {
            long timeUs = cMTime.getTimeUs();
            float f = this.startVolume;
            return f + ((this.endVolume - f) * ((timeUs * 1.0f) / getDuration().getTimeUs()));
        }

        public VolumeEdge(CMTimeRange cMTimeRange, float f, float f2) {
            this.timeRange = cMTimeRange;
            this.startVolume = f;
            this.endVolume = f2;
        }

        public VolumeEdge(CMTime cMTime, float f, float f2) {
            this.timeRange = new CMTimeRange(CMTime.CMTimeZero, cMTime);
            this.startVolume = f;
            this.endVolume = f2;
        }
    }

    public VolumeEdge getEndVolumeEdge() {
        return this.endVolumeEdge;
    }

    public List<IESVideoClipAudioProcessorNode> getNodes() {
        return this.nodes;
    }

    public VolumeEdge getStartVolumeEdge() {
        return this.startVolumeEdge;
    }

    public float getVolume() {
        return this.volume;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public IESVideoClipAudioConfiguration m1010clone() {
        return new IESVideoClipAudioConfiguration(this.volume, this.nodes);
    }

    public IESVideoClipAudioConfiguration() {
        this(1.0f);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IESVideoClipAudioConfiguration{volume=");
        sb.append(this.volume);
        sb.append(", startVolumeEdge=");
        sb.append(this.startVolumeEdge);
        sb.append(", endVolumeEdge=");
        sb.append(this.endVolumeEdge);
        sb.append(", nodes=");
        sb.append(this.nodes);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setEndVolumeEdge(VolumeEdge volumeEdge) {
        this.endVolumeEdge = volumeEdge;
    }

    public void setStartVolumeEdge(VolumeEdge volumeEdge) {
        this.startVolumeEdge = volumeEdge;
    }

    public void setVolume(float f) {
        this.volume = f;
    }

    public void addAudioProcessorNode(IESVideoClipAudioProcessorNode iESVideoClipAudioProcessorNode) {
        this.nodes.add(iESVideoClipAudioProcessorNode);
    }

    public IESVideoClipAudioConfiguration(float f) {
        this(f, null, null);
    }

    public void setAudioProcessorNodes(List<IESVideoClipAudioProcessorNode> list) {
        this.nodes.clear();
        if (list != null) {
            this.nodes.addAll(list);
        }
    }

    public IESVideoClipAudioConfiguration(List<VolumeEdge> list) {
        this(1.0f, null, list);
    }

    public void addVolumeEdge(VolumeEdge volumeEdge) {
        if (volumeEdge == null) {
            return;
        }
        if (this.volumeEdges == null) {
            this.volumeEdges = new ArrayList();
        }
        this.volumeEdges.add(0, volumeEdge);
    }

    public float getVolume(CMTime cMTime) {
        VolumeEdge volumeEdge = this.startVolumeEdge;
        if (volumeEdge != null && volumeEdge.getTimeRange() != null && this.startVolumeEdge.getTimeRange().containsTime(cMTime)) {
            VolumeEdge volumeEdge2 = this.startVolumeEdge;
            return volumeEdge2.getVolume(cMTime.sub(volumeEdge2.getTimeRange().getStart()));
        }
        VolumeEdge volumeEdge3 = this.endVolumeEdge;
        if (volumeEdge3 != null && volumeEdge3.getTimeRange() != null && this.endVolumeEdge.getTimeRange().containsTime(cMTime)) {
            VolumeEdge volumeEdge4 = this.endVolumeEdge;
            return volumeEdge4.getVolume(cMTime.sub(volumeEdge4.getTimeRange().getStart()));
        }
        List<VolumeEdge> list = this.volumeEdges;
        if (list != null && !list.isEmpty()) {
            for (VolumeEdge volumeEdge5 : this.volumeEdges) {
                if (volumeEdge5 != null && volumeEdge5.getTimeRange() != null && volumeEdge5.getTimeRange().containsTime(cMTime)) {
                    return volumeEdge5.getVolume(cMTime.sub(volumeEdge5.getTimeRange().getStart()));
                }
            }
        }
        return this.volume;
    }

    public IESVideoClipAudioConfiguration(float f, List<IESVideoClipAudioProcessorNode> list) {
        this(f, list, null);
    }

    public IESVideoClipAudioConfiguration(float f, List<IESVideoClipAudioProcessorNode> list, List<VolumeEdge> list2) {
        this.volume = f;
        ArrayList arrayList = new ArrayList();
        this.nodes = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
        ArrayList arrayList2 = new ArrayList();
        this.volumeEdges = arrayList2;
        if (list2 != null) {
            arrayList2.addAll(list2);
        }
    }
}
