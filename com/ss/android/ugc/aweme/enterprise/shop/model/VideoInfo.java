package com.ss.android.ugc.aweme.enterprise.shop.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class VideoInfo implements Serializable {

    @SerializedName("cover_uri")
    public final String coveRUri;

    @SerializedName("cover_url_list")
    public final ArrayList<String> coverUrlList;

    @SerializedName("height")
    public final int height;

    @SerializedName("play_address")
    public final ArrayList<String> playAddress;

    @SerializedName("vid")
    public final String vid;

    @SerializedName("width")
    public final int width;

    public final VideoInfo copy(int i, int i2, String str, ArrayList<String> arrayList, ArrayList<String> arrayList2, String str2) {
        return new VideoInfo(i, i2, str, arrayList, arrayList2, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoInfo)) {
            return false;
        }
        VideoInfo videoInfo = (VideoInfo) obj;
        return this.width == videoInfo.width && this.height == videoInfo.height && Intrinsics.areEqual(this.coveRUri, videoInfo.coveRUri) && Intrinsics.areEqual(this.coverUrlList, videoInfo.coverUrlList) && Intrinsics.areEqual(this.playAddress, videoInfo.playAddress) && Intrinsics.areEqual(this.vid, videoInfo.vid);
    }

    public int hashCode() {
        int i = ((this.width * 31) + this.height) * 31;
        String str = this.coveRUri;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<String> arrayList = this.coverUrlList;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.playAddress;
        int iHashCode3 = (iHashCode2 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str2 = this.vid;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfo(width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", coveRUri=");
        sb.append(this.coveRUri);
        sb.append(", coverUrlList=");
        sb.append(this.coverUrlList);
        sb.append(", playAddress=");
        sb.append(this.playAddress);
        sb.append(", vid=");
        sb.append(this.vid);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCoveRUri() {
        return this.coveRUri;
    }

    public final ArrayList<String> getCoverUrlList() {
        return this.coverUrlList;
    }

    public final int getHeight() {
        return this.height;
    }

    public final ArrayList<String> getPlayAddress() {
        return this.playAddress;
    }

    public final String getVid() {
        return this.vid;
    }

    public final int getWidth() {
        return this.width;
    }

    public VideoInfo() {
        this(0, 0, null, null, null, null);
    }

    public VideoInfo(int i, int i2, String str, ArrayList<String> arrayList, ArrayList<String> arrayList2, String str2) {
        this.width = i;
        this.height = i2;
        this.coveRUri = str;
        this.coverUrlList = arrayList;
        this.playAddress = arrayList2;
        this.vid = str2;
    }
}
