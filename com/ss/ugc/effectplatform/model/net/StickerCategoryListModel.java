package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class StickerCategoryListModel implements Serializable {
    public StickerUrlStruct icon_url;
    public Long id;
    public String name;
    public Boolean use_recommend;

    public final StickerCategoryListModel copy(Long l, String str, StickerUrlStruct stickerUrlStruct, Boolean bool) {
        return new StickerCategoryListModel(l, str, stickerUrlStruct, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StickerCategoryListModel)) {
            return false;
        }
        StickerCategoryListModel stickerCategoryListModel = (StickerCategoryListModel) obj;
        return Intrinsics.areEqual(this.id, stickerCategoryListModel.id) && Intrinsics.areEqual(this.name, stickerCategoryListModel.name) && Intrinsics.areEqual(this.icon_url, stickerCategoryListModel.icon_url) && Intrinsics.areEqual(this.use_recommend, stickerCategoryListModel.use_recommend);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        StickerUrlStruct stickerUrlStruct = this.icon_url;
        int iHashCode3 = (iHashCode2 + (stickerUrlStruct == null ? 0 : stickerUrlStruct.hashCode())) * 31;
        Boolean bool = this.use_recommend;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerCategoryListModel(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append((Object) this.name);
        sb.append(", icon_url=");
        sb.append(this.icon_url);
        sb.append(", use_recommend=");
        sb.append(this.use_recommend);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final StickerUrlStruct getIcon_url() {
        return this.icon_url;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getUse_recommend() {
        return this.use_recommend;
    }

    public StickerCategoryListModel() {
        this(null, null, null, null);
    }

    public final void setIcon_url(StickerUrlStruct stickerUrlStruct) {
        this.icon_url = stickerUrlStruct;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setUse_recommend(Boolean bool) {
        this.use_recommend = bool;
    }

    public StickerCategoryListModel(Long l, String str, StickerUrlStruct stickerUrlStruct, Boolean bool) {
        this.id = l;
        this.name = str;
        this.icon_url = stickerUrlStruct;
        this.use_recommend = bool;
    }
}
