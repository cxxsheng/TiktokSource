package kotlin.jvm.internal;

import X.C0G0D;
import X.C1325400kUB;
import X.C21621719cq;
import X.C752490TWy;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.ui.anchor.OpenPlatformFeedAnchorImpl;
import com.ss.android.ugc.aweme.commercialize.depend.CommerceChallengeDependImpl;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.opensdk.model.OpenPlatformAnchorExtra;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.MainShootBizData;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerVideoConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.SearchParams;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS10S1500000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S1500000_28 aLambdaS10S1500000_28, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final String str = aLambdaS10S1500000_28.s0;
        final Challenge challenge = (Challenge) aLambdaS10S1500000_28.l2;
        final Context context = (Context) aLambdaS10S1500000_28.l3;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS10S1500000_28.l1;
        final CommerceChallengeDependImpl commerceChallengeDependImpl = (CommerceChallengeDependImpl) aLambdaS10S1500000_28.l5;
        final NationalTask nationalTask = (NationalTask) aLambdaS10S1500000_28.l4;
        execute.asyncService(str, new SimpleServiceLoadCallback() { // from class: X.0l2h
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                if (TextUtils.equals(str, "challenge") && challenge != null) {
                    service.uiService().recordService().startRecord(context, builder.build(), challenge);
                    if (challenge.getCommerceChallengeTask() != null) {
                        IAVPublishService iAVPublishServicePublishService = execute.publishService();
                        CommerceChallengeDependImpl commerceChallengeDependImpl2 = commerceChallengeDependImpl;
                        Challenge challenge2 = challenge;
                        commerceChallengeDependImpl2.getClass();
                        iAVPublishServicePublishService.addAVNationalTaskTips(CommerceChallengeDependImpl.LJIJI(challenge2));
                        return;
                    }
                    return;
                }
                if (TextUtils.equals(str, "task_platform")) {
                    service.uiService().recordService().startRecord(context, builder.build());
                    execute.publishService().addNationalTask(C1346810l2i.LIZIZ(nationalTask));
                    IAVPublishService iAVPublishServicePublishService2 = execute.publishService();
                    CommerceChallengeDependImpl commerceChallengeDependImpl3 = commerceChallengeDependImpl;
                    AVNationalTask aVNationalTaskLIZIZ = C1346810l2i.LIZIZ(nationalTask);
                    commerceChallengeDependImpl3.getClass();
                    iAVPublishServicePublishService2.addAVNationalTaskTips(CommerceChallengeDependImpl.LJIJJ(aVNationalTaskLIZIZ));
                    return;
                }
                if (!TextUtils.equals(str, "star_atlas")) {
                    return;
                }
                service.uiService().recordService().startRecord(context, builder.build());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1500000_28 aLambdaS10S1500000_28, Object obj) {
        String strLJII;
        String realSchema = (String) obj;
        Intrinsics.checkNotNullParameter(realSchema, "realSchema");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aLambdaS10S1500000_28.l2, realSchema);
        smartRouteBuildRoute.withParam("enter_from", "mv_anchor_page");
        OpenPlatformFeedAnchorImpl openPlatformFeedAnchorImpl = (OpenPlatformFeedAnchorImpl) aLambdaS10S1500000_28.l5;
        VideoItemParams videoItemParams = (VideoItemParams) aLambdaS10S1500000_28.l4;
        openPlatformFeedAnchorImpl.getClass();
        smartRouteBuildRoute.withParam(OpenPlatformFeedAnchorImpl.LIZJ(videoItemParams));
        Uri uri = Uri.parse(aLambdaS10S1500000_28.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        smartRouteBuildRoute.withParam("server_jump_lv_schema", C1325400kUB.LJI(uri));
        Uri uri2 = Uri.parse(aLambdaS10S1500000_28.s0);
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        smartRouteBuildRoute.withParam("lv_log_extra", C1325400kUB.LJ(uri2));
        OpenPlatformAnchorExtra openPlatformAnchorExtra = (OpenPlatformAnchorExtra) aLambdaS10S1500000_28.l3;
        Aweme aweme = (Aweme) aLambdaS10S1500000_28.l1;
        VideoItemParams videoItemParams2 = (VideoItemParams) aLambdaS10S1500000_28.l4;
        if (C1325400kUB.LJIIJJI(openPlatformAnchorExtra) && (strLJII = C21621719cq.LJII(aweme, videoItemParams2.LJJ())) != null) {
            smartRouteBuildRoute.withParam("follow_shot_detail_param", new FollowShotDetailParam(strLJII));
        }
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS10S1500000_28 aLambdaS10S1500000_28, Object obj) throws JSONException {
        String str;
        Boolean boolValueOf;
        String string;
        String string2;
        String speakId;
        Boolean isUseMusic;
        Boolean boolValueOf2;
        String str2;
        MainShootBizData mainShoot = (MainShootBizData) obj;
        Intrinsics.checkNotNullParameter(mainShoot, "$this$mainShoot");
        mainShoot.setRecordPresetResource((RecordPresetResource) aLambdaS10S1500000_28.l3);
        mainShoot.setTrackingParams(aLambdaS10S1500000_28.s0);
        mainShoot.setReuseMobParamModel((ReuseMobParamModel) aLambdaS10S1500000_28.l4);
        mainShoot.setReshootConfig(new ReshootConfig(true, Boolean.TRUE));
        mainShoot.setTranslationType(7);
        mainShoot.setNewSelectedMethod(((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).getNewSelectedMethod());
        mainShoot.setMusicOrigin("single_song");
        mainShoot.setMagicReportData(C752490TWy.LIZ(((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).getEnterRouteUri()));
        mainShoot.setOriginVideoLength(((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).getVideoLength());
        if (((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).isShowGuideText()) {
            str = "music_cover_change";
        } else {
            str = "music_detail";
        }
        mainShoot.setMusicPublishFrom(str);
        if (!((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).getUseMergeMusic()) {
            mainShoot.setMusicCutStart(Integer.valueOf(((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).getMusicStart()));
        }
        if (((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).getCandidateMusic() != null) {
            Music candidateMusic = ((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).getCandidateMusic();
            Intrinsics.checkNotNull(candidateMusic);
            mainShoot.setSimilarMusicId(candidateMusic.getMid());
        }
        Aweme aweme = (Aweme) aLambdaS10S1500000_28.l1;
        SearchParams searchParams = null;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isImageBeat);
        } else {
            boolValueOf = null;
        }
        mainShoot.setImageBeat(C0G0D.LIZLLL(boolValueOf));
        StickerVideoConfig stickerVideoConfig = new StickerVideoConfig();
        List<InteractStickerStruct> list = (List) aLambdaS10S1500000_28.l5;
        if (list != null) {
            Aweme aweme2 = (Aweme) aLambdaS10S1500000_28.l1;
            for (InteractStickerStruct interactStickerStruct : list) {
                if (interactStickerStruct.getType() == 24) {
                    FlashMobInfoStruct flashMobInfoStruct = interactStickerStruct.flashMobInfo;
                    if (flashMobInfoStruct != null) {
                        Intrinsics.checkNotNull(flashMobInfoStruct);
                        flashMobInfoStruct.isJoinMode = true;
                        FlashMobInfoStruct flashMobInfoStruct2 = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct2 != null) {
                            if (aweme2 != null) {
                                str2 = aweme2.flashMobSpeakId;
                            } else {
                                str2 = null;
                            }
                            flashMobInfoStruct2.setSpeakId(str2);
                        }
                        FlashMobInfoStruct flashMobInfoStruct3 = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct3 != null) {
                            if (aweme2 != null) {
                                boolValueOf2 = Boolean.valueOf(aweme2.isUseMusic);
                            } else {
                                boolValueOf2 = null;
                            }
                            flashMobInfoStruct3.setIsUseMusic(boolValueOf2);
                        }
                        FlashMobExtraData flashMobExtraData = new FlashMobExtraData(null, null, null, null, null, null, null, null, null);
                        flashMobExtraData.setMode(1);
                        FlashMobInfoStruct flashMobInfoStruct4 = interactStickerStruct.flashMobInfo;
                        Intrinsics.checkNotNull(flashMobInfoStruct4);
                        flashMobExtraData.setFlashMobId(flashMobInfoStruct4.id);
                        FlashMobInfoStruct flashMobInfoStruct5 = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct5 != null) {
                            speakId = flashMobInfoStruct5.getSpeakId();
                        } else {
                            speakId = null;
                        }
                        flashMobExtraData.setFlashMobSpeakId(speakId);
                        FlashMobInfoStruct flashMobInfoStruct6 = interactStickerStruct.flashMobInfo;
                        if (flashMobInfoStruct6 != null) {
                            isUseMusic = flashMobInfoStruct6.getIsUseMusic();
                        } else {
                            isUseMusic = null;
                        }
                        flashMobExtraData.setUseMusic(isUseMusic);
                        stickerVideoConfig.setFlashMobExtraData(flashMobExtraData);
                    }
                    stickerVideoConfig.setFlashMobStickerStruct(interactStickerStruct);
                } else if (interactStickerStruct.getType() == 27) {
                    stickerVideoConfig.setMusicStickerStruct(interactStickerStruct);
                }
            }
        }
        mainShoot.setStickerVideoConfig(stickerVideoConfig);
        TTSAndVCRefIDsModel ttsAndVCRefIDsModel = ((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).getTtsAndVCRefIDsModel();
        if (ttsAndVCRefIDsModel != null) {
            mainShoot.setTtsVoiceIDs(ttsAndVCRefIDsModel.getTtsVoiceIDs());
            mainShoot.setTtsVoiceRefIDs(ttsAndVCRefIDsModel.getTtsVoiceRefIDs());
            mainShoot.setVcVoiceIDs(ttsAndVCRefIDsModel.getVcVoiceIDs());
            mainShoot.setVcVoiceRefIDs(ttsAndVCRefIDsModel.getVcVoiceRefIDs());
        }
        String searchParams2 = ((MusicDetailFragmentData) aLambdaS10S1500000_28.l2).getSearchParams();
        if (searchParams2 != null) {
            try {
                searchParams = (SearchParams) GsonUtil.fromJson(searchParams2, SearchParams.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ut.MusicDetailShootUtils$gotoAlbumWithComposer$creation$1$1$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
            mainShoot.setSearchParams(searchParams);
        }
        JSONObject jSONObject = new JSONObject();
        MusicDetailFragmentData musicDetailFragmentData = (MusicDetailFragmentData) aLambdaS10S1500000_28.l2;
        Boolean boolIsPromote = musicDetailFragmentData.isPromote();
        String str3 = "0";
        if (boolIsPromote == null || (string = Integer.valueOf(ObjectExtKt.toInt(boolIsPromote.booleanValue())).toString()) == null) {
            string = "0";
        }
        jSONObject.put("is_promote", string);
        Boolean boolIsHighFollow = musicDetailFragmentData.isHighFollow();
        if (boolIsHighFollow != null && (string2 = Integer.valueOf(ObjectExtKt.toInt(boolIsHighFollow.booleanValue())).toString()) != null) {
            str3 = string2;
        }
        jSONObject.put("is_high_follow", str3);
        mainShoot.setMusicChartParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1500000_28(Context context, OpenPlatformFeedAnchorImpl openPlatformFeedAnchorImpl, VideoItemParams videoItemParams, String str, OpenPlatformAnchorExtra openPlatformAnchorExtra, Aweme aweme, int i) {
        super(1);
        this.$t = i;
        this.l2 = context;
        this.l5 = openPlatformFeedAnchorImpl;
        this.l4 = videoItemParams;
        this.s0 = str;
        this.l3 = openPlatformAnchorExtra;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS10S1500000_28(RecordPresetResource recordPresetResource, RecordPresetResource recordPresetResource2, String str, ReuseMobParamModel reuseMobParamModel, MusicDetailFragmentData musicDetailFragmentData, Aweme aweme, List<? extends InteractStickerStruct> list) {
        super(1);
        this.$t = list;
        this.l3 = recordPresetResource;
        this.s0 = recordPresetResource2;
        this.l4 = str;
        this.l2 = reuseMobParamModel;
        this.l1 = musicDetailFragmentData;
        this.l5 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1500000_28(String str, Challenge challenge, Context context, RecordConfig.Builder builder, CommerceChallengeDependImpl commerceChallengeDependImpl, NationalTask nationalTask, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = challenge;
        this.l3 = context;
        this.l1 = builder;
        this.l5 = commerceChallengeDependImpl;
        this.l4 = nationalTask;
    }
}
