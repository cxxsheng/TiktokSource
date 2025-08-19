package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class Block implements Serializable {

    @SerializedName("banner_list")
    public final List<Banner> bannerList;

    @SerializedName("block_type")
    public final int blockType;

    @SerializedName("text")
    public final String text;

    public final Block copy(int i, String str, List<Banner> list) {
        return new Block(i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Block)) {
            return false;
        }
        Block block = (Block) obj;
        return this.blockType == block.blockType && Intrinsics.areEqual(this.text, block.text) && Intrinsics.areEqual(this.bannerList, block.bannerList);
    }

    public int hashCode() {
        int i = this.blockType * 31;
        String str = this.text;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<Banner> list = this.bannerList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Block(blockType=");
        sb.append(this.blockType);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", bannerList=");
        sb.append(this.bannerList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Banner> getBannerList() {
        return this.bannerList;
    }

    public final int getBlockType() {
        return this.blockType;
    }

    public final String getText() {
        return this.text;
    }

    public Block() {
        this(0, null, null);
    }

    public Block(int i, String str, List<Banner> list) {
        this.blockType = i;
        this.text = str;
        this.bannerList = list;
    }
}
