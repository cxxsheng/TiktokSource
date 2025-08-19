package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceFeatureTags;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AigcEnhanceFeatureTags implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcEnhanceFeatureTags> CREATOR = new Parcelable.Creator<AigcEnhanceFeatureTags>() { // from class: X.0Ty0
        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceFeatureTags[] newArray(int i) {
            return new AigcEnhanceFeatureTags[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceFeatureTags createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcEnhanceFeatureTags(parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createStringArrayList());
        }
    };

    @SerializedName("displayTag")
    @CCG(draftName = "enhance_feature_display_tags", owner = "niudongkai")
    public final List<String> displayTags;

    @SerializedName("mainTag")
    @CCG(draftName = "enhance_feature_main_tags", owner = "niudongkai")
    public final List<String> mainTags;

    @SerializedName("subTag")
    @CCG(draftName = "enhance_feature_sub_tags", owner = "niudongkai")
    public final List<String> subTags;

    private Object[] getObjects() {
        return new Object[]{this.mainTags, this.subTags, this.displayTags};
    }

    public final AigcEnhanceFeatureTags copy(List<String> mainTags, List<String> subTags, List<String> displayTags) {
        Intrinsics.checkNotNullParameter(mainTags, "mainTags");
        Intrinsics.checkNotNullParameter(subTags, "subTags");
        Intrinsics.checkNotNullParameter(displayTags, "displayTags");
        return new AigcEnhanceFeatureTags(mainTags, subTags, displayTags);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AigcEnhanceFeatureTags) {
            return CheckNpe.checkEqual(((AigcEnhanceFeatureTags) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AigcEnhanceFeatureTags:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeStringList(this.mainTags);
        dest.writeStringList(this.subTags);
        dest.writeStringList(this.displayTags);
    }

    public final List<String> getDisplayTags() {
        return this.displayTags;
    }

    public final List<String> getMainTags() {
        return this.mainTags;
    }

    public final List<String> getSubTags() {
        return this.subTags;
    }

    public AigcEnhanceFeatureTags() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public AigcEnhanceFeatureTags(List<String> mainTags, List<String> subTags, List<String> displayTags) {
        Intrinsics.checkNotNullParameter(mainTags, "mainTags");
        Intrinsics.checkNotNullParameter(subTags, "subTags");
        Intrinsics.checkNotNullParameter(displayTags, "displayTags");
        this.mainTags = mainTags;
        this.subTags = subTags;
        this.displayTags = displayTags;
    }
}
