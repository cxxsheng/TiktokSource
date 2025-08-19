package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class EvaluationContent implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("custom_expansion_select")
    public final List<Integer> customExtensionSelect;

    @SerializedName("image_list")
    public final List<EvaluationImageModel> imageList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String question;

    @SerializedName("score")
    public final Float score;

    @SerializedName("sticker")
    public final EvaluationStickerModel sticker;

    @SerializedName("text_extras")
    public final List<TextExtraStruct> textExtra;

    public final EvaluationContent copy(Float f, String str, String str2, List<EvaluationImageModel> list, EvaluationStickerModel evaluationStickerModel, List<? extends TextExtraStruct> list2, List<Integer> list3) {
        return new EvaluationContent(f, str, str2, list, evaluationStickerModel, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EvaluationContent)) {
            return false;
        }
        EvaluationContent evaluationContent = (EvaluationContent) obj;
        return Intrinsics.areEqual((Object) this.score, (Object) evaluationContent.score) && Intrinsics.areEqual(this.question, evaluationContent.question) && Intrinsics.areEqual(this.content, evaluationContent.content) && Intrinsics.areEqual(this.imageList, evaluationContent.imageList) && Intrinsics.areEqual(this.sticker, evaluationContent.sticker) && Intrinsics.areEqual(this.textExtra, evaluationContent.textExtra) && Intrinsics.areEqual(this.customExtensionSelect, evaluationContent.customExtensionSelect);
    }

    public int hashCode() {
        Float f = this.score;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        String str = this.question;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.content;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<EvaluationImageModel> list = this.imageList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        EvaluationStickerModel evaluationStickerModel = this.sticker;
        int iHashCode5 = (iHashCode4 + (evaluationStickerModel == null ? 0 : evaluationStickerModel.hashCode())) * 31;
        List<TextExtraStruct> list2 = this.textExtra;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.customExtensionSelect;
        return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvaluationContent(score=");
        sb.append(this.score);
        sb.append(", question=");
        sb.append(this.question);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", imageList=");
        sb.append(this.imageList);
        sb.append(", sticker=");
        sb.append(this.sticker);
        sb.append(", textExtra=");
        sb.append(this.textExtra);
        sb.append(", customExtensionSelect=");
        sb.append(this.customExtensionSelect);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final List<Integer> getCustomExtensionSelect() {
        return this.customExtensionSelect;
    }

    public final List<EvaluationImageModel> getImageList() {
        return this.imageList;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final Float getScore() {
        return this.score;
    }

    public final EvaluationStickerModel getSticker() {
        return this.sticker;
    }

    public final List<TextExtraStruct> getTextExtra() {
        return this.textExtra;
    }

    public EvaluationContent() {
        this(null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EvaluationContent(Float f, String str, String str2, List<EvaluationImageModel> list, EvaluationStickerModel evaluationStickerModel, List<? extends TextExtraStruct> list2, List<Integer> list3) {
        this.score = f;
        this.question = str;
        this.content = str2;
        this.imageList = list;
        this.sticker = evaluationStickerModel;
        this.textExtra = list2;
        this.customExtensionSelect = list3;
    }
}
