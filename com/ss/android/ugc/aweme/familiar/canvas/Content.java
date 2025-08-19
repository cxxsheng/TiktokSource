package com.ss.android.ugc.aweme.familiar.canvas;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Content implements Serializable {
    public final String authorName;
    public Frame frame;
    public final float originalHeight;
    public final float originalWidth;
    public final String titleInfo;
    public final int type;
    public final List<String> url;

    public final Content copy(int i, List<String> list, float f, float f2, String str, String str2, Frame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return new Content(i, list, f, f2, str, str2, frame);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Content)) {
            return false;
        }
        Content content = (Content) obj;
        return this.type == content.type && Intrinsics.areEqual(this.url, content.url) && Float.compare(this.originalWidth, content.originalWidth) == 0 && Float.compare(this.originalHeight, content.originalHeight) == 0 && Intrinsics.areEqual(this.authorName, content.authorName) && Intrinsics.areEqual(this.titleInfo, content.titleInfo) && Intrinsics.areEqual(this.frame, content.frame);
    }

    public int hashCode() {
        int i = this.type * 31;
        List<String> list = this.url;
        int iHashCode = (((((i + (list == null ? 0 : list.hashCode())) * 31) + Float.floatToIntBits(this.originalWidth)) * 31) + Float.floatToIntBits(this.originalHeight)) * 31;
        String str = this.authorName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.titleInfo;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.frame.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Content(type=");
        sb.append(this.type);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", originalWidth=");
        sb.append(this.originalWidth);
        sb.append(", originalHeight=");
        sb.append(this.originalHeight);
        sb.append(", authorName=");
        sb.append(this.authorName);
        sb.append(", titleInfo=");
        sb.append(this.titleInfo);
        sb.append(", frame=");
        sb.append(this.frame);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorName() {
        return this.authorName;
    }

    public final Frame getFrame() {
        return this.frame;
    }

    public final float getOriginalHeight() {
        return this.originalHeight;
    }

    public final float getOriginalWidth() {
        return this.originalWidth;
    }

    public final String getTitleInfo() {
        return this.titleInfo;
    }

    public final int getType() {
        return this.type;
    }

    public final List<String> getUrl() {
        return this.url;
    }

    public final void setFrame(Frame frame) {
        Intrinsics.checkNotNullParameter(frame, "<set-?>");
        this.frame = frame;
    }

    public Content(int i, List<String> list, float f, float f2, String str, String str2, Frame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.type = i;
        this.url = list;
        this.originalWidth = f;
        this.originalHeight = f2;
        this.authorName = str;
        this.titleInfo = str2;
        this.frame = frame;
    }
}
