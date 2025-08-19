package com.ss.android.ugc.aweme.emoji.smallemoji.online.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class OnlineSmallEmojiResponse extends BaseResponse {

    @SerializedName("android_emoji_resource")
    public final OnlineSmallEmojiRes a;

    @SerializedName("android_emoji_status")
    public final int b;

    @SerializedName("ios_emoji_resource")
    public final OnlineSmallEmojiRes c;

    @SerializedName("ios_emoji_status")
    public final int d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnlineSmallEmojiResponse)) {
            return false;
        }
        OnlineSmallEmojiResponse onlineSmallEmojiResponse = (OnlineSmallEmojiResponse) obj;
        return Intrinsics.areEqual(this.a, onlineSmallEmojiResponse.a) && this.b == onlineSmallEmojiResponse.b && Intrinsics.areEqual(this.c, onlineSmallEmojiResponse.c) && this.d == onlineSmallEmojiResponse.d;
    }

    public final int hashCode() {
        OnlineSmallEmojiRes onlineSmallEmojiRes = this.a;
        int iHashCode = (((onlineSmallEmojiRes == null ? 0 : onlineSmallEmojiRes.hashCode()) * 31) + this.b) * 31;
        OnlineSmallEmojiRes onlineSmallEmojiRes2 = this.c;
        return ((iHashCode + (onlineSmallEmojiRes2 != null ? onlineSmallEmojiRes2.hashCode() : 0)) * 31) + this.d;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnlineSmallEmojiResponse(resources=");
        sb.append(this.a);
        sb.append(", emojiStatus=");
        sb.append(this.b);
        sb.append(", iosResources=");
        sb.append(this.c);
        sb.append(", iosEmojiStatus=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LJJLIIIJLJLI() {
        return this.b;
    }

    public final OnlineSmallEmojiRes LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public OnlineSmallEmojiResponse(OnlineSmallEmojiRes onlineSmallEmojiRes, int i, OnlineSmallEmojiRes onlineSmallEmojiRes2, int i2) {
        this.a = onlineSmallEmojiRes;
        this.b = i;
        this.c = onlineSmallEmojiRes2;
        this.d = i2;
    }
}
