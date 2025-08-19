package com.bytedance.android.livesdkapi.message.minigame;

import android.text.Spannable;
import com.bytedance.android.livesdkapi.minigame.IMessage;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveMessage implements IMessage, Serializable {
    public String button;
    public Spannable spannable;
    public int subtype;
    public MiniGameMessageType type;

    public final LiveMessage copy(MiniGameMessageType type, Spannable spannable, int i, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new LiveMessage(type, spannable, i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveMessage)) {
            return false;
        }
        LiveMessage liveMessage = (LiveMessage) obj;
        return this.type == liveMessage.type && Intrinsics.areEqual(this.spannable, liveMessage.spannable) && this.subtype == liveMessage.subtype && Intrinsics.areEqual(this.button, liveMessage.button);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        Spannable spannable = this.spannable;
        int iHashCode2 = (((iHashCode + (spannable == null ? 0 : spannable.hashCode())) * 31) + this.subtype) * 31;
        String str = this.button;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveMessage(type=");
        sb.append(this.type);
        sb.append(", spannable=");
        sb.append((Object) this.spannable);
        sb.append(", subtype=");
        sb.append(this.subtype);
        sb.append(", button=");
        sb.append(this.button);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getButton() {
        return this.button;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IMessage
    public String getButtonText() {
        return this.button;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IMessage
    public Spannable getMessageSpannable() {
        return this.spannable;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IMessage
    public int getMessageSubType() {
        return this.subtype;
    }

    public final Spannable getSpannable() {
        return this.spannable;
    }

    public final int getSubtype() {
        return this.subtype;
    }

    public final MiniGameMessageType getType() {
        return this.type;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IMessage
    public int getMessageType() {
        return this.type.getCode();
    }

    public final void setButton(String str) {
        this.button = str;
    }

    public final void setSpannable(Spannable spannable) {
        this.spannable = spannable;
    }

    public final void setSubtype(int i) {
        this.subtype = i;
    }

    public final void setType(MiniGameMessageType miniGameMessageType) {
        Intrinsics.checkNotNullParameter(miniGameMessageType, "<set-?>");
        this.type = miniGameMessageType;
    }

    public LiveMessage(MiniGameMessageType type, Spannable spannable, int i, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.spannable = spannable;
        this.subtype = i;
        this.button = str;
    }
}
