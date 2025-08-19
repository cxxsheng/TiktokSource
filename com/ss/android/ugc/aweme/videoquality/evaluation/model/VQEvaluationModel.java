package com.ss.android.ugc.aweme.videoquality.evaluation.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class VQEvaluationModel implements Serializable {
    public final VQEvaluationBaseModel baseModel;
    public final VQEvaluationInfoStickerModel infoStickerModel;
    public final VQEvaluationPublishModel publishModel;
    public final VQEvaluationScreenModel screenShotModel;
    public final VQEvaluationSourceModel sourceModel;
    public final VQEvaluationTextStickerModel textStickerModel;

    public final VQEvaluationModel copy(VQEvaluationBaseModel baseModel, VQEvaluationSourceModel vQEvaluationSourceModel, VQEvaluationScreenModel vQEvaluationScreenModel, VQEvaluationInfoStickerModel vQEvaluationInfoStickerModel, VQEvaluationPublishModel vQEvaluationPublishModel, VQEvaluationTextStickerModel vQEvaluationTextStickerModel) {
        Intrinsics.checkNotNullParameter(baseModel, "baseModel");
        return new VQEvaluationModel(baseModel, vQEvaluationSourceModel, vQEvaluationScreenModel, vQEvaluationInfoStickerModel, vQEvaluationPublishModel, vQEvaluationTextStickerModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VQEvaluationModel)) {
            return false;
        }
        VQEvaluationModel vQEvaluationModel = (VQEvaluationModel) obj;
        return Intrinsics.areEqual(this.baseModel, vQEvaluationModel.baseModel) && Intrinsics.areEqual(this.sourceModel, vQEvaluationModel.sourceModel) && Intrinsics.areEqual(this.screenShotModel, vQEvaluationModel.screenShotModel) && Intrinsics.areEqual(this.infoStickerModel, vQEvaluationModel.infoStickerModel) && Intrinsics.areEqual(this.publishModel, vQEvaluationModel.publishModel) && Intrinsics.areEqual(this.textStickerModel, vQEvaluationModel.textStickerModel);
    }

    public int hashCode() {
        int iHashCode = this.baseModel.hashCode() * 31;
        VQEvaluationSourceModel vQEvaluationSourceModel = this.sourceModel;
        int iHashCode2 = (iHashCode + (vQEvaluationSourceModel == null ? 0 : vQEvaluationSourceModel.hashCode())) * 31;
        VQEvaluationScreenModel vQEvaluationScreenModel = this.screenShotModel;
        int iHashCode3 = (iHashCode2 + (vQEvaluationScreenModel == null ? 0 : vQEvaluationScreenModel.hashCode())) * 31;
        VQEvaluationInfoStickerModel vQEvaluationInfoStickerModel = this.infoStickerModel;
        int iHashCode4 = (iHashCode3 + (vQEvaluationInfoStickerModel == null ? 0 : vQEvaluationInfoStickerModel.hashCode())) * 31;
        VQEvaluationPublishModel vQEvaluationPublishModel = this.publishModel;
        int iHashCode5 = (iHashCode4 + (vQEvaluationPublishModel == null ? 0 : vQEvaluationPublishModel.hashCode())) * 31;
        VQEvaluationTextStickerModel vQEvaluationTextStickerModel = this.textStickerModel;
        return iHashCode5 + (vQEvaluationTextStickerModel != null ? vQEvaluationTextStickerModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VQEvaluationModel(baseModel=");
        sb.append(this.baseModel);
        sb.append(", sourceModel=");
        sb.append(this.sourceModel);
        sb.append(", screenShotModel=");
        sb.append(this.screenShotModel);
        sb.append(", infoStickerModel=");
        sb.append(this.infoStickerModel);
        sb.append(", publishModel=");
        sb.append(this.publishModel);
        sb.append(", textStickerModel=");
        sb.append(this.textStickerModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VQEvaluationBaseModel getBaseModel() {
        return this.baseModel;
    }

    public final VQEvaluationInfoStickerModel getInfoStickerModel() {
        return this.infoStickerModel;
    }

    public final VQEvaluationPublishModel getPublishModel() {
        return this.publishModel;
    }

    public final VQEvaluationScreenModel getScreenShotModel() {
        return this.screenShotModel;
    }

    public final VQEvaluationSourceModel getSourceModel() {
        return this.sourceModel;
    }

    public final VQEvaluationTextStickerModel getTextStickerModel() {
        return this.textStickerModel;
    }

    public VQEvaluationModel() {
        this(new VQEvaluationBaseModel("adb", "video_quality_evaluation", UGCMonitor.TYPE_VIDEO), null, null, null, null, null);
    }

    public VQEvaluationModel(VQEvaluationBaseModel baseModel, VQEvaluationSourceModel vQEvaluationSourceModel, VQEvaluationScreenModel vQEvaluationScreenModel, VQEvaluationInfoStickerModel vQEvaluationInfoStickerModel, VQEvaluationPublishModel vQEvaluationPublishModel, VQEvaluationTextStickerModel vQEvaluationTextStickerModel) {
        Intrinsics.checkNotNullParameter(baseModel, "baseModel");
        this.baseModel = baseModel;
        this.sourceModel = vQEvaluationSourceModel;
        this.screenShotModel = vQEvaluationScreenModel;
        this.infoStickerModel = vQEvaluationInfoStickerModel;
        this.publishModel = vQEvaluationPublishModel;
        this.textStickerModel = vQEvaluationTextStickerModel;
    }
}
