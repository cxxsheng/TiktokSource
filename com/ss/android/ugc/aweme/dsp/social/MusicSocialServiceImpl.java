package com.ss.android.ugc.aweme.dsp.social;

import X.C02GB;
import X.C1052020dNF;
import X.C1339440kqp;
import X.C2197561Asp;
import X.C2370061HjN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.abtest.bean.DisableMiniDiversion;
import com.ss.android.ugc.aweme.apibean.CommentBarAnchor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.dsp.settings.MusicTopBarPretitleConfig;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class MusicSocialServiceImpl implements IMusicSocialService {
    public static volatile MusicSocialServiceImpl LIZ;

    public static MusicSocialServiceImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (MusicSocialServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MusicSocialServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IMusicSocialService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicSocialService.class, false);
        if (serviceFromMap != null) {
            return (IMusicSocialService) serviceFromMap;
        }
        return LJIIIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.social.IMusicSocialService
    public final CommentBarAnchor LJ(CommentRoot commentRoot) {
        Track track;
        if (!(commentRoot instanceof CommentRoot) || commentRoot == null) {
            return null;
        }
        T t2 = commentRoot.LIZJ;
        if ((t2 instanceof Track) && (track = (Track) t2) != null) {
            return LIZ(track);
        }
        return LIZIZ(C1052020dNF.LIZIZ(commentRoot));
    }

    @Override // com.ss.android.ugc.aweme.dsp.social.IMusicSocialService
    public final CommentBarAnchor LIZIZ(Aweme aweme) {
        Music music;
        String extra;
        if (aweme != null && (music = aweme.getMusic()) != null && (extra = music.getExtra()) != null) {
            try {
                return (CommentBarAnchor) GsonUtil.getGson().fromJson(JSONObjectProtectorUtils.getString(new JSONObject(extra), "comment_bar_anchor"), CommentBarAnchor.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.so.mus80", "gcom1barancfaw", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.dsp.social.IMusicSocialService
    public final String LJFF(Integer num) {
        if (num == null) {
            return "";
        }
        num.intValue();
        if ((num.intValue() & 32) == 32) {
            return "debut";
        }
        if ((num.intValue() & 64) != 64) {
            return "";
        }
        return "high_quality";
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027 A[PHI: r3
      0x0027: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:6:0x000a, B:4:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.dsp.social.IMusicSocialService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJII(com.ss.android.ugc.aweme.apibean.CommentBarAnchor r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L8
            java.lang.String r3 = r5.getMusicName()
            if (r3 != 0) goto L27
        L8:
            java.lang.String r3 = ""
            if (r5 != 0) goto L27
            r2 = 0
        Ld:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r2)
            if (r0 == 0) goto L26
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            r0 = 45
            r1.append(r0)
            r1.append(r2)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L26:
            return r3
        L27:
            java.lang.String r2 = r5.getAuthor()
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dsp.social.MusicSocialServiceImpl.LJII(com.ss.android.ugc.aweme.apibean.CommentBarAnchor):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.dsp.social.IMusicSocialService
    public final CommentBarAnchor LIZ(Track track) {
        String formatUri;
        Intrinsics.checkNotNullParameter(track, "track");
        CommentBarAnchor commentBarAnchor = new CommentBarAnchor();
        commentBarAnchor.setLunaSongId(track.getId());
        commentBarAnchor.setMediaType(NetMediaType.TRACK.getServerValue());
        commentBarAnchor.setAuthor(track.getAllArtistName("\u200b, "));
        commentBarAnchor.setMusicName(track.getName());
        UrlInfo urlCover = track.getAlbum().getUrlCover();
        if (urlCover == null || (formatUri = urlCover.getFormatUri(new C2370061HjN())) == null) {
            formatUri = "";
        }
        commentBarAnchor.setCoverUrls(CollectionsKt__CollectionsJVMKt.listOf(formatUri));
        commentBarAnchor.setPreTitle((String) MusicTopBarPretitleConfig.LIZ.getValue());
        return commentBarAnchor;
    }

    public static void LJIIJ(CommentBarAnchor commentBarAnchor) {
        String str;
        DspBaseHelper.LJIIJ().LJ();
        C02GB c02gb = C02GB.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String lunaSongId = commentBarAnchor.getLunaSongId();
        String str2 = "";
        if (lunaSongId == null) {
            lunaSongId = "";
        }
        eventMapBuilderNewBuilder.appendParam("luna_sid", lunaSongId);
        String author = commentBarAnchor.getAuthor();
        if (author == null) {
            author = "";
        }
        eventMapBuilderNewBuilder.appendParam("author", author);
        Object hitStrategy = commentBarAnchor.getHitStrategy();
        if (hitStrategy == null) {
            hitStrategy = "";
        }
        eventMapBuilderNewBuilder.appendParam("hitStrategy", hitStrategy);
        String preTitle = commentBarAnchor.getPreTitle();
        if (preTitle == null) {
            preTitle = "";
        }
        eventMapBuilderNewBuilder.appendParam("title_pre", preTitle);
        String musicDetailClipId = commentBarAnchor.getMusicDetailClipId();
        if (musicDetailClipId == null) {
            musicDetailClipId = "";
        }
        eventMapBuilderNewBuilder.appendParam("music_detail_clip_id", musicDetailClipId);
        String musicName = commentBarAnchor.getMusicName();
        if (musicName != null) {
            str2 = musicName;
        }
        eventMapBuilderNewBuilder.appendParam("music_name", str2);
        eventMapBuilderNewBuilder.appendParam("is_install_luna", DspBaseHelper.LJIIJ().LJFF(false) ? 1 : 0);
        if (DspBaseHelper.LJIIJ().LIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_downloaded_luna", str);
        c02gb.onEvent("comment_guide_luna_entry_show_failed", eventMapBuilderNewBuilder.builder());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.social.IMusicSocialService
    public final boolean LIZJ(CommentRoot commentRoot, MusicAndSearchTopBarPriority priority) {
        Track track;
        String musicName;
        Intrinsics.checkNotNullParameter(commentRoot, "commentRoot");
        Intrinsics.checkNotNullParameter(priority, "priority");
        T t2 = commentRoot.LIZJ;
        if (t2 instanceof Track) {
            track = (Track) t2;
        } else {
            track = null;
        }
        if (track != null) {
            if (DisableMiniDiversion.LIZIZ()) {
                return false;
            }
            CommentBarAnchor commentBarAnchorLIZ = LIZ(track);
            String preTitle = commentBarAnchorLIZ.getPreTitle();
            if (preTitle != null && preTitle.length() != 0 && (musicName = commentBarAnchorLIZ.getMusicName()) != null && musicName.length() != 0) {
                String lunaSongId = commentBarAnchorLIZ.getLunaSongId();
                if (lunaSongId != null && lunaSongId.length() != 0) {
                    return true;
                }
                LJIIJ(commentBarAnchorLIZ);
                return false;
            }
            LJIIJ(commentBarAnchorLIZ);
            return false;
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        if (awemeLIZIZ == null) {
            return false;
        }
        return LJI(awemeLIZIZ, priority);
    }

    @Override // com.ss.android.ugc.aweme.dsp.social.IMusicSocialService
    public final boolean LJI(Aweme aweme, MusicAndSearchTopBarPriority priority) {
        MusicAndSearchTopBarPriority musicAndSearchTopBarPriority;
        String musicName;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String openUrl;
        Integer type;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(priority, "priority");
        CommentBarAnchor commentBarAnchorLIZIZ = LIZIZ(aweme);
        if (commentBarAnchorLIZIZ == null) {
            return false;
        }
        int iLJ = DspMusicSettings.LJIIJ().LJ();
        if (iLJ != 0) {
            if (iLJ != 1) {
                musicAndSearchTopBarPriority = MusicAndSearchTopBarPriority.UnKnow;
            } else {
                musicAndSearchTopBarPriority = MusicAndSearchTopBarPriority.SearchHigh;
            }
        } else {
            musicAndSearchTopBarPriority = MusicAndSearchTopBarPriority.MusicHigh;
        }
        if (musicAndSearchTopBarPriority != MusicAndSearchTopBarPriority.UnKnow && priority == musicAndSearchTopBarPriority) {
            if (commentBarAnchorLIZIZ.getCommentAnchorType() == 1) {
                String musicName2 = commentBarAnchorLIZIZ.getMusicName();
                if (musicName2 != null && musicName2.length() != 0) {
                    if (commentBarAnchorLIZIZ.isOpenUrl()) {
                        if (aweme.getAnchorInfo() != null) {
                            AnchorInfo anchorInfo = aweme.getAnchorInfo();
                            if ((anchorInfo == null || (type = anchorInfo.getType()) == null || type.intValue() != 13006) && ((openUrl = commentBarAnchorLIZIZ.getOpenUrl()) == null || openUrl.length() == 0)) {
                                LJIIJ(commentBarAnchorLIZIZ);
                                return false;
                            }
                        } else {
                            CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
                            if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && commonAnchorBasicInfoStruct.type == 13006) {
                                return true;
                            }
                            String openUrl2 = commentBarAnchorLIZIZ.getOpenUrl();
                            if (openUrl2 == null || openUrl2.length() == 0) {
                                LJIIJ(commentBarAnchorLIZIZ);
                                return false;
                            }
                        }
                    } else {
                        String lunaSongId = commentBarAnchorLIZIZ.getLunaSongId();
                        if (lunaSongId == null || lunaSongId.length() == 0) {
                            LJIIJ(commentBarAnchorLIZIZ);
                            return false;
                        }
                    }
                } else {
                    LJIIJ(commentBarAnchorLIZIZ);
                    return false;
                }
            } else {
                String preTitle = commentBarAnchorLIZIZ.getPreTitle();
                if (preTitle != null && preTitle.length() != 0 && (musicName = commentBarAnchorLIZIZ.getMusicName()) != null && musicName.length() != 0) {
                    String lunaSongId2 = commentBarAnchorLIZIZ.getLunaSongId();
                    if (lunaSongId2 == null || lunaSongId2.length() == 0) {
                        LJIIJ(commentBarAnchorLIZIZ);
                        return false;
                    }
                } else {
                    LJIIJ(commentBarAnchorLIZIZ);
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.dsp.social.IMusicSocialService
    public final void LIZLLL(CommentRoot commentRoot, String str) {
        Track track;
        boolean z;
        String groupIdForMob;
        String mid;
        String logMetaSongId;
        String logMVId;
        String mediaType;
        Integer hitStrategy;
        int commentAnchorType;
        String strRelease;
        String authorUid;
        Integer hitStrategy2;
        Long hitStrategyV2;
        Music music;
        String groupIdForMob2;
        String mid2;
        String authorUid2;
        AnchorInfo anchorInfo;
        Music music2;
        String str2 = str;
        if ((commentRoot instanceof CommentRoot) && commentRoot != null) {
            T t2 = commentRoot.LIZJ;
            if (t2 instanceof Track) {
                track = (Track) t2;
            } else {
                track = null;
            }
            String str3 = "";
            String str4 = ProfileManager.VERSION;
            if (track != null) {
                CommentBarAnchor commentBarAnchorLIZ = LIZ(track);
                DspBaseHelper.LJIIJ().LJ();
                C02GB c02gb = C02GB.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (str2 != null) {
                    str3 = str2;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str3);
                eventMapBuilderNewBuilder.appendParam("page", UGCMonitor.EVENT_COMMENT);
                eventMapBuilderNewBuilder.appendParam("meta_song_id", track.getId());
                eventMapBuilderNewBuilder.appendParam("video_type", LJFF(commentBarAnchorLIZ.getHitStrategy()));
                eventMapBuilderNewBuilder.appendParam("words_position", 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(commentBarAnchorLIZ.getPreTitle());
                sb.append(':');
                sb.append(LJII(commentBarAnchorLIZ));
                eventMapBuilderNewBuilder.appendParam("words_content", StringBuilderCache.release(sb));
                eventMapBuilderNewBuilder.appendParam("is_install_luna", DspBaseHelper.LJIIJ().LJFF(false) ? 1 : 0);
                if (!DspBaseHelper.LJIIJ().LIZ()) {
                    str4 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_downloaded_luna", str4);
                eventMapBuilderNewBuilder.appendParam("active_pop_status", C2197561Asp.LIZIZ());
                C1339440kqp.LIZIZ(eventMapBuilderNewBuilder, commentBarAnchorLIZ.getHitStrategy());
                C1339440kqp.LIZJ(eventMapBuilderNewBuilder, commentBarAnchorLIZ.getHitStrategyV2());
                c02gb.onEvent("trending_music_show", eventMapBuilderNewBuilder.builder());
                return;
            }
            Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            CommentBarAnchor commentBarAnchorLIZIZ = LIZIZ(awemeLIZIZ);
            if (commentBarAnchorLIZIZ != null && commentBarAnchorLIZIZ.isOpenUrl()) {
                z = true;
            } else {
                z = false;
            }
            if (z && commentBarAnchorLIZIZ.getOpenUrl() == null) {
                DspBaseHelper.LJIIJ().LJ();
                C02GB c02gb2 = C02GB.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("anchor_type", "custom_task");
                eventMapBuilderNewBuilder2.appendParam("star_anchor_type", "star_song_comment_bar_star_page");
                if (str2 == null) {
                    str2 = "";
                }
                eventMapBuilderNewBuilder2.appendParam("enter_from", str2);
                eventMapBuilderNewBuilder2.appendParam("page", UGCMonitor.EVENT_COMMENT);
                if (awemeLIZIZ == null || (groupIdForMob2 = awemeLIZIZ.getGroupIdForMob()) == null) {
                    groupIdForMob2 = "";
                }
                eventMapBuilderNewBuilder2.appendParam("group_id", groupIdForMob2);
                if (awemeLIZIZ == null || (music2 = awemeLIZIZ.getMusic()) == null || (mid2 = music2.getMid()) == null) {
                    mid2 = "";
                }
                eventMapBuilderNewBuilder2.appendParam("music_id", mid2);
                eventMapBuilderNewBuilder2.appendParam("meta_song_id", commentBarAnchorLIZIZ.getLogMetaSongId());
                if (awemeLIZIZ == null || (authorUid2 = awemeLIZIZ.getAuthorUid()) == null) {
                    authorUid2 = "";
                }
                eventMapBuilderNewBuilder2.appendParam("author_id", authorUid2);
                eventMapBuilderNewBuilder2.appendParam("is_install_luna", DspBaseHelper.LJIIJ().LJFF(false) ? 1 : 0);
                if (!DspBaseHelper.LJIIJ().LIZ()) {
                    str4 = "0";
                }
                eventMapBuilderNewBuilder2.appendParam("is_downloaded_luna", str4);
                C1339440kqp.LIZIZ(eventMapBuilderNewBuilder2, commentBarAnchorLIZIZ.getHitStrategy());
                C1339440kqp.LIZJ(eventMapBuilderNewBuilder2, commentBarAnchorLIZIZ.getHitStrategyV2());
                if (awemeLIZIZ != null) {
                    anchorInfo = awemeLIZIZ.getAnchorInfo();
                } else {
                    anchorInfo = null;
                }
                C1339440kqp.LIZ(eventMapBuilderNewBuilder2, anchorInfo);
                c02gb2.onEvent("anchor_entrance_show", eventMapBuilderNewBuilder2.builder());
                return;
            }
            DspBaseHelper.LJIIJ().LJ();
            C02GB c02gb3 = C02GB.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder3.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder3.appendParam("page", UGCMonitor.EVENT_COMMENT);
            if (awemeLIZIZ == null || (groupIdForMob = awemeLIZIZ.getGroupIdForMob()) == null) {
                groupIdForMob = "";
            }
            eventMapBuilderNewBuilder3.appendParam("group_id", groupIdForMob);
            if (awemeLIZIZ == null || (music = awemeLIZIZ.getMusic()) == null || (mid = music.getMid()) == null) {
                mid = "";
            }
            eventMapBuilderNewBuilder3.appendParam("music_id", mid);
            if (commentBarAnchorLIZIZ == null || (logMetaSongId = commentBarAnchorLIZIZ.getLogMetaSongId()) == null) {
                logMetaSongId = "";
            }
            eventMapBuilderNewBuilder3.appendParam("meta_song_id", logMetaSongId);
            if (commentBarAnchorLIZIZ == null || (logMVId = commentBarAnchorLIZIZ.getLogMVId()) == null) {
                logMVId = "";
            }
            eventMapBuilderNewBuilder3.appendParam("mv_id", logMVId);
            if (commentBarAnchorLIZIZ == null || (mediaType = commentBarAnchorLIZIZ.getMediaType()) == null) {
                mediaType = "";
            }
            eventMapBuilderNewBuilder3.appendParam("media_type", mediaType);
            if (commentBarAnchorLIZIZ != null) {
                hitStrategy = commentBarAnchorLIZIZ.getHitStrategy();
            } else {
                hitStrategy = null;
            }
            eventMapBuilderNewBuilder3.appendParam("video_type", LJFF(hitStrategy));
            if (commentBarAnchorLIZIZ != null) {
                commentAnchorType = commentBarAnchorLIZIZ.getCommentAnchorType();
            } else {
                commentAnchorType = 0;
            }
            eventMapBuilderNewBuilder3.appendParam("comment_anchor_type", commentAnchorType);
            eventMapBuilderNewBuilder3.appendParam("words_position", 0);
            if (commentBarAnchorLIZIZ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(commentBarAnchorLIZIZ.getPreTitle());
                sb2.append(':');
                sb2.append(LJII(commentBarAnchorLIZIZ));
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = null;
            }
            eventMapBuilderNewBuilder3.appendParam("words_content", strRelease);
            if (awemeLIZIZ == null || (authorUid = awemeLIZIZ.getAuthorUid()) == null) {
                authorUid = "";
            }
            eventMapBuilderNewBuilder3.appendParam("author_id", authorUid);
            eventMapBuilderNewBuilder3.appendParam("is_install_luna", DspBaseHelper.LJIIJ().LJFF(false) ? 1 : 0);
            if (!DspBaseHelper.LJIIJ().LIZ()) {
                str4 = "0";
            }
            eventMapBuilderNewBuilder3.appendParam("is_downloaded_luna", str4);
            eventMapBuilderNewBuilder3.appendParam("active_pop_status", C2197561Asp.LIZIZ());
            if (commentBarAnchorLIZIZ != null) {
                hitStrategy2 = commentBarAnchorLIZIZ.getHitStrategy();
            } else {
                hitStrategy2 = null;
            }
            C1339440kqp.LIZIZ(eventMapBuilderNewBuilder3, hitStrategy2);
            if (commentBarAnchorLIZIZ != null) {
                hitStrategyV2 = commentBarAnchorLIZIZ.getHitStrategyV2();
            } else {
                hitStrategyV2 = null;
            }
            C1339440kqp.LIZJ(eventMapBuilderNewBuilder3, hitStrategyV2);
            if (commentBarAnchorLIZIZ != null && commentBarAnchorLIZIZ.isOpenUrl()) {
                C1339440kqp.LIZLLL(commentBarAnchorLIZIZ.getOpenUrl(), eventMapBuilderNewBuilder3);
            }
            c02gb3.onEvent("trending_music_show", eventMapBuilderNewBuilder3.builder());
        }
    }
}
