package com.ss.android.ugc.aweme.videoquality.evaluation.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InfoSticker;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class VQEvaluationInfoStickerModel implements Serializable {
    public final InfoSticker infoSticker;
    public final VQEvaluationResultModel resultModel;

    public final VQEvaluationInfoStickerModel copy(InfoSticker infoSticker, VQEvaluationResultModel resultModel) {
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        return new VQEvaluationInfoStickerModel(infoSticker, resultModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VQEvaluationInfoStickerModel)) {
            return false;
        }
        VQEvaluationInfoStickerModel vQEvaluationInfoStickerModel = (VQEvaluationInfoStickerModel) obj;
        return Intrinsics.areEqual(this.infoSticker, vQEvaluationInfoStickerModel.infoSticker) && Intrinsics.areEqual(this.resultModel, vQEvaluationInfoStickerModel.resultModel);
    }

    public int hashCode() {
        InfoSticker infoSticker = this.infoSticker;
        return ((infoSticker == null ? 0 : infoSticker.hashCode()) * 31) + this.resultModel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VQEvaluationInfoStickerModel(infoSticker=");
        sb.append(this.infoSticker);
        sb.append(", resultModel=");
        sb.append(this.resultModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final InfoSticker getInfoSticker() {
        return this.infoSticker;
    }

    public final VQEvaluationResultModel getResultModel() {
        return this.resultModel;
    }

    public VQEvaluationInfoStickerModel() {
        this(null, new VQEvaluationResultModel("", "", ""));
    }

    public VQEvaluationInfoStickerModel(InfoSticker infoSticker, VQEvaluationResultModel resultModel) {
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        this.infoSticker = infoSticker;
        this.resultModel = resultModel;
    }
}
