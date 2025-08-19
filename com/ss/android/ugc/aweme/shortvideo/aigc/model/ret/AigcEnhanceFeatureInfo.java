package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceFeatureInfo;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceFeatureTags;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AigcEnhanceFeatureInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcEnhanceFeatureInfo> CREATOR = new Parcelable.Creator<AigcEnhanceFeatureInfo>() { // from class: X.0Tz3
        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceFeatureInfo[] newArray(int i) {
            return new AigcEnhanceFeatureInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceFeatureInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AigcEnhanceFeatureInfo(AigcEnhanceFeatureTags.CREATOR.createFromParcel(parcel), parcel.readFloat(), parcel.readFloat(), parcel.readString());
        }
    };

    @SerializedName("enhance_after_effect")
    @CCG(draftName = "enhance_after_effect", owner = "niudongkai")
    public final float afterEffectScore;

    @SerializedName("enhance_c300_ext")
    @CCG(draftName = "enhance_c300_ext", owner = "niudongkai")
    public final AigcEnhanceFeatureTags c300Ext;

    @SerializedName("enhance_resolution")
    @CCG(draftName = "enhance_resolution", owner = "niudongkai")
    public final String resolution;

    @SerializedName("enhance_vida_score")
    @CCG(draftName = "enhance_vida_score", owner = "niudongkai")
    public final float vidaScore;

    private Object[] getObjects() {
        return new Object[]{this.c300Ext, Float.valueOf(this.vidaScore), Float.valueOf(this.afterEffectScore), this.resolution};
    }

    public final AigcEnhanceFeatureInfo copy(AigcEnhanceFeatureTags c300Ext, float f, float f2, String resolution) {
        Intrinsics.checkNotNullParameter(c300Ext, "c300Ext");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        return new AigcEnhanceFeatureInfo(c300Ext, f, f2, resolution);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AigcEnhanceFeatureInfo) {
            return CheckNpe.checkEqual(((AigcEnhanceFeatureInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AigcEnhanceFeatureInfo:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.c300Ext.writeToParcel(dest, i);
        dest.writeFloat(this.vidaScore);
        dest.writeFloat(this.afterEffectScore);
        dest.writeString(this.resolution);
    }

    public final float getAfterEffectScore() {
        return this.afterEffectScore;
    }

    public final AigcEnhanceFeatureTags getC300Ext() {
        return this.c300Ext;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final float getVidaScore() {
        return this.vidaScore;
    }

    public AigcEnhanceFeatureInfo() {
        this(new AigcEnhanceFeatureTags(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), -1.0f, -1.0f, "-1*-1");
    }

    public AigcEnhanceFeatureInfo(AigcEnhanceFeatureTags c300Ext, float f, float f2, String resolution) {
        Intrinsics.checkNotNullParameter(c300Ext, "c300Ext");
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.c300Ext = c300Ext;
        this.vidaScore = f;
        this.afterEffectScore = f2;
        this.resolution = resolution;
    }
}
