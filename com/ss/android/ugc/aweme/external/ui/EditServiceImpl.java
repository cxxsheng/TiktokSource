package com.ss.android.ugc.aweme.external.ui;

import X.AbstractC524520Kat;
import X.C0QLQ;
import X.C0QW3;
import X.C0QZ8;
import X.C0REM;
import X.C0RXU;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2318591FiY;
import X.C420420GTt;
import X.C429380Glp;
import X.C430240GnD;
import X.C542850LAq;
import X.C676230QXq;
import X.C701690RXo;
import X.C702560RaN;
import X.C702680RaZ;
import X.C708030RjC;
import X.C708090RjI;
import X.C708110RjK;
import X.C708550Rk2;
import X.C708680RkF;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.api.impl.CutOptimizedVideoChosenResultImpl;
import com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.external.ability.IPageToCheckKt;
import com.ss.android.ugc.aweme.external.ability.InternalCheckErrResult;
import com.ss.android.ugc.aweme.external.ability.MediaImportLimitHelper;
import com.ss.android.ugc.aweme.external.ui.EditServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleAddBtnSetting;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.services.external.ability.IPageToFinish;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.IEditService;
import com.ss.android.ugc.aweme.services.external.ui.MediaInfo;
import com.ss.android.ugc.aweme.services.external.ui.MultiVideoMedia;
import com.ss.android.ugc.aweme.services.external.ui.ShareConfig;
import com.ss.android.ugc.aweme.services.external.ui.VideoMedia;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.composer.ComposerParam;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.setting.EditServiceEnterInfiniBlockConfig;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.social.VideoComposerServiceImpl;
import com.ss.android.ugc.aweme.social.live.LiveNoticeVideoComposerKt;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.PhotoMvChosenResultImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvTextAudioGoNextImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.EnterOldEditPageMarker;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.LiteVideoDiaryModel;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.ALambdaS290S0300000_16;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class EditServiceImpl implements IEditService {
    public static Intent LIZ(EditConfig editConfig) {
        String miniGameLaunchFrom;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        boolean backToMiniGameAfterPublish;
        boolean zIsGame;
        Intent intent = new Intent();
        intent.putExtra("restore", 0);
        intent.putExtra("creation_id", editConfig.getCreationId());
        intent.putExtra("shoot_way", editConfig.getShootway());
        intent.putExtra("extra_download_media_pic_type", editConfig.getDownloadMediaPicType());
        UnModifyPublishParams unModifyPublishParams = editConfig.getUnModifyPublishParams();
        if (unModifyPublishParams != null) {
            Intrinsics.checkNotNull(unModifyPublishParams, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("unmodifiable_publish_params", (Parcelable) unModifyPublishParams);
        }
        String shootEnterFrom = editConfig.getShootEnterFrom();
        if (shootEnterFrom != null) {
            intent.putExtra("shoot_enter_from", shootEnterFrom);
        }
        String enterFrom = editConfig.getEnterFrom();
        if (enterFrom != null) {
            intent.putExtra("enter_from", enterFrom);
        }
        AVChallenge challenge = editConfig.getChallenge();
        if (challenge != null) {
            Intrinsics.checkNotNull(challenge, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_open_record_challenge", (Parcelable) challenge);
        }
        List<AVChallenge> challenges = editConfig.getChallenges();
        if (challenges != null) {
            if (challenges instanceof ArrayList) {
                intent.putParcelableArrayListExtra("extra_open_record_challenge", (ArrayList) challenges);
            } else {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                arrayList.addAll(challenges);
                intent.putParcelableArrayListExtra("extra_open_record_challenge", arrayList);
            }
        }
        String importMusicId = editConfig.getImportMusicId();
        if (importMusicId != null) {
            intent.putExtra("extra_import_music_id", importMusicId);
        }
        intent.putExtra("extra_disable_music_module", editConfig.getDisableMusicModule());
        CreationParamsConfig creationParamsConfig = new CreationParamsConfig();
        creationParamsConfig.setForceNotDisplayHashSticker(editConfig.getNotAddHashSticker());
        intent.putExtra("creation_params_config", creationParamsConfig);
        Integer launchFlag = editConfig.getLaunchFlag();
        if (launchFlag != null) {
            intent.addFlags(launchFlag.intValue());
        }
        CommerceModel commerceModel = editConfig.getCommerceModel();
        if (commerceModel != null) {
            C702680RaZ.LJII(intent, commerceModel);
        }
        MediaInfo mediaInfo = editConfig.getMediaInfo();
        LiteVideoDiaryModel liteVideoDiaryModelLIZ = null;
        if (mediaInfo != null && (mediaInfo instanceof VideoMedia)) {
            VideoMedia videoMedia = (VideoMedia) mediaInfo;
            Bundle extraBundle = videoMedia.getExtraBundle();
            if (extraBundle != null) {
                miniGameLaunchFrom = extraBundle.getString("extra_game_launch_from");
            } else {
                miniGameLaunchFrom = null;
            }
            Bundle extraBundle2 = videoMedia.getExtraBundle();
            if (extraBundle2 != null) {
                boolValueOf = Boolean.valueOf(extraBundle2.getBoolean("publish_back_to_game", true));
            } else {
                boolValueOf = null;
            }
            Bundle extraBundle3 = videoMedia.getExtraBundle();
            if (extraBundle3 != null) {
                boolValueOf2 = Boolean.valueOf(extraBundle3.getBoolean("is_minigame", false));
            } else {
                boolValueOf2 = null;
            }
            EditGameModel editGameModel = new EditGameModel();
            if (boolValueOf != null) {
                backToMiniGameAfterPublish = boolValueOf.booleanValue();
            } else {
                backToMiniGameAfterPublish = editGameModel.getBackToMiniGameAfterPublish();
            }
            editGameModel.setBackToMiniGameAfterPublish(backToMiniGameAfterPublish);
            if (miniGameLaunchFrom == null) {
                miniGameLaunchFrom = editGameModel.getMiniGameLaunchFrom();
            }
            editGameModel.setMiniGameLaunchFrom(miniGameLaunchFrom);
            if (boolValueOf2 != null) {
                zIsGame = boolValueOf2.booleanValue();
            } else {
                zIsGame = editGameModel.isGame();
            }
            editGameModel.setGame(zIsGame);
            C702560RaN.LJJ(intent, editGameModel);
        }
        if (editConfig.hasActivityInformation()) {
            EditReportModel editReportModel = new EditReportModel();
            editReportModel.setShootWay(editConfig.getShootway());
            String enterFrom2 = editConfig.getEnterFrom();
            if (enterFrom2 != null) {
                editReportModel.setEnterFrom(enterFrom2);
                String shootEnterFrom2 = editConfig.getShootEnterFrom();
                if (shootEnterFrom2 == null || StringsKt__StringsKt.isBlank(shootEnterFrom2)) {
                    editReportModel.setShootEnterFrom(enterFrom2);
                }
            }
            Boolean publishNoLanding = editConfig.getPublishNoLanding();
            if (publishNoLanding != null) {
                boolean zBooleanValue = publishNoLanding.booleanValue();
                editReportModel.setPublishNoLanding(zBooleanValue);
                if (zBooleanValue) {
                    editReportModel.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(editConfig.getPublishNoLandingSchema()));
                }
            }
            editReportModel.setActivityExtraJson(editConfig.getActivityExtraJson());
            editReportModel.setActivityMobJson(C708680RkF.LIZJ(editConfig.getActivityMobJson()));
            Anchor nonCommerceAnchor = editConfig.getNonCommerceAnchor();
            if (nonCommerceAnchor != null) {
                editReportModel.setNonCommerceAnchor(nonCommerceAnchor);
            }
            String diaryActivity = editConfig.getDiaryActivity();
            if (diaryActivity != null) {
                liteVideoDiaryModelLIZ = C708030RjC.LIZ(diaryActivity);
            }
            editReportModel.setLiteVideoDiaryModel(liteVideoDiaryModelLIZ);
            String reactId = editConfig.getReactId();
            if (reactId != null) {
                editReportModel.setReactId(reactId);
            }
            editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
            C702680RaZ.LJIIIIZZ(intent, editReportModel);
            Integer activityVideoType = editConfig.getActivityVideoType();
            if (activityVideoType != null) {
                intent.putExtra("activity_video_type", activityVideoType.intValue());
            }
        }
        String musicPath = editConfig.getMusicPath();
        if (musicPath != null && !StringsKt__StringsKt.isBlank(musicPath) && editConfig.getMusicModel() != null) {
            C701690RXo.LJ().LJI(C2317371Fga.LJII.LJJIIJZLJL(editConfig.getMusicModel()), false);
        }
        String videoRemoteVid = editConfig.getVideoRemoteVid();
        if (videoRemoteVid != null && !StringsKt__StringsKt.isBlank(videoRemoteVid)) {
            intent.putExtra("video_remote_vid", editConfig.getVideoRemoteVid());
        }
        intent.putExtra("video_remote_can_skip_upload", editConfig.getRemoteVideoCanSkipUpload());
        if (editConfig.getUsernumber().length() > 0) {
            intent.putExtra("extra_mention_uid", editConfig.getUsernumber());
        }
        if (editConfig.getNickname().length() > 0) {
            intent.putExtra("extra_mention_user_name", editConfig.getNickname());
        }
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.content.Intent] */
    @Override // com.ss.android.ugc.aweme.services.external.ui.IEditService
    public final void startTextEdit(Context context, EditConfig editConfig) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new Intent();
        ALambdaS290S0300000_16 aLambdaS290S0300000_16 = new ALambdaS290S0300000_16(editConfig, (EditConfig) objectRef, (Ref.ObjectRef<Intent>) context, (Context) 12);
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        C420420GTt c420420GTt = new C420420GTt(zIsLogin);
        T t3 = 0;
        if (!zIsLogin) {
            CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(context, (String) null, (String) null, 14)), aLambdaS290S0300000_16);
            t2 = Unit.INSTANCE;
        } else {
            t2 = 0;
        }
        c420420GTt.LIZJ = t2;
        if (zIsLogin) {
            aLambdaS290S0300000_16.invoke();
            t3 = Unit.INSTANCE;
        }
        c420420GTt.LIZIZ = t3;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IEditService
    @Deprecated(message = "请使用creation 通过ComposerService打开编辑页")
    public final void startEditWithComposer(Context context, EditConfig editConfig) throws JSONException {
        String musicPath;
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        if (context != null) {
            C701690RXo.LJ().LJI(null, false);
            if (Intrinsics.areEqual(editConfig.isTextAudioMvTemplate(), Boolean.TRUE) && editConfig.getTextAudioMVEffect() != null && (musicPath = editConfig.getMusicPath()) != null && !StringsKt__StringsKt.isBlank(musicPath)) {
                LIZIZ(context, editConfig);
                return;
            }
            Intent intentLIZ = LIZ(editConfig);
            intentLIZ.putExtra("extra_start_enter_edit_page", System.currentTimeMillis());
            EditMusicModel editMusicModel = new EditMusicModel();
            editMusicModel.setDisableMusicModule(Boolean.valueOf(editConfig.getDisableMusicModule()));
            editMusicModel.setImportMusicId(editConfig.getImportMusicId());
            C702560RaN.LJJIFFI(intentLIZ, editMusicModel);
            final ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(editConfig, 298);
            ComposerParam composerParams = editConfig.getComposerParams();
            if (composerParams != null) {
                Intrinsics.checkNotNull(composerParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.social.composer.ComposerParam");
                VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS485S0200000_12(composerParams, editConfig, 100));
                IVideoComposerService iVideoComposerServiceLIZ = VideoComposerServiceImpl.LIZ();
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
                iVideoComposerServiceLIZ.preview(validTopActivity, videoComposer, new ALambdaS485S0200000_12(editConfig, intentLIZ, 99), new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.external.ui.SchemaComposerTransformer$transform$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        Function1<Boolean, Unit> function1 = aLambdaS896S0100000_12;
                        if (function1 != null) {
                            function1.invoke(Boolean.valueOf(zBooleanValue));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        Function1<Integer, Unit> onFinish = editConfig.getOnFinish();
        if (onFinish != null) {
            onFinish.invoke(0);
        }
    }

    public static void LIZIZ(Context context, EditConfig editConfig) throws JSONException {
        JSONObject jSONObject;
        ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(LIZ(editConfig));
        Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
        if (context instanceof FragmentActivity) {
            MusicModel musicModel = editConfig.getMusicModel();
            if (musicModel != null && !TextUtils.isEmpty(editConfig.getMusicPath())) {
                shortVideoContextLIZIZ.LJLLI(editConfig.getMusicPath());
                shortVideoContextLIZIZ.d = musicModel.getMusicId();
            }
            FragmentActivity context2 = (FragmentActivity) context;
            Intrinsics.checkNotNullParameter(context2, "context");
            Effect textAudioMVEffect = editConfig.getTextAudioMVEffect();
            MvThemeData mvThemeData = new MvThemeData();
            if (textAudioMVEffect != null) {
                mvThemeData.LJFF(textAudioMVEffect);
            }
            mvThemeData.l = C708550Rk2.LJ(mvThemeData);
            mvThemeData.f13617m = C708550Rk2.LIZLLL(mvThemeData);
            MvTextAudioGoNextImpl mvTextAudioGoNextImpl = new MvTextAudioGoNextImpl(context2, mvThemeData, editConfig.getChallenges(), shortVideoContextLIZIZ, new Bundle());
            String musicPath = editConfig.getMusicPath();
            Intrinsics.checkNotNull(musicPath);
            MusicModel musicModel2 = editConfig.getMusicModel();
            String[] textAudioMVExtraInfo = editConfig.getTextAudioMVExtraInfo();
            MvCreateVideoData mvCreateVideoData = new MvCreateVideoData();
            ArrayList<MvSourceItemInfo> arrayList = mvCreateVideoData.sourceItemList;
            MvSourceItemInfo mvSourceItemInfo = new MvSourceItemInfo(musicPath);
            mvSourceItemInfo.setType("audio");
            mvSourceItemInfo.setOriginFilePath(musicPath);
            mvSourceItemInfo.setSource(musicPath);
            mvSourceItemInfo.setWidth(OpenOptimizeTakePhotoMaxW.OPTION_W);
            mvSourceItemInfo.setHeight(OpenOptimizeTakePhotoMaxH.OPTION_H);
            if (musicModel2 != null) {
                mvSourceItemInfo.setDuration(musicModel2.getDuration());
            }
            arrayList.add(mvSourceItemInfo);
            if (musicModel2 != null) {
                ArrayList<Integer> arrayList2 = new ArrayList<>(1);
                arrayList2.add(Integer.valueOf(musicModel2.getDuration()));
                mvCreateVideoData.mvDurations = arrayList2;
                ArrayList arrayList3 = new ArrayList(1);
                arrayList3.add(String.valueOf(musicModel2.getId()));
                mvCreateVideoData.musicIds = arrayList3;
            }
            String strLIZ = C708550Rk2.LIZ("contact_video");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(File.separator);
            sb.append(C542850LAq.LJII(".mp4"));
            mvCreateVideoData.contactVideoPath = StringBuilderCache.release(sb);
            List<String> listLIZLLL = mvThemeData.LIZLLL();
            mvCreateVideoData.musicIds = listLIZLLL;
            if ((listLIZLLL == null || listLIZLLL.isEmpty()) && musicModel2 != null) {
                ArrayList arrayList4 = new ArrayList(1);
                arrayList4.add(String.valueOf(musicModel2.getId()));
                mvCreateVideoData.musicIds = arrayList4;
            }
            mvCreateVideoData.mvResUnzipPath = mvThemeData.LIZ();
            mvCreateVideoData.mvType = mvThemeData.k;
            mvCreateVideoData.mvId = mvThemeData.LIZJ();
            mvCreateVideoData.mvAutoSaveToast = mvThemeData.o;
            mvCreateVideoData.mvExtraInfo = textAudioMVExtraInfo;
            try {
                String activityFeedJson = shortVideoContextLIZIZ.getEditReportModel().getActivityFeedJson();
                if (activityFeedJson != null && !StringsKt__StringsKt.isBlank(activityFeedJson)) {
                    jSONObject = new JSONObject(shortVideoContextLIZIZ.getEditReportModel().getActivityFeedJson());
                } else {
                    jSONObject = new JSONObject();
                }
                jSONObject.put("is_text_mv_template", "true");
                shortVideoContextLIZIZ.getEditReportModel().setActivityFeedJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.tex56", "atetemtag", "java/lang/Exception", ProfileManager.VERSION);
            }
            String musicPath2 = editConfig.getMusicPath();
            if (musicPath2 != null && !StringsKt__StringsKt.isBlank(musicPath2)) {
                shortVideoContextLIZIZ.LJLLI(editConfig.getMusicPath());
            }
            MusicModel musicModel3 = editConfig.getMusicModel();
            if (musicModel3 != null) {
                shortVideoContextLIZIZ.d = musicModel3.getMusicId();
            }
            C708090RjI c708090RjI = C708090RjI.LIZ;
            C708110RjK c708110RjK = new C708110RjK(mvTextAudioGoNextImpl, mvCreateVideoData);
            c708090RjI.getClass();
            C708090RjI.LIZ(c708110RjK);
            Function1<Integer, Unit> onFinish = editConfig.getOnFinish();
            if (onFinish != null) {
                onFinish.invoke(0);
                return;
            }
            return;
        }
        Function1<Integer, Unit> onFinish2 = editConfig.getOnFinish();
        if (onFinish2 != null) {
            onFinish2.invoke(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IEditService
    @Deprecated(message = "请使用creation 通过ComposerService打开编辑页")
    public final void startEdit(Context context, EditConfig editConfig) throws JSONException {
        MediaInfo mediaInfo;
        String musicPath;
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        if (context != null) {
            C701690RXo.LJ().LJI(null, false);
            if (Intrinsics.areEqual(editConfig.isTextAudioMvTemplate(), Boolean.TRUE) && editConfig.getTextAudioMVEffect() != null && (musicPath = editConfig.getMusicPath()) != null && !StringsKt__StringsKt.isBlank(musicPath)) {
                LIZIZ(context, editConfig);
                return;
            }
            if (editConfig.getMediaInfo() != null && (mediaInfo = editConfig.getMediaInfo()) != null) {
                if (mediaInfo instanceof VideoMedia) {
                    MediaModel mediaModel = new MediaModel(0L);
                    C429380Glp c429380Glp = C429380Glp.LIZ;
                    VideoMedia videoMedia = (VideoMedia) mediaInfo;
                    String filePath = videoMedia.getFilePath();
                    c429380Glp.getClass();
                    if (FileAdapterUtils.LJIJ(filePath, true)) {
                        mediaModel.setDuration(PageSessionHandleDelay.DEFAULT);
                        mediaModel.setWidth(OpenOptimizeTakePhotoMaxW.OPTION_W);
                        mediaModel.setHeight(OpenOptimizeTakePhotoMaxH.OPTION_H);
                        mediaModel.setLatitude(0.0d);
                        mediaModel.setLongitude(0.0d);
                        mediaModel.setFileLocalUriPath(videoMedia.getFilePath());
                        mediaModel.setType(1);
                    } else {
                        VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(videoMedia.getFilePath());
                        if (videoFileInfo != null) {
                            mediaModel.setDuration(videoFileInfo.duration);
                            mediaModel.setWidth(videoFileInfo.width);
                            mediaModel.setHeight(videoFileInfo.height);
                            mediaModel.setLatitude(0.0d);
                            mediaModel.setLongitude(0.0d);
                            mediaModel.setFileLocalUriPath(videoMedia.getFilePath());
                            mediaModel.setType(4);
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(mediaModel);
                    Intent intentLIZ = LIZ(editConfig);
                    Bundle extraBundle = videoMedia.getExtraBundle();
                    if (extraBundle != null) {
                        intentLIZ.putExtras(extraBundle);
                    }
                    LIZJ(context, arrayList, intentLIZ, editConfig, new Pair(Boolean.valueOf(editConfig.getDownloadMediaPicType()), editConfig.getMusicPath()), new ALambdaS896S0100000_12(editConfig, 296));
                    return;
                }
                if (mediaInfo instanceof MultiVideoMedia) {
                    MultiVideoMedia multiVideoMedia = (MultiVideoMedia) mediaInfo;
                    ArrayList<MediaModel> videoMedias = multiVideoMedia.getVideoMedias();
                    Intent intentLIZ2 = LIZ(editConfig);
                    Bundle extraBundle2 = multiVideoMedia.getExtraBundle();
                    if (extraBundle2 != null) {
                        intentLIZ2.putExtras(extraBundle2);
                    }
                    LIZJ(context, videoMedias, intentLIZ2, editConfig, new Pair(Boolean.FALSE, null), new ALambdaS896S0100000_12(editConfig, 297));
                    return;
                }
            }
        }
        Function1<Integer, Unit> onFinish = editConfig.getOnFinish();
        if (onFinish != null) {
            onFinish.invoke(0);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0KJS] */
    @Override // com.ss.android.ugc.aweme.services.external.ui.IEditService
    @Deprecated(message = "请使用creation 通过ComposerService打开编辑页")
    public final void startEdit(final Context context, final EditConfig editConfig, final ShareConfig shareConfig) throws Resources.NotFoundException {
        int size;
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
        if (context == null) {
            Function1<Integer, Unit> onFinish = editConfig.getOnFinish();
            if (onFinish != null) {
                onFinish.invoke(8);
                return;
            }
            return;
        }
        List<String> videoList = shareConfig.getVideoList();
        if (videoList != null) {
            size = videoList.size();
        } else if (shareConfig.getFile() != null) {
            size = 1;
        } else {
            size = 0;
        }
        boolean checkMediaImportLegal = shareConfig.getCheckMediaImportLegal();
        if (checkMediaImportLegal && (size < MediaImportLimitHelper.LIZLLL || size > MediaImportLimitHelper.LIZJ)) {
            if (shareConfig.getShowErrorToast()) {
                IPageToCheckKt.LIZLLL(context, InternalCheckErrResult.MEDIA_AMOUNT_ILLEGAL);
            }
            Function1<Integer, Unit> onFinish2 = editConfig.getOnFinish();
            if (onFinish2 != null) {
                onFinish2.invoke(3);
                return;
            }
            return;
        }
        final ?? r6 = new IPageToFinish() { // from class: X.0KJS
            @Override // com.ss.android.ugc.aweme.services.external.ability.IPageToFinish
            public final void onFinish(int i) {
                Function1<Integer, Unit> onFinish3 = editConfig.getOnFinish();
                if (onFinish3 != null) {
                    onFinish3.invoke(Integer.valueOf(i));
                }
            }
        };
        final EditServiceImpl$startEdit$checkResultListener$3 editServiceImpl$startEdit$checkResultListener$3 = new EditServiceImpl$startEdit$checkResultListener$3(this);
        AbstractC524520Kat abstractC524520Kat = new AbstractC524520Kat(r6, editServiceImpl$startEdit$checkResultListener$3) { // from class: X.0RjB
            @Override // X.AbstractC524520Kat
            public final void LIZIZ() throws JSONException {
                String stickerIdFromIM;
                EditServiceImpl editServiceImpl = this.LIZJ;
                Context context2 = context;
                EditConfig editConfig2 = editConfig;
                ShareConfig shareConfig2 = shareConfig;
                editServiceImpl.getClass();
                shareConfig2.getShareContext().setEnterIntoType(BaseShareContext.EnterIntoType.ENTER_INTO_EDIT);
                C2268221DjV.LIZ().LJLIIIL().LJJI(editConfig2, shareConfig2);
                if (context2 != null) {
                    int type = shareConfig2.getType();
                    if (type != 2) {
                        double d = 0.0d;
                        if (type != 4) {
                            if (type == 5) {
                                Bundle bundle = new Bundle();
                                bundle.putString("shoot_way", editConfig2.getShootway());
                                AVChallenge challenge = editConfig2.getChallenge();
                                if (!(challenge instanceof Serializable)) {
                                    challenge = null;
                                }
                                bundle.putSerializable("av_challenge", challenge);
                                if (editConfig2.getChallenges() != null) {
                                    List<AVChallenge> challenges = editConfig2.getChallenges();
                                    Intrinsics.checkNotNull(challenges, "null cannot be cast to non-null type java.io.Serializable");
                                    bundle.putSerializable("av_challenge_list", (Serializable) challenges);
                                }
                                bundle.putBoolean("is_from_sys_share", true);
                                bundle.putString("extra_share_app_name", shareConfig2.getAppName());
                                bundle.putSerializable("extra_share_context", shareConfig2.getShareContext());
                                List<String> videoList2 = shareConfig2.getVideoList();
                                if (videoList2 != null) {
                                    ArrayList arrayList = new ArrayList();
                                    long j = 0;
                                    for (String str : videoList2) {
                                        MediaModel mediaModel = new MediaModel(j);
                                        mediaModel.setLatitude(d);
                                        mediaModel.setLongitude(d);
                                        mediaModel.setFileLocalUriPath(str);
                                        if (C429380Glp.LIZIZ(C429380Glp.LIZ, mediaModel.getFileLocalUriPath())) {
                                            mediaModel.setDuration(PageSessionHandleDelay.DEFAULT);
                                            mediaModel.setWidth(OpenOptimizeTakePhotoMaxW.OPTION_W);
                                            mediaModel.setHeight(OpenOptimizeTakePhotoMaxH.OPTION_H);
                                            mediaModel.setType(1);
                                        } else {
                                            VEUtils.VEVideoFileInfo videoFileInfo = VEUtils.getVideoFileInfo(str);
                                            if (videoFileInfo != null) {
                                                mediaModel.setDuration(videoFileInfo.duration);
                                                mediaModel.setWidth(videoFileInfo.width);
                                                mediaModel.setHeight(videoFileInfo.height);
                                                mediaModel.setType(4);
                                            }
                                        }
                                        j++;
                                        arrayList.add(mediaModel);
                                        d = 0.0d;
                                    }
                                    MultiVideoMedia multiVideoMedia = new MultiVideoMedia(arrayList);
                                    multiVideoMedia.setExtraBundle(bundle);
                                    editConfig2.setMediaInfo(multiVideoMedia);
                                }
                            }
                        } else {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("shoot_way", editConfig2.getShootway());
                            AVChallenge challenge2 = editConfig2.getChallenge();
                            if (!(challenge2 instanceof Parcelable)) {
                                challenge2 = null;
                            }
                            bundle2.putParcelable("extra_open_record_challenge", challenge2);
                            if (editConfig2.getChallenges() != null) {
                                List<AVChallenge> challenges2 = editConfig2.getChallenges();
                                Intrinsics.checkNotNull(challenges2, "null cannot be cast to non-null type java.io.Serializable");
                                bundle2.putSerializable("av_challenge_list", (Serializable) challenges2);
                            }
                            bundle2.putBoolean("is_from_sys_share", true);
                            bundle2.putString("extra_share_app_name", shareConfig2.getAppName());
                            bundle2.putSerializable("extra_share_context", shareConfig2.getShareContext());
                            List<String> videoList3 = shareConfig2.getVideoList();
                            if (videoList3 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                long j2 = 0;
                                for (String str2 : videoList3) {
                                    MediaModel mediaModel2 = new MediaModel(j2);
                                    VEUtils.VEVideoFileInfo videoFileInfo2 = VEUtils.getVideoFileInfo(str2);
                                    if (videoFileInfo2 != null) {
                                        mediaModel2.setDuration(videoFileInfo2.duration);
                                        mediaModel2.setWidth(videoFileInfo2.width);
                                        mediaModel2.setHeight(videoFileInfo2.height);
                                        mediaModel2.setLatitude(0.0d);
                                        mediaModel2.setLongitude(0.0d);
                                        mediaModel2.setFileLocalUriPath(str2);
                                        mediaModel2.setType(4);
                                        arrayList2.add(mediaModel2);
                                        j2++;
                                    }
                                }
                                MultiVideoMedia multiVideoMedia2 = new MultiVideoMedia(arrayList2);
                                multiVideoMedia2.setExtraBundle(bundle2);
                                editConfig2.setMediaInfo(multiVideoMedia2);
                            }
                        }
                    } else {
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("creation_id", editConfig2.getCreationId());
                        bundle3.putString("shoot_way", editConfig2.getShootway());
                        AVChallenge challenge3 = editConfig2.getChallenge();
                        if (challenge3 != null) {
                            bundle3.putParcelable("extra_open_record_challenge", challenge3);
                        }
                        List<AVChallenge> challenges3 = editConfig2.getChallenges();
                        if (challenges3 != null) {
                            Intrinsics.checkNotNull(challenges3, "null cannot be cast to non-null type java.io.Serializable");
                            bundle3.putSerializable("av_challenge_list", (Serializable) challenges3);
                        }
                        if (ImTakeSameStyleAddBtnSetting.LIZ() && (stickerIdFromIM = editConfig2.getStickerIdFromIM()) != null) {
                            bundle3.putString("sticker_id_from_im", stickerIdFromIM);
                        }
                        bundle3.putBoolean("is_from_sys_share", true);
                        bundle3.putString("extra_share_app_name", shareConfig2.getAppName());
                        bundle3.putSerializable("extra_share_context", shareConfig2.getShareContext());
                        shareConfig2.getShareContext();
                        String file = shareConfig2.getFile();
                        Intrinsics.checkNotNull(file);
                        VideoMedia videoMedia = new VideoMedia(file);
                        videoMedia.setExtraBundle(bundle3);
                        editConfig2.setMediaInfo(videoMedia);
                    }
                    editServiceImpl.startEdit(context2, editConfig2);
                }
            }
        };
        List<String> videoList2 = shareConfig.getVideoList();
        if (videoList2 == null) {
            String file = shareConfig.getFile();
            Intrinsics.checkNotNull(file);
            videoList2 = CollectionsKt__CollectionsJVMKt.listOf(file);
        }
        IPageToCheckKt.LIZ(shareConfig.getShowErrorToast(), context, videoList2, shareConfig.getType(), abstractC524520Kat, shareConfig.getCheckStoragePermission(), checkMediaImportLegal);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.IEditService
    @Deprecated(message = "请使用creation 通过ComposerService打开编辑页")
    public final void startEditForLiveNotice(Activity context, EditConfig editConfig, UrlModel urlModel, LiveNoticeStruct liveNoticeStruct) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        Intrinsics.checkNotNullParameter(liveNoticeStruct, "liveNoticeStruct");
        EditServiceEnterInfiniBlockConfig editServiceEnterInfiniBlockConfig = EditServiceEnterInfiniBlockConfig.INSTANCE;
        String shootway = editConfig.getShootway();
        if (shootway == null) {
            shootway = "live_announce_submit";
        }
        String str = "";
        if (editServiceEnterInfiniBlockConfig.canEnterInfini(shootway)) {
            String enterFrom = editConfig.getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            String shootway2 = editConfig.getShootway();
            if (shootway2 != null) {
                str = shootway2;
            }
            LiveNoticeVideoComposerKt.LIZIZ(context, urlModel, liveNoticeStruct, enterFrom, str, new ALambdaS482S0200000_9(context, liveNoticeStruct, 29));
            return;
        }
        String enterFrom2 = editConfig.getEnterFrom();
        if (enterFrom2 == null) {
            enterFrom2 = "";
        }
        String shootway3 = editConfig.getShootway();
        if (shootway3 != null) {
            str = shootway3;
        }
        LiveNoticeVideoComposerKt.LIZ(context, urlModel, liveNoticeStruct, enterFrom2, str, new ALambdaS485S0200000_12(context, liveNoticeStruct, 98));
    }

    public static void LIZJ(Context context, ArrayList arrayList, Intent intent, EditConfig editConfig, Pair pair, final Function1 function1) {
        FragmentActivity fragmentActivity;
        C0QLQ cutOptimizedVideoChosenResultImpl;
        Pair pair2;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(intent);
            shortVideoContextLIZIZ.g = intent.getStringExtra("music_origin");
            shortVideoContextLIZIZ.B5 = Boolean.valueOf(intent.getBooleanExtra("extra_disable_music_module", false));
            shortVideoContextLIZIZ.A5 = intent.getStringExtra("extra_import_music_id");
            shortVideoContextLIZIZ.k = (UnModifyPublishParams) intent.getParcelableExtra("unmodifiable_publish_params");
            String str = (String) pair.getSecond();
            if (str != null) {
                shortVideoContextLIZIZ.b.j.xm(str);
            }
            C2268221DjV.LIZ().LJLIIIL().LJ(shortVideoContextLIZIZ, editConfig);
            intent.putParcelableArrayListExtra("key_choose_media_data", arrayList);
            intent.putExtra("key_short_video_context", shortVideoContextLIZIZ);
            intent.putExtra("extra_start_enter_edit_page", System.currentTimeMillis());
            EditImportModel editImportModel = new EditImportModel();
            editImportModel.setClipSourceType(0);
            editImportModel.setStickPointMode(false);
            C702560RaN.LJJI(intent, editImportModel);
            EditMusicModel editMusicModel = new EditMusicModel();
            editMusicModel.setSelectedFrom(shortVideoContextLIZIZ.g);
            editMusicModel.setDisableMusicModule(shortVideoContextLIZIZ.B5);
            editMusicModel.setImportMusicId(shortVideoContextLIZIZ.A5);
            C702560RaN.LJJIFFI(intent, editMusicModel);
            if (((Boolean) pair.getFirst()).booleanValue()) {
                cutOptimizedVideoChosenResultImpl = new PhotoMvChosenResultImpl(fragmentActivity, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.external.ui.EditServiceImpl$toEditPage$resultImpl$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        num.intValue();
                        Function1<Boolean, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.TRUE);
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                cutOptimizedVideoChosenResultImpl = new CutOptimizedVideoChosenResultImpl(fragmentActivity, MediaImportLimitHelper.LJFF, MediaImportLimitHelper.LJI, new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.external.ui.EditServiceImpl$toEditPage$resultImpl$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        num.intValue();
                        Function1<Boolean, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.TRUE);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            if (!EditServiceEnterInfiniBlockConfig.INSTANCE.canEnterInfini(editConfig.getShootway())) {
                Lazy lazy = EnterOldEditPageMarker.LIZ;
                EnterOldEditPageMarker.LIZJ("EditServiceImpl#toEditPage", new IllegalStateException("CutOptimizedVideoChosenResultImpl"));
                cutOptimizedVideoChosenResultImpl.LIZ(intent);
                return;
            }
            InfiniChosenResultImpl infiniChosenResultImpl = new InfiniChosenResultImpl(fragmentActivity, fragmentActivity);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (EnableTarotV2.LIZ()) {
                C0QZ8 c0qz8 = TarotV2.LJIIIZ;
                C0REM c0rem = new C0REM();
                c0rem.LIZIZ();
                c0rem.LIZ();
                Boolean bool = Boolean.TRUE;
                c0qz8.getClass();
                pair2 = TuplesKt.to(null, C0QZ8.LIZIZ(string, context, c0rem, null, null, bool));
            } else {
                C676230QXq c676230QXq = Tarot.LJIIIIZZ;
                Boolean bool2 = Boolean.TRUE;
                c676230QXq.getClass();
                pair2 = TuplesKt.to(C676230QXq.LIZIZ(string, context, null, null, bool2), null);
            }
            Tarot tarot = (Tarot) pair2.getFirst();
            TarotV2 tarotV2 = (TarotV2) pair2.getSecond();
            infiniChosenResultImpl.h = tarot;
            infiniChosenResultImpl.i = tarotV2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MediaModel mediaModelLIZ = (MediaModel) it.next();
                if (!(mediaModelLIZ instanceof MyMediaModel)) {
                    int i = MyMediaModel.B;
                    mediaModelLIZ = C0QW3.LIZ(mediaModelLIZ);
                }
                arrayList2.add(mediaModelLIZ);
            }
            infiniChosenResultImpl.LJIIJJI(arrayList2, shortVideoContextLIZIZ, intent, new ALambdaS283S0300000_9(function1, (Function1<? super Boolean, Unit>) tarot, (Tarot) tarotV2, (TarotV2) 5), new ALambdaS232S0300000_9(function1, (Function1<? super Boolean, Unit>) tarot, (Tarot) tarotV2, (TarotV2) 2));
        }
    }
}
