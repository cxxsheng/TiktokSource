package com.ss.android.ugc.aweme.discover.model;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.alading.SearchSpot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public class SearchUser implements Serializable {

    @SerializedName("ad_item")
    public Aweme adItem;

    @SerializedName("items")
    public List<Aweme> awemeCards;

    @SerializedName("challenges")
    public List<Challenge> challengeList;

    @SerializedName("dynamic_patch")
    public SearchDynamicPatch dynamicPatch;

    @SerializedName("effects")
    public List<NewFaceSticker> effectCards;

    @SerializedName("phone_number_encrypted")
    public String encryptedPhoneNumber;

    @SerializedName("hotspot")
    public SearchSpot hotSpot;

    @SerializedName("is_red_phone_number")
    public boolean isRedPhoneNumber;

    @SerializedName("live_info")
    public Aweme liveInfo;
    public LogPbBean logPb;

    @SerializedName("ecom_info")
    public EcomInfo mEcomInfo;

    @SerializedName("product_list")
    public List<Commodity> mProductList;

    @SerializedName("user_service_info")
    public List<UserService> mUserServiceInfo;

    @SerializedName("mix_list")
    public List<MixStruct> mixStructList;

    @SerializedName("musics")
    public List<Music> musicCards;

    @SerializedName("position")
    public List<Position> position;
    public int rank;

    @SerializedName("remark_position")
    public List<Position> remarkPosition;
    public transient Object searchExtraInAweme;

    @SerializedName("type")
    public int type;

    @SerializedName("uniqid_position")
    public List<Position> uniqidPosition;

    @SerializedName("user_info")
    public User user;
    public transient List commodityList = new ArrayList();
    public transient boolean isSearchExtraInAwemeParsed = false;

    public Aweme getAdItem() {
        return this.adItem;
    }

    public List<Aweme> getAwemeCards() {
        return this.awemeCards;
    }

    public List<Challenge> getChallengeList() {
        return this.challengeList;
    }

    public SearchDynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public EcomInfo getEComInfo() {
        return this.mEcomInfo;
    }

    public List<NewFaceSticker> getEffectCards() {
        return this.effectCards;
    }

    public String getEncryptedPhoneNumber() {
        return this.encryptedPhoneNumber;
    }

    public SearchSpot getHotSpot() {
        return this.hotSpot;
    }

    public Aweme getLiveInfo() {
        return this.liveInfo;
    }

    public LogPbBean getLogPb() {
        return this.logPb;
    }

    public List<MixStruct> getMixStructList() {
        return this.mixStructList;
    }

    public List<Music> getMusicCards() {
        return this.musicCards;
    }

    public List<Position> getPosition() {
        return this.position;
    }

    public List<Commodity> getProductList() {
        return this.mProductList;
    }

    public List<Position> getRemarkPosition() {
        return this.remarkPosition;
    }

    public List<Position> getUniqidPosition() {
        return this.uniqidPosition;
    }

    public User getUser() {
        return this.user;
    }

    public List<UserService> getUserServiceInfo() {
        return this.mUserServiceInfo;
    }

    public boolean isRedPhoneNumber() {
        return this.isRedPhoneNumber;
    }

    public boolean isDynamicCard() {
        if (this.dynamicPatch != null) {
            return true;
        }
        return false;
    }

    public int getType() {
        if (isDynamicCard()) {
            return 999;
        }
        return 0;
    }

    public boolean isAladdin() {
        if (cardType() != 0) {
            return true;
        }
        return false;
    }

    public boolean isStar() {
        if (this.awemeCards == null && this.musicCards == null) {
            return false;
        }
        return true;
    }

    public int cardType() {
        if (!CollectionUtils.isEmpty(this.awemeCards)) {
            return 1;
        }
        if (!CollectionUtils.isEmpty(this.musicCards)) {
            return 2;
        }
        if (!CollectionUtils.isEmpty(this.effectCards)) {
            return 3;
        }
        return 0;
    }

    public Map<String, Object> getUserServiceLogInfo() {
        EcomInfo ecomInfo = this.mEcomInfo;
        if (ecomInfo == null || ecomInfo.getExtra() == null || !(this.mEcomInfo.getExtra().get("user_service_log_info") instanceof Map)) {
            return null;
        }
        return (Map) this.mEcomInfo.getExtra().get("user_service_log_info");
    }

    public int hashCode() {
        int iHashCode;
        SearchDynamicPatch searchDynamicPatch = this.dynamicPatch;
        int iHashCode2 = 0;
        if (searchDynamicPatch != null) {
            iHashCode = searchDynamicPatch.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 6;
        User user = this.user;
        if (user != null && user.getUid() != null) {
            iHashCode2 = this.user.getUid().hashCode();
        }
        return i + iHashCode2;
    }

    public void setAdItem(Aweme aweme) {
        this.adItem = aweme;
    }

    public void setAwemeCards(List<Aweme> list) {
        this.awemeCards = list;
    }

    public void setDynamicPatch(SearchDynamicPatch searchDynamicPatch) {
        this.dynamicPatch = searchDynamicPatch;
    }

    public void setEcomInfo(EcomInfo ecomInfo) {
        this.mEcomInfo = ecomInfo;
    }

    public void setEncryptedPhoneNumber(String str) {
        this.encryptedPhoneNumber = str;
    }

    public void setHotSpot(SearchSpot searchSpot) {
        this.hotSpot = searchSpot;
    }

    public void setLiveInfo(Aweme aweme) {
        this.liveInfo = aweme;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setMixStructList(List<MixStruct> list) {
        this.mixStructList = list;
    }

    public void setProductList(List<Commodity> list) {
        this.mProductList = list;
    }

    public void setRedPhoneNumber(boolean z) {
        this.isRedPhoneNumber = z;
    }

    public void setType(int i) {
        this.type = i;
    }

    public SearchUser setUser(User user) {
        this.user = user;
        return this;
    }

    public void setUserServiceInfo(List<UserService> list) {
        this.mUserServiceInfo = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchUser)) {
            return false;
        }
        SearchUser searchUser = (SearchUser) obj;
        if (!equals(this.dynamicPatch, searchUser.dynamicPatch)) {
            return false;
        }
        User user = this.user;
        if (user != null && searchUser.user != null) {
            return TextUtils.equals(user.getUid(), searchUser.user.getUid());
        }
        return equals(user, searchUser.user);
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
