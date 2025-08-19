package com.ss.android.ugc.aweme.services.social.composer;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ComposerParam {
    public List<String> images;
    public List<Mention> mentions;
    public List<String> videos;

    public final ComposerParam copy(List<String> list, List<String> list2, List<Mention> list3) {
        return new ComposerParam(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComposerParam)) {
            return false;
        }
        ComposerParam composerParam = (ComposerParam) obj;
        return Intrinsics.areEqual(this.videos, composerParam.videos) && Intrinsics.areEqual(this.images, composerParam.images) && Intrinsics.areEqual(this.mentions, composerParam.mentions);
    }

    public int hashCode() {
        List<String> list = this.videos;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.images;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Mention> list3 = this.mentions;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComposerParam(videos=");
        sb.append(this.videos);
        sb.append(", images=");
        sb.append(this.images);
        sb.append(", mentions=");
        sb.append(this.mentions);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getImages() {
        return this.images;
    }

    public final List<Mention> getMentions() {
        return this.mentions;
    }

    public final List<String> getVideos() {
        return this.videos;
    }

    public ComposerParam() {
        this(null, null, null);
    }

    public final void setImages(List<String> list) {
        this.images = list;
    }

    public final void setMentions(List<Mention> list) {
        this.mentions = list;
    }

    public final void setVideos(List<String> list) {
        this.videos = list;
    }

    public ComposerParam(List<String> list, List<String> list2, List<Mention> list3) {
        this.videos = list;
        this.images = list2;
        this.mentions = list3;
    }
}
