package com.bytedance.classroom.hostapi.dependency.user;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AvatarModel {
    public final List<String> downloadUrlList;
    public final String fileHash;
    public final Integer height;
    public final Long size;
    public final String uri;
    public final List<String> urlList;
    public final Integer width;

    public final AvatarModel copy(String str, List<String> list, Integer num, Integer num2, Long l, String str2, List<String> list2) {
        return new AvatarModel(str, list, num, num2, l, str2, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvatarModel)) {
            return false;
        }
        AvatarModel avatarModel = (AvatarModel) obj;
        return Intrinsics.areEqual(this.uri, avatarModel.uri) && Intrinsics.areEqual(this.urlList, avatarModel.urlList) && Intrinsics.areEqual(this.width, avatarModel.width) && Intrinsics.areEqual(this.height, avatarModel.height) && Intrinsics.areEqual(this.size, avatarModel.size) && Intrinsics.areEqual(this.fileHash, avatarModel.fileHash) && Intrinsics.areEqual(this.downloadUrlList, avatarModel.downloadUrlList);
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.urlList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.size;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.fileHash;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list2 = this.downloadUrlList;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarModel(uri=");
        sb.append(this.uri);
        sb.append(", urlList=");
        sb.append(this.urlList);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", fileHash=");
        sb.append(this.fileHash);
        sb.append(", downloadUrlList=");
        sb.append(this.downloadUrlList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getDownloadUrlList() {
        return this.downloadUrlList;
    }

    public final String getFileHash() {
        return this.fileHash;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrlList() {
        return this.urlList;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public AvatarModel(String str, List<String> list, Integer num, Integer num2, Long l, String str2, List<String> list2) {
        this.uri = str;
        this.urlList = list;
        this.width = num;
        this.height = num2;
        this.size = l;
        this.fileHash = str2;
        this.downloadUrlList = list2;
    }
}
