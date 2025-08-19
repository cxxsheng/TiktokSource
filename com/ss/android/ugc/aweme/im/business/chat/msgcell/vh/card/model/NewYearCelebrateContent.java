package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model;

import X.C1716310ueg;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes29.dex */
public final class NewYearCelebrateContent extends BaseContent {
    public static final C1716310ueg Companion = new Object() { // from class: X.0ueg
    };

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("sub_title")
    public String subTitle = "";

    @SerializedName("wishes")
    public List<String> wishes = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("decor_url")
    public String avaDecorUrl = "";

    @SerializedName("reply_btn_url")
    public String replyBtnUrl = "";

    @SerializedName("redpacket_btn_url")
    public String redPacketBtnUrl = "";

    @SerializedName("reply_btn_text")
    public String replyBtnText = "";

    @SerializedName("redpacket_btn_text")
    public String redPacketBtnText = "";

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        return "[祝福卡片]";
    }

    public final String getAvaDecorUrl() {
        return this.avaDecorUrl;
    }

    public final String getRedPacketBtnText() {
        return this.redPacketBtnText;
    }

    public final String getRedPacketBtnUrl() {
        return this.redPacketBtnUrl;
    }

    public final String getReplyBtnText() {
        return this.replyBtnText;
    }

    public final String getReplyBtnUrl() {
        return this.replyBtnUrl;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<String> getWishes() {
        return this.wishes;
    }

    public final void setAvaDecorUrl(String str) {
        this.avaDecorUrl = str;
    }

    public final void setRedPacketBtnText(String str) {
        this.redPacketBtnText = str;
    }

    public final void setRedPacketBtnUrl(String str) {
        this.redPacketBtnUrl = str;
    }

    public final void setReplyBtnText(String str) {
        this.replyBtnText = str;
    }

    public final void setReplyBtnUrl(String str) {
        this.replyBtnUrl = str;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setWishes(List<String> list) {
        this.wishes = list;
    }
}
