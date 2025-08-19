package com.ss.android.ugc.aweme.shortvideo.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class FrameItemCropInfo implements Serializable {

    @SerializedName("bottomLeft")
    public CorpPointF leftBottom;

    @SerializedName("topLeft")
    public CorpPointF leftTop;

    @SerializedName("bottomRight")
    public CorpPointF rightBottom;

    @SerializedName("topRight")
    public CorpPointF rightTop;

    public final Object[] LIZ() {
        return new Object[]{this.leftTop, this.leftBottom, this.rightTop, this.rightBottom};
    }

    public final FrameItemCropInfo copy(CorpPointF leftTop, CorpPointF leftBottom, CorpPointF rightTop, CorpPointF rightBottom) {
        Intrinsics.checkNotNullParameter(leftTop, "leftTop");
        Intrinsics.checkNotNullParameter(leftBottom, "leftBottom");
        Intrinsics.checkNotNullParameter(rightTop, "rightTop");
        Intrinsics.checkNotNullParameter(rightBottom, "rightBottom");
        return new FrameItemCropInfo(leftTop, leftBottom, rightTop, rightBottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FrameItemCropInfo) {
            return CheckNpe.checkEqual(((FrameItemCropInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FrameItemCropInfo:%s,%s,%s,%s", LIZ());
    }

    public final CorpPointF getLeftBottom() {
        return this.leftBottom;
    }

    public final CorpPointF getLeftTop() {
        return this.leftTop;
    }

    public final CorpPointF getRightBottom() {
        return this.rightBottom;
    }

    public final CorpPointF getRightTop() {
        return this.rightTop;
    }

    public FrameItemCropInfo() {
        this(new CorpPointF(0.0f, 0.0f), new CorpPointF(0.0f, 1.0f), new CorpPointF(1.0f, 0.0f), new CorpPointF(1.0f, 1.0f));
    }

    public final void setLeftBottom(CorpPointF corpPointF) {
        Intrinsics.checkNotNullParameter(corpPointF, "<set-?>");
        this.leftBottom = corpPointF;
    }

    public final void setLeftTop(CorpPointF corpPointF) {
        Intrinsics.checkNotNullParameter(corpPointF, "<set-?>");
        this.leftTop = corpPointF;
    }

    public final void setRightBottom(CorpPointF corpPointF) {
        Intrinsics.checkNotNullParameter(corpPointF, "<set-?>");
        this.rightBottom = corpPointF;
    }

    public final void setRightTop(CorpPointF corpPointF) {
        Intrinsics.checkNotNullParameter(corpPointF, "<set-?>");
        this.rightTop = corpPointF;
    }

    public FrameItemCropInfo(CorpPointF leftTop, CorpPointF leftBottom, CorpPointF rightTop, CorpPointF rightBottom) {
        Intrinsics.checkNotNullParameter(leftTop, "leftTop");
        Intrinsics.checkNotNullParameter(leftBottom, "leftBottom");
        Intrinsics.checkNotNullParameter(rightTop, "rightTop");
        Intrinsics.checkNotNullParameter(rightBottom, "rightBottom");
        this.leftTop = leftTop;
        this.leftBottom = leftBottom;
        this.rightTop = rightTop;
        this.rightBottom = rightBottom;
    }
}
