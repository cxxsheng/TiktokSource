package com.ss.android.ugc.aweme.teen;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenBlockItem {

    @SerializedName("albums")
    public final List<TeenAlbumInfo> albums;

    @SerializedName("block_id")
    public final String blockId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final TeenBlockItem copy(String str, String str2, List<TeenAlbumInfo> list) {
        return new TeenBlockItem(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenBlockItem)) {
            return false;
        }
        TeenBlockItem teenBlockItem = (TeenBlockItem) obj;
        return Intrinsics.areEqual(this.blockId, teenBlockItem.blockId) && Intrinsics.areEqual(this.title, teenBlockItem.title) && Intrinsics.areEqual(this.albums, teenBlockItem.albums);
    }

    public int hashCode() {
        String str = this.blockId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TeenAlbumInfo> list = this.albums;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenBlockItem(blockId=");
        sb.append(this.blockId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", albums=");
        sb.append(this.albums);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TeenAlbumInfo> getAlbums() {
        return this.albums;
    }

    public final String getBlockId() {
        return this.blockId;
    }

    public final String getTitle() {
        return this.title;
    }

    public TeenBlockItem() {
        this("", "", new ArrayList());
    }

    public TeenBlockItem(String str, String str2, List<TeenAlbumInfo> list) {
        this.blockId = str;
        this.title = str2;
        this.albums = list;
    }
}
