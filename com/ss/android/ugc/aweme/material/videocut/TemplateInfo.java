package com.ss.android.ugc.aweme.material.videocut;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TemplateInfo implements Serializable {
    public final String authorId;
    public final String coverUrl;
    public final int itemType;
    public final String title;

    public final Object[] LIZ() {
        return new Object[]{this.authorId, Integer.valueOf(this.itemType), this.title, this.coverUrl};
    }

    public final TemplateInfo copy(String authorId, int i, String title, String coverUrl) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        return new TemplateInfo(authorId, i, title, coverUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TemplateInfo) {
            return CheckNpe.checkEqual(((TemplateInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TemplateInfo:%s,%s,%s,%s", LIZ());
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getTitle() {
        return this.title;
    }

    public TemplateInfo(String authorId, int i, String title, String coverUrl) {
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        this.authorId = authorId;
        this.itemType = i;
        this.title = title;
        this.coverUrl = coverUrl;
    }
}
