package com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.AiEnhanceEffectInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AiEnhanceEffectInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiEnhanceEffectInfo> CREATOR = new Parcelable.Creator<AiEnhanceEffectInfo>() { // from class: X.0TWL
        @Override // android.os.Parcelable.Creator
        public final AiEnhanceEffectInfo[] newArray(int i) {
            return new AiEnhanceEffectInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiEnhanceEffectInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AiEnhanceEffectInfo(parcel.readString(), parcel.readString());
        }
    };

    @CCG(draftName = "enhance_effect_id", owner = "niudongkai")
    public String effectId;

    @CCG(draftName = "enhance_effect_path", owner = "niudongkai")
    public String effectPath;

    public final Object[] LIZ() {
        return new Object[]{this.effectId, this.effectPath};
    }

    public final AiEnhanceEffectInfo copy(String effectId, String effectPath) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectPath, "effectPath");
        return new AiEnhanceEffectInfo(effectId, effectPath);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AiEnhanceEffectInfo) {
            return CheckNpe.checkEqual(((AiEnhanceEffectInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AiEnhanceEffectInfo:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.effectId);
        dest.writeString(this.effectPath);
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectPath() {
        return this.effectPath;
    }

    public final void setEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectId = str;
    }

    public final void setEffectPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectPath = str;
    }

    public AiEnhanceEffectInfo(String effectId, String effectPath) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(effectPath, "effectPath");
        this.effectId = effectId;
        this.effectPath = effectPath;
    }
}
