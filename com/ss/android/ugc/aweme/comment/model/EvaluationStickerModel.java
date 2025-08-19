package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EvaluationStickerModel implements Serializable {

    @SerializedName("cover_image_path")
    public final String coverImagePath;

    @SerializedName("sticker_model")
    public final Emoji stickerModel;

    public final EvaluationStickerModel copy(String str, Emoji emoji) {
        return new EvaluationStickerModel(str, emoji);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EvaluationStickerModel)) {
            return false;
        }
        EvaluationStickerModel evaluationStickerModel = (EvaluationStickerModel) obj;
        return Intrinsics.areEqual(this.coverImagePath, evaluationStickerModel.coverImagePath) && Intrinsics.areEqual(this.stickerModel, evaluationStickerModel.stickerModel);
    }

    public int hashCode() {
        String str = this.coverImagePath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Emoji emoji = this.stickerModel;
        return iHashCode + (emoji != null ? emoji.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvaluationStickerModel(coverImagePath=");
        sb.append(this.coverImagePath);
        sb.append(", stickerModel=");
        sb.append(this.stickerModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoverImagePath() {
        return this.coverImagePath;
    }

    public final Emoji getStickerModel() {
        return this.stickerModel;
    }

    public EvaluationStickerModel() {
        this(null, null);
    }

    public EvaluationStickerModel(String str, Emoji emoji) {
        this.coverImagePath = str;
        this.stickerModel = emoji;
    }
}
