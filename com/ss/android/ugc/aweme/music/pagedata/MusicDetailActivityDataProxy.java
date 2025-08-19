package com.ss.android.ugc.aweme.music.pagedata;

import X.C1332430kfW;
import X.C1338700kpd;
import X.InterfaceC1678950tgQ;
import android.os.Bundle;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailActivityDataProxy implements InterfaceC1678950tgQ {
    public static final C1332430kfW Companion = new C1332430kfW();
    public static final String[] intentKeys = {"id", "partnerMusicId", "aweme_id", "search_params", "com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicRequest", "meta_song_id", "enter_method", "ticker_icon_type", "previous_page", "music_detail_enter_timestamp", "merged_music_model", "use_merge_music", "candidate_music", "music_author_id", "partnerName", "extra_music_from", "sticker_id", "customized_prop_info", "extra_uri_data", "click_reason", "from_token", "new_selected_method", "process_id", "is_mix_user", "video_length", "music_start", "enter_route_uri", "shoot_previous_page", "duet_origin_aweme_id", "show_duet_tab", "video_tag", "aweme_type", "mv_id", "mv_type", "group_id", "track_params", "is_auto_play", "video_type", "mob_enter_music_detail", "aggregation_index", "tts_vc_ref_model", "detail_from", "ugId", "effect_social_data", "major_ug_id", "minor_ug_id"};
    public final MusicDetailActivityData origin;

    @JvmStatic
    public static final C1338700kpd builder(String str) {
        Companion.getClass();
        return C1332430kfW.LIZIZ(str);
    }

    @Override // X.InterfaceC1678950tgQ
    public void clearSingleton() {
    }

    @Override // X.InterfaceC1678950tgQ
    public void update() {
    }

    @Override // X.InterfaceC1678950tgQ
    public void updateToBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public MusicDetailActivityDataProxy(MusicDetailActivityData origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.origin = origin;
    }

    @JvmStatic
    public static MusicDetailActivityData create(Bundle bundle) {
        Companion.getClass();
        MusicDetailActivityData musicDetailActivityData = new MusicDetailActivityData();
        musicDetailActivityData.bindData(bundle);
        return musicDetailActivityData;
    }

    @Override // X.InterfaceC1678950tgQ
    public void bindData(Bundle bundle) {
        MusicModel musicModel;
        ChooseMusicRequest chooseMusicRequest;
        if (bundle == null) {
            return;
        }
        MusicDetailActivityData musicDetailActivityData = this.origin;
        musicDetailActivityData.setOriginBundle(bundle);
        String[] strArr = intentKeys;
        if (bundle.containsKey(strArr[0]) && bundle.getString(strArr[0]) != null) {
            musicDetailActivityData.setMusicId(bundle.getString(strArr[0]));
        }
        if (bundle.containsKey(strArr[1]) && bundle.getString(strArr[1]) != null) {
            musicDetailActivityData.setPartnerMusicId(bundle.getString(strArr[1]));
        }
        if (bundle.containsKey(strArr[2]) && bundle.getString(strArr[2]) != null) {
            musicDetailActivityData.setAwemeId(bundle.getString(strArr[2]));
        }
        if (bundle.containsKey(strArr[3]) && bundle.getString(strArr[3]) != null) {
            musicDetailActivityData.setSearchParams(bundle.getString(strArr[3]));
        }
        Music music = null;
        if (bundle.containsKey(strArr[4]) && bundle.getSerializable(strArr[4]) != null) {
            Serializable serializable = bundle.getSerializable(strArr[4]);
            if (serializable instanceof ChooseMusicRequest) {
                chooseMusicRequest = (ChooseMusicRequest) serializable;
            } else {
                chooseMusicRequest = null;
            }
            musicDetailActivityData.setChooseMusicRequest(chooseMusicRequest);
        }
        if (bundle.containsKey(strArr[5]) && bundle.getString(strArr[5]) != null) {
            musicDetailActivityData.setMetaSongId(bundle.getString(strArr[5]));
        }
        if (bundle.containsKey(strArr[6]) && bundle.getString(strArr[6]) != null) {
            musicDetailActivityData.setEnterMethod(bundle.getString(strArr[6]));
        }
        if (bundle.containsKey(strArr[7]) && bundle.getString(strArr[7]) != null) {
            musicDetailActivityData.setTickerIconType(bundle.getString(strArr[7]));
        }
        if (bundle.containsKey(strArr[8]) && bundle.getString(strArr[8]) != null) {
            musicDetailActivityData.setPreviousPage(bundle.getString(strArr[8]));
        }
        if (bundle.containsKey(strArr[9])) {
            musicDetailActivityData.setEnterTimestamp(Long.valueOf(bundle.getLong(strArr[9])));
        }
        if (bundle.containsKey(strArr[10]) && bundle.getSerializable(strArr[10]) != null) {
            Serializable serializable2 = bundle.getSerializable(strArr[10]);
            if (serializable2 instanceof MusicModel) {
                musicModel = (MusicModel) serializable2;
            } else {
                musicModel = null;
            }
            musicDetailActivityData.setMergedMusicModel(musicModel);
        }
        if (bundle.containsKey(strArr[11])) {
            musicDetailActivityData.setUseMergeMusic(bundle.getBoolean(strArr[11]));
        }
        if (bundle.containsKey(strArr[12]) && bundle.getSerializable(strArr[12]) != null) {
            Serializable serializable3 = bundle.getSerializable(strArr[12]);
            if (serializable3 instanceof Music) {
                music = (Music) serializable3;
            }
            musicDetailActivityData.setCandidateMusic(music);
        }
    }
}
