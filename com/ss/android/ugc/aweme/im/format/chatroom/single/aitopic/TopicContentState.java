package com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic;

import X.C05I4;
import X.C1705680uNX;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.format.model.TopicCardStyle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TopicContentState extends C05I4 {
    public final Message curMsg;
    public final TopicCardStyle style;
    public final String title;
    public final List<C1705680uNX> topics;

    public final TopicContentState copy(String str, List<C1705680uNX> topics, Message message, TopicCardStyle style) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        Intrinsics.checkNotNullParameter(style, "style");
        return new TopicContentState(str, topics, message, style);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopicContentState)) {
            return false;
        }
        TopicContentState topicContentState = (TopicContentState) obj;
        return Intrinsics.areEqual(this.title, topicContentState.title) && Intrinsics.areEqual(this.topics, topicContentState.topics) && Intrinsics.areEqual(this.curMsg, topicContentState.curMsg) && this.style == topicContentState.style;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.topics.hashCode()) * 31;
        Message message = this.curMsg;
        return ((iHashCode + (message != null ? message.hashCode() : 0)) * 31) + this.style.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopicContentState(title=");
        sb.append(this.title);
        sb.append(", topics=");
        sb.append(this.topics);
        sb.append(", curMsg=");
        sb.append(this.curMsg);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getCurMsg() {
        return this.curMsg;
    }

    public final TopicCardStyle getStyle() {
        return this.style;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<C1705680uNX> getTopics() {
        return this.topics;
    }

    public TopicContentState() {
        this(null, CollectionsKt__CollectionsKt.emptyList(), null, TopicCardStyle.DEFAULT);
    }

    public TopicContentState(String str, List<C1705680uNX> topics, Message message, TopicCardStyle style) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        Intrinsics.checkNotNullParameter(style, "style");
        this.title = str;
        this.topics = topics;
        this.curMsg = message;
        this.style = style;
    }
}
