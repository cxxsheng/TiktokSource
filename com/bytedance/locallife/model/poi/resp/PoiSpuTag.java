package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiSpuTag implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("tag_type")
    public final Integer tagType;

    public final PoiSpuTag copy(Integer num, String str) {
        return new PoiSpuTag(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuTag)) {
            return false;
        }
        PoiSpuTag poiSpuTag = (PoiSpuTag) obj;
        return Intrinsics.areEqual(this.tagType, poiSpuTag.tagType) && Intrinsics.areEqual(this.content, poiSpuTag.content);
    }

    public int hashCode() {
        Integer num = this.tagType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.content;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSpuTag(tagType=");
        sb.append(this.tagType);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getTagType() {
        return this.tagType;
    }

    public PoiSpuTag() {
        this(null, null);
    }

    public PoiSpuTag(Integer num, String str) {
        this.tagType = num;
        this.content = str;
    }
}
