package com.ss.android.ugc.aweme.dsp.profile;

import X.C02GB;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.apibean.DiversionMusicianDetailResponse;
import com.ss.android.ugc.aweme.apibean.DiversionSongInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MusicProfileServiceImpl implements IMusicProfileService {
    public static volatile MusicProfileServiceImpl LIZ;

    public static MusicProfileServiceImpl LJII() {
        if (LIZ == null) {
            synchronized (MusicProfileServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicProfileServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IMusicProfileService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicProfileService.class, false);
        if (serviceFromMap != null) {
            return (IMusicProfileService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.dsp.profile.IMusicProfileService
    public final void LIZJ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(params);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("view_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl", "com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl", "logAlbumSellingBtnShow", "(Ljava/util/Map;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dsp.profile.IMusicProfileService
    public final void LJFF(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(params);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("view_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl", "com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl", "logAlbumSellingBtnClick", "(Ljava/util/Map;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dsp.profile.IMusicProfileService
    public final void LIZLLL(String str, DiversionMusicianDetailResponse diversionMusicianDetailResponse) {
        String artistIntro;
        String artistName;
        int i;
        String artistId;
        List<DiversionSongInfo> songs = null;
        if (diversionMusicianDetailResponse != null) {
            artistIntro = diversionMusicianDetailResponse.getArtistIntro();
        } else {
            artistIntro = null;
        }
        boolean zIsEmpty = TextUtils.isEmpty(artistIntro);
        int i2 = !zIsEmpty ? 1 : 0;
        if (diversionMusicianDetailResponse != null) {
            artistName = diversionMusicianDetailResponse.getArtistName();
        } else {
            artistName = null;
        }
        boolean zIsEmpty2 = TextUtils.isEmpty(artistName);
        if (zIsEmpty2) {
            zIsEmpty = true;
        }
        int i3 = !zIsEmpty2 ? 1 : 0;
        if (diversionMusicianDetailResponse != null) {
            songs = diversionMusicianDetailResponse.getSongs();
        }
        int i4 = 0;
        if (songs != null && !songs.isEmpty()) {
            i = 0;
        } else {
            i = 1;
            zIsEmpty = true;
        }
        int i5 = i ^ 1;
        if (diversionMusicianDetailResponse != null && Integer.valueOf(diversionMusicianDetailResponse.getCount()) != null && diversionMusicianDetailResponse.getCount() > 0) {
            i4 = 1;
            if (!zIsEmpty) {
                return;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "";
        if (diversionMusicianDetailResponse == null || (artistId = diversionMusicianDetailResponse.getArtistId()) == null) {
            artistId = "";
        }
        eventMapBuilderNewBuilder.appendParam("artist_id", artistId);
        if (str != null) {
            str2 = str;
        }
        eventMapBuilderNewBuilder.appendParam("musician_id", str2);
        eventMapBuilderNewBuilder.appendParam("desc", i2);
        eventMapBuilderNewBuilder.appendParam("name", i3);
        eventMapBuilderNewBuilder.appendParam("songList", i5);
        eventMapBuilderNewBuilder.appendParam("count", i4);
        eventMapBuilderNewBuilder.appendParam("scene_type", "button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_show_dialog_degrade", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl", "com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl", "logMusicianShowDialogDegrade", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/apibean/DiversionMusicianDetailResponse;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dsp.profile.IMusicProfileService
    public final void LJ(String str, String str2, String sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "is_user_banned");
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("artist_id", str);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("musician_id", str2);
        eventMapBuilderNewBuilder.appendParam("scene_type", sceneType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("musician_show_entrance_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl", "com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl", "logMusicianShowEntranceError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dsp.profile.IMusicProfileService
    public final void LIZ(String str, String str2, User user, Aweme aweme) {
        String uid;
        int i;
        Object objValueOf;
        String aid;
        String str3;
        Music music;
        String mid;
        C02GB c02gb = C02GB.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str4 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("page", "musician_personal_homepage");
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        if (user != null && user.getVerificationType() == 2) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_musician", i);
        if (user == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(user.getFollowStatus());
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (music = aweme.getMusic()) != null && (mid = music.getMid()) != null) {
            str4 = mid;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", str4);
        eventMapBuilderNewBuilder.appendParam("entrance_type", "button");
        eventMapBuilderNewBuilder.appendParam("user_type", "guest");
        if (DspBaseHelper.LJIIJ().LJFF(false)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str3);
        c02gb.onEvent("musician_luna_entrance_click", eventMapBuilderNewBuilder.builder());
    }

    @Override // com.ss.android.ugc.aweme.dsp.profile.IMusicProfileService
    public final void LIZIZ(String str, String str2, User user, Aweme aweme) {
        String uid;
        int i;
        Object objValueOf;
        String aid;
        String str3;
        Music music;
        String mid;
        C02GB c02gb = C02GB.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str4 = "";
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("page", "musician_personal_homepage");
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        if (user != null && user.getVerificationType() == 2) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_musician", i);
        if (user == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(user.getFollowStatus());
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", objValueOf);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (music = aweme.getMusic()) != null && (mid = music.getMid()) != null) {
            str4 = mid;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", str4);
        eventMapBuilderNewBuilder.appendParam("entrance_type", "button");
        eventMapBuilderNewBuilder.appendParam("user_type", "guest");
        if (DspBaseHelper.LJIIJ().LJFF(false)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_install_luna", str3);
        c02gb.onEvent("musician_luna_entrance_show", eventMapBuilderNewBuilder.builder());
    }
}
