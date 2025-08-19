package com.ss.android.ugc.aweme.aigc.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AIGCStickerResponse extends BaseResponse {

    @SerializedName("complete")
    public final Integer a;

    @SerializedName("video_id")
    public final String b;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Video c;

    @SerializedName("video_type")
    public final String d;

    @SerializedName("cover_tsp")
    public final Double e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIGCStickerResponse)) {
            return false;
        }
        AIGCStickerResponse aIGCStickerResponse = (AIGCStickerResponse) obj;
        return Intrinsics.areEqual(this.a, aIGCStickerResponse.a) && Intrinsics.areEqual(this.b, aIGCStickerResponse.b) && Intrinsics.areEqual(this.c, aIGCStickerResponse.c) && Intrinsics.areEqual(this.d, aIGCStickerResponse.d) && Intrinsics.areEqual((Object) this.e, (Object) aIGCStickerResponse.e);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Video video = this.c;
        int iHashCode3 = (iHashCode2 + (video == null ? 0 : video.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.e;
        return iHashCode4 + (d != null ? d.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCStickerResponse(status=");
        sb.append(this.a);
        sb.append(", videoId=");
        sb.append(this.b);
        sb.append(", video=");
        sb.append(this.c);
        sb.append(", videoType=");
        sb.append(this.d);
        sb.append(", coverTsp=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Video LJJLIIIJLJLI() {
        return this.c;
    }

    public final Integer getStatus() {
        return this.a;
    }

    public AIGCStickerResponse() {
        this(null, null, null, null, null);
    }

    public AIGCStickerResponse(Integer num, String str, Video video, String str2, Double d) {
        this.a = num;
        this.b = str;
        this.c = video;
        this.d = str2;
        this.e = d;
    }
}
