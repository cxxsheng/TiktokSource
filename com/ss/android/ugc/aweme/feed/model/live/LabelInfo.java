package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LabelInfo implements Serializable, Parcelable {
    public static final long DISPLAY_TYPE_UNKNOWN = 0;
    public static final long TYPE_UNKNOWN = 0;

    @SerializedName("display_type")
    public final long displayType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("label_type")
    public final long labelType;

    @SerializedName("splice_label")
    public final SpliceLabel spliceLabel;

    @SerializedName("whole_label")
    public final LiveImageModel wholeLabel;
    public static final Parcelable.Creator<LabelInfo> CREATOR = new C445510HSg(LabelInfo.class);
    public static final Companion Companion = new Companion();
    public static final long TYPE_ECOM = 9;
    public static final long TYPE_REDPACKAGE = 20;
    public static final long TYPE_AUDIOLIVE = 14;
    public static final long TYPE_AUDIOLINKMIC = 12;
    public static final long TYPE_PK = 13;
    public static final long TYPE_WATCHING = 33;
    public static final long TYPE_WATCHED = 34;
    public static final long TYPE_ECOM_RANK = 39;
    public static final long TYPE_SAMECITY = 36;
    public static final long TYPE_FRIEND = 21;
    public static final long TYPE_FOLLOWING = 22;
    public static final long TYPE_AREA_RANK = 24;
    public static final long TYPE_HOME_TOWN = 38;
    public static final long TYPE_FRIEND_LOOK = 41;
    public static final long TYPE_RECOMMEND_LIVE = 74;
    public static final long TYPE_PAID_LIVE_ASSIST = 46;
    public static final long DISPLAY_TYPE_SPLICE = 1;
    public static final long DISPLAY_TYPE_WHOLE = 2;
    public static final long TYPE_QC_RED_PACKET = 10004;

    public final LabelInfo copy(long j, long j2, SpliceLabel spliceLabel, LiveImageModel liveImageModel, String str) {
        return new LabelInfo(j, j2, spliceLabel, liveImageModel, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelInfo)) {
            return false;
        }
        LabelInfo labelInfo = (LabelInfo) obj;
        return this.labelType == labelInfo.labelType && this.displayType == labelInfo.displayType && Intrinsics.areEqual(this.spliceLabel, labelInfo.spliceLabel) && Intrinsics.areEqual(this.wholeLabel, labelInfo.wholeLabel) && Intrinsics.areEqual(this.extra, labelInfo.extra);
    }

    public int hashCode() {
        long j = this.labelType;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.displayType;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        SpliceLabel spliceLabel = this.spliceLabel;
        int iHashCode = (i2 + (spliceLabel == null ? 0 : spliceLabel.hashCode())) * 31;
        LiveImageModel liveImageModel = this.wholeLabel;
        int iHashCode2 = (iHashCode + (liveImageModel == null ? 0 : liveImageModel.hashCode())) * 31;
        String str = this.extra;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelInfo(labelType=");
        sb.append(this.labelType);
        sb.append(", displayType=");
        sb.append(this.displayType);
        sb.append(", spliceLabel=");
        sb.append(this.spliceLabel);
        sb.append(", wholeLabel=");
        sb.append(this.wholeLabel);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.labelType);
        parcel.writeLong(this.displayType);
        parcel.writeParcelable(this.spliceLabel, i);
        parcel.writeParcelable(this.wholeLabel, i);
        parcel.writeString(this.extra);
    }

    public static final class Companion {
        public static long LIZ() {
            return LabelInfo.TYPE_HOME_TOWN;
        }

        public static long LIZIZ() {
            return LabelInfo.TYPE_SAMECITY;
        }

        public static long LIZJ() {
            return LabelInfo.TYPE_WATCHED;
        }

        public static long LIZLLL() {
            return LabelInfo.TYPE_WATCHING;
        }
    }

    public final long getDisplayType() {
        return this.displayType;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final long getLabelType() {
        return this.labelType;
    }

    public final SpliceLabel getSpliceLabel() {
        return this.spliceLabel;
    }

    public final LiveImageModel getWholeLabel() {
        return this.wholeLabel;
    }

    public LabelInfo() {
        this(TYPE_UNKNOWN, DISPLAY_TYPE_UNKNOWN, null, null, null);
    }

    public LabelInfo(Parcel parcel) {
        this(TYPE_UNKNOWN, DISPLAY_TYPE_UNKNOWN, null, null, null);
        this.labelType = parcel.readLong();
        this.displayType = parcel.readLong();
        this.spliceLabel = (SpliceLabel) parcel.readParcelable(SpliceLabel.class.getClassLoader());
        this.wholeLabel = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.extra = parcel.readString();
    }

    public LabelInfo(long j, long j2, SpliceLabel spliceLabel, LiveImageModel liveImageModel, String str) {
        this.labelType = j;
        this.displayType = j2;
        this.spliceLabel = spliceLabel;
        this.wholeLabel = liveImageModel;
        this.extra = str;
    }
}
