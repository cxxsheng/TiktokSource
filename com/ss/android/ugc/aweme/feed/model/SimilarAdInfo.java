package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes36.dex */
public final class SimilarAdInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SimilarAdInfo> CREATOR = new C445510HSg(SimilarAdInfo.class);

    @SerializedName("async_similar_status")
    public SimilarAdStatus asyncSimilarStatus;

    @SerializedName("similar_ad_gap_type")
    public final SimilarAdGapType similarAdGapType;

    @SerializedName("async_similar_ads")
    public SimilarAdModel similarAdModel;

    @SerializedName("similar_loki_component")
    public List<String> similarLokiComponent;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.similarAdGapType, i);
        parcel.writeParcelable(this.similarAdModel, i);
        parcel.writeParcelable(this.asyncSimilarStatus, i);
        parcel.writeStringList(this.similarLokiComponent);
    }

    public final SimilarAdStatus getAsyncSimilarStatus() {
        return this.asyncSimilarStatus;
    }

    public final SimilarAdGapType getSimilarAdGapType() {
        return this.similarAdGapType;
    }

    public final SimilarAdModel getSimilarAdModel() {
        return this.similarAdModel;
    }

    public SimilarAdInfo() {
        this(SimilarAdGapType.GAP_0);
    }

    public final boolean isGap0() {
        if (this.similarAdGapType == SimilarAdGapType.GAP_0) {
            return true;
        }
        return false;
    }

    public final boolean isGap0NonFailed() {
        if (this.similarAdGapType == SimilarAdGapType.GAP_0 && this.asyncSimilarStatus != SimilarAdStatus.GAP_0_FAILED) {
            return true;
        }
        return false;
    }

    public final boolean isGapN() {
        if (this.similarAdGapType == SimilarAdGapType.GAP_N) {
            return true;
        }
        return false;
    }

    public final boolean isValidGapN() {
        if (this.similarAdGapType == SimilarAdGapType.GAP_N && this.similarAdModel != null) {
            return true;
        }
        return false;
    }

    public final List<String> getSimilarLokiComponent() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get Similar Loki Component: ");
        List<String> list = this.similarLokiComponent;
        Integer numValueOf = null;
        if (list != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("; size: ");
        List<String> list2 = this.similarLokiComponent;
        if (list2 != null) {
            numValueOf = Integer.valueOf(list2.size());
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        return this.similarLokiComponent;
    }

    public String toString() {
        Object materials;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(this.similarAdGapType);
        sb.append("; status: ");
        sb.append(this.asyncSimilarStatus);
        sb.append("; similarAdModel: ");
        SimilarAdModel similarAdModel = this.similarAdModel;
        if (similarAdModel == null || (materials = similarAdModel.getMaterials()) == null) {
            materials = "empty data";
        }
        sb.append(materials);
        return StringBuilderCache.release(sb);
    }

    public final void setAsyncSimilarStatus(SimilarAdStatus similarAdStatus) {
        this.asyncSimilarStatus = similarAdStatus;
    }

    public final void setSimilarAdModel(SimilarAdModel similarAdModel) {
        this.similarAdModel = similarAdModel;
    }

    public SimilarAdInfo(SimilarAdGapType similarAdGapType) {
        this.similarAdGapType = similarAdGapType;
        this.asyncSimilarStatus = SimilarAdStatus.NONE;
    }

    public SimilarAdInfo(Parcel parcel) {
        this(SimilarAdGapType.GAP_0);
        this.similarAdGapType = (SimilarAdGapType) parcel.readParcelable(SimilarAdGapType.class.getClassLoader());
        this.similarAdModel = (SimilarAdModel) parcel.readParcelable(SimilarAdModel.class.getClassLoader());
        this.asyncSimilarStatus = (SimilarAdStatus) parcel.readParcelable(SimilarAdStatus.class.getClassLoader());
        this.similarLokiComponent = parcel.createStringArrayList();
    }

    public final void setSimilarLokiComponent(List<String> list) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set Similar Loki Component: ");
        Integer numValueOf = null;
        if (list != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("; size: ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        this.similarLokiComponent = list;
    }
}
