package com.bytedance.android.shopping.anchorv4.voavhs.comment;

import com.bytedance.android.shopping.anchorv4.dto.components.MediaScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MultiCommentComponent implements Serializable {

    @SerializedName("comment_desc")
    public final TextElement commentDesc;

    @SerializedName("comment_medias")
    public final MediaScrollBoxComponent commentMedias;

    @SerializedName("comment_user")
    public final TagsScrollBoxComponent commentUser;

    public final MultiCommentComponent copy(TagsScrollBoxComponent tagsScrollBoxComponent, TextElement textElement, MediaScrollBoxComponent mediaScrollBoxComponent) {
        return new MultiCommentComponent(tagsScrollBoxComponent, textElement, mediaScrollBoxComponent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiCommentComponent)) {
            return false;
        }
        MultiCommentComponent multiCommentComponent = (MultiCommentComponent) obj;
        return Intrinsics.areEqual(this.commentUser, multiCommentComponent.commentUser) && Intrinsics.areEqual(this.commentDesc, multiCommentComponent.commentDesc) && Intrinsics.areEqual(this.commentMedias, multiCommentComponent.commentMedias);
    }

    public int hashCode() {
        TagsScrollBoxComponent tagsScrollBoxComponent = this.commentUser;
        int iHashCode = (tagsScrollBoxComponent == null ? 0 : tagsScrollBoxComponent.hashCode()) * 31;
        TextElement textElement = this.commentDesc;
        int iHashCode2 = (iHashCode + (textElement == null ? 0 : textElement.hashCode())) * 31;
        MediaScrollBoxComponent mediaScrollBoxComponent = this.commentMedias;
        return iHashCode2 + (mediaScrollBoxComponent != null ? mediaScrollBoxComponent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiCommentComponent(commentUser=");
        sb.append(this.commentUser);
        sb.append(", commentDesc=");
        sb.append(this.commentDesc);
        sb.append(", commentMedias=");
        sb.append(this.commentMedias);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextElement getCommentDesc() {
        return this.commentDesc;
    }

    public final MediaScrollBoxComponent getCommentMedias() {
        return this.commentMedias;
    }

    public final TagsScrollBoxComponent getCommentUser() {
        return this.commentUser;
    }

    public MultiCommentComponent() {
        this(null, null, null);
    }

    public MultiCommentComponent(TagsScrollBoxComponent tagsScrollBoxComponent, TextElement textElement, MediaScrollBoxComponent mediaScrollBoxComponent) {
        this.commentUser = tagsScrollBoxComponent;
        this.commentDesc = textElement;
        this.commentMedias = mediaScrollBoxComponent;
    }
}
