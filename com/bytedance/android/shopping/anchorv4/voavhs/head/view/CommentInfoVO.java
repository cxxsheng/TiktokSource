package com.bytedance.android.shopping.anchorv4.voavhs.head.view;

import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommentInfoVO implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final TextElement content;

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public final ImageModel photo;

    @SerializedName("rank")
    public final int rank;

    @SerializedName("user_avatar")
    public final ImageModel userAvatar;

    @SerializedName("user_name")
    public final TextWithOneIconElement userName;

    public final CommentInfoVO copy(TextWithOneIconElement textWithOneIconElement, ImageModel imageModel, int i, TextElement textElement, ImageModel imageModel2) {
        return new CommentInfoVO(textWithOneIconElement, imageModel, i, textElement, imageModel2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentInfoVO)) {
            return false;
        }
        CommentInfoVO commentInfoVO = (CommentInfoVO) obj;
        return Intrinsics.areEqual(this.userName, commentInfoVO.userName) && Intrinsics.areEqual(this.userAvatar, commentInfoVO.userAvatar) && this.rank == commentInfoVO.rank && Intrinsics.areEqual(this.content, commentInfoVO.content) && Intrinsics.areEqual(this.photo, commentInfoVO.photo);
    }

    public int hashCode() {
        TextWithOneIconElement textWithOneIconElement = this.userName;
        int iHashCode = (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode()) * 31;
        ImageModel imageModel = this.userAvatar;
        int iHashCode2 = (((iHashCode + (imageModel == null ? 0 : imageModel.hashCode())) * 31) + this.rank) * 31;
        TextElement textElement = this.content;
        int iHashCode3 = (iHashCode2 + (textElement == null ? 0 : textElement.hashCode())) * 31;
        ImageModel imageModel2 = this.photo;
        return iHashCode3 + (imageModel2 != null ? imageModel2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentInfoVO(userName=");
        sb.append(this.userName);
        sb.append(", userAvatar=");
        sb.append(this.userAvatar);
        sb.append(", rank=");
        sb.append(this.rank);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", photo=");
        sb.append(this.photo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextElement getContent() {
        return this.content;
    }

    public final ImageModel getPhoto() {
        return this.photo;
    }

    public final int getRank() {
        return this.rank;
    }

    public final ImageModel getUserAvatar() {
        return this.userAvatar;
    }

    public final TextWithOneIconElement getUserName() {
        return this.userName;
    }

    public CommentInfoVO() {
        this(null, null, 0, null, null);
    }

    public CommentInfoVO(TextWithOneIconElement textWithOneIconElement, ImageModel imageModel, int i, TextElement textElement, ImageModel imageModel2) {
        this.userName = textWithOneIconElement;
        this.userAvatar = imageModel;
        this.rank = i;
        this.content = textElement;
        this.photo = imageModel2;
    }
}
