package com.ss.android.ugc.aweme.frame_extract.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MediaExtractResult {
    public final ArrayList<String> extractImages;
    public final ArrayList<MediaInfo> medias;
    public String resultFrom;
    public final String zipUri;

    public final MediaExtractResult copy(ArrayList<MediaInfo> medias, ArrayList<String> extractImages, String str) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        Intrinsics.checkNotNullParameter(extractImages, "extractImages");
        return new MediaExtractResult(medias, extractImages, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaExtractResult)) {
            return false;
        }
        MediaExtractResult mediaExtractResult = (MediaExtractResult) obj;
        return Intrinsics.areEqual(this.medias, mediaExtractResult.medias) && Intrinsics.areEqual(this.extractImages, mediaExtractResult.extractImages) && Intrinsics.areEqual(this.zipUri, mediaExtractResult.zipUri);
    }

    public int hashCode() {
        int iHashCode = ((this.medias.hashCode() * 31) + this.extractImages.hashCode()) * 31;
        String str = this.zipUri;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaExtractResult(medias=");
        sb.append(this.medias);
        sb.append(", extractImages=");
        sb.append(this.extractImages);
        sb.append(", zipUri=");
        sb.append(this.zipUri);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> getExtractImages() {
        return this.extractImages;
    }

    public final ArrayList<MediaInfo> getMedias() {
        return this.medias;
    }

    public final String getResultFrom() {
        return this.resultFrom;
    }

    public final String getZipUri() {
        return this.zipUri;
    }

    public MediaExtractResult() {
        this(new ArrayList(), new ArrayList(), null);
    }

    public final void setResultFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resultFrom = str;
    }

    public MediaExtractResult(ArrayList<MediaInfo> medias, ArrayList<String> extractImages, String str) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        Intrinsics.checkNotNullParameter(extractImages, "extractImages");
        this.medias = medias;
        this.extractImages = extractImages;
        this.zipUri = str;
        this.resultFrom = "";
    }
}
