package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeedPauseFeedInfo {
    public static final /* synthetic */ int LJIIIIZZ = 0;

    @SerializedName("gid")
    public final String LIZ;

    @SerializedName("media_type")
    public final String LIZIZ;

    @SerializedName("video_timestamp")
    public final Integer LIZJ;

    @SerializedName("video_cover")
    public final UrlModel LIZLLL;

    @SerializedName("image_url")
    public final UrlModel LJ;

    @SerializedName("pause_index")
    public final Integer LJFF;
    public transient byte[] LJI;
    public final Lazy LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedPauseFeedInfo)) {
            return false;
        }
        FeedPauseFeedInfo feedPauseFeedInfo = (FeedPauseFeedInfo) obj;
        return Intrinsics.areEqual(this.LIZ, feedPauseFeedInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, feedPauseFeedInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, feedPauseFeedInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, feedPauseFeedInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, feedPauseFeedInfo.LJ) && Intrinsics.areEqual(this.LJFF, feedPauseFeedInfo.LJFF) && Intrinsics.areEqual(this.LJI, feedPauseFeedInfo.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        byte[] bArr = this.LJI;
        return iHashCode6 + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPauseFeedInfo(gid=");
        sb.append(this.LIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZIZ);
        sb.append(", videoTimestamp=");
        sb.append(this.LIZJ);
        sb.append(", videoCoverInfo=");
        sb.append(this.LIZLLL);
        sb.append(", imageUrl=");
        sb.append(this.LJ);
        sb.append(", pauseIndex=");
        sb.append(this.LJFF);
        sb.append(", bitmapByteArray=");
        sb.append(Arrays.toString(this.LJI));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final UrlModel LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final UrlModel LJ() {
        return this.LIZLLL;
    }

    public final Integer LJFF() {
        return this.LIZJ;
    }

    public FeedPauseFeedInfo() {
        this(null, null, null, null, null, null, null);
    }

    public FeedPauseFeedInfo(String str, String str2, Integer num, UrlModel urlModel, UrlModel urlModel2, Integer num2, byte[] bArr) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = urlModel;
        this.LJ = urlModel2;
        this.LJFF = num2;
        this.LJI = bArr;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 599));
    }
}
