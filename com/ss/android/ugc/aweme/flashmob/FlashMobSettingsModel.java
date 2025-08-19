package com.ss.android.ugc.aweme.flashmob;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes50.dex */
public final class FlashMobSettingsModel {

    @SerializedName("create_icon_url")
    public final String createIconUrl;

    @SerializedName("join_icon_url")
    public final String joinIconUrl;

    @SerializedName("name")
    public final String name = "挑战";

    @SerializedName("join_desc")
    public final String joinDesc = "加入挑战";

    @SerializedName("create_flash_mob")
    public final String createFlashMob = "发起新挑战";

    @SerializedName("flash_mob_title_hint")
    public final String flashMobTitleHint = "写下你发起的挑战";

    @SerializedName("default_random_topics")
    public final ArrayList<String> randomTopics = CollectionsKt__CollectionsKt.arrayListOf("晒出相册里最新一张照片", "说一件今天让你开心的事", "比比今天谁的宠物最粘人", "晒出最近拍的一个视频", "晒出你的今日穿搭", "发一张喝醉的照片", "你今天穿了什么鞋子", "说一件今天让你生气的事", "给此时此刻离你最近的人拍个照");

    public final String getCreateFlashMob() {
        return this.createFlashMob;
    }

    public final String getCreateIconUrl() {
        return this.createIconUrl;
    }

    public final String getFlashMobTitleHint() {
        return this.flashMobTitleHint;
    }

    public final String getJoinDesc() {
        return this.joinDesc;
    }

    public final String getJoinIconUrl() {
        return this.joinIconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final ArrayList<String> getRandomTopics() {
        return this.randomTopics;
    }
}
