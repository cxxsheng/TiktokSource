package com.ss.android.ugc.aweme.shortvideo.edit;

import O.O;
import X.C01Z8;
import X.C02D8;
import X.C0S1H;
import X.C0S3S;
import X.C0SB9;
import X.C0SDL;
import X.C0TCY;
import X.C0TDB;
import X.C0TJT;
import X.C0TMS;
import X.C1776250wDM;
import X.C1FEY;
import X.C1FEZ;
import X.C1FTD;
import X.C1G59;
import X.C2268221DjV;
import X.C2318591FiY;
import X.C410370FwG;
import X.C530450KkS;
import X.C701330RWe;
import X.C711390Roc;
import X.C721060SAb;
import X.C745370T5o;
import X.C747830TFa;
import X.C748930TJg;
import X.C749830TMs;
import X.C757410Tge;
import X.InterfaceC716520Rwt;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.images.ImageAdjustInfo;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.ktv.AudioInterval;
import com.ss.android.ugc.aweme.ktv.KtvAudioParam;
import com.ss.android.ugc.aweme.ktv.ReverberationData;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.EnableSimplePublisher;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.FlashMobStickerPublishModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.HashtagStickerPublishModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InteractStickerPublishModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ShareToStoryPublishModel;
import com.ss.android.ugc.aweme.services.social.composer.slabs.StickerPublishModel;
import com.ss.android.ugc.aweme.session.pojo.FilterModelSessionReference;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.differ.Scenario;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.social.SocialData;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import dmt.av.video.SingleImageCoverBitmapData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS0S0202200_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class VideoPublishEditModelExt {
    public static final boolean LJIIIZ() {
        return !C2268221DjV.LIZ().getCommerceService().shouldUseCommerceMusic();
    }

    public static final boolean LJIIIIZZ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return videoPublishEditModel.isDuet();
    }

    public static final boolean LJIIL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return !videoPublishEditModel.musicSyncMode();
    }

    public static final boolean LJIL(VideoPublishEditModel videoPublishEditModel) {
        SlideImageTemplateModel slideImageTemplateModel;
        if (videoPublishEditModel == null || (slideImageTemplateModel = videoPublishEditModel.getSlideImageTemplateModel()) == null) {
            return false;
        }
        return slideImageTemplateModel.getUseImageTemplate();
    }

    public static final boolean LJJJI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return videoPublishEditModel.getEditGameModel().isGame();
    }

    public static final boolean LJJJJI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return videoPublishEditModel.getEditContextModel().isPhotoMvMode();
    }

    public static final boolean LJJJJZ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return videoPublishEditModel.getEditImportModel().isUploadType();
    }

    public static final boolean LJJLIIIJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return VideoPublishEditModelExtKt.LJIIIZ(videoPublishEditModel);
    }

    public static final boolean LIZJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!videoPublishEditModel.isImageEditMode() && videoPublishEditModel.getEditContextModel().isPhotoMvMode() && !videoPublishEditModel.isSmartMovieType()) {
            return false;
        }
        return true;
    }

    public static final String LJIIZILJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return LJIJ(videoPublishEditModel, AFLambdaS358S0000000_6.get$arr$(295));
    }

    public static final String LJIJI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return LJIJ(videoPublishEditModel, AFLambdaS358S0000000_6.get$arr$(296));
    }

    public static final int LJIJJLI(InterfaceC716520Rwt api) {
        Intrinsics.checkNotNullParameter(api, "api");
        C0S1H c0s1h = (C0S1H) api.Ll().getValue();
        if (c0s1h != null) {
            return c0s1h.getDuration();
        }
        return 0;
    }

    public static final boolean LJJIIZI(VideoPublishEditModel videoPublishEditModel) {
        String shootWay;
        EditReportModel editReportModel;
        if (videoPublishEditModel != null && (editReportModel = videoPublishEditModel.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        return Intrinsics.areEqual(shootWay, "replace_music");
    }

    public static final boolean LJJIJIL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        EditReportModel editReportModel = videoPublishEditModel.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return Intrinsics.areEqual(editReportModel.getShootWay(), "shopping_comment");
    }

    public static final boolean LJJIJL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return Intrinsics.areEqual(videoPublishEditModel.getEditReportModel().getShootWay(), "reedit");
    }

    public static final boolean LJJIJLIJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (LJJJ(videoPublishEditModel) && videoPublishEditModel.isBirthdayBlessMv() && LJJIL(videoPublishEditModel)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return C701330RWe.LJJIJLIJ(videoPublishEditModel.getEditReportModel().getShootWay());
    }

    public static final boolean LJJIZ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return Intrinsics.areEqual(videoPublishEditModel.getEditReportModel().getShootWay(), "cmt_upload");
    }

    public static final boolean LJJJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!videoPublishEditModel.isMvThemeVideoType() && !videoPublishEditModel.isCutSameVideoType()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJIZL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getEditContextModel().getVideoType() == 5) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJJJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        EditReportModel editReportModel = videoPublishEditModel.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return LJJJJJL(editReportModel);
    }

    public static final boolean LJJLIIIJJI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (C0SDL.LIZ() && !LJJJJJ(videoPublishEditModel) && videoPublishEditModel.isImageEditMode()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (LJIIJ(videoPublishEditModel)) {
            if ((videoPublishEditModel.isDuet() && !videoPublishEditModel.isDuet()) || videoPublishEditModel.isReaction() || LJJJ(videoPublishEditModel) || LJJJJL(videoPublishEditModel)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final StickerItemModel LJIJJ(List<? extends StickerItemModel> list) {
        if (!C410370FwG.LIZ(list) && list != null) {
            for (StickerItemModel stickerItemModel : list) {
                if (stickerItemModel.isSubtitle()) {
                    return stickerItemModel;
                }
            }
        }
        return null;
    }

    public static final boolean LJJIJIIJI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isUploadVideo() && !videoPublishEditModel.isFromShare()) {
            videoPublishEditModel.isMusicShareToDaily();
        }
        VideoPublishEditModelExtKt.LJLIL(videoPublishEditModel);
        if (!videoPublishEditModel.fromDraft()) {
            return false;
        }
        return videoPublishEditModel.isEnableOptimizedRatioMask();
    }

    public static final boolean LJJJJ(VideoPublishEditModel videoPublishEditModel) {
        MvCreateVideoData mvCreateVideoData;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CommentVideoModel commentVideoModel = videoPublishEditModel.commentVideoModel;
        if (commentVideoModel != null && commentVideoModel.getType() == 5) {
            if ((LJJJJI(videoPublishEditModel) && !videoPublishEditModel.isTextMode && (mvCreateVideoData = videoPublishEditModel.mvCreateVideoData) != null && mvCreateVideoData.getImageCount() == 1) || (VideoPublishEditModelExtKt.LJL(videoPublishEditModel) && VideoPublishEditModelExtKt.LJJJJJ(videoPublishEditModel) == 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJJJJL(EditReportModel editReportModel) {
        Intrinsics.checkNotNullParameter(editReportModel, "<this>");
        if (!Intrinsics.areEqual(editReportModel.getShootWay(), "comment_page") && !Intrinsics.areEqual(editReportModel.getShootWay(), "comment_rate")) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if ((videoPublishEditModel.isFastImport() || videoPublishEditModel.clipSupportCut() || videoPublishEditModel.hasOriginalSound() || videoPublishEditModel.isDuetUploadVideo()) && !videoPublishEditModel.isMuted) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJLI(VideoPublishEditModel videoPublishEditModel) {
        MvCreateVideoData mvCreateVideoData;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if ((!LJJJJI(videoPublishEditModel) || videoPublishEditModel.isTextMode || (mvCreateVideoData = videoPublishEditModel.mvCreateVideoData) == null || mvCreateVideoData.getImageCount() != 1) && (!VideoPublishEditModelExtKt.LJL(videoPublishEditModel) || VideoPublishEditModelExtKt.LJJJJJ(videoPublishEditModel) != 1)) {
            return false;
        }
        return true;
    }

    public static final void LJJL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        if (creationId != null && !StringsKt__StringsKt.isBlank(creationId)) {
            C2268221DjV.LIZ().LJJJJJ().saveCheckPoint(videoPublishEditModel, creationId, 1, true);
        }
    }

    public static final boolean LJIIJJI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isImageEditMode()) {
            return true;
        }
        if (videoPublishEditModel.mCurMusicLength <= 0 || videoPublishEditModel.isKtvMode()) {
            return false;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoundLoop, enableCutMusic enableSoundLoopByHand = ");
        sb.append(LJIIL(videoPublishEditModel));
        sb.append("; videoDuration = ");
        sb.append(videoPublishEditModel.getVideoLength());
        sb.append("; musicDuration = ");
        sb.append(videoPublishEditModel.mCurMusicLength);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        if (LJIIL(videoPublishEditModel) || videoPublishEditModel.getVideoLength() < videoPublishEditModel.mCurMusicLength) {
            return true;
        }
        return false;
    }

    public static final boolean LJIILIIL(VideoPublishEditModel videoPublishEditModel) {
        CommentVideoModel commentVideoModel;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if ((LJJJ(videoPublishEditModel) && !LJJJJI(videoPublishEditModel)) || LJJJJIZL(videoPublishEditModel) || videoPublishEditModel.isDuet() || videoPublishEditModel.isReaction() || videoPublishEditModel.isImageEditMode() || videoPublishEditModel.isSocialExpressPublishVideo() || videoPublishEditModel.isKtvMode() || !CreativeLoginDSLKt.LJFF() || (videoPublishEditModel.isCanvasPhoto() && (commentVideoModel = videoPublishEditModel.commentVideoModel) != null && commentVideoModel.getType() == 5)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJIL(VideoPublishEditModel videoPublishEditModel) {
        MvCreateVideoData mvCreateVideoData;
        String musicPath;
        List<String> list;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isMvThemeVideoType() && (((mvCreateVideoData = videoPublishEditModel.mvCreateVideoData) != null && (list = mvCreateVideoData.musicIds) != null && !list.isEmpty()) || (!videoPublishEditModel.isTextMode && (musicPath = videoPublishEditModel.getMusicPath()) != null && musicPath.length() != 0))) {
            return false;
        }
        SocialData socialData = videoPublishEditModel.getSocialData();
        if ((socialData == null || socialData.getExtraSocialExpressType() != 5) && !videoPublishEditModel.isStickPointMode() && LIZJ(videoPublishEditModel)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJLIIIIJ(VideoPublishEditModel videoPublishEditModel) {
        CommentVideoModel commentVideoModel;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!videoPublishEditModel.isAIGCCreation() && !LJJIZ(videoPublishEditModel) && (((commentVideoModel = videoPublishEditModel.commentVideoModel) == null || commentVideoModel.getType() != 5) && EnableSimplePublisher.LIZLLL())) {
            if (EnableSimplePublisher.LIZJ() == 1 && EnableSimplePublisher.LIZLLL()) {
                return true;
            }
            if (EnableSimplePublisher.LIZIZ()) {
                return LJJIJIIJI(videoPublishEditModel);
            }
            if (EnableSimplePublisher.LIZJ() == 3 && EnableSimplePublisher.LIZLLL()) {
                if (!videoPublishEditModel.isUploadVideo() && (VideoPublishEditModelExtKt.LJLIL(videoPublishEditModel) || VideoPublishEditModelExtKt.LJLILLLLZI(videoPublishEditModel))) {
                    return true;
                }
            } else if (EnableSimplePublisher.LIZ() && (VideoPublishEditModelExtKt.LJLIL(videoPublishEditModel) || VideoPublishEditModelExtKt.LJLILLLLZI(videoPublishEditModel))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJJLIIIJJIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketDefaultSettings r0 = com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings.LIZ()
            boolean r0 = r0.getEnable()
            r3 = 1
            if (r0 == 0) goto L54
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r4.getEditContextModel()
            int r1 = r0.getActivityVideoType()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r4.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            if (r0 != 0) goto L24
            java.lang.String r0 = ""
        L24:
            boolean r0 = X.C749810TMq.LIZ(r1, r0)
            if (r0 != 0) goto L54
            r2 = 1
        L2b:
            com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo r0 = r4.redPacketInfo
            if (r0 == 0) goto L52
            boolean r1 = r0.isMicroGameSwitchOn()
        L33:
            if (r2 == 0) goto L56
            if (r1 != 0) goto L41
            com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo r0 = r4.redPacketInfo
            if (r0 == 0) goto L56
            boolean r0 = r0.hasPaid()
            if (r0 == 0) goto L56
        L41:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r4.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            boolean r0 = X.C701330RWe.LJJIJLIJ(r0)
            if (r0 != 0) goto L56
            if (r1 == 0) goto L56
            return r3
        L52:
            r1 = 0
            goto L33
        L54:
            r2 = 0
            goto L2b
        L56:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt.LJJLIIIJJIZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJFF(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = X.C703480Rbr.LIZ()
            r5 = 0
            if (r0 == 0) goto Ld
            return r5
        Ld:
            int r1 = X.C3161014i.LIZ()
            java.lang.String r4 = "shoot"
            r3 = 0
            r2 = 1
            if (r1 == r2) goto L75
            r0 = 2
            if (r1 == r0) goto L62
            r0 = 3
            if (r1 == r0) goto L9c
        L1d:
            r1 = 1
        L1e:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r6.getEditReportModel()
            if (r0 == 0) goto L4a
            java.lang.String r0 = r0.getContentType()
            if (r0 == 0) goto L4a
            int r0 = r0.length()
            if (r0 == 0) goto L4a
            boolean r0 = X.C019F.LIZ()
            if (r0 == 0) goto L4a
            com.google.gson.Gson r0 = com.ss.android.ugc.aweme.music.util.KevaUtils.LIZ
            boolean r0 = X.C019H.LIZ()
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C1337250knI.LIZ(r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        L4a:
            if (r1 != 0) goto L9e
            if (r3 == 0) goto L57
            boolean r0 = r3.booleanValue()
            r0 = r0 ^ 1
            if (r0 != r2) goto L57
        L56:
            return r5
        L57:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L9e
            if (r3 == 0) goto L56
            goto L9e
        L62:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r6.getEditReportModel()
            if (r0 == 0) goto L73
            java.lang.String r0 = r0.getContentSource()
        L6c:
            boolean r0 = android.text.TextUtils.equals(r0, r4)
            if (r0 != 0) goto L9c
            goto L1d
        L73:
            r0 = r3
            goto L6c
        L75:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r6.getEditReportModel()
            if (r0 == 0) goto L9a
            java.lang.String r1 = r0.getShootWay()
        L7f:
            java.lang.String r0 = "direct_shoot"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r6.getEditReportModel()
            if (r0 == 0) goto L98
            java.lang.String r0 = r0.getContentSource()
        L91:
            boolean r0 = android.text.TextUtils.equals(r0, r4)
            if (r0 != 0) goto L9c
            goto L1d
        L98:
            r0 = r3
            goto L91
        L9a:
            r1 = r3
            goto L7f
        L9c:
            r1 = 0
            goto L1e
        L9e:
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt.LJFF(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):boolean");
    }

    public static final boolean LJIIJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getEditContextModel().getOriginal() == 0) {
            if (C01Z8.LIZIZ.LIZ.getForbidVoiceChangeOnEditPage().booleanValue()) {
                return false;
            }
        } else if (((videoPublishEditModel.isDuet() && !videoPublishEditModel.isDuet()) || videoPublishEditModel.isReaction() || LJJJJIZL(videoPublishEditModel) || LJJJ(videoPublishEditModel) || videoPublishEditModel.isStickPointMode()) && C01Z8.LIZIZ.LIZ.getForbidVoiceChangeOnEditPage().booleanValue()) {
            return false;
        }
        if (videoPublishEditModel.isStickPointMode() || videoPublishEditModel.isKtvMode()) {
            return false;
        }
        if ((!videoPublishEditModel.isDuet() || videoPublishEditModel.isDuet()) && !videoPublishEditModel.isReaction() && !LJJJJIZL(videoPublishEditModel) && !LJJJ(videoPublishEditModel) && !LJJJJL(videoPublishEditModel) && !videoPublishEditModel.isStickPointMode()) {
            return true;
        }
        return false;
    }

    public static final String LJIILLIIL(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str) && !Intrinsics.areEqual(str, Constants.ACCEPT_TIME_SEPARATOR_SP) && !Intrinsics.areEqual(str, "0") && !Intrinsics.areEqual(str, GeckoXAdapter.INVALID_BUCKET_ID) && !Intrinsics.areEqual(str, "0,0")) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                String str2 = (String) obj;
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && !Intrinsics.areEqual(str2, "0") && !Intrinsics.areEqual(str2, GeckoXAdapter.INVALID_BUCKET_ID) && !StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "null", false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            ToolsLogBusiness.PropInfo propInfo = ToolsLogBusiness.PropInfo.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("formatEffectIds result: ");
            sb.append(strJoinToString$default);
            sb.append(", formatPropIds Size: ");
            sb.append(arrayList.size());
            sb.append(", sourceValue: ");
            sb.append(str);
            C1G59.LJIILIIL(propInfo, StringBuilderCache.release(sb));
            return strJoinToString$default;
        }
        return "";
    }

    public static final String LJJJZ(VideoPublishEditModel videoPublishEditModel) {
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        SimpleTextStickerData simpleTextStickerData;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        StringBuilder sb = new StringBuilder();
        for (StickerItemModel stickerItemModel : videoPublishEditModel.infoStickerModel.stickers) {
            if (stickerItemModel != null && stickerItemModel.isTextSticker() && (simpleTextStickerData = (SimpleTextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, SimpleTextStickerData.class)) != null && simpleTextStickerData.getHasReadTextAudio()) {
                sb.append(simpleTextStickerData.getSelectTabName());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (videoPublishEditModel.hasFlashMobReadAudio()) {
            InteractStickerStruct flashMobStruct = videoPublishEditModel.getFlashMobStruct();
            if (flashMobStruct != null && (flashMobInfoStruct = flashMobStruct.flashMobInfo) != null) {
                str = flashMobInfoStruct.selectTabName;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strSubstring = string.substring(0, sb.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return "";
    }

    public static final boolean LJJJJLL(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return TextUtils.isEmpty(str2);
        }
        return Intrinsics.areEqual(str, str2);
    }

    public static final int LIZIZ(int i, VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!LJJJ(videoPublishEditModel) && i > videoPublishEditModel.mCurMusicLength + 1000 && LJIIL(videoPublishEditModel)) {
            return 1;
        }
        return 0;
    }

    public static final boolean LJJIII(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2) {
        if (videoPublishEditModel != null) {
            if (videoPublishEditModel2 == null) {
                return true;
            }
            if (videoPublishEditModel.getPreviewInfo() != null && videoPublishEditModel2.getPreviewInfo() != null && videoPublishEditModel2.getPreviewInfo().getPreviewVideoLength() != videoPublishEditModel.getPreviewInfo().getPreviewVideoLength()) {
                return true;
            }
        } else if (videoPublishEditModel2 != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIIZ(AudioEffectParam audioEffectParam, AudioEffectParam audioEffectParam2) {
        if (audioEffectParam != null) {
            if (audioEffectParam2 == null || !LJJJJLL(audioEffectParam.getUploadId(), audioEffectParam2.getUploadId()) || audioEffectParam.getTrackType() != audioEffectParam2.getTrackType() || audioEffectParam.getSeqIn() != audioEffectParam2.getSeqIn() || audioEffectParam.getSeqOut() != audioEffectParam2.getSeqOut()) {
                return true;
            }
            return false;
        }
        if (audioEffectParam2 != null) {
            return true;
        }
        return false;
    }

    public static final void LJJJLL(VideoPublishEditModel videoPublishEditModel, List<? extends InteractStickerStruct> list) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(list, "list");
        MainBusinessContext mainBusinessContext = videoPublishEditModel.getMainBusinessContext();
        InteractTrackPage interactTrackPage = InteractTrackPage.TRACK_PAGE_EDIT;
        List listLIZLLL = C0TMS.LIZLLL(mainBusinessContext, interactTrackPage);
        if (listLIZLLL == null) {
            listLIZLLL = new ArrayList();
        }
        listLIZLLL.addAll(list);
        videoPublishEditModel.setMainBusinessData(C0TMS.LJIJI(videoPublishEditModel.getMainBusinessContext(), listLIZLLL, interactTrackPage));
    }

    public static final String LJJLIIIJILLIZJL(VideoPublishEditModel videoPublishEditModel, List<String> list) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (VideoPublishEditModelExt$splitListToSingleString$1) new Function1<String, CharSequence>() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt$splitListToSingleString$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append('\"');
                sb.append(it);
                sb.append('\"');
                return StringBuilderCache.release(sb);
            }
        }, 30, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public static final SingleImageCoverBitmapData LJ(VideoPublishEditModel videoPublishEditModel, String path) {
        String previewBitmapUri;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        SingleImageCoverBitmapData singleImageCoverBitmapData = videoPublishEditModel.singleImageCoverBitmapData;
        if (singleImageCoverBitmapData != null) {
            int itemCoverWidth = singleImageCoverBitmapData.getItemCoverWidth();
            int id = singleImageCoverBitmapData.getId();
            long date = singleImageCoverBitmapData.getDate();
            int mediaType = singleImageCoverBitmapData.getMediaType();
            int srcWidth = singleImageCoverBitmapData.getSrcWidth();
            int srcHeight = singleImageCoverBitmapData.getSrcHeight();
            String previewBitmapUri2 = singleImageCoverBitmapData.getPreviewBitmapUri();
            if (previewBitmapUri2 != null && previewBitmapUri2.length() != 0) {
                previewBitmapUri = path;
            } else {
                previewBitmapUri = singleImageCoverBitmapData.getPreviewBitmapUri();
            }
            return new SingleImageCoverBitmapData(path, itemCoverWidth, id, date, mediaType, srcWidth, srcHeight, previewBitmapUri, LiveAudienceAvatarConfig.DEFAULT, null);
        }
        return null;
    }

    public static final String LJIJ(VideoPublishEditModel videoPublishEditModel, Function1<? super JSONObject, String> function1) {
        String propSearchParams;
        ArrayList arrayList = new ArrayList();
        ArrayList<TimeSpeedModelExtension> allSegment = videoPublishEditModel.getAllSegment();
        if (allSegment != null) {
            Iterator<TimeSpeedModelExtension> it = allSegment.iterator();
            while (it.hasNext()) {
                StickerInfo stickerInfo = it.next().getStickerInfo();
                if (stickerInfo != null && (propSearchParams = stickerInfo.getPropSearchParams()) != null) {
                    try {
                        String strInvoke = function1.invoke(new JSONObject(propSearchParams));
                        if (strInvoke != null) {
                            arrayList.add(strInvoke);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid41", "gseali", "org/json/JSONException", ProfileManager.VERSION);
                        C1G59.LJIIIZ(C530450KkS.LIZIZ, e);
                    }
                }
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static final boolean LJJ(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel mOriginModel) {
        List<StickerItemModel> list;
        InfoStickerModel infoStickerModel;
        List<StickerItemModel> list2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(mOriginModel, "mOriginModel");
        InfoStickerModel infoStickerModel2 = mOriginModel.infoStickerModel;
        boolean z = false;
        if (infoStickerModel2 != null) {
            if (videoPublishEditModel.infoStickerModel != null) {
                StickerItemModel stickerItemModelLJIJJ = LJIJJ(infoStickerModel2.stickers);
                StickerItemModel stickerItemModelLJIJJ2 = LJIJJ(videoPublishEditModel.infoStickerModel.stickers);
                if (stickerItemModelLJIJJ == null) {
                    if (stickerItemModelLJIJJ2 == null) {
                        return false;
                    }
                } else if (stickerItemModelLJIJJ2 != null) {
                    Intrinsics.checkNotNull(stickerItemModelLJIJJ);
                    String str = stickerItemModelLJIJJ.path;
                    Intrinsics.checkNotNull(stickerItemModelLJIJJ2);
                    if (LJJJJLL(str, stickerItemModelLJIJJ2.path) && stickerItemModelLJIJJ.rotateAngle == stickerItemModelLJIJJ2.rotateAngle && stickerItemModelLJIJJ.scale == stickerItemModelLJIJJ2.scale && stickerItemModelLJIJJ.currentOffsetX == stickerItemModelLJIJJ2.currentOffsetX) {
                        if (stickerItemModelLJIJJ.currentOffsetY == stickerItemModelLJIJJ2.currentOffsetY) {
                            z = true;
                        }
                        return !z;
                    }
                }
                return true;
            }
        } else {
            InfoStickerModel infoStickerModel3 = videoPublishEditModel.infoStickerModel;
            if (infoStickerModel3 != null && (list = infoStickerModel3.stickers) != null && !list.isEmpty()) {
                return true;
            }
        }
        if (videoPublishEditModel.infoStickerModel != null || (infoStickerModel = mOriginModel.infoStickerModel) == null || (list2 = infoStickerModel.stickers) == null || list2.isEmpty()) {
            return false;
        }
        return true;
    }

    public static final boolean LJJI(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel mOriginModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(mOriginModel, "mOriginModel");
        if (!LJJJJLL(mOriginModel.musicId, videoPublishEditModel.musicId) || mOriginModel.voiceVolume != videoPublishEditModel.voiceVolume || mOriginModel.musicVolume != videoPublishEditModel.musicVolume || mOriginModel.mMusicStart != videoPublishEditModel.mMusicStart || mOriginModel.mMusicEnd != videoPublishEditModel.mMusicEnd || mOriginModel.getEditMusicModel().getVoiceVolumeDisable() != videoPublishEditModel.getEditMusicModel().getVoiceVolumeDisable()) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIIJ(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel mOriginModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(mOriginModel, "mOriginModel");
        List<Integer> videoRotateArray = videoPublishEditModel.getVideoRotateArray();
        List<Integer> videoRotateArray2 = mOriginModel.getVideoRotateArray();
        if (videoRotateArray != null && videoRotateArray2 != null) {
            if (videoRotateArray.size() != videoRotateArray2.size()) {
                return true;
            }
            if (videoRotateArray.isEmpty()) {
                return false;
            }
            int size = videoRotateArray.size();
            for (int i = 0; i < size; i++) {
                if (videoRotateArray.get(i).intValue() != videoRotateArray2.get(i).intValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJJIJIIJIL(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel mOriginModel) {
        String selectedFilterResId;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(mOriginModel, "mOriginModel");
        FilterModelSessionReference filterModel = mOriginModel.getFilterModel();
        String selectedFilterResId2 = null;
        if (filterModel != null) {
            selectedFilterResId = filterModel.getSelectedFilterResId();
        } else {
            selectedFilterResId = null;
        }
        FilterModelSessionReference filterModel2 = videoPublishEditModel.getFilterModel();
        if (filterModel2 != null) {
            selectedFilterResId2 = filterModel2.getSelectedFilterResId();
        }
        if (!LJJJJLL(selectedFilterResId, selectedFilterResId2) || !mOriginModel.getFilterModel().getFilterIntensity().equals(videoPublishEditModel.getFilterModel().getFilterIntensity())) {
            return true;
        }
        return false;
    }

    public static final void LJJLI(VideoPublishEditModel videoPublishEditModel, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        videoPublishEditModel.getEditContextModel().setOriginAvatarUri(str);
        try {
            JSONArray jSONArray = new JSONArray(videoPublishEditModel.unmodifierPublishParams.getRelatedReviewContent());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                if (jSONObject.has("biz") && JSONObjectProtectorUtils.getInt(jSONObject, "biz") == 4) {
                    jSONObject.put(MiPushMessage.KEY_CONTENT, str);
                }
            }
            videoPublishEditModel.unmodifierPublishParams.setRelatedReviewContent(jSONArray.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid41", "seavrel3rev2con2", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C1776250wDM.LIZIZ, O.C("VideoComposerAdapter -> update origin avatar fail: ", e.getMessage()));
        }
    }

    public static final TuningData LJI(VideoPublishEditModel videoPublishEditModel, ReverberationData reverberationData) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(reverberationData, "reverberationData");
        int iLIZ = (int) C711390Roc.LIZ(videoPublishEditModel.getPreviewInfo());
        TuningData tuningData = new TuningData(null, false, null, new ArrayList(), new ArrayList(), null, null, null, null, 0, null, true, 0, false, null, new ArrayList(), false, null, null, null, 0);
        KtvAudioParam ktvAudioParam = new KtvAudioParam();
        ktvAudioParam.setPlayStart(0);
        ktvAudioParam.setDuration(iLIZ);
        ktvAudioParam.getTimeList().add(new AudioInterval(ktvAudioParam.getPlayStart(), ktvAudioParam.getDuration()));
        tuningData.setSubTrack(ktvAudioParam);
        tuningData.setSubTrackPath(videoPublishEditModel.getEditDuetModel().getDuetAudioPath());
        tuningData.setVideoDuration(iLIZ);
        tuningData.setReverberation(reverberationData);
        tuningData.setDuetSing(true);
        tuningData.setRecordBGMDelay(Integer.valueOf(videoPublishEditModel.getRecordBgmDelay()));
        return tuningData;
    }

    public static final boolean LJII(ImageAlbumData imageAlbumData, ImageAlbumData imageAlbumData2) {
        if (imageAlbumData2 != null && imageAlbumData != null) {
            if (imageAlbumData2.getImageAlbumItems().size() != imageAlbumData.getImageAlbumItems().size()) {
                return true;
            }
            int size = imageAlbumData.getImageAlbumItems().size();
            for (int i = 0; i < size; i++) {
                String editPath = imageAlbumData.getImageAlbumItems().get(i).getEditPath();
                ImageAdjustInfo imageAdjustInfo = imageAlbumData.getImageAlbumItems().get(i).getImageAdjustInfo();
                String editPath2 = imageAlbumData2.getImageAlbumItems().get(i).getEditPath();
                ImageAdjustInfo imageAdjustInfo2 = imageAlbumData2.getImageAlbumItems().get(i).getImageAdjustInfo();
                if (LJJJJLL(editPath, editPath2)) {
                    if (imageAdjustInfo == null) {
                        if (imageAdjustInfo2 == null) {
                        }
                    } else if (imageAdjustInfo2 != null) {
                        Intrinsics.checkNotNull(imageAdjustInfo);
                        float scale = imageAdjustInfo.getScale();
                        Intrinsics.checkNotNull(imageAdjustInfo2);
                        if (scale == imageAdjustInfo2.getScale() && imageAdjustInfo.getTransX() == imageAdjustInfo2.getTransX() && imageAdjustInfo.getTransY() == imageAdjustInfo2.getTransY() && imageAdjustInfo.getTransY() == imageAdjustInfo2.getTransY() && imageAdjustInfo.getSelectedIndex() == imageAdjustInfo2.getSelectedIndex() && imageAdjustInfo.isScale() == imageAdjustInfo2.isScale() && imageAdjustInfo.getResultWidth() == imageAdjustInfo2.getResultWidth() && imageAdjustInfo.getResultHeight() == imageAdjustInfo2.getResultHeight()) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static final void LJIILL(VideoPublishEditModel videoPublishEditModel, C0TJT event) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        C747830TFa.LIZ(event.LIZIZ);
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.OLD_PUBLISH_PAGE_BACK_EDIT_PAGE;
        C748930TJg.LJIIJ(event.LIZIZ, new C1FTD(awemePermissionModifierTag, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
        videoPublishEditModel.setPOIModel(event.LIZJ);
        videoPublishEditModel.setChallenges(event.LJ);
        videoPublishEditModel.getEditPermissionModel().setCommentSetting(event.LJFF);
        videoPublishEditModel.defaultSelectStickerPoi = event.LIZLLL;
        videoPublishEditModel.compileProbeResult = event.LJII;
        videoPublishEditModel.setCommerceModel(event.LJIIIIZZ);
        videoPublishEditModel.getEditPermissionModel().setDownloadType(String.valueOf(event.LJIIIZ));
        videoPublishEditModel.getEditPermissionModel().setShareToDailyType(event.LJIILIIL);
        videoPublishEditModel.getEditPermissionModel().setDuetType(event.LJIIJ);
        videoPublishEditModel.getEditPermissionModel().setCommentPermissionStatus(event.LJIIJJI);
        videoPublishEditModel.getEditPermissionModel().setDanType(event.LJIIL);
        videoPublishEditModel.microAppId = null;
        videoPublishEditModel.microAppModel = null;
        videoPublishEditModel.microAppExtraInfo = event.LJJIIJ;
        videoPublishEditModel.setPublishModel(event.LIZ);
        videoPublishEditModel.publishExternalModel = event.LJIIZILJ;
        videoPublishEditModel.nearbyModel = event.LJIJ;
        C1FTD c1ftd = new C1FTD(awemePermissionModifierTag, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null);
        EditPermissionModel editPermissionModel2 = videoPublishEditModel.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
        List<User> excludeUserList = event.LJIILJJIL;
        Intrinsics.checkNotNullExpressionValue(excludeUserList, "excludeUserList");
        C748930TJg.LJII(c1ftd, editPermissionModel2, excludeUserList);
        EditPermissionModel editPermissionModel3 = videoPublishEditModel.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
        List<User> partSeeUserList = event.LJIILL;
        Intrinsics.checkNotNullExpressionValue(partSeeUserList, "partSeeUserList");
        C748930TJg.LJIIIZ(c1ftd, editPermissionModel3, partSeeUserList);
        videoPublishEditModel.getEditPermissionModel().setAllowRecommend(event.LJIILLIIL);
        videoPublishEditModel.getEditPermissionModel().setShouldHideInMyWorks(event.LJIJJLI);
        videoPublishEditModel.appletXiguaPublishSaveInfo = event.LJJI;
        videoPublishEditModel.setAnchorNoteModel(event.LJJIFFI);
        videoPublishEditModel.setHasUserSelectCover(Boolean.valueOf(event.LJIL));
        videoPublishEditModel.importInfoList = event.LJJII;
        videoPublishEditModel.setShareModel(event.LJJIII);
        videoPublishEditModel.setSlideImageTemplateModel(event.LJJIIJZLJL);
        videoPublishEditModel.setSlideGenericTemplateModel(event.LJJIIZ);
        event.LJI.fillModel(videoPublishEditModel);
    }

    public static final boolean LJJIJ(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel mOriginModel) {
        ArrayList<EffectPointModel> arrayList;
        ArrayList<EffectPointModel> arrayList2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(mOriginModel, "mOriginModel");
        ArrayList<EffectPointModel> arrayList3 = videoPublishEditModel.mEffectList;
        if ((arrayList3 == null || arrayList3.isEmpty()) && ((arrayList = mOriginModel.mEffectList) == null || arrayList.isEmpty())) {
            return false;
        }
        ArrayList<EffectPointModel> arrayList4 = videoPublishEditModel.mEffectList;
        if (arrayList4 == null || arrayList4.isEmpty() || (arrayList2 = mOriginModel.mEffectList) == null || arrayList2.isEmpty() || videoPublishEditModel.mEffectList.size() != mOriginModel.mEffectList.size()) {
            return true;
        }
        int size = videoPublishEditModel.mEffectList.size();
        for (int i = 0; i < size; i++) {
            EffectPointModel effectPointModel = mOriginModel.mEffectList.get(i);
            EffectPointModel effectPointModel2 = videoPublishEditModel.mEffectList.get(i);
            Intrinsics.checkNotNullExpressionValue(effectPointModel2, "get(...)");
            EffectPointModel effectPointModel3 = effectPointModel2;
            if (!Intrinsics.areEqual(effectPointModel.getKey(), effectPointModel3.getKey()) || effectPointModel.getType() != effectPointModel3.getType() || effectPointModel.getStartPoint() != effectPointModel3.getStartPoint() || effectPointModel.getEndPoint() != effectPointModel3.getEndPoint()) {
                return true;
            }
        }
        return false;
    }

    public static final void LJJJLZIJ(VideoPublishEditModel videoPublishEditModel, List<? extends StickerPublishModel> modelList) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        List listLIZLLL = C0TMS.LIZLLL(videoPublishEditModel.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLIZLLL == null) {
            listLIZLLL = new ArrayList();
        }
        for (StickerPublishModel stickerPublishModel : modelList) {
            if (stickerPublishModel instanceof InteractStickerPublishModel) {
                listLIZLLL.add(((InteractStickerPublishModel) stickerPublishModel).getInteractStickerStruct());
            }
            if (stickerPublishModel instanceof HashtagStickerPublishModel) {
                videoPublishEditModel.getPublishModel().getHashtagTextList().add(((HashtagStickerPublishModel) stickerPublishModel).getHashtagName());
            }
            if (videoPublishEditModel.infoStickerModel == null) {
                videoPublishEditModel.infoStickerModel = new InfoStickerModel(C2268221DjV.LIZ().LJJIJL().LIZIZ(videoPublishEditModel.getEditContextModel().getCreationId(), DraftResourceType.STICKER));
            }
            if (!(stickerPublishModel instanceof ShareToStoryPublishModel) && !(stickerPublishModel instanceof FlashMobStickerPublishModel)) {
                videoPublishEditModel.infoStickerModel.addSticker(stickerPublishModel.getStickerItemModel());
            }
        }
        videoPublishEditModel.setMainBusinessData(C0TMS.LJIJI(videoPublishEditModel.getMainBusinessContext(), listLIZLLL, InteractTrackPage.TRACK_PAGE_EDIT));
    }

    public static final void LJJIIJZLJL(VideoPublishEditModel videoPublishEditModel, VideoPublishConfig videoPublishConfig) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        MediaModel mediaModel = new MediaModel(0L);
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        videoPublishEditModel.setNewVersion(3);
        String filePath = videoPublishConfig.getFilePath();
        mediaModel.setFileLocalUriPath(filePath);
        C757410Tge c757410TgeLJIILJJIL = FileMetaInfoQueryManager.LJIILJJIL(14, filePath, true);
        mediaModel.setDuration(c757410TgeLJIILJJIL.LJI);
        mediaModel.setWidth(c757410TgeLJIILJJIL.LJ);
        mediaModel.setHeight(c757410TgeLJIILJJIL.LJFF);
        mediaModel.setLatitude(c757410TgeLJIILJJIL.LIZLLL);
        mediaModel.setLongitude(c757410TgeLJIILJJIL.LIZJ);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VideoSegment(mediaModel));
        Workspace mWorkspace = C1FEZ.LIZ();
        videoPublishEditModel.mWorkspace = mWorkspace;
        Intrinsics.checkNotNullExpressionValue(mWorkspace, "mWorkspace");
        videoPublishEditModel.setPreviewInfo(C0SB9.LIZ(true, mWorkspace, arrayList, new long[]{-1, -1}));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[VideoPublishModelValidity] importVideoInformation: ");
        sb.append(videoPublishEditModel.isPreviewInfoValid());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        videoPublishEditModel.getTranscodingModel().setOutputHeight(videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoFileInfo().getHeight());
        videoPublishEditModel.getTranscodingModel().setOutputWidth(videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoFileInfo().getWidth());
        videoPublishEditModel.mVideoCanvasHeight = videoPublishEditModel.getTranscodingModel().getOutputHeight();
        videoPublishEditModel.mVideoCanvasWidth = videoPublishEditModel.getTranscodingModel().getOutputWidth();
        if (videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo() != null) {
            VideoCutInfo videoCutInfo = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo();
            Intrinsics.checkNotNull(videoCutInfo);
            long end = videoCutInfo.getEnd();
            VideoCutInfo videoCutInfo2 = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo();
            Intrinsics.checkNotNull(videoCutInfo2);
            float start = end - videoCutInfo2.getStart();
            VideoCutInfo videoCutInfo3 = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo();
            Intrinsics.checkNotNull(videoCutInfo3);
            videoPublishEditModel.setVideoLength((int) (start / videoCutInfo3.getSpeed()));
        }
        videoPublishEditModel.getPreviewInfo().setPreviewVideoLength((int) mediaModel.getDuration());
        videoPublishEditModel.getEditImportModel().setVideoCount(1);
    }

    public static final void LJIILJJIL(VideoPublishEditModel videoPublishEditModel, VideoPublishConfig videoPublishConfig) throws JSONException {
        String str;
        String str2;
        String contentSource;
        String contentType;
        boolean zBooleanValue;
        String string;
        int i;
        List<AVChallenge> challenges;
        ArrayList<String> hashTags;
        String string2;
        String string3;
        String string4;
        String activityMobJson;
        String activityMobJson2;
        String activityMobJson3;
        Boolean enterRecordWithoutLogin;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        videoPublishEditModel.isFromShareLink = true;
        videoPublishEditModel.isFromCreatorWeekly = videoPublishConfig.getShowCancel();
        ShareContext shareContext = videoPublishConfig.getShareContext();
        if (shareContext != null) {
            str = shareContext.mAppName;
        } else {
            str = null;
        }
        videoPublishEditModel.shareLinkAppName = str;
        if (TextUtils.isEmpty(videoPublishEditModel.mDir)) {
            str2 = C1FEY.LIZ;
        } else {
            str2 = videoPublishEditModel.mDir;
        }
        videoPublishEditModel.mDir = str2;
        videoPublishEditModel.mEncodedAudioOutputFile = videoPublishEditModel.mWorkspace.KR().getPath();
        videoPublishEditModel.mParallelUploadOutputFile = videoPublishEditModel.mWorkspace.Qn().getPath();
        videoPublishEditModel.getFilterModel().setFilter(0);
        videoPublishEditModel.getFilterModel().setFilterIntensity(Float.valueOf(-1.0f));
        videoPublishEditModel.mRecordVideoSelectedFilterIndex = 0;
        videoPublishEditModel.mRecordVideoSelectedFilterIntensity = -1.0f;
        videoPublishEditModel.mCameraPosition = 0;
        BeautyModel beautyModel = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
        beautyModel.setBeautyType(-1);
        beautyModel.setFaceBeauty(0);
        beautyModel.setUseBeauty(0);
        videoPublishEditModel.setBeautyModel(beautyModel);
        videoPublishEditModel.mOutputFile = videoPublishEditModel.mWorkspace.NR().getPath();
        EditReportModel editReportModel = new EditReportModel();
        editReportModel.setDraftId(0);
        editReportModel.setShootWay(videoPublishConfig.getShootWay());
        EditReportModel reportModel = videoPublishConfig.getReportModel();
        if (reportModel != null) {
            contentSource = reportModel.getContentSource();
        } else {
            contentSource = null;
        }
        editReportModel.setContentSource(contentSource);
        EditReportModel reportModel2 = videoPublishConfig.getReportModel();
        if (reportModel2 != null) {
            contentType = reportModel2.getContentType();
        } else {
            contentType = null;
        }
        editReportModel.setContentType(contentType);
        String enterFrom = videoPublishConfig.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        editReportModel.setEnterFrom(enterFrom);
        EditReportModel reportModel3 = videoPublishConfig.getReportModel();
        if (reportModel3 != null && (enterRecordWithoutLogin = reportModel3.getEnterRecordWithoutLogin()) != null) {
            zBooleanValue = enterRecordWithoutLogin.booleanValue();
        } else {
            zBooleanValue = false;
        }
        editReportModel.recordLoginStatus(zBooleanValue);
        EditReportModel reportModel4 = videoPublishConfig.getReportModel();
        if (reportModel4 != null && (activityMobJson3 = reportModel4.getActivityMobJson()) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) activityMobJson3).toString();
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            String activityMobJson4 = editReportModel.getActivityMobJson();
            if (activityMobJson4 != null) {
                string2 = StringsKt__StringsKt.trim((CharSequence) activityMobJson4).toString();
            } else {
                string2 = null;
            }
            if (TextUtils.isEmpty(string2)) {
                EditReportModel reportModel5 = videoPublishConfig.getReportModel();
                if (reportModel5 != null) {
                    activityMobJson2 = reportModel5.getActivityMobJson();
                } else {
                    activityMobJson2 = null;
                }
                editReportModel.setActivityMobJson(activityMobJson2);
            } else {
                try {
                    String activityMobJson5 = editReportModel.getActivityMobJson();
                    if (activityMobJson5 != null) {
                        string3 = StringsKt__StringsKt.trim((CharSequence) activityMobJson5).toString();
                    } else {
                        string3 = null;
                    }
                    JSONObject jSONObject = new JSONObject(string3);
                    EditReportModel reportModel6 = videoPublishConfig.getReportModel();
                    if (reportModel6 != null && (activityMobJson = reportModel6.getActivityMobJson()) != null) {
                        string4 = StringsKt__StringsKt.trim((CharSequence) activityMobJson).toString();
                    } else {
                        string4 = null;
                    }
                    JSONObject jSONObject2 = new JSONObject(string4);
                    Iterator<String> itKeys = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject2.optString(next));
                    }
                    editReportModel.setActivityMobJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid41", "fil1i", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        videoPublishEditModel.setEditReportModel(editReportModel);
        EditContextModel editContextModel = new EditContextModel();
        editContextModel.setOrigin(0);
        editContextModel.setShootMode(-1);
        editContextModel.setRecordMode(0);
        editContextModel.setCreationId(videoPublishConfig.getCreationId());
        editContextModel.setActivityVideoType(-1);
        videoPublishEditModel.setEditContextModel(editContextModel);
        videoPublishEditModel.getEditMusicModel().setSelectedFrom(videoPublishConfig.getMusicOrigin());
        videoPublishEditModel.getPublishModel().setText(videoPublishConfig.getPublishTitle());
        videoPublishEditModel.voiceVolume = 1.0f;
        videoPublishEditModel.mWorkspace = C1FEZ.LIZ();
        videoPublishEditModel.setFromDraft(false);
        videoPublishEditModel.mHardEncode = 0;
        videoPublishEditModel.isOpenSyncToTTByVideoCut = false;
        if (videoPublishEditModel.getFilterModel().getFilter() == 0) {
            i = 0;
        } else {
            i = 1;
        }
        videoPublishEditModel.setIsUseFilter(i);
        videoPublishEditModel.setVideoCoverStartTimeInSeconds(0);
        videoPublishEditModel.generateVideoCoverPath(videoPublishEditModel.getEditContextModel().getCreationId());
        C747830TFa.LIZ(0);
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C0TDB.LJIIL(new C1FTD(AwemePermissionModifierTag.OLD_EDIT_AWEME_FILL_INFO, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
        videoPublishEditModel.getEditPermissionModel().setAllowRecommend(0);
        videoPublishEditModel.getEditPermissionModel().setCommentSetting(0);
        EditImportModel editImportModel = new EditImportModel();
        editImportModel.setMultiVideoUpload(false);
        editImportModel.setFastImport(true);
        editImportModel.setFastImportResolution(C02D8.LIZ());
        editImportModel.setClipSupportCut(false);
        editImportModel.setFromCut(false);
        editImportModel.setFromMultiCut(false);
        videoPublishEditModel.setEditImportModel(editImportModel);
        EditMusicModel editMusicModel = new EditMusicModel();
        editMusicModel.setUseMusicBeforeEdit(false);
        editMusicModel.setSelectedFrom(videoPublishConfig.getMusicOrigin());
        videoPublishEditModel.setEditMusicModel(editMusicModel);
        videoPublishEditModel.getEditGameModel().setBackToMiniGameAfterPublish(true);
        videoPublishEditModel.isSimpleShootMode = false;
        Boolean autoSaveVideo = videoPublishConfig.getAutoSaveVideo();
        if (videoPublishEditModel.isImageEditMode()) {
            if (autoSaveVideo != null && !Intrinsics.areEqual(autoSaveVideo, C749830TMs.LIZ())) {
                Keva.getRepo("repo_advanced_settings").storeBoolean("key_images_save_local", autoSaveVideo.booleanValue());
            }
        } else if (autoSaveVideo != null) {
            C2268221DjV.LIZ().getSpService().getClass();
            if (!Intrinsics.areEqual(autoSaveVideo, new C0TCY().LIZ())) {
                C2268221DjV.LIZ().getSpService().getClass();
                new C0TCY().LIZIZ(autoSaveVideo);
            }
        }
        PublishModel publishModel = new PublishModel(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, null, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        publishModel.setFromShortCutPublish(videoPublishConfig.isShortCutPublish());
        videoPublishEditModel.setPublishModel(publishModel);
        CommerceModel commerceModel = videoPublishConfig.getCommerceModel();
        if (commerceModel != null) {
            videoPublishEditModel.setCommerceModel(commerceModel);
        }
        if (videoPublishEditModel.getChallenges() == null) {
            videoPublishEditModel.setChallenges(new ArrayList<>());
        }
        List<AVChallenge> challenges2 = videoPublishConfig.getChallenges();
        if (challenges2 != null) {
            ArrayList arrayList = new ArrayList(videoPublishEditModel.getChallenges());
            arrayList.addAll(challenges2);
            videoPublishEditModel.setChallenges(arrayList);
        }
        ShareContext shareContext2 = videoPublishConfig.getShareContext();
        if (shareContext2 != null && (hashTags = shareContext2.getHashTags()) != null) {
            Iterator<String> it = hashTags.iterator();
            while (it.hasNext()) {
                String next2 = it.next();
                List<AVChallenge> challenges3 = videoPublishEditModel.getChallenges();
                Intrinsics.checkNotNullExpressionValue(challenges3, "getChallenges(...)");
                List<AVChallenge> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) challenges3);
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.challengeName = next2;
                mutableList.add(aVChallenge);
                videoPublishEditModel.setChallenges(mutableList);
            }
        }
        if (videoPublishEditModel.getChallengeCenter() == null) {
            videoPublishEditModel.setChallengeCenter(new ChallengeCenter(new ArrayList(), new HashMap()));
        }
        ChallengeCenter challengeCenter = videoPublishEditModel.getChallengeCenter();
        if (challengeCenter != null && (challenges = videoPublishEditModel.getChallenges()) != null) {
            for (AVChallenge aVChallenge2 : challenges) {
                if (!challengeCenter.hasChallenge(aVChallenge2)) {
                    challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge2);
                }
            }
        }
        ShareContext shareContext3 = videoPublishConfig.getShareContext();
        if (shareContext3 != null) {
            DraftMonitorLog.LIZIZ("parseMicroAppCommerceData");
            CommerceModel commerceModelMicroAppModelConvert2CommerceData = C2268221DjV.LIZ().getCommerceService().microAppModelConvert2CommerceData(shareContext3.mMicroAppInfo);
            if (!TextUtils.isEmpty(shareContext3.mAnchorInfo)) {
                if (commerceModelMicroAppModelConvert2CommerceData == null) {
                    commerceModelMicroAppModelConvert2CommerceData = C2268221DjV.LIZ().getCommerceService().setCommerceDataSource(shareContext3.mAnchorInfo, 4);
                    if (commerceModelMicroAppModelConvert2CommerceData != null) {
                    }
                }
                videoPublishEditModel.setCommerceModel(commerceModelMicroAppModelConvert2CommerceData);
            } else if (commerceModelMicroAppModelConvert2CommerceData != null) {
                videoPublishEditModel.setCommerceModel(commerceModelMicroAppModelConvert2CommerceData);
            }
            MainBusinessContext mainBusinessContext = new MainBusinessContext();
            mainBusinessContext.setShareContext(shareContext3);
            videoPublishEditModel.setMainBusinessContext(mainBusinessContext);
        }
    }

    public static final boolean LIZ(VideoPublishEditModel videoPublishEditModel, String str, AVMusic aVMusic) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (TextUtils.isEmpty(str) || videoPublishEditModel.isDuet() || videoPublishEditModel.isReaction() || videoPublishEditModel.isStickPointMode() || videoPublishEditModel.isKtvMode() || (iLIZ = C721060SAb.LIZ(aVMusic, str)) <= 0) {
            return false;
        }
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SoundLoop, canCutMusic enableSoundLoopByHand = ");
        sb.append(LJIIL(videoPublishEditModel));
        sb.append("; videoDuration = ");
        sb.append(videoPublishEditModel.getVideoLength());
        sb.append("; musicDuration = ");
        sb.append(iLIZ);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        if (!LJIIL(videoPublishEditModel) && videoPublishEditModel.getVideoLength() >= iLIZ) {
            return false;
        }
        return true;
    }

    public static final boolean LJJII(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel mOriginModel, boolean z) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(mOriginModel, "mOriginModel");
        if (!C0TDB.LIZ(videoPublishEditModel, C0TDB.LJIILIIL(videoPublishEditModel), mOriginModel)) {
            EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
            Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
            C745370T5o c745370T5oLJIILIIL = C0TDB.LJIILIIL(videoPublishEditModel);
            EditPermissionModel editPermissionModel2 = mOriginModel.getEditPermissionModel();
            Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
            if (!C0TDB.LIZIZ(editPermissionModel, c745370T5oLJIILIIL, editPermissionModel2) && z == C2268221DjV.LIZ().getAccountService().getCurUser().isHideSearch()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final long LJJJJZI(VideoPublishEditModel videoPublishEditModel, int i, int i2, long j) {
        Integer numValueOf;
        CanvasExtra extra;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (videoPublishEditModel != null) {
            CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null) {
                numValueOf = Integer.valueOf(extra.getSocialExpressType());
            } else {
                numValueOf = null;
            }
            CreativeMonitorExperiment.LJII("quick_publish_btn_click", new ALambdaS0S0202200_9(videoPublishEditModel, i, jCurrentTimeMillis, j, i2, numValueOf, 0));
        }
        return jCurrentTimeMillis;
    }

    public static final boolean LJJIFFI(VideoPublishEditModel videoPublishEditModel, VideoPublishEditModel videoPublishEditModel2, boolean z, boolean z2, C0S3S c0s3s) {
        String editPageBeautyInfo;
        String editPageBeautyInfo2;
        String svSelectedTemplate;
        String svSelectedTemplate2;
        String uniqueImageTemplateId;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel2 == null) {
            return false;
        }
        if (c0s3s != null) {
            if (!c0s3s.LN0(Scenario.INIT) && !LJJII(videoPublishEditModel, videoPublishEditModel2, z2)) {
                return false;
            }
            return true;
        }
        if (LJJIIZ(videoPublishEditModel2.veAudioEffectParam, videoPublishEditModel.veAudioEffectParam) || LJJIJ(videoPublishEditModel, videoPublishEditModel2) || LJJIJIIJIL(videoPublishEditModel, videoPublishEditModel2) || videoPublishEditModel2.autoEnhanceOn != videoPublishEditModel.autoEnhanceOn || LJJI(videoPublishEditModel, videoPublishEditModel2)) {
            return true;
        }
        BeautyModel beautyModel = videoPublishEditModel2.getBeautyModel();
        String uniqueImageTemplateId2 = null;
        if (beautyModel != null) {
            editPageBeautyInfo = beautyModel.getEditPageBeautyInfo();
        } else {
            editPageBeautyInfo = null;
        }
        BeautyModel beautyModel2 = videoPublishEditModel.getBeautyModel();
        if (beautyModel2 != null) {
            editPageBeautyInfo2 = beautyModel2.getEditPageBeautyInfo();
        } else {
            editPageBeautyInfo2 = null;
        }
        if (!LJJJJLL(editPageBeautyInfo, editPageBeautyInfo2)) {
            return true;
        }
        SmartVideoModelSessionReference smartVideoModel = videoPublishEditModel2.getSmartVideoModel();
        if (smartVideoModel != null) {
            svSelectedTemplate = smartVideoModel.getSvSelectedTemplate();
        } else {
            svSelectedTemplate = null;
        }
        SmartVideoModelSessionReference smartVideoModel2 = videoPublishEditModel.getSmartVideoModel();
        if (smartVideoModel2 != null) {
            svSelectedTemplate2 = smartVideoModel2.getSvSelectedTemplate();
        } else {
            svSelectedTemplate2 = null;
        }
        if (!LJJJJLL(svSelectedTemplate, svSelectedTemplate2)) {
            return true;
        }
        if (((videoPublishEditModel.isCutVideoFeature() || videoPublishEditModel.isMultiVideoEditFeature()) && LJJIII(videoPublishEditModel, videoPublishEditModel2)) || LJJIIJ(videoPublishEditModel, videoPublishEditModel2) || z || LJJ(videoPublishEditModel, videoPublishEditModel2) || LJJII(videoPublishEditModel, videoPublishEditModel2, z2)) {
            return true;
        }
        CanvasVideoData canvasVideoData = videoPublishEditModel2.canvasVideoData;
        if (canvasVideoData != null) {
            uniqueImageTemplateId = canvasVideoData.getUniqueImageTemplateId();
        } else {
            uniqueImageTemplateId = null;
        }
        CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData2 != null) {
            uniqueImageTemplateId2 = canvasVideoData2.getUniqueImageTemplateId();
        }
        if (LJJJJLL(uniqueImageTemplateId, uniqueImageTemplateId2)) {
            return false;
        }
        return true;
    }
}
