package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopCommitIMResponse extends CommerceBaseResponse {

    @SerializedName("msg_content")
    public final String content;

    @SerializedName("msg_type")
    public final String msgType;

    public final ShopCommitIMResponse copy(String str, String str2) {
        return new ShopCommitIMResponse(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShopCommitIMResponse)) {
            return false;
        }
        ShopCommitIMResponse shopCommitIMResponse = (ShopCommitIMResponse) obj;
        return Intrinsics.areEqual(this.content, shopCommitIMResponse.content) && Intrinsics.areEqual(this.msgType, shopCommitIMResponse.msgType);
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.msgType;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopCommitIMResponse(content=");
        sb.append(this.content);
        sb.append(", msgType=");
        sb.append(this.msgType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getMsgType() {
        return this.msgType;
    }

    public ShopCommitIMResponse() {
        this(null, null);
    }

    public ShopCommitIMResponse(String str, String str2) {
        this.content = str;
        this.msgType = str2;
    }
}
