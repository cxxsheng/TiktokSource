package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AfrData {

    @SerializedName("algorithm")
    public final String algorithm;

    @SerializedName("mask_area")
    public final int maskArea;

    @SerializedName("mask_ratio")
    public final int maskRatio;

    @SerializedName("pic")
    public final String pic;

    @SerializedName("pic_conf")
    public final String picConf;

    @SerializedName("pic_url")
    public final PicUrl picUrl;

    @SerializedName("pics")
    public final Object pics;

    private Object[] getObjects() {
        return new Object[]{this.algorithm, Integer.valueOf(this.maskArea), Integer.valueOf(this.maskRatio), this.pic, this.picConf, this.picUrl, this.pics};
    }

    public final AfrData copy(String algorithm, int i, int i2, String pic, String picConf, PicUrl picUrl, Object pics) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(pic, "pic");
        Intrinsics.checkNotNullParameter(picConf, "picConf");
        Intrinsics.checkNotNullParameter(picUrl, "picUrl");
        Intrinsics.checkNotNullParameter(pics, "pics");
        return new AfrData(algorithm, i, i2, pic, picConf, picUrl, pics);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AfrData) {
            return CheckNpe.checkEqual(((AfrData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AfrData:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAlgorithm() {
        return this.algorithm;
    }

    public final int getMaskArea() {
        return this.maskArea;
    }

    public final int getMaskRatio() {
        return this.maskRatio;
    }

    public final String getPic() {
        return this.pic;
    }

    public final String getPicConf() {
        return this.picConf;
    }

    public final PicUrl getPicUrl() {
        return this.picUrl;
    }

    public final Object getPics() {
        return this.pics;
    }

    public AfrData(String algorithm, int i, int i2, String pic, String picConf, PicUrl picUrl, Object pics) {
        Intrinsics.checkNotNullParameter(algorithm, "algorithm");
        Intrinsics.checkNotNullParameter(pic, "pic");
        Intrinsics.checkNotNullParameter(picConf, "picConf");
        Intrinsics.checkNotNullParameter(picUrl, "picUrl");
        Intrinsics.checkNotNullParameter(pics, "pics");
        this.algorithm = algorithm;
        this.maskArea = i;
        this.maskRatio = i2;
        this.pic = pic;
        this.picConf = picConf;
        this.picUrl = picUrl;
        this.pics = pics;
    }
}
