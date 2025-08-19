package com.ss.android.ugc.aweme.music.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class DemonstrationContent implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("height")
    public int height;

    @SerializedName("width")
    public int width;

    @SerializedName("cover_url")
    public String coverUrl = "";

    @SerializedName("video_url")
    public String videoUrl = "";

    @JvmStatic
    public static final DemonstrationContent buildDemonstrationContent(Aweme aweme) {
        Companion.getClass();
        return Companion.LIZ(aweme);
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final int getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DemonstrationContent(coverUrl='");
        sb.append(this.coverUrl);
        sb.append("', videoUrl='");
        sb.append(this.videoUrl);
        sb.append("', width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setCoverUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.coverUrl = str;
    }

    public final void setVideoUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.videoUrl = str;
    }

    public static final class Companion {
        /* JADX WARN: Removed duplicated region for block: B:63:0x00d9 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x00e2  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x00f8  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static com.ss.android.ugc.aweme.music.model.DemonstrationContent LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
            /*
                Method dump skipped, instructions count: 299
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.model.DemonstrationContent.Companion.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.aweme.music.model.DemonstrationContent");
        }
    }
}
