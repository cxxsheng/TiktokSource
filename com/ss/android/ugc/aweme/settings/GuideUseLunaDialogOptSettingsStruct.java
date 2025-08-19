package com.ss.android.ugc.aweme.settings;

import X.C2196951Arq;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class GuideUseLunaDialogOptSettingsStruct {
    public static final GuideUseLunaDialogSettingsStruct LIZIZ;
    public final HashMap<String, GuideUseLunaDialogSettingsStruct> LIZ;

    public static final class GuideUseLunaDialogSettingsStruct implements Serializable {
        public static final C2196951Arq Companion = new Object() { // from class: X.1Arq
        };

        @SerializedName("music_guide_use_luna_dialog_benefit_list")
        public List<Object> benefitList;

        @SerializedName("bright_button_delay_time")
        public long buttonBrightDelayTime;

        @SerializedName("bright_button_duration")
        public long buttonBrightDuration;

        @SerializedName("bright_button_interval_time")
        public long buttonBrightIntervalTime;

        @SerializedName("bright_button_repeat_count")
        public int buttonBrightRepeatCount;

        @SerializedName("show_bright_button")
        public boolean canButtonBright;

        @SerializedName("can_ui_element_interaction")
        public boolean canElementInteraction;

        @SerializedName("music_diversion_dialog_can_play")
        public int canPlay;

        @SerializedName("music_diversion_dialog_cover_text")
        public String coverDiversionTips;

        @SerializedName("degrade_config")
        public GuideUseLunaDialogSettingsStruct degradeConfig;

        @SerializedName("music_guide_use_luna_dialog_cover_url")
        public String dialogBackgroundCoverUrl;

        @SerializedName("music_guide_use_luna_dialog_inner_dialog_title_new_user")
        public String innerDialogNewUserTitle;

        @SerializedName("music_guide_use_luna_dialog_inner_dialog_title_old_user")
        public String innerDialogOldUserTitle;

        @SerializedName("music_guide_use_luna_dialog_main_title")
        public String mainTitle;

        @SerializedName("music_guide_use_luna_dialog_mini_entry_type")
        public int miniEntryType;

        @SerializedName("music_guide_use_luna_dialog_btn_for_mini_luna")
        public String miniLunaBtnText;

        @SerializedName("music_guide_use_luna_mv_dialog_btn_for_new_user")
        public String mvNewUserBtnText;

        @SerializedName("music_guide_use_luna_mv_dialog_btn_for_old_user")
        public String mvOldUserBtnText;

        @SerializedName("music_guide_use_luna_mv_dialog_sub_title")
        public String mvSubTitle;

        @SerializedName("music_guide_use_luna_dialog_btn_for_new_user")
        public String newUserBtnText;

        @SerializedName("music_guide_use_luna_dialog_btn_for_old_user")
        public String oldUserBtnText;

        @SerializedName("music_diversion_dialog_reco_song_type")
        public int recSongType;

        @SerializedName("music_guide_use_luna_dialog_select_text")
        public String selectText;

        @SerializedName("show_background_color_gradient")
        public boolean showBackgroundColor;

        @SerializedName("show_mini_cover")
        public boolean showMiniCover;

        @SerializedName("show_product_comment_content")
        public boolean showProductComment;

        @SerializedName("show_user_relation_bubble")
        public boolean showSocialRelation;

        @SerializedName("music_diversion_dialog_songs_description_coll")
        public String songListTitleCollect;

        @SerializedName("music_diversion_dialog_songs_description_reco")
        public String songListTitleRec;

        @SerializedName("music_guide_use_luna_dialog_style")
        public int style;

        @SerializedName("music_guide_use_luna_dialog_sub_title")
        public String subTitle;

        public final List<Object> getBenefitList() {
            return this.benefitList;
        }

        public final long getButtonBrightDelayTime() {
            return this.buttonBrightDelayTime;
        }

        public final long getButtonBrightDuration() {
            return this.buttonBrightDuration;
        }

        public final long getButtonBrightIntervalTime() {
            return this.buttonBrightIntervalTime;
        }

        public final int getButtonBrightRepeatCount() {
            return this.buttonBrightRepeatCount;
        }

        public final boolean getCanButtonBright() {
            return this.canButtonBright;
        }

        public final boolean getCanElementInteraction() {
            return this.canElementInteraction;
        }

        public final int getCanPlay() {
            return this.canPlay;
        }

        public final String getCoverDiversionTips() {
            return this.coverDiversionTips;
        }

        public final GuideUseLunaDialogSettingsStruct getDegradeConfig() {
            return this.degradeConfig;
        }

        public final String getDialogBackgroundCoverUrl() {
            return this.dialogBackgroundCoverUrl;
        }

        public final String getInnerDialogNewUserTitle() {
            return this.innerDialogNewUserTitle;
        }

        public final String getInnerDialogOldUserTitle() {
            return this.innerDialogOldUserTitle;
        }

        public final String getMainTitle() {
            return this.mainTitle;
        }

        public final int getMiniEntryType() {
            return this.miniEntryType;
        }

        public final String getMiniLunaBtnText() {
            return this.miniLunaBtnText;
        }

        public final String getMvNewUserBtnText() {
            return this.mvNewUserBtnText;
        }

        public final String getMvOldUserBtnText() {
            return this.mvOldUserBtnText;
        }

        public final String getMvSubTitle() {
            return this.mvSubTitle;
        }

        public final String getNewUserBtnText() {
            return this.newUserBtnText;
        }

        public final String getOldUserBtnText() {
            return this.oldUserBtnText;
        }

        public final int getRecSongType() {
            return this.recSongType;
        }

        public final String getSelectText() {
            return this.selectText;
        }

        public final boolean getShowBackgroundColor() {
            return this.showBackgroundColor;
        }

        public final boolean getShowMiniCover() {
            return this.showMiniCover;
        }

        public final boolean getShowProductComment() {
            return this.showProductComment;
        }

        public final boolean getShowSocialRelation() {
            return this.showSocialRelation;
        }

        public final String getSongListTitleCollect() {
            return this.songListTitleCollect;
        }

        public final String getSongListTitleRec() {
            return this.songListTitleRec;
        }

        public final int getStyle() {
            return this.style;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }

        public GuideUseLunaDialogSettingsStruct() {
            GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct = GuideUseLunaDialogOptSettingsStruct.LIZIZ;
            this.degradeConfig = GuideUseLunaDialogOptSettingsStruct.LIZIZ;
            this.canPlay = 1;
            this.coverDiversionTips = "点击进汽水听歌";
            this.songListTitleRec = "更多好歌汽水可听";
            this.songListTitleCollect = "更多收藏歌曲汽水可听";
            this.buttonBrightRepeatCount = 2;
            this.buttonBrightIntervalTime = 300L;
            this.buttonBrightDelayTime = 200L;
            this.buttonBrightDuration = 650L;
        }

        public final void setBenefitList(List<Object> list) {
            this.benefitList = list;
        }

        public final void setButtonBrightDelayTime(long j) {
            this.buttonBrightDelayTime = j;
        }

        public final void setButtonBrightDuration(long j) {
            this.buttonBrightDuration = j;
        }

        public final void setButtonBrightIntervalTime(long j) {
            this.buttonBrightIntervalTime = j;
        }

        public final void setButtonBrightRepeatCount(int i) {
            this.buttonBrightRepeatCount = i;
        }

        public final void setCanButtonBright(boolean z) {
            this.canButtonBright = z;
        }

        public final void setCanElementInteraction(boolean z) {
            this.canElementInteraction = z;
        }

        public final void setCanPlay(int i) {
            this.canPlay = i;
        }

        public final void setCoverDiversionTips(String str) {
            this.coverDiversionTips = str;
        }

        public final void setDialogBackgroundCoverUrl(String str) {
            this.dialogBackgroundCoverUrl = str;
        }

        public final void setInnerDialogNewUserTitle(String str) {
            this.innerDialogNewUserTitle = str;
        }

        public final void setInnerDialogOldUserTitle(String str) {
            this.innerDialogOldUserTitle = str;
        }

        public final void setMainTitle(String str) {
            this.mainTitle = str;
        }

        public final void setMiniEntryType(int i) {
            this.miniEntryType = i;
        }

        public final void setMiniLunaBtnText(String str) {
            this.miniLunaBtnText = str;
        }

        public final void setMvNewUserBtnText(String str) {
            this.mvNewUserBtnText = str;
        }

        public final void setMvOldUserBtnText(String str) {
            this.mvOldUserBtnText = str;
        }

        public final void setMvSubTitle(String str) {
            this.mvSubTitle = str;
        }

        public final void setNewUserBtnText(String str) {
            this.newUserBtnText = str;
        }

        public final void setOldUserBtnText(String str) {
            this.oldUserBtnText = str;
        }

        public final void setRecSongType(int i) {
            this.recSongType = i;
        }

        public final void setSelectText(String str) {
            this.selectText = str;
        }

        public final void setShowBackgroundColor(boolean z) {
            this.showBackgroundColor = z;
        }

        public final void setShowMiniCover(boolean z) {
            this.showMiniCover = z;
        }

        public final void setShowProductComment(boolean z) {
            this.showProductComment = z;
        }

        public final void setShowSocialRelation(boolean z) {
            this.showSocialRelation = z;
        }

        public final void setSongListTitleCollect(String str) {
            this.songListTitleCollect = str;
        }

        public final void setSongListTitleRec(String str) {
            this.songListTitleRec = str;
        }

        public final void setStyle(int i) {
            this.style = i;
        }

        public final void setSubTitle(String str) {
            this.subTitle = str;
        }

        public final void setDegradeConfig(GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct) {
            Intrinsics.checkNotNullParameter(guideUseLunaDialogSettingsStruct, "<set-?>");
            this.degradeConfig = guideUseLunaDialogSettingsStruct;
        }
    }

    static {
        GuideUseLunaDialogSettingsStruct guideUseLunaDialogSettingsStruct = new GuideUseLunaDialogSettingsStruct();
        guideUseLunaDialogSettingsStruct.setStyle(7);
        LIZIZ = guideUseLunaDialogSettingsStruct;
    }

    public GuideUseLunaDialogOptSettingsStruct(HashMap<String, GuideUseLunaDialogSettingsStruct> styleMap) {
        Intrinsics.checkNotNullParameter(styleMap, "styleMap");
        this.LIZ = styleMap;
    }
}
