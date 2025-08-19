package com.ss.android.ugc.tools.utils;

import X.C0T70;
import X.C0T7F;
import X.C0TWZ;
import X.C1G59;
import X.C2268221DjV;
import X.C418540GMn;
import X.C432510Gqs;
import X.C432840GrP;
import X.C688270QsQ;
import X.C701330RWe;
import X.InterfaceC744940T3x;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.experiment.ImCameraMobOptExp;
import com.ss.android.ugc.aweme.experiment.ImVideoPublishExperimentWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.property.EnableLivePhoto;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.MVDataConfigCompat;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.common.YuandanBizData;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.MobMvTypeUnifiedSwitch;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.publish.CustomizedPublishMob;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class MobUtilsKt {
    public static final int LJJJJLI(BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "baseShortVideoContext");
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            return LJJJJLL((VideoPublishEditModel) baseShortVideoContext);
        }
        if (baseShortVideoContext instanceof CreationData) {
            return LJJJJZ((CreationData) baseShortVideoContext);
        }
        return 0;
    }

    public static final String LJJJLIIL(VideoPublishEditModel videoPublishEditModel) {
        String cutSameLokiId;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CutSameEditData cutSameEditData = videoPublishEditModel.getCutSameEditData();
        if (cutSameEditData != null && (cutSameLokiId = cutSameEditData.getCutSameLokiId()) != null && cutSameLokiId.length() > 0) {
            return cutSameLokiId;
        }
        return "";
    }

    public static final String LJJLI(String str) {
        if (str == null || !C701330RWe.LJJIJLIJ(str)) {
            return "publish";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_");
        sb.append("publish");
        return StringBuilderCache.release(sb);
    }

    public static final Pair<String, String> LJJJJL(CreationData creationData) {
        SlideGenericTemplateModel slideGenericTemplateModelCj;
        if (creationData == null) {
            return TuplesKt.to(null, null);
        }
        InterfaceC744940T3x interfaceC744940T3xLJJJI = C2268221DjV.LIZ().LJJIIJ().LJJJI(null, creationData);
        SlideGenericTemplateModel slideGenericTemplateModelCj2 = interfaceC744940T3xLJJJI.cj();
        if (slideGenericTemplateModelCj2 != null && (slideGenericTemplateModelCj = interfaceC744940T3xLJJJI.cj()) != null && slideGenericTemplateModelCj.getUseGenericTemplate()) {
            return LJJJJJL(slideGenericTemplateModelCj2, false);
        }
        if (interfaceC744940T3xLJJJI.Di()) {
            return TuplesKt.to(null, "jianying_mv");
        }
        return TuplesKt.to(null, null);
    }

    public static final int LJJJJLL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Pair<Integer, Integer> pairLJJLIIIJ = LJJLIIIJ(model);
        if (pairLJJLIIIJ.getFirst().intValue() + pairLJJLIIIJ.getSecond().intValue() > 1) {
            return 1;
        }
        return 0;
    }

    public static final String LJJJJZI(VideoPublishEditModel videoPublishEditModel) {
        String cutSameMvId;
        String str;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        MvCreateVideoData mvCreateVideoData = videoPublishEditModel.mvCreateVideoData;
        if (mvCreateVideoData != null && (str = mvCreateVideoData.mvId) != null && str.length() > 0) {
            return str;
        }
        CutSameEditData cutSameEditData = videoPublishEditModel.getCutSameEditData();
        if (cutSameEditData != null && (cutSameMvId = cutSameEditData.getCutSameMvId()) != null && cutSameMvId.length() > 0) {
            return cutSameMvId;
        }
        return "";
    }

    public static final InfiniIMShareModel LJJLIIIJJI(Creation creation) {
        BizData bizData;
        ComposerPassData composerPassData;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData2;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData2 = bizDataCompat.getComposerPassData()) != null) {
            composerPassData = composerPassData2.get(PassDataType.IM_SHARE);
        } else {
            composerPassData = null;
        }
        if (!(composerPassData instanceof InfiniIMShareModel)) {
            return null;
        }
        return (InfiniIMShareModel) composerPassData;
    }

    public static final int LJJJJZ(CreationData creationData) {
        InfiniPackMode mode;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Iterator it = new ArrayList(creationData.getEditorData().getPackData()).iterator();
        int i = 0;
        int i2 = 0;
        while (it.hasNext()) {
            InfiniPackData infiniPackData = (InfiniPackData) it.next();
            if (infiniPackData != null && (mode = infiniPackData.getMode()) != null) {
                int i3 = C0T7F.LIZ[mode.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            Iterator<T> it2 = infiniPackData.getOriginDataList().iterator();
                            while (it2.hasNext()) {
                                if (((InfiniClipOriginalData) it2.next()).getType() == InfiniResourceMode.IMAGE) {
                                    i2++;
                                } else {
                                    i++;
                                }
                            }
                        }
                    } else {
                        i2++;
                    }
                } else {
                    i++;
                }
            }
            if (i + i2 > 1) {
                return 1;
            }
        }
        if (i + i2 <= 1) {
            return 0;
        }
        return 1;
    }

    public static final String LJJLIIIIJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        int i = shortVideoContext.x2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 25 || i == 26) {
                        return "now";
                    }
                    if (i != 28) {
                        switch (i) {
                            case 5:
                                return "live";
                            case 6:
                                return "story_boom";
                            case 7:
                                return "story_scene";
                            case 8:
                                return UGCMonitor.TYPE_VIDEO;
                            case 9:
                                return "text";
                            case 10:
                                return "video_15";
                            case 11:
                                return "video_60";
                            case 12:
                                return "stitch";
                            case 13:
                                return "green_screen";
                            case 14:
                                return "video_180";
                            case 15:
                                return "fast_shoot";
                            case 16:
                                return "mv";
                            default:
                                return "";
                        }
                    }
                    return "aigc_create";
                }
                return UGCMonitor.TYPE_PHOTO;
            }
            return "press";
        }
        return "click";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.Integer, java.lang.Integer> LJJLIIIJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r4) {
        /*
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r4.isSmartMovieType()
            r3 = 0
            if (r0 == 0) goto L3e
            java.util.ArrayList<com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> r0 = r4.smartMovieSelectedMedia
            int r0 = r0.size()
            if (r0 <= 0) goto L3e
            java.util.ArrayList<com.ss.android.ugc.aweme.mediachoose.helper.MediaModel> r0 = r4.smartMovieSelectedMedia
            int r0 = r0.size()
        L1a:
            r1 = r3
            r3 = r0
            if (r3 != 0) goto L30
        L1e:
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r4.getImageAlbumData()
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.images.ImageAlbumData r0 = r4.getImageAlbumData()
            java.util.List r0 = r0.getImageAlbumItems()
            int r3 = r0.size()
        L30:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.<init>(r1, r0)
            return r2
        L3e:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel r0 = r4.getEditImportModel()
            boolean r0 = r0.isUploadType()
            if (r0 != 0) goto La8
            boolean r0 = r4.isCutSameVideoType()
            if (r0 != 0) goto La8
            boolean r0 = r4.isKtvMode()
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo r0 = r4.getPreviewInfo()
            if (r0 == 0) goto L65
            java.util.List r0 = r0.getVideoList()
            if (r0 == 0) goto L65
            int r1 = r0.size()
            goto L1e
        L65:
            r1 = 1
            goto L1e
        L67:
            com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel r0 = r4.extractFramesModel
            if (r0 == 0) goto L90
            int r0 = r0.getFrameSize()
            if (r0 <= 0) goto L90
            java.lang.String r1 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJIL(r4)
            java.lang.String r0 = "slideshow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L90
            java.lang.String r1 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJIL(r4)
            java.lang.String r0 = "multi_photo"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L90
            com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel r0 = r4.extractFramesModel
            int r1 = r0.getFrameSize()
            goto L1e
        L90:
            com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData r0 = r4.mvCreateVideoData
            if (r0 == 0) goto L99
            int r0 = r0.getImageCount()
            goto L1a
        L99:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJL(r4)
            if (r0 == 0) goto La5
            int r0 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJJJJJ(r4)
            goto L1a
        La5:
            r1 = 0
            goto L1e
        La8:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel r0 = r4.getEditImportModel()
            int r3 = r0.getVideoCount()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel r0 = r4.getEditImportModel()
            int r0 = r0.getPhotoCount()
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.MobUtilsKt.LJJLIIIJ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):kotlin.Pair");
    }

    public static final EventMapBuilder LJIIJJI(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
        if (awemeById != null) {
            C0T70.LIZ(awemeById.getAwemeType(), eventMapBuilder, "from_aweme_type", true);
            return eventMapBuilder;
        }
        return eventMapBuilder;
    }

    public static final EventMapBuilder LJJIJLIJ(VideoPublishEditModel model, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        EditReportModel editReportModel = model.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        LJJIJL(eventMapBuilder, editReportModel, VideoPublishEditModelExtKt.LJIL(model));
        return eventMapBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJJJI(android.app.Activity r1, com.ss.android.ugc.aweme.app.event.EventMapBuilder r2) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.1Dsn r0 = X.C429830GmY.LIZ(r1)
            if (r0 == 0) goto L1d
            boolean r0 = r0.LJJJJZI()
            r1 = 1
            if (r0 != r1) goto L1d
        L17:
            java.lang.String r0 = "key_single_creation"
            r2.appendParam(r0, r1)
            return
        L1d:
            r1 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.MobUtilsKt.LJJJJI(android.app.Activity, com.ss.android.ugc.aweme.app.event.EventMapBuilder):void");
    }

    public static final void LIZJ(EventMapBuilder eventMapBuilder, AIGCStickerModel aIGCStickerModel) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (aIGCStickerModel != null) {
            String finalGenerator = aIGCStickerModel.getFinalGenerator();
            if (finalGenerator == null || StringsKt__StringsKt.isBlank(finalGenerator)) {
                eventMapBuilder.appendParam("aigc_enter_method", aIGCStickerModel.getFinalGenerator());
            }
            eventMapBuilder.appendParam("prop_selected_from", aIGCStickerModel.getPropSelectedFrom());
        }
    }

    public static final void LJIILJJIL(EventMapBuilder eventMapBuilder, ShootTogetherEntryData data) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        LJIJI(eventMapBuilder, data.getConversationId(), data.getToUserId(), data.getEnterFrom(), data.getEnterMethod());
        eventMapBuilder.appendParam("shoot_way", "im_shoot");
    }

    public static final void LJIILL(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext) {
        String imEntrance;
        IMStartEditPageParam startEditPageParam;
        ImShootBaseData baseData;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (shortVideoContext != null && C701330RWe.LJJIJL(shortVideoContext)) {
            String str = shortVideoContext.t5;
            String str2 = shortVideoContext.u5;
            InfiniIMShareModel infiniIMShareModelLJJLIIIJJI = LJJLIIIJJI(shortVideoContext.U6);
            if ((infiniIMShareModelLJJLIIIJJI == null || (startEditPageParam = infiniIMShareModelLJJLIIIJJI.getStartEditPageParam()) == null || (baseData = startEditPageParam.getBaseData()) == null || (imEntrance = baseData.getImEntrance()) == null) && (imEntrance = shortVideoContext.I) == null) {
                imEntrance = "";
            }
            LJIJ(eventMapBuilder, str, str2, imEntrance);
        }
    }

    public static final void LJJIFFI(EventMapBuilder eventMapBuilder, CutSameEditData cutSameEditData) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (cutSameEditData != null && cutSameEditData.isMusicBeatTemplate()) {
            eventMapBuilder.appendParam("sync_type", cutSameEditData.getMusicBeatTemplateSyncType());
            eventMapBuilder.appendParam("sync_duration", cutSameEditData.getMusicBeatTemplateSyncDuration());
            eventMapBuilder.appendParam("sync_material_cnt", cutSameEditData.getMusicBeatTemplateMaterialCnt());
            eventMapBuilder.appendParam("sync_material_use", cutSameEditData.getMusicBeatTemplateMaterialUse());
            eventMapBuilder.appendParam("sync_duration_use", cutSameEditData.getMusicBeatTemplateDurationUse());
        }
    }

    public static final void LJJII(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext) {
        String shootWay;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        boolean z = true;
        if (!shortVideoContext.u6) {
            z = false;
        }
        if (z) {
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            if (editReportModel != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            if ("single_song".equals(shootWay)) {
                eventMapBuilder.appendParam("is_music_prop", ProfileManager.VERSION);
                return;
            }
        }
        eventMapBuilder.appendParam("is_music_prop", "0");
    }

    public static final void LJJIII(EventMapBuilder eventMapBuilder, InterfaceC744940T3x provider) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (Intrinsics.areEqual(provider.getEditReportModel().getEnterRecordWithSticker(), Boolean.TRUE) && "single_song".equals(provider.getEditReportModel().getShootWay())) {
            eventMapBuilder.appendParam("is_music_prop", ProfileManager.VERSION);
        } else {
            eventMapBuilder.appendParam("is_music_prop", "0");
        }
    }

    public static final void LJJIIJ(VideoPublishEditModel videoPublishEditModel, EventMapBuilder eventMapBuilder) {
        boolean zAreEqual;
        String shootWay;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (videoPublishEditModel != null && (editReportModel2 = videoPublishEditModel.getEditReportModel()) != null) {
            zAreEqual = Intrinsics.areEqual(editReportModel2.getEnterRecordWithSticker(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            if (videoPublishEditModel != null && (editReportModel = videoPublishEditModel.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            if ("single_song".equals(shootWay)) {
                eventMapBuilder.appendParam("is_music_prop", ProfileManager.VERSION);
                return;
            }
        }
        eventMapBuilder.appendParam("is_music_prop", "0");
    }

    public static final void LJJIIJZLJL(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LJJIFFI().getHasMusicSticker()) {
            eventMapBuilder.appendParam("is_music_sticker", ProfileManager.VERSION);
        } else {
            eventMapBuilder.appendParam("is_music_sticker", "0");
        }
    }

    public static final void LJJIIZ(VideoPublishEditModel model, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.getEditMusicModel().getHasMusicSticker()) {
            eventMapBuilder.appendParam("is_music_sticker", ProfileManager.VERSION);
        } else {
            eventMapBuilder.appendParam("is_music_sticker", "0");
        }
    }

    public static final void LJJIZ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (interfaceC744940T3x != null && interfaceC744940T3x.ap() && (str = interfaceC744940T3x.getEditReportModel().getPublishTrackJson().get("comment_shoot_way")) != null) {
            C0T70.LIZIZ(eventMapBuilder, "comment_shoot_way", str, StringUtilsKt.isNonNullOrEmpty(str));
        }
    }

    public static final String LJJJLL(ShortVideoContext shortVideoContext, String originName) {
        Intrinsics.checkNotNullParameter(originName, "originName");
        if (shortVideoContext != null && C701330RWe.LJJIJL(shortVideoContext) && !ImCameraMobOptExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im_");
            sb.append(originName);
            return StringBuilderCache.release(sb);
        }
        return originName;
    }

    public static final String LJJJZ(CreationData creationData, String originName) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(originName, "originName");
        if (C701330RWe.LJJIJLIJ(creationData.getEditReportModel().getShootWay()) && !ImCameraMobOptExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im_");
            sb.append(originName);
            return StringBuilderCache.release(sb);
        }
        return originName;
    }

    public static final String LJJL(VideoPublishEditModel videoPublishEditModel, String originName) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(originName, "originName");
        if (C701330RWe.LJJIJLIJ(videoPublishEditModel.getEditReportModel().getShootWay()) && !ImCameraMobOptExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im_");
            sb.append(originName);
            return StringBuilderCache.release(sb);
        }
        return originName;
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, AwemeAigcStruct model) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        eventMapBuilder.appendParam("aigc_type", model.aigcType);
        eventMapBuilder.appendParam("is_sticker_aigc", model.isStickerAigc);
        eventMapBuilder.appendParam("original_prop_id", model.originalStickerId);
        eventMapBuilder.appendParam("prop_list", CollectionsKt__CollectionsJVMKt.listOf(model.aigcStickerId));
        try {
            String strOptString = new JSONObject(model.extra).optString("lora_resource_type");
            if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                eventMapBuilder.appendParam("lora_resource_type", strOptString);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.ut.mob14", "appendAICreationParamsIfNeeded", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void LJ(EventMapBuilder eventMapBuilder, List<AIEffectCaptionModel> list) {
        boolean z;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            eventMapBuilder.appendParam("is_use_ai_text", 1);
            String strRelease = "";
            for (AIEffectCaptionModel aIEffectCaptionModel : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(aIEffectCaptionModel.getTextContent());
                sb.append(',');
                strRelease = StringBuilderCache.release(sb);
            }
            eventMapBuilder.appendParam("ai_text", StringsKt___StringsKt.dropLast(strRelease, 1));
            return;
        }
        eventMapBuilder.appendParam("is_use_ai_text", 0);
    }

    public static final void LJII(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        Integer memoryType;
        int iIntValue;
        BizDataSchemaCompat bizDataSchemaCompat;
        YuandanBizData yuanDanConfig;
        Integer memoryType2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Creation creationSr = model.sr();
        BizData bizData = null;
        if (creationSr != null) {
            bizData = creationSr.getBizData();
        }
        if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (yuanDanConfig = bizDataSchemaCompat.getYuanDanConfig()) != null && (memoryType2 = yuanDanConfig.getMemoryType()) != null) {
            iIntValue = memoryType2.intValue();
        } else {
            CreationModel creationModel = model.getEditReportModel().getCreationModel();
            if (creationModel == null || (memoryType = creationModel.getMemoryType()) == null) {
                return;
            } else {
                iIntValue = memoryType.intValue();
            }
        }
        eventMapBuilder.appendParam(MiPushMessage.KEY_TITLE, "activity");
        eventMapBuilder.appendParam("yearbook_flashback_cnt_case", iIntValue - 1);
        if (iIntValue == 2) {
            eventMapBuilder.appendParam("mv_id", "7433072596318421033");
        }
        eventMapBuilder.appendParam("mv_type", "xiangsu_mv");
        eventMapBuilder.appendParam("provider", "18");
        eventMapBuilder.appendParam("mv_source", "memories");
    }

    public static final EventMapBuilder LJIIIZ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x interfaceC744940T3x) {
        CreativeRecommendMobModel creativeRecommendmobModel;
        String lastpagePlayMusicId;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (interfaceC744940T3x == null || (creativeRecommendmobModel = interfaceC744940T3x.getEditReportModel().getCreativeRecommendmobModel()) == null) {
            return eventMapBuilder;
        }
        String musicId = interfaceC744940T3x.getMusicId();
        boolean z = true;
        if (musicId.length() == 0) {
            AVMusic music = interfaceC744940T3x.getMusic();
            if (music != null) {
                musicId = music.getMusicId();
            } else {
                musicId = null;
            }
        }
        boolean zAreEqual = Intrinsics.areEqual(musicId, creativeRecommendmobModel.getLastpagePlayMusicId());
        if (musicId == null || musicId.length() == 0 || (lastpagePlayMusicId = creativeRecommendmobModel.getLastpagePlayMusicId()) == null || lastpagePlayMusicId.length() == 0) {
            z = false;
        }
        C0T70.LIZ(zAreEqual ? 1 : 0, eventMapBuilder, "is_lastpage_same_music", z);
        eventMapBuilder.appendParamIfNotNull("is_lastpage_same_prop", LJJLIIIJILLIZJL(interfaceC744940T3x.getPropIds(), creativeRecommendmobModel.getLastpagePlayPropIds()));
        eventMapBuilder.appendParamIfNotNull("is_lastpage_same_tag", LJJLIIIJILLIZJL(interfaceC744940T3x.Lo(), creativeRecommendmobModel.getLastpagePlayHashtagNames()));
        eventMapBuilder.appendParamIfNotNull("hashtag_name_list", interfaceC744940T3x.Lo());
        return eventMapBuilder;
    }

    public static final EventMapBuilder LJIIJ(EventMapBuilder eventMapBuilder, EditContextModel editContextModel) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(editContextModel, "editContextModel");
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter appendFromAwemeType lastGroupId ");
        sb.append(editContextModel.getLastGroupId());
        C1G59.LJIILJJIL(c432510Gqs, "single_song", StringBuilderCache.release(sb));
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(editContextModel.getLastGroupId());
        if (awemeById != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get aweme ");
            sb2.append(awemeById.getAwemeType());
            C1G59.LJIILJJIL(c432510Gqs, "single_song", StringBuilderCache.release(sb2));
            C0T70.LIZ(awemeById.getAwemeType(), eventMapBuilder, "from_aweme_type", true);
        }
        return eventMapBuilder;
    }

    public static final void LJIIL(VideoPublishEditModel model, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter appendFromAwemeType lastGroupId ");
        sb.append(model.getEditContextModel().getLastGroupId());
        C1G59.LJIILJJIL(c432510Gqs, "single_song", StringBuilderCache.release(sb));
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(model.getEditContextModel().getLastGroupId());
        if (awemeById != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get aweme ");
            sb2.append(awemeById.getAwemeType());
            C1G59.LJIILJJIL(c432510Gqs, "single_song", StringBuilderCache.release(sb2));
            C0T70.LIZ(awemeById.getAwemeType(), eventMapBuilder, "from_aweme_type", true);
        }
    }

    public static final void LJIILIIL(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        String previousTabDesc;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        Integer previousTab = model.getEditReportModel().getPreviousTab();
        if (previousTab == null || previousTab.intValue() == -1) {
            return;
        }
        previousTab.intValue();
        if (previousTab.intValue() == LikeCollectionType.LIKE_VIDEO.getType()) {
            eventMapBuilder.appendParam("is_like_tab", ProfileManager.VERSION);
            eventMapBuilder.appendParam("is_collection_tab", "0");
            return;
        }
        if (previousTab.intValue() == LikeCollectionType.COLLECTION_VIDEO.getType()) {
            eventMapBuilder.appendParam("is_like_tab", "0");
            eventMapBuilder.appendParam("is_collection_tab", ProfileManager.VERSION);
            return;
        }
        LikeCollectionType[] likeCollectionTypeArrValues = LikeCollectionType.values();
        int length = likeCollectionTypeArrValues.length;
        int i = 0;
        while (true) {
            previousTabDesc = null;
            if (i >= length) {
                break;
            }
            LikeCollectionType likeCollectionType = likeCollectionTypeArrValues[i];
            if (likeCollectionType.getType() == previousTab.intValue()) {
                previousTabDesc = likeCollectionType.getPreviousTabDesc();
                break;
            }
            i++;
        }
        eventMapBuilder.appendParam("shoot_previous_tab", previousTabDesc);
        eventMapBuilder.appendParam("shoot_previous_page", "personal_homepage");
    }

    public static final void LJIJJLI(EventMapBuilder eventMapBuilder, FlashMobInfoStruct flashMob) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(flashMob, "flashMob");
        String str = flashMob.id;
        if (str != null && str.length() > 0) {
            eventMapBuilder.appendParam("flash_mob_id", flashMob.id);
        }
        String str2 = flashMob.inspirationId;
        if (str2 != null && str2.length() > 0) {
            eventMapBuilder.appendParam("inspire_id", flashMob.inspirationId);
        }
        String str3 = flashMob.inspirationChannel;
        if (str3 != null && str3.length() > 0) {
            eventMapBuilder.appendParam("inspire_channel", flashMob.inspirationChannel);
        }
        String str4 = flashMob.inspirationType;
        if (str4 != null && str4.length() > 0) {
            eventMapBuilder.appendParam("inspire_type", flashMob.inspirationType);
        }
    }

    public static final void LJJIIZI(VideoPublishEditModel model, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.isMvThemeVideoType() || model.isCutSameVideoType() || model.mvMobData != null) {
            eventMapBuilder.appendParam("mv_entrance", model.mvEntrance);
            MvMobData mvMobData = model.mvMobData;
            if (mvMobData != null) {
                eventMapBuilder.appendParam("mv_source", mvMobData.getMvSource());
                eventMapBuilder.appendParam("videocut_group_id", mvMobData.getVideocutGroupId());
                C432840GrP.LIZ(0, mvMobData.getMvLocation(), new ALambdaS888S0100000_4(eventMapBuilder, 808));
                C432840GrP.LIZIZ(mvMobData.getMvTab(), new ALambdaS902S0100000_18(eventMapBuilder, 964));
                C432840GrP.LIZIZ(mvMobData.getMvRequestId(), new ALambdaS901S0100000_17(eventMapBuilder, 961));
            }
        }
    }

    public static final void LJJIJIL(EventMapBuilder eventMapBuilder, Creation creation) {
        BizData bizData;
        Map<String, String> passThrough;
        Mob mob;
        Map<String, String> passThrough2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (creation != null) {
            if (creation.getOldEditor() != null) {
                VideoComposer oldEditor = creation.getOldEditor();
                if (oldEditor != null && (mob = oldEditor.getMob()) != null && (passThrough2 = mob.getPassThrough()) != null) {
                    for (Map.Entry<String, String> entry : passThrough2.entrySet()) {
                        eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                    return;
                }
                return;
            }
            if (creation != null && (bizData = creation.getBizData()) != null && (passThrough = bizData.getPassThrough()) != null) {
                for (Map.Entry<String, String> entry2 : passThrough.entrySet()) {
                    eventMapBuilder.appendParam(entry2.getKey(), entry2.getValue());
                }
            }
        }
    }

    public static final void LJJIL(EventMapBuilder eventMapBuilder, ShortVideoContext context) {
        boolean z;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(context.getEditReportModel().getAlbumMaterialSource()) && (TextUtils.equals(context.getEditReportModel().getContentType(), "multi_photo") || TextUtils.equals(context.getEditReportModel().getShootWay(), "single_song"))) {
            z = true;
        } else {
            z = false;
        }
        C0T70.LIZIZ(eventMapBuilder, "photo_source", context.getEditReportModel().getAlbumMaterialSource(), z);
    }

    public static final void LJJJ(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext) {
        Map<String, Object> logParams;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (shortVideoContext != null && C701330RWe.LJJJJI(shortVideoContext)) {
            EditReportModel editReportModel = shortVideoContext.getEditReportModel();
            if (editReportModel != null && (logParams = editReportModel.getLogParams()) != null) {
                for (Map.Entry<String, Object> entry : logParams.entrySet()) {
                    eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            eventMapBuilder.appendParam("enter_from", C688270QsQ.LIZ);
            eventMapBuilder.appendParam("enter_method", C688270QsQ.LIZIZ);
            eventMapBuilder.appendParam("comment_enter_from", shortVideoContext.getEditReportModel().getCommentEnterFrom());
            eventMapBuilder.appendParam("comment_enter_method", shortVideoContext.getEditReportModel().getCommentEnterMethod());
            eventMapBuilder.appendParam("previous_enter_from", C688270QsQ.LIZ);
            eventMapBuilder.appendParam("previous_enter_method", C688270QsQ.LIZIZ);
            LJJIJIL(eventMapBuilder, shortVideoContext.U6);
        }
    }

    public static final void LJJJJIZL(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext) {
        MVDataConfig mvData;
        MVDataConfigCompat mVDataConfigCompat;
        Map<String, Object> commenParams;
        String str;
        String str2;
        DataConfig dataConfig;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Creation creation = shortVideoContext.U6;
        String str3 = null;
        if (creation != null && (dataConfig = creation.getDataConfig()) != null) {
            mvData = dataConfig.getMvData();
        } else {
            mvData = null;
        }
        if ((mvData instanceof MVDataConfigCompat) && (mVDataConfigCompat = (MVDataConfigCompat) mvData) != null && (commenParams = mVDataConfigCompat.getCommenParams()) != null) {
            Object obj = commenParams.get("extra_template_followup_mv_id");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            eventMapBuilder.appendParamIfNotEmpty("mv_id", str);
            Object obj2 = commenParams.get("extra_template_followup_mv_type");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            eventMapBuilder.appendParamIfNotEmpty("mv_type", str2);
            Object obj3 = commenParams.get("extra_template_followup_mv_source");
            if (obj3 instanceof String) {
                str3 = (String) obj3;
            }
            eventMapBuilder.appendParamIfNotEmpty("mv_source", str3);
        }
    }

    public static final void LJJJJJ(CreationData creationData, EventMapBuilder eventMapBuilder) {
        MVDataConfig mvData;
        MVDataConfigCompat mVDataConfigCompat;
        Map<String, Object> commenParams;
        String str;
        String str2;
        DataConfig dataConfig;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Creation creation = creationData.getCreation();
        String str3 = null;
        if (creation != null && (dataConfig = creation.getDataConfig()) != null) {
            mvData = dataConfig.getMvData();
        } else {
            mvData = null;
        }
        if ((mvData instanceof MVDataConfigCompat) && (mVDataConfigCompat = (MVDataConfigCompat) mvData) != null && (commenParams = mVDataConfigCompat.getCommenParams()) != null) {
            Object obj = commenParams.get("extra_template_followup_mv_id");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            eventMapBuilder.appendParamIfNotEmpty("mv_id", str);
            Object obj2 = commenParams.get("extra_template_followup_mv_type");
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            } else {
                str2 = null;
            }
            eventMapBuilder.appendParamIfNotEmpty("mv_type", str2);
            Object obj3 = commenParams.get("extra_template_followup_mv_source");
            if (obj3 instanceof String) {
                str3 = (String) obj3;
            }
            eventMapBuilder.appendParamIfNotEmpty("mv_source", str3);
        }
    }

    public static final String LJJJLZIJ(VideoPublishEditModel videoPublishEditModel, String originName) {
        PublishComposer publish;
        Map<String, CustomizedPublishMob> customizedPublishMob;
        CustomizedPublishMob customizedPublishMob2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(originName, "originName");
        Creation creation = videoPublishEditModel.getCreation();
        String customEventName = null;
        if (creation != null && (publish = creation.getPublish()) != null && (customizedPublishMob = publish.getCustomizedPublishMob()) != null && (customizedPublishMob2 = customizedPublishMob.get(originName)) != null) {
            customEventName = customizedPublishMob2.getCustomEventName();
        }
        if (StringUtilsKt.isNonNullOrEmpty(customEventName) && customEventName != null) {
            return customEventName;
        }
        if (C701330RWe.LJJIJLIJ(videoPublishEditModel.getEditReportModel().getShootWay()) && !ImCameraMobOptExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("im_");
            sb.append(originName);
            return StringBuilderCache.release(sb);
        }
        return originName;
    }

    public static final String LJJLIIIJILLIZJL(String str, String str2) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && str2 != null && str2.length() != 0) {
            List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty() && !listSplit$default2.isEmpty()) {
                for (String str3 : listSplit$default) {
                    if (str3.length() > 0 && listSplit$default2.contains(str3)) {
                        return ProfileManager.VERSION;
                    }
                }
                return "0";
            }
        }
        return null;
    }

    public static final void LIZLLL(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        String aigcExtraInfo;
        Object objCreateFailure;
        String inputResource;
        Effect effect;
        String aigcType;
        String originalPropId;
        String originalPropId2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        RecordSegmentStickerModel recordSegmentStickerModelNr = model.Nr();
        Object obj = null;
        if (recordSegmentStickerModelNr != null && (aigcType = recordSegmentStickerModelNr.getAigcType()) != null) {
            eventMapBuilder.appendParam("aigc_type", aigcType);
            if (StringExtKt.isNotNullOrEmpty(model.getEditReportModel().getEnterMethod())) {
                eventMapBuilder.appendParam("enter_edit_method", model.getEditReportModel().getEnterMethod());
            }
            RecordSegmentStickerModel recordSegmentStickerModelNr2 = model.Nr();
            if (recordSegmentStickerModelNr2 != null && (originalPropId = recordSegmentStickerModelNr2.getOriginalPropId()) != null && originalPropId.length() != 0) {
                RecordSegmentStickerModel recordSegmentStickerModelNr3 = model.Nr();
                if (recordSegmentStickerModelNr3 != null) {
                    originalPropId2 = recordSegmentStickerModelNr3.getOriginalPropId();
                } else {
                    originalPropId2 = null;
                }
                eventMapBuilder.appendParam("original_prop_id", originalPropId2);
            }
            C432840GrP.LIZIZ(model.getEditReportModel().getUploadMethod(), new ALambdaS902S0100000_18(eventMapBuilder, 960));
            if (Intrinsics.areEqual(aigcType, AigcTypeMobEnum.RealCameraAI.getValue())) {
                eventMapBuilder.appendParam("aigc_generated_mode", SyncSampleEntry.TYPE);
            }
        }
        EditPageSlideEffectMobModel editPageSlideEffectMobModelRl = model.rl();
        if (editPageSlideEffectMobModelRl != null && (effect = editPageSlideEffectMobModelRl.getEffect()) != null) {
            eventMapBuilder.appendParam("is_multi_content", C418540GMn.LJJJLZIJ(effect) ? 1 : 0);
        } else {
            RecordSegmentStickerModel recordSegmentStickerModelNr4 = model.Nr();
            if (recordSegmentStickerModelNr4 != null && (aigcExtraInfo = recordSegmentStickerModelNr4.getAigcExtraInfo()) != null && StringExtKt.isNotNullOrEmpty(aigcExtraInfo)) {
                try {
                    AigcInfoExtra aigcInfoExtra = (AigcInfoExtra) CreativeNetworkFactory.LIZLLL().fromJson(aigcExtraInfo, AigcInfoExtra.class);
                    if (aigcInfoExtra != null && (inputResource = aigcInfoExtra.getInputResource()) != null) {
                        objCreateFailure = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) inputResource, (CharSequence) "multi_photo", false, 2, (Object) null));
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.t.ut.mob14", "apaigctyifnee1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                eventMapBuilder.appendParam("is_multi_content", Intrinsics.areEqual(obj, Boolean.TRUE) ? 1 : 0);
            }
        }
        eventMapBuilder.appendParamIfNotNull("aigc_mix_type", model.Cp());
    }

    public static final void LJFF(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        MvMobModel mvMobModel;
        String aigcGeneratedMode;
        MvMobModel mvMobModel2;
        Integer aigcLoadingType;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        SlideGenericTemplateModel slideGenericTemplateModelCj = model.cj();
        if (slideGenericTemplateModelCj == null || !slideGenericTemplateModelCj.getUseGenericTemplate()) {
            slideGenericTemplateModelCj = null;
        }
        String value = eventMapBuilder.getValue("aigc_loading_type");
        if (slideGenericTemplateModelCj != null && (mvMobModel2 = slideGenericTemplateModelCj.getMvMobModel()) != null && (aigcLoadingType = mvMobModel2.getAigcLoadingType()) != null) {
            int iIntValue = aigcLoadingType.intValue();
            if (value != null && value.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(value);
                sb.append(',');
                sb.append(iIntValue);
                eventMapBuilder.appendParam("aigc_loading_type", StringBuilderCache.release(sb));
            } else {
                eventMapBuilder.appendParam("aigc_loading_type", iIntValue);
            }
        }
        String value2 = eventMapBuilder.getValue("aigc_generated_mode");
        if (slideGenericTemplateModelCj != null && (mvMobModel = slideGenericTemplateModelCj.getMvMobModel()) != null && (aigcGeneratedMode = mvMobModel.getAigcGeneratedMode()) != null) {
            if (value2 != null && value2.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(value2);
                sb2.append(',');
                sb2.append(aigcGeneratedMode);
                eventMapBuilder.appendParam("aigc_generated_mode", StringBuilderCache.release(sb2));
                return;
            }
            eventMapBuilder.appendParam("aigc_generated_mode", aigcGeneratedMode);
        }
    }

    public static final void LJI(EventMapBuilder eventMapBuilder, InterfaceC744940T3x model) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        C432840GrP.LIZIZ(model.Zo(), new ALambdaS902S0100000_18(eventMapBuilder, 961));
        String strEk = model.ek();
        if (strEk != null && (!StringsKt__StringsKt.isBlank(strEk))) {
            eventMapBuilder.appendParam("is_posterior_upload_type", strEk);
        }
        if (!TextUtils.isEmpty(model.wp())) {
            eventMapBuilder.appendParam("mv_provider", model.wp());
        }
        if (LJJIJIIJI(eventMapBuilder, model.cj(), MobMvTypeUnifiedSwitch.LIZ())) {
            return;
        }
        eventMapBuilder.appendParam("mv_id", model.bo());
        eventMapBuilder.appendParam("mv_loki_id", model.Ii());
        if (model.Di()) {
            eventMapBuilder.appendParam("mv_type", "jianying_mv");
            eventMapBuilder.appendParam("mv_entrance", model.xp());
            MvMobData mvMobDataDm = model.dm();
            if (mvMobDataDm != null) {
                C432840GrP.LIZIZ(mvMobDataDm.getMvSource(), new ALambdaS902S0100000_18(eventMapBuilder, 962));
                C432840GrP.LIZ(0, mvMobDataDm.getMvLocation(), new ALambdaS888S0100000_4(eventMapBuilder, 807));
                C432840GrP.LIZIZ(mvMobDataDm.getMvTab(), new ALambdaS902S0100000_18(eventMapBuilder, 963));
                C432840GrP.LIZIZ(mvMobDataDm.getMvRequestId(), new ALambdaS901S0100000_17(eventMapBuilder, 959));
            }
            eventMapBuilder.appendParam("is_cutsame_old", 1);
        } else {
            eventMapBuilder.appendParam("is_cutsame_old", 2);
        }
        Map<String, String> mapXo = model.xo();
        if (mapXo != null && (str = mapXo.get("mv_request_id")) != null) {
            C432840GrP.LIZIZ(str, new ALambdaS901S0100000_17(eventMapBuilder, 960));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIL(com.ss.android.ugc.aweme.app.event.EventMapBuilder r4, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r5 == 0) goto L6f
            com.ss.ugc.aweme.creative.RecordInspireModel r3 = r5.M6
            if (r3 == 0) goto L6f
            java.lang.String r1 = "inspiration_tab_name"
            java.lang.String r0 = r3.getCategoryName()
            r4.appendParam(r1, r0)
            java.lang.String r1 = "inspiration_click_position"
            java.lang.String r0 = r3.getClickPosition()
            r4.appendParam(r1, r0)
            java.lang.String r1 = "search_tab_name"
            java.lang.String r0 = r3.getSearchTabName()
            r4.appendParam(r1, r0)
            java.lang.String r1 = r3.getCategoryName()
            if (r1 == 0) goto L89
            java.lang.String r0 = "搜索"
            boolean r0 = r1.equals(r0)
            r1 = 1
            if (r0 != r1) goto L89
        L35:
            java.lang.String r0 = "is_from_search"
            r4.appendParam(r0, r1)
            java.lang.String r0 = r3.getMaterialType()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLIILLL(r0)
            java.lang.String r2 = "inspiration_tab"
            if (r0 == 0) goto L70
            java.lang.String r0 = "mv_source"
            r4.appendParam(r0, r2)
            java.lang.String r1 = r3.getMaterialType()
            if (r1 == 0) goto L6f
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.ImageTemplate
            int r0 = r0.getType()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L6f
            java.lang.String r1 = "template_id"
            java.lang.String r0 = r3.getMaterialId()
            r4.appendParam(r1, r0)
            java.lang.String r0 = "photo_template_source"
            r4.appendParam(r0, r2)
        L6f:
            return
        L70:
            java.lang.String r0 = r3.getMaterialType()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLIIIILLL(r0)
            if (r0 == 0) goto L6f
            java.lang.String r1 = "prop_id"
            java.lang.String r0 = r3.getMaterialId()
            r4.appendParam(r1, r0)
            java.lang.String r0 = "prop_selected_from"
            r4.appendParam(r0, r2)
            return
        L89:
            r1 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.MobUtilsKt.LJIL(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r4, X.InterfaceC744940T3x r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.ugc.aweme.creative.RecordInspireModel r3 = r5.wo()
            if (r3 == 0) goto L74
            java.lang.String r1 = "inspiration_tab_name"
            java.lang.String r0 = r3.getCategoryName()
            r4.appendParam(r1, r0)
            java.lang.String r1 = "inspiration_click_position"
            java.lang.String r0 = r3.getClickPosition()
            r4.appendParam(r1, r0)
            java.lang.String r1 = "search_tab_name"
            java.lang.String r0 = r3.getSearchTabName()
            r4.appendParam(r1, r0)
            java.lang.String r1 = r3.getCategoryName()
            if (r1 == 0) goto La3
            java.lang.String r0 = "搜索"
            boolean r0 = r1.equals(r0)
            r1 = 1
            if (r0 != r1) goto La3
        L3a:
            java.lang.String r0 = "is_from_search"
            r4.appendParam(r0, r1)
            java.lang.String r0 = r3.getMaterialType()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLIILLL(r0)
            java.lang.String r2 = "inspiration_tab"
            if (r0 == 0) goto L75
            java.lang.String r0 = "mv_source"
            r4.appendParam(r0, r2)
            java.lang.String r1 = r3.getMaterialType()
            if (r1 == 0) goto L74
            com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType r0 = com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType.ImageTemplate
            int r0 = r0.getType()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L74
            java.lang.String r1 = "template_id"
            java.lang.String r0 = r3.getMaterialId()
            r4.appendParam(r1, r0)
            java.lang.String r0 = "photo_template_source"
            r4.appendParam(r0, r2)
        L74:
            return
        L75:
            java.lang.String r0 = r3.getMaterialType()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLIIIILLL(r0)
            if (r0 == 0) goto L74
            java.lang.String r1 = "prop_id"
            java.lang.String r0 = r3.getMaterialId()
            r4.appendParam(r1, r0)
            java.lang.String r0 = "prop_selected_from"
            r4.appendParam(r0, r2)
            java.lang.String r1 = r5.Kl()
            java.lang.String r0 = r3.getMaterialId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L74
            java.lang.String r1 = "is_default_prop"
            java.lang.String r0 = "1"
            r4.appendParam(r1, r0)
            return
        La3:
            r1 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.MobUtilsKt.LJJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, X.0T3x):void");
    }

    public static final void LJJJI(VideoPublishEditModel model, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        if (VideoPublishEditModelExt.LJJJJJ(model)) {
            Map<String, Object> logParams = model.getEditReportModel().getLogParams();
            if (logParams != null) {
                for (Map.Entry<String, Object> entry : logParams.entrySet()) {
                    eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            eventMapBuilder.appendParam("enter_from", model.getEditReportModel().getEnterFrom());
            eventMapBuilder.appendParam("enter_method", model.getEditReportModel().getEnterMethod());
            eventMapBuilder.appendParam("shoot_way", model.getEditReportModel().getShootWay());
            eventMapBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(model));
            eventMapBuilder.appendParam("comment_enter_from", model.getEditReportModel().getCommentEnterFrom());
            eventMapBuilder.appendParam("comment_enter_method", model.getEditReportModel().getCommentEnterMethod());
            eventMapBuilder.appendParam("previous_enter_from", C688270QsQ.LIZ);
            eventMapBuilder.appendParam("previous_enter_method", C688270QsQ.LIZIZ);
            LJJIJIL(eventMapBuilder, model.getCreation());
        }
    }

    public static final void LJJJIL(CreationData creationData, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (creationData != null) {
            EditReportModel editReportModel = creationData.getEditReportModel();
            Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
            if (VideoPublishEditModelExt.LJJJJJL(editReportModel)) {
                Map<String, Object> logParams = creationData.getEditReportModel().getLogParams();
                if (logParams != null) {
                    for (Map.Entry<String, Object> entry : logParams.entrySet()) {
                        eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                eventMapBuilder.appendParam("enter_from", creationData.getEditReportModel().getEnterFrom());
                eventMapBuilder.appendParam("enter_method", creationData.getEditReportModel().getEnterMethod());
                eventMapBuilder.appendParam("comment_enter_from", creationData.getEditReportModel().getCommentEnterFrom());
                eventMapBuilder.appendParam("comment_enter_method", creationData.getEditReportModel().getCommentEnterMethod());
                eventMapBuilder.appendParam("previous_enter_from", C688270QsQ.LIZ);
                eventMapBuilder.appendParam("previous_enter_method", C688270QsQ.LIZIZ);
                LJJIJIL(eventMapBuilder, creationData.getCreation());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJJJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r6, java.util.ArrayList r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r7 == 0) goto Lae
            java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LIZ
            java.util.Iterator r5 = r7.iterator()
            java.lang.String r4 = ""
        Lf:
            boolean r0 = r5.hasNext()
            r3 = 0
            if (r0 == 0) goto L90
            java.lang.Object r1 = r5.next()
            com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension r1 = (com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension) r1
            com.ss.android.ugc.aweme.shortvideo.model.SimpleEffect r0 = r1.getEffectInfo()
            if (r0 == 0) goto Lf
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            r2.append(r4)
            com.ss.android.ugc.aweme.shortvideo.model.SimpleEffect r1 = r1.getEffectInfo()
            if (r1 == 0) goto L80
            java.util.List r0 = r1.getTypes()
            if (r0 == 0) goto L8d
            java.util.List r0 = r1.getTypes()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r3 = "recent_used"
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L80
            java.util.List r0 = r1.getTypes()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r3 = "recent_looked"
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L80
            java.util.List r0 = r1.getTypes()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r3 = "recent_liked"
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L80
            java.util.List r0 = r1.getTypes()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r3 = "my_collection"
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L80
            java.util.List r0 = r1.getTypes()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r3 = "hot_prop"
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L8d
        L80:
            r2.append(r3)
            r0 = 44
            r2.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            goto Lf
        L8d:
            java.lang.String r3 = "null"
            goto L80
        L90:
            r2 = 2
            java.lang.String r0 = ","
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r4, r0, r1, r2, r3)
            if (r0 == 0) goto La9
            int r0 = r4.length()
            int r0 = r0 + (-1)
            java.lang.String r4 = r4.substring(r1, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
        La9:
            java.lang.String r0 = "from_prop_panel_sub_tab"
            r6.appendParam(r0, r4)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.MobUtilsKt.LJJJJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, java.util.ArrayList):void");
    }

    public static final Pair<String, String> LJJJJJL(SlideGenericTemplateModel slideGenericTemplateModel, boolean z) {
        String mvSource;
        String strLJ;
        if (slideGenericTemplateModel.isMusicBeat()) {
            mvSource = "music_ai_upload";
        } else if (slideGenericTemplateModel.isDefaultMV()) {
            MvMobModel mvMobModel = slideGenericTemplateModel.getMvMobModel();
            if (mvMobModel == null || (mvSource = mvMobModel.getFromMvSource()) == null) {
                mvSource = slideGenericTemplateModel.getMvSource();
            }
        } else if (StringExtKt.isNotNullOrEmpty(slideGenericTemplateModel.getSearchMethod())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slide_bar_mv_");
            sb.append(slideGenericTemplateModel.getSearchMethod());
            mvSource = StringBuilderCache.release(sb);
        } else if (StringExtKt.isNotNullOrEmpty(slideGenericTemplateModel.getCategoryName())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("slide_bar_main_panel_");
            sb2.append(slideGenericTemplateModel.getCategoryName());
            mvSource = StringBuilderCache.release(sb2);
        } else {
            String mvSource2 = slideGenericTemplateModel.getMvSource();
            if (mvSource2 != null && !StringsKt__StringsKt.isBlank(mvSource2)) {
                mvSource = slideGenericTemplateModel.getMvSource();
            } else {
                int scene = slideGenericTemplateModel.getScene();
                if (scene == GenericTemplateScene.MultiToOne.getIndex()) {
                    mvSource = "edit_ai_upload";
                } else if (scene == GenericTemplateScene.Follow.getIndex()) {
                    MvMobModel mvMobModel2 = slideGenericTemplateModel.getMvMobModel();
                    if (mvMobModel2 == null || (mvSource = mvMobModel2.getMvSource()) == null) {
                        mvSource = "page_anchor";
                    }
                } else if (scene == GenericTemplateScene.Single.getIndex()) {
                    mvSource = "slide_bar";
                } else {
                    mvSource = "default";
                }
            }
        }
        Long type = slideGenericTemplateModel.getType();
        if (type != null) {
            strLJ = GenericTemplateExtKt.LJ(z, (int) type.longValue(), Long.valueOf(slideGenericTemplateModel.getTemplateSubType().getType()));
        } else {
            strLJ = null;
        }
        return new Pair<>(mvSource, strLJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r16, com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r17) {
        /*
            Method dump skipped, instructions count: 1093
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.MobUtilsKt.LIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel):void");
    }

    public static final void LJJIJ(String key, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            eventMapBuilder.appendParam(key, str);
        }
    }

    public static final void LJIIIIZZ(int i, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -728615316) {
                if (iHashCode != -471123152) {
                    if (iHashCode != -411169404 || !str.equals("prop_card_detail")) {
                        return;
                    }
                } else if (!str.equals("prop_card_internal")) {
                    return;
                }
            } else if (!str.equals("prop_card")) {
                return;
            }
            eventMapBuilder.appendParam("card_position", i);
        }
    }

    public static final void LJJI(EventMapBuilder eventMapBuilder, String str, RedPacketInfo redPacketInfo) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (Intrinsics.areEqual(str, "prop_card") && redPacketInfo != null && redPacketInfo.hasPaid()) {
            eventMapBuilder.appendParam("is_click_red_packets", ProfileManager.VERSION);
        } else {
            eventMapBuilder.appendParam("is_click_red_packets", "0");
        }
    }

    public static final EventMapBuilder LJJIJL(EventMapBuilder eventMapBuilder, EditReportModel editReportModel, String contentType) {
        boolean z;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(editReportModel, "editReportModel");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        if (!TextUtils.isEmpty(editReportModel.getAlbumMaterialSource()) && (TextUtils.equals(contentType, "multi_photo") || TextUtils.equals(editReportModel.getShootWay(), "single_song"))) {
            z = true;
        } else {
            z = false;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(editReportModel.getPhotoSource()) && z) {
            C0T70.LIZIZ(eventMapBuilder, "photo_source", editReportModel.getAlbumMaterialSource(), z);
            return eventMapBuilder;
        }
        eventMapBuilder.appendParam("photo_source", editReportModel.getPhotoSource());
        return eventMapBuilder;
    }

    public static final void LJIILLIIL(EventMapBuilder eventMapBuilder, VideoPublishEditModel videoPublishEditModel, boolean z) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        if (C701330RWe.LJJIJLIJ(videoPublishEditModel.getEditReportModel().getShootWay())) {
            LJIJ(eventMapBuilder, videoPublishEditModel.conversationId, videoPublishEditModel.imStoryToUserId, videoPublishEditModel.imEntrance);
            eventMapBuilder.appendParam("is_sync_daily", videoPublishEditModel.isSyncToDaily ? 1 : 0);
            if (z) {
                eventMapBuilder.appendParam("is_only_once", videoPublishEditModel.isOnlySeeOne ? 1 : 0);
            }
            if (videoPublishEditModel.isExchange) {
                eventMapBuilder.appendParam("exchange_photo_type", "exchange");
            }
            if (EnableLivePhoto.LIZIZ() && ImVideoPublishExperimentWrapper.LIZ()) {
                if (C0TWZ.LIZJ(videoPublishEditModel.getLivePhotoDraftModel()) && VideoPublishEditModelExt.LJJIL(videoPublishEditModel) && EnableLivePhoto.LIZIZ() && ImVideoPublishExperimentWrapper.LIZ()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                eventMapBuilder.appendParam("is_live", str2);
            }
            if (videoPublishEditModel.isAiTextStickerOpen) {
                List<String> textStickerList = videoPublishEditModel.getTextStickerList();
                if (textStickerList == null) {
                    textStickerList = new ArrayList<>();
                }
                String str3 = videoPublishEditModel.aiTextResult;
                if (str3 != null && str3.length() != 0 && textStickerList.size() > 0) {
                    if (textStickerList.size() == 1 && Intrinsics.areEqual(textStickerList.get(0), videoPublishEditModel.aiTextResult)) {
                        str = "direct";
                    } else if (textStickerList.size() <= 1 && Intrinsics.areEqual(textStickerList.get(0), videoPublishEditModel.aiTextResult)) {
                        return;
                    } else {
                        str = "edited";
                    }
                    eventMapBuilder.appendParam("ai_text_used", str);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJJIJIIJI(com.ss.android.ugc.aweme.app.event.EventMapBuilder r7, com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.MobUtilsKt.LJJIJIIJI(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel, boolean):boolean");
    }

    public static final void LJIJ(EventMapBuilder eventMapBuilder, String str, String str2, String str3) {
        String str4;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        eventMapBuilder.appendParam("conversation_id", str);
        if (str2 != null && str2.length() != 0) {
            str4 = "private";
        } else {
            str4 = "group";
        }
        eventMapBuilder.appendParam("chat_type", str4);
        eventMapBuilder.appendParam("to_user_id", str2);
        eventMapBuilder.appendParam("entrance", str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[PHI: r3
      0x0055: PHI (r3v4 java.lang.String) = (r3v0 java.lang.String), (r3v5 java.lang.String) binds: [B:26:0x0053, B:24:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b A[PHI: r3
      0x005b: PHI (r3v3 java.lang.String) = (r3v0 java.lang.String), (r3v4 java.lang.String) binds: [B:26:0x0053, B:28:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIZILJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r9, X.InterfaceC744940T3x r10, boolean r11, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r12) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r10.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            boolean r0 = X.C701330RWe.LJJIJLIJ(r0)
            if (r0 == 0) goto Le8
            r6 = 0
            if (r12 == 0) goto Lf8
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r12.getCreation()
            if (r0 == 0) goto Lf8
            com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel r8 = LJJLIIIJJI(r0)
        L25:
            r2 = 1
            if (r12 == 0) goto Lf5
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r12.getEditReportModel()
            if (r0 == 0) goto Lf5
            com.ss.android.ugc.aweme.shortvideo.editmodel.IMSocialEffectReportModel r0 = r0.getImRecordSocialEffectModel()
            if (r0 == 0) goto Lf5
            boolean r0 = r0.isDuetType()
            if (r0 != r2) goto Lf5
            r7 = 1
        L3b:
            if (r8 == 0) goto L4f
            com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam r0 = r8.getStartEditPageParam()
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.im.camera.ImShootBaseData r0 = r0.getBaseData()
            if (r0 == 0) goto L4f
            java.lang.String r3 = r0.getConversationId()
            if (r3 != 0) goto L55
        L4f:
            java.lang.String r3 = r10.getConversationId()
            if (r8 == 0) goto L5b
        L55:
            java.lang.String r1 = r8.getToUserId()
            if (r1 != 0) goto L5f
        L5b:
            java.lang.String r1 = r10.LJIILL()
        L5f:
            java.lang.String r0 = r10.zl()
            LJIJ(r9, r3, r1, r0)
            boolean r0 = r10.cq()
            java.lang.String r3 = "is_sync_daily"
            r9.appendParam(r3, r0)
            java.lang.String r4 = "1"
            java.lang.String r5 = "0"
            if (r7 == 0) goto Lf3
            r1 = r4
        L76:
            java.lang.String r0 = "is_im_co_shoot"
            r9.appendParam(r0, r1)
            if (r8 == 0) goto Lf1
            com.ss.ugc.aweme.ImSocialEffectModel r0 = r8.getImSocialEffectModel()
            if (r0 == 0) goto Lf1
            java.lang.String r1 = r0.getGroupCategory()
        L87:
            java.lang.String r0 = "group_category"
            r9.appendParam(r0, r1)
            if (r8 == 0) goto L9c
            com.ss.ugc.aweme.ImSocialEffectModel r0 = r8.getImSocialEffectModel()
            if (r0 == 0) goto L9c
            int r0 = r0.getGroupMemberCount()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L9c:
            java.lang.String r0 = "group_user_cnt"
            r9.appendParam(r0, r6)
            if (r12 == 0) goto Lef
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLILI(r12)
            if (r0 != r2) goto Lef
        La9:
            java.lang.String r0 = "is_live"
            r9.appendParam(r0, r4)
            if (r8 == 0) goto Lec
            boolean r0 = r8.isGroupChat()
            if (r0 != r2) goto Lec
            java.lang.String r1 = "group"
        Lb8:
            java.lang.String r0 = "chat_type"
            r9.appendParam(r0, r1)
            boolean r0 = r10.cq()
            r9.appendParam(r3, r0)
            if (r11 == 0) goto Lcf
            boolean r1 = r10.gs()
            java.lang.String r0 = "is_only_once"
            r9.appendParam(r0, r1)
        Lcf:
            X.0RRJ r1 = new X.0RRJ
            r1.<init>()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r10.getEditReportModel()
            r0.getShootWay()
            int r0 = r1.LIZ()
            if (r0 != r2) goto Le9
            java.lang.String r1 = "front"
        Le3:
            java.lang.String r0 = "camera_direction"
            r9.appendParam(r0, r1)
        Le8:
            return
        Le9:
            java.lang.String r1 = "back"
            goto Le3
        Lec:
            java.lang.String r1 = "private"
            goto Lb8
        Lef:
            r4 = r5
            goto La9
        Lf1:
            r1 = r6
            goto L87
        Lf3:
            r1 = r5
            goto L76
        Lf5:
            r7 = 0
            goto L3b
        Lf8:
            r8 = r6
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.MobUtilsKt.LJIIZILJ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, X.0T3x, boolean, com.ss.android.ugc.aweme.shortvideo.infini.CreationData):void");
    }

    public static final void LJIJI(EventMapBuilder eventMapBuilder, String str, String str2, String str3, String str4) {
        String str5;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        eventMapBuilder.appendParam("chat_game_type", "group_photo");
        eventMapBuilder.appendParam("conversation_id", str);
        if (str2 != null && str2.length() != 0) {
            str5 = "private";
        } else {
            str5 = "group";
        }
        eventMapBuilder.appendParam("chat_type", str5);
        eventMapBuilder.appendParam("to_user_id", str2);
        eventMapBuilder.appendParam("shoot_enter_from", str3);
        eventMapBuilder.appendParam("shoot_enter_method", str4);
        eventMapBuilder.appendParam("params_for_activity", "ug_activity");
    }
}
