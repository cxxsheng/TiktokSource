package com.bytedance.android.shopping.anchorv3.comment.model;

import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.shopping.api.model.ECAnchorV3ExtraData;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommentLogParams implements Serializable {
    public final ECAdLogExtra adLogExtra;
    public final ECAnchorV3ExtraData anchorV3ExtraData;
    public String commentEntrance;
    public final String entranceInfo;
    public final String sourcePage;
    public final String tagLabelName;
    public final String v3EventAddition;

    public final CommentLogParams copy(String str, ECAdLogExtra eCAdLogExtra, String str2, String str3, ECAnchorV3ExtraData eCAnchorV3ExtraData, String str4, String str5) {
        return new CommentLogParams(str, eCAdLogExtra, str2, str3, eCAnchorV3ExtraData, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentLogParams)) {
            return false;
        }
        CommentLogParams commentLogParams = (CommentLogParams) obj;
        return Intrinsics.areEqual(this.commentEntrance, commentLogParams.commentEntrance) && Intrinsics.areEqual(this.adLogExtra, commentLogParams.adLogExtra) && Intrinsics.areEqual(this.v3EventAddition, commentLogParams.v3EventAddition) && Intrinsics.areEqual(this.entranceInfo, commentLogParams.entranceInfo) && Intrinsics.areEqual(this.anchorV3ExtraData, commentLogParams.anchorV3ExtraData) && Intrinsics.areEqual(this.sourcePage, commentLogParams.sourcePage) && Intrinsics.areEqual(this.tagLabelName, commentLogParams.tagLabelName);
    }

    public int hashCode() {
        String str = this.commentEntrance;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECAdLogExtra eCAdLogExtra = this.adLogExtra;
        int iHashCode2 = (iHashCode + (eCAdLogExtra == null ? 0 : eCAdLogExtra.hashCode())) * 31;
        String str2 = this.v3EventAddition;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.entranceInfo;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ECAnchorV3ExtraData eCAnchorV3ExtraData = this.anchorV3ExtraData;
        int iHashCode5 = (iHashCode4 + (eCAnchorV3ExtraData == null ? 0 : eCAnchorV3ExtraData.hashCode())) * 31;
        String str4 = this.sourcePage;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tagLabelName;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentLogParams(commentEntrance=");
        sb.append(this.commentEntrance);
        sb.append(", adLogExtra=");
        sb.append(this.adLogExtra);
        sb.append(", v3EventAddition=");
        sb.append(this.v3EventAddition);
        sb.append(", entranceInfo=");
        sb.append(this.entranceInfo);
        sb.append(", anchorV3ExtraData=");
        sb.append(this.anchorV3ExtraData);
        sb.append(", sourcePage=");
        sb.append(this.sourcePage);
        sb.append(", tagLabelName=");
        sb.append(this.tagLabelName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final ECAnchorV3ExtraData getAnchorV3ExtraData() {
        return this.anchorV3ExtraData;
    }

    public final String getCommentEntrance() {
        return this.commentEntrance;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final String getTagLabelName() {
        return this.tagLabelName;
    }

    public final String getV3EventAddition() {
        return this.v3EventAddition;
    }

    public CommentLogParams() {
        this(null, null, null, null, null, null, null);
    }

    public final void setCommentEntrance(String str) {
        this.commentEntrance = str;
    }

    public CommentLogParams(String str, ECAdLogExtra eCAdLogExtra, String str2, String str3, ECAnchorV3ExtraData eCAnchorV3ExtraData, String str4, String str5) {
        this.commentEntrance = str;
        this.adLogExtra = eCAdLogExtra;
        this.v3EventAddition = str2;
        this.entranceInfo = str3;
        this.anchorV3ExtraData = eCAnchorV3ExtraData;
        this.sourcePage = str4;
        this.tagLabelName = str5;
    }
}
