package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VoiceUnreadCellState extends C05I4 {
    public final AudioContent content;
    public final boolean show;

    public final VoiceUnreadCellState copy(boolean z, AudioContent audioContent) {
        return new VoiceUnreadCellState(z, audioContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceUnreadCellState)) {
            return false;
        }
        VoiceUnreadCellState voiceUnreadCellState = (VoiceUnreadCellState) obj;
        return this.show == voiceUnreadCellState.show && Intrinsics.areEqual(this.content, voiceUnreadCellState.content);
    }

    public int hashCode() {
        int i = (this.show ? 1231 : 1237) * 31;
        AudioContent audioContent = this.content;
        return i + (audioContent == null ? 0 : audioContent.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceUnreadCellState(show=");
        sb.append(this.show);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AudioContent getContent() {
        return this.content;
    }

    public final boolean getShow() {
        return this.show;
    }

    public VoiceUnreadCellState() {
        this(false, null);
    }

    public VoiceUnreadCellState(boolean z, AudioContent audioContent) {
        this.show = z;
        this.content = audioContent;
    }
}
