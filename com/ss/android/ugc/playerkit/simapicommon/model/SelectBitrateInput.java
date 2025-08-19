package com.ss.android.ugc.playerkit.simapicommon.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SelectBitrateInput implements Serializable {
    public String aweme_id;
    public List<Integer> bitrate_set;
    public List<Long> cached_size;
    public int played_dur;
    public List<Integer> quality_set;
    public double video_dur;
    public String video_format;

    public final String getAweme_id() {
        return this.aweme_id;
    }

    public final List<Integer> getBitrate_set() {
        return this.bitrate_set;
    }

    public final List<Long> getCached_size() {
        return this.cached_size;
    }

    public final int getPlayed_dur() {
        return this.played_dur;
    }

    public final List<Integer> getQuality_set() {
        return this.quality_set;
    }

    public final double getVideo_dur() {
        return this.video_dur;
    }

    public final String getVideo_format() {
        return this.video_format;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectBitrateInput(aweme_id='");
        sb.append(this.aweme_id);
        sb.append("', played_dur=");
        sb.append(this.played_dur);
        sb.append(", video_dur=");
        sb.append(this.video_dur);
        sb.append(", video_format='");
        sb.append(this.video_format);
        sb.append("',cached_size=");
        sb.append(this.cached_size);
        sb.append(", bitrate_set=");
        sb.append(this.bitrate_set);
        sb.append(", quality_set=");
        sb.append(this.quality_set);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setPlayed_dur(int i) {
        this.played_dur = i;
    }

    public final void setVideo_dur(double d) {
        this.video_dur = d;
    }

    public final void setAweme_id(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aweme_id = str;
    }

    public final void setBitrate_set(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bitrate_set = list;
    }

    public final void setCached_size(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cached_size = list;
    }

    public final void setQuality_set(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.quality_set = list;
    }

    public final void setVideo_format(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.video_format = str;
    }

    public SelectBitrateInput(String aweme_id, List<Long> cached_size, List<Integer> bitrate_set, List<Integer> quality_set) {
        Intrinsics.checkNotNullParameter(aweme_id, "aweme_id");
        Intrinsics.checkNotNullParameter(cached_size, "cached_size");
        Intrinsics.checkNotNullParameter(bitrate_set, "bitrate_set");
        Intrinsics.checkNotNullParameter(quality_set, "quality_set");
        this.aweme_id = aweme_id;
        this.cached_size = cached_size;
        this.bitrate_set = bitrate_set;
        this.quality_set = quality_set;
        this.video_format = "mp4";
    }
}
