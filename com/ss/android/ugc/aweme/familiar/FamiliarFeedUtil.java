package com.ss.android.ugc.aweme.familiar;

import X.C1332440kfX;
import X.C1338700kpd;
import X.C1348200l4x;
import X.C1990507kC;
import X.C2255171D8m;
import X.C500380Jd3;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailActivityData;
import com.ss.android.ugc.aweme.pad_api.mob.spi.IPadMobService;
import com.ss.android.ugc.aweme.pad_impl.mob.service.PadMobServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailRouteService;
import com.ss.android.ugc.aweme.utils.FamiliarGlobalState;
import com.ss.ugc.aweme.AudioStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class FamiliarFeedUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(287));
    public static final Keva LIZIZ;
    public static String LIZJ;

    public static IFamiliarToolsServiceProxy LJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IFamiliarToolsServiceProxy) value;
    }

    static {
        LJ().LJFF();
        LIZIZ = C2255171D8m.LIZ.LJ();
        LIZJ = C500380Jd3.LIZ();
    }

    public static void LJII(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LJ().LJI();
        FamiliarGlobalState familiarGlobalState = FamiliarGlobalState.LIZ;
    }

    public static void LJI(Activity activity) {
        Intent intent;
        if (activity == null || (intent = activity.getIntent()) == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", intent.getStringExtra("enter_from"));
        eventMapBuilderNewBuilder.appendParam("shoot_way", intent.getStringExtra("shoot_way"));
        eventMapBuilderNewBuilder.appendParam("creation_id", LIZJ);
        eventMapBuilderNewBuilder.appendParam("enter_method", intent.getStringExtra("enter_method"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_inspiration_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil", "com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil", "mobEnterInspirePage", "(Landroid/app/Activity;)V", "0");
    }

    public static List LJFF(Aweme aweme) {
        String hashtagId;
        String hashtagId2;
        String hashtagName;
        if (aweme == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<TextExtraStruct> textExtra = aweme.getTextExtra();
        if (textExtra != null) {
            for (TextExtraStruct textExtraStruct : textExtra) {
                String cid = textExtraStruct.getCid();
                if (cid != null && cid.length() != 0) {
                    AVChallenge aVChallenge = new AVChallenge();
                    aVChallenge.cid = textExtraStruct.getCid();
                    aVChallenge.challengeName = textExtraStruct.getHashTagName();
                    aVChallenge.isCommerce = textExtraStruct.isCommerce();
                    arrayList.add(aVChallenge);
                }
            }
        }
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        if (interactStickerStructs != null) {
            for (InteractStickerStruct interactStickerStruct : interactStickerStructs) {
                HashtagStruct hashtagInfo = interactStickerStruct.getHashtagInfo();
                if (hashtagInfo != null && (hashtagId = hashtagInfo.getHashtagId()) != null && hashtagId.length() != 0) {
                    AVChallenge aVChallenge2 = new AVChallenge();
                    HashtagStruct hashtagInfo2 = interactStickerStruct.getHashtagInfo();
                    if (hashtagInfo2 != null) {
                        hashtagId2 = hashtagInfo2.getHashtagId();
                    } else {
                        hashtagId2 = null;
                    }
                    aVChallenge2.cid = hashtagId2;
                    HashtagStruct hashtagInfo3 = interactStickerStruct.getHashtagInfo();
                    if (hashtagInfo3 != null) {
                        hashtagName = hashtagInfo3.getHashtagName();
                    } else {
                        hashtagName = null;
                    }
                    aVChallenge2.challengeName = hashtagName;
                    aVChallenge2.isCommerce = false;
                    arrayList.add(aVChallenge2);
                }
            }
        }
        return arrayList;
    }

    public static void LIZIZ(Activity activity, Aweme aweme, String str) {
        int iOptInt;
        String extra;
        if (activity == null || str == null) {
            return;
        }
        AVUploadMiscInfoStruct uploadMiscInfoStruct = aweme.getUploadMiscInfoStruct();
        if (uploadMiscInfoStruct != null) {
            iOptInt = uploadMiscInfoStruct.mvType;
        } else {
            iOptInt = 0;
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                iOptInt = new JSONObject(extra).optInt("mv_type", iOptInt);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fam26", "enmvdetpag", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        ToolsDetailRouteService toolsDetailRouteServiceLJI = ToolsDetailRouteServiceImpl.LJI();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        new C1990507kC(false);
        toolsDetailRouteServiceLJI.LIZLLL(activity, str, "inspiration_page", aid, iOptInt, "click_cover", 10086, "", aweme.isDynamicTemplate, aweme.dynamicTemplateTransitionPath);
    }

    public static void LIZLLL(Activity activity, Aweme aweme, String str) {
        if (activity == null || str == null) {
            return;
        }
        ToolsDetailRouteService toolsDetailRouteServiceLJI = ToolsDetailRouteServiceImpl.LJI();
        Bundle bundle = new Bundle();
        bundle.putString("previous_page", "inspiration_page");
        toolsDetailRouteServiceLJI.LIZIZ(activity, aweme, bundle, null, null, null);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "inspiration_page");
        String aid = aweme.getAid();
        String str2 = "";
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        String authorUid = aweme.getAuthorUid();
        if (authorUid != null) {
            str2 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_name");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_prop_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil", "com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil", "mobEnterStickerPage", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public static void LIZ(Activity activity, Aweme aweme, String str) {
        List listLJFF;
        if (activity == null || str == null || (listLJFF = LJFF(aweme)) == null) {
            return;
        }
        Iterator it = ((ArrayList) listLJFF).iterator();
        String str2 = null;
        while (it.hasNext()) {
            AVChallenge aVChallenge = (AVChallenge) it.next();
            if (Intrinsics.areEqual(aVChallenge.cid, str)) {
                str2 = aVChallenge.challengeName;
            }
        }
        if (str2 == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "aweme://challenge/detail/");
        smartRouteBuildRoute.withParam("aweme_id", aweme.getAid());
        smartRouteBuildRoute.withParam("id", str2);
        smartRouteBuildRoute.withParam("extra_challenge_from", "inspiration_page");
        smartRouteBuildRoute.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
        smartRouteBuildRoute.withParam("extra_challenge_is_hashtag", true);
        smartRouteBuildRoute.open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "inspiration_page");
        String aid = aweme.getAid();
        String str3 = "";
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        String authorUid = aweme.getAuthorUid();
        if (authorUid != null) {
            str3 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str3);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_name");
        eventMapBuilderNewBuilder.appendParam("tag_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_tag_detail", str2);
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_tag_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil", "com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil", "mobEnterChallengePage", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(Activity activity, Aweme aweme, String str) {
        String ownerId;
        boolean zBooleanValue;
        String str2;
        AudioStruct audioStruct;
        boolean z;
        AudioStruct audioStruct2;
        Boolean isMixUser;
        if (activity == null || str == null) {
            return;
        }
        C1338700kpd c1338700kpdLIZ = C1332440kfX.LIZ(MusicDetailActivityData.Companion);
        c1338700kpdLIZ.LJIIL(str);
        String aid = aweme.getAid();
        Object objValueOf = "";
        if (aid == null) {
            aid = "";
        }
        c1338700kpdLIZ.LIZ(aid);
        c1338700kpdLIZ.LJI("inspiration_page");
        String stickerIDs = aweme.getStickerIDs();
        if (stickerIDs == null) {
            stickerIDs = "";
        }
        c1338700kpdLIZ.LJIILLIIL(stickerIDs);
        c1338700kpdLIZ.LIZLLL(aweme.effectSocialData);
        c1338700kpdLIZ.LJIILJJIL(C500380Jd3.LIZ());
        Music music = aweme.getMusic();
        if (music == null || (ownerId = music.getOwnerId()) == null) {
            ownerId = "";
        }
        c1338700kpdLIZ.LJIIJJI(ownerId);
        User author = aweme.getAuthor();
        if (author != null && (isMixUser = author.getIsMixUser()) != null) {
            zBooleanValue = isMixUser.booleanValue();
        } else {
            zBooleanValue = false;
        }
        c1338700kpdLIZ.LJIIIIZZ(zBooleanValue);
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        c1338700kpdLIZ.LJII(aid2);
        C1348200l4x.LIZ.getClass();
        MusicModel musicModelLIZIZ = C1348200l4x.LIZIZ(aweme);
        if (musicModelLIZIZ != null) {
            c1338700kpdLIZ.LJIIIZ(musicModelLIZIZ);
            Video video = aweme.getVideo();
            if (video != null && (audioStruct2 = video.audio) != null) {
                z = audioStruct2.defaultEnableOriginSound;
            } else {
                z = false;
            }
            c1338700kpdLIZ.LJIJI(z);
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "aweme://music/detail/");
        smartRouteBuildRoute.withParam(c1338700kpdLIZ.LIZ);
        smartRouteBuildRoute.open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "inspiration_page");
        String aid3 = aweme.getAid();
        if (aid3 == null) {
            aid3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid3);
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_name");
        Music music2 = aweme.getMusic();
        if (music2 != null) {
            objValueOf = Long.valueOf(music2.getId());
        }
        eventMapBuilderNewBuilder.appendParam("music_id", objValueOf);
        Video video2 = aweme.getVideo();
        if (video2 != null && (audioStruct = video2.audio) != null && audioStruct.defaultEnableOriginSound) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_merge", str2);
        IPadMobService iPadMobServiceLJIIIIZZ = PadMobServiceImpl.LJIIIIZZ();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        iPadMobServiceLJIIIIZZ.LIZLLL(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil", "com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil", "mobEnterMusicPage", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }
}
