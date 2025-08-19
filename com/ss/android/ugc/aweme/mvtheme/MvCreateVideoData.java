package com.ss.android.ugc.aweme.mvtheme;

import X.C410370FwG;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class MvCreateVideoData implements Serializable {

    @SerializedName("beat_mv_bit_info")
    public BeatMvInfo beatMvInfo;

    @SerializedName("birthday_bless_mv_param")
    public BirthdayBlessMvParam birthdayBlessMvParam;

    @SerializedName("mv_contact_video_path")
    public String contactVideoPath;

    @SerializedName("enable_mv_origin_audio")
    public boolean enableOriginAudio;

    @SerializedName("is_beat_mv")
    public boolean isBeatMv;

    @SerializedName("is_mv_rs_1080p")
    public boolean isMVRes1080p;

    @SerializedName("is_media_template")
    public boolean isMediaTemplate;

    @SerializedName("is_mixed_template")
    public boolean isMixedTemPlate;

    @SerializedName("is_red_packet_mv")
    public boolean isRedPacketMv;

    @SerializedName("is_upload_sticker")
    public boolean isUploadSticker;

    @SerializedName("is_use_rgba_mode")
    public boolean isUseRGBAMode;

    @SerializedName("ktv_audio_durations")
    public int[] ktvAudioDurations;

    @SerializedName("ktv_audio_paths")
    public String[] ktvAudioPaths;

    @SerializedName("ktv_mode")
    public int mode;

    @SerializedName("mv_video_music_ids")
    public List<String> musicIds;

    @SerializedName("mv_auto_save_toast")
    public String mvAutoSaveToast;

    @SerializedName("mv_durations")
    public ArrayList<Integer> mvDurations;

    @SerializedName("mv_id")
    public String mvId;

    @SerializedName("mv_video_res_unzippath")
    public String mvResUnzipPath;

    @SerializedName("mv_type")
    public int mvType;

    @SerializedName("origin_mv_id")
    public String originMvId;

    @SerializedName("rgba_mode_res_ratio")
    public int resRatio;

    @SerializedName("mv_video_cover")
    @DraftTransMark(absolute2Relative = false)
    public String videoCoverImgPath;

    @SerializedName("mv_video_cover_starttime")
    public int videoCoverStartTime;

    @SerializedName("source_item_list")
    @DraftTransMark(absolute2Relative = false)
    public ArrayList<MvSourceItemInfo> sourceItemList = new ArrayList<>();

    @SerializedName("select_media_list")
    @DraftTransMark(absolute2Relative = false)
    public ArrayList<String> selectMediaList = new ArrayList<>();

    @SerializedName("select_src_media_list")
    @DraftTransMark(absolute2Relative = false)
    public ArrayList<String> srcSelectMediaList = new ArrayList<>();

    @SerializedName("select_src_media_types")
    public ArrayList<String> srcSelectMediaListTypes = new ArrayList<>();

    @SerializedName("local_algorithm_materials")
    @DraftTransMark(absolute2Relative = false)
    public ArrayList<String> localAlgorithmMaterials = new ArrayList<>();

    @SerializedName("mask_file_data")
    @DraftTransMark
    public ArrayList<Object> maskFileData = new ArrayList<>();

    @SerializedName("new_mask_file_data")
    @DraftTransMark
    public ArrayList<MvNetFileBean> newMaskFileData = new ArrayList<>();

    @SerializedName("photo_to_save")
    public ArrayList<String> photoToSave = new ArrayList<>();

    @SerializedName("is_slideshow_mode")
    public boolean isSlideshowMode = false;

    @SerializedName("is_new_year_wish")
    public boolean isNewYearWish = false;

    @SerializedName("res_fill_mode")
    public int resFillMode = 0;

    @SerializedName("res_dest_width")
    public int resDestWidth = 0;

    @SerializedName("res_dest_height")
    public int resDestHeight = 0;

    @SerializedName("mv_extra_info")
    public String[] mvExtraInfo = null;

    public boolean isBirthdayBlessMv() {
        if (this.birthdayBlessMvParam != null) {
            return true;
        }
        return false;
    }

    public boolean isBeatMvValidate() {
        if (this.isBeatMv && this.beatMvInfo != null) {
            return true;
        }
        return false;
    }

    public int getImageCount() {
        if (!C410370FwG.LIZ(this.selectMediaList)) {
            return this.selectMediaList.size();
        }
        if (!C410370FwG.LIZ(this.sourceItemList)) {
            return this.sourceItemList.size();
        }
        return 0;
    }
}
