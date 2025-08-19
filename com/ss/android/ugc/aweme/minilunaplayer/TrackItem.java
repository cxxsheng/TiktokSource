package com.ss.android.ugc.aweme.minilunaplayer;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TrackItem {
    public String groupId = "";
    public String previewUrl = "";
    public String name = "";
    public String author = "";

    public final String getAuthor() {
        return this.author;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPreviewUrl() {
        return this.previewUrl;
    }

    public final void setAuthor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.author = str;
    }

    public final void setGroupId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupId = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPreviewUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previewUrl = str;
    }
}
