package com.ss.android.ugc.aweme.commercialize.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchData implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchData> CREATOR = new C445510HSg(SearchData.class);

    @SerializedName("ad_label_position")
    public AdLabelPosition adLabelPosition;

    @SerializedName("ad_qpons")
    public List<AdQpons> adQpons;

    @SerializedName("album_adaptive")
    public SearchAlbumAdaptiveModel albumAdaptive;

    @SerializedName("album_best_image_index")
    public int albumBestImageIndex;

    @SerializedName("album_showcase_style")
    public AlbumShowcaseStyle albumShowcaseStyle;

    @SerializedName("comment_max_line")
    public Integer commentMaxLine;

    @SerializedName("comment_row")
    public Integer commentRaw;

    @SerializedName("component_display_control")
    public ComponentDisplayControl componentDisplayControl;

    @SerializedName("disable_search_inner_rerank")
    public int disableSearchInnerRerank;

    @SerializedName("double_column_button_text")
    public String doubleColumnText;

    @SerializedName("ecom_scene_id")
    public String ecomSceneId;

    @SerializedName("enable_reveal_button")
    public Boolean enableRevealButton;

    @SerializedName("enter_from_type")
    public String enterFromType;

    @SerializedName("is_weak_style")
    public Boolean isWeakStyle;

    @SerializedName("kv_abstract")
    public List<SearchKVModel> kvAbstractList;

    @SerializedName("landing_page_sheet")
    public LandingPageSheet landingPageSheet;

    @SerializedName("title_row")
    public int maxTitleLineNum;

    @SerializedName("quality_optimization")
    public SearchQualityOptimization qualityOptimization;

    @SerializedName("sa_image_resolution")
    public SaImageResolution saImageResolution;

    @SerializedName("search_params_pass_through")
    public Boolean searchParamsPassThrough;

    @SerializedName("search_video_params")
    public SearchVideoParams searchVideoParams;

    @SerializedName("show_lynx_bottom_view_mask")
    public boolean showLynxBottomViewMask;

    @SerializedName("similar_recommendation_top_icon_dark")
    public UrlModel similarRecommendTopIconDark;

    @SerializedName("similar_recommendation_top_icon_light")
    public UrlModel similarRecommendTopIconLight;

    @SerializedName("similar_recommendation_top_text_label")
    public AwemeTextLabelModel similarRecommendTopText;

    @SerializedName("similar_recommendation_video_text_label")
    public AwemeTextLabelModel similarRecommendVideoText;

    @SerializedName("suggest_words_data")
    public SuggestWordsData suggestWordsData;

    @SerializedName("video_module")
    public String videoModule;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.showLynxBottomViewMask ? (byte) 1 : (byte) 0);
        parcel.writeString(this.doubleColumnText);
        if (this.enableRevealButton == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.enableRevealButton.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.maxTitleLineNum);
        parcel.writeParcelable(this.similarRecommendTopIconDark, i);
        parcel.writeParcelable(this.similarRecommendTopIconLight, i);
        parcel.writeParcelable(this.similarRecommendTopText, i);
        parcel.writeParcelable(this.similarRecommendVideoText, i);
        parcel.writeParcelable(this.albumAdaptive, i);
        parcel.writeTypedList(this.kvAbstractList);
        parcel.writeParcelable(this.qualityOptimization, i);
        parcel.writeParcelable(this.adLabelPosition, i);
        if (this.commentRaw == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.commentRaw.intValue());
        }
        if (this.commentMaxLine == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.commentMaxLine.intValue());
        }
        if (this.isWeakStyle == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isWeakStyle.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeInt(this.disableSearchInnerRerank);
        parcel.writeParcelable(this.componentDisplayControl, i);
        parcel.writeParcelable(this.suggestWordsData, i);
        parcel.writeString(this.enterFromType);
        parcel.writeTypedList(this.adQpons);
        parcel.writeParcelable(this.albumShowcaseStyle, i);
        parcel.writeParcelable(this.landingPageSheet, i);
        parcel.writeParcelable(this.saImageResolution, i);
        if (this.searchParamsPassThrough == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.searchParamsPassThrough.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.searchVideoParams, i);
        parcel.writeString(this.videoModule);
        parcel.writeInt(this.albumBestImageIndex);
        parcel.writeString(this.ecomSceneId);
    }

    public final AdLabelPosition getAdLabelPosition() {
        return this.adLabelPosition;
    }

    public final List<AdQpons> getAdQpons() {
        return this.adQpons;
    }

    public final SearchAlbumAdaptiveModel getAlbumAdaptive() {
        return this.albumAdaptive;
    }

    public final int getAlbumBestImageIndex() {
        return this.albumBestImageIndex;
    }

    public final AlbumShowcaseStyle getAlbumShowcaseStyle() {
        return this.albumShowcaseStyle;
    }

    public final Integer getCommentMaxLine() {
        return this.commentMaxLine;
    }

    public final Integer getCommentRaw() {
        return this.commentRaw;
    }

    public final ComponentDisplayControl getComponentDisplayControl() {
        return this.componentDisplayControl;
    }

    public final int getDisableSearchInnerRerank() {
        return this.disableSearchInnerRerank;
    }

    public final String getDoubleColumnText() {
        return this.doubleColumnText;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final Boolean getEnableRevealButton() {
        return this.enableRevealButton;
    }

    public final String getEnterFromType() {
        return this.enterFromType;
    }

    public final List<SearchKVModel> getKvAbstractList() {
        return this.kvAbstractList;
    }

    public final LandingPageSheet getLandingPageSheet() {
        return this.landingPageSheet;
    }

    public final int getMaxTitleLineNum() {
        return this.maxTitleLineNum;
    }

    public final SearchQualityOptimization getQualityOptimization() {
        return this.qualityOptimization;
    }

    public final SaImageResolution getSaImageResolution() {
        return this.saImageResolution;
    }

    public final Boolean getSearchParamsPassThrough() {
        return this.searchParamsPassThrough;
    }

    public final SearchVideoParams getSearchVideoParams() {
        return this.searchVideoParams;
    }

    public final boolean getShowLynxBottomViewMask() {
        return this.showLynxBottomViewMask;
    }

    public final UrlModel getSimilarRecommendTopIconDark() {
        return this.similarRecommendTopIconDark;
    }

    public final UrlModel getSimilarRecommendTopIconLight() {
        return this.similarRecommendTopIconLight;
    }

    public final AwemeTextLabelModel getSimilarRecommendTopText() {
        return this.similarRecommendTopText;
    }

    public final AwemeTextLabelModel getSimilarRecommendVideoText() {
        return this.similarRecommendVideoText;
    }

    public final SuggestWordsData getSuggestWordsData() {
        return this.suggestWordsData;
    }

    public final String getVideoModule() {
        return this.videoModule;
    }

    public final Boolean isWeakStyle() {
        return this.isWeakStyle;
    }

    public SearchData() {
        this.showLynxBottomViewMask = true;
        Boolean bool = Boolean.FALSE;
        this.enableRevealButton = bool;
        this.searchParamsPassThrough = bool;
    }

    public final void setAdLabelPosition(AdLabelPosition adLabelPosition) {
        this.adLabelPosition = adLabelPosition;
    }

    public final void setAdQpons(List<AdQpons> list) {
        this.adQpons = list;
    }

    public final void setAlbumAdaptive(SearchAlbumAdaptiveModel searchAlbumAdaptiveModel) {
        this.albumAdaptive = searchAlbumAdaptiveModel;
    }

    public final void setAlbumBestImageIndex(int i) {
        this.albumBestImageIndex = i;
    }

    public final void setAlbumShowcaseStyle(AlbumShowcaseStyle albumShowcaseStyle) {
        this.albumShowcaseStyle = albumShowcaseStyle;
    }

    public final void setCommentMaxLine(Integer num) {
        this.commentMaxLine = num;
    }

    public final void setCommentRaw(Integer num) {
        this.commentRaw = num;
    }

    public final void setComponentDisplayControl(ComponentDisplayControl componentDisplayControl) {
        this.componentDisplayControl = componentDisplayControl;
    }

    public final void setDisableSearchInnerRerank(int i) {
        this.disableSearchInnerRerank = i;
    }

    public final void setDoubleColumnText(String str) {
        this.doubleColumnText = str;
    }

    public final void setEcomSceneId(String str) {
        this.ecomSceneId = str;
    }

    public final void setEnableRevealButton(Boolean bool) {
        this.enableRevealButton = bool;
    }

    public final void setEnterFromType(String str) {
        this.enterFromType = str;
    }

    public final void setKvAbstractList(List<SearchKVModel> list) {
        this.kvAbstractList = list;
    }

    public final void setLandingPageSheet(LandingPageSheet landingPageSheet) {
        this.landingPageSheet = landingPageSheet;
    }

    public final void setMaxTitleLineNum(int i) {
        this.maxTitleLineNum = i;
    }

    public final void setQualityOptimization(SearchQualityOptimization searchQualityOptimization) {
        this.qualityOptimization = searchQualityOptimization;
    }

    public final void setSaImageResolution(SaImageResolution saImageResolution) {
        this.saImageResolution = saImageResolution;
    }

    public final void setSearchParamsPassThrough(Boolean bool) {
        this.searchParamsPassThrough = bool;
    }

    public final void setSearchVideoParams(SearchVideoParams searchVideoParams) {
        this.searchVideoParams = searchVideoParams;
    }

    public final void setShowLynxBottomViewMask(boolean z) {
        this.showLynxBottomViewMask = z;
    }

    public final void setSimilarRecommendTopIconDark(UrlModel urlModel) {
        this.similarRecommendTopIconDark = urlModel;
    }

    public final void setSimilarRecommendTopIconLight(UrlModel urlModel) {
        this.similarRecommendTopIconLight = urlModel;
    }

    public final void setSimilarRecommendTopText(AwemeTextLabelModel awemeTextLabelModel) {
        this.similarRecommendTopText = awemeTextLabelModel;
    }

    public final void setSimilarRecommendVideoText(AwemeTextLabelModel awemeTextLabelModel) {
        this.similarRecommendVideoText = awemeTextLabelModel;
    }

    public final void setSuggestWordsData(SuggestWordsData suggestWordsData) {
        this.suggestWordsData = suggestWordsData;
    }

    public final void setVideoModule(String str) {
        this.videoModule = str;
    }

    public final void setWeakStyle(Boolean bool) {
        this.isWeakStyle = bool;
    }

    public SearchData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.showLynxBottomViewMask = true;
        Boolean bool = Boolean.FALSE;
        this.enableRevealButton = bool;
        this.searchParamsPassThrough = bool;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showLynxBottomViewMask = z;
        this.doubleColumnText = parcel.readString();
        if (parcel.readByte() == 0) {
            this.enableRevealButton = null;
        } else {
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.enableRevealButton = Boolean.valueOf(z2);
        }
        this.maxTitleLineNum = parcel.readInt();
        this.similarRecommendTopIconDark = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.similarRecommendTopIconLight = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.similarRecommendTopText = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.similarRecommendVideoText = (AwemeTextLabelModel) parcel.readParcelable(AwemeTextLabelModel.class.getClassLoader());
        this.albumAdaptive = (SearchAlbumAdaptiveModel) parcel.readParcelable(SearchAlbumAdaptiveModel.class.getClassLoader());
        this.kvAbstractList = parcel.createTypedArrayList(SearchKVModel.CREATOR);
        this.qualityOptimization = (SearchQualityOptimization) parcel.readParcelable(SearchQualityOptimization.class.getClassLoader());
        this.adLabelPosition = (AdLabelPosition) parcel.readParcelable(AdLabelPosition.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.commentRaw = null;
        } else {
            this.commentRaw = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.commentMaxLine = null;
        } else {
            this.commentMaxLine = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.isWeakStyle = null;
        } else {
            if (parcel.readByte() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.isWeakStyle = Boolean.valueOf(z3);
        }
        this.disableSearchInnerRerank = parcel.readInt();
        this.componentDisplayControl = (ComponentDisplayControl) parcel.readParcelable(ComponentDisplayControl.class.getClassLoader());
        this.suggestWordsData = (SuggestWordsData) parcel.readParcelable(SuggestWordsData.class.getClassLoader());
        this.enterFromType = parcel.readString();
        this.adQpons = parcel.createTypedArrayList(AdQpons.CREATOR);
        this.albumShowcaseStyle = (AlbumShowcaseStyle) parcel.readParcelable(AlbumShowcaseStyle.class.getClassLoader());
        this.landingPageSheet = (LandingPageSheet) parcel.readParcelable(LandingPageSheet.class.getClassLoader());
        this.saImageResolution = (SaImageResolution) parcel.readParcelable(SaImageResolution.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.searchParamsPassThrough = null;
        } else {
            this.searchParamsPassThrough = Boolean.valueOf(parcel.readByte() != 0);
        }
        this.searchVideoParams = (SearchVideoParams) parcel.readParcelable(SearchVideoParams.class.getClassLoader());
        this.videoModule = parcel.readString();
        this.albumBestImageIndex = parcel.readInt();
        this.ecomSceneId = parcel.readString();
    }
}
