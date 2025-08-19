package com.ss.android.ugc.aweme.teen.base.model;

import X.C1307230k0s;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class GeneralCard {

    @SerializedName("album_card")
    public final TeenAlbumCard albumCard;

    @SerializedName("card_id")
    public final String cardId;

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("guide_card")
    public final C1307230k0s guideCard;

    @SerializedName("ip_album_card")
    public final TeenIPAlbumCard ipAlbumCard;
    public LogPbBean logPb;

    @SerializedName("search_attached_info")
    public final String searchAttachedInfo;

    @SerializedName("user_card")
    public final TeenUserCard userCard;

    @SerializedName("user_large_card")
    public final TeenUserLargeCard userLargeCard;

    @SerializedName("video_card")
    public final TeenVideoCard videoCard;

    @SerializedName("wiki_card")
    public final TeenWikiCard wikiCard;

    public final GeneralCard copy(int i, String str, TeenVideoCard teenVideoCard, TeenAlbumCard teenAlbumCard, TeenWikiCard teenWikiCard, TeenUserCard teenUserCard, TeenUserLargeCard teenUserLargeCard, C1307230k0s c1307230k0s, TeenIPAlbumCard teenIPAlbumCard, String str2, LogPbBean logPbBean) {
        return new GeneralCard(i, str, teenVideoCard, teenAlbumCard, teenWikiCard, teenUserCard, teenUserLargeCard, c1307230k0s, teenIPAlbumCard, str2, logPbBean);
    }

    public int hashCode() {
        int i = this.cardType * 31;
        String str = this.cardId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        TeenVideoCard teenVideoCard = this.videoCard;
        int iHashCode2 = (iHashCode + (teenVideoCard == null ? 0 : teenVideoCard.hashCode())) * 31;
        TeenAlbumCard teenAlbumCard = this.albumCard;
        int iHashCode3 = (iHashCode2 + (teenAlbumCard == null ? 0 : teenAlbumCard.hashCode())) * 31;
        TeenWikiCard teenWikiCard = this.wikiCard;
        int iHashCode4 = (iHashCode3 + (teenWikiCard == null ? 0 : teenWikiCard.hashCode())) * 31;
        TeenUserCard teenUserCard = this.userCard;
        int iHashCode5 = (iHashCode4 + (teenUserCard == null ? 0 : teenUserCard.hashCode())) * 31;
        TeenUserLargeCard teenUserLargeCard = this.userLargeCard;
        int iHashCode6 = (iHashCode5 + (teenUserLargeCard == null ? 0 : teenUserLargeCard.hashCode())) * 31;
        C1307230k0s c1307230k0s = this.guideCard;
        int iHashCode7 = (iHashCode6 + (c1307230k0s == null ? 0 : c1307230k0s.hashCode())) * 31;
        TeenIPAlbumCard teenIPAlbumCard = this.ipAlbumCard;
        int iHashCode8 = (iHashCode7 + (teenIPAlbumCard == null ? 0 : teenIPAlbumCard.hashCode())) * 31;
        String str2 = this.searchAttachedInfo;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LogPbBean logPbBean = this.logPb;
        return iHashCode9 + (logPbBean != null ? logPbBean.hashCode() : 0);
    }

    public String toString() {
        return "GeneralCard(cardType=" + this.cardType + ", cardId=" + this.cardId + ", videoCard=" + this.videoCard + ", albumCard=" + this.albumCard + ", wikiCard=" + this.wikiCard + ", userCard=" + this.userCard + ", userLargeCard=" + this.userLargeCard + ", guideCard=" + this.guideCard + ", ipAlbumCard=" + this.ipAlbumCard + ", searchAttachedInfo=" + this.searchAttachedInfo + ", logPb=" + this.logPb + ')';
    }

    public final TeenAlbumCard getAlbumCard() {
        return this.albumCard;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final C1307230k0s getGuideCard() {
        return this.guideCard;
    }

    public final TeenIPAlbumCard getIpAlbumCard() {
        return this.ipAlbumCard;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final String getSearchAttachedInfo() {
        return this.searchAttachedInfo;
    }

    public final TeenUserCard getUserCard() {
        return this.userCard;
    }

    public final TeenUserLargeCard getUserLargeCard() {
        return this.userLargeCard;
    }

    public final TeenVideoCard getVideoCard() {
        return this.videoCard;
    }

    public final TeenWikiCard getWikiCard() {
        return this.wikiCard;
    }

    public GeneralCard() {
        this(-1, null, null, null, null, null, null, null, null, null, null);
    }

    public final void configRequestIdInner() {
        String imprId;
        LogPbBean logPbBean;
        String imprId2;
        Aweme awemeInfo;
        Aweme awemeInfo2;
        List<User> userList;
        TeenUserLargeCard teenUserLargeCard;
        LogPbBean logPbBean2 = this.logPb;
        if (logPbBean2 != null && (imprId = logPbBean2.getImprId()) != null && imprId.length() != 0 && (logPbBean = this.logPb) != null && (imprId2 = logPbBean.getImprId()) != null) {
            int i = this.cardType;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (teenUserLargeCard = this.userLargeCard) != null) {
                            User userInfo = teenUserLargeCard.getUserInfo();
                            if (userInfo != null) {
                                userInfo.setRequestId(imprId2);
                            }
                            List<Aweme> awemeList = teenUserLargeCard.getAwemeList();
                            if (awemeList != null) {
                                Iterator<T> it = awemeList.iterator();
                                while (it.hasNext()) {
                                    ((Aweme) it.next()).setRequestId(imprId2);
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    TeenUserCard teenUserCard = this.userCard;
                    if (teenUserCard != null && (userList = teenUserCard.getUserList()) != null) {
                        Iterator<T> it2 = userList.iterator();
                        while (it2.hasNext()) {
                            ((User) it2.next()).setRequestId(imprId2);
                        }
                        return;
                    }
                    return;
                }
                TeenAlbumCard teenAlbumCard = this.albumCard;
                if (teenAlbumCard != null && (awemeInfo2 = teenAlbumCard.getAwemeInfo()) != null) {
                    awemeInfo2.setRequestId(imprId2);
                    return;
                }
                return;
            }
            TeenVideoCard teenVideoCard = this.videoCard;
            if (teenVideoCard != null && (awemeInfo = teenVideoCard.getAwemeInfo()) != null) {
                awemeInfo.setRequestId(imprId2);
            }
        }
    }

    public final void configSearchAttachedInfoInner() throws JSONException {
        JSONObject mobData;
        JSONObject mobData2;
        List<User> userList;
        JSONObject mobData3;
        User userInfo;
        JSONObject mobData4;
        TeenWikiCard teenWikiCard;
        JSONObject mobData5;
        int i = this.cardType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5 && (teenWikiCard = this.wikiCard) != null && (mobData5 = teenWikiCard.getMobData()) != null) {
                            mobData5.put("search_attach_info", this.searchAttachedInfo);
                            return;
                        }
                        return;
                    }
                    TeenUserLargeCard teenUserLargeCard = this.userLargeCard;
                    if (teenUserLargeCard != null && (mobData4 = teenUserLargeCard.getMobData()) != null) {
                        mobData4.put("search_attach_info", this.searchAttachedInfo);
                    }
                    TeenUserLargeCard teenUserLargeCard2 = this.userLargeCard;
                    if (teenUserLargeCard2 == null || (userInfo = teenUserLargeCard2.getUserInfo()) == null) {
                        return;
                    }
                    userInfo.appendMobParam("search_attach_info", this.searchAttachedInfo);
                    return;
                }
                TeenUserCard teenUserCard = this.userCard;
                if (teenUserCard != null && (mobData3 = teenUserCard.getMobData()) != null) {
                    mobData3.put("search_attach_info", this.searchAttachedInfo);
                }
                TeenUserCard teenUserCard2 = this.userCard;
                if (teenUserCard2 == null || (userList = teenUserCard2.getUserList()) == null) {
                    return;
                }
                Iterator<T> it = userList.iterator();
                while (it.hasNext()) {
                    ((User) it.next()).appendMobParam("search_attach_info", this.searchAttachedInfo);
                }
                return;
            }
            TeenAlbumCard teenAlbumCard = this.albumCard;
            if (teenAlbumCard == null || (mobData2 = teenAlbumCard.getMobData()) == null) {
                return;
            }
            mobData2.put("search_attach_info", this.searchAttachedInfo);
            return;
        }
        TeenVideoCard teenVideoCard = this.videoCard;
        if (teenVideoCard == null || (mobData = teenVideoCard.getMobData()) == null) {
            return;
        }
        mobData.put("search_attach_info", this.searchAttachedInfo);
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GeneralCard) {
            return Intrinsics.areEqual(this.cardId, ((GeneralCard) obj).cardId);
        }
        return super.equals(obj);
    }

    public GeneralCard(int i, String str, TeenVideoCard teenVideoCard, TeenAlbumCard teenAlbumCard, TeenWikiCard teenWikiCard, TeenUserCard teenUserCard, TeenUserLargeCard teenUserLargeCard, C1307230k0s c1307230k0s, TeenIPAlbumCard teenIPAlbumCard, String str2, LogPbBean logPbBean) {
        this.cardType = i;
        this.cardId = str;
        this.videoCard = teenVideoCard;
        this.albumCard = teenAlbumCard;
        this.wikiCard = teenWikiCard;
        this.userCard = teenUserCard;
        this.userLargeCard = teenUserLargeCard;
        this.guideCard = c1307230k0s;
        this.ipAlbumCard = teenIPAlbumCard;
        this.searchAttachedInfo = str2;
        this.logPb = logPbBean;
    }
}
