package com.ss.android.ugc.aweme.familiar.canvas;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class Component implements Serializable {
    public final List<Content> content;
    public final Cover cover;
    public final List<Image> image;
    public final List<Object> shareContent;
    public final List<Object> text;

    public final Component copy(List<Image> list, List<Object> list2, List<Object> list3, Cover cover, List<Content> list4) {
        return new Component(list, list2, list3, cover, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Component)) {
            return false;
        }
        Component component = (Component) obj;
        return Intrinsics.areEqual(this.image, component.image) && Intrinsics.areEqual(this.text, component.text) && Intrinsics.areEqual(this.shareContent, component.shareContent) && Intrinsics.areEqual(this.cover, component.cover) && Intrinsics.areEqual(this.content, component.content);
    }

    public int hashCode() {
        List<Image> list = this.image;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Object> list2 = this.text;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Object> list3 = this.shareContent;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Cover cover = this.cover;
        int iHashCode4 = (iHashCode3 + (cover == null ? 0 : cover.hashCode())) * 31;
        List<Content> list4 = this.content;
        return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Component(image=");
        sb.append(this.image);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", shareContent=");
        sb.append(this.shareContent);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Content> getContent() {
        return this.content;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final List<Image> getImage() {
        return this.image;
    }

    public final List<Object> getShareContent() {
        return this.shareContent;
    }

    public final List<Object> getText() {
        return this.text;
    }

    public Component(List<Image> list, List<Object> list2, List<Object> list3, Cover cover, List<Content> list4) {
        this.image = list;
        this.text = list2;
        this.shareContent = list3;
        this.cover = cover;
        this.content = list4;
    }
}
