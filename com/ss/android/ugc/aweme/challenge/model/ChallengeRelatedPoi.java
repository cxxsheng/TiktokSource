package com.ss.android.ugc.aweme.challenge.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ChallengeRelatedPoi {

    @SerializedName("head_image")
    public final UrlModel headImg;

    @SerializedName("mentioned_num")
    public final long mentionedNum;

    @SerializedName("poi_info")
    public PoiStruct poiInfo;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChallengeRelatedPoi)) {
            return false;
        }
        ChallengeRelatedPoi challengeRelatedPoi = (ChallengeRelatedPoi) obj;
        return Intrinsics.areEqual(this.poiInfo, challengeRelatedPoi.poiInfo) && Intrinsics.areEqual(this.headImg, challengeRelatedPoi.headImg) && this.mentionedNum == challengeRelatedPoi.mentionedNum;
    }

    public final int hashCode() {
        PoiStruct poiStruct = this.poiInfo;
        int iHashCode = (poiStruct == null ? 0 : poiStruct.hashCode()) * 31;
        UrlModel urlModel = this.headImg;
        int iHashCode2 = (iHashCode + (urlModel != null ? urlModel.hashCode() : 0)) * 31;
        long j = this.mentionedNum;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChallengeRelatedPoi(poiInfo=");
        sb.append(this.poiInfo);
        sb.append(", headImg=");
        sb.append(this.headImg);
        sb.append(", mentionedNum=");
        sb.append(this.mentionedNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel LIZ() {
        return this.headImg;
    }

    public final long LIZIZ() {
        return this.mentionedNum;
    }

    public final PoiStruct LIZJ() {
        return this.poiInfo;
    }

    public ChallengeRelatedPoi() {
        this(null, null, 0L);
    }

    public ChallengeRelatedPoi(PoiStruct poiStruct, UrlModel urlModel, long j) {
        this.poiInfo = poiStruct;
        this.headImg = urlModel;
        this.mentionedNum = j;
    }
}
