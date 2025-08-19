package com.ss.android.ugc.aweme.feed.model.search;

import X.C404380Fmb;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.ugc.aweme.ChapterInfo;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes15.dex */
public final class SearchExtraStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchExtraStruct> CREATOR = new C445510HSg(SearchExtraStruct.class);

    @SerializedName("ai_bot_abstract")
    public AiBotAbstract aiBotAbstract;

    @SerializedName("ai_video_title")
    public String aiVideoTitle;

    @SerializedName("caption_general_abstract")
    public String captionGeneralAbstract;

    @SerializedName("card_btm")
    public CardBtm cardBtm;

    @SerializedName("chapter_list")
    public final List<ChapterInfo> chapterList;

    @SerializedName("chapter_list_repack")
    public Integer chapterListRepack;

    @SerializedName("disable_search_outer_anchor_show")
    public boolean disableSearchOuterAnchorShow;

    @SerializedName("doc_rank")
    public Integer docRank;

    @SerializedName("double_column_normal_anchor_info")
    public NormalAnchorInfo doubleColumnNormalAnchorInfo;

    @SerializedName("dynamic_body")
    public SearchExtraDynamicStruct dynamicBody;

    @SerializedName("dynamic_footer")
    public SearchExtraDynamicFooterStruct dynamicFooter;

    @SerializedName("dynamic_header")
    public SearchExtraDynamicStruct dynamicHeader;

    @SerializedName("ecom_enter_inner_info")
    public final Map<String, Object> ecomEnterInnerInfo;

    @SerializedName("ecom_live_params")
    public Map<String, ? extends Object> ecomLiveParams;

    @SerializedName("enter_inner_info")
    public final Map<String, Object> enterInnerInfo;

    @SerializedName("general_abstract")
    public String generalAbstract;

    @SerializedName("recall_from_ecom")
    public Boolean isEcomRecall;

    @SerializedName("life_rate_info")
    public LifeRateInfo lifeRateInfo;

    @SerializedName("life_live_info")
    public SearchLifeStruct lifeStruct;

    @SerializedName("log_info")
    public final LogInfo logInfo;

    @SerializedName("lvideo_title")
    public String longVideoTitle;

    @SerializedName("is_music_intention")
    public boolean musicIntention;

    @SerializedName("normal_anchor_info")
    public NormalAnchorInfo normalAnchorInfo;

    @SerializedName("optimize_text_extra")
    public List<? extends TextExtraStruct> optimizeTextExtra;

    @SerializedName("optimize_title_desc")
    public String optimizeTitleDesc;

    @SerializedName("playlet_cid")
    public String playletCid;

    @SerializedName("poi_info")
    public PoiInfo poiInfo;

    @SerializedName("related_poi_words")
    public PoiWords poiWords;

    @SerializedName("videoFooterStruct")
    public SearchAnchorStruct searchAnchorStruct;

    @SerializedName("liveProductStruct")
    public SearchLiveCommdityStruct searchLiveStruct;

    @SerializedName("logImpressionStruct")
    public SearchLogImpressionStruct searchLogImpressionStruct;

    @SerializedName("search_server_control_info")
    public final Map<String, Object> searchServerControlInfo;

    @SerializedName("searchShopStruct")
    public SearchShopStruct searchShopStruct;

    @SerializedName("search_tag")
    public String searchTag;

    @SerializedName("viewControlStruct")
    public SearchViewControlStruct searchViewControlStruct;

    @SerializedName("slide_guide_picture")
    public String slideGuidePicture;

    @SerializedName("video_ai_desc")
    public VideoAiDesc videoAiDesc;

    @SerializedName("video_full_summary")
    public VideoFullSummary videoFullSummary;

    @SerializedName("video_key_segment")
    public VideoKeySegment videoKeySegment;

    @SerializedName("video_notes")
    public VideoNotes videoNotes;

    @SerializedName("video_notes_v2")
    public VideoNotesV2 videoNotesV2;

    @SerializedName("video_panel_outer")
    public VideoPanelOuter videoPanelOuter;

    @SerializedName("video_panel_prefix")
    public VideoPanelPrefix videoPanelPrefix;

    @SerializedName("video_panel_suffix")
    public VideoPanelSuffix videoPanelSuffix;

    @SerializedName("video_summary")
    public VideoSummary videoSummary;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.searchShopStruct, i);
        parcel.writeParcelable(this.searchLiveStruct, i);
        parcel.writeParcelable(this.searchAnchorStruct, i);
        parcel.writeParcelable(this.dynamicHeader, i);
        parcel.writeParcelable(this.dynamicBody, i);
        parcel.writeParcelable(this.dynamicFooter, i);
        parcel.writeParcelable(this.lifeStruct, i);
        parcel.writeParcelable(this.logInfo, i);
        parcel.writeMap(this.ecomEnterInnerInfo);
        parcel.writeMap(this.searchServerControlInfo);
        parcel.writeMap(this.enterInnerInfo);
        parcel.writeParcelable(this.searchLogImpressionStruct, i);
        parcel.writeParcelable(this.searchViewControlStruct, i);
        parcel.writeString(this.searchTag);
        parcel.writeParcelable(this.poiInfo, i);
        parcel.writeByte(this.musicIntention ? (byte) 1 : (byte) 0);
        if (this.isEcomRecall == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isEcomRecall.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeMap(this.ecomLiveParams);
        parcel.writeString(this.optimizeTitleDesc);
        parcel.writeString(this.slideGuidePicture);
        parcel.writeTypedList(this.optimizeTextExtra);
        parcel.writeParcelable(this.normalAnchorInfo, i);
        parcel.writeParcelable(this.doubleColumnNormalAnchorInfo, i);
        parcel.writeString(this.longVideoTitle);
        parcel.writeParcelable(this.poiWords, i);
        parcel.writeParcelable(this.videoKeySegment, i);
        parcel.writeParcelable(this.videoNotes, i);
        parcel.writeParcelable(this.videoSummary, i);
        parcel.writeParcelable(this.videoNotesV2, i);
        parcel.writeString(this.aiVideoTitle);
        parcel.writeByte(this.disableSearchOuterAnchorShow ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.cardBtm, i);
        parcel.writeParcelable(this.videoPanelPrefix, i);
        parcel.writeParcelable(this.videoPanelSuffix, i);
        parcel.writeString(this.generalAbstract);
        parcel.writeString(this.captionGeneralAbstract);
        parcel.writeParcelable(this.videoAiDesc, i);
        if (this.docRank == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.docRank.intValue());
        }
        parcel.writeParcelable(this.lifeRateInfo, i);
        if (this.chapterListRepack == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.chapterListRepack.intValue());
        }
        parcel.writeParcelable(this.aiBotAbstract, i);
        parcel.writeParcelable(this.videoFullSummary, i);
        parcel.writeString(this.playletCid);
        parcel.writeParcelable(this.videoPanelOuter, i);
        parcel.writeTypedList(this.chapterList);
    }

    public SearchExtraStruct() {
    }

    public final AiBotAbstract getAiBotAbstract() {
        return this.aiBotAbstract;
    }

    public final String getAiVideoTitle() {
        return this.aiVideoTitle;
    }

    public final String getCaptionGeneralAbstract() {
        return this.captionGeneralAbstract;
    }

    public final CardBtm getCardBtm() {
        return this.cardBtm;
    }

    public final List<ChapterInfo> getChapterList() {
        return this.chapterList;
    }

    public final Integer getChapterListRepack() {
        return this.chapterListRepack;
    }

    public final boolean getDisableSearchOuterAnchorShow() {
        return this.disableSearchOuterAnchorShow;
    }

    public final Integer getDocRank() {
        return this.docRank;
    }

    public final NormalAnchorInfo getDoubleColumnNormalAnchorInfo() {
        return this.doubleColumnNormalAnchorInfo;
    }

    public final SearchExtraDynamicStruct getDynamicBody() {
        return this.dynamicBody;
    }

    public final SearchExtraDynamicFooterStruct getDynamicFooter() {
        return this.dynamicFooter;
    }

    public final SearchExtraDynamicStruct getDynamicHeader() {
        return this.dynamicHeader;
    }

    public final Map<String, Object> getEcomEnterInnerInfo() {
        return this.ecomEnterInnerInfo;
    }

    public final Map<String, Object> getEcomLiveParams() {
        return this.ecomLiveParams;
    }

    public final Map<String, Object> getEnterInnerInfo() {
        return this.enterInnerInfo;
    }

    public final String getGeneralAbstract() {
        return this.generalAbstract;
    }

    public final LifeRateInfo getLifeRateInfo() {
        return this.lifeRateInfo;
    }

    public final SearchLifeStruct getLifeStruct() {
        return this.lifeStruct;
    }

    public final LogInfo getLogInfo() {
        return this.logInfo;
    }

    public final String getLongVideoTitle() {
        return this.longVideoTitle;
    }

    public final boolean getMusicIntention() {
        return this.musicIntention;
    }

    public final NormalAnchorInfo getNormalAnchorInfo() {
        return this.normalAnchorInfo;
    }

    public final List<TextExtraStruct> getOptimizeTextExtra() {
        return this.optimizeTextExtra;
    }

    public final String getOptimizeTitleDesc() {
        return this.optimizeTitleDesc;
    }

    public final String getPlayletCid() {
        return this.playletCid;
    }

    public final PoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final PoiWords getPoiWords() {
        return this.poiWords;
    }

    public final SearchAnchorStruct getSearchAnchorStruct() {
        return this.searchAnchorStruct;
    }

    public final SearchLiveCommdityStruct getSearchLiveStruct() {
        return this.searchLiveStruct;
    }

    public final SearchLogImpressionStruct getSearchLogImpressionStruct() {
        return this.searchLogImpressionStruct;
    }

    public final Map<String, Object> getSearchServerControlInfo() {
        return this.searchServerControlInfo;
    }

    public final SearchShopStruct getSearchShopStruct() {
        return this.searchShopStruct;
    }

    public final String getSearchTag() {
        return this.searchTag;
    }

    public final SearchViewControlStruct getSearchViewControlStruct() {
        return this.searchViewControlStruct;
    }

    public final String getSlideGuidePicture() {
        return this.slideGuidePicture;
    }

    public final VideoAiDesc getVideoAiDesc() {
        return this.videoAiDesc;
    }

    public final VideoFullSummary getVideoFullSummary() {
        return this.videoFullSummary;
    }

    public final VideoKeySegment getVideoKeySegment() {
        return this.videoKeySegment;
    }

    public final VideoNotes getVideoNotes() {
        return this.videoNotes;
    }

    public final VideoNotesV2 getVideoNotesV2() {
        return this.videoNotesV2;
    }

    public final VideoPanelOuter getVideoPanelOuter() {
        return this.videoPanelOuter;
    }

    public final VideoPanelPrefix getVideoPanelPrefix() {
        return this.videoPanelPrefix;
    }

    public final VideoPanelSuffix getVideoPanelSuffix() {
        return this.videoPanelSuffix;
    }

    public final VideoSummary getVideoSummary() {
        return this.videoSummary;
    }

    public final Boolean isEcomRecall() {
        return this.isEcomRecall;
    }

    public final boolean enableLifeRate() {
        RateLevelIcon rateLevelIcon;
        String[] uriList;
        LifeRateInfo lifeRateInfo = this.lifeRateInfo;
        String rateDesc = null;
        if (lifeRateInfo != null) {
            rateDesc = lifeRateInfo.getRateDesc();
        }
        if (C404380Fmb.LJ(rateDesc)) {
            return true;
        }
        LifeRateInfo lifeRateInfo2 = this.lifeRateInfo;
        if (lifeRateInfo2 != null && (rateLevelIcon = lifeRateInfo2.getRateLevelIcon()) != null && (uriList = rateLevelIcon.getUriList()) != null && uriList.length != 0) {
            return true;
        }
        return false;
    }

    public final void setAiBotAbstract(AiBotAbstract aiBotAbstract) {
        this.aiBotAbstract = aiBotAbstract;
    }

    public final void setAiVideoTitle(String str) {
        this.aiVideoTitle = str;
    }

    public final void setCaptionGeneralAbstract(String str) {
        this.captionGeneralAbstract = str;
    }

    public final void setCardBtm(CardBtm cardBtm) {
        this.cardBtm = cardBtm;
    }

    public final void setChapterListRepack(Integer num) {
        this.chapterListRepack = num;
    }

    public final void setDisableSearchOuterAnchorShow(boolean z) {
        this.disableSearchOuterAnchorShow = z;
    }

    public final void setDocRank(Integer num) {
        this.docRank = num;
    }

    public final void setDoubleColumnNormalAnchorInfo(NormalAnchorInfo normalAnchorInfo) {
        this.doubleColumnNormalAnchorInfo = normalAnchorInfo;
    }

    public final void setDynamicBody(SearchExtraDynamicStruct searchExtraDynamicStruct) {
        this.dynamicBody = searchExtraDynamicStruct;
    }

    public final void setDynamicFooter(SearchExtraDynamicFooterStruct searchExtraDynamicFooterStruct) {
        this.dynamicFooter = searchExtraDynamicFooterStruct;
    }

    public final void setDynamicHeader(SearchExtraDynamicStruct searchExtraDynamicStruct) {
        this.dynamicHeader = searchExtraDynamicStruct;
    }

    public final void setEcomLiveParams(Map<String, ? extends Object> map) {
        this.ecomLiveParams = map;
    }

    public final void setEcomRecall(Boolean bool) {
        this.isEcomRecall = bool;
    }

    public final void setGeneralAbstract(String str) {
        this.generalAbstract = str;
    }

    public final void setLifeRateInfo(LifeRateInfo lifeRateInfo) {
        this.lifeRateInfo = lifeRateInfo;
    }

    public final void setLifeStruct(SearchLifeStruct searchLifeStruct) {
        this.lifeStruct = searchLifeStruct;
    }

    public final void setLongVideoTitle(String str) {
        this.longVideoTitle = str;
    }

    public final void setMusicIntention(boolean z) {
        this.musicIntention = z;
    }

    public final void setNormalAnchorInfo(NormalAnchorInfo normalAnchorInfo) {
        this.normalAnchorInfo = normalAnchorInfo;
    }

    public final void setOptimizeTextExtra(List<? extends TextExtraStruct> list) {
        this.optimizeTextExtra = list;
    }

    public final void setOptimizeTitleDesc(String str) {
        this.optimizeTitleDesc = str;
    }

    public final void setPlayletCid(String str) {
        this.playletCid = str;
    }

    public final void setPoiInfo(PoiInfo poiInfo) {
        this.poiInfo = poiInfo;
    }

    public final void setPoiWords(PoiWords poiWords) {
        this.poiWords = poiWords;
    }

    public final void setSearchAnchorStruct(SearchAnchorStruct searchAnchorStruct) {
        this.searchAnchorStruct = searchAnchorStruct;
    }

    public final void setSearchLiveStruct(SearchLiveCommdityStruct searchLiveCommdityStruct) {
        this.searchLiveStruct = searchLiveCommdityStruct;
    }

    public final void setSearchLogImpressionStruct(SearchLogImpressionStruct searchLogImpressionStruct) {
        this.searchLogImpressionStruct = searchLogImpressionStruct;
    }

    public final void setSearchShopStruct(SearchShopStruct searchShopStruct) {
        this.searchShopStruct = searchShopStruct;
    }

    public final void setSearchTag(String str) {
        this.searchTag = str;
    }

    public final void setSearchViewControlStruct(SearchViewControlStruct searchViewControlStruct) {
        this.searchViewControlStruct = searchViewControlStruct;
    }

    public final void setSlideGuidePicture(String str) {
        this.slideGuidePicture = str;
    }

    public final void setVideoAiDesc(VideoAiDesc videoAiDesc) {
        this.videoAiDesc = videoAiDesc;
    }

    public final void setVideoFullSummary(VideoFullSummary videoFullSummary) {
        this.videoFullSummary = videoFullSummary;
    }

    public final void setVideoKeySegment(VideoKeySegment videoKeySegment) {
        this.videoKeySegment = videoKeySegment;
    }

    public final void setVideoNotes(VideoNotes videoNotes) {
        this.videoNotes = videoNotes;
    }

    public final void setVideoNotesV2(VideoNotesV2 videoNotesV2) {
        this.videoNotesV2 = videoNotesV2;
    }

    public final void setVideoPanelOuter(VideoPanelOuter videoPanelOuter) {
        this.videoPanelOuter = videoPanelOuter;
    }

    public final void setVideoPanelPrefix(VideoPanelPrefix videoPanelPrefix) {
        this.videoPanelPrefix = videoPanelPrefix;
    }

    public final void setVideoPanelSuffix(VideoPanelSuffix videoPanelSuffix) {
        this.videoPanelSuffix = videoPanelSuffix;
    }

    public final void setVideoSummary(VideoSummary videoSummary) {
        this.videoSummary = videoSummary;
    }

    public SearchExtraStruct(Parcel parcel) {
        boolean z;
        boolean z2;
        this.searchShopStruct = (SearchShopStruct) parcel.readParcelable(SearchShopStruct.class.getClassLoader());
        this.searchLiveStruct = (SearchLiveCommdityStruct) parcel.readParcelable(SearchLiveCommdityStruct.class.getClassLoader());
        this.searchAnchorStruct = (SearchAnchorStruct) parcel.readParcelable(SearchAnchorStruct.class.getClassLoader());
        this.dynamicHeader = (SearchExtraDynamicStruct) parcel.readParcelable(SearchExtraDynamicStruct.class.getClassLoader());
        this.dynamicBody = (SearchExtraDynamicStruct) parcel.readParcelable(SearchExtraDynamicStruct.class.getClassLoader());
        this.dynamicFooter = (SearchExtraDynamicFooterStruct) parcel.readParcelable(SearchExtraDynamicFooterStruct.class.getClassLoader());
        this.lifeStruct = (SearchLifeStruct) parcel.readParcelable(SearchLifeStruct.class.getClassLoader());
        this.logInfo = (LogInfo) parcel.readParcelable(LogInfo.class.getClassLoader());
        this.ecomEnterInnerInfo = parcel.readHashMap(SearchExtraStruct.class.getClassLoader());
        this.searchServerControlInfo = parcel.readHashMap(SearchExtraStruct.class.getClassLoader());
        this.enterInnerInfo = parcel.readHashMap(SearchExtraStruct.class.getClassLoader());
        this.searchLogImpressionStruct = (SearchLogImpressionStruct) parcel.readParcelable(SearchLogImpressionStruct.class.getClassLoader());
        this.searchViewControlStruct = (SearchViewControlStruct) parcel.readParcelable(SearchViewControlStruct.class.getClassLoader());
        this.searchTag = parcel.readString();
        this.poiInfo = (PoiInfo) parcel.readParcelable(PoiInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.musicIntention = z;
        if (parcel.readByte() == 0) {
            this.isEcomRecall = null;
        } else {
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.isEcomRecall = Boolean.valueOf(z2);
        }
        this.ecomLiveParams = parcel.readHashMap(SearchExtraStruct.class.getClassLoader());
        this.optimizeTitleDesc = parcel.readString();
        this.slideGuidePicture = parcel.readString();
        this.optimizeTextExtra = parcel.createTypedArrayList(TextExtraStruct.CREATOR);
        this.normalAnchorInfo = (NormalAnchorInfo) parcel.readParcelable(NormalAnchorInfo.class.getClassLoader());
        this.doubleColumnNormalAnchorInfo = (NormalAnchorInfo) parcel.readParcelable(NormalAnchorInfo.class.getClassLoader());
        this.longVideoTitle = parcel.readString();
        this.poiWords = (PoiWords) parcel.readParcelable(PoiWords.class.getClassLoader());
        this.videoKeySegment = (VideoKeySegment) parcel.readParcelable(VideoKeySegment.class.getClassLoader());
        this.videoNotes = (VideoNotes) parcel.readParcelable(VideoNotes.class.getClassLoader());
        this.videoSummary = (VideoSummary) parcel.readParcelable(VideoSummary.class.getClassLoader());
        this.videoNotesV2 = (VideoNotesV2) parcel.readParcelable(VideoNotesV2.class.getClassLoader());
        this.aiVideoTitle = parcel.readString();
        this.disableSearchOuterAnchorShow = parcel.readByte() != 0;
        this.cardBtm = (CardBtm) parcel.readParcelable(CardBtm.class.getClassLoader());
        this.videoPanelPrefix = (VideoPanelPrefix) parcel.readParcelable(VideoPanelPrefix.class.getClassLoader());
        this.videoPanelSuffix = (VideoPanelSuffix) parcel.readParcelable(VideoPanelSuffix.class.getClassLoader());
        this.generalAbstract = parcel.readString();
        this.captionGeneralAbstract = parcel.readString();
        this.videoAiDesc = (VideoAiDesc) parcel.readParcelable(VideoAiDesc.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.docRank = null;
        } else {
            this.docRank = Integer.valueOf(parcel.readInt());
        }
        this.lifeRateInfo = (LifeRateInfo) parcel.readParcelable(LifeRateInfo.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.chapterListRepack = null;
        } else {
            this.chapterListRepack = Integer.valueOf(parcel.readInt());
        }
        this.aiBotAbstract = (AiBotAbstract) parcel.readParcelable(AiBotAbstract.class.getClassLoader());
        this.videoFullSummary = (VideoFullSummary) parcel.readParcelable(VideoFullSummary.class.getClassLoader());
        this.playletCid = parcel.readString();
        this.videoPanelOuter = (VideoPanelOuter) parcel.readParcelable(VideoPanelOuter.class.getClassLoader());
        this.chapterList = parcel.createTypedArrayList(ChapterInfo.CREATOR);
    }
}
