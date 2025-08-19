package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CommentEditOutData implements Serializable {
    public boolean hasBrush;
    public boolean hasCrop;
    public boolean hasEdited;
    public boolean hasErased;
    public int height;
    public String imagePath = "";
    public String videoPath;
    public int width;

    public final boolean getHasBrush() {
        return this.hasBrush;
    }

    public final boolean getHasCrop() {
        return this.hasCrop;
    }

    public final boolean getHasEdited() {
        return this.hasEdited;
    }

    public final boolean getHasErased() {
        return this.hasErased;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final int getWidth() {
        return this.width;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEditOutData(imagePath='");
        sb.append(this.imagePath);
        sb.append("', videoPath=");
        sb.append(this.videoPath);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", hasEdited=");
        sb.append(this.hasEdited);
        sb.append(", hasErased=");
        sb.append(this.hasErased);
        sb.append(", hasCrop=");
        sb.append(this.hasCrop);
        sb.append(", hasBrush=");
        sb.append(this.hasBrush);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setHasBrush(boolean z) {
        this.hasBrush = z;
    }

    public final void setHasCrop(boolean z) {
        this.hasCrop = z;
    }

    public final void setHasEdited(boolean z) {
        this.hasEdited = z;
    }

    public final void setHasErased(boolean z) {
        this.hasErased = z;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setVideoPath(String str) {
        this.videoPath = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setImagePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imagePath = str;
    }
}
