package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.petfansredpacket;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PetFansRedPacketContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class PetFansRedPacketState extends C05I4 {
    public final PetFansRedPacketContent content;
    public final Message msg;

    public final PetFansRedPacketContent component1$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message component2$aweme_fund_impl_release() {
        return this.msg;
    }

    public final PetFansRedPacketState copy(PetFansRedPacketContent petFansRedPacketContent, Message message) {
        return new PetFansRedPacketState(petFansRedPacketContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PetFansRedPacketState)) {
            return false;
        }
        PetFansRedPacketState petFansRedPacketState = (PetFansRedPacketState) obj;
        return Intrinsics.areEqual(this.content, petFansRedPacketState.content) && Intrinsics.areEqual(this.msg, petFansRedPacketState.msg);
    }

    public int hashCode() {
        PetFansRedPacketContent petFansRedPacketContent = this.content;
        int iHashCode = (petFansRedPacketContent == null ? 0 : petFansRedPacketContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PetFansRedPacketState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PetFansRedPacketContent getContent$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message getMsg$aweme_fund_impl_release() {
        return this.msg;
    }

    public PetFansRedPacketState() {
        this(null, null);
    }

    public PetFansRedPacketState(PetFansRedPacketContent petFansRedPacketContent, Message message) {
        this.content = petFansRedPacketContent;
        this.msg = message;
    }
}
