package com.ss.android.ugc.aweme.sticker;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CustomSticker {
    public int downloadProgress;
    public boolean extend;
    public boolean isDownloading;
    public boolean needShowExtend;
    public CustomStickerImageModel sticker;

    @SerializedName("thumbnail_sticker")
    public CustomStickerImageModel thumbnail;
    public String extra = "";
    public ArrayList<String> tags = new ArrayList<>();
    public String id = "";
    public String title = "";

    @SerializedName("author_name")
    public String authorName = "";

    public final String getAuthorName() {
        return this.authorName;
    }

    public final int getDownloadProgress() {
        return this.downloadProgress;
    }

    public final boolean getExtend() {
        return this.extend;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getNeedShowExtend() {
        return this.needShowExtend;
    }

    public final CustomStickerImageModel getSticker() {
        return this.sticker;
    }

    public final ArrayList<String> getTags() {
        return this.tags;
    }

    public final CustomStickerImageModel getThumbnail() {
        return this.thumbnail;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isDownloading() {
        return this.isDownloading;
    }

    public final boolean isEntrance() {
        return this.tags.contains("UploadImageSticker");
    }

    public final boolean isIM() {
        return this.tags.contains("IM");
    }

    public final boolean isIMTitle() {
        return Intrinsics.areEqual(this.extra, "IM_TITLE");
    }

    public final void setDownloadProgress(int i) {
        this.downloadProgress = i;
    }

    public final void setDownloading(boolean z) {
        this.isDownloading = z;
    }

    public final void setExtend(boolean z) {
        this.extend = z;
    }

    public final void setNeedShowExtend(boolean z) {
        this.needShowExtend = z;
    }

    public final void setSticker(CustomStickerImageModel customStickerImageModel) {
        this.sticker = customStickerImageModel;
    }

    public final void setThumbnail(CustomStickerImageModel customStickerImageModel) {
        this.thumbnail = customStickerImageModel;
    }

    public final void setAuthorName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authorName = str;
    }

    public final void setExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setTags(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.tags = arrayList;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
