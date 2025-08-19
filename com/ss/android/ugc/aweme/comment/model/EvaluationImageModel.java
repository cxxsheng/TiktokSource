package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class EvaluationImageModel implements Serializable {

    @SerializedName("cover_image_path")
    public final String coverImagePath;

    @SerializedName("image_url")
    public final String imageUrl;

    public final EvaluationImageModel copy(String str, String str2) {
        return new EvaluationImageModel(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EvaluationImageModel)) {
            return false;
        }
        EvaluationImageModel evaluationImageModel = (EvaluationImageModel) obj;
        return Intrinsics.areEqual(this.coverImagePath, evaluationImageModel.coverImagePath) && Intrinsics.areEqual(this.imageUrl, evaluationImageModel.imageUrl);
    }

    public int hashCode() {
        String str = this.coverImagePath;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.imageUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvaluationImageModel(coverImagePath=");
        sb.append(this.coverImagePath);
        sb.append(", imageUrl=");
        sb.append(this.imageUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoverImagePath() {
        return this.coverImagePath;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public EvaluationImageModel() {
        this(null, null);
    }

    public EvaluationImageModel(String str, String str2) {
        this.coverImagePath = str;
        this.imageUrl = str2;
    }
}
