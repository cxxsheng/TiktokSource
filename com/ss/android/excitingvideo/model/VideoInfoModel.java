package com.ss.android.excitingvideo.model;

import com.bytedance.android.ad.sdk.utils.JsonToStringAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VideoInfoModel {
    public static final Companion Companion = new Companion();

    @SerializedName(alternate = {"id"}, value = "video_id")
    public final String LIZ;

    @SerializedName("video_model")
    public final String LIZIZ;

    @SerializedName("type")
    public final String LIZJ;

    @SerializedName("duration")
    public final int LIZLLL;

    @SerializedName("width")
    public final int LJ;

    @SerializedName("height")
    public final int LJFF;

    @SerializedName("cover")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String LJI;

    @SerializedName("auto_play")
    public boolean LJII;
    public final Lazy LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoInfoModel)) {
            return false;
        }
        VideoInfoModel videoInfoModel = (VideoInfoModel) obj;
        return Intrinsics.areEqual(this.LIZ, videoInfoModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, videoInfoModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, videoInfoModel.LIZJ) && this.LIZLLL == videoInfoModel.LIZLLL && this.LJ == videoInfoModel.LJ && this.LJFF == videoInfoModel.LJFF && Intrinsics.areEqual(this.LJI, videoInfoModel.LJI) && this.LJII == videoInfoModel.LJII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str4 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        boolean z = this.LJII;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode4 + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfoModel(videoId=");
        sb.append(this.LIZ);
        sb.append(", videoModel=");
        sb.append(this.LIZIZ);
        sb.append(", videoType=");
        sb.append(this.LIZJ);
        sb.append(", duration=");
        sb.append(this.LIZLLL);
        sb.append(", width=");
        sb.append(this.LJ);
        sb.append(", height=");
        sb.append(this.LJFF);
        sb.append(", cover=");
        sb.append(this.LJI);
        sb.append(", autoPlay=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public VideoInfoModel() {
        this(null, null, null, 0, 0, 0, null, true);
    }

    public final String getCoverUrl() {
        return (String) this.LJIIIIZZ.getValue();
    }

    public static final class Companion {
        public final VideoInfoModel fromJson(String str) {
            return (VideoInfoModel) GsonUtilKt.LIZ(GsonUtil.INSTANCE.getGson(), str, VideoInfoModel.class);
        }
    }

    public VideoInfoModel(String str, String str2, String str3, int i, int i2, int i3, String str4, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = str4;
        this.LJII = z;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 64));
    }
}
