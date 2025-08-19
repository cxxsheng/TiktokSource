package com.ss.android.ugc.aweme.emoji.aiemoji.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIEmojiResponse extends BaseResponse {

    @SerializedName("render_status")
    public final Integer a;

    @SerializedName("stickers")
    public final Map<String, Emoji> b;

    @SerializedName("icon")
    public final UrlModel c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIEmojiResponse)) {
            return false;
        }
        AIEmojiResponse aIEmojiResponse = (AIEmojiResponse) obj;
        return Intrinsics.areEqual(this.a, aIEmojiResponse.a) && Intrinsics.areEqual(this.b, aIEmojiResponse.b) && Intrinsics.areEqual(this.c, aIEmojiResponse.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map<String, Emoji> map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        UrlModel urlModel = this.c;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIEmojiResponse(renderStatus=");
        sb.append(this.a);
        sb.append(", stickers=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LJJLIIIJLJLI() {
        return this.a;
    }

    public final Map<String, Emoji> LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public AIEmojiResponse(Integer num, Map<String, Emoji> map, UrlModel urlModel) {
        this.a = num;
        this.b = map;
        this.c = urlModel;
    }
}
