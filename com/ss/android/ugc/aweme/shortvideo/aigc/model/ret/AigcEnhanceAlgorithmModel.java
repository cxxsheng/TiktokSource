package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAipModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceFeatureInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AigcEnhanceAlgorithmModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcEnhanceAlgorithmModel> CREATOR = new Parcelable.Creator<AigcEnhanceAlgorithmModel>() { // from class: X.0Tz2
        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceAlgorithmModel[] newArray(int i) {
            return new AigcEnhanceAlgorithmModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcEnhanceAlgorithmModel createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new AigcEnhanceAlgorithmModel(z, AigcEnhanceFeatureInfo.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.createStringArrayList(), AigcEnhanceAipModel.CREATOR.createFromParcel(parcel));
        }
    };

    @SerializedName("aip")
    @CCG(draftName = "enhance_feature_aip_model", owner = "niudongkai")
    public final AigcEnhanceAipModel aipModel;

    @SerializedName("resourceIds")
    @CCG(draftName = "enhance_feature_effect_ids", owner = "niudongkai")
    public final List<String> effectIds;

    @SerializedName("enhance_feature_info")
    @CCG(draftName = "enhance_feature_info", owner = "niudongkai")
    public final AigcEnhanceFeatureInfo featureInfo;

    @SerializedName("filePath")
    @CCG(draftName = "enhance_feature_file_path", owner = "niudongkai")
    public final String filePath;

    @SuppressSaveToDraft
    public final boolean isFromCache;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isFromCache), this.featureInfo, this.filePath, this.effectIds, this.aipModel};
    }

    public final AigcEnhanceAlgorithmModel copy(boolean z, AigcEnhanceFeatureInfo featureInfo, String filePath, List<String> effectIds, AigcEnhanceAipModel aipModel) {
        Intrinsics.checkNotNullParameter(featureInfo, "featureInfo");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(aipModel, "aipModel");
        return new AigcEnhanceAlgorithmModel(z, featureInfo, filePath, effectIds, aipModel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AigcEnhanceAlgorithmModel) {
            return CheckNpe.checkEqual(((AigcEnhanceAlgorithmModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AigcEnhanceAlgorithmModel:%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isFromCache ? 1 : 0);
        this.featureInfo.writeToParcel(dest, i);
        dest.writeString(this.filePath);
        dest.writeStringList(this.effectIds);
        this.aipModel.writeToParcel(dest, i);
    }

    public final AigcEnhanceAipModel getAipModel() {
        return this.aipModel;
    }

    public final List<String> getEffectIds() {
        return this.effectIds;
    }

    public final AigcEnhanceFeatureInfo getFeatureInfo() {
        return this.featureInfo;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final boolean isFromCache() {
        return this.isFromCache;
    }

    public final AigcEnhanceFeatureTags getFeatureTags() {
        return this.featureInfo.getC300Ext();
    }

    public final boolean needAip() {
        if (this.aipModel.getBizName().length() > 0 && this.aipModel.getStepName().length() > 0 && this.aipModel.getReqJson().length() > 0) {
            return true;
        }
        return false;
    }

    public AigcEnhanceAlgorithmModel() {
        this(false, new AigcEnhanceFeatureInfo(new AigcEnhanceFeatureTags(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList()), -1.0f, -1.0f, "-1*-1"), "", CollectionsKt__CollectionsKt.emptyList(), new AigcEnhanceAipModel("", "", "", false, false));
    }

    public final String toFeatureContent() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isFromCache: ");
        sb2.append(this.isFromCache);
        sb2.append('\n');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("一级标签: ");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(this.featureInfo.getC300Ext().getMainTags(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb3.append('\n');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("二级标签: ");
        sb4.append(CollectionsKt___CollectionsKt.joinToString$default(this.featureInfo.getC300Ext().getSubTags(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb4.append('\n');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Vida: ");
        sb5.append(this.featureInfo.getVidaScore());
        sb5.append('\n');
        sb.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("AfterEffect: ");
        sb6.append(this.featureInfo.getAfterEffectScore());
        sb6.append('\n');
        sb.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("resolution: ");
        sb7.append(this.featureInfo.getResolution());
        sb7.append('\n');
        sb.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("originPath: ");
        sb8.append(this.filePath);
        sb8.append('\n');
        sb.append(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("EffectIds: ");
        sb9.append(CollectionsKt___CollectionsKt.joinToString$default(this.effectIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb9.append('\n');
        sb.append(StringBuilderCache.release(sb9));
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("AipBizType: ");
        sb10.append(this.aipModel.getBizName());
        sb10.append('\n');
        sb.append(StringBuilderCache.release(sb10));
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("AipStepName: ");
        sb11.append(this.aipModel.getStepName());
        sb11.append('\n');
        sb.append(StringBuilderCache.release(sb11));
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("AipReqJson: ");
        sb12.append(this.aipModel.getReqJson());
        sb.append(StringBuilderCache.release(sb12));
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        return strRelease;
    }

    public AigcEnhanceAlgorithmModel(boolean z, AigcEnhanceFeatureInfo featureInfo, String filePath, List<String> effectIds, AigcEnhanceAipModel aipModel) {
        Intrinsics.checkNotNullParameter(featureInfo, "featureInfo");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(aipModel, "aipModel");
        this.isFromCache = z;
        this.featureInfo = featureInfo;
        this.filePath = filePath;
        this.effectIds = effectIds;
        this.aipModel = aipModel;
    }
}
