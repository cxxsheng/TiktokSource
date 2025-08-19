package com.ss.android.ugc.aweme.sticker;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CustomStickerImageModel {
    public int height;
    public String url = "";
    public int width;

    public final int getHeight() {
        return this.height;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }
}
