package com.ss.android.ugc.aweme.services.publish;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TopicListData {
    public final List<TopicData> topicList;

    public final TopicListData copy(List<TopicData> list) {
        return new TopicListData(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TopicListData) && Intrinsics.areEqual(this.topicList, ((TopicListData) obj).topicList);
    }

    public int hashCode() {
        List<TopicData> list = this.topicList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopicListData(topicList=");
        sb.append(this.topicList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TopicData> getTopicList() {
        return this.topicList;
    }

    public TopicListData() {
        this(null);
    }

    public TopicListData(List<TopicData> list) {
        this.topicList = list;
    }
}
