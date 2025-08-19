package com.ss.android.ugc.playerkit.simapicommon.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SelectBitrateRecord implements Serializable {
    public float cal_bandwidth_usage_factor;
    public int index_offset;
    public int internet_speed;
    public Map<String, SelectBitrateInput> playlist = new LinkedHashMap();
    public int selected_bitrate;

    public final float getCal_bandwidth_usage_factor() {
        return this.cal_bandwidth_usage_factor;
    }

    public final int getIndex_offset() {
        return this.index_offset;
    }

    public final int getInternet_speed() {
        return this.internet_speed;
    }

    public final Map<String, SelectBitrateInput> getPlaylist() {
        return this.playlist;
    }

    public final int getSelected_bitrate() {
        return this.selected_bitrate;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectBitrateRecord(index_offset=");
        sb.append(this.index_offset);
        sb.append(", cal_bandwidth_usage_factor=");
        sb.append(this.cal_bandwidth_usage_factor);
        sb.append(", internet_speed=");
        sb.append(this.internet_speed);
        sb.append(", selected_bitrate=");
        sb.append(this.selected_bitrate);
        sb.append(", playlist=");
        sb.append(this.playlist);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setCal_bandwidth_usage_factor(float f) {
        this.cal_bandwidth_usage_factor = f;
    }

    public final void setIndex_offset(int i) {
        this.index_offset = i;
    }

    public final void setInternet_speed(int i) {
        this.internet_speed = i;
    }

    public final void setSelected_bitrate(int i) {
        this.selected_bitrate = i;
    }

    public final void setPlaylist(Map<String, SelectBitrateInput> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.playlist = map;
    }

    public SelectBitrateRecord(int i, float f, int i2) {
        this.index_offset = i;
        this.cal_bandwidth_usage_factor = f;
        this.internet_speed = i2;
    }
}
