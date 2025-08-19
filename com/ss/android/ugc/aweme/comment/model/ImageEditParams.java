package com.ss.android.ugc.aweme.comment.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ImageEditParams implements Serializable {
    public boolean editFinish;
    public String functions;
    public boolean hasFilter;
    public boolean hasSticker;
    public boolean hasText;

    public final ImageEditParams copy(boolean z, boolean z2, boolean z3, boolean z4, String str) {
        return new ImageEditParams(z, z2, z3, z4, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageEditParams)) {
            return false;
        }
        ImageEditParams imageEditParams = (ImageEditParams) obj;
        return this.editFinish == imageEditParams.editFinish && this.hasText == imageEditParams.hasText && this.hasSticker == imageEditParams.hasSticker && this.hasFilter == imageEditParams.hasFilter && Intrinsics.areEqual(this.functions, imageEditParams.functions);
    }

    public int hashCode() {
        int i = (((((((this.editFinish ? 1231 : 1237) * 31) + (this.hasText ? 1231 : 1237)) * 31) + (this.hasSticker ? 1231 : 1237)) * 31) + (this.hasFilter ? 1231 : 1237)) * 31;
        String str = this.functions;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageEditParams(editFinish=");
        sb.append(this.editFinish);
        sb.append(", hasText=");
        sb.append(this.hasText);
        sb.append(", hasSticker=");
        sb.append(this.hasSticker);
        sb.append(", hasFilter=");
        sb.append(this.hasFilter);
        sb.append(", functions=");
        sb.append(this.functions);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEditFinish() {
        return this.editFinish;
    }

    public final String getFunctions() {
        return this.functions;
    }

    public final boolean getHasFilter() {
        return this.hasFilter;
    }

    public final boolean getHasSticker() {
        return this.hasSticker;
    }

    public final boolean getHasText() {
        return this.hasText;
    }

    public ImageEditParams() {
        this(false, false, false, false, null);
    }

    public final void setEditFinish(boolean z) {
        this.editFinish = z;
    }

    public final void setFunctions(String str) {
        this.functions = str;
    }

    public final void setHasFilter(boolean z) {
        this.hasFilter = z;
    }

    public final void setHasSticker(boolean z) {
        this.hasSticker = z;
    }

    public final void setHasText(boolean z) {
        this.hasText = z;
    }

    public ImageEditParams(boolean z, boolean z2, boolean z3, boolean z4, String str) {
        this.editFinish = z;
        this.hasText = z2;
        this.hasSticker = z3;
        this.hasFilter = z4;
        this.functions = str;
    }
}
