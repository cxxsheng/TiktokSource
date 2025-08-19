package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class LifeCardDanmakuStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("id")
    public final String id;

    @SerializedName("type")
    public final Integer type;

    public final LifeCardDanmakuStruct copy(String str, String str2, UrlModel urlModel, Integer num) {
        return new LifeCardDanmakuStruct(str, str2, urlModel, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeCardDanmakuStruct)) {
            return false;
        }
        LifeCardDanmakuStruct lifeCardDanmakuStruct = (LifeCardDanmakuStruct) obj;
        return Intrinsics.areEqual(this.id, lifeCardDanmakuStruct.id) && Intrinsics.areEqual(this.content, lifeCardDanmakuStruct.content) && Intrinsics.areEqual(this.icon, lifeCardDanmakuStruct.icon) && Intrinsics.areEqual(this.type, lifeCardDanmakuStruct.type);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.icon;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.type;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeCardDanmakuStruct(id=");
        sb.append(this.id);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getType() {
        return this.type;
    }

    public LifeCardDanmakuStruct() {
        this(null, null, null, null);
    }

    public LifeCardDanmakuStruct(String str, String str2, UrlModel urlModel, Integer num) {
        this.id = str;
        this.content = str2;
        this.icon = urlModel;
        this.type = num;
    }
}
