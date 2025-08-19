package com.ss.android.ugc.aweme.music.pagedata;

import X.C1337570kno;
import X.InterfaceC1678950tgQ;
import android.net.Uri;
import android.os.Bundle;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.ugc.aweme.VideoTagStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes22.dex */
public final class MusicDetailFragmentDataProxy implements InterfaceC1678950tgQ {
    public static final C1337570kno Companion = new C1337570kno();
    public static final String[] intentKeys = {"id", "partnerMusicId", "music_author_id", "partnerName", "aweme_id", "extra_music_from", "sticker_id", "customized_prop_info", "extra_uri_data", "click_reason", "from_token", "new_selected_method", "process_id", "is_mix_user", "video_length", "music_start", "enter_route_uri", "search_params", "com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest", "shoot_previous_page", "previous_page", "duet_origin_aweme_id", "show_duet_tab", "video_tag", "aweme_type", "mv_id", "mv_type", "group_id", "track_params", "ticker_icon_type", "is_auto_play", "enter_method", "meta_song_id", "merged_music_model", "use_merge_music", "video_type", "mob_enter_music_detail", "aggregation_index", "tts_vc_ref_model", "candidate_music", "detail_from", "is_show_guide_text", "change_type", "ugId", "effect_social_data", "major_ug_id", "minor_ug_id"};
    public final MusicDetailFragmentData origin;

    @JvmStatic
    public static MusicDetailFragmentData create(Bundle bundle) {
        Companion.getClass();
        return C1337570kno.LIZIZ(bundle);
    }

    @Override // X.InterfaceC1678950tgQ
    public void update() {
    }

    @Override // X.InterfaceC1678950tgQ
    public void updateToBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // X.InterfaceC1678950tgQ
    public void clearSingleton() {
        TrackParams trackingParams = this.origin.getTrackingParams();
        if (trackingParams != null) {
            trackingParams.clearSingleton();
        }
    }

    public MusicDetailFragmentDataProxy(MusicDetailFragmentData origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }

