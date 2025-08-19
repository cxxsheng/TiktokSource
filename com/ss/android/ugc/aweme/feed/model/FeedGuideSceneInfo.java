package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class FeedGuideSceneInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeedGuideSceneInfo> CREATOR = new C445510HSg(FeedGuideSceneInfo.class);

    @SerializedName("guide_data")
    public final String guideData;

    @SerializedName("guide_type")
    public final Integer guideType;

    public final FeedGuideSceneInfo copy(Integer num, String str) {
        return new FeedGuideSceneInfo(num, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedGuideSceneInfo)) {
            return false;
        }
        FeedGuideSceneInfo feedGuideSceneInfo = (FeedGuideSceneInfo) obj;
        return Intrinsics.areEqual(this.guideType, feedGuideSceneInfo.guideType) && Intrinsics.areEqual(this.guideData, feedGuideSceneInfo.guideData);
    }

    public int hashCode() {
        Integer num = this.guideType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.guideData;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedGuideSceneInfo(guideType=");
        sb.append(this.guideType);
        sb.append(", guideData=");
        sb.append(this.guideData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.guideType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.guideType.intValue());
        }
        parcel.writeString(this.guideData);
    }

    public final String getGuideData() {
        return this.guideData;
    }

    public final Integer getGuideType() {
        return this.guideType;
    }

    public FeedGuideSceneInfo() {
        this(0, null);
    }

    public FeedGuideSceneInfo(Parcel parcel) {
        this(0, null);
        if (parcel.readByte() == 0) {
            this.guideType = null;
        } else {
            this.guideType = Integer.valueOf(parcel.readInt());
        }
        this.guideData = parcel.readString();
    }

    public FeedGuideSceneInfo(Integer num, String str) {
        this.guideType = num;
        this.guideData = str;
    }
}
