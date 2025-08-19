package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.dressbubble;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SelfDressUpState extends C05I4 {
    public final Integer commonBgRes;
    public final BaseContent content;
    public final Message message;
    public final boolean show;
    public final Integer wallPaperBgRes;

    public final SelfDressUpState copy(Message message, BaseContent baseContent, Integer num, Integer num2, boolean z) {
        return new SelfDressUpState(message, baseContent, num, num2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelfDressUpState)) {
            return false;
        }
        SelfDressUpState selfDressUpState = (SelfDressUpState) obj;
        return Intrinsics.areEqual(this.message, selfDressUpState.message) && Intrinsics.areEqual(this.content, selfDressUpState.content) && Intrinsics.areEqual(this.wallPaperBgRes, selfDressUpState.wallPaperBgRes) && Intrinsics.areEqual(this.commonBgRes, selfDressUpState.commonBgRes) && this.show == selfDressUpState.show;
    }

    public int hashCode() {
        Message message = this.message;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        BaseContent baseContent = this.content;
        int iHashCode2 = (iHashCode + (baseContent == null ? 0 : baseContent.hashCode())) * 31;
        Integer num = this.wallPaperBgRes;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.commonBgRes;
        return ((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.show ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelfDressUpState(message=");
        sb.append(this.message);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", wallPaperBgRes=");
        sb.append(this.wallPaperBgRes);
        sb.append(", commonBgRes=");
        sb.append(this.commonBgRes);
        sb.append(", show=");
        sb.append(this.show);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCommonBgRes() {
        return this.commonBgRes;
    }

    public final BaseContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final Integer getWallPaperBgRes() {
        return this.wallPaperBgRes;
    }

    public SelfDressUpState() {
        this(null, null, null, null, false);
    }

    public SelfDressUpState(Message message, BaseContent baseContent, Integer num, Integer num2, boolean z) {
        this.message = message;
        this.content = baseContent;
        this.wallPaperBgRes = num;
        this.commonBgRes = num2;
        this.show = z;
    }
}
