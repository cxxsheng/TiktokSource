package com.ss.android.portrait.api.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes36.dex */
public final class EventWithPortraitsOneItem {

    @SerializedName("name")
    public String name;

    @SerializedName("names")
    public List<String> names;

    @SerializedName("portraits")
    public List<String> portraits;

    @SerializedName("video_portraits")
    public List<String> videoPortraits;

    public final String getName() {
        return this.name;
    }

    public final List<String> getNames() {
        return this.names;
    }

    public final List<String> getPortraits() {
        return this.portraits;
    }

    public final List<String> getVideoPortraits() {
        return this.videoPortraits;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(name=");
        sb.append(this.name);
        sb.append(", names=");
        sb.append(this.names);
        sb.append(", portraits=");
        sb.append(this.portraits);
        sb.append(", videoPortraits=");
        sb.append(this.videoPortraits);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNames(List<String> list) {
        this.names = list;
    }

    public final void setPortraits(List<String> list) {
        this.portraits = list;
    }

    public final void setVideoPortraits(List<String> list) {
        this.videoPortraits = list;
    }
}
