package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiTradeGoodsLifeCommentAnchorSuffix implements Serializable {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("priority")
    public final int priority;

    @SerializedName("style")
    public final int style;

    @SerializedName("type")
    public final int type;

    public final PoiTradeGoodsLifeCommentAnchorSuffix copy(String str, int i, int i2, int i3) {
        return new PoiTradeGoodsLifeCommentAnchorSuffix(str, i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTradeGoodsLifeCommentAnchorSuffix)) {
            return false;
        }
        PoiTradeGoodsLifeCommentAnchorSuffix poiTradeGoodsLifeCommentAnchorSuffix = (PoiTradeGoodsLifeCommentAnchorSuffix) obj;
        return Intrinsics.areEqual(this.content, poiTradeGoodsLifeCommentAnchorSuffix.content) && this.type == poiTradeGoodsLifeCommentAnchorSuffix.type && this.style == poiTradeGoodsLifeCommentAnchorSuffix.style && this.priority == poiTradeGoodsLifeCommentAnchorSuffix.priority;
    }

    public int hashCode() {
        String str = this.content;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.type) * 31) + this.style) * 31) + this.priority;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiTradeGoodsLifeCommentAnchorSuffix(content=");
        sb.append(this.content);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getStyle() {
        return this.style;
    }

    public final int getType() {
        return this.type;
    }

    public PoiTradeGoodsLifeCommentAnchorSuffix() {
        this(null, 0, 0, 0);
    }

    public PoiTradeGoodsLifeCommentAnchorSuffix(String str, int i, int i2, int i3) {
        this.content = str;
        this.type = i;
        this.style = i2;
        this.priority = i3;
    }
}
