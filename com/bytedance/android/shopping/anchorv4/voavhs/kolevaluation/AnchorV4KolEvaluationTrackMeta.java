package com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4KolEvaluationTrackMeta implements Serializable {

    @SerializedName("content_source")
    public final String contentSource;

    @SerializedName("kol_video_cnt")
    public final int kolAllVideoCnt;

    public final AnchorV4KolEvaluationTrackMeta copy(int i, String str) {
        return new AnchorV4KolEvaluationTrackMeta(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4KolEvaluationTrackMeta)) {
            return false;
        }
        AnchorV4KolEvaluationTrackMeta anchorV4KolEvaluationTrackMeta = (AnchorV4KolEvaluationTrackMeta) obj;
        return this.kolAllVideoCnt == anchorV4KolEvaluationTrackMeta.kolAllVideoCnt && Intrinsics.areEqual(this.contentSource, anchorV4KolEvaluationTrackMeta.contentSource);
    }

    public int hashCode() {
        int i = this.kolAllVideoCnt * 31;
        String str = this.contentSource;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4KolEvaluationTrackMeta(kolAllVideoCnt=");
        sb.append(this.kolAllVideoCnt);
        sb.append(", contentSource=");
        sb.append(this.contentSource);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContentSource() {
        return this.contentSource;
    }

    public final int getKolAllVideoCnt() {
        return this.kolAllVideoCnt;
    }

    public AnchorV4KolEvaluationTrackMeta() {
        this(0, null);
    }

    public AnchorV4KolEvaluationTrackMeta(int i, String str) {
        this.kolAllVideoCnt = i;
        this.contentSource = str;
    }
}
