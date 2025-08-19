package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes40.dex */
public class Category extends ModelChecker implements Serializable {

    @SerializedName("ad_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public CategoryListAdInfo adData;

    @SerializedName("creator_info")
    public User author;

    @SerializedName("category_type")
    public int categoryType;

    @SerializedName("challenge_info")
    public Challenge challenge;

    @SerializedName("desc")
    public String desc;

    @SerializedName("effect_info")
    public NewFaceStickerBean effect;

    @SerializedName("aweme_list")
    public List<Aweme> items;

    @SerializedName("music_info")
    public Music music;

    @SerializedName("word_record")
    public Word word;

    public CategoryListAdInfo getAdData() {
        return this.adData;
    }

    public User getAuthor() {
        return this.author;
    }

    public int getCategoryType() {
        return this.categoryType;
    }

    public Challenge getChallenge() {
        return this.challenge;
    }

    public String getDesc() {
        return this.desc;
    }

    public NewFaceStickerBean getEffect() {
        return this.effect;
    }

    public List<Aweme> getItems() {
        return this.items;
    }

    public Music getMusic() {
        return this.music;
    }

    public Word getWord() {
        return this.word;
    }

    public boolean isAd() {
        if (this.adData != null) {
            return true;
        }
        return false;
    }

    public boolean isChallenge() {
        if (this.challenge != null) {
            return true;
        }
        return false;
    }

    public boolean isMusic() {
        if (this.music != null) {
            return true;
        }
        return false;
    }

    public UrlModel getClickTrackUrlList() {
        CategoryListAdInfo categoryListAdInfo = this.adData;
        if (categoryListAdInfo == null) {
            return null;
        }
        return categoryListAdInfo.clickTrackUrlList;
    }

    public long getCreativeId() {
        CategoryListAdInfo categoryListAdInfo = this.adData;
        if (categoryListAdInfo == null) {
            return 0L;
        }
        return categoryListAdInfo.getCreativeId().longValue();
    }

    public String getLogExtra() {
        CategoryListAdInfo categoryListAdInfo = this.adData;
        if (categoryListAdInfo == null) {
            return null;
        }
        return categoryListAdInfo.logExtra;
    }

    public UrlModel getTrackUrlList() {
        CategoryListAdInfo categoryListAdInfo = this.adData;
        if (categoryListAdInfo == null) {
            return null;
        }
        return categoryListAdInfo.trackUrlList;
    }

    public boolean isChallengeAd() {
        if (isAd() && this.challenge != null) {
            return true;
        }
        return false;
    }

    public boolean isPicAd() {
        if (isAd() && this.challenge == null) {
            return true;
        }
        return false;
    }

    public void setAuthor(User user) {
        this.author = user;
    }

    public void setCategoryType(int i) {
        this.categoryType = i;
    }

    public void setChallenge(Challenge challenge) {
        this.challenge = challenge;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public void setEffect(NewFaceStickerBean newFaceStickerBean) {
        this.effect = newFaceStickerBean;
    }

    public void setItems(List<Aweme> list) {
        this.items = list;
    }

    public void setMusic(Music music) {
        this.music = music;
    }

    public void setWord(Word word) {
        this.word = word;
    }
}