    @Override // X.InterfaceC1678950tgQ
    public void bindData(Bundle bundle) {
        Integer intOrNull;
        TTSAndVCRefIDsModel tTSAndVCRefIDsModel;
        MusicModel musicModel;
        List<VideoTagStruct> list;
        ChooseMusicRequest chooseMusicRequest;
        if (bundle == null) {
            return;
        }
        MusicDetailFragmentData musicDetailFragmentData = this.origin;
        musicDetailFragmentData.setOriginBundle(bundle);
        String[] strArr = intentKeys;
        int iIntValue = 0;
        if (bundle.containsKey(strArr[0]) && bundle.getString(strArr[0]) != null) {
            musicDetailFragmentData.setMusicId(bundle.getString(strArr[0]));
        }
        if (bundle.containsKey(strArr[1]) && bundle.getString(strArr[1]) != null) {
            musicDetailFragmentData.setPartnerMusicId(bundle.getString(strArr[1]));
        }
        if (bundle.containsKey(strArr[2]) && bundle.getString(strArr[2]) != null) {
            musicDetailFragmentData.setMusicAuthorId(bundle.getString(strArr[2]));
        }
        if (bundle.containsKey(strArr[3]) && bundle.getString(strArr[3]) != null) {
            musicDetailFragmentData.setPartnerName(bundle.getString(strArr[3]));
        }
        if (bundle.containsKey(strArr[4]) && bundle.getString(strArr[4]) != null) {
            musicDetailFragmentData.setAwemeId$follow_shot_api_release(bundle.getString(strArr[4]));
        }
        if (bundle.containsKey(strArr[5]) && bundle.getString(strArr[5]) != null) {
            musicDetailFragmentData.setFrom(bundle.getString(strArr[5]));
        }
        if (bundle.containsKey(strArr[6]) && bundle.getString(strArr[6]) != null) {
            musicDetailFragmentData.setStickerIds(bundle.getString(strArr[6]));
        }
        if (bundle.containsKey(strArr[7]) && bundle.getString(strArr[7]) != null) {
            musicDetailFragmentData.setCustomizedPropInfo(bundle.getString(strArr[7]));
        }
        if (bundle.containsKey(strArr[8]) && bundle.getParcelable(strArr[8]) != null) {
            musicDetailFragmentData.setExtraUriData((Uri) bundle.getParcelable(strArr[8]));
        }
        if (bundle.containsKey(strArr[9])) {
            musicDetailFragmentData.setClickReason(bundle.getInt(strArr[9]));
        }
        if (bundle.containsKey(strArr[10]) && bundle.getString(strArr[10]) != null) {
            musicDetailFragmentData.setFromTokenType(bundle.getString(strArr[10]));
        }
        if (bundle.containsKey(strArr[11]) && bundle.getString(strArr[11]) != null) {
            musicDetailFragmentData.setNewSelectedMethod(bundle.getString(strArr[11]));
        }
        if (bundle.containsKey(strArr[12]) && bundle.getString(strArr[12]) != null) {
            String string = bundle.getString(strArr[12]);
            Intrinsics.checkNotNull(string);
            musicDetailFragmentData.setProcessId(string);
        }
        if (bundle.containsKey(strArr[13])) {
            musicDetailFragmentData.setMixUser(bundle.getBoolean(strArr[13]));
        }
        if (bundle.containsKey(strArr[14])) {
            musicDetailFragmentData.setVideoLength(bundle.getInt(strArr[14]));
        }
        if (bundle.containsKey(strArr[15])) {
            musicDetailFragmentData.setMusicStart(bundle.getInt(strArr[15]));
        }
        if (bundle.containsKey(strArr[16]) && bundle.getParcelable(strArr[16]) != null) {
            musicDetailFragmentData.setEnterRouteUri((Uri) bundle.getParcelable(strArr[16]));
        }
        if (bundle.containsKey(strArr[17]) && bundle.getString(strArr[17]) != null) {
            musicDetailFragmentData.setSearchParams(bundle.getString(strArr[17]));
        }
        Music music = null;
        if (bundle.containsKey(strArr[18]) && bundle.getSerializable(strArr[18]) != null) {
            Serializable serializable = bundle.getSerializable(strArr[18]);
            if (serializable instanceof ChooseMusicRequest) {
                chooseMusicRequest = (ChooseMusicRequest) serializable;
            } else {
                chooseMusicRequest = null;
            }
            musicDetailFragmentData.setChooseMusicRequest(chooseMusicRequest);
        }
        if (bundle.containsKey(strArr[19]) && bundle.getString(strArr[19]) != null) {
            musicDetailFragmentData.setShootPreviousPage(bundle.getString(strArr[19]));
        }
        if (bundle.containsKey(strArr[20]) && bundle.getString(strArr[20]) != null) {
            musicDetailFragmentData.setPreviousPage(bundle.getString(strArr[20]));
        }
        TrackParamsProxy.Companion.getClass();
        TrackParams trackParams = new TrackParams();
        trackParams.bindData(bundle);
        musicDetailFragmentData.setTrackingParams(trackParams);
        if (bundle.containsKey(strArr[21]) && bundle.getString(strArr[21]) != null) {
            musicDetailFragmentData.setDuetOriginAwemeId(bundle.getString(strArr[21]));
        }
        if (bundle.containsKey(strArr[22])) {
            musicDetailFragmentData.setShowDuetTab(bundle.getBoolean(strArr[22]));
        }
        if (bundle.containsKey(strArr[23]) && bundle.getSerializable(strArr[23]) != null) {
            Serializable serializable2 = bundle.getSerializable(strArr[23]);
            if (serializable2 instanceof List) {
                list = (List) serializable2;
            } else {
                list = null;
            }
            musicDetailFragmentData.setVideoTags(list);
        }
        if (bundle.containsKey(strArr[24])) {
            musicDetailFragmentData.setAwemeType(bundle.getInt(strArr[24]));
        }
        if (bundle.containsKey(strArr[25]) && bundle.getString(strArr[25]) != null) {
            musicDetailFragmentData.setMvId(bundle.getString(strArr[25]));
        }
        if (bundle.containsKey(strArr[26])) {
            musicDetailFragmentData.setMvType(bundle.getInt(strArr[26]));
        }
        if (bundle.containsKey(strArr[27]) && bundle.getString(strArr[27]) != null) {
            musicDetailFragmentData.setGroupId(bundle.getString(strArr[27]));
        }
        if (bundle.containsKey(strArr[28]) && bundle.getString(strArr[28]) != null) {
            musicDetailFragmentData.setToolTrackParams(bundle.getString(strArr[28]));
        }
        if (bundle.containsKey(strArr[29]) && bundle.getString(strArr[29]) != null) {
            musicDetailFragmentData.setTickerIconType(bundle.getString(strArr[29]));
        }
        if (bundle.containsKey(strArr[30])) {
            musicDetailFragmentData.setAutoPlay(bundle.getBoolean(strArr[30]));
        }
        if (bundle.containsKey(strArr[31]) && bundle.getString(strArr[31]) != null) {
            musicDetailFragmentData.setEnterMethod(bundle.getString(strArr[31]));
        }
        if (bundle.containsKey(strArr[32]) && bundle.getString(strArr[32]) != null) {
            musicDetailFragmentData.setMetaSongId(bundle.getString(strArr[32]));
        }
        if (bundle.containsKey(strArr[33]) && bundle.getSerializable(strArr[33]) != null) {
            Serializable serializable3 = bundle.getSerializable(strArr[33]);
            if (serializable3 instanceof MusicModel) {
                musicModel = (MusicModel) serializable3;
            } else {
                musicModel = null;
            }
            musicDetailFragmentData.setMergedMusicModel(musicModel);
        }
        if (bundle.containsKey(strArr[34])) {
            musicDetailFragmentData.setUseMergeMusic(bundle.getBoolean(strArr[34]));
        }
        if (bundle.containsKey(strArr[35]) && bundle.getString(strArr[35]) != null) {
            musicDetailFragmentData.setVideoType(bundle.getString(strArr[35]));
        }
        if (bundle.containsKey(strArr[36])) {
            musicDetailFragmentData.setMobEnterMusicDetail(bundle.getBoolean(strArr[36]));
        }
        if (bundle.containsKey(strArr[38]) && bundle.getSerializable(strArr[38]) != null) {
            Serializable serializable4 = bundle.getSerializable(strArr[38]);
            if (serializable4 instanceof TTSAndVCRefIDsModel) {
                tTSAndVCRefIDsModel = (TTSAndVCRefIDsModel) serializable4;
            } else {
                tTSAndVCRefIDsModel = null;
            }
            musicDetailFragmentData.setTtsAndVCRefIDsModel(tTSAndVCRefIDsModel);
        }
        if (bundle.containsKey(strArr[39]) && bundle.getSerializable(strArr[39]) != null) {
            Serializable serializable5 = bundle.getSerializable(strArr[39]);
            if (serializable5 instanceof Music) {
                music = (Music) serializable5;
            }
            musicDetailFragmentData.setCandidateMusic(music);
        }
        if (bundle.containsKey(strArr[41])) {
            musicDetailFragmentData.setShowGuideText(bundle.getBoolean(strArr[41]));
        }
        if (bundle.containsKey(strArr[42]) && bundle.getString(strArr[42]) != null) {
            String string2 = bundle.getString(strArr[42]);
            if (string2 == null) {
                string2 = "";
            }
            musicDetailFragmentData.setChangeType(string2);
        }
        if (bundle.containsKey(strArr[43])) {
            musicDetailFragmentData.setUgId(Long.valueOf(bundle.getLong(strArr[43])));
        }
        if (bundle.containsKey(strArr[44]) && bundle.getString(strArr[44]) != null) {
            musicDetailFragmentData.setEffectSocialData(bundle.getString(strArr[44]));
        }
        if (bundle.containsKey(strArr[45])) {
            musicDetailFragmentData.setMajorUgId(Long.valueOf(bundle.getLong(strArr[45])));
        }
        if (bundle.containsKey(strArr[46])) {
            musicDetailFragmentData.setMinorUgId(Long.valueOf(bundle.getLong(strArr[46])));
        }
        musicDetailFragmentData.setRhapRetrieverNames(bundle.getString("rhap_retriever_names"));
        musicDetailFragmentData.setFollowMaterialInfo(bundle.getString("follow_material_info"));
        musicDetailFragmentData.setMusicUnavailableReason(bundle.getString("music_unavailable_reason"));
        Object obj = bundle.get("multi_music");
        if (obj instanceof Integer) {
            iIntValue = ((Number) obj).intValue();
        } else if ((obj instanceof String) && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj)) != null) {
            iIntValue = intOrNull.intValue();
        }
        musicDetailFragmentData.setSupportMultiMusic(iIntValue);
    }
}
