package com.ss.android.ugc.aweme.services.social.memories.sharememories.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Memento {
    public String downloadedCacheFile;
    public final long duration;
    public final String entranceTheme;
    public final String entranceTitle;
    public final ImageUrlStruct imageUrlStruct;
    public final int itemType;
    public final Aweme playerAweme;
    public final String thumbnail;
    public Pair<Integer, Integer> thumbnailSize;
    public final UrlModel urlModel;

    public final Memento copy(int i, String str, ImageUrlStruct imageUrlStruct, UrlModel urlModel, long j, Aweme aweme, String str2, String str3) {
        return new Memento(i, str, imageUrlStruct, urlModel, j, aweme, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Memento)) {
            return false;
        }
        Memento memento = (Memento) obj;
        return this.itemType == memento.itemType && Intrinsics.areEqual(this.thumbnail, memento.thumbnail) && Intrinsics.areEqual(this.imageUrlStruct, memento.imageUrlStruct) && Intrinsics.areEqual(this.urlModel, memento.urlModel) && this.duration == memento.duration && Intrinsics.areEqual(this.playerAweme, memento.playerAweme) && Intrinsics.areEqual(this.entranceTheme, memento.entranceTheme) && Intrinsics.areEqual(this.entranceTitle, memento.entranceTitle);
    }

    public int hashCode() {
        int i = this.itemType * 31;
        String str = this.thumbnail;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ImageUrlStruct imageUrlStruct = this.imageUrlStruct;
        int iHashCode2 = (iHashCode + (imageUrlStruct == null ? 0 : imageUrlStruct.hashCode())) * 31;
        UrlModel urlModel = this.urlModel;
        int iHashCode3 = urlModel == null ? 0 : urlModel.hashCode();
        long j = this.duration;
        int i2 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Aweme aweme = this.playerAweme;
        int iHashCode4 = (i2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str2 = this.entranceTheme;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.entranceTitle;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Memento(itemType=");
        sb.append(this.itemType);
        sb.append(", thumbnail=");
        sb.append(this.thumbnail);
        sb.append(", imageUrlStruct=");
        sb.append(this.imageUrlStruct);
        sb.append(", urlModel=");
        sb.append(this.urlModel);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", playerAweme=");
        sb.append(this.playerAweme);
        sb.append(", entranceTheme=");
        sb.append(this.entranceTheme);
        sb.append(", entranceTitle=");
        sb.append(this.entranceTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDownloadedCacheFile() {
        return this.downloadedCacheFile;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getEntranceTheme() {
        return this.entranceTheme;
    }

    public final String getEntranceTitle() {
        return this.entranceTitle;
    }

    public final ImageUrlStruct getImageUrlStruct() {
        return this.imageUrlStruct;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final Aweme getPlayerAweme() {
        return this.playerAweme;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final Pair<Integer, Integer> getThumbnailSize() {
        return this.thumbnailSize;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public final void setDownloadedCacheFile(String str) {
        this.downloadedCacheFile = str;
    }

    public final void setThumbnailSize(Pair<Integer, Integer> pair) {
        this.thumbnailSize = pair;
    }

    public Memento(int i, String str, ImageUrlStruct imageUrlStruct, UrlModel urlModel, long j, Aweme aweme, String str2, String str3) {
        this.itemType = i;
        this.thumbnail = str;
        this.imageUrlStruct = imageUrlStruct;
        this.urlModel = urlModel;
        this.duration = j;
        this.playerAweme = aweme;
        this.entranceTheme = str2;
        this.entranceTitle = str3;
    }
}
