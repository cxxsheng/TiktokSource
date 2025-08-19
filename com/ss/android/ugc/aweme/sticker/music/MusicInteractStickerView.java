package com.ss.android.ugc.aweme.sticker.music;

import X.C0XNL;
import X.C0YR2;
import X.C1067490dmC;
import X.C1318760kJT;
import X.C1332430kfW;
import X.C1337590knq;
import X.C1338700kpd;
import X.C1338990kq6;
import X.C1339290kqa;
import X.C1347450l3k;
import X.C1347480l3n;
import X.C1348200l4x;
import X.C1665620tKv;
import X.C16EO;
import X.C1754240vdr;
import X.C1994307ko;
import X.C21629419e5;
import X.C21629519e6;
import X.C427220GiL;
import X.C562730LvQ;
import X.C8398039t;
import X.InterfaceC1067480dmB;
import X.InterfaceC1665500tKj;
import X.InterfaceC1666970tN6;
import X.InterfaceC1992507kW;
import Y.ACListenerS65S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.PAGE;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.MusicAnchorType;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.metrics.EnterMusicDetailEvent;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityDataProxy;
import com.ss.android.ugc.aweme.music.service.MusicExperimentService;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.music.MusicInteractStickerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AudioStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.MusicStickerStruct;
import com.ss.ugc.aweme.RelatedMusicAnchorStruct;
import com.ss.ugc.aweme.VideoTagStruct;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class MusicInteractStickerView extends FrameLayout implements InterfaceC1665500tKj {
    public InteractStickerStruct a;
    public InteractSceneType b;
    public InteractStickerParams c;
    public Aweme d;
    public final Lazy e;

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    public final Aweme getAweme() {
        return this.d;
    }

    public final InteractStickerStruct getData() {
        return this.a;
    }

    public final InteractSceneType getInteractSceneType() {
        return this.b;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.c;
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.a;
    }

    private final ICommonFeedService getFeedService() {
        return (ICommonFeedService) this.e.getValue();
    }

    public final VideoItemParams getVideoItemParams() {
        Object objTryGetCurVideoItemParams;
        FragmentActivity fragmentActivity;
        ICommonFeedService feedService;
        Context context = getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (feedService = getFeedService()) != null) {
            objTryGetCurVideoItemParams = feedService.tryGetCurVideoItemParams(fragmentActivity);
        } else {
            objTryGetCurVideoItemParams = null;
        }
        if (!(objTryGetCurVideoItemParams instanceof VideoItemParams)) {
            return null;
        }
        return (VideoItemParams) objTryGetCurVideoItemParams;
    }

    public final void setAweme(Aweme aweme) {
        this.d = aweme;
    }

    public final void setData(InteractStickerStruct interactStickerStruct) {
        this.a = interactStickerStruct;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.c = interactStickerParams;
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setInteractSceneType(InteractSceneType interactSceneType) {
        Intrinsics.checkNotNullParameter(interactSceneType, "<set-?>");
        this.b = interactSceneType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicInteractStickerView(Context context) {
        super(context, null, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = InteractSceneType.INTERACT;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(524));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.mu.MusicInteractStickerView", "com_ss_android_ugc_aweme_sticker_music_MusicInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v190 */
    /* JADX WARN: Type inference failed for: r0v60 */
    /* JADX WARN: Type inference failed for: r0v61, types: [int] */
    public final void LIZ(Music music, Music music2, long j) {
        VideoItemParams videoItemParams;
        String queryParameter;
        RelatedMusicAnchorStruct relatedMusicAnchorStruct;
        String str;
        AVUploadMiscInfoStruct uploadMiscInfoStruct;
        String aid;
        int videoLength;
        String stickerIDs;
        String str2;
        List<VideoTagStruct> list;
        int awemeType;
        boolean zBooleanValue;
        String aid2;
        Music music3;
        String strLIZIZ;
        String aid3;
        ?? IsForwardAweme;
        String repostFromGroupId;
        String repostFromUserId;
        boolean z;
        Map<String, String> mapLIZLLL;
        Integer numValueOf;
        Video video;
        boolean z2;
        AudioStruct audioStruct;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        Object mobService;
        HashMap<String, String> logExtra;
        InteractStickerStruct flashMobSticker;
        FlashMobInfoStruct flashMobInfoStruct;
        int iIntValue;
        String str3;
        Integer intOrNull;
        User author;
        Boolean isMixUser;
        String customizedPropInfo;
        Video video2;
        if (music != null && (videoItemParams = getVideoItemParams()) != null) {
            C1347450l3k c1347450l3k = C1347450l3k.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            Aweme aweme = this.d;
            ALambdaS912S0100000_28 aLambdaS912S0100000_28 = new ALambdaS912S0100000_28(this, 372);
            c1347450l3k.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            C1318760kJT c1318760kJT = videoItemParams.mDataCenter;
            int pageType = videoItemParams.getPageType();
            String eventType = videoItemParams.getEventType();
            MatchedSongStruct matchedSongStructValid = music.getMatchedSongStructValid();
            if (matchedSongStructValid == null || (queryParameter = matchedSongStructValid.getSongId()) == null) {
                if (aweme == null || (relatedMusicAnchorStruct = aweme.relatedMusicAnchor) == null || (str = relatedMusicAnchorStruct.schemaUrl) == null) {
                    queryParameter = "";
                } else {
                    try {
                        queryParameter = Uri.parse(str).getQueryParameter("meta_song_id");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.mus46", "tmudet", "java/lang/Exception", ProfileManager.VERSION);
                        String str4 = String.format("meta_song_id parsing failed at %s", Arrays.copyOf(new Object[]{C1347450l3k.LIZ}, 1));
                        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                        EnsureManager.ensureNotReachHere(str4);
                    }
                }
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Intrinsics.checkNotNull(eventType);
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Integer numValueOf2 = null;
            if (aweme != null) {
                uploadMiscInfoStruct = aweme.getUploadMiscInfoStruct();
            } else {
                uploadMiscInfoStruct = null;
            }
            C1332430kfW c1332430kfW = MusicDetailActivityDataProxy.Companion;
            c1332430kfW.getClass();
            C1338700kpd c1338700kpdLIZIZ = C1332430kfW.LIZIZ("feed cover");
            String mid = music.getMid();
            if (mid == null) {
                mid = "";
            }
            c1338700kpdLIZIZ.LJIIL(mid);
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1338700kpdLIZIZ.LIZ(aid);
            c1338700kpdLIZIZ.LJI(eventType);
            if (aweme != null && (video2 = aweme.getVideo()) != null) {
                videoLength = video2.getVideoLength();
            } else {
                videoLength = -1;
            }
            Bundle bundle = c1338700kpdLIZIZ.LIZ;
            c1332430kfW.getClass();
            String[] strArr = MusicDetailActivityDataProxy.intentKeys;
            bundle.putInt(strArr[24], videoLength);
            if (aweme != null) {
                stickerIDs = aweme.getStickerIDs();
            } else {
                stickerIDs = null;
            }
            c1338700kpdLIZIZ.LJIILLIIL(stickerIDs);
            if (aweme != null) {
                str2 = aweme.effectSocialData;
            } else {
                str2 = null;
            }
            c1338700kpdLIZIZ.LIZLLL(str2);
            if (aweme != null && (customizedPropInfo = aweme.getCustomizedPropInfo()) != null) {
                Bundle bundle2 = c1338700kpdLIZIZ.LIZ;
                c1332430kfW.getClass();
                bundle2.putString(strArr[17], customizedPropInfo);
            }
            c1338700kpdLIZIZ.LJIILJJIL(string);
            c1338700kpdLIZIZ.LJIIJJI(music.getOwnerId());
            if (aweme != null) {
                list = aweme.videoTag;
            } else {
                list = null;
            }
            c1338700kpdLIZIZ.LJIJJ(list);
            if (aweme != null) {
                awemeType = aweme.getAwemeType();
            } else {
                awemeType = 0;
            }
            c1338700kpdLIZIZ.LIZIZ(awemeType);
            if (aweme != null && (author = aweme.getAuthor()) != null && (isMixUser = author.getIsMixUser()) != null) {
                zBooleanValue = isMixUser.booleanValue();
            } else {
                zBooleanValue = true;
            }
            c1338700kpdLIZIZ.LJIIIIZZ(zBooleanValue);
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            c1338700kpdLIZIZ.LJII(aid2);
            c1338700kpdLIZIZ.LJFF(Long.valueOf(j));
            if (Intrinsics.areEqual(music, music2)) {
                music3 = music;
            } else {
                music3 = null;
            }
            c1338700kpdLIZIZ.LIZJ(music3);
            if (EventTrackingUtils.getSearchParamsFromPipeline(aweme, activity) != null) {
                c1338700kpdLIZIZ.LJIILL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(EventTrackingUtils.getSearchParamsFromPipeline(aweme, activity)));
            }
            if (Intrinsics.areEqual("general_search", eventType) || Intrinsics.areEqual("search_result", eventType)) {
                try {
                    c1338700kpdLIZIZ.LJIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("search_related", "music")));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ut.mus46", "groutmudetbui", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            c1338700kpdLIZIZ.LJIILIIL(eventType);
            Bundle bundle3 = c1338700kpdLIZIZ.LIZ;
            MusicDetailActivityDataProxy.Companion.getClass();
            bundle3.putString(MusicDetailActivityDataProxy.intentKeys[27], eventType);
            C1347480l3n.LIZ(c1338700kpdLIZIZ, aweme);
            if (!Intrinsics.areEqual(music, music2)) {
                C1347480l3n.LIZIZ(c1338700kpdLIZIZ, aweme);
                if (uploadMiscInfoStruct != null && (str3 = uploadMiscInfoStruct.musicBeginTime) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                Bundle bundle4 = c1338700kpdLIZIZ.LIZ;
                MusicDetailActivityDataProxy.Companion.getClass();
                bundle4.putInt(MusicDetailActivityDataProxy.intentKeys[25], iIntValue);
            }
            C1347480l3n.LIZJ(c1338700kpdLIZIZ, aweme);
            c1338700kpdLIZIZ.LJ("music_sticker");
            c1338700kpdLIZIZ.LJIIZILJ("music_sticker");
            c1338700kpdLIZIZ.LJIIJ(queryParameter);
            aLambdaS912S0100000_28.invoke(c1338700kpdLIZIZ);
            C1337590knq.LIZIZ(1, true);
            if (c1318760kJT != null) {
                c1318760kJT.bl1(new C21629419e5(35, aweme), "feed_internal_event");
            }
            C1347480l3n.LJIIJ(eventType, aweme, pageType);
            C1318760kJT c1318760kJT2 = videoItemParams.mDataCenter;
            int pageType2 = videoItemParams.getPageType();
            String eventType2 = videoItemParams.getEventType();
            C1994307ko.b.getClass();
            String vsResultId = C562730LvQ.LIZ(activity).getVsResultId();
            if (vsResultId != null && vsResultId.length() != 0) {
                strLIZIZ = C562730LvQ.LIZ(activity).getVsResultId();
            } else {
                strLIZIZ = C16EO.LIZIZ(aweme);
            }
            EnterMusicDetailEvent enterMusicDetailEvent = new EnterMusicDetailEvent();
            enterMusicDetailEvent.LJJJJLL(aweme);
            enterMusicDetailEvent.LJJJJLI(activity);
            enterMusicDetailEvent.LIZJ = eventType2;
            enterMusicDetailEvent.LJJJJIZL("music_sticker");
            C21629519e6.LJJJJLI(aweme);
            if (aweme != null) {
                aid3 = aweme.getAid();
            } else {
                aid3 = null;
            }
            enterMusicDetailEvent.LJJJLZIJ = aid3;
            if (aweme != null) {
                IsForwardAweme = aweme.isForwardAweme();
            } else {
                IsForwardAweme = 0;
            }
            enterMusicDetailEvent.LJJLJLI = IsForwardAweme;
            if (aweme == null || !aweme.isForwardAweme()) {
                repostFromGroupId = "";
            } else {
                repostFromGroupId = aweme.getRepostFromGroupId();
            }
            enterMusicDetailEvent.LJJLL = repostFromGroupId;
            if (aweme == null || !aweme.isForwardAweme()) {
                repostFromUserId = "";
            } else {
                repostFromUserId = aweme.getRepostFromUserId();
            }
            enterMusicDetailEvent.LJJZ = repostFromUserId;
            String mid2 = music.getMid();
            if (mid2 == null) {
                mid2 = "";
            }
            enterMusicDetailEvent.LJJL = mid2;
            enterMusicDetailEvent.LJJLIIIJ = string;
            enterMusicDetailEvent.LJJLIIIJL = C562730LvQ.LIZ(activity).getPreviousPage();
            enterMusicDetailEvent.LJJLIIIJLJLI = (String) c1318760kJT2.get("playlist_type", "");
            enterMusicDetailEvent.LJJLIIJ = (String) c1318760kJT2.get("playlist_id", "");
            enterMusicDetailEvent.LJJLIIIJLLLLLLLZ = (String) c1318760kJT2.get("playlist_id_key", "");
            enterMusicDetailEvent.LJIJJLI = (String) c1318760kJT2.get("tab_name", "");
            enterMusicDetailEvent.LJIL = C16EO.LJIL(pageType2, aweme);
            enterMusicDetailEvent.LJJLIIIIJ = C16EO.LJJIIZ(pageType2, aweme);
            enterMusicDetailEvent.LJJIL = C562730LvQ.LIZ(activity).getSearchId();
            enterMusicDetailEvent.LJJIZ = C562730LvQ.LIZ(activity).getVsEnterFrom();
            enterMusicDetailEvent.LJJJ = C562730LvQ.LIZ(activity).getVsEntranceType();
            enterMusicDetailEvent.LJJJI = C562730LvQ.LIZ(activity).getVsSessionId();
            enterMusicDetailEvent.LJJJIL = strLIZIZ;
            enterMusicDetailEvent.LJLIIIL = C562730LvQ.LIZ(activity).getFromGroupId();
            enterMusicDetailEvent.LJLIIL = false;
            enterMusicDetailEvent.LJLIL = C16EO.LJJIJIIJIL(aweme);
            MusicAnchorType.Companion.getClass();
            if (C1339290kqa.LIZIZ(aweme, eventType2) == MusicAnchorType.FULL_SONG) {
                z = true;
            } else {
                z = false;
            }
            enterMusicDetailEvent.LJLILLLLZI = z;
            enterMusicDetailEvent.LJJLI = C16EO.LJJJJI(aweme);
            InterfaceC1067480dmB.h1.getClass();
            enterMusicDetailEvent.LJIJJ(C1067490dmC.LIZIZ(videoItemParams), new String[0]);
            if (aweme != null) {
                mapLIZLLL = C0YR2.LIZLLL(aweme, "enter_music_detail", eventType2);
            } else {
                mapLIZLLL = null;
            }
            enterMusicDetailEvent.appendExtraParams(mapLIZLLL);
            String strLIZ = C427220GiL.LIZ(MusicExperimentService.LIZJ().LIZ(music));
            enterMusicDetailEvent.getClass();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            enterMusicDetailEvent.LJ("is_music_page_auto_play", strLIZ, c8398039t);
            enterMusicDetailEvent.LJ(Scene.SCENE_SERVICE, C562730LvQ.LIZ(activity).getScene(), c8398039t);
            if (queryParameter == null) {
                queryParameter = "";
            }
            enterMusicDetailEvent.LJ("meta_song_id", queryParameter, c8398039t);
            enterMusicDetailEvent.LJ("is_similar_music", C427220GiL.LIZ(Intrinsics.areEqual(music, music2)), c8398039t);
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.getAwemeType());
            } else {
                numValueOf = null;
            }
            enterMusicDetailEvent.LJ("aweme_type", String.valueOf(numValueOf), c8398039t);
            if (aweme != null && (flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme)) != null && (flashMobInfoStruct = flashMobSticker.flashMobInfo) != null) {
                numValueOf2 = Integer.valueOf(flashMobInfoStruct.type);
            }
            enterMusicDetailEvent.LIZLLL("flash_mob_type", String.valueOf(numValueOf2));
            if (C16EO.LJJJ(eventType2) && (logExtra = C562730LvQ.LIZ(activity).getLogExtra()) != null) {
                for (String str5 : logExtra.keySet()) {
                    enterMusicDetailEvent.LIZLLL(str5, logExtra.get(str5));
                }
            }
            if (EventTrackingUtils.getSearchParamsFromPipeline(aweme, activity) != null) {
                enterMusicDetailEvent.LIZLLL("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(EventTrackingUtils.getSearchParamsFromPipeline(aweme, activity)));
            }
            if (Intrinsics.areEqual(eventType2, "chat") && (iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && (mobService = iIMServiceCreateIIMServicebyMonsterPlugin.getMobService()) != null) {
                ((C1754240vdr) mobService).LJIIL(aweme, enterMusicDetailEvent);
            }
            enterMusicDetailEvent.LIZLLL("is_similar_music", C427220GiL.LIZ(Intrinsics.areEqual(music, music2)));
            if (!Intrinsics.areEqual(music, music2)) {
                C1348200l4x.LIZ.getClass();
                if (C1348200l4x.LIZIZ(aweme) != null && aweme != null && aweme.getVideo() != null && (video = aweme.getVideo()) != null && video.audio != null) {
                    Video video3 = aweme.getVideo();
                    if (video3 != null && (audioStruct = video3.audio) != null && audioStruct.defaultEnableOriginSound) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    enterMusicDetailEvent.LIZLLL("is_merge", C427220GiL.LIZ(z2));
                }
            }
            enterMusicDetailEvent.post();
            Feed0VVManagerUtils.LIZLLL(PAGE.MUSICAL);
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        String musicName;
        Aweme aweme2;
        Music music;
        String authorName;
        String mid;
        MusicStickerStruct musicStickerStruct;
        Music music2;
        Music music3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = data;
        this.c = interactStickerParams;
        this.d = aweme;
        String str = null;
        if (aweme != null && (music3 = aweme.getMusic()) != null) {
            musicName = music3.getMusicName();
        } else {
            musicName = null;
        }
        if ((musicName == null || musicName.length() == 0) && ((aweme2 = this.d) == null || (music = aweme2.getMusic()) == null || (authorName = music.getAuthorName()) == null || authorName.length() == 0)) {
            return;
        }
        Aweme aweme3 = this.d;
        if (aweme3 != null && (music2 = aweme3.getMusic()) != null) {
            mid = music2.getMid();
        } else {
            mid = null;
        }
        InteractStickerStruct interactStickerStruct = this.a;
        if (interactStickerStruct != null && (musicStickerStruct = interactStickerStruct.musicInfo) != null) {
            str = musicStickerStruct.musicId;
        }
        if (!Intrinsics.areEqual(mid, str)) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0l3i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C836090WkG c836090WkG;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                FeedPlayerContext feedPlayerContext;
                Music music4;
                int i;
                MusicStickerStruct musicStickerStruct2;
                Aweme aweme4 = this.a.getAweme();
                if (aweme4 != null && (music4 = aweme4.getMusic()) != null) {
                    MusicInteractStickerView musicInteractStickerView = this.a;
                    c836090WkG = new C836090WkG(null, null, null, null, 0, 63);
                    InteractStickerStruct data2 = musicInteractStickerView.getData();
                    if (data2 != null && (musicStickerStruct2 = data2.musicInfo) != null) {
                        i = musicStickerStruct2.type;
                    } else {
                        i = 0;
                    }
                    c836090WkG.LIZ = i;
                    c836090WkG.LIZIZ = music4.getMid();
                    c836090WkG.LIZJ = music4.getCoverThumb();
                    c836090WkG.LIZLLL = music4.getMusicName();
                    c836090WkG.LJ = music4.getAuthorName();
                } else {
                    c836090WkG = null;
                }
                Context context = this.a.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final C2264008nD c2264008nD = new C2264008nD(context, c836090WkG);
                MusicInteractStickerView musicInteractStickerView2 = this.a;
                musicInteractStickerView2.addView(c2264008nD, new ViewGroup.MarginLayoutParams(-2, -2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2264008nD, new ACListenerS65S0100000_28(musicInteractStickerView2, 78));
                VideoItemParams videoItemParams = this.a.getVideoItemParams();
                if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    Context context2 = this.a.getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    final MusicInteractStickerView musicInteractStickerView3 = this.a;
                    feedPlayerContext.observer((ComponentActivity) context2, new FeedPlayContextObserver() { // from class: X.0mLv
                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i2) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i2) {
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                        public final long getFeedPlayerContextFlags() {
                            return FeedPlayContextObserver.FLAG_Playing | FeedPlayContextObserver.FLAG_PausePlay;
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Na(FeedResumePlayParam feedResumePlayParam) {
                            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                            FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                            FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                            FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void wm(FeedResumeParam feedResumeParam) {
                            FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void yF(boolean z) {
                            FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void I1(FeedTryPreRenderParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void In(FeedPlayReadyParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Ks(FeedSeekStartParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void OG(FeedPlayReadyParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void PJ(FeedSeekEndParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void SL(FeedSubtitleInfoParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void a4(FeedPlayStopParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void yD(FeedResumePlayParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void LI(FeedPausePlayParam param) {
                            String aid;
                            Intrinsics.checkNotNullParameter(param, "param");
                            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                            String id = param.getId();
                            Aweme aweme5 = musicInteractStickerView3.getAweme();
                            if (aweme5 != null) {
                                aid = aweme5.getAid();
                            } else {
                                aid = null;
                            }
                            if (Intrinsics.areEqual(id, aid)) {
                                c2264008nD.f.pauseAnimation();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void eN(FeedPlayingParam param) {
                            String aid;
                            Intrinsics.checkNotNullParameter(param, "param");
                            FeedPlayContextObserver.DefaultImpls.onPlaying(this, param);
                            String id = param.getId();
                            Aweme aweme5 = musicInteractStickerView3.getAweme();
                            if (aweme5 != null) {
                                aid = aweme5.getAid();
                            } else {
                                aid = null;
                            }
                            if (Intrinsics.areEqual(id, aid)) {
                                c2264008nD.f.resumeAnimation();
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str2) {
                            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str2);
                        }

                        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                        public final void Xu(FeedPlayProgressParam param, String str2, boolean z) {
                            Intrinsics.checkNotNullParameter(param, "param");
                        }
                    });
                }
            }
        });
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct interactStickerStruct, NormalTrackTimeStamp normalTrackTimeStamp, C1665620tKv c1665620tKv, InteractStickerContainer interactStickerContainer, int i, int i2, Integer num) {
        C1338990kq6.LIZJ(this, interactStickerStruct, normalTrackTimeStamp, c1665620tKv, interactStickerContainer, i, i2);
    }
}
