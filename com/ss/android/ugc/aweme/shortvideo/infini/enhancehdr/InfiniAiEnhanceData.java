package com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.aweme.shortvideo.infini.aicommon.AIImageRecoveryData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.AiEnhanceEffectInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.enhancehdr.InfiniAiEnhanceData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniAiEnhanceData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniAiEnhanceData> CREATOR = new Parcelable.Creator<InfiniAiEnhanceData>() { // from class: X.0TlM
        @Override // android.os.Parcelable.Creator
        public final InfiniAiEnhanceData[] newArray(int i) {
            return new InfiniAiEnhanceData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniAiEnhanceData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            float f = parcel.readFloat();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModelCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(AiEnhanceEffectInfo.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                aigcEnhanceAlgorithmModelCreateFromParcel = AigcEnhanceAlgorithmModel.CREATOR.createFromParcel(parcel);
            }
            return new InfiniAiEnhanceData(i, f, string, string2, string3, arrayList, aigcEnhanceAlgorithmModelCreateFromParcel, (AIImageRecoveryData) parcel.readSerializable());
        }
    };

    @CCG(draftName = "aip_file_path", owner = "niudongkai")
    public String aipFilePath;

    @CCG(draftName = "effects", owner = "niudongkai")
    public List<AiEnhanceEffectInfo> effects;

    @CCG(draftName = "enhance_compile_file_path", owner = "niudongkai")
    public String enhanceCompileFilePath;

    @CCG(draftName = "enhance_origin_file_path", owner = "niudongkai")
    public String enhanceOriginFilePath;

    @CCG(draftName = "feature_data", owner = "niudongkai")
    public AigcEnhanceAlgorithmModel featureData;

    @CCG(draftName = "enhance_intensity", owner = "niudongkai")
    public float intensity;

    @CCG(draftName = "recovery_data", owner = "xiongcen")
    public AIImageRecoveryData recoveryData;

    @CCG(draftName = "enable_ai_enhance", owner = "niudongkai")
    public int status;

    public final InfiniAiEnhanceData copy(int i, float f, String str, String str2, String str3, List<AiEnhanceEffectInfo> list, AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModel, AIImageRecoveryData aIImageRecoveryData) {
        return new InfiniAiEnhanceData(i, f, str, str2, str3, list, aigcEnhanceAlgorithmModel, aIImageRecoveryData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniAiEnhanceData)) {
            return false;
        }
        InfiniAiEnhanceData infiniAiEnhanceData = (InfiniAiEnhanceData) obj;
        return this.status == infiniAiEnhanceData.status && Float.compare(this.intensity, infiniAiEnhanceData.intensity) == 0 && Intrinsics.areEqual(this.enhanceOriginFilePath, infiniAiEnhanceData.enhanceOriginFilePath) && Intrinsics.areEqual(this.aipFilePath, infiniAiEnhanceData.aipFilePath) && Intrinsics.areEqual(this.enhanceCompileFilePath, infiniAiEnhanceData.enhanceCompileFilePath) && Intrinsics.areEqual(this.effects, infiniAiEnhanceData.effects) && Intrinsics.areEqual(this.featureData, infiniAiEnhanceData.featureData) && Intrinsics.areEqual(this.recoveryData, infiniAiEnhanceData.recoveryData);
    }

    public int hashCode() {
        int iFloatToIntBits = ((this.status * 31) + Float.floatToIntBits(this.intensity)) * 31;
        String str = this.enhanceOriginFilePath;
        int iHashCode = (iFloatToIntBits + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.aipFilePath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.enhanceCompileFilePath;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<AiEnhanceEffectInfo> list = this.effects;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModel = this.featureData;
        int iHashCode5 = (iHashCode4 + (aigcEnhanceAlgorithmModel == null ? 0 : aigcEnhanceAlgorithmModel.hashCode())) * 31;
        AIImageRecoveryData aIImageRecoveryData = this.recoveryData;
        return iHashCode5 + (aIImageRecoveryData != null ? aIImageRecoveryData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAiEnhanceData(status=");
        sb.append(this.status);
        sb.append(", intensity=");
        sb.append(this.intensity);
        sb.append(", enhanceOriginFilePath=");
        sb.append(this.enhanceOriginFilePath);
        sb.append(", aipFilePath=");
        sb.append(this.aipFilePath);
        sb.append(", enhanceCompileFilePath=");
        sb.append(this.enhanceCompileFilePath);
        sb.append(", effects=");
        sb.append(this.effects);
        sb.append(", featureData=");
        sb.append(this.featureData);
        sb.append(", recoveryData=");
        sb.append(this.recoveryData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.status);
        dest.writeFloat(this.intensity);
        dest.writeString(this.enhanceOriginFilePath);
        dest.writeString(this.aipFilePath);
        dest.writeString(this.enhanceCompileFilePath);
        List<AiEnhanceEffectInfo> list = this.effects;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AiEnhanceEffectInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModel = this.featureData;
        if (aigcEnhanceAlgorithmModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcEnhanceAlgorithmModel.writeToParcel(dest, i);
        }
        dest.writeSerializable(this.recoveryData);
    }

    public final String getAipFilePath() {
        return this.aipFilePath;
    }

    public final List<AiEnhanceEffectInfo> getEffects() {
        return this.effects;
    }

    public final String getEnhanceCompileFilePath() {
        return this.enhanceCompileFilePath;
    }

    public final String getEnhanceOriginFilePath() {
        return this.enhanceOriginFilePath;
    }

    public final AigcEnhanceAlgorithmModel getFeatureData() {
        return this.featureData;
    }

    public final float getIntensity() {
        return this.intensity;
    }

    public final AIImageRecoveryData getRecoveryData() {
        return this.recoveryData;
    }

    public final int getStatus() {
        return this.status;
    }

    public InfiniAiEnhanceData() {
        this(1, -1.0f, null, null, null, null, null, null);
    }

    public final boolean hasUsed() {
        if (this.intensity >= 0.0f) {
            return true;
        }
        return false;
    }

    public final boolean isEnabled() {
        if (this.status == 2) {
            return true;
        }
        return false;
    }

    public final void setAipFilePath(String str) {
        this.aipFilePath = str;
    }

    public final void setEffects(List<AiEnhanceEffectInfo> list) {
        this.effects = list;
    }

    public final void setEnhanceCompileFilePath(String str) {
        this.enhanceCompileFilePath = str;
    }

    public final void setEnhanceOriginFilePath(String str) {
        this.enhanceOriginFilePath = str;
    }

    public final void setFeatureData(AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModel) {
        this.featureData = aigcEnhanceAlgorithmModel;
    }

    public final void setIntensity(float f) {
        this.intensity = f;
    }

    public final void setRecoveryData(AIImageRecoveryData aIImageRecoveryData) {
        this.recoveryData = aIImageRecoveryData;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public InfiniAiEnhanceData(int i, float f, String str, String str2, String str3, List<AiEnhanceEffectInfo> list, AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModel, AIImageRecoveryData aIImageRecoveryData) {
        this.status = i;
        this.intensity = f;
        this.enhanceOriginFilePath = str;
        this.aipFilePath = str2;
        this.enhanceCompileFilePath = str3;
        this.effects = list;
        this.featureData = aigcEnhanceAlgorithmModel;
        this.recoveryData = aIImageRecoveryData;
    }
}
