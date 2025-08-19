package com.ss.android.ugc.aweme.im.format.chatroom.single.aitopic;

import X.C1704950uMM;
import X.C1705680uNX;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.format.model.TopicCardStyle;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FormatTopicContent extends BaseContent {
    public static final C1704950uMM Companion = new Object() { // from class: X.0uMM
    };

    @SerializedName("dark_bg_image_url")
    public String darkBgUrl;

    @SerializedName("light_bg_image_url")
    public String lightBgUrl;

    @SerializedName("topic_card_style")
    public TopicCardStyle topicCardStyle = TopicCardStyle.NORMAL;

    @SerializedName("topic_query")
    public List<C1705680uNX> topicItemList;

    @SerializedName("topic_title")
    public String topicTitle;

    public final String getDarkBgUrl() {
        return this.darkBgUrl;
    }

    public final String getLightBgUrl() {
        return this.lightBgUrl;
    }

    public final TopicCardStyle getTopicCardStyle() {
        return this.topicCardStyle;
    }

    public final List<C1705680uNX> getTopicItemList() {
        return this.topicItemList;
    }

    public final String getTopicTitle() {
        return this.topicTitle;
    }

    public final void setDarkBgUrl(String str) {
        this.darkBgUrl = str;
    }

    public final void setLightBgUrl(String str) {
        this.lightBgUrl = str;
    }

    public final void setTopicItemList(List<C1705680uNX> list) {
        this.topicItemList = list;
    }

    public final void setTopicTitle(String str) {
        this.topicTitle = str;
    }

    public final void setTopicCardStyle(TopicCardStyle topicCardStyle) {
        Intrinsics.checkNotNullParameter(topicCardStyle, "<set-?>");
        this.topicCardStyle = topicCardStyle;
    }
}
