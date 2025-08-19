package com.ss.android.ugc.aweme.live_ad.model;

import X.C1484910odS;
import X.C19FN;
import X.C21551219Fr;
import X.C902860ZNh;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.playable.PlayableLandPageConfig;
import java.util.List;
import java.util.Map;

/* loaded from: classes40.dex */
public final class LiveAdItem {

    @SerializedName("action_extra")
    public String actionExtra;

    @SerializedName("live_icon_url")
    public C1484910odS bottomIcon;

    @SerializedName("live_webp_url")
    public C1484910odS bottomWebpIcon;

    @SerializedName("live_webp_url_v2")
    public C1484910odS bottomWebpIconV2;

    @SerializedName("card_infos")
    public Map<String, C19FN> cardsInfo;

    @SerializedName("click_track_url_list")
    public C1484910odS clickTrackUrlList;

    @SerializedName("creative_id")
    public long creativeId;

    @SerializedName("education_url")
    public String eduUrl;

    @SerializedName("extra_ad_type")
    public Integer extraAdType;

    @SerializedName("group_id")
    public long groupId;

    @SerializedName("live_item_id")
    public String id;

    @SerializedName("im_open_url")
    public String imOpenUrl;

    @SerializedName("is_other_channel")
    public String isOtherChannel;

    @SerializedName("live_components")
    public List<C21551219Fr> liveComponent;

    @SerializedName("live_icon_type")
    public int liveIconType;

    @SerializedName("live_type")
    public long liveType;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("mp_url")
    public String mpUrl;

    @SerializedName("native_site_config")
    public final LiveNativeSiteConfig nativeSiteConfig;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("playable_landpage_config")
    public PlayableLandPageConfig playableLandPageConfig;

    @SerializedName("playable_url")
    public String playableUrl;

    @SerializedName("preload_web")
    public int preloadWeb;

    @SerializedName("system_origin")
    public int systemOrigin;

    @SerializedName("web_title")
    public String webTitle;

    @SerializedName("web_type")
    public int webType;

    @SerializedName("web_url")
    public String webUrl;

    public final String getActionExtra() {
        return this.actionExtra;
    }

    public final C1484910odS getBottomIcon() {
        return this.bottomIcon;
    }

    public final C1484910odS getBottomWebpIcon() {
        return this.bottomWebpIcon;
    }

    public final C1484910odS getBottomWebpIconV2() {
        return this.bottomWebpIconV2;
    }

    public final Map<String, C19FN> getCardsInfo() {
        return this.cardsInfo;
    }

    public final C1484910odS getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public final long getCreativeId() {
        return this.creativeId;
    }

    public final String getEduUrl() {
        return this.eduUrl;
    }

    public final Integer getExtraAdType() {
        return this.extraAdType;
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public String getId() {
        return this.id;
    }

    public final String getImOpenUrl() {
        return this.imOpenUrl;
    }

    public final List<C21551219Fr> getLiveComponent() {
        return this.liveComponent;
    }

    public int getLiveIconType() {
        return this.liveIconType;
    }

    public final long getLiveType() {
        return this.liveType;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public String getMpUrl() {
        return this.mpUrl;
    }

    public final LiveNativeSiteConfig getNativeSiteConfig() {
        return this.nativeSiteConfig;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public final PlayableLandPageConfig getPlayableLandPageConfig() {
        return this.playableLandPageConfig;
    }

    public final String getPlayableUrl() {
        return this.playableUrl;
    }

    public final int getPreloadWeb() {
        return this.preloadWeb;
    }

    public final int getSystemOrigin() {
        return this.systemOrigin;
    }

    public String getWebTitle() {
        return this.webTitle;
    }

    public final int getWebType() {
        return this.webType;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public final String isOtherChannel() {
        return this.isOtherChannel;
    }

    public C1484910odS getIconUrl() {
        if (!C902860ZNh.LIZ()) {
            return this.bottomWebpIcon;
        }
        return this.bottomWebpIconV2;
    }

    public final void setActionExtra(String str) {
        this.actionExtra = str;
    }

    public final void setBottomIcon(C1484910odS c1484910odS) {
        this.bottomIcon = c1484910odS;
    }

    public final void setBottomWebpIcon(C1484910odS c1484910odS) {
        this.bottomWebpIcon = c1484910odS;
    }

    public final void setBottomWebpIconV2(C1484910odS c1484910odS) {
        this.bottomWebpIconV2 = c1484910odS;
    }

    public final void setCardsInfo(Map<String, C19FN> map) {
        this.cardsInfo = map;
    }

    public final void setClickTrackUrlList(C1484910odS c1484910odS) {
        this.clickTrackUrlList = c1484910odS;
    }

    public final void setCreativeId(long j) {
        this.creativeId = j;
    }

    public final void setEduUrl(String str) {
        this.eduUrl = str;
    }

    public final void setExtraAdType(Integer num) {
        this.extraAdType = num;
    }

    public final void setGroupId(long j) {
        this.groupId = j;
    }

    public final void setImOpenUrl(String str) {
        this.imOpenUrl = str;
    }

    public final void setLiveComponent(List<C21551219Fr> list) {
        this.liveComponent = list;
    }

    public final void setLiveType(long j) {
        this.liveType = j;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setOtherChannel(String str) {
        this.isOtherChannel = str;
    }

    public final void setPlayableLandPageConfig(PlayableLandPageConfig playableLandPageConfig) {
        this.playableLandPageConfig = playableLandPageConfig;
    }

    public final void setPlayableUrl(String str) {
        this.playableUrl = str;
    }

    public final void setPreloadWeb(int i) {
        this.preloadWeb = i;
    }

    public final void setSystemOrigin(int i) {
        this.systemOrigin = i;
    }

    public final void setWebTitle(String str) {
        this.webTitle = str;
    }

    public final void setWebType(int i) {
        this.webType = i;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }
}
