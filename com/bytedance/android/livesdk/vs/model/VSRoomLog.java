package com.bytedance.android.livesdk.vs.model;

import X.C1708206fl;
import X.C930870aDq;
import X.InterfaceC273890Ahc;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.SlimRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.BaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VSRoomLog implements InterfaceC273890Ahc {
    public static final Companion LJJIL = new Companion();
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public final String LJIIIIZZ = "";
    public final String LJIIIZ = "";
    public final String LJIIJ = "";
    public final String LJIIJJI = "";
    public final long LJIIL = -1;
    public int LJIILIIL = 1;
    public final String LJIILJJIL = "";
    public final int LJIILL = -1;
    public final String LJIILLIIL = GeckoXAdapter.INVALID_BUCKET_ID;
    public final String LJIIZILJ = "homepage_hot";
    public final String LJIJ = "";
    public String LJIJI = "";
    public final String LJIJJ = "";
    public final String LJIJJLI = "";
    public final String LJIL = "";
    public final String LJJ = "";
    public final String LJJI = "";
    public final String LJJIFFI = "";
    public final String LJJII = "";
    public final String LJJIII = "";
    public final String LJJIIJ = "";
    public String LJJIIJZLJL = "";
    public int LJJIIZ = -1;
    public final String LJJIIZI = "";
    public int LJJIJ = -1;
    public int LJJIJIIJI = -1;
    public int LJJIJIIJIL = -1;
    public final String LJJIJIL = "";
    public int LJJIJL = -1;
    public final String LJJIJLIJ = "";

    public final String LIZ() {
        int i = this.LJJIIZ;
        if (i == 1) {
            return "live";
        }
        if (i == 3) {
            return "record";
        }
        if (i == 2) {
            return "premiere";
        }
        return "";
    }

    public final Map<String, String> LIZIZ() {
        String str;
        String str2;
        Object obj;
        String str3;
        String str4;
        HashMap map = new HashMap();
        if (this.LIZ.length() > 0) {
            map.put("request_id", this.LIZ);
        }
        if (this.LIZIZ.length() > 0) {
            map.put("log_pb", this.LIZIZ);
        }
        if (this.LIZJ.length() > 0) {
            map.put("vs_ep_group_id", this.LIZJ);
        }
        if (this.LIZLLL.length() > 0) {
            map.put("room_id", this.LIZLLL);
        }
        if (this.LJ.length() > 0) {
            map.put("vs_episode_id", this.LJ);
        }
        if (this.LJI.length() > 0) {
            map.put("vs_season_id", this.LJI);
        }
        if (this.LJII.length() > 0) {
            map.put("video_id", this.LJII);
        }
        if (this.LJFF.length() > 0) {
            map.put("author_id", this.LJFF);
        }
        if (this.LJIJ.length() > 0) {
            map.put("vs_enter_type", this.LJIJ);
        }
        if (this.LJIJI.length() > 0) {
            map.put("previous_page", this.LJIJI);
        }
        if (this.LJIJJ.length() > 0) {
            map.put("vs_from_others_homepage_uid", this.LJIJJ);
        }
        if (this.LJIJJLI.length() > 0) {
            map.put("live_reason", this.LJIJJLI);
        }
        if (this.LJJIFFI.length() > 0) {
            map.put("vs_pay_result_status", this.LJJIFFI);
        }
        if (this.LJJI.length() > 0) {
            map.put("is_paidepisode", this.LJJI);
        }
        if (this.LJJII.length() > 0) {
            map.put("vs_sku_id", this.LJJII);
        }
        if (this.LJJIII.length() > 0) {
            map.put("vs_ticket_type", this.LJJIII);
        }
        if (LIZ().length() > 0) {
            map.put("vs_episode_stage", LIZ());
        }
        int i = this.LJJIJ;
        String str5 = "special";
        String str6 = "unknown";
        if (i == 1) {
            str = "formal";
        } else if (i == 2) {
            str = "special";
        } else if (i == 0) {
            str = "unknown";
        } else {
            str = "";
        }
        if (str.length() > 0) {
            int i2 = this.LJJIJ;
            if (i2 == 1) {
                str5 = "formal";
            } else if (i2 != 2) {
                if (i2 == 0) {
                    str5 = "unknown";
                } else {
                    str5 = "";
                }
            }
            map.put("vs_episode_type", str5);
        }
        int i3 = this.LJJIJIIJI;
        if (i3 == 2) {
            str2 = "pilot_file";
        } else if (i3 == 1) {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        } else if (i3 == 0) {
            str2 = "unknown";
        } else {
            str2 = "";
        }
        if (str2.length() > 0) {
            int i4 = this.LJJIJIIJI;
            if (i4 == 2) {
                str6 = "pilot_file";
            } else if (i4 == 1) {
                str6 = LiveAudienceAvatarConfig.DEFAULT;
            } else if (i4 != 0) {
                str6 = "";
            }
            map.put("vs_episode_sub_type", str6);
        }
        if (LIZ().length() > 0) {
            int i5 = this.LJJIIZ;
            if (i5 == 1) {
                str4 = "living";
            } else if (i5 == 2) {
                str4 = "premiere_ing";
            } else if (this.LJJIJIIJIL != 2) {
                str4 = "";
            } else {
                str4 = "last_content";
            }
            map.put("vs_play_status", str4);
        }
        long j = this.LJIIL;
        if (j >= 0) {
            map.put("vs_watch_record", String.valueOf(j));
        }
        if (this.LJIIJJI.length() > 0) {
            map.put("vs_has_chase_record", this.LJIIJJI);
        }
        if (this.LJIIIIZZ.length() > 0) {
            map.put("vs_from_episode_id", this.LJIIIIZZ);
        }
        if (this.LJIIIZ.length() > 0) {
            map.put("vs_from_module_name", this.LJIIIZ);
        }
        if (this.LJIIJ.length() > 0) {
            map.put("vs_extension_type", this.LJIIJ);
        }
        if (this.LJJIIJ.length() > 0) {
            map.put("vs_bottom_bar_start_type", this.LJJIIJ);
        }
        int i6 = this.LJIILIIL;
        if (i6 >= 0) {
            if (i6 != 0 && i6 != 6) {
                str3 = "portrait";
            } else {
                str3 = "landscape";
            }
            map.put("vs_screen_type", str3);
        }
        if (this.LJIILJJIL.length() > 0) {
            map.put("search_params", this.LJIILJJIL);
        }
        int i7 = this.LJIILL;
        if (i7 >= 0) {
            map.put("vs_is_auto_premiere2record", String.valueOf(i7));
        }
        if (this.LJJIJIL.length() > 0) {
            map.put("enter_from_merge", this.LJJIJIL);
        }
        int i8 = this.LJJIJL;
        String str7 = ProfileManager.VERSION;
        if (i8 >= 0) {
            if (i8 != 2) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("vs_is_portraid_content", obj);
        }
        if (!Intrinsics.areEqual(this.LJIILLIIL, "")) {
            map.put("order", this.LJIILLIIL);
        }
        if (!Intrinsics.areEqual(this.LJIIZILJ, "")) {
            map.put("drawer_page", this.LJIIZILJ);
        }
        if (!Intrinsics.areEqual(this.LJJIIZI, "")) {
            map.put("episode_title", this.LJJIIZI);
        }
        if (this.LJIL.length() > 0) {
            map.put("vs_machine_id", this.LJIL);
        }
        if (this.LJJ.length() > 0) {
            map.put("vs_machine_type", this.LJJ);
        }
        if (this.LJJIIJZLJL.length() > 0) {
            map.put("vs_medium_type", this.LJJIIJZLJL);
        }
        if (this.LJJIJLIJ.length() > 0) {
            map.put("vs_highlight_label", this.LJJIJLIJ);
        }
        map.put("vs_comment_style", String.valueOf(0));
        map.put("vs_comment_switcher", String.valueOf(false));
        map.put("is_official_account", "0");
        if (this.LJIILIIL == 1) {
            str7 = "0";
        }
        map.put("is_hor", str7);
        return map;
    }

    public static final class Companion {
        public static VSRoomLog LIZ(SlimRoom room) {
            String str;
            long j;
            int i;
            int i2;
            int i3;
            EpisodeMod episodeMod;
            EpisodeMod episodeMod2;
            EpisodeMod episodeMod3;
            EpisodeMod episodeMod4;
            String str2;
            Intrinsics.checkNotNullParameter(room, "room");
            VSRoomLog vSRoomLog = new VSRoomLog();
            EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
            String str3 = "";
            if (episodeExtraInfo == null || (str = episodeExtraInfo.itemId) == null) {
                str = "";
            }
            vSRoomLog.LIZJ = str;
            String strValueOf = String.valueOf(room.getId());
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            vSRoomLog.LIZLLL = strValueOf;
            String ownerUserId = room.getOwnerUserId();
            Intrinsics.checkNotNullExpressionValue(ownerUserId, "getOwnerUserId(...)");
            vSRoomLog.LJFF = ownerUserId;
            EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
            if (episodeExtraInfo2 != null && (str2 = episodeExtraInfo2.seasonId) != null) {
                str3 = str2;
            }
            vSRoomLog.LJI = str3;
            EpisodeExtraInfo episodeExtraInfo3 = room.episodeExtra;
            if (episodeExtraInfo3 != null) {
                j = episodeExtraInfo3.id;
            } else {
                j = -1;
            }
            String strValueOf2 = String.valueOf(j);
            Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
            vSRoomLog.LJ = strValueOf2;
            EpisodeExtraInfo episodeExtraInfo4 = room.episodeExtra;
            int i4 = -1;
            if (episodeExtraInfo4 != null && (episodeMod4 = episodeExtraInfo4.episodeMod) != null) {
                i = episodeMod4.episodeStage;
            } else {
                i = -1;
            }
            vSRoomLog.LJJIIZ = i;
            if (episodeExtraInfo4 != null && (episodeMod3 = episodeExtraInfo4.episodeMod) != null) {
                i2 = episodeMod3.episodeType;
            } else {
                i2 = -1;
            }
            vSRoomLog.LJJIJ = i2;
            if (episodeExtraInfo4 != null && (episodeMod2 = episodeExtraInfo4.episodeMod) != null) {
                i3 = episodeMod2.episodeSubType;
            } else {
                i3 = -1;
            }
            vSRoomLog.LJJIJIIJI = i3;
            if (episodeExtraInfo4 != null && (episodeMod = episodeExtraInfo4.episodeMod) != null) {
                i4 = episodeMod.episodeRecordType;
            }
            vSRoomLog.LJJIJIIJIL = i4;
            return vSRoomLog;
        }

        public static VSRoomLog LIZIZ(Episode episode) {
            int i;
            int i2;
            int i3;
            String str;
            Intrinsics.checkNotNullParameter(episode, "episode");
            VSRoomLog vSRoomLog = new VSRoomLog();
            String str2 = episode.itemId;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            vSRoomLog.LIZJ = str2;
            String strValueOf = String.valueOf(episode.roomId);
            if (strValueOf == null) {
                strValueOf = "";
            }
            vSRoomLog.LIZLLL = strValueOf;
            String strValueOf2 = String.valueOf(episode.getIdExt());
            Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
            vSRoomLog.LJ = strValueOf2;
            String strLIZ = C1708206fl.LIZ(episode);
            Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
            vSRoomLog.LJFF = strLIZ;
            String str4 = episode.seasonId;
            if (str4 != null) {
                str3 = str4;
            }
            vSRoomLog.LJI = str3;
            EpisodeMod episodeMod = episode.episodeMod;
            int i4 = -1;
            if (episodeMod != null) {
                i = episodeMod.episodeStage;
            } else {
                i = -1;
            }
            vSRoomLog.LJJIIZ = i;
            if (episodeMod != null) {
                i2 = episodeMod.episodeType;
            } else {
                i2 = -1;
            }
            vSRoomLog.LJJIJ = i2;
            if (episodeMod != null) {
                i3 = episodeMod.episodeSubType;
            } else {
                i3 = -1;
            }
            vSRoomLog.LJJIJIIJI = i3;
            if (episodeMod != null) {
                i4 = episodeMod.episodeRecordType;
            }
            vSRoomLog.LJJIJIIJIL = i4;
            if (episode.isStreamVideoType()) {
                str = "instant_replay";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            vSRoomLog.LJJIIJZLJL = str;
            return vSRoomLog;
        }

        public final VSRoomLog buildVSRoomLog(IRoom room) {
            String itemId;
            long jLongValue;
            int i;
            int i2;
            int i3;
            BaseEpisodeMod realMod;
            BaseEpisodeMod realMod2;
            BaseEpisodeMod realMod3;
            BaseEpisodeMod realMod4;
            Long id;
            String strSeasonId;
            Intrinsics.checkNotNullParameter(room, "room");
            VSRoomLog vSRoomLog = new VSRoomLog();
            IEpisodeExtraInfo episodeExtra = room.getEpisodeExtra();
            String str = "";
            if (episodeExtra == null || (itemId = episodeExtra.getItemId()) == null) {
                itemId = "";
            }
            vSRoomLog.LIZJ = itemId;
            String strValueOf = String.valueOf(room.getId());
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            vSRoomLog.LIZLLL = strValueOf;
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            vSRoomLog.LJFF = ownerUserIdString;
            IEpisodeExtraInfo episodeExtra2 = room.getEpisodeExtra();
            if (episodeExtra2 != null && (strSeasonId = episodeExtra2.seasonId()) != null) {
                str = strSeasonId;
            }
            vSRoomLog.LJI = str;
            IEpisodeExtraInfo episodeExtra3 = room.getEpisodeExtra();
            if (episodeExtra3 != null && (id = episodeExtra3.getId()) != null) {
                jLongValue = id.longValue();
            } else {
                jLongValue = -1;
            }
            String strValueOf2 = String.valueOf(jLongValue);
            Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
            vSRoomLog.LJ = strValueOf2;
            IEpisodeExtraInfo episodeExtra4 = room.getEpisodeExtra();
            int i4 = -1;
            if (episodeExtra4 != null && (realMod4 = episodeExtra4.getRealMod()) != null) {
                i = realMod4.episodeStage;
            } else {
                i = -1;
            }
            vSRoomLog.LJJIIZ = i;
            IEpisodeExtraInfo episodeExtra5 = room.getEpisodeExtra();
            if (episodeExtra5 != null && (realMod3 = episodeExtra5.getRealMod()) != null) {
                i2 = realMod3.episodeType;
            } else {
                i2 = -1;
            }
            vSRoomLog.LJJIJ = i2;
            IEpisodeExtraInfo episodeExtra6 = room.getEpisodeExtra();
            if (episodeExtra6 != null && (realMod2 = episodeExtra6.getRealMod()) != null) {
                i3 = realMod2.episodeSubType;
            } else {
                i3 = -1;
            }
            vSRoomLog.LJJIJIIJI = i3;
            IEpisodeExtraInfo episodeExtra7 = room.getEpisodeExtra();
            if (episodeExtra7 != null && (realMod = episodeExtra7.getRealMod()) != null) {
                i4 = realMod.episodeRecordType;
            }
            vSRoomLog.LJJIJIIJIL = i4;
            LiveVSLog.p.getClass();
            vSRoomLog.LJJIJL = C930870aDq.LIZLLL(room);
            return vSRoomLog;
        }
    }
}
