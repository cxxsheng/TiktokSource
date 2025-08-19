package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shoottogether;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShootTogetherState extends C05I4 {
    public final ShootTogetherContent content;
    public final Message msg;

    public final ShootTogetherContent component1$im_douyin_only_impl_release() {
        return this.content;
    }

    public final Message component2$im_douyin_only_impl_release() {
        return this.msg;
    }

    public final ShootTogetherState copy(ShootTogetherContent shootTogetherContent, Message message) {
        return new ShootTogetherState(shootTogetherContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShootTogetherState)) {
            return false;
        }
        ShootTogetherState shootTogetherState = (ShootTogetherState) obj;
        return Intrinsics.areEqual(this.content, shootTogetherState.content) && Intrinsics.areEqual(this.msg, shootTogetherState.msg);
    }

    public int hashCode() {
        ShootTogetherContent shootTogetherContent = this.content;
        int iHashCode = (shootTogetherContent == null ? 0 : shootTogetherContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShootTogetherContent getContent$im_douyin_only_impl_release() {
        return this.content;
    }

    public final Message getMsg$im_douyin_only_impl_release() {
        return this.msg;
    }

    public ShootTogetherState() {
        this(null, null);
    }

    public ShootTogetherState(ShootTogetherContent shootTogetherContent, Message message) {
        this.content = shootTogetherContent;
        this.msg = message;
    }
}
