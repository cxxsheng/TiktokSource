package com.ss.android.ugc.aweme.topic.container.card.data;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class TopicVideoCardStruct implements Serializable {

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("aweme_list")
    public List<Aweme> awemeList;

    @SerializedName("comment_list")
    public List<Comment> commentList;

    @SerializedName("ecom_goods_list")
    public List<SearchAggregateCommodity> ecomGoodsList;

    @SerializedName("feedback")
    public Feedback feedback;

    @SerializedName("like_list")
    public List<? extends User> likeList;

    @SerializedName("music_info_list")
    public List<? extends SearchMusic> musicInfoList;

    @SerializedName("provider_doc_id_str")
    public String providerDocIdStr;

    @SerializedName("send_back")
    public String sendBack;

    @SerializedName("show_tab")
    public Object showTab;

    @SerializedName("tab")
    public String tab;

    @SerializedName("card_type")
    public int cardType = -1;

    @SerializedName("doc_type")
    public int docType = -1;

    @SerializedName("provider_doc_id")
    public long providerDocId = -1;

    @SerializedName("type")
    public int type = -1;

    @SerializedName("card_style_type")
    public int cardStyleType = -1;

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final int getCardStyleType() {
        return this.cardStyleType;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final List<Comment> getCommentList() {
        return this.commentList;
    }

    public final int getDocType() {
        return this.docType;
    }

    public final List<SearchAggregateCommodity> getEcomGoodsList() {
        return this.ecomGoodsList;
    }

    public final Feedback getFeedback() {
        return this.feedback;
    }

    public final List<User> getLikeList() {
        return this.likeList;
    }

    public final List<SearchMusic> getMusicInfoList() {
        return this.musicInfoList;
    }

    public final long getProviderDocId() {
        return this.providerDocId;
    }

    public final String getProviderDocIdStr() {
        return this.providerDocIdStr;
    }

    public final String getSendBack() {
        return this.sendBack;
    }

    public final Object getShowTab() {
        return this.showTab;
    }

    public final String getTab() {
        return this.tab;
    }

    public final int getType() {
        return this.type;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setAwemeList(List<Aweme> list) {
        this.awemeList = list;
    }

    public final void setCardStyleType(int i) {
        this.cardStyleType = i;
    }

    public final void setCardType(int i) {
        this.cardType = i;
    }

    public final void setCommentList(List<Comment> list) {
        this.commentList = list;
    }

    public final void setDocType(int i) {
        this.docType = i;
    }

    public final void setEcomGoodsList(List<SearchAggregateCommodity> list) {
        this.ecomGoodsList = list;
    }

    public final void setFeedback(Feedback feedback) {
        this.feedback = feedback;
    }

    public final void setLikeList(List<? extends User> list) {
        this.likeList = list;
    }

    public final void setMusicInfoList(List<? extends SearchMusic> list) {
        this.musicInfoList = list;
    }

    public final void setProviderDocId(long j) {
        this.providerDocId = j;
    }

    public final void setProviderDocIdStr(String str) {
        this.providerDocIdStr = str;
    }

    public final void setSendBack(String str) {
        this.sendBack = str;
    }

    public final void setShowTab(Object obj) {
        this.showTab = obj;
    }

    public final void setTab(String str) {
        this.tab = str;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
