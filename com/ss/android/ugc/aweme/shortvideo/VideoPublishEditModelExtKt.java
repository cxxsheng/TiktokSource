package com.ss.android.ugc.aweme.shortvideo;

import X.C01BB;
import X.C02D8;
import X.C0GHI;
import X.C0SB9;
import X.C0SRG;
import X.C0SYF;
import X.C0TDB;
import X.C0TMS;
import X.C0TWZ;
import X.C1FEY;
import X.C1FEZ;
import X.C1FTD;
import X.C1G59;
import X.C2268221DjV;
import X.C410370FwG;
import X.C433190Gry;
import X.C542760LAh;
import X.C677710QbO;
import X.C701330RWe;
import X.C701580RXd;
import X.C701690RXo;
import X.C733480Sj9;
import X.C746720TAt;
import X.C747830TFa;
import X.C749630TLy;
import X.C749760TMl;
import X.C749780TMn;
import X.C757410Tge;
import X.C758310Ti6;
import X.C759160TjT;
import X.InterfaceC1368210lbE;
import X.InterfaceC744940T3x;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.familiar.LayoutVersion;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContextV2;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.CustomLayout;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.ImagesBizModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$AIGCInfo;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$TemplateInfo;
import com.ss.android.ugc.aweme.property.FriendsDailyEnableShowAdvanceSetting;
import com.ss.android.ugc.aweme.services.share_story.cloud.CloudCacheKey;
import com.ss.android.ugc.aweme.services.share_story.cloud.ICloudCompileManager;
import com.ss.android.ugc.aweme.services.share_story.cloud.ICloudCompileManagerKt;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.TextStruct;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.gamora.editor.EditPageNextStepWatchman;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.ImageBeatModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.social.SocialData;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class VideoPublishEditModelExtKt {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"screenshot", "screencat", "highlights", "line_up", "game_data", "live_booking", "preview", "replay", "sjb_venue", "sjb_guess_champion", "sjb_afterheat", "predict_activity"});

    public static final void LLFF(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
    }

    public static final String LJIJJLI(VideoPublishEditModel videoPublishEditModel) {
        return LJIL(videoPublishEditModel);
    }

    public static final boolean LJLLJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isDynamicRecorder()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.fromDraft() && !LJLLJ(videoPublishEditModel)) {
            return true;
        }
        return false;
    }

    public static final boolean LJII(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (LJIIIZ(videoPublishEditModel) && !videoPublishEditModel.isStickPointMode() && !videoPublishEditModel.isSocialExpressPublishVideo()) {
            return true;
        }
        return false;
    }

    public static final String LJJIIZI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (BaseShortVideoContext.isIsFromStrongGuideBubble()) {
            return "fast_shoot_bubble_show";
        }
        return "video_edit_page";
    }

    public static final String LJJIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (BaseShortVideoContext.isIsFromStrongGuideBubble()) {
            return "fast_shoot_bubble_show";
        }
        return "video_edit_page";
    }

    public static final String LJJIJIIJI(VideoPublishEditModel videoPublishEditModel) {
        String photoExtractOriginFramePath;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CreationParamsConfig creationParamsConfig = videoPublishEditModel.getCreationParamsConfig();
        if (creationParamsConfig != null && (photoExtractOriginFramePath = creationParamsConfig.getPhotoExtractOriginFramePath()) != null && FileUtils.LIZJ(photoExtractOriginFramePath)) {
            return photoExtractOriginFramePath;
        }
        return "";
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    public static final int LJJJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        ?? LJJJZ = LJJJZ(1, videoPublishEditModel);
        int i = LJJJZ;
        if (LJJJZ(11, videoPublishEditModel)) {
            i = LJJJZ + 1;
        }
        if (LJJJZ(24, videoPublishEditModel)) {
            return i + 1;
        }
        return i;
    }

    public static final String LJJJJIZL(VideoPublishEditModel videoPublishEditModel) {
        if (videoPublishEditModel == null) {
            return "";
        }
        if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(videoPublishEditModel, false)) {
            return "multi_photo";
        }
        return LJIL(videoPublishEditModel);
    }

    public static final int LJJJJJ(VideoPublishEditModel videoPublishEditModel) {
        CanvasVideoData canvasVideoData;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isStaticImageVideo()) {
            return 1;
        }
        if (videoPublishEditModel.isCanvasPhoto() && (canvasVideoData = videoPublishEditModel.canvasVideoData) != null) {
            return canvasVideoData.getCount();
        }
        return 0;
    }

    public static final boolean LJJL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        NleCoverEditDraftModel nleCoverEditDraftModel = videoPublishEditModel.getNleCoverEditDraftModel();
        Intrinsics.checkNotNullExpressionValue(nleCoverEditDraftModel, "getNleCoverEditDraftModel(...)");
        return C758310Ti6.LIZ(nleCoverEditDraftModel);
    }

    public static final boolean LJJLIIIJJI(VideoPublishEditModel videoPublishEditModel) {
        String customLayout;
        CanvasExtra extra;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null) {
            customLayout = extra.getCustomLayout();
        } else {
            customLayout = null;
        }
        return !TextUtils.isEmpty(customLayout);
    }

    public static final boolean LJJLIIJ(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        return "hotsoon_history_draft".equals(baseShortVideoContext.getEditReportModel().getShootWay());
    }

    public static final boolean LJJLJLI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!videoPublishEditModel.isMediaFromGallery() || videoPublishEditModel.isSmartVideoType() || videoPublishEditModel.getEditInsertPropParam() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if ((videoPublishEditModel.isStaticImageVideo() || videoPublishEditModel.isCanvasPhoto()) && !videoPublishEditModel.isDuetUploadPicture()) {
            return true;
        }
        return false;
    }

    public static final boolean LJLIIL(VideoPublishEditModel videoPublishEditModel) {
        String contentType;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        EditReportModel editReportModel = videoPublishEditModel.getEditReportModel();
        if (editReportModel != null) {
            contentType = editReportModel.getContentType();
        } else {
            contentType = null;
        }
        return "share".equals(contentType);
    }

    public static final boolean LJLILLLLZI(VideoPublishEditModel videoPublishEditModel) {
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        ImageAlbumData imageAlbumData = videoPublishEditModel.getImageAlbumData();
        if (imageAlbumData == null || (imageAlbumItems = imageAlbumData.getImageAlbumItems()) == null || imageAlbumItems.size() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LJLJJI(VideoPublishEditModel videoPublishEditModel) {
        String sourcePath;
        CanvasVideoData canvasVideoData;
        List<CanvasSegment> sourceInfo;
        CanvasSegment canvasSegment;
        if (videoPublishEditModel != null && (canvasVideoData = videoPublishEditModel.canvasVideoData) != null && (sourceInfo = canvasVideoData.getSourceInfo()) != null && (canvasSegment = (CanvasSegment) CollectionsKt___CollectionsKt.firstOrNull((List) sourceInfo)) != null) {
            sourcePath = canvasSegment.getSourcePath();
        } else {
            sourcePath = null;
        }
        return NetworkUtils.LIZJ(sourcePath);
    }

    public static final boolean LJLJLLL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.aigcStickerModel != null && ((int) videoPublishEditModel.getVideoCoverStartTimeInMilliseconds()) == 0 && FileUtils.LIZJ(videoPublishEditModel.getVideoCoverPath())) {
            return true;
        }
        return false;
    }

    public static final boolean LJLL(VideoPublishEditModel videoPublishEditModel) {
        ImageBeatModel imageBeatModel;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!videoPublishEditModel.isImageEditMode() || (imageBeatModel = videoPublishEditModel.getEditImportModel().getImageBeatModel()) == null || imageBeatModel.getImageBeatState() <= 2) {
            return false;
        }
        return true;
    }

    public static final boolean LJLLILLLL(String str) {
        if (!Intrinsics.areEqual(ProfileManager.VERSION, str) && !Intrinsics.areEqual("2", str)) {
            return false;
        }
        return true;
    }

    public static final boolean LJLLL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        KtvRecordParam ktvRecordParam = videoPublishEditModel.ktvRecordParam;
        if (ktvRecordParam == null) {
            return false;
        }
        if ((ktvRecordParam.getRecordMode() != 1 || ktvRecordParam.getMvMode() != 1) && ktvRecordParam.getRecordMode() != 0) {
            return false;
        }
        return true;
    }

    public static final List<StickerItemModel> LJZI(VideoPublishEditModel videoPublishEditModel) {
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        InfoStickerModel infoStickerModel = videoPublishEditModel.infoStickerModel;
        if (infoStickerModel == null || (list = infoStickerModel.stickers) == null) {
            return new ArrayList();
        }
        return list;
    }

    public static final boolean LJFF(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!model.getEditImportModel().isUploadType() && !model.isMvThemeVideoType() && !model.isCutSameVideoType()) {
            if ((!model.isUploadVideo() || !LJJZZI(model)) && !model.isSocialExpressStory() && !model.isDuetUploadPicture() && !model.isDuetUploadVideo()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final boolean LJI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        String similarMusicId = videoPublishEditModel.getEditMusicModel().getSimilarMusicId();
        if (similarMusicId == null || similarMusicId.length() == 0 || !Intrinsics.areEqual(videoPublishEditModel.musicId, videoPublishEditModel.getEditMusicModel().getSimilarMusicId())) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "<this>");
        if (baseShortVideoContext instanceof CreationData) {
            if (((Boolean) FriendsDailyEnableShowAdvanceSetting.LIZ.getValue()).booleanValue()) {
                CreationData creationData = (CreationData) baseShortVideoContext;
                if (!CreationReviewerExtKt.i(creationData) && !CreationReviewerExtKt.LLLZ(creationData)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return ((Boolean) FriendsDailyEnableShowAdvanceSetting.LIZ.getValue()).booleanValue();
    }

    public static final boolean LJIIJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if ((videoPublishEditModel.isCanvasPhoto() || LJLJI(videoPublishEditModel)) && !videoPublishEditModel.isShootPhoto() && !LJLIIL(videoPublishEditModel)) {
            return true;
        }
        return false;
    }

    public static final String LJJJI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(videoPublishEditModel);
        return C677710QbO.LIZ(pairLJJLIIIJ.getFirst().intValue(), pairLJJLIIIJ.getSecond().intValue(), 0);
    }

    public static final String LJJJJ(CreationData creationData) {
        PackDataList packData;
        String strLJJJJI;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String strLJJJJI2 = LJJJJI(creationData.getEditorData().getPackData());
        if (StringsKt__StringsKt.isBlank(strLJJJJI2)) {
            InfiniProjectDataBackup projectDataBackup = creationData.getEditorData().getProjectDataBackup();
            if (projectDataBackup != null && (packData = projectDataBackup.getPackData()) != null && (strLJJJJI = LJJJJI(packData)) != null && !StringsKt__StringsKt.isBlank(strLJJJJI)) {
                Intrinsics.checkNotNull(strLJJJJI);
                return strLJJJJI;
            }
            return "";
        }
        return strLJJJJI2;
    }

    public static final boolean LJJLIIIJJIZ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getSmartVideoType() != 3 && videoPublishEditModel.getSmartVideoType() != 2 && videoPublishEditModel.getSmartVideoType() != 0 && videoPublishEditModel.getDraftType() != 1028 && videoPublishEditModel.getDraftType() != 1029 && videoPublishEditModel.getDraftType() != 1030) {
            return false;
        }
        return true;
    }

    public static final boolean LJJLIIIJLJLI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!TextUtils.isEmpty(videoPublishEditModel.getEditReportModel().getEnterFrom()) && LIZ.contains(videoPublishEditModel.getEditReportModel().getEnterFrom())) {
            return true;
        }
        return false;
    }

    public static final boolean LJJLJ(VideoPublishEditModel videoPublishEditModel) {
        String templateId;
        String originImagePath;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getImageTemplateModel() == null || (templateId = videoPublishEditModel.getImageTemplateModel().getTemplateId()) == null || templateId.length() == 0 || (originImagePath = videoPublishEditModel.getImageTemplateModel().getOriginImagePath()) == null || originImagePath.length() == 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJJLL(VideoPublishEditModel videoPublishEditModel) {
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        String videoPath;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        EditPreviewInfo previewInfo = videoPublishEditModel.getPreviewInfo();
        if (previewInfo == null || (videoList = previewInfo.getVideoList()) == null || (editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList)) == null || (videoPath = editVideoSegment.getVideoPath()) == null) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) videoPath, (CharSequence) "shortvideo/draft", false, 2, (Object) null);
    }

    public static final boolean LJJZ(VideoPublishEditModel videoPublishEditModel) {
        String quickShareOriginAwemeId;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!videoPublishEditModel.isQuickShareToStoryPublish() || !videoPublishEditModel.isQuickShareOriginVideo() || (quickShareOriginAwemeId = videoPublishEditModel.getQuickShareOriginAwemeId()) == null || StringsKt__StringsKt.isBlank(quickShareOriginAwemeId) || videoPublishEditModel.isRealDraft() || !C01BB.LIZ() || videoPublishEditModel.getPublishModel().getNonCompileShareInfo() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJJZZI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if ((videoPublishEditModel.getEditContextModel().isPhotoMvMode() || videoPublishEditModel.isStaticImageVideo() || videoPublishEditModel.isCanvasPhoto()) && !videoPublishEditModel.isDuetUploadPicture()) {
            return true;
        }
        return false;
    }

    public static final boolean LJLIL(VideoPublishEditModel videoPublishEditModel) {
        CanvasVideoData canvasVideoData;
        List<CanvasSegment> sourceInfo;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!videoPublishEditModel.isCanvasPhoto() || (canvasVideoData = videoPublishEditModel.canvasVideoData) == null || (sourceInfo = canvasVideoData.getSourceInfo()) == null || sourceInfo.size() != 1 || videoPublishEditModel.isDuetUploadPicture() || videoPublishEditModel.isAvatarStory()) {
            return false;
        }
        return true;
    }

    public static final boolean LJLJI(VideoPublishEditModel videoPublishEditModel) {
        List<ImageEditBean> imageAlbumItems;
        ImageAlbumData imageAlbumData;
        ImagesBizModel bizModel;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        ImageAlbumData imageAlbumData2 = videoPublishEditModel.getImageAlbumData();
        if (imageAlbumData2 != null && (imageAlbumItems = imageAlbumData2.getImageAlbumItems()) != null && imageAlbumItems.size() == 1 && (imageAlbumData = videoPublishEditModel.getImageAlbumData()) != null && (bizModel = imageAlbumData.getBizModel()) != null && bizModel.getFromCanvasTransfer() && !videoPublishEditModel.isOriginTextMode()) {
            return true;
        }
        return false;
    }

    public static final boolean LJLJJLL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if ((videoPublishEditModel.isCanvasPhoto() || LJLJI(videoPublishEditModel)) && !videoPublishEditModel.isShootPhoto() && !videoPublishEditModel.getEditReportModel().isDownloadMediaPicType()) {
            return true;
        }
        return false;
    }

    public static final boolean LJLJL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!LL(videoPublishEditModel, false) || videoPublishEditModel.isImageEditMode() || videoPublishEditModel.getSmartVideoModel() == null) {
            return false;
        }
        if (videoPublishEditModel.getSmartVideoModel().getSmartVideoType() != 2 && videoPublishEditModel.getSmartVideoModel().getSmartVideoType() != 3) {
            return false;
        }
        return true;
    }

    public static final boolean LJLLI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isCanvas() || videoPublishEditModel.getEditContextModel().getVideoType() == 7 || videoPublishEditModel.getEditContextModel().getVideoType() == 9) {
            return true;
        }
        return false;
    }

    public static final String LJLLLLLL(String str) {
        String strOptString = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            strOptString = new JSONObject(str).optString("jumpTitle");
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "pajutit", "java/lang/Exception", ProfileManager.VERSION);
            return strOptString;
        }
    }

    public static final boolean LJZL(VideoPublishEditModel videoPublishEditModel) {
        String svSelectedTemplate;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!TextUtils.equals("upload", LJIJJ(videoPublishEditModel)) || videoPublishEditModel.getSmartVideoType() != 0 || (svSelectedTemplate = videoPublishEditModel.getSmartVideoModel().getSvSelectedTemplate()) == null || svSelectedTemplate.length() <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LLF(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!TextUtils.equals("upload", LJIJJ(videoPublishEditModel))) {
            return false;
        }
        if (!CollectionsKt__CollectionsKt.arrayListOf(UGCMonitor.TYPE_VIDEO, "slideshow", "sound_sync", "jianying_mv", "ai_upload").contains(LJIL(videoPublishEditModel))) {
            return false;
        }
        return LJJLI(videoPublishEditModel);
    }

    public static final boolean LJ(VideoPublishEditModel videoPublishEditModel) {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
        MultiEditVideoRecordData multiEditVideoRecordData;
        List<MultiEditVideoSegmentRecordData> list;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!videoPublishEditModel.fromDraft() || !videoPublishEditModel.isMultiVideoEdit() || (multiEditVideoStatusRecordData = videoPublishEditModel.multiEditVideoRecordData) == null || (multiEditVideoRecordData = multiEditVideoStatusRecordData.curMultiEditVideoRecordData) == null || (list = multiEditVideoRecordData.segmentDataList) == null) {
            return false;
        }
        for (Object obj : list) {
            String videoPath = ((MultiEditVideoSegmentRecordData) obj).videoPath;
            Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
            if (StringsKt__StringsKt.contains$default((CharSequence) videoPath, (CharSequence) "add_", false, 2, (Object) null)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean LJIIIZ(VideoPublishEditModel videoPublishEditModel) {
        EditUiConfigSessionReference editUiConfigSessionReference;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isDuet() || videoPublishEditModel.isReaction() || videoPublishEditModel.isKtvMode() || ((videoPublishEditModel.isSocialExpressPublishVideo() && !Intrinsics.areEqual(videoPublishEditModel.getEditContextModel().getNeedShowChooseMusicScene(), Boolean.TRUE)) || Intrinsics.areEqual(videoPublishEditModel.getEditMusicModel().getDisableMusicModule(), Boolean.TRUE) || (((editUiConfigSessionReference = videoPublishEditModel.editUiConfig) != null && !editUiConfigSessionReference.getEnableMusicSelection()) || videoPublishEditModel.isInCoverEditPage() || VideoPublishEditModelExt.LJJJJ(videoPublishEditModel)))) {
            return false;
        }
        return true;
    }

    public static final String LJIJJ(VideoPublishEditModel videoPublishEditModel) {
        if (videoPublishEditModel == null) {
            return "";
        }
        if (!videoPublishEditModel.isScanObject() && !videoPublishEditModel.isIMForceConvertToImage) {
            SocialData socialData = videoPublishEditModel.getSocialData();
            boolean z = false;
            if (socialData != null && socialData.getExtraSocialExpressType() == 5) {
                z = true;
            }
            if (z) {
                return "upload";
            }
            if (videoPublishEditModel.getEditReportModel() != null && !LJJZZI(videoPublishEditModel)) {
                String contentSource = videoPublishEditModel.getEditReportModel().getContentSource();
                if (contentSource == null) {
                    return "";
                }
                return contentSource;
            }
            if (LJFF(videoPublishEditModel)) {
                return "upload";
            }
            return "shoot";
        }
        String contentSource2 = videoPublishEditModel.getEditReportModel().getContentSource();
        if (contentSource2 == null) {
            return "";
        }
        return contentSource2;
    }

    public static final String LJJ(VideoPublishEditModel videoPublishEditModel) {
        LayoutVersion layoutVersion;
        String customLayout;
        int canvasNewStyleCurrentIndex;
        CanvasExtra extra;
        CanvasExtra extra2;
        CanvasExtra extra3;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (canvasVideoData != null && (extra3 = canvasVideoData.getExtra()) != null) {
            layoutVersion = extra3.getLayoutVersion();
        } else {
            layoutVersion = null;
        }
        if (layoutVersion == LayoutVersion.DYNAMIC_LAYOUT) {
            return null;
        }
        CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData2 != null && (extra2 = canvasVideoData2.getExtra()) != null) {
            customLayout = extra2.getCustomLayout();
        } else {
            customLayout = null;
        }
        CanvasVideoData canvasVideoData3 = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData3 != null && (extra = canvasVideoData3.getExtra()) != null) {
            canvasNewStyleCurrentIndex = extra.getCanvasNewStyleCurrentIndex();
        } else {
            canvasNewStyleCurrentIndex = 0;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONArray(customLayout).optJSONObject(canvasNewStyleCurrentIndex);
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "gcucuslay", "java/lang/Exception", ProfileManager.VERSION);
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static final int LJJI(VideoPublishEditModel videoPublishEditModel) {
        ImagesBizModel bizModel;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        String strLJJ = LJJ(videoPublishEditModel);
        if (strLJJ == null) {
            ImageAlbumData imageAlbumData = videoPublishEditModel.getImageAlbumData();
            if (imageAlbumData != null && (bizModel = imageAlbumData.getBizModel()) != null) {
                strLJJ = bizModel.getCustomLayout();
            } else {
                strLJJ = null;
            }
        }
        int length = 0;
        if (TextUtils.isEmpty(strLJJ)) {
            return 0;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strLJJ).optJSONObject("component").optJSONArray("image");
            if (jSONArrayOptJSONArray == null) {
                return 0;
            }
            length = jSONArrayOptJSONArray.length();
            return length;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "gcucuslayimsi", "java/lang/Exception", ProfileManager.VERSION);
            return length;
        }
    }

    public static final String LJJII(VideoPublishEditModel videoPublishEditModel) {
        CanvasExtra extra;
        CustomLayout customLayout;
        CloudCacheKey cloudCacheKey;
        DynamicLayout dynamicLayoutLJJIIZ;
        ICloudCompileManager cloudCompileManager;
        CloudCacheKey cloudCacheKey2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData == null || (extra = canvasVideoData.getExtra()) == null) {
            return null;
        }
        int i = C542760LAh.LIZ[extra.getLayoutVersion().ordinal()];
        if (i != 1) {
            if (i != 2 || (dynamicLayoutLJJIIZ = LJJIIZ(videoPublishEditModel)) == null || (cloudCompileManager = ICloudCompileManagerKt.getCloudCompileManager(dynamicLayoutLJJIIZ)) == null || (cloudCacheKey2 = cloudCompileManager.cloudCacheKey()) == null) {
                return null;
            }
            return cloudCacheKey2.toSortedJson();
        }
        String strLJJ = LJJ(videoPublishEditModel);
        if (strLJJ == null) {
            return null;
        }
        try {
            customLayout = (CustomLayout) GsonUtil.fromJson(strLJJ, CustomLayout.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.for3", "tcuslay", "java/lang/Exception", ProfileManager.VERSION);
            customLayout = null;
        }
        if (customLayout == null || (cloudCacheKey = ICloudCompileManagerKt.toCloudCacheKey(customLayout, "quick_share")) == null) {
            return null;
        }
        return cloudCacheKey.toSortedJson();
    }

    public static final Pair<Float, Float> LJJIII(VideoPublishEditModel videoPublishEditModel) {
        String customLayout;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        CanvasExtra extra;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        boolean zLJJLIIIJJI = LJJLIIIJJI(videoPublishEditModel);
        Float fValueOf = Float.valueOf(0.0f);
        if (!zLJJLIIIJJI) {
            return new Pair<>(fValueOf, fValueOf);
        }
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null) {
            customLayout = extra.getCustomLayout();
        } else {
            customLayout = null;
        }
        try {
            JSONObject jSONObjectOptJSONObject3 = new JSONArray(customLayout).optJSONObject(0);
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("component")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("cover")) != null) {
                return new Pair<>(Float.valueOf((float) jSONObjectOptJSONObject2.optDouble("width", 0.0d)), Float.valueOf((float) jSONObjectOptJSONObject2.optDouble("height", 0.0d)));
            }
            return new Pair<>(fValueOf, fValueOf);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "gcuslaycovwid1andhe", "java/lang/Exception", ProfileManager.VERSION);
            return new Pair<>(fValueOf, fValueOf);
        }
    }

    public static final String LJJIIJZLJL(List<? extends BaseSticker> list) {
        String customStickerEntrance;
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            StickerMobParams stickerMobParams = ((BaseSticker) it.next()).i;
            if (stickerMobParams != null && (customStickerEntrance = stickerMobParams.getCustomStickerEntrance()) != null) {
                str = customStickerEntrance;
            }
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() <= 0) {
            return "";
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        Intrinsics.checkNotNull(strSubstring);
        return strSubstring;
    }

    public static final DynamicLayout LJJIIZ(VideoPublishEditModel videoPublishEditModel) {
        LayoutVersion layoutVersion;
        ImagesBizModel bizModel;
        String dynamicLayout;
        String customLayout;
        CanvasExtra extra;
        CanvasExtra extra2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Object obj = null;
        try {
            CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData != null && (extra2 = canvasVideoData.getExtra()) != null) {
                layoutVersion = extra2.getLayoutVersion();
            } else {
                layoutVersion = null;
            }
            if (layoutVersion == LayoutVersion.DYNAMIC_LAYOUT) {
                CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
                if (canvasVideoData2 != null && (extra = canvasVideoData2.getExtra()) != null) {
                    customLayout = extra.getCustomLayout();
                } else {
                    customLayout = null;
                }
                return SerializerUtilKt.toDynamicLayout(new JSONArray(customLayout).get(0).toString());
            }
            ImageAlbumData imageAlbumData = videoPublishEditModel.getImageAlbumData();
            if (imageAlbumData == null || (bizModel = imageAlbumData.getBizModel()) == null || (dynamicLayout = bizModel.getDynamicLayout()) == null) {
                return null;
            }
            return SerializerUtilKt.toDynamicLayout(dynamicLayout);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.vid6", "gdylay", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (DynamicLayout) obj;
        }
    }

    public static final String LJJIJLIJ(List<? extends BaseSticker> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (true) {
            String stickerId = "";
            if (!it.hasNext()) {
                break;
            }
            BaseSticker baseSticker = (BaseSticker) it.next();
            if (baseSticker instanceof C733480Sj9) {
                stickerId = ((C733480Sj9) baseSticker).L.LIZIZ.getStickerId();
            }
            sb.append(stickerId);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() <= 0) {
            return "";
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        Intrinsics.checkNotNull(strSubstring);
        return strSubstring;
    }

    public static final String LJJIL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isImageEditMode() && !videoPublishEditModel.isCanvas()) {
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : imageAlbumItems) {
                if (!((ImageEditBean) obj).getStickerInfo().getStickers().isEmpty()) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(31), 30, null);
        }
        return videoPublishEditModel.getInfoStickerList();
    }

    public static final String LJJJJL(VideoPublishEditModel videoPublishEditModel) {
        VideoShareInfoStruct videoShareInfo;
        CanvasExtra extra;
        CanvasInteractContextV2 interactContextV2;
        VideoShareInfoStruct videoShareInfo2;
        String str;
        CanvasExtra extra2;
        CanvasInteractContextV2 interactContextV22;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData != null && (extra2 = canvasVideoData.getExtra()) != null && (interactContextV22 = extra2.getInteractContextV2()) != null) {
            videoShareInfo = interactContextV22.getVideoShareInfo();
        } else {
            videoShareInfo = null;
        }
        if (videoShareInfo != null) {
            CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData2 == null || (extra = canvasVideoData2.getExtra()) == null || (interactContextV2 = extra.getInteractContextV2()) == null || (videoShareInfo2 = interactContextV2.getVideoShareInfo()) == null || (str = videoShareInfo2.shareFromKey) == null) {
                return "";
            }
            return str;
        }
        List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(videoPublishEditModel.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
        if (C410370FwG.LIZ(listLJIIIZ)) {
            return "";
        }
        Intrinsics.checkNotNull(listLJIIIZ);
        for (InteractStickerStruct interactStickerStruct : listLJIIIZ) {
            if (interactStickerStruct != null && interactStickerStruct.postShareInfo != null) {
                VideoShareInfoStruct videoShareInfoStruct = interactStickerStruct.postShareInfo;
                if (videoShareInfoStruct == null) {
                    return null;
                }
                return videoShareInfoStruct.shareFromKey;
            }
            VideoShareInfoStruct videoShareInfoStruct2 = interactStickerStruct.videoShareInfo;
            if (videoShareInfoStruct2 != null) {
                return videoShareInfoStruct2.shareFromKey;
            }
        }
        return "";
    }

    public static final String LJJJJLI(VideoPublishEditModel videoPublishEditModel) {
        VideoShareInfoStruct videoShareInfo;
        CanvasExtra extra;
        CanvasInteractContextV2 interactContextV2;
        VideoShareInfoStruct videoShareInfo2;
        String str;
        CanvasExtra extra2;
        CanvasInteractContextV2 interactContextV22;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData != null && (extra2 = canvasVideoData.getExtra()) != null && (interactContextV22 = extra2.getInteractContextV2()) != null) {
            videoShareInfo = interactContextV22.getVideoShareInfo();
        } else {
            videoShareInfo = null;
        }
        if (videoShareInfo != null) {
            CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData2 == null || (extra = canvasVideoData2.getExtra()) == null || (interactContextV2 = extra.getInteractContextV2()) == null || (videoShareInfo2 = interactContextV2.getVideoShareInfo()) == null || (str = videoShareInfo2.shareFromType) == null) {
                return "";
            }
            return str;
        }
        List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(videoPublishEditModel.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
        if (C410370FwG.LIZ(listLJIIIZ)) {
            return "";
        }
        Intrinsics.checkNotNull(listLJIIIZ);
        for (InteractStickerStruct interactStickerStruct : listLJIIIZ) {
            if (interactStickerStruct != null && interactStickerStruct.postShareInfo != null) {
                VideoShareInfoStruct videoShareInfoStruct = interactStickerStruct.postShareInfo;
                if (videoShareInfoStruct == null) {
                    return null;
                }
                return videoShareInfoStruct.shareFromType;
            }
            VideoShareInfoStruct videoShareInfoStruct2 = interactStickerStruct.videoShareInfo;
            if (videoShareInfoStruct2 != null) {
                return videoShareInfoStruct2.shareFromType;
            }
        }
        return "";
    }

    public static final String LJJJJZ(List<? extends BaseSticker> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        for (BaseSticker baseSticker : list) {
            sb.append(baseSticker.LJJIIZI() - baseSticker.LJJJLZIJ());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            String strSubstring = sb.substring(0, sb.length() - 1);
            Intrinsics.checkNotNull(strSubstring);
            return strSubstring;
        }
        return "";
    }

    public static final String LJJJJZI(List<? extends BaseSticker> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                break;
            }
            BaseSticker baseSticker = (BaseSticker) it.next();
            if (!(baseSticker instanceof C733480Sj9) || !((C733480Sj9) baseSticker).L.LIZIZ.isPin()) {
                i = 0;
            }
            sb.append(i);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            String strSubstring = sb.substring(0, sb.length() - 1);
            Intrinsics.checkNotNull(strSubstring);
            return strSubstring;
        }
        return "";
    }

    public static final String LJJJLL(List<? extends BaseSticker> list) {
        String stickerType;
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = list.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            StickerMobParams stickerMobParams = ((BaseSticker) it.next()).i;
            if (stickerMobParams != null && (stickerType = stickerMobParams.getStickerType()) != null) {
                str = stickerType;
            }
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() <= 0) {
            return "";
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        Intrinsics.checkNotNull(strSubstring);
        return strSubstring;
    }

    public static final boolean LJJLIIIJILLIZJL(VideoPublishEditModel videoPublishEditModel) {
        String str;
        String mid;
        Object objFirstOrNull;
        UrlModel playUrl;
        List<String> urlList;
        UrlModel urlModel;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getEditMusicModel().getSingleSongMusic() != null && videoPublishEditModel.getEditMusicModel().getSingleSongMergedMusic() != null) {
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            Object objFirstOrNull2 = null;
            if (aVMusic != null) {
                str = aVMusic.mid;
            } else {
                str = null;
            }
            Music singleSongMergedMusic = videoPublishEditModel.getEditMusicModel().getSingleSongMergedMusic();
            if (singleSongMergedMusic != null) {
                mid = singleSongMergedMusic.getMid();
            } else {
                mid = null;
            }
            if (Intrinsics.areEqual(str, mid)) {
                AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
                if (aVMusic2 != null && (urlModel = aVMusic2.playUrl) != null && (urlList2 = urlModel.getUrlList()) != null) {
                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2);
                } else {
                    objFirstOrNull = null;
                }
                Music singleSongMergedMusic2 = videoPublishEditModel.getEditMusicModel().getSingleSongMergedMusic();
                if (singleSongMergedMusic2 != null && (playUrl = singleSongMergedMusic2.getPlayUrl()) != null && (urlList = playUrl.getUrlList()) != null) {
                    objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
                }
                if (Intrinsics.areEqual(objFirstOrNull, objFirstOrNull2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJLIIIJL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullExpressionValue(videoPublishEditModel.getSmartVideoModel().getSvSelectedMedia(), "getSvSelectedMedia(...)");
        if (!r1.isEmpty()) {
            List<MediaModel> svSelectedMedia = videoPublishEditModel.getSmartVideoModel().getSvSelectedMedia();
            Intrinsics.checkNotNull(svSelectedMedia);
            if ((!svSelectedMedia.isEmpty()) && svSelectedMedia.size() <= 30) {
                if (!(svSelectedMedia instanceof Collection) || !svSelectedMedia.isEmpty()) {
                    for (MediaModel mediaModel : svSelectedMedia) {
                        if (mediaModel.isVideoType() && mediaModel.getDuration() > 600000) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return false;
        }
        String svRecommendTemplateList = videoPublishEditModel.getSmartVideoModel().getSvRecommendTemplateList();
        if (svRecommendTemplateList != null && svRecommendTemplateList.length() > 0) {
            return true;
        }
        return false;
    }

    public static final boolean LJJZZIII(InterfaceC744940T3x interfaceC744940T3x) {
        String str;
        String mid;
        Object objFirstOrNull;
        UrlModel playUrl;
        List<String> urlList;
        UrlModel urlModel;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(interfaceC744940T3x, "<this>");
        if (interfaceC744940T3x.LJJIFFI().getSingleSongMusic() != null && interfaceC744940T3x.LJJIFFI().getSingleSongMergedMusic() != null) {
            AVMusic music = interfaceC744940T3x.getMusic();
            Object objFirstOrNull2 = null;
            if (music != null) {
                str = music.mid;
            } else {
                str = null;
            }
            Music singleSongMergedMusic = interfaceC744940T3x.LJJIFFI().getSingleSongMergedMusic();
            if (singleSongMergedMusic != null) {
                mid = singleSongMergedMusic.getMid();
            } else {
                mid = null;
            }
            if (Intrinsics.areEqual(str, mid)) {
                AVMusic music2 = interfaceC744940T3x.getMusic();
                if (music2 != null && (urlModel = music2.playUrl) != null && (urlList2 = urlModel.getUrlList()) != null) {
                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2);
                } else {
                    objFirstOrNull = null;
                }
                Music singleSongMergedMusic2 = interfaceC744940T3x.LJJIFFI().getSingleSongMergedMusic();
                if (singleSongMergedMusic2 != null && (playUrl = singleSongMergedMusic2.getPlayUrl()) != null && (urlList = playUrl.getUrlList()) != null) {
                    objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
                }
                if (Intrinsics.areEqual(objFirstOrNull, objFirstOrNull2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJLI(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getEditContextModel().getOriginal() != 1 || videoPublishEditModel.getEditContextModel().getRecordMode() == 1 || videoPublishEditModel.isCutSameVideoType() || videoPublishEditModel.isThemeRecordMode() || videoPublishEditModel.isBirthdayBlessMv()) {
            return false;
        }
        if ((videoPublishEditModel.isMvThemeVideoType() && !videoPublishEditModel.isKtvMode()) || videoPublishEditModel.isAvatarStory() || videoPublishEditModel.getEditContextModel().getShootMode() == 15 || videoPublishEditModel.getEditContextModel().getShootMode() == 2 || videoPublishEditModel.getEditContextModel().getShootMode() == 26 || videoPublishEditModel.getPreviewInfo() == null) {
            return false;
        }
        return !C410370FwG.LIZ(videoPublishEditModel.getPreviewInfo().getVideoList());
    }

    public static final boolean LJLIIIL(VideoPublishEditModel videoPublishEditModel) {
        boolean z;
        boolean z2;
        boolean z3;
        String quickShareOriginAwemeId;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        List<String> listLJJIFFI = LJJIFFI(videoPublishEditModel);
        String strLJLZ = LJLZ(videoPublishEditModel);
        if (videoPublishEditModel.isQuickShareToStoryPublish() && videoPublishEditModel.isQuickShareOriginVideo() && (quickShareOriginAwemeId = videoPublishEditModel.getQuickShareOriginAwemeId()) != null && !StringsKt__StringsKt.isBlank(quickShareOriginAwemeId) && !videoPublishEditModel.isRealDraft()) {
            z = true;
        } else {
            z = false;
        }
        if ((listLJJIFFI == null || ((ArrayList) listLJJIFFI).isEmpty()) && ((strLJLZ == null || StringsKt__StringsKt.isBlank(strLJLZ)) && ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJJZ())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!C01BB.LIZ() && !ABManager.getInstance().getBooleanValue(true, "creation_share_story_in_new_arch_v2_support_postscript", 31744, false)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z) {
            if (z2 || z3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJLJJL(VideoPublishEditModel videoPublishEditModel) {
        CanvasExtra extra;
        DynamicLayout dynamicLayoutLJJIIZ;
        ICloudCompileManager cloudCompileManager;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData == null || (extra = canvasVideoData.getExtra()) == null) {
            return false;
        }
        int i = C542760LAh.LIZ[extra.getLayoutVersion().ordinal()];
        if (i != 1) {
            if (i != 2 || (dynamicLayoutLJJIIZ = LJJIIZ(videoPublishEditModel)) == null || (cloudCompileManager = ICloudCompileManagerKt.getCloudCompileManager(dynamicLayoutLJJIIZ)) == null || (boolValueOf = Boolean.valueOf(cloudCompileManager.isSupportCloudCompile())) == null) {
                return false;
            }
            return boolValueOf.booleanValue();
        }
        if (LJJI(videoPublishEditModel) != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJLJLJ(VideoPublishEditModel videoPublishEditModel) {
        Object objOpt;
        String string;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        String activityFeedJson = videoPublishEditModel.getEditReportModel().getActivityFeedJson();
        if (activityFeedJson == null || StringsKt__StringsKt.isBlank(activityFeedJson)) {
            return false;
        }
        try {
            objOpt = new JSONObject(videoPublishEditModel.getEditReportModel().getActivityFeedJson()).opt("is_text_mv_template");
            if (objOpt != null) {
                string = objOpt.toString();
            } else {
                string = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "istemvtem", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C433190Gry.LIZIZ, e);
        }
        if (!StringsKt__StringsJVMKt.equals("true", string, true)) {
            if (!ProfileManager.VERSION.equals(objOpt)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJLZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r9) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "pos4"
            java.lang.String r3 = "c.s.a.u.aw.sho.vid6"
            java.lang.String r8 = "postscriptText"
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout r7 = LJJIIZ(r9)
            r2 = 0
            if (r7 == 0) goto L79
            com.ss.android.ugc.aweme.services.share_story.layout.View r0 = com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt.findViewById(r7, r8)     // Catch: java.lang.Throwable -> L32
            com.ss.android.ugc.aweme.services.share_story.layout.ImageView r0 = (com.ss.android.ugc.aweme.services.share_story.layout.ImageView) r0     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L30
            java.lang.String r1 = com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt.getPostscript(r0)     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L30
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> L32
            r0 = r0 ^ 1
            if (r0 == 0) goto L30
        L2c:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L32
            goto L3d
        L30:
            r1 = r2
            goto L2c
        L32:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L3d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L44
            r1 = r2
        L44:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L64
            com.ss.android.ugc.aweme.services.share_story.layout.View r0 = com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt.findViewById(r7, r8)     // Catch: java.lang.Throwable -> L65
            com.ss.android.ugc.aweme.services.share_story.layout.TextView r0 = (com.ss.android.ugc.aweme.services.share_story.layout.TextView) r0     // Catch: java.lang.Throwable -> L65
            if (r0 == 0) goto L62
            java.lang.String r1 = r0.getContent()     // Catch: java.lang.Throwable -> L65
            if (r1 == 0) goto L62
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> L65
            r0 = r0 ^ 1
            if (r0 == 0) goto L62
        L5e:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L65
            goto L70
        L62:
            r1 = r2
            goto L5e
        L64:
            return r1
        L65:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r1)
        L70:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L77
            r2 = r1
        L77:
            java.lang.String r2 = (java.lang.String) r2
        L79:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJLZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):java.lang.String");
    }

    public static final boolean LJZ(VideoPublishEditModel videoPublishEditModel) {
        ArrayList<NLETrack> arrayListLJJLIIIJL;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        String nleData = videoPublishEditModel.getNleData();
        if (nleData == null || nleData.length() == 0) {
            return false;
        }
        NLEEditor nLEEditorLIZ = C0SRG.LIZ();
        nLEEditorLIZ.LJIILIIL(nleData);
        NLEModel nLEModelLJIIIZ = nLEEditorLIZ.LJIIIZ();
        if (nLEModelLJIIIZ == null || (arrayListLJJLIIIJL = nLEModelLJIIIZ.LJJLIIIJL()) == null) {
            return false;
        }
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, 0);
            if (nLETrackSlot != null) {
                nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL();
            } else {
                nLESegmentLJJLIIIJILLIZJL = null;
            }
            if (NLESegmentBrushSticker.LJIIIZ(nLESegmentLJJLIIIJILLIZJL) != null) {
                if (next == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static final boolean LLD(VideoPublishEditModel videoPublishEditModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        boolean zLIZ = C746720TAt.LIZ();
        boolean zIsHasModelEdited = videoPublishEditModel.isHasModelEdited();
        String remoteVideoScene = videoPublishEditModel.getRemoteVideoScene();
        if (LJJI(videoPublishEditModel) == 0) {
            z = true;
        } else {
            z = false;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportRemoteVidPublish hasEdit: ");
        sb.append(zIsHasModelEdited);
        sb.append("  enable:");
        sb.append(zLIZ);
        sb.append(" videoScene: ");
        sb.append(remoteVideoScene);
        sb.append(" vid: ");
        sb.append(videoPublishEditModel.getRemoteVideoResourceId());
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (zLIZ && !zIsHasModelEdited && LJLLILLLL(remoteVideoScene) && z && !TextUtils.isEmpty(videoPublishEditModel.getRemoteVideoResourceId())) {
            return true;
        }
        return false;
    }

    public static final int LJIJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (Intrinsics.areEqual(CreationReviewerExtKt.LJLJJL(creationData), "fast_shoot") && !CreationReviewerExtKt.y(creationData)) {
            if (!CreationReviewerExtKt.LLZZZIL(creationData) && !CreationReviewerExtKt.a(creationData)) {
                return 44;
            }
            return 45;
        }
        if ((Intrinsics.areEqual(CreationReviewerExtKt.LJLJJL(creationData), UGCMonitor.TYPE_PHOTO) || Intrinsics.areEqual(CreationReviewerExtKt.LJLJJL(creationData), "photo_m")) && !CreationReviewerExtKt.y(creationData)) {
            if (!CreationReviewerExtKt.LLZZZIL(creationData) && !CreationReviewerExtKt.a(creationData)) {
                return 46;
            }
            return 47;
        }
        if (creationData.getPublishModel().getCategoryDa() != 0) {
            return creationData.getPublishModel().getCategoryDa();
        }
        if (!CreationReviewerExtKt.LLZZLLIL(creationData) && creationData.getEditorData().getMediaCount().LIZ > 0) {
            return 39;
        }
        if (Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "reality_ar")) {
            return 34;
        }
        if (creationData.getEditGameModel().isGame()) {
            return 4;
        }
        if (CreationReviewerExtKt.a(creationData)) {
            return 16;
        }
        if (CreationReviewerExtKt.LLJL(creationData)) {
            return 1;
        }
        return 0;
    }

    public static final List<String> LJJIFFI(VideoPublishEditModel videoPublishEditModel) {
        ImagesBizModel bizModel;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        String strLJJ = LJJ(videoPublishEditModel);
        if (strLJJ == null) {
            ImageAlbumData imageAlbumData = videoPublishEditModel.getImageAlbumData();
            if (imageAlbumData != null && (bizModel = imageAlbumData.getBizModel()) != null) {
                strLJJ = bizModel.getCustomLayout();
            } else {
                strLJJ = null;
            }
        }
        if (TextUtils.isEmpty(strLJJ)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String strOptString = new JSONObject(strLJJ).optString("stickerText");
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(strOptString);
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(strLJJ).optJSONObject("component").optJSONArray("text");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString2 = jSONArrayOptJSONArray.optJSONObject(i).optString(MiPushMessage.KEY_CONTENT);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        arrayList.add(strOptString2);
                    }
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "gcucuslayte", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final String LJJIJIIJIL(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isImageEditMode()) {
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : imageAlbumItems) {
                if (((ImageEditBean) obj).getFilterInfo().getFilterId().length() > 0) {
                    arrayList.add(obj);
                }
            }
            return StringsKt__StringsJVMKt.replace$default(CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS365S0000000_12.get$arr$(687), 30, null), "null", GeckoXAdapter.INVALID_BUCKET_ID, false, 4, (Object) null);
        }
        String editFilterId = videoPublishEditModel.getFilterModel().getEditFilterId();
        if (!TextUtils.isEmpty(videoPublishEditModel.mCurFilterIds)) {
            String strTranslateNullFilter = VideoPublishEditModel.translateNullFilter(videoPublishEditModel.mCurFilterIds);
            if (editFilterId != null && editFilterId.length() != 0 && !Intrinsics.areEqual(editFilterId, "null")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strTranslateNullFilter);
                sb.append(',');
                sb.append(editFilterId);
                return StringBuilderCache.release(sb);
            }
            Intrinsics.checkNotNull(strTranslateNullFilter);
            return strTranslateNullFilter;
        }
        if (editFilterId == null) {
            return "";
        }
        return editFilterId;
    }

    public static final String LJJIJIL(VideoPublishEditModel videoPublishEditModel) {
        InterfaceC1368210lbE interfaceC1368210lbELJI;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isImageEditMode()) {
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : imageAlbumItems) {
                String filterLabel = ((ImageEditBean) obj).getFilterInfo().getFilterLabel();
                if (filterLabel != null && filterLabel.length() != 0) {
                    arrayList.add(obj);
                }
            }
            return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(29), 30, null);
        }
        if (videoPublishEditModel.getFilterModel().getEditFilterId() == null && videoPublishEditModel.getFilterModel().getSelectedFilterResId() == null) {
            String str = videoPublishEditModel.mCurFilterLabels;
            if (str != null && str.length() != 0) {
                return videoPublishEditModel.mCurFilterLabels;
            }
            return "";
        }
        if (videoPublishEditModel.isMomentVideo()) {
            interfaceC1368210lbELJI = C2268221DjV.LIZ().LJIILJJIL().LJI();
        } else if (C701330RWe.LJJIJLIJ(videoPublishEditModel.getEditReportModel().getShootWay())) {
            interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJJJJL().LJI();
        } else {
            interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJZZI().LJI();
        }
        String enName = LJIIJJI(videoPublishEditModel, interfaceC1368210lbELJI).getEnName();
        String str2 = videoPublishEditModel.mCurFilterLabels;
        if (str2 == null || str2.length() == 0) {
            return enName;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(videoPublishEditModel.mCurFilterLabels);
        sb.append(',');
        sb.append(enName);
        return StringBuilderCache.release(sb);
    }

    public static final int LJJIJL(VideoPublishEditModel videoPublishEditModel) {
        List<StickerItemModel> list;
        Boolean boolValueOf;
        int i;
        Boolean boolValueOf2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        int i2 = 0;
        if (videoPublishEditModel.isImageEditMode() && !videoPublishEditModel.isCanvas()) {
            Iterator<T> it = videoPublishEditModel.getImageAlbumData().getImageAlbumItems().iterator();
            i2 = 0;
            while (it.hasNext()) {
                ArrayList<ImageStickerItemModel> stickers = ((ImageEditBean) it.next()).getStickerInfo().getStickers();
                if (stickers != null && !stickers.isEmpty()) {
                    Iterator<ImageStickerItemModel> it2 = stickers.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        StickerMobParams mobParams = it2.next().getMobParams();
                        if (mobParams != null) {
                            boolValueOf2 = Boolean.valueOf(mobParams.isIMSticker());
                        } else {
                            boolValueOf2 = null;
                        }
                        if (C759160TjT.LIZLLL(boolValueOf2) && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                } else {
                    i = 0;
                }
                i2 += i;
            }
        } else {
            InfoStickerModel infoStickerModel = videoPublishEditModel.infoStickerModel;
            if (infoStickerModel != null && (list = infoStickerModel.stickers) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator<T> it3 = list.iterator();
                while (it3.hasNext()) {
                    StickerMobParams stickerMobParams = ((StickerItemModel) it3.next()).stickerMobParams;
                    if (stickerMobParams != null) {
                        boolValueOf = Boolean.valueOf(stickerMobParams.isIMSticker());
                    } else {
                        boolValueOf = null;
                    }
                    if (C759160TjT.LIZLLL(boolValueOf) && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i2;
    }

    public static final Intent LJJJIL(VideoPublishEditModel videoPublishEditModel) {
        QuickPublishBtnConfig quickPublishBtnConfig;
        List<EditVideoSegment> videoList;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intent intent = new Intent();
        boolean z = true;
        boolean z2 = false;
        if (videoPublishEditModel.getEditContextModel().getVideoType() != 7 && videoPublishEditModel.getEditContextModel().getVideoType() != 9) {
            intent.putExtra("im_type", "im_photo");
            EditPreviewInfo previewInfo = videoPublishEditModel.getPreviewInfo();
            if (previewInfo != null && (videoList = previewInfo.getVideoList()) != null && !videoList.isEmpty()) {
                intent.putExtra("im_local_path", videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoPath());
            }
        } else {
            Intrinsics.checkNotNull(intent.putExtra("im_type", "im_video"));
        }
        intent.putExtra("im_entrance", videoPublishEditModel.imEntrance);
        intent.putExtra("content_source", LJIJJ(videoPublishEditModel));
        intent.putExtra("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
        intent.putExtra("content_type", LJIL(videoPublishEditModel));
        EditUiConfigSessionReference editUiConfigSessionReference = videoPublishEditModel.editUiConfig;
        if (editUiConfigSessionReference != null && (quickPublishBtnConfig = editUiConfigSessionReference.getQuickPublishBtnConfig()) != null) {
            Integer visibility = quickPublishBtnConfig.getVisibility();
            if (visibility == null || 8 != visibility.intValue()) {
                z = false;
            }
            z2 = z;
        }
        intent.putExtra("is_show_daily", z2);
        return intent;
    }

    public static final String LJJJJI(List<InfiniPackData> list) {
        String id;
        IMetadataCacheManager$TemplateInfo iMetadataCacheManager$TemplateInfoLJFF;
        String stickerId;
        List listSplit$default;
        Object next;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((InfiniPackData) it.next()).getOriginDataList().iterator();
            while (it2.hasNext()) {
                C749630TLy c749630TLyLIZIZ = C2268221DjV.LIZ().LJLLILLLL().LIZIZ(((InfiniClipOriginalData) it2.next()).getOriginResourcePath());
                if (c749630TLyLIZIZ != null) {
                    String strLJ = c749630TLyLIZIZ.LJ();
                    if (strLJ != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                        Iterator it3 = listSplit$default.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                String str = (String) next;
                                if (str.length() > 0 && !Intrinsics.areEqual(str, "0")) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        String str2 = (String) next;
                        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                            return "prop";
                        }
                    }
                    IMetadataCacheManager$AIGCInfo iMetadataCacheManager$AIGCInfoLIZIZ = c749630TLyLIZIZ.LIZIZ();
                    if (iMetadataCacheManager$AIGCInfoLIZIZ != null && (stickerId = iMetadataCacheManager$AIGCInfoLIZIZ.getStickerId()) != null && !StringsKt__StringsKt.isBlank(stickerId)) {
                        return "aigc";
                    }
                    IMetadataCacheManager$TemplateInfo iMetadataCacheManager$TemplateInfoLJFF2 = c749630TLyLIZIZ.LJFF();
                    if (iMetadataCacheManager$TemplateInfoLJFF2 != null && (id = iMetadataCacheManager$TemplateInfoLJFF2.getId()) != null && !StringsKt__StringsKt.isBlank(id) && (iMetadataCacheManager$TemplateInfoLJFF = c749630TLyLIZIZ.LJFF()) != null && iMetadataCacheManager$TemplateInfoLJFF.getType() > 0) {
                        return "mv";
                    }
                }
            }
        }
        return "";
    }

    public static final List<String> LJJJJJL(VideoPublishEditModel videoPublishEditModel) {
        List<String> listEmptyList;
        CanvasExtra extra;
        String uploadFrameImagePath;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!LJL(videoPublishEditModel) && !videoPublishEditModel.isCanvasShareAvatar()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        String strLJJIJIIJI = LJJIJIIJI(videoPublishEditModel);
        if (!videoPublishEditModel.isUploadVideo() && strLJJIJIIJI.length() > 0) {
            return CollectionsKt__CollectionsJVMKt.listOf(strLJJIJIIJI);
        }
        String strFirstPath = null;
        if (videoPublishEditModel.isStaticImageVideo()) {
            StaticImageVideoContext staticImageVideoContext = videoPublishEditModel.getStaticImageVideoContext();
            if (staticImageVideoContext != null && (uploadFrameImagePath = staticImageVideoContext.getUploadFrameImagePath()) != null && uploadFrameImagePath.length() != 0) {
                StaticImageVideoContext staticImageVideoContext2 = videoPublishEditModel.getStaticImageVideoContext();
                if (staticImageVideoContext2 != null) {
                    strFirstPath = staticImageVideoContext2.getUploadFrameImagePath();
                }
                return CollectionsKt__CollectionsJVMKt.listOf(strFirstPath);
            }
            StaticImageVideoContext staticImageVideoContext3 = videoPublishEditModel.getStaticImageVideoContext();
            if (staticImageVideoContext3 != null) {
                strFirstPath = staticImageVideoContext3.getImagePath();
            }
            return CollectionsKt__CollectionsJVMKt.listOf(strFirstPath);
        }
        if (videoPublishEditModel.isCanvas()) {
            CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData != null) {
                strFirstPath = canvasVideoData.firstPath();
            }
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__CollectionsJVMKt.listOf(strFirstPath));
            CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData2 == null || (extra = canvasVideoData2.getExtra()) == null || (listEmptyList = extra.getExtraUploadFrames()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            mutableList.addAll(listEmptyList);
            return mutableList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final int LJJJJLL(VideoPublishEditModel videoPublishEditModel) {
        List<StickerItemModel> list;
        int i;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        int i2 = 0;
        if (videoPublishEditModel.isImageEditMode() && !videoPublishEditModel.isCanvas()) {
            Iterator<T> it = videoPublishEditModel.getImageAlbumData().getImageAlbumItems().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                ArrayList<ImageStickerItemModel> stickers = ((ImageEditBean) it.next()).getStickerInfo().getStickers();
                if (stickers != null && !stickers.isEmpty()) {
                    Iterator<ImageStickerItemModel> it2 = stickers.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        if (it2.next().getType() != 2 && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                } else {
                    i = 0;
                }
                i3 += i;
            }
            return i3;
        }
        InfoStickerModel infoStickerModel = videoPublishEditModel.infoStickerModel;
        if (infoStickerModel != null && (list = infoStickerModel.stickers) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it3 = list.iterator();
            i2 = 0;
            while (it3.hasNext()) {
                if (((StickerItemModel) it3.next()).type != 2 && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i2 + LJJJ(videoPublishEditModel);
    }

    public static final String LJJJLZIJ(VideoPublishEditModel videoPublishEditModel) {
        int shootMode;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getOriginal() == 1) {
            if (videoPublishEditModel.isThemeRecordMode()) {
                return "theme_shoot";
            }
            if (videoPublishEditModel.isTextMode) {
                return "text";
            }
            if (videoPublishEditModel.getEditGameModel().isGame() && TextUtils.equals(videoPublishEditModel.getEditGameModel().getMiniGameLaunchFrom(), "kuaipai")) {
                return "micro_game";
            }
            if (LJJZZI(videoPublishEditModel) && videoPublishEditModel.getEditContextModel().getShootMode() != 15 && videoPublishEditModel.getEditContextModel().getShootMode() != 26) {
                return UGCMonitor.TYPE_PHOTO;
            }
            if (videoPublishEditModel.isMvThemeVideoType()) {
                return "mv";
            }
            if (videoPublishEditModel.isSimpleShootMode || videoPublishEditModel.getEditContextModel().getShootMode() == 15) {
                return "fast_shoot";
            }
            int shootMode2 = videoPublishEditModel.getEditContextModel().getShootMode();
            if (shootMode2 == 2) {
                return UGCMonitor.TYPE_PHOTO;
            }
            if (shootMode2 == 14) {
                return "video_180";
            }
            if (shootMode2 != 25 && shootMode2 != 26) {
                switch (shootMode2) {
                    case 8:
                        return UGCMonitor.TYPE_VIDEO;
                    case 9:
                        return "text";
                    case 10:
                        return "video_15";
                    case 11:
                        return "video_60";
                    default:
                        return "";
                }
            }
            return "now";
        }
        if (videoPublishEditModel.isTextMode) {
            return "text";
        }
        if ((LJJZZI(videoPublishEditModel) && videoPublishEditModel.getEditContextModel().getShootMode() != 15 && videoPublishEditModel.getEditContextModel().getShootMode() != 26) || (shootMode = videoPublishEditModel.getEditContextModel().getShootMode()) == 2) {
            return UGCMonitor.TYPE_PHOTO;
        }
        if (shootMode == 14) {
            return "video_180";
        }
        if (shootMode == 15) {
            return "fast_shoot";
        }
        if (shootMode != 25 && shootMode != 26) {
            switch (shootMode) {
                case 8:
                    return UGCMonitor.TYPE_VIDEO;
                case 9:
                    return "text";
                case 10:
                    return "video_15";
                case 11:
                    return "video_60";
                default:
                    return "";
            }
        }
        return "now";
    }

    public static final boolean LJJLI(VideoPublishEditModel videoPublishEditModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Keva keva = C749780TMn.LIZ;
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        String str = "";
        if (creationId == null) {
            creationId = "";
        }
        boolean z2 = C749780TMn.LIZ.getBoolean(creationId, false);
        if (videoPublishEditModel.getSmartVideoModel() == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (z2) {
                EditPageNextStepWatchman.LIZ("400001", "smartVideoModelNull");
            }
            return false;
        }
        String svSelectedTemplate = videoPublishEditModel.getSmartVideoModel().getSvSelectedTemplate();
        if (svSelectedTemplate != null && svSelectedTemplate.length() != 0) {
            List<MediaModel> svSelectedMedia = videoPublishEditModel.getSmartVideoModel().getSvSelectedMedia();
            if (svSelectedMedia != null && !svSelectedMedia.isEmpty()) {
                return true;
            }
            if (!z2) {
                return false;
            }
            EditPageNextStepWatchman.LIZ("400001", "svSelectedMediaNullOrEmpty");
            String creationId2 = videoPublishEditModel.getEditContextModel().getCreationId();
            if (creationId2 != null) {
                str = creationId2;
            }
            SmartVideoModel smartVideoModelLIZ = C749780TMn.LIZ(str);
            if (smartVideoModelLIZ == null) {
                return false;
            }
            C749760TMl.LIZIZ(smartVideoModelLIZ, videoPublishEditModel.getEditContextModel().getCreationId());
            List<MediaModel> svSelectedMedia2 = smartVideoModelLIZ.getSvSelectedMedia();
            if (svSelectedMedia2 != null && !svSelectedMedia2.isEmpty()) {
                return false;
            }
            return true;
        }
        if (!z2) {
            return false;
        }
        EditPageNextStepWatchman.LIZ("400001", "svSelectedTemplateNullOrEmpty");
        String creationId3 = videoPublishEditModel.getEditContextModel().getCreationId();
        if (creationId3 != null) {
            str = creationId3;
        }
        SmartVideoModel smartVideoModelLIZ2 = C749780TMn.LIZ(str);
        if (smartVideoModelLIZ2 == null) {
            return false;
        }
        C749760TMl.LIZIZ(smartVideoModelLIZ2, videoPublishEditModel.getEditContextModel().getCreationId());
        String svSelectedTemplate2 = smartVideoModelLIZ2.getSvSelectedTemplate();
        if (svSelectedTemplate2 != null && svSelectedTemplate2.length() != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJJLIIIJLLLLLLLZ(VideoPublishEditModel videoPublishEditModel) {
        AVMusic aVMusic;
        AVChallenge aVChallenge;
        ArrayList<AVChallenge> nonRedundantChallenges;
        AVChallenge aVChallenge2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (C701690RXo.LJ().LIZLLL != null || (((aVMusic = C701690RXo.LJ().LIZ) != null && (aVChallenge2 = aVMusic.challenge) != null && aVChallenge2.isCommerce) || ((aVChallenge = C701580RXd.LIZ) != null && aVChallenge.isCommerce))) {
            return true;
        }
        List<AVChallenge> challenges = videoPublishEditModel.getChallenges();
        if (challenges != null && (!(challenges instanceof Collection) || !challenges.isEmpty())) {
            Iterator<T> it = challenges.iterator();
            while (it.hasNext()) {
                if (((AVChallenge) it.next()).isCommerce) {
                    return true;
                }
            }
        }
        ChallengeCenter challengeCenter = videoPublishEditModel.getChallengeCenter();
        if (challengeCenter != null && (nonRedundantChallenges = challengeCenter.getNonRedundantChallenges()) != null && !nonRedundantChallenges.isEmpty()) {
            Iterator<AVChallenge> it2 = nonRedundantChallenges.iterator();
            while (it2.hasNext()) {
                if (it2.next().isCommerce) {
                    return true;
                }
            }
        }
        if (!C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(videoPublishEditModel.getCommerceModel())) {
            return true;
        }
        return false;
    }

    public static final boolean LJJLIL(VideoPublishEditModel videoPublishEditModel) {
        TextStruct textStruct;
        List<CreateAnchorInfo> anchors;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        List<InteractStickerStruct> listLIZLLL = C0TMS.LIZLLL(videoPublishEditModel.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLIZLLL == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            if (((InteractStickerStruct) obj).getType() == 5) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            try {
                textStruct = (TextStruct) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(((InteractStickerStruct) next).getTextStruct(), TextStruct.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "ishaedpagwikanc", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (textStruct != null && (anchors = textStruct.getAnchors()) != null && (!anchors.isEmpty())) {
                if (next != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static final int LJIIZILJ(VideoPublishEditModel videoPublishEditModel) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Integer forceAwemeType = videoPublishEditModel.getEditReportModel().getForceAwemeType();
        if (forceAwemeType != null && forceAwemeType.intValue() > 0) {
            Integer forceAwemeType2 = videoPublishEditModel.getEditReportModel().getForceAwemeType();
            Intrinsics.checkNotNull(forceAwemeType2);
            return forceAwemeType2.intValue();
        }
        CommentVideoModel commentVideoModel = videoPublishEditModel.commentVideoModel;
        if (commentVideoModel != null && commentVideoModel.getType() == 5) {
            if (videoPublishEditModel.isImageEditMode()) {
                return 134;
            }
            return 133;
        }
        if (C0TWZ.LIZJ(videoPublishEditModel.getLivePhotoDraftModel())) {
            if (videoPublishEditModel.getLivePhotoDraftModel().getMode() == 1 || videoPublishEditModel.getLivePhotoDraftModel().getMode() == 2) {
                return 0;
            }
            if (!videoPublishEditModel.isImageEditMode()) {
                return 61;
            }
            return 68;
        }
        if (videoPublishEditModel.isImageEditMode() || videoPublishEditModel.isOriginTextMode()) {
            return 68;
        }
        if (videoPublishEditModel.isSmartScan && !videoPublishEditModel.isTextMode) {
            return 69;
        }
        DyLiteParams dyLiteParams = videoPublishEditModel.dyliteParamsImpl;
        if (dyLiteParams != null) {
            zAreEqual = Intrinsics.areEqual(dyLiteParams.isThemeRecord(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            return 70;
        }
        if (CollectionUtils.isEmpty(C0TMS.LIZIZ(videoPublishEditModel.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_RECORD)) && !(!CollectionUtils.isEmpty(C0TMS.LJIIJJI(videoPublishEditModel.getMainBusinessContext(), 2, InteractTrackPage.TRACK_PAGE_EDIT)))) {
            if (videoPublishEditModel.ktvRecordParam != null) {
                return 110;
            }
            if (!videoPublishEditModel.isTextMode && !videoPublishEditModel.isAvatarStory() && !videoPublishEditModel.isBackgroundStory() && !videoPublishEditModel.isSocialExpressStory() && !videoPublishEditModel.isCircleTextVideo()) {
                if (videoPublishEditModel.isSmartMovieType()) {
                    return 119;
                }
                if ((videoPublishEditModel.getEditContextModel().isPhotoMvMode() && !videoPublishEditModel.isTextMode) || LJL(videoPublishEditModel)) {
                    return 61;
                }
                if (videoPublishEditModel.isThemeRecordMode()) {
                    return 70;
                }
                if ((videoPublishEditModel.isMvThemeVideoType() || videoPublishEditModel.isCutSameVideoType()) && !videoPublishEditModel.isTextMode) {
                    int smartVideoType = videoPublishEditModel.getSmartVideoType();
                    if (smartVideoType != 2) {
                        if (smartVideoType != 3) {
                            return 53;
                        }
                        return 67;
                    }
                    return 66;
                }
                if (!videoPublishEditModel.isStickPointMode() && !videoPublishEditModel.musicSyncMode()) {
                    if (!videoPublishEditModel.isGreenScreen()) {
                        return -1;
                    }
                    return 60;
                }
                return 55;
            }
            return 109;
        }
        return 54;
    }

    public static final int LJIJ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (Intrinsics.areEqual(LJJJLZIJ(videoPublishEditModel), "fast_shoot") && !videoPublishEditModel.isUploadVideo()) {
            if (!LJLIL(videoPublishEditModel) && !LJLILLLLZI(videoPublishEditModel)) {
                return 44;
            }
            return 45;
        }
        if (Intrinsics.areEqual(LJJJLZIJ(videoPublishEditModel), UGCMonitor.TYPE_PHOTO) && !videoPublishEditModel.isUploadVideo()) {
            if (!LJLIL(videoPublishEditModel) && !LJLILLLLZI(videoPublishEditModel)) {
                return 46;
            }
            return 47;
        }
        int i = videoPublishEditModel.categoryDa;
        if (i != 0) {
            return i;
        }
        if (videoPublishEditModel.isScanObject()) {
            return 24;
        }
        if (Intrinsics.areEqual(videoPublishEditModel.getEditReportModel().getShootWay(), "reality_ar")) {
            return 34;
        }
        if (videoPublishEditModel.getEditGameModel().isGame()) {
            return 4;
        }
        if (videoPublishEditModel.isTextMode) {
            return 2;
        }
        if (videoPublishEditModel.isAvatarStory()) {
            return 1;
        }
        if (TextUtils.equals(videoPublishEditModel.getEditReportModel().getShootWay(), "happy_birthday")) {
            return 3;
        }
        if (videoPublishEditModel.isBackgroundStory()) {
            return 6;
        }
        if (videoPublishEditModel.isSignatureStory()) {
            return 7;
        }
        if (videoPublishEditModel.isNewComerVideo) {
            return 8;
        }
        if (videoPublishEditModel.isVideoForwardStory()) {
            int extraSocialExpressType = videoPublishEditModel.getSocialData().getExtraSocialExpressType();
            if (extraSocialExpressType != 9) {
                if (extraSocialExpressType != 10) {
                    return 10;
                }
                return 18;
            }
            return 15;
        }
        if (videoPublishEditModel.isVideoSelfStory()) {
            return 9;
        }
        if (videoPublishEditModel.isTravelStory()) {
            return 12;
        }
        if (videoPublishEditModel.isCircleTextVideo()) {
            return 13;
        }
        CutSameEditData cutSameEditData = videoPublishEditModel.getCutSameEditData();
        if (cutSameEditData != null && cutSameEditData.isMusicBeatTemplate()) {
            String musicBeatTemplateSyncType = videoPublishEditModel.getCutSameEditData().getMusicBeatTemplateSyncType();
            if (musicBeatTemplateSyncType == null) {
                return 0;
            }
            int iHashCode = musicBeatTemplateSyncType.hashCode();
            if (iHashCode != -1994405042) {
                if (iHashCode != -1008619738) {
                    if (iHashCode != 1099846370 || !musicBeatTemplateSyncType.equals("reverse")) {
                        return 0;
                    }
                    return 42;
                }
                if (!musicBeatTemplateSyncType.equals("origin")) {
                    return 0;
                }
                return 41;
            }
            if (!musicBeatTemplateSyncType.equals("pub_from_sync")) {
                return 0;
            }
            return 43;
        }
        if (!videoPublishEditModel.isCanvasPhoto()) {
            return 0;
        }
        return 16;
    }

    public static final String LJIL(VideoPublishEditModel videoPublishEditModel) {
        SocialData socialData;
        String liveType;
        if (videoPublishEditModel == null) {
            return "";
        }
        String contentType = videoPublishEditModel.getEditReportModel().getContentType();
        if (videoPublishEditModel.getEditContextModel().isVideoComposerCreation() && contentType != null && (!StringsKt__StringsKt.isBlank(contentType))) {
            return contentType;
        }
        if (C0TWZ.LIZJ(videoPublishEditModel.getLivePhotoDraftModel())) {
            return "live_photo";
        }
        if (videoPublishEditModel.isScanObject()) {
            return "reality";
        }
        if (Intrinsics.areEqual(videoPublishEditModel.getEditReportModel().getShootEnterFrom(), "im_friend_at_to_daily")) {
            return "share";
        }
        if (videoPublishEditModel.isOriginTextMode()) {
            return "origin_text";
        }
        if (videoPublishEditModel.isImageEditMode()) {
            return "multi_photo";
        }
        if (videoPublishEditModel.isDuetSing()) {
            return "chorus";
        }
        if (videoPublishEditModel.isKtvMode()) {
            return "pop_music";
        }
        if (LJJLI(videoPublishEditModel)) {
            return "ai_upload";
        }
        if (videoPublishEditModel.isVideoForwardStory() || videoPublishEditModel.isVideoSelfStory() || videoPublishEditModel.isMusicShareToDaily() || ((socialData = videoPublishEditModel.getSocialData()) != null && socialData.getExtraSocialExpressType() == 5)) {
            return "share";
        }
        if (videoPublishEditModel.isSocialExpressStory()) {
            return "profile_info";
        }
        if (videoPublishEditModel.getSmartVideoType() == 3) {
            return "smart_mv";
        }
        if (LJJZZI(videoPublishEditModel)) {
            return "slideshow";
        }
        if (videoPublishEditModel.isMvThemeVideoType()) {
            return "mv";
        }
        if (videoPublishEditModel.isCutSameVideoType()) {
            return "jianying_mv";
        }
        if (videoPublishEditModel.isDuet()) {
            return "duet_video";
        }
        if (!videoPublishEditModel.isStickPointMode() && !videoPublishEditModel.musicSyncMode()) {
            if (videoPublishEditModel.publishFromLive()) {
                LiveModel liveModel = videoPublishEditModel.livePublishModel;
                if (liveModel == null || (liveType = liveModel.getLiveType()) == null) {
                    return "";
                }
                return liveType;
            }
            if (TextUtils.isEmpty(videoPublishEditModel.getEditReportModel().getContentType()) || TextUtils.equals(videoPublishEditModel.getEditReportModel().getContentType(), UGCMonitor.TYPE_VIDEO)) {
                return UGCMonitor.TYPE_VIDEO;
            }
            String contentType2 = videoPublishEditModel.getEditReportModel().getContentType();
            Intrinsics.checkNotNull(contentType2);
            return contentType2;
        }
        return "sound_sync";
    }

    public static final String LJJIIJ(VideoPublishEditModel videoPublishEditModel) {
        String customStickerEntrance;
        String customStickerEntrance2;
        String customStickerEntrance3;
        String customStickerEntrance4;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        StringBuilder sb = new StringBuilder();
        if (videoPublishEditModel.isImageEditMode() && !videoPublishEditModel.isCanvas()) {
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : imageAlbumItems) {
                if (!((ImageEditBean) obj).getStickerInfo().getStickers().isEmpty()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ArrayList<ImageStickerItemModel> stickers = ((ImageEditBean) it.next()).getStickerInfo().getStickers();
                ArrayList arrayList2 = new ArrayList();
                Iterator<ImageStickerItemModel> it2 = stickers.iterator();
                while (it2.hasNext()) {
                    ImageStickerItemModel next = it2.next();
                    if (next.getType() != 2) {
                        arrayList2.add(next);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    ImageStickerItemModel imageStickerItemModel = (ImageStickerItemModel) it3.next();
                    StickerMobParams mobParams = imageStickerItemModel.getMobParams();
                    if (mobParams != null) {
                        customStickerEntrance3 = mobParams.getCustomStickerEntrance();
                    } else {
                        customStickerEntrance3 = null;
                    }
                    if (!TextUtils.isEmpty(customStickerEntrance3)) {
                        StickerMobParams mobParams2 = imageStickerItemModel.getMobParams();
                        if (mobParams2 != null) {
                            customStickerEntrance4 = mobParams2.getCustomStickerEntrance();
                        } else {
                            customStickerEntrance4 = null;
                        }
                        sb.append(customStickerEntrance4);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
        } else {
            for (StickerItemModel stickerItemModel : LJZI(videoPublishEditModel)) {
                StickerMobParams stickerMobParams = stickerItemModel.stickerMobParams;
                if (stickerMobParams != null) {
                    customStickerEntrance = stickerMobParams.getCustomStickerEntrance();
                } else {
                    customStickerEntrance = null;
                }
                if (!TextUtils.isEmpty(customStickerEntrance)) {
                    StickerMobParams stickerMobParams2 = stickerItemModel.stickerMobParams;
                    if (stickerMobParams2 == null || (customStickerEntrance2 = stickerMobParams2.getCustomStickerEntrance()) == null) {
                        customStickerEntrance2 = "";
                    }
                    sb.append(customStickerEntrance2);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (sb.length() <= 0) {
            return "";
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        Intrinsics.checkNotNull(strSubstring);
        return strSubstring;
    }

    public static final String LJJIZ(VideoPublishEditModel videoPublishEditModel) {
        String customStickerEntrance;
        String tabName;
        String customStickerEntrance2;
        String tabName2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        StringBuilder sb = new StringBuilder();
        if (videoPublishEditModel.isImageEditMode() && !videoPublishEditModel.isCanvas()) {
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : imageAlbumItems) {
                if (!((ImageEditBean) obj).getStickerInfo().getStickers().isEmpty()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ArrayList<ImageStickerItemModel> stickers = ((ImageEditBean) it.next()).getStickerInfo().getStickers();
                ArrayList arrayList2 = new ArrayList();
                Iterator<ImageStickerItemModel> it2 = stickers.iterator();
                while (it2.hasNext()) {
                    ImageStickerItemModel next = it2.next();
                    if (next.getType() != 2) {
                        arrayList2.add(next);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    ImageStickerItemModel imageStickerItemModel = (ImageStickerItemModel) it3.next();
                    StickerMobParams mobParams = imageStickerItemModel.getMobParams();
                    if (mobParams != null) {
                        customStickerEntrance2 = mobParams.getCustomStickerEntrance();
                    } else {
                        customStickerEntrance2 = null;
                    }
                    if (!TextUtils.equals(customStickerEntrance2, "sidebar")) {
                        StickerMobParams mobParams2 = imageStickerItemModel.getMobParams();
                        if (mobParams2 == null || (tabName2 = mobParams2.getTabName()) == null) {
                            tabName2 = "";
                        }
                        sb.append(tabName2);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
        } else {
            for (StickerItemModel stickerItemModel : LJZI(videoPublishEditModel)) {
                StickerMobParams stickerMobParams = stickerItemModel.stickerMobParams;
                if (stickerMobParams != null) {
                    customStickerEntrance = stickerMobParams.getCustomStickerEntrance();
                } else {
                    customStickerEntrance = null;
                }
                if (!TextUtils.equals(customStickerEntrance, "sidebar") && stickerItemModel.type != 2) {
                    StickerMobParams stickerMobParams2 = stickerItemModel.stickerMobParams;
                    if (stickerMobParams2 == null || (tabName = stickerMobParams2.getTabName()) == null) {
                        tabName = "";
                    }
                    sb.append(tabName);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            List<InteractStickerStruct> listLIZLLL = C0TMS.LIZLLL(videoPublishEditModel.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
            if (listLIZLLL != null) {
                for (InteractStickerStruct interactStickerStruct : listLIZLLL) {
                    if (interactStickerStruct.getType() == 1) {
                        sb.append("热门,");
                    }
                    if (interactStickerStruct.getType() == 4) {
                        sb.append("comment_reply,");
                    }
                    if (interactStickerStruct.getType() == 21) {
                        sb.append("identify_sticker_shoot_page,");
                    }
                    if (interactStickerStruct.getType() == 24) {
                        sb.append("flash_mob,");
                    }
                    if (interactStickerStruct.getType() == 11) {
                        String str = interactStickerStruct.getParams().get("infosticker_from");
                        if (!TextUtils.isEmpty(str)) {
                            sb.append(str);
                            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        } else {
                            sb.append("热门,");
                        }
                    }
                }
            }
        }
        if (sb.length() <= 0) {
            return "";
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        Intrinsics.checkNotNull(strSubstring);
        return strSubstring;
    }

    public static final String LJJJLIIL(VideoPublishEditModel videoPublishEditModel) {
        String stickerType;
        String stickerType2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        StringBuilder sb = new StringBuilder();
        if (videoPublishEditModel.isImageEditMode() && !videoPublishEditModel.isCanvas()) {
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : imageAlbumItems) {
                if (!((ImageEditBean) obj).getStickerInfo().getStickers().isEmpty()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ArrayList<ImageStickerItemModel> stickers = ((ImageEditBean) it.next()).getStickerInfo().getStickers();
                ArrayList arrayList2 = new ArrayList();
                Iterator<ImageStickerItemModel> it2 = stickers.iterator();
                while (it2.hasNext()) {
                    ImageStickerItemModel next = it2.next();
                    if (next.getType() != 2) {
                        arrayList2.add(next);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    StickerMobParams mobParams = ((ImageStickerItemModel) it3.next()).getMobParams();
                    if (mobParams == null || (stickerType2 = mobParams.getStickerType()) == null) {
                        stickerType2 = "";
                    }
                    sb.append(stickerType2);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        } else {
            List<StickerItemModel> listLJZI = LJZI(videoPublishEditModel);
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listLJZI) {
                if (((StickerItemModel) obj2).type != 2) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                StickerMobParams stickerMobParams = ((StickerItemModel) it4.next()).stickerMobParams;
                if (stickerMobParams == null || (stickerType = stickerMobParams.getStickerType()) == null) {
                    stickerType = "";
                }
                sb.append(stickerType);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (LJJJZ(1, videoPublishEditModel)) {
                sb.append("vote");
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (LJJJZ(11, videoPublishEditModel)) {
                sb.append("live");
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (LJJJZ(24, videoPublishEditModel)) {
                sb.append("flash_mob");
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() <= 0) {
            return "";
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        Intrinsics.checkNotNull(strSubstring);
        return strSubstring;
    }

    public static final boolean LJJJZ(int i, VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        return !C410370FwG.LIZ(C0TMS.LJIIJJI(videoPublishEditModel.getMainBusinessContext(), i, InteractTrackPage.TRACK_PAGE_EDIT));
    }

    public static final void LIZJ(int i, VideoPublishEditModel videoPublishEditModel) {
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getImageAlbumData() != null && (imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems()) != null && !imageAlbumItems.isEmpty() && i >= 0 && i < videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size()) {
            videoPublishEditModel.getImageAlbumData().getImageAlbumItems().get(i).setImageTemplateInfo(null);
        }
    }

    public static final FilterBean LJIIL(ImageEditBean imageEditBean, InterfaceC1368210lbE repository) {
        Intrinsics.checkNotNullParameter(imageEditBean, "<this>");
        Intrinsics.checkNotNullParameter(repository, "repository");
        String filterId = imageEditBean.getFilterInfo().getFilterId();
        if (!TextUtils.isEmpty(filterId)) {
            try {
                FilterBean filterBeanLIZJ = C0SYF.LIZJ(repository.LJIIL(), Integer.parseInt(filterId));
                if (filterBeanLIZJ != null) {
                    filterBeanLIZJ.setCompareKey(imageEditBean.getFilterInfo().getCompareKey());
                }
                return filterBeanLIZJ;
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "extimfil", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final void LJIILLIIL(Bundle bundle, VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        videoPublishEditModel.mutiData = new HashMap();
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            Map<String, Object> mutiData = videoPublishEditModel.mutiData;
            Intrinsics.checkNotNullExpressionValue(mutiData, "mutiData");
            mutiData.put(str, bundle.get(str));
        }
    }

    public static final boolean LL(VideoPublishEditModel videoPublishEditModel, boolean z) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!TextUtils.equals("upload", LJIJJ(videoPublishEditModel))) {
            return false;
        }
        String svRecommendTemplateList = videoPublishEditModel.getSmartVideoModel().getSvRecommendTemplateList();
        if ((svRecommendTemplateList == null || svRecommendTemplateList.length() <= 0) && !LLF(videoPublishEditModel)) {
            return false;
        }
        return true;
    }

    public static final void LIZ(InterfaceC744940T3x interfaceC744940T3x, JSONArray stickerTextArray) throws JSONException {
        List<String> textStickerReview;
        List<String> textStickerReview2;
        Intrinsics.checkNotNullParameter(interfaceC744940T3x, "<this>");
        Intrinsics.checkNotNullParameter(stickerTextArray, "stickerTextArray");
        NleCoverEditDraftModel nleCoverEditDraftModel = interfaceC744940T3x.getNleCoverEditDraftModel();
        if (nleCoverEditDraftModel != null && C758310Ti6.LIZ(nleCoverEditDraftModel) && (textStickerReview = nleCoverEditDraftModel.getTextStickerReview()) != null && !textStickerReview.isEmpty() && (textStickerReview2 = nleCoverEditDraftModel.getTextStickerReview()) != null) {
            JSONObject jSONObjectPut = new JSONObject().put("type", 30).put("data", new JSONArray((Collection) textStickerReview2));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            stickerTextArray.put(jSONObjectPut);
        }
    }

    public static final FilterBean LJIIJJI(VideoPublishEditModel videoPublishEditModel, InterfaceC1368210lbE repository) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(repository, "repository");
        String editFilterId = videoPublishEditModel.getFilterModel().getEditFilterId();
        if (editFilterId != null) {
            try {
                FilterBean filterBeanLIZJ = C0SYF.LIZJ(repository.LJIIL(), Integer.parseInt(editFilterId));
                if (filterBeanLIZJ != null) {
                    filterBeanLIZJ.resetCompareKey();
                    return filterBeanLIZJ;
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "extfil", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        String selectedFilterResId = videoPublishEditModel.getFilterModel().getSelectedFilterResId();
        if (selectedFilterResId != null) {
            try {
                FilterBean filterBeanLJ = C0SYF.LJ(repository.LJIIL(), selectedFilterResId);
                if (filterBeanLJ != null) {
                    filterBeanLJ.resetCompareKey();
                    return filterBeanLJ;
                }
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.vid6", "extfil", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
        }
        return (FilterBean) DataFunctionsKt.LIZIZ.getValue();
    }

    public static final boolean LJJLIIIIJ(int i, VideoPublishEditModel videoPublishEditModel) {
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.getImageAlbumData() == null || (imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems()) == null || imageAlbumItems.isEmpty() || i < 0 || i >= videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size() || videoPublishEditModel.isInCoverEditPage() || videoPublishEditModel.getImageAlbumData().getImageAlbumItems().get(i).getImageTemplateInfo() == null) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(VideoPublishEditModel videoPublishEditModel, EventMapBuilder builder) {
        String str;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        String stickers = videoPublishEditModel.getStickers();
        if (stickers != null && stickers.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickers, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSplit$default) {
                if (!Intrinsics.areEqual(obj, "") || !Intrinsics.areEqual(obj, "0")) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), videoPublishEditModel.getEditPageSlideEffectMobModel().getEffectListString())) {
                    str = "video_edit_page";
                } else {
                    str = "video_shoot_page";
                }
                arrayList2.add(str);
            }
            builder.appendParam("prop_source", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toMutableSet(arrayList2), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        }
    }

    public static final void LJLLLL(VideoPublishEditModel videoPublishEditModel, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (videoPublishEditModel.getEditContextModel().getContinueEditScene() == 1) {
            if (videoPublishEditModel.getDraftSaveFrom() != -2) {
                eventMapBuilder.appendParam("enter_method", "continue_popup_draft");
            } else {
                eventMapBuilder.appendParam("enter_method", "click_popup");
            }
        } else if (videoPublishEditModel.getEditContextModel().getContinueEditScene() == 2) {
            eventMapBuilder.appendParam("enter_method", "re_edit");
        } else if (videoPublishEditModel.getEditContextModel().getContinueEditScene() == 3) {
            eventMapBuilder.appendParam("enter_method", "save_draft");
        } else if (Intrinsics.areEqual(videoPublishEditModel.getEditReportModel().getEnterMethod(), "re_edit_after_delete")) {
            eventMapBuilder.appendParam("enter_method", "re_edit_after_delete");
        } else if (videoPublishEditModel.getEditContextModel().getContinueEditScene() == 4) {
            eventMapBuilder.appendParam("enter_method", "auto_save");
        }
        if (!TextUtils.isEmpty(videoPublishEditModel.getEditReportModel().getEnterMethod())) {
            eventMapBuilder.appendParam("enter_edit_method", videoPublishEditModel.getEditReportModel().getEnterMethod());
        }
    }

    public static final void LJIILL(VideoPublishEditModel videoPublishEditModel, AwemePermissionModifierTag tag) {
        String str;
        String shootWay;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        int i = 1;
        videoPublishEditModel.isFromShareLink = true;
        if (TextUtils.isEmpty(videoPublishEditModel.mDir)) {
            str = C1FEY.LIZ;
        } else {
            str = videoPublishEditModel.mDir;
        }
        videoPublishEditModel.mDir = str;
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
        EditContextModel editContextModel = videoPublishEditModel.getEditContextModel();
        editContextModel.setCreationId(UUID.randomUUID().toString());
        editContextModel.setOriginal(0);
        editContextModel.setShootMode(-1);
        editContextModel.setActivityVideoType(-1);
        editContextModel.setRecordMode(0);
        EditReportModel editReportModel = videoPublishEditModel.getEditReportModel();
        if (TextUtils.isEmpty(editReportModel.getShootWay())) {
            shootWay = "";
        } else {
            shootWay = editReportModel.getShootWay();
        }
        editReportModel.setShootWay(shootWay);
        editReportModel.setDraftId(0);
        videoPublishEditModel.voiceVolume = 1.0f;
        videoPublishEditModel.mWorkspace = C1FEZ.LIZ();
        videoPublishEditModel.setFromDraft(false);
        videoPublishEditModel.mHardEncode = 0;
        videoPublishEditModel.isOpenSyncToTTByVideoCut = false;
        if (videoPublishEditModel.getFilterModel().getFilter() == 0) {
            i = 0;
        }
        videoPublishEditModel.setIsUseFilter(i);
        videoPublishEditModel.setVideoCoverStartTimeInternal(0.0f);
        videoPublishEditModel.generateVideoCoverPath(videoPublishEditModel.getEditContextModel().getCreationId());
        C747830TFa.LIZ(0);
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        Intrinsics.checkNotNull(editPermissionModel);
        C0TDB.LJIIL(new C1FTD(tag, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null), editPermissionModel);
        videoPublishEditModel.getEditPermissionModel().setAllowRecommend(0);
        videoPublishEditModel.getEditPermissionModel().setCommentSetting(0);
        EditImportModel editImportModel = new EditImportModel();
        editImportModel.setMultiVideoUpload(false);
        editImportModel.setFastImport(false);
        editImportModel.setFastImportResolution(C02D8.LIZ());
        editImportModel.setClipSupportCut(false);
        editImportModel.setFromCut(false);
        editImportModel.setFromMultiCut(false);
        videoPublishEditModel.setEditImportModel(editImportModel);
        EditMusicModel editMusicModel = new EditMusicModel();
        editMusicModel.setUseMusicBeforeEdit(false);
        editMusicModel.setSelectedFrom("");
        videoPublishEditModel.setEditMusicModel(editMusicModel);
        videoPublishEditModel.setPublishModel(new PublishModel(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, null, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
        videoPublishEditModel.isSimpleShootMode = false;
    }

    public static final FilterBean LJIILJJIL(VideoPublishEditModel videoPublishEditModel, InterfaceC1368210lbE repository, ImageEditBean bean) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(bean, "bean");
        return LJIIL(bean, repository);
    }

    @Deprecated(message = "use object")
    public static final FilterBean LJIILIIL(VideoPublishEditModel videoPublishEditModel, InterfaceC1368210lbE repository, int i) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(repository, "repository");
        if (i >= videoPublishEditModel.getImageAlbumData().getImageAlbumItems().size()) {
            return null;
        }
        return LJIILJJIL(videoPublishEditModel, repository, videoPublishEditModel.getImageAlbumData().getImageAlbumItems().get(i));
    }

    public static final void LJJLIIIJ(VideoPublishEditModel videoPublishEditModel, String filePath, IAVPublishService.EncodeSynthetiseCallback callback) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MediaModel mediaModel = new MediaModel(0L);
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        C757410Tge c757410TgeLJIILJJIL = FileMetaInfoQueryManager.LJIILJJIL(14, filePath, true);
        int i = c757410TgeLJIILJJIL.LJI;
        if (i >= 0) {
            mediaModel.setDuration(i);
            mediaModel.setWidth(c757410TgeLJIILJJIL.LJ);
            mediaModel.setHeight(c757410TgeLJIILJJIL.LJFF);
            mediaModel.setLatitude(c757410TgeLJIILJJIL.LIZLLL);
            mediaModel.setLongitude(c757410TgeLJIILJJIL.LIZJ);
            mediaModel.setFileLocalUriPath(filePath);
        } else {
            callback.onCallback("", "转码失败，获取视频信息失败请检查视频路径");
        }
        new ArrayList().add(mediaModel);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VideoSegment(mediaModel));
        Workspace mWorkspace = C1FEZ.LIZ();
        videoPublishEditModel.mWorkspace = mWorkspace;
        Intrinsics.checkNotNullExpressionValue(mWorkspace, "mWorkspace");
        videoPublishEditModel.setPreviewInfo(C0SB9.LIZ(true, mWorkspace, arrayList, new long[]{-1, -1}));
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
}
