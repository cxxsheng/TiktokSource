package com.ss.android.ugc.aweme.shortvideo.edit.model;

import X.C2268221DjV;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class LowQualityModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<LowQualityModel> CREATOR = new Parcelable.Creator<LowQualityModel>() { // from class: X.0RWp
        @Override // android.os.Parcelable.Creator
        public final LowQualityModel[] newArray(int i) {
            return new LowQualityModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LowQualityModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LowQualityModel(parcel.readInt(), parcel.readFloat(), parcel.readFloat());
        }
    };
    public final float faceMaxScore;
    public final float qualityAvgScore;
    public final int types;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.types), Float.valueOf(this.faceMaxScore), Float.valueOf(this.qualityAvgScore)};
    }

    public final LowQualityModel copy(int i, float f, float f2) {
        return new LowQualityModel(i, f, f2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LowQualityModel) {
            return CheckNpe.checkEqual(((LowQualityModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LowQualityModel:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.types);
        dest.writeFloat(this.faceMaxScore);
        dest.writeFloat(this.qualityAvgScore);
    }

    public final float getFaceMaxScore() {
        return this.faceMaxScore;
    }

    public final float getQualityAvgScore() {
        return this.qualityAvgScore;
    }

    public final int getTypes() {
        return this.types;
    }

    public final String toReportJson() throws JSONException {
        String strLJIJ = C2268221DjV.LIZ().LJLIIIL().LJIJ(this.types);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type_list", strLJIJ);
        jSONObject.put("quality_score", Float.valueOf(this.qualityAvgScore));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void writeToBuilder(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        eventMapBuilder.appendParam("low_quality_type_list", C2268221DjV.LIZ().LJLIIIL().LJIJ(this.types));
        eventMapBuilder.appendParam("quality_score", Float.valueOf(this.qualityAvgScore));
    }

    public LowQualityModel(int i, float f, float f2) {
        this.types = i;
        this.faceMaxScore = f;
        this.qualityAvgScore = f2;
    }
}
