package com.ss.android.ugc.aweme.music.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.TaskDetailLiteStruct;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musicdsp.MDPromotedMusicStruct;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import java.util.List;

/* loaded from: classes22.dex */
public class MusicDetail extends BaseResponse implements IMusicDetail, IDetailActivityResource {

    @SerializedName("music_activity_resource_infos")
    public List<MusicActivityResourceInfo> activityResourceInfos;

    @SerializedName("clip_material_info")
    public ClipMaterialInfo clipMaterialInfo;

    @SerializedName("disable_music_activity_setting")
    public Boolean disableMusicActivitySetting;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("music_info")
    public MDMusic music;

    @SerializedName("music_available")
    public boolean musicAvailable = true;

    @SerializedName("music_chart_rank")
    public MusicChartRankInfo musicChartRankInfo;

    @SerializedName("one_key_action")
    public String oneClickFilmAction;

    @SerializedName("promoted_music_info")
    public MDPromotedMusicStruct promotedMusicInfo;

    @SerializedName("recall_source")
    public String recallSource;

    @SerializedName("task_detail_lite")
    public TaskDetailLiteStruct taskDetailLiteStruct;

    @SerializedName("unified_music_group")
    public UnifiedMusicGroupStruct unifiedMusicGroup;

    @SerializedName("use_same_action")
    public String useSameAction;

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final UnifiedMusicGroupStruct LJJI() {
        return this.unifiedMusicGroup;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final ClipMaterialInfo LJJJJ() {
        return this.clipMaterialInfo;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final MDPromotedMusicStruct LJJJJJ() {
        return this.promotedMusicInfo;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final MusicChartRankInfo LJJJJJL() {
        return this.musicChartRankInfo;
    }

    public final MDMusic LJJLIIIJLJLI() {
        return this.music;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.musicAvailable;
    }

    public final String LJJLIIJ() {
        return this.recallSource;
    }

    public final TaskDetailLiteStruct LJJLJ() {
        return this.taskDetailLiteStruct;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IDetailActivityResource
    public final List<MusicActivityResourceInfo> getActivityResourceInfos() {
        return this.activityResourceInfos;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IDetailActivityResource
    public final Boolean getDisableActivitySetting() {
        return this.disableMusicActivitySetting;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    @Override // com.ss.android.ugc.aweme.music.model.IMusicDetail
    public final Music getMusic() {
        return this.music;
    }

    public final String getOneClickFilmAction() {
        return this.oneClickFilmAction;
    }

    public final String getUseSameAction() {
        return this.useSameAction;
    }

    public final void LJJLJLI(MDMusic mDMusic) {
        this.music = mDMusic;
    }

    public final void LJJLL(UnifiedMusicGroupStruct unifiedMusicGroupStruct) {
        this.unifiedMusicGroup = unifiedMusicGroupStruct;
    }

    public final void setActivityResourceInfos(List<MusicActivityResourceInfo> list) {
        this.activityResourceInfos = list;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setDisableActivitySetting(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.disableMusicActivitySetting = Boolean.valueOf(zBooleanValue);
    }
}
