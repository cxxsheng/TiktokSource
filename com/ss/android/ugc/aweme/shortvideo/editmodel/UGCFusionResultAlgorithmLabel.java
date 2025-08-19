package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionResultAlgorithmLabel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UGCFusionResultAlgorithmLabel implements Parcelable, Serializable {
    public static final Parcelable.Creator<UGCFusionResultAlgorithmLabel> CREATOR = new Parcelable.Creator<UGCFusionResultAlgorithmLabel>() { // from class: X.0Fmr
        @Override // android.os.Parcelable.Creator
        public final UGCFusionResultAlgorithmLabel[] newArray(int i) {
            return new UGCFusionResultAlgorithmLabel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UGCFusionResultAlgorithmLabel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UGCFusionResultAlgorithmLabel(parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList());
        }
    };

    @SerializedName("algorithm_label_level_2")
    public final List<String> labelLevel2;

    @SerializedName("algorithm_label_level_3")
    public final List<String> labelLevel3;

    @SerializedName("algorithm_label_level_4")
    public final List<String> labelLevel4;

    @SerializedName("algorithm_label_name_level_2")
    public final List<String> labelNameLevel2;

    @SerializedName("algorithm_label_name_level_3")
    public final List<String> labelNameLevel3;

    @SerializedName("algorithm_label_name_level_4")
    public final List<String> labelNameLevel4;

    public final UGCFusionResultAlgorithmLabel copy(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6) {
        return new UGCFusionResultAlgorithmLabel(list, list2, list3, list4, list5, list6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCFusionResultAlgorithmLabel)) {
            return false;
        }
        UGCFusionResultAlgorithmLabel uGCFusionResultAlgorithmLabel = (UGCFusionResultAlgorithmLabel) obj;
        return Intrinsics.areEqual(this.labelLevel2, uGCFusionResultAlgorithmLabel.labelLevel2) && Intrinsics.areEqual(this.labelLevel3, uGCFusionResultAlgorithmLabel.labelLevel3) && Intrinsics.areEqual(this.labelLevel4, uGCFusionResultAlgorithmLabel.labelLevel4) && Intrinsics.areEqual(this.labelNameLevel2, uGCFusionResultAlgorithmLabel.labelNameLevel2) && Intrinsics.areEqual(this.labelNameLevel3, uGCFusionResultAlgorithmLabel.labelNameLevel3) && Intrinsics.areEqual(this.labelNameLevel4, uGCFusionResultAlgorithmLabel.labelNameLevel4);
    }

    public int hashCode() {
        List<String> list = this.labelLevel2;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.labelLevel3;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.labelLevel4;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.labelNameLevel2;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.labelNameLevel3;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.labelNameLevel4;
        return iHashCode5 + (list6 != null ? list6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UGCFusionResultAlgorithmLabel(labelLevel2=");
        sb.append(this.labelLevel2);
        sb.append(", labelLevel3=");
        sb.append(this.labelLevel3);
        sb.append(", labelLevel4=");
        sb.append(this.labelLevel4);
        sb.append(", labelNameLevel2=");
        sb.append(this.labelNameLevel2);
        sb.append(", labelNameLevel3=");
        sb.append(this.labelNameLevel3);
        sb.append(", labelNameLevel4=");
        sb.append(this.labelNameLevel4);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.labelLevel2);
        dest.writeStringList(this.labelLevel3);
        dest.writeStringList(this.labelLevel4);
        dest.writeStringList(this.labelNameLevel2);
        dest.writeStringList(this.labelNameLevel3);
        dest.writeStringList(this.labelNameLevel4);
    }

    public final List<String> getLabelLevel2() {
        return this.labelLevel2;
    }

    public final List<String> getLabelLevel3() {
        return this.labelLevel3;
    }

    public final List<String> getLabelLevel4() {
        return this.labelLevel4;
    }

    public final List<String> getLabelNameLevel2() {
        return this.labelNameLevel2;
    }

    public final List<String> getLabelNameLevel3() {
        return this.labelNameLevel3;
    }

    public final List<String> getLabelNameLevel4() {
        return this.labelNameLevel4;
    }

    public UGCFusionResultAlgorithmLabel() {
        this(null, null, null, null, null, null);
    }

    public final Map<String, String> getAlgorithmLabelMobData() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("algorithm_label_level_2", LIZ(this.labelLevel2)), TuplesKt.to("algorithm_label_level_3", LIZ(this.labelLevel3)), TuplesKt.to("algorithm_label_level_4", LIZ(this.labelLevel4)), TuplesKt.to("algorithm_label_name_level_2", LIZ(this.labelNameLevel2)), TuplesKt.to("algorithm_label_name_level_3", LIZ(this.labelNameLevel3)), TuplesKt.to("algorithm_label_name_level_4", LIZ(this.labelNameLevel4)));
    }

    public static String LIZ(List list) {
        String strJoinToString$default;
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public UGCFusionResultAlgorithmLabel(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6) {
        this.labelLevel2 = list;
        this.labelLevel3 = list2;
        this.labelLevel4 = list3;
        this.labelNameLevel2 = list4;
        this.labelNameLevel3 = list5;
        this.labelNameLevel4 = list6;
    }
}
