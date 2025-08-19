package com.ss.android.ugc.aweme.emoji.aiemoji.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIEmojiAddResponse extends BaseResponse {

    @SerializedName("create_status_code")
    public final Integer a;

    @SerializedName("resource")
    public final Resources b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIEmojiAddResponse)) {
            return false;
        }
        AIEmojiAddResponse aIEmojiAddResponse = (AIEmojiAddResponse) obj;
        return Intrinsics.areEqual(this.a, aIEmojiAddResponse.a) && Intrinsics.areEqual(this.b, aIEmojiAddResponse.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Resources resources = this.b;
        return iHashCode + (resources != null ? resources.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIEmojiAddResponse(createStatus=");
        sb.append(this.a);
        sb.append(", resource=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LJJLIIIJLJLI() {
        return this.a;
    }

    public final Resources LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public AIEmojiAddResponse() {
        this(-1, null);
    }

    public AIEmojiAddResponse(Integer num, Resources resources) {
        this.a = num;
        this.b = resources;
    }
}
