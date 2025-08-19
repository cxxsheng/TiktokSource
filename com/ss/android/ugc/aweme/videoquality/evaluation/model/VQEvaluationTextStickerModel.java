package com.ss.android.ugc.aweme.videoquality.evaluation.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class VQEvaluationTextStickerModel implements Serializable {
    public final VQEvaluationResultModel resultModel;
    public final TextSticker textSticker;

    public final VQEvaluationTextStickerModel copy(TextSticker textSticker, VQEvaluationResultModel resultModel) {
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        return new VQEvaluationTextStickerModel(textSticker, resultModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VQEvaluationTextStickerModel)) {
            return false;
        }
        VQEvaluationTextStickerModel vQEvaluationTextStickerModel = (VQEvaluationTextStickerModel) obj;
        return Intrinsics.areEqual(this.textSticker, vQEvaluationTextStickerModel.textSticker) && Intrinsics.areEqual(this.resultModel, vQEvaluationTextStickerModel.resultModel);
    }

    public int hashCode() {
        TextSticker textSticker = this.textSticker;
        return ((textSticker == null ? 0 : textSticker.hashCode()) * 31) + this.resultModel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VQEvaluationTextStickerModel(textSticker=");
        sb.append(this.textSticker);
        sb.append(", resultModel=");
        sb.append(this.resultModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VQEvaluationResultModel getResultModel() {
        return this.resultModel;
    }

    public final TextSticker getTextSticker() {
        return this.textSticker;
    }

    public VQEvaluationTextStickerModel() {
        this(null, new VQEvaluationResultModel("", "", ""));
    }

    public VQEvaluationTextStickerModel(TextSticker textSticker, VQEvaluationResultModel resultModel) {
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        this.textSticker = textSticker;
        this.resultModel = resultModel;
    }
}
