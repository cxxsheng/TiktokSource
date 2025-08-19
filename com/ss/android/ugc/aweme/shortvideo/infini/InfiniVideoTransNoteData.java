package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniVideoTransNoteData implements Serializable {

    @CCG(draftName = "frame_time_in_video", owner = "litao.o")
    public Long frameTimeInVideo;

    @CCG(draftName = "select_frame_method", owner = "litao.o")
    public int selectFrameMethod;

    public final InfiniVideoTransNoteData copy(Long l, int i) {
        return new InfiniVideoTransNoteData(l, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniVideoTransNoteData)) {
            return false;
        }
        InfiniVideoTransNoteData infiniVideoTransNoteData = (InfiniVideoTransNoteData) obj;
        return Intrinsics.areEqual(this.frameTimeInVideo, infiniVideoTransNoteData.frameTimeInVideo) && this.selectFrameMethod == infiniVideoTransNoteData.selectFrameMethod;
    }

    public int hashCode() {
        Long l = this.frameTimeInVideo;
        return ((l == null ? 0 : l.hashCode()) * 31) + this.selectFrameMethod;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniVideoTransNoteData(frameTimeInVideo=");
        sb.append(this.frameTimeInVideo);
        sb.append(", selectFrameMethod=");
        sb.append(this.selectFrameMethod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getFrameTimeInVideo() {
        return this.frameTimeInVideo;
    }

    public final int getSelectFrameMethod() {
        return this.selectFrameMethod;
    }

    public InfiniVideoTransNoteData() {
        this(null, 0);
    }

    public final void setFrameTimeInVideo(Long l) {
        this.frameTimeInVideo = l;
    }

    public final void setSelectFrameMethod(int i) {
        this.selectFrameMethod = i;
    }

    public InfiniVideoTransNoteData(Long l, int i) {
        this.frameTimeInVideo = l;
        this.selectFrameMethod = i;
    }
}
