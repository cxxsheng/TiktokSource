package com.bytedance.android.shopping.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.model.VisualSearchLogData;
import com.bytedance.android.shopping.model.VisualSearchParam;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class VisualSearchParam implements Parcelable {
    public static final Parcelable.Creator<VisualSearchParam> CREATOR = new Parcelable.Creator<VisualSearchParam>() { // from class: X.1Dll
        @Override // android.os.Parcelable.Creator
        public final VisualSearchParam[] newArray(int i) {
            return new VisualSearchParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VisualSearchParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VisualSearchParam(parcel.readString(), parcel.readInt(), (ECUrlModel) parcel.readParcelable(VisualSearchParam.class.getClassLoader()), VisualSearchLogData.CREATOR.createFromParcel(parcel), parcel.readLong());
        }
    };
    public final long clickTimestamp;
    public final ECUrlModel imageUrl;
    public final String itemId;
    public final VisualSearchLogData logData;
    public final int searchType;

    public final VisualSearchParam copy(String itemId, int i, ECUrlModel eCUrlModel, VisualSearchLogData logData, long j) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(logData, "logData");
        return new VisualSearchParam(itemId, i, eCUrlModel, logData, j);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisualSearchParam)) {
            return false;
        }
        VisualSearchParam visualSearchParam = (VisualSearchParam) obj;
        return Intrinsics.areEqual(this.itemId, visualSearchParam.itemId) && this.searchType == visualSearchParam.searchType && Intrinsics.areEqual(this.imageUrl, visualSearchParam.imageUrl) && Intrinsics.areEqual(this.logData, visualSearchParam.logData) && this.clickTimestamp == visualSearchParam.clickTimestamp;
    }

    public int hashCode() {
        int iHashCode = ((this.itemId.hashCode() * 31) + this.searchType) * 31;
        ECUrlModel eCUrlModel = this.imageUrl;
        int iHashCode2 = (((iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31) + this.logData.hashCode()) * 31;
        long j = this.clickTimestamp;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchParam(itemId=");
        sb.append(this.itemId);
        sb.append(", searchType=");
        sb.append(this.searchType);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(", logData=");
        sb.append(this.logData);
        sb.append(", clickTimestamp=");
        sb.append(this.clickTimestamp);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.itemId);
        dest.writeInt(this.searchType);
        dest.writeParcelable(this.imageUrl, i);
        this.logData.writeToParcel(dest, i);
        dest.writeLong(this.clickTimestamp);
    }

    public final long getClickTimestamp() {
        return this.clickTimestamp;
    }

    public final ECUrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final VisualSearchLogData getLogData() {
        return this.logData;
    }

    public final int getSearchType() {
        return this.searchType;
    }

    public VisualSearchParam(String itemId, int i, ECUrlModel eCUrlModel, VisualSearchLogData logData, long j) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(logData, "logData");
        this.itemId = itemId;
        this.searchType = i;
        this.imageUrl = eCUrlModel;
        this.logData = logData;
        this.clickTimestamp = j;
    }
}
