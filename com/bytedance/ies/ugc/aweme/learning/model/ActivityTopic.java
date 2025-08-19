package com.bytedance.ies.ugc.aweme.learning.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ActivityTopic {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActivityTopic[] $VALUES;
    public static final ActivityTopic TOPIC_ENTER_LEARN_TAB;
    public static final ActivityTopic TOPIC_LEARN_TAB_ITEM;
    public final String topic;

    public static EnumEntries<ActivityTopic> getEntries() {
        return $ENTRIES;
    }

    public final String getTopic() {
        return this.topic;
    }

    public static ActivityTopic[] values() {
        return (ActivityTopic[]) $VALUES.clone();
    }

    static {
        ActivityTopic activityTopic = new ActivityTopic("TOPIC_ENTER_LEARN_TAB", 0, "enter_learn_tab");
        TOPIC_ENTER_LEARN_TAB = activityTopic;
        ActivityTopic activityTopic2 = new ActivityTopic("TOPIC_LEARN_TAB_ITEM", 1, "learn_tab_item");
        TOPIC_LEARN_TAB_ITEM = activityTopic2;
        ActivityTopic[] activityTopicArr = {activityTopic, activityTopic2};
        $VALUES = activityTopicArr;
        $ENTRIES = EnumEntriesKt.enumEntries(activityTopicArr);
    }

    public static ActivityTopic valueOf(String str) {
        return (ActivityTopic) Enum.valueOf(ActivityTopic.class, str);
    }

    public ActivityTopic(String str, int i, String str2) {
        this.topic = str2;
    }
}
