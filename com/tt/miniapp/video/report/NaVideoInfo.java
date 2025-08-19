package com.tt.miniapp.video.report;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes43.dex */
public final class NaVideoInfo {
    public String routeId = "";
    public String videoId = "";
    public String src = "";
    public AtomicLong initialStartTs = new AtomicLong(0);
    public AtomicLong srcChangeTs = new AtomicLong(0);
    public boolean hasPoster = false;
    public AtomicLong posterShowTs = new AtomicLong(0);
    public int posterSourceType = -1;
    public boolean autoPlay = false;
    public boolean usePrerender = false;
    public int prerenderStatus = 0;
    public boolean usePreCreateSurface = false;
    public boolean reusedVideoAcrossPages = false;
    public AtomicLong firstFrameTs = new AtomicLong(0);
    public AtomicLong firstPlayTs = new AtomicLong(0);
    public Integer errCode = null;
    public String errType = null;
    public String errMsg = null;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NaVideoInfo{routeId='");
        sb.append(this.routeId);
        sb.append('\'');
        sb.append(", videoId='");
        sb.append(this.videoId);
        sb.append('\'');
        sb.append(", initialStartTs=");
        sb.append(this.initialStartTs);
        sb.append(", srcChangeTs=");
        sb.append(this.srcChangeTs);
        sb.append(", hasPoster=");
        sb.append(this.hasPoster);
        sb.append(", posterShowTs=");
        sb.append(this.posterShowTs);
        sb.append(", autoPlay=");
        sb.append(this.autoPlay);
        sb.append(", usePrerender=");
        sb.append(this.usePrerender);
        sb.append(", prerenderStatus=");
        sb.append(this.prerenderStatus);
        sb.append(", usePreCreateSurface=");
        sb.append(this.usePreCreateSurface);
        sb.append(", reusedVideoAcrossPages=");
        sb.append(this.reusedVideoAcrossPages);
        sb.append(", firstFrameTs=");
        sb.append(this.firstFrameTs);
        sb.append(", firstPlayTs=");
        sb.append(this.firstPlayTs);
        sb.append(", errCode=");
        sb.append(this.errCode);
        sb.append(", errType='");
        sb.append(this.errType);
        sb.append('\'');
        sb.append(", errMsg='");
        sb.append(this.errMsg);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
