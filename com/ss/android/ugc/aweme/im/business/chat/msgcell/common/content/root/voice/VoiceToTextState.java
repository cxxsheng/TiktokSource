package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice;

import X.C05I4;
import android.graphics.drawable.Drawable;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VoiceToTextState extends C05I4 {
    public final Integer bgRes;
    public final boolean hideAnim;
    public final Drawable ivDrawable;
    public final Message msg;

    public final VoiceToTextState copy(Message message, boolean z, Integer num, Drawable drawable) {
        return new VoiceToTextState(message, z, num, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceToTextState)) {
            return false;
        }
        VoiceToTextState voiceToTextState = (VoiceToTextState) obj;
        return Intrinsics.areEqual(this.msg, voiceToTextState.msg) && this.hideAnim == voiceToTextState.hideAnim && Intrinsics.areEqual(this.bgRes, voiceToTextState.bgRes) && Intrinsics.areEqual(this.ivDrawable, voiceToTextState.ivDrawable);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (((message == null ? 0 : message.hashCode()) * 31) + (this.hideAnim ? 1231 : 1237)) * 31;
        Integer num = this.bgRes;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Drawable drawable = this.ivDrawable;
        return iHashCode2 + (drawable != null ? drawable.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceToTextState(msg=");
        sb.append(this.msg);
        sb.append(", hideAnim=");
        sb.append(this.hideAnim);
        sb.append(", bgRes=");
        sb.append(this.bgRes);
        sb.append(", ivDrawable=");
        sb.append(this.ivDrawable);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getBgRes() {
        return this.bgRes;
    }

    public final boolean getHideAnim() {
        return this.hideAnim;
    }

    public final Drawable getIvDrawable() {
        return this.ivDrawable;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public VoiceToTextState() {
        this(null, false, null, null);
    }

    public VoiceToTextState(Message message, boolean z, Integer num, Drawable drawable) {
        this.msg = message;
        this.hideAnim = z;
        this.bgRes = num;
        this.ivDrawable = drawable;
    }
}
