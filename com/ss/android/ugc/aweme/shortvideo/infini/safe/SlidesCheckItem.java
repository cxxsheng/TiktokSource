package com.ss.android.ugc.aweme.shortvideo.infini.safe;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SlidesCheckItem implements Serializable {

    @SerializedName("audio_check")
    public final int audioCheck;

    @SerializedName("image_check")
    public final int imageCheck;

    @SerializedName("tos_uri")
    public final String tosUri;

    @SerializedName("video_check")
    public final int videoCheck;

    public final SlidesCheckItem copy(String str, int i, int i2, int i3) {
        return new SlidesCheckItem(str, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlidesCheckItem)) {
            return false;
        }
        SlidesCheckItem slidesCheckItem = (SlidesCheckItem) obj;
        return Intrinsics.areEqual(this.tosUri, slidesCheckItem.tosUri) && this.videoCheck == slidesCheckItem.videoCheck && this.imageCheck == slidesCheckItem.imageCheck && this.audioCheck == slidesCheckItem.audioCheck;
    }

    public int hashCode() {
        String str = this.tosUri;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.videoCheck) * 31) + this.imageCheck) * 31) + this.audioCheck;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlidesCheckItem(tosUri=");
        sb.append(this.tosUri);
        sb.append(", videoCheck=");
        sb.append(this.videoCheck);
        sb.append(", imageCheck=");
        sb.append(this.imageCheck);
        sb.append(", audioCheck=");
        sb.append(this.audioCheck);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAudioCheck() {
        return this.audioCheck;
    }

    public final int getImageCheck() {
        return this.imageCheck;
    }

    public final String getTosUri() {
        return this.tosUri;
    }

    public final int getVideoCheck() {
        return this.videoCheck;
    }

    public SlidesCheckItem(String str, int i, int i2, int i3) {
        this.tosUri = str;
        this.videoCheck = i;
        this.imageCheck = i2;
        this.audioCheck = i3;
    }
}
