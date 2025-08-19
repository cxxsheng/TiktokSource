package com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic;

import X.C05I4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.format.model.TopicCardStyle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TopicBgState extends C05I4 {
    public final String bgUrlDark;
    public final String bgUrlLight;
    public final TopicCardStyle style;

    public final TopicBgState copy(TopicCardStyle style, String str, String str2) {
        Intrinsics.checkNotNullParameter(style, "style");
        return new TopicBgState(style, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopicBgState)) {
            return false;
        }
        TopicBgState topicBgState = (TopicBgState) obj;
        return this.style == topicBgState.style && Intrinsics.areEqual(this.bgUrlLight, topicBgState.bgUrlLight) && Intrinsics.areEqual(this.bgUrlDark, topicBgState.bgUrlDark);
    }

    public int hashCode() {
        int iHashCode = this.style.hashCode() * 31;
        String str = this.bgUrlLight;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bgUrlDark;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopicBgState(style=");
        sb.append(this.style);
        sb.append(", bgUrlLight=");
        sb.append(this.bgUrlLight);
        sb.append(", bgUrlDark=");
        sb.append(this.bgUrlDark);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBgUrlDark() {
        return this.bgUrlDark;
    }

    public final String getBgUrlLight() {
        return this.bgUrlLight;
    }

    public final TopicCardStyle getStyle() {
        return this.style;
    }

    public TopicBgState() {
        this(TopicCardStyle.DEFAULT, null, null);
    }

    public TopicBgState(TopicCardStyle style, String str, String str2) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.style = style;
        this.bgUrlLight = str;
        this.bgUrlDark = str2;
    }
}
