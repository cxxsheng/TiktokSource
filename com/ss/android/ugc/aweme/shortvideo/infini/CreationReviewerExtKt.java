package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C01BB;
import X.C0GHI;
import X.C0RQX;
import X.C0TGL;
import X.C0TMS;
import X.C0TQV;
import X.C0TRM;
import X.C0TSQ;
import X.C0TWZ;
import X.C1G59;
import X.C2268221DjV;
import X.C2316521FfD;
import X.C417780GJp;
import X.C418540GMn;
import X.C422610Gau;
import X.C500380Jd3;
import X.C676810QZw;
import X.C677710QbO;
import X.C699860RQn;
import X.C701330RWe;
import X.C701580RXd;
import X.C701690RXo;
import X.C702620RaT;
import X.C711530Roq;
import X.C723980SLh;
import X.C732740Shx;
import X.C745370T5o;
import X.C746720TAt;
import X.C749630TLy;
import X.C758310Ti6;
import X.C759160TjT;
import X.C760300TlJ;
import X.C761940Tnx;
import X.InterfaceC744940T3x;
import android.text.TextUtils;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MergedTemplateItem;
import cn.everphoto.model.TemplateResponseItem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportSoundEffect;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionCommonEffectId;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.album.settings.AlbumSupportLivePhoto;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.creation.ComposerExt;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.infini.FixLivePhotoSaveSwitch;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$TemplateInfo;
import com.ss.android.ugc.aweme.property.AICreationLoraSupportLivePhoto;
import com.ss.android.ugc.aweme.property.AiCreationFixLoadMusicConfig;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.property.BufixNoteContentTypeError;
import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.property.CreateEnablePreprocessAiMattingTemplate;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteEditUseTemplate;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteEnableRecommend;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteStyle;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteToEditStyle;
import com.ss.android.ugc.aweme.property.EnableAllNewStickerBorder;
import com.ss.android.ugc.aweme.property.EnableNoteNewStickerBorder;
import com.ss.android.ugc.aweme.property.EnableSimplePublisher;
import com.ss.android.ugc.aweme.property.JYToolAnchorLocalUploadEnabled;
import com.ss.android.ugc.aweme.property.LivePhotoStatisticFix;
import com.ss.android.ugc.aweme.property.NoteUseMultiSlotPixelImageTemplate;
import com.ss.android.ugc.aweme.property.RecordLivePhotoOptimize;
import com.ss.android.ugc.aweme.publish.EditorAnrCrashFixSwitch;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.common.YuandanBizData;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSocialText;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorStickerCommon;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorTextSticker;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorUnifyTrimCrop;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorVideoClip;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.StickerComponentInitAttachTiming;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.android.ugc.aweme.services.share_story.cloud.ICloudCompileManager;
import com.ss.android.ugc.aweme.services.share_story.cloud.ICloudCompileManagerKt;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.video.VideoExposureData;
import com.ss.android.ugc.aweme.setting.CreateEnableLimitMaxImagesCount;
import com.ss.android.ugc.aweme.setting.PublishSlidesNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishNew;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.IUploadInfoService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractStickerTracksContext;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCNewPipelineData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoExtra;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AlbumAutoFilmCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostThemeCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GenericTemplateSubType;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.GeneralPostBanOneClickFilmEntrance;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoServiceImpl;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateType;
import com.ss.android.ugc.aweme.template.EnableMultiMaterialMusicBeatTemplate;
import com.ss.android.ugc.aweme.template.EnableMultiMaterialMusicBeatTemplateFollowMusic;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.common.BindAwemeModel;
import com.ss.ugc.aweme.creation.Activity;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.OneClickFilmConfig;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.NoteEditModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.RedPacketModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.ShareToStoryType;
import com.ss.ugc.aweme.creative.SkipEditModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.social.SocialData;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.AFLambdaS430S0000000_17;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class CreationReviewerExtKt {
    public static final boolean LLLZIIL(CreationData creationData) {
        return LLLZ(creationData);
    }

    public static final boolean G(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return LLLZ(creationData);
    }

    public static final String LJJJLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return LJJIJIIJI(creationData);
    }

    public static final Map<String, String> LJLIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return LJLILLLLZI(creationData).getSvExtra();
    }

    public static final int LJLJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return LJLILLLLZI(creationData).getSmartVideoType();
    }

    public static final boolean LLJJJJLIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return s(creationData);
    }

    public static final boolean LLLF(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getCutSameEditData() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LLLFF(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditDuetModel().isDuet();
    }

    public static final boolean LLLFFI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditDuetModel().isDuetSing();
    }

    public static final boolean LLLJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().isImageMode();
    }

    public static final boolean LLLLLJIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().isMultiImage();
    }

    public static final boolean LLLZIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().isOnePhoto();
    }

    public static final boolean LLZZZIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().isSingleImage();
    }

    public static final boolean S(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().originDataTypeIsSingleImage();
    }

    public static final boolean f(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().isSinglePackAndOriginDataTypeIsSingleVideo();
    }

    public static final boolean g(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().isSingleVideo();
    }

    public static final boolean h(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().isSingleVideoWithMultiMaterials();
    }

    public static final boolean A(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLZ(creationData) && LLZZLLIL(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean B(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (CreateImageAlbumNoteEditUseTemplate.LIZ() && LLLZ(creationData) && LLZZLLIL(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean B0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LIZIZ(creationData) && !LLLILZJ(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean C(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (z(creationData) && LLILZLL(creationData)) {
            return true;
        }
        return false;
    }

    public static final C745370T5o E0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        return new C745370T5o(creationId);
    }

    public static final boolean F0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLZZZZ(creationData)) {
            if (LLILZIL(creationData) && LJIJJ(creationData)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean G0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLLLLLZ(creationData)) {
            if (LLILZIL(creationData) && LJIJJ(creationData)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean H(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if ((CreateImageAlbumNoteEditUseTemplate.LIZ() || LLLZ(creationData)) && LLLZ(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean J(CreationData creationData) {
        String videoUrl;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        BindAwemeModel bindAwemeModel = creationData.getPublishModel().getBindAwemeModel();
        if (bindAwemeModel != null) {
            videoUrl = bindAwemeModel.getVideoUrl();
        } else {
            videoUrl = null;
        }
        return StringExtKt.isNotNullOrEmpty(videoUrl);
    }

    public static final boolean LJIILJJIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLZ(creationData) && ((Boolean) NoteUseMultiSlotPixelImageTemplate.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIJJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LJZL(creationData) || (S(creationData) && LLIILII(creationData))) {
            return true;
        }
        return false;
    }

    public static final boolean LJIL(CreationData creationData) {
        String shootWay;
        BizData bizData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Creation creation = creationData.getCreation();
        if (creation != null && (bizData = creation.getBizData()) != null) {
            shootWay = bizData.getShootWay();
        } else {
            shootWay = null;
        }
        return LJJ(shootWay);
    }

    public static final boolean LJJ(String str) {
        if (!Intrinsics.areEqual(str, "im_mango") && !Intrinsics.areEqual(str, "detail_page_sticker_shoot") && !Intrinsics.areEqual(str, "sticker_shoot")) {
            return false;
        }
        return true;
    }

    public static final List<String> LJJIIJZLJL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String aigcSyncPropPhotoPath = creationData.getRecordPropModel().getAigcSyncPropPhotoPath();
        if (aigcSyncPropPhotoPath != null) {
            return StringsKt__StringsKt.split$default((CharSequence) aigcSyncPropPhotoPath, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        return null;
    }

    public static final Effect LJJIIZI(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        AICreationEditModel aiCreationEditModel;
        Effect backupEffect;
        Intrinsics.checkNotNullParameter(editPageSlideEffectMobModel, "<this>");
        if (!AigcUgcFusionMainConfig.LIZ() || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (backupEffect = aiCreationEditModel.getBackupEffect()) == null) {
            return editPageSlideEffectMobModel.getEffect();
        }
        return backupEffect;
    }

    public static final ArrayList<TimeSpeedModelExtension> LJJIJIIJIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        MultiEditVideoStatusRecordData multiEditVideoRecordData = creationData.getShootModel().getMultiEditVideoRecordData();
        if (multiEditVideoRecordData != null) {
            ArrayList<TimeSpeedModelExtension> arrayList = multiEditVideoRecordData.editSegments;
            if (arrayList != null || (arrayList = multiEditVideoRecordData.originalSegments) != null) {
                return arrayList;
            }
            return null;
        }
        return null;
    }

    public static final String LJJJJJL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return CollectionsKt___CollectionsKt.joinToString$default(LJJJJL(creationData), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static final InfiniEditEffectData LJJJJLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null) {
            return infiniPackData.getEditPageEffectData();
        }
        return null;
    }

    public static final String LJJLIIIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        RecordInspireModel recordInspireModel = creationData.getRecordInspireModel();
        if (recordInspireModel == null || !LLLLIILLL(recordInspireModel.getMaterialType())) {
            return null;
        }
        return recordInspireModel.getMaterialId();
    }

    public static final int LJJLIIIJJIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
        if (mediaCount.LIZ + mediaCount.LIZIZ > 1) {
            return 1;
        }
        return 0;
    }

    public static final int LJJLIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (O(creationData)) {
            return LIZJ(creationData) ? 1 : 0;
        }
        return creationData.getEditContextModel().getOriginal();
    }

    public static final String LJJLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null) {
            return "";
        }
        return infiniPackData.getOriginResolution();
    }

    public static final String LJL(CreationData creationData) {
        VideoShareInfoStruct videoShareInfoStruct;
        String str;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel == null || (videoShareInfoStruct = shareToStoryModel.getVideoShareInfoStruct()) == null || (str = videoShareInfoStruct.shareFromKey) == null) {
            return "";
        }
        return str;
    }

    public static final String LJLI(CreationData creationData) {
        VideoShareInfoStruct videoShareInfoStruct;
        String str;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel == null || (videoShareInfoStruct = shareToStoryModel.getVideoShareInfoStruct()) == null || (str = videoShareInfoStruct.shareFromType) == null) {
            return "";
        }
        return str;
    }

    public static final String LJLJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return CollectionsKt___CollectionsKt.joinToString$default(p0(creationData), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(41), 30, null);
    }

    public static final String LJLJLJ(CreationData creationData) {
        JSONObject jSONObjectLIZJ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String strLJJJJ = LJJJJ(creationData);
        if (strLJJJJ == null || (jSONObjectLIZJ = C0TQV.LIZJ(strLJJJJ)) == null) {
            return "";
        }
        return jSONObjectLIZJ.optString("product");
    }

    public static final boolean LJLLLLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData coverPackData = creationData.getEditorData().getCoverPackData();
        if (coverPackData != null && coverPackData.getUuid() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJZL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (S(creationData) && LJZI(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean LLJJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null || !InfiniPackDataReviewerExtKt.LJJIZ(infiniPackData)) {
            return false;
        }
        return true;
    }

    public static final boolean LLJL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        SocialData socialData = creationData.getSocialData();
        if (socialData == null || socialData.getExtraSocialExpressType() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LLJLIL(AwemeDraft awemeDraft) {
        BindAwemeModel bindAwemeModel;
        String awemeId;
        if (awemeDraft == null || (bindAwemeModel = awemeDraft.LJLJLJ().getBindAwemeModel()) == null || (awemeId = bindAwemeModel.getAwemeId()) == null || !StringExtKt.isNotNullOrEmpty(awemeId)) {
            return false;
        }
        return true;
    }

    public static final boolean LLJLILLLLZIIL(CreationData creationData) {
        String awemeId;
        BindAwemeModel bindAwemeModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        PublishModel publishModel = creationData.getPublishModel();
        if (publishModel != null && (bindAwemeModel = publishModel.getBindAwemeModel()) != null) {
            awemeId = bindAwemeModel.getAwemeId();
        } else {
            awemeId = null;
        }
        return StringExtKt.isNotNullOrEmpty(awemeId);
    }

    public static final boolean LLJLL(CreationData creationData) {
        MvCreateVideoData mvCreateVideoData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        MvThemeCreationData mvThemeCreationData = creationData.getMvThemeCreationData();
        if (mvThemeCreationData != null && (mvCreateVideoData = mvThemeCreationData.getMvCreateVideoData()) != null && mvCreateVideoData.birthdayBlessMvParam != null) {
            return true;
        }
        return false;
    }

    public static final boolean LLJLLL(CreationData creationData) {
        CommentVideoModel commentVideoModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!CommentUtils.LIZIZ(creationData.getCommentVideoModel()) || (commentVideoModel = creationData.getCommentVideoModel()) == null || !commentVideoModel.isCommentType()) {
            return false;
        }
        return true;
    }

    public static final boolean LLL(CreationData creationData) {
        String customLayout;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null) {
            customLayout = shareToStoryModel.getCustomLayout();
        } else {
            customLayout = null;
        }
        return !TextUtils.isEmpty(customLayout);
    }

    public static final boolean LLLFZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getEditContextModel().getEnableOptimizedRatioMask() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LLLIIII(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.fromDraft() && creationData.isFromCrash()) {
            return true;
        }
        return false;
    }

    public static final boolean LLLIIIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.fromDraft() && !creationData.isFromCrash()) {
            return true;
        }
        return false;
    }

    public static final boolean LLLIIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "shopping_comment");
    }

    public static final boolean LLLIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "message_guide");
    }

    public static final boolean LLLIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLZLLIL(creationData) && creationData.getShootModel().getShootMode() == 15) {
            return true;
        }
        return false;
    }

    public static final boolean LLLILZLLLI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLLJI(creationData) && LLJLL(creationData) && LLLIZZ(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean LLLIZZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return C701330RWe.LJJIJLIJ(creationData.getEditReportModel().getShootWay());
    }

    public static final boolean LLLJL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return Intrinsics.areEqual("image_preview", creationData.getEditReportModel().getShootWay());
    }

    public static final boolean LLLLJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLLLLLLLLL(creationData) && !LLLF(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLLLLIL(creationData) && !LLLLLILLIL(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLLLLLL(CreationData creationData) {
        ShareToStoryType shareType;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null) {
            shareType = shareToStoryModel.getShareType();
        } else {
            shareType = null;
        }
        if (shareType == ShareToStoryType.MUSIC_SHARE) {
            return true;
        }
        return false;
    }

    public static final boolean LLLLLLLLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        MvThemeCreationData mvThemeCreationData = creationData.getMvThemeCreationData();
        if (mvThemeCreationData != null && mvThemeCreationData.getMvCreateVideoData() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LLLLLLZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLILZIL(creationData)) {
            if (!LLLJ(creationData) && !LLZZZZ(creationData)) {
                return false;
            }
            return true;
        }
        return LLLJ(creationData);
    }

    public static final boolean LLLLZ(CreationData creationData) {
        if (creationData == null) {
            return false;
        }
        if (!LLLLZLLIL(creationData) && !LLLZ(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLZI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (z(creationData) && LJLIIL(creationData) != null) {
            return true;
        }
        return false;
    }

    public static final boolean LLLLZLL(AwemeDraft awemeDraft) {
        NoteEditModel noteEditModelLJLJI;
        if (awemeDraft == null || (noteEditModelLJLJI = awemeDraft.LJLJI()) == null || !Intrinsics.areEqual(noteEditModelLJLJI.getSkipEditToPublish(), Boolean.TRUE) || !CreateImageAlbumNoteStyle.LIZ()) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLZLLLI(CreationData creationData) {
        NoteEditModel noteEditModel;
        if (creationData == null || !LLJLILLLLZIIL(creationData) || (noteEditModel = creationData.getNoteEditModel()) == null || !Intrinsics.areEqual(noteEditModel.getSkipEditToPublish(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public static final boolean LLLZI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (C(creationData) && LLZLLIL(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean LLLZLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null) {
            return Intrinsics.areEqual(shareToStoryModel.isQuickShareToEditPage(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean LLLZZIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.fromDraft() && creationData.getPublishMobData().isReeditDuringPublish()) {
            return true;
        }
        return false;
    }

    public static final boolean LLZLL(CreationData creationData) {
        ShareToStoryType shareType;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getShareToStoryModel() != null) {
            ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
            if (shareToStoryModel != null) {
                shareType = shareToStoryModel.getShareType();
            } else {
                shareType = null;
            }
            if (shareType != ShareToStoryType.NONE) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LLZLLIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return Intrinsics.areEqual(creationData.getEditReportModel().getContentSource(), "shoot");
    }

    public static final boolean LLZLLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getSocialData().getExtraSocialExpressType() == 3) {
            return true;
        }
        return false;
    }

    public static final boolean LLZZLLIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getEditorData().getPackData().size() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean O(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (CreateEnableImageDynamic.LIZ() && Intrinsics.areEqual(creationData.getEditorData().getEnterFrom(), "take_photo")) {
            return true;
        }
        return false;
    }

    public static final void Y(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        creationData.getPublishMobData().setNeedTransferSingleImage2VideoForPublish(Boolean.valueOf(C2268221DjV.LIZ().LJIIZILJ().LJJII(creationData)));
    }

    public static final boolean Z(CreationData creationData) {
        if (creationData == null || creationData.getRestoreType() != 1 || !creationData.getPassThroughData().getReeditFromDraft()) {
            return false;
        }
        return true;
    }

    public static final boolean i0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (CreationEditQuickPublishNew.LIZIZ()) {
            if (CreationStoryPublishExtKt.LIZ(creationData, false)) {
                return false;
            }
            return true;
        }
        return h0(creationData);
    }

    public static final boolean k(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return !TextUtils.isEmpty(LJLILLLLZI(creationData).getSvSelectedTemplate());
    }

    public static final boolean k0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLLLZIL(creationData) && !d(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean m(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getSocialData().getExtraSocialExpressType() <= 0 && !LLJL(creationData) && !l(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean o(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (s(creationData)) {
            ADVEditorSupportEffect.LIZ.getClass();
            if (ADVEditorSupportEffect.LIZ().LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean p(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!s(creationData) || !ABManager.getInstance().getBooleanValue(true, "advance_edit_support_filter", 31744, false)) {
            return false;
        }
        return true;
    }

    public static final boolean q(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (s(creationData) && ADVEditorSupportSoundEffect.LIZ()) {
            return true;
        }
        return false;
    }

    public static final boolean u(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getPixelPlasticModel() != null && creationData.getAlbumAutoFilmData() == null) {
            return true;
        }
        return false;
    }

    public static final boolean y(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return Intrinsics.areEqual(creationData.getEditReportModel().getContentSource(), "upload");
    }

    public static final boolean z(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!B(creationData) && !A(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean C0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!TextUtils.equals("upload", LJJIJLIJ(creationData))) {
            return false;
        }
        if (!CollectionsKt__CollectionsKt.arrayListOf(UGCMonitor.TYPE_VIDEO, "slideshow", "sound_sync", "jianying_mv", "ai_upload").contains(LJJIL(creationData))) {
            return false;
        }
        return LLIIJLIL(creationData);
    }

    public static final boolean D(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (B(creationData)) {
            Lazy lazy = CreateImageAlbumNoteEnableRecommend.LIZ;
            if (((Boolean) CreateImageAlbumNoteEnableRecommend.LIZ.getValue()).booleanValue() && C0TRM.LJIJI()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean F(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (((Boolean) EnableAllNewStickerBorder.LIZ.getValue()).booleanValue() && !LLLZ(creationData)) {
            return true;
        }
        if (((Boolean) EnableNoteNewStickerBorder.LIZ.getValue()).booleanValue() && LLLZ(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean H0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if ((j(creationData) || LLLLLZIL(creationData)) && t(creationData) && !creationData.getPublishMobData().isEditAwemeAfterPublish() && !LLLZ(creationData) && !LLLLZLLIL(creationData)) {
            return true;
        }
        return false;
    }

    public static final int K0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        int iLIZJ = 0;
        while (it.hasNext()) {
            iLIZJ += InfiniPackDataReviewerExtKt.LIZJ((InfiniPackData) it.next());
        }
        return iLIZJ;
    }

    public static final Effect LIZ(CreationData creationData) {
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLIZLLLIL(creationData) || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null) {
            return null;
        }
        return editPageSlideEffectMobModel.getEffect();
    }

    public static final boolean LJFF(CreationData creationData) {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorVideoClip videoClip;
        Boolean supportRotate;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (videoClip = feature.getVideoClip()) != null && (supportRotate = videoClip.getSupportRotate()) != null) {
            return supportRotate.booleanValue();
        }
        return true;
    }

    public static final boolean LJIIIIZZ(CreationData creationData) {
        if (creationData == null) {
            return false;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (C760300TlJ.LIZIZ((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIILIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLLZ(creationData)) {
            return false;
        }
        Lazy lazy = CreateEnablePreprocessAiMattingTemplate.LIZ;
        if (!((Boolean) CreateEnablePreprocessAiMattingTemplate.LIZ.getValue()).booleanValue() && (!creationData.fromDraft() || !I(creationData))) {
            return false;
        }
        return true;
    }

    public static final boolean LJIILL(CreationData creationData) {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorSocialText socialText;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (socialText = feature.getSocialText()) != null) {
            return Intrinsics.areEqual(socialText.getEnableSocialTextMode(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean LJIIZILJ(CreationData creationData) {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorSticker sticker;
        FeatureEditorTextSticker textSticker;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (sticker = feature.getSticker()) != null && (textSticker = sticker.getTextSticker()) != null) {
            return Intrinsics.areEqual(textSticker.getEnableMaskStyle(), Boolean.TRUE);
        }
        return false;
    }

    public static final boolean LJIJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if ((Intrinsics.areEqual("flashback", creationData.getEditReportModel().getEnterFrom()) || "self_share".equals(creationData.getEditReportModel().getShootWay()) || "flashback_album".equals(creationData.getEditReportModel().getShootEnterFrom())) && LLLLLLZ(creationData)) {
            return true;
        }
        return false;
    }

    public static final AICreationEditModel LJJIFFI(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            return editPageSlideEffectMobModel.getAiCreationEditModel();
        }
        return null;
    }

    public static final AigcInfoModel LJJIII(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getAigcInfoModel();
        }
        return null;
    }

    public static final AigcLivePhotoInfo LJJIIJ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null) {
            return aigcInfoModel.getAigcLivePhotoInfo();
        }
        return null;
    }

    public static final String LJJIIZ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        List<AigcMedia> aigcInputResource;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (aigcInputResource = aiCreationEditModel.getAigcInputResource()) == null || aigcInputResource.size() <= 1) {
            return "none";
        }
        return UGCMonitor.TYPE_PHOTO;
    }

    public static final List<SlideGenericTemplateModel> LJJIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(creationData.getEditorData().getPackData()), AFLambdaS362S0000000_9.get$arr$(353)), AFLambdaS375S0000000_18.get$arr$(53))));
    }

    public static final CreationDataBusinessType LJJIJL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getEditorData().isSlides() || (k0(creationData) && LLLLIL(creationData))) {
            return CreationDataBusinessType.SLIDES;
        }
        if (creationData.getEditorData().getPackData().size() == 1 && !LLZZZZ(creationData)) {
            return CreationDataBusinessType.SINGLE_VIDEO;
        }
        return CreationDataBusinessType.IMAGE_GROUP;
    }

    public static final String LJJIJLIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (O(creationData)) {
            if (LIZJ(creationData)) {
                return "shoot";
            }
            return "upload";
        }
        if (creationData.getEditReportModel() != null) {
            String contentSource = creationData.getEditReportModel().getContentSource();
            if (contentSource == null) {
                return "";
            }
            return contentSource;
        }
        if (!y(creationData)) {
            return "shoot";
        }
        return "upload";
    }

    public static final String LJJIZ(CreationData creationData) {
        String customLayout;
        int currentIndex;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (shareToStoryModel != null) {
            customLayout = shareToStoryModel.getCustomLayout();
        } else {
            customLayout = null;
        }
        ShareToStoryModel shareToStoryModel2 = creationData.getShareToStoryModel();
        if (shareToStoryModel2 != null) {
            currentIndex = shareToStoryModel2.getCurrentIndex();
        } else {
            currentIndex = 0;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONArray(customLayout).optJSONObject(currentIndex);
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "gcucuslay", "java/lang/Exception", ProfileManager.VERSION);
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static final int LJJJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String strLJJIZ = LJJIZ(creationData);
        int length = 0;
        if (TextUtils.isEmpty(strLJJIZ)) {
            return 0;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(strLJJIZ).optJSONObject("component").optJSONArray("image");
            if (jSONArrayOptJSONArray == null) {
                return 0;
            }
            length = jSONArrayOptJSONArray.length();
            return length;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "gcucuslayimsi", "java/lang/Exception", ProfileManager.VERSION);
            return length;
        }
    }

    public static final String LJJJJ(CreationData creationData) {
        String description;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ThirdMetaData metadata = creationData.getThirdPartyShare().getMetadata();
        if (metadata != null) {
            description = metadata.getDescription();
        } else {
            description = null;
        }
        if (!TextUtils.isEmpty(description)) {
            ThirdMetaData metadata2 = creationData.getThirdPartyShare().getMetadata();
            if (metadata2 == null) {
                return null;
            }
            return metadata2.getDescription();
        }
        return creationData.getShareModel().getSourceInfo();
    }

    public static final String LJJJJZ(CreationData creationData) {
        TimeSpeedModelExtension timeSpeedModelExtension;
        StickerInfo stickerInfo;
        String effectUGCId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String str = C422610Gau.LIZ;
        if (str == null) {
            ArrayList<TimeSpeedModelExtension> arrayListLJJIJIIJIL = LJJIJIIJIL(creationData);
            if (arrayListLJJIJIIJIL == null || (timeSpeedModelExtension = (TimeSpeedModelExtension) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJIJIIJIL, 0)) == null || (stickerInfo = timeSpeedModelExtension.getStickerInfo()) == null || (effectUGCId = stickerInfo.getEffectUGCId()) == null) {
                return "";
            }
            return effectUGCId;
        }
        return str;
    }

    public static final String LJJJJZI(CreationData creationData) {
        TimeSpeedModelExtension timeSpeedModelExtension;
        StickerInfo stickerInfo;
        String effectUGCDataPath;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ArrayList<TimeSpeedModelExtension> arrayListLJJIJIIJIL = LJJIJIIJIL(creationData);
        if (arrayListLJJIJIIJIL == null || (timeSpeedModelExtension = (TimeSpeedModelExtension) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJIJIIJIL, 0)) == null || (stickerInfo = timeSpeedModelExtension.getStickerInfo()) == null || (effectUGCDataPath = stickerInfo.getEffectUGCDataPath()) == null) {
            return "";
        }
        return effectUGCDataPath;
    }

    public static final String LJJLI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        RecordInspireModel recordInspireModel = creationData.getRecordInspireModel();
        if (recordInspireModel == null || !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.AigcEffect.getType()), recordInspireModel.getMaterialType())) {
            return null;
        }
        return recordInspireModel.getMaterialId();
    }

    public static final String LJJLIIIIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        RecordInspireModel recordInspireModel = creationData.getRecordInspireModel();
        if (recordInspireModel == null || !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.Effect.getType()), recordInspireModel.getMaterialType())) {
            return null;
        }
        return recordInspireModel.getMaterialId();
    }

    public static final String LJJLIIIJLJLI(CreationData creationData) {
        String cutSameMvId;
        MvCreateVideoData mvCreateVideoData;
        String str;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        MvThemeCreationData mvThemeCreationData = creationData.getMvThemeCreationData();
        if (mvThemeCreationData != null && (mvCreateVideoData = mvThemeCreationData.getMvCreateVideoData()) != null && (str = mvCreateVideoData.mvId) != null && str.length() > 0) {
            return str;
        }
        CutSameEditData cutSameEditData = creationData.getCutSameEditData();
        if (cutSameEditData != null && (cutSameMvId = cutSameEditData.getCutSameMvId()) != null && cutSameMvId.length() > 0) {
            return cutSameMvId;
        }
        return "";
    }

    public static final MvMobModel LJJLIIIJLLLLLLLZ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
            return slideGenericTemplateModel.getMvMobModel();
        }
        return null;
    }

    public static final int LJJLJ(CreationData creationData) {
        InfiniClipOriginalData infiniClipOriginalData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null || (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList())) == null) {
            return 0;
        }
        return infiniClipOriginalData.getOriginBitrate();
    }

    public static final int LJJLJLI(CreationData creationData) {
        InfiniClipOriginalData infiniClipOriginalData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null || (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList())) == null) {
            return -1;
        }
        return infiniClipOriginalData.getOriginCodeId();
    }

    public static final String LJJZZIII(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String propId = creationData.getRecordPropModel().getPropId();
        if (Intrinsics.areEqual(propId, Constants.ACCEPT_TIME_SEPARATOR_SP) || Intrinsics.areEqual(propId, "0") || propId == null || propId.length() == 0) {
            return "";
        }
        return propId;
    }

    public static final SlideGenericTemplateModel LJLIIIL(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    public static final Effect LJLIIL(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            return editPageSlideEffectMobModel.getEffect();
        }
        return null;
    }

    public static final SmartVideoModel LJLILLLLZI(CreationData creationData) {
        SmartVideoModel smartVideoModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        MvThemeCreationData mvThemeCreationData = creationData.getMvThemeCreationData();
        if (mvThemeCreationData == null || (smartVideoModel = mvThemeCreationData.smartVideoModel()) == null) {
            return new SmartVideoModel(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
        }
        return smartVideoModel;
    }

    public static final boolean LJLLI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        for (Object obj : creationData.getEditorData().getPackData()) {
            if (InfiniPackDataReviewerExtKt.LJFF((InfiniPackData) obj)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static final boolean LJLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (((InfiniPackData) it.next()).getBrushData().getUseBrush() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJLZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJIIL((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (packData != null && (!(packData instanceof Collection) || !packData.isEmpty())) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditStateData editedData = ((InfiniPackData) it.next()).getEditedData();
                if (editedData != null && editedData.getHasEditedFromStage()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJZI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJIILLIIL((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LL(CreationData creationData) {
        String speakId;
        FlashMobInfoStruct flashMobInfoStruct;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InteractStickerStruct flashMobStickerStruct = creationData.getEditorData().getProjectStickerData().getFlashMobStickerStruct();
        if (flashMobStickerStruct != null && (flashMobInfoStruct = flashMobStickerStruct.flashMobInfo) != null) {
            speakId = flashMobInfoStruct.getSpeakId();
        } else {
            speakId = null;
        }
        return StringExtKt.isNotNullOrEmpty(speakId);
    }

    public static final boolean LLFII(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJIL((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLIFFJFJJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLIIIL(CreationData creationData) {
        String activityMobJson;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLZLLIL(creationData) || (activityMobJson = creationData.getEditReportModel().getActivityMobJson()) == null || !StringsKt__StringsKt.contains$default((CharSequence) activityMobJson, (CharSequence) "exchange_red_packet", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static final boolean LLIIIZ(CreationData creationData) {
        Boolean boolValueOf;
        MultiEditVideoRecordData multiEditVideoRecordData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!g(creationData)) {
            return false;
        }
        MultiEditVideoStatusRecordData multiEditVideoRecordData2 = creationData.getShootModel().getMultiEditVideoRecordData();
        if (multiEditVideoRecordData2 != null && (multiEditVideoRecordData = multiEditVideoRecordData2.curMultiEditVideoRecordData) != null) {
            boolValueOf = Boolean.valueOf(multiEditVideoRecordData.hasRetake);
        } else {
            boolValueOf = null;
        }
        return C759160TjT.LIZLLL(boolValueOf);
    }

    public static final boolean LLIIJLIL(CreationData creationData) {
        List<MediaModel> svSelectedMedia;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String svSelectedTemplate = LJLILLLLZI(creationData).getSvSelectedTemplate();
        if (svSelectedTemplate != null && svSelectedTemplate.length() != 0 && (svSelectedMedia = LJLILLLLZI(creationData).getSvSelectedMedia()) != null && !svSelectedMedia.isEmpty()) {
            return true;
        }
        return false;
    }

    public static final boolean LLIIL(CommerceModel commerceModel) {
        Intrinsics.checkNotNullParameter(commerceModel, "<this>");
        if (commerceModel.getStarAtlasOrderId() == 0 && TextUtils.isEmpty(commerceModel.getOuterStarAtlas()) && TextUtils.isEmpty(commerceModel.getStarAtlasExtra()) && !commerceModel.isStarAtlas() && TextUtils.isEmpty(commerceModel.getStarAtlasContent())) {
            return false;
        }
        return true;
    }

    public static final boolean LLIILII(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJIIJ((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLIILZL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<StickerItemModel> listP0 = p0(creationData);
        if (listP0.isEmpty()) {
            return false;
        }
        for (StickerItemModel stickerItemModel : listP0) {
            if (stickerItemModel != null && (stickerItemModel.isNormalTextSticker() || stickerItemModel.isTextTemplateSticker())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LLILII(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLZ(creationData)) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    if (InfiniPackDataReviewerExtKt.LJJIJIIJI((InfiniPackData) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLILIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLZ(creationData)) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    if (InfiniPackDataReviewerExtKt.LJJIJIL((InfiniPackData) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLILL(List<InfiniPackData> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJIJIL((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLILLIZIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLZ(creationData)) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    if (InfiniPackDataReviewerExtKt.LJJIJL((InfiniPackData) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLILLJJLI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJLJLI((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLILLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLJJI(creationData) && !LLJJIJIL(creationData) && !LLJJJ(creationData) && !LLJJ(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean LLILZ(CreationData creationData) {
        IExternalExperimentService experimentService;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin == null || (experimentService = iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService()) == null || !experimentService.LL() || !LJIL(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean LLILZLL(CreationData creationData) {
        BizData bizData;
        BizDataCompat bizDataCompat;
        Creation creation;
        DataConfig dataConfig;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Creation creation2 = creationData.getCreation();
        if (creation2 != null) {
            bizData = creation2.getBizData();
        } else {
            bizData = null;
        }
        if (bizData instanceof BizDataCompat) {
            bizDataCompat = (BizDataCompat) bizData;
        } else {
            bizDataCompat = null;
        }
        if ((bizDataCompat == null || !Intrinsics.areEqual(bizDataCompat.isImageTemplateSticker(), Boolean.TRUE)) && ((creation = creationData.getCreation()) == null || (dataConfig = creation.getDataConfig()) == null || dataConfig.getNoteConfig() == null)) {
            return false;
        }
        return true;
    }

    public static final boolean LLIZ(CreationData creationData) {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorSticker sticker;
        FeatureEditorStickerCommon stickerCommon;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig == null || (pageEditor = featureConfig.getPageEditor()) == null || (feature = pageEditor.getFeature()) == null || (sticker = feature.getSticker()) == null || (stickerCommon = sticker.getStickerCommon()) == null) {
            return false;
        }
        Integer initAttachTiming = stickerCommon.getInitAttachTiming();
        int value = StickerComponentInitAttachTiming.IMMEDIATE.getValue();
        if (initAttachTiming == null || initAttachTiming.intValue() != value) {
            return false;
        }
        return true;
    }

    public static final boolean LLJIJIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<String> listLJJII = LJJII(creationData);
        if (listLJJII == null) {
            return false;
        }
        if ((!creationData.getEditorData().isSingleVideo() && !creationData.getEditorData().isImageMode() && !creationData.getEditorData().isSlides()) || listLJJII.size() <= 1) {
            return false;
        }
        return true;
    }

    public static final boolean LLJILJIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<String> listLJJII = LJJII(creationData);
        if (listLJJII == null) {
            return false;
        }
        if ((!creationData.getEditorData().isSingleVideo() && !creationData.getEditorData().isImageMode() && !creationData.getEditorData().isSlides()) || listLJJII.size() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean LLJILJILJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLJJJ(creationData) || LLJJIJIL(creationData)) {
            if (LLLZIL(creationData) || LLLLLJIL(creationData)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LLJILLL(CreationData creationData) {
        String aigcGenerateResourceType;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            aigcGenerateResourceType = aiCreationEditModel.getAigcGenerateResourceType();
        } else {
            aigcGenerateResourceType = null;
        }
        return Intrinsics.areEqual(aigcGenerateResourceType, AigcMediaEnum.LivePhoto.getValue());
    }

    public static final boolean LLJJLIIIJLLLLLLLZ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
            return fusionToolsData.isAiProcessUgcFusion();
        }
        return false;
    }

    public static final boolean LLJZ(CreationData creationData) {
        CommentVideoModel commentVideoModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "cmt_upload") || ((commentVideoModel = creationData.getCommentVideoModel()) != null && commentVideoModel.getType() == 5)) {
            return true;
        }
        return false;
    }

    public static final boolean LLLIILIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLZLLIL(creationData)) {
            if (creationData.getShootModel().getShootMode() == 10 || creationData.getShootModel().getShootMode() == 11 || creationData.getShootModel().getShootMode() == 14) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LLLILZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLZLLIL(creationData)) {
            if (creationData.getShootModel().getShootMode() == 2 || creationData.getShootModel().getShootMode() == 26 || creationData.getShootModel().getShootMode() == 27) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LLLJIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLLLLZ(creationData)) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    if (((InfiniPackData) it.next()).getMode() == InfiniPackMode.SINGLE_VIDEO) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLLL(CreationData creationData) {
        EditInsertPropParam editInsertPropParam;
        String propId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLLLII(creationData) || (editInsertPropParam = creationData.getRecordPropModel().getEditInsertPropParam()) == null || (propId = editInsertPropParam.getPropId()) == null || !StringExtKt.isNotNullOrEmpty(propId)) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLIIIILLL(String str) {
        if (str == null) {
            return false;
        }
        if (!Intrinsics.areEqual(String.valueOf(InspirationMaterialType.Effect.getType()), str) && !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.AigcEffect.getType()), str)) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (RecordLivePhotoOptimize.LIZ()) {
            if (!C0TWZ.LIZJ(creationData.getLivePhotoModel()) && !c(creationData)) {
                return false;
            }
            return true;
        }
        return C0TWZ.LIZJ(creationData.getLivePhotoModel());
    }

    public static final boolean LLLLILI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        LivePhotoDraftModel livePhotoModel = creationData.getLivePhotoModel();
        if (livePhotoModel == null || !C0TWZ.LIZIZ(livePhotoModel)) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    if (InfiniPackDataReviewerExtKt.LJJJJLI((InfiniPackData) it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean LLLLJ(CreationData creationData) {
        InteractStickerTracksContext interactStickerContext;
        InfiniProjectStickerData projectStickerData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniProjectData editorData = creationData.getEditorData();
        if (editorData == null || (projectStickerData = editorData.getProjectStickerData()) == null || projectStickerData.getLiveTagStruct() == null) {
            MainBusinessContext mainBusinessContext = creationData.getMainBusinessContext();
            if (mainBusinessContext != null && (interactStickerContext = mainBusinessContext.getInteractStickerContext()) != null && interactStickerContext.getLiveTagStruct() != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean LLLLLIL(CreationData creationData) {
        List<String> insertEditPropIds;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        EditInsertPropParam editInsertPropParam = creationData.getRecordPropModel().getEditInsertPropParam();
        if (editInsertPropParam == null || (insertEditPropIds = editInsertPropParam.getInsertEditPropIds()) == null || !(!insertEditPropIds.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLLILLIL(CreationData creationData) {
        List<String> insertTemplateIds;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        EditInsertPropParam editInsertPropParam = creationData.getRecordPropModel().getEditInsertPropParam();
        if (editInsertPropParam == null || (insertTemplateIds = editInsertPropParam.getInsertTemplateIds()) == null || !(!insertTemplateIds.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLLJLJLL(CreationData creationData) {
        BizData bizData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Creation creation = creationData.getCreation();
        BizDataCompat bizDataCompat = null;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if (bizData instanceof BizDataCompat) {
            bizDataCompat = (BizDataCompat) bizData;
        }
        if (bizDataCompat == null || !bizDataCompat.isMultiPixelTemplateFollow()) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLLL(CreationData creationData) {
        InfiniPackMode mode;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getEditorData().isSingleVideo()) {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData != null) {
                mode = infiniPackData.getMode();
            } else {
                mode = null;
            }
            if (mode == InfiniPackMode.MULTI) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LLLLLLLZIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (C760300TlJ.LIZIZ((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLLLZIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if ((LLLLZLLIL(creationData) || LLLZ(creationData)) && CreateEnableLimitMaxImagesCount.INSTANCE.open()) {
            if (creationData.fromDraft()) {
                if (creationData.fromDraft() && !creationData.getEditContextModel().getPackCountExceedLimit()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final boolean LLLLZLLIL(CreationData creationData) {
        if (creationData == null) {
            return false;
        }
        if (creationData.fromDraft()) {
            NoteEditModel noteEditModel = creationData.getNoteEditModel();
            if (noteEditModel == null || !Intrinsics.areEqual(noteEditModel.getSkipEditToPublish(), Boolean.TRUE) || !CreateImageAlbumNoteStyle.LIZ()) {
                return false;
            }
            return true;
        }
        NoteEditModel noteEditModel2 = creationData.getNoteEditModel();
        if (noteEditModel2 == null) {
            return false;
        }
        return Intrinsics.areEqual(noteEditModel2.getSkipEditToPublish(), Boolean.TRUE);
    }

    public static final boolean LLLZ(CreationData creationData) {
        if (creationData == null) {
            return false;
        }
        if (creationData.fromDraft()) {
            NoteEditModel noteEditModel = creationData.getNoteEditModel();
            if (noteEditModel == null || !Intrinsics.areEqual(noteEditModel.getStartToEdit(), Boolean.TRUE) || !((Boolean) CreateImageAlbumNoteToEditStyle.LIZ.getValue()).booleanValue()) {
                return false;
            }
            return true;
        }
        NoteEditModel noteEditModel2 = creationData.getNoteEditModel();
        if (noteEditModel2 == null) {
            return false;
        }
        return Intrinsics.areEqual(noteEditModel2.getStartToEdit(), Boolean.TRUE);
    }

    public static final boolean LLLZL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        EditOriginTextModel originTextModel = creationData.getOriginTextModel();
        if (originTextModel != null && originTextModel.isOriginText()) {
            return true;
        }
        EditOriginTextModel originTextModel2 = creationData.getOriginTextModel();
        if (originTextModel2 != null && Intrinsics.areEqual(originTextModel2.isAiText(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    public static final boolean LLLZLZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLIL(creationData) && !LLZZZIL(creationData) && !a(creationData)) {
            return true;
        }
        if (LLLILZ(creationData) && !LLZZZIL(creationData) && !a(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean LLLZZ(CreationData creationData) {
        RedPacketInfo redPacketInfo;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!y0(creationData) || !ArraysKt___ArraysKt.contains(RedPacketSettings.LIZ().getActivityTypes(), creationData.getEditContextModel().getActivityVideoType()) || creationData.getRedPacketModel().getRedPacketInfo() == null || (redPacketInfo = creationData.getRedPacketModel().getRedPacketInfo()) == null || !redPacketInfo.isCouponRp()) {
            return false;
        }
        return true;
    }

    public static final boolean LLZ(CreationData creationData) {
        MultiEditVideoStatusRecordData multiEditVideoRecordData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!g(creationData) || (multiEditVideoRecordData = creationData.getShootModel().getMultiEditVideoRecordData()) == null || multiEditVideoRecordData.restoreMultiEditVideoRecordData == null) {
            return false;
        }
        MultiEditVideoStatusRecordData multiEditVideoRecordData2 = creationData.getShootModel().getMultiEditVideoRecordData();
        Intrinsics.checkNotNull(multiEditVideoRecordData2);
        if (!multiEditVideoRecordData2.isMultiEditRetake()) {
            return false;
        }
        return true;
    }

    public static final boolean LLZIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        EditScanModel editScanModel = creationData.getScanModel().getEditScanModel();
        if (TextUtils.isEmpty(editScanModel.getScanId())) {
            if (editScanModel.getScanCrops() != null) {
                List<ScanResultCrop> scanCrops = editScanModel.getScanCrops();
                Intrinsics.checkNotNull(scanCrops);
                if (!scanCrops.isEmpty()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static final boolean LLZILL(CreationData creationData) {
        if (creationData == null) {
            return false;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniVideoTransNoteData videoTransNoteData = ((InfiniPackData) it.next()).getVideoTransNoteData();
                if (videoTransNoteData != null && videoTransNoteData.getSelectFrameMethod() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLZL(CreationData creationData) {
        if (creationData == null) {
            return false;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniVideoTransNoteData videoTransNoteData = ((InfiniPackData) it.next()).getVideoTransNoteData();
                if (videoTransNoteData != null && videoTransNoteData.getSelectFrameMethod() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLZZ(CreationData creationData) {
        String couponId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        RedPacketModel redPacketModel = creationData.getRedPacketModel();
        if (redPacketModel == null || redPacketModel.getRedPacketInfo() == null || !LLZZJLIL(creationData)) {
            return false;
        }
        RedPacketInfo redPacketInfo = redPacketModel.getRedPacketInfo();
        String redPacketId = null;
        if (redPacketInfo != null) {
            couponId = redPacketInfo.getCouponId();
        } else {
            couponId = null;
        }
        if (TextUtils.isEmpty(couponId)) {
            RedPacketInfo redPacketInfo2 = redPacketModel.getRedPacketInfo();
            if (redPacketInfo2 != null) {
                redPacketId = redPacketInfo2.getRedPacketId();
            }
            if (TextUtils.isEmpty(redPacketId)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LLZZJLIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        RedPacketModel redPacketModel = creationData.getRedPacketModel();
        if (redPacketModel == null || redPacketModel.getRedPacketInfo() == null) {
            return false;
        }
        RedPacketInfo redPacketInfo = redPacketModel.getRedPacketInfo();
        Intrinsics.checkNotNull(redPacketInfo);
        if (!redPacketInfo.isSimpleRp()) {
            return false;
        }
        return true;
    }

    public static final boolean M(Creation creation) {
        OneClickFilmConfig oneClickFilmConfig;
        Intrinsics.checkNotNullParameter(creation, "<this>");
        DataConfig dataConfig = creation.getDataConfig();
        boolean z = false;
        if (dataConfig == null || (oneClickFilmConfig = dataConfig.getOneClickFilmConfig()) == null) {
            return false;
        }
        List<String> musicIdList = oneClickFilmConfig.getMusicIdList();
        if (musicIdList == null || musicIdList.isEmpty()) {
            z = true;
        }
        return !z;
    }

    public static final boolean P(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        AigcAsyncTemplateInfo aigcAsyncTemplateInfo;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            AigcInfoModel aigcInfoModel = editPageEffectData.getAigcInfoModel();
            String templateId = null;
            if (aigcInfoModel != null && (aigcAsyncTemplateInfo = aigcInfoModel.getAigcAsyncTemplateInfo()) != null) {
                templateId = aigcAsyncTemplateInfo.getTemplateId();
            }
            return StringExtKt.isNotNullOrEmpty(templateId);
        }
        return false;
    }

    public static final boolean a(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if ((creationData.getEditorData().isSingleImageAsVideo() || LJIJJ(creationData)) && !LLLLJI(creationData) && !LLLZL(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean e(CreationData creationData) {
        InfiniPackData infiniPackData;
        List<InfiniClipOriginalData> originDataList;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLZZLLIL(creationData) || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) == null || (originDataList = infiniPackData.getOriginDataList()) == null || originDataList.size() != 1) {
            return false;
        }
        return true;
    }

    public static final void g0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getInfiniPerformanceMonitorModel() == null) {
            creationData.setInfiniPerformanceMonitorModel(new InfiniPerformanceMonitorModel("", "", "", false));
        }
        InfiniPerformanceMonitorModel infiniPerformanceMonitorModel = creationData.getInfiniPerformanceMonitorModel();
        if (infiniPerformanceMonitorModel != null) {
            infiniPerformanceMonitorModel.setFromSystemRebuild(true);
        }
    }

    public static final boolean i(CreationData creationData) {
        SkipEditModel skipEditModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLJLILLLLZIIL(creationData) || LLLLZLLIL(creationData)) {
            return true;
        }
        if (creationData.realFromDraft() || (skipEditModel = creationData.getSkipEditModel()) == null) {
            return false;
        }
        return skipEditModel.getSkipEditToPublish();
    }

    public static final boolean n(CreationData creationData) {
        String originResourcePath;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniProjectData editorData = creationData.getEditorData();
        if (editorData != null && (packData = editorData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null) {
            originResourcePath = infiniClipOriginalData.getOriginResourcePath();
        } else {
            originResourcePath = null;
        }
        return NetworkUtils.LIZJ(originResourcePath);
    }

    public static final boolean o0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getSafeData().getNeedUploadAudioFrame()) {
            return true;
        }
        for (Object obj : creationData.getEditorData().getPackData()) {
            if (C732740Shx.LJFF(creationData, (InfiniPackData) obj)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static final List<StickerItemModel> p0(CreationData creationData) {
        List<StickerItemModel> listEmptyList;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
            if (infoStickerModel == null || (listEmptyList = infoStickerModel.stickers) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, listEmptyList);
        }
        return arrayList;
    }

    public static final List<String> q0(CreationData creationData) {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorSticker sticker;
        FeatureEditorTextSticker textSticker;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (sticker = feature.getSticker()) != null && (textSticker = sticker.getTextSticker()) != null) {
            return textSticker.getTextStickerPanelItems();
        }
        return null;
    }

    public static final boolean s0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!TextUtils.isEmpty(creationData.getEditDuetModel().getDuetVideoPath()) && !TextUtils.isEmpty(creationData.getEditDuetModel().getDuetAudioPath())) {
            return true;
        }
        return false;
    }

    public static final boolean t(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!creationData.fromDraft() || creationData.getEditorData().getSaveDraftFromHitSlidesBigCoverAb()) {
            if (PublishSlidesNewPreviewStyleExperiment.getValue() || creationData.getEditorData().getSaveDraftFromHitSlidesBigCoverAb()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean t0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!v0(creationData) && !u0(creationData) && !w0(creationData)) {
            if (creationData.fromDraft() && LJLZ(creationData)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean u0(CreationData creationData) {
        PixelPlasticModel pixelPlasticModel;
        PixelPlasticContextModel contextModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!((Boolean) EnableMultiMaterialMusicBeatTemplateFollowMusic.LIZ.getValue()).booleanValue() || !LLLLLLIL(creationData, null) || (pixelPlasticModel = creationData.getPixelPlasticModel()) == null || (contextModel = pixelPlasticModel.getContextModel()) == null || contextModel.isDynamicTemplate() != 1) {
            return false;
        }
        return true;
    }

    public static final boolean v(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!r0(creationData, false) || LLLJ(creationData)) {
            return false;
        }
        if (LJLILLLLZI(creationData).getSmartVideoType() != 2 && LJLILLLLZI(creationData).getSmartVideoType() != 3) {
            return false;
        }
        return true;
    }

    public static final boolean v0(CreationData creationData) {
        PixelPlasticModel pixelPlasticModel;
        PixelPlasticContextModel contextModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getPixelPlasticModel() != null && (pixelPlasticModel = creationData.getPixelPlasticModel()) != null && (contextModel = pixelPlasticModel.getContextModel()) != null && contextModel.isDynamicTemplate() == 1) {
            return true;
        }
        return false;
    }

    public static final boolean w0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!((Boolean) EnableMultiMaterialMusicBeatTemplate.LIZ.getValue()).booleanValue() || creationData.getPixelPlasticModel() != null || !MixMaterialEditOneClickFilm.LIZ(creationData) || Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "self_share")) {
            return false;
        }
        return true;
    }

    public static final InterfaceC744940T3x D0(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof VideoPublishEditModel) {
            return C2268221DjV.LIZ().LJIIJJI().LIZIZ((BaseShortVideoContext) obj, null);
        }
        if (obj instanceof CreationData) {
            return C2268221DjV.LIZ().LJIIJJI().LIZIZ(null, (CreationData) obj);
        }
        if (obj instanceof CreationDataPublishData) {
            return C2268221DjV.LIZ().LJIIJJI().LIZIZ(null, ((CreationDataPublishData) obj).getCreationData());
        }
        if (!(obj instanceof EditModelPublishData)) {
            return null;
        }
        return C2268221DjV.LIZ().LJIIJJI().LIZIZ(((EditModelPublishData) obj).getEditModel(), null);
    }

    public static final boolean E(CreationData creationData) {
        NoteEditModel noteEditModel;
        if (creationData == null) {
            return false;
        }
        if (creationData.fromDraft() || (noteEditModel = creationData.getNoteEditModel()) == null || !Intrinsics.areEqual(noteEditModel.getStartToEdit(), Boolean.TRUE)) {
            LLLLZLLLI(creationData);
        }
        NoteEditModel noteEditModel2 = creationData.getNoteEditModel();
        if (noteEditModel2 == null || !Intrinsics.areEqual(noteEditModel2.getFirstPreCropState(), Boolean.TRUE)) {
            return false;
        }
        NoteEditModel noteEditModel3 = creationData.getNoteEditModel();
        if ((noteEditModel3 == null || !Intrinsics.areEqual(noteEditModel3.getStartToEdit(), Boolean.TRUE) || !creationData.fromDraft()) && !LLLLZLLLI(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean I(CreationData creationData) {
        GenericTemplateSubType templateSubType;
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                    templateSubType = slideGenericTemplateModel.getTemplateSubType();
                } else {
                    templateSubType = null;
                }
                if (templateSubType == GenericTemplateSubType.AiMatting) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean I0(CreationData creationData) {
        List<InfiniClipOriginalData> originDataList;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (!(originDataList instanceof Collection) || !originDataList.isEmpty())) {
            Iterator<T> it = originDataList.iterator();
            while (it.hasNext()) {
                if (((InfiniClipOriginalData) it.next()).getUseTakePhotoHD()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean J0(CreationData creationData) {
        DynamicTemplateInfo dynamicTemplateInfo;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            for (InfiniPackData infiniPackData : packData) {
                if (!InfiniPackDataReviewerExtKt.LJIIL(infiniPackData)) {
                    InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                    if (editPageEffectData != null && (dynamicTemplateInfo = editPageEffectData.getDynamicTemplateInfo()) != null && dynamicTemplateInfo.isUsingDynamicTemplate()) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean L(CreationData creationData) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        MvMobModel mvMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (mvMobModel = slideGenericTemplateModel.getMvMobModel()) != null && mvMobModel.isMultiWithVideoFilming()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZIZ(CreationData creationData) {
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        AlbumAutoFilmCCGModel albumAutoFilmModel;
        List<CKGenericTemplateModel> data;
        InfiniAlbumAutoFilmData albumAutoFilmData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniAlbumAutoFilmData albumAutoFilmData2 = creationData.getAlbumAutoFilmData();
        if ((albumAutoFilmData2 == null || (data = albumAutoFilmData2.getData()) == null || !(!data.isEmpty()) || ((albumAutoFilmData = creationData.getAlbumAutoFilmData()) != null && albumAutoFilmData.isFromMemorise())) && (!creationData.fromDraft() || creationData.getEditorData().getPackData().size() != 1 || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0)) == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (albumAutoFilmModel = editPageEffectData.getAlbumAutoFilmModel()) == null || !albumAutoFilmModel.isAlbumAutoFilm())) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                List<InfiniClipOriginalData> originDataList = ((InfiniPackData) it.next()).getOriginDataList();
                if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                    Iterator<T> it2 = originDataList.iterator();
                    while (it2.hasNext()) {
                        if (((InfiniClipOriginalData) it2.next()).getFrom() != InfiniResourceFrom.SHOOT) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static final boolean LIZLLL(CreationData creationData) {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorUnifyTrimCrop unifyTrimCrop;
        Boolean canAddResources;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        CreationModel creationModel = creationData.getEditReportModel().getCreationModel();
        if (creationModel != null && Intrinsics.areEqual(creationModel.getDisableResourceAdd(), Boolean.TRUE)) {
            return false;
        }
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (unifyTrimCrop = feature.getUnifyTrimCrop()) != null && (canAddResources = unifyTrimCrop.getCanAddResources()) != null) {
            return canAddResources.booleanValue();
        }
        return true;
    }

    public static final boolean LJ(CreationData creationData) {
        boolean z;
        BizDataSchemaCompat bizDataSchemaCompat;
        YuandanBizData yuanDanConfig;
        Map<String, String> createAwemeParams;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String[] strArr = GeneralPostBanOneClickFilmEntrance.LIZ;
        String strLJJJLZIJ = LJJJLZIJ(creationData);
        if (strLJJJLZIJ != null && strLJJJLZIJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        BizData bizData = null;
        if (z) {
            CreationModel creationModel = creationData.getEditReportModel().getCreationModel();
            if (creationModel != null && (createAwemeParams = creationModel.getCreateAwemeParams()) != null) {
                strLJJJLZIJ = createAwemeParams.get("general_post_theme_id");
            } else {
                strLJJJLZIJ = null;
            }
        }
        if (ArraysKt___ArraysKt.contains((String[]) GeneralPostBanOneClickFilmEntrance.LIZIZ.getValue(), strLJJJLZIJ)) {
            return false;
        }
        Creation creation = creationData.getCreation();
        if (creation != null) {
            bizData = creation.getBizData();
        }
        if (!(bizData instanceof BizDataSchemaCompat) || (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) == null || (yuanDanConfig = bizDataSchemaCompat.getYuanDanConfig()) == null || !Intrinsics.areEqual(yuanDanConfig.getDisableEditTemplate(), Boolean.TRUE)) {
            CreationModel creationModel2 = creationData.getEditReportModel().getCreationModel();
            if (creationModel2 == null || creationModel2.getMemoryType() == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIILLIIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLILZIL(creationData)) {
            if (!F0(creationData) && LLZZLLIL(creationData) && !j(creationData) && !LLLLLZIL(creationData)) {
                return true;
            }
            return false;
        }
        if ((!LLLJ(creationData) || LLZZZIL(creationData)) && !j(creationData) && !LLLLLZIL(creationData)) {
            return true;
        }
        return false;
    }

    public static final Pair<String, String> LJIJ(CreationData creationData) {
        String editFilterLabel;
        String editFilterId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String curFilterIds = creationData.getShootModel().getDraftShootModel().getCurFilterIds();
        String curFilerLabels = creationData.getShootModel().getDraftShootModel().getCurFilerLabels();
        for (InfiniPackData infiniPackData : creationData.getEditorData().getPackData()) {
            FilterModel filterModel = infiniPackData.getFilterModel();
            if (filterModel != null && (editFilterId = filterModel.getEditFilterId()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(curFilterIds);
                sb.append(',');
                sb.append(editFilterId);
                curFilterIds = StringBuilderCache.release(sb);
            }
            FilterModel filterModel2 = infiniPackData.getFilterModel();
            if (filterModel2 != null && (editFilterLabel = filterModel2.getEditFilterLabel()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(curFilerLabels);
                sb2.append(',');
                sb2.append(editFilterLabel);
                curFilerLabels = StringBuilderCache.release(sb2);
            }
        }
        return TuplesKt.to(curFilterIds, curFilerLabels);
    }

    public static final boolean LJIJJLI(CreationData creationData) {
        BizData bizData;
        ComposerPassData composerPassData;
        InfiniIMShareModel infiniIMShareModel;
        BizData bizData2;
        IExternalExperimentService experimentService;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Creation creation = creationData.getCreation();
        String shootWay = null;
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
        if (composerPassData instanceof InfiniIMShareModel) {
            infiniIMShareModel = (InfiniIMShareModel) composerPassData;
        } else {
            infiniIMShareModel = null;
        }
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin == null || (experimentService = iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService()) == null || !experimentService.LLFFF()) {
            Creation creation2 = creationData.getCreation();
            if (creation2 != null && (bizData2 = creation2.getBizData()) != null) {
                shootWay = bizData2.getShootWay();
            }
            if (LJJ(shootWay) && infiniIMShareModel != null && infiniIMShareModel.isAigcEffect()) {
                return true;
            }
        }
        return false;
    }

    public static final List<String> LJJII(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        List<String> rawMediaList;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (rawMediaList = aiCreationEditModel.getRawMediaList()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : rawMediaList) {
                if (FileUtils.LIZJ((String) obj)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static final List<String> LJJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String strLJJIZ = LJJIZ(creationData);
        if (TextUtils.isEmpty(strLJJIZ)) {
            return null;
        }
        try {
            String strOptString = new JSONObject(strLJJIZ).optString("stickerText");
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(strOptString)) {
                arrayList.add(strOptString);
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(strLJJIZ).optJSONObject("component").optJSONArray("text");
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "gcucuslayte", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final String LJJJIL(CreationData creationData) {
        String customStickerEntrance;
        String customStickerEntrance2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator<StickerItemModel> it = p0(creationData).iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            StickerItemModel next = it.next();
            StickerMobParams stickerMobParams = next.stickerMobParams;
            if (stickerMobParams != null) {
                customStickerEntrance = stickerMobParams.getCustomStickerEntrance();
            } else {
                customStickerEntrance = null;
            }
            if (!TextUtils.isEmpty(customStickerEntrance)) {
                StickerMobParams stickerMobParams2 = next.stickerMobParams;
                if (stickerMobParams2 != null && (customStickerEntrance2 = stickerMobParams2.getCustomStickerEntrance()) != null) {
                    str = customStickerEntrance2;
                }
                sb.append(str);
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final DynamicLayout LJJJJIZL(CreationData creationData) {
        String dynamicLayout;
        String dynamicLayout2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        DynamicLayout dynamicLayout3 = null;
        try {
            ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
            if (shareToStoryModel == null || (dynamicLayout = shareToStoryModel.getDynamicLayout()) == null || !StringExtKt.isNotNullOrEmpty(dynamicLayout)) {
                return null;
            }
            ShareToStoryModel shareToStoryModel2 = creationData.getShareToStoryModel();
            if (shareToStoryModel2 != null) {
                dynamicLayout2 = shareToStoryModel2.getDynamicLayout();
            } else {
                dynamicLayout2 = null;
            }
            dynamicLayout3 = SerializerUtilKt.toDynamicLayout(new JSONArray(dynamicLayout2).get(0).toString());
            return dynamicLayout3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "gdylay", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                dynamicLayout3 = objCreateFailure;
            }
            return dynamicLayout3;
        }
    }

    public static final String LJJLIIIJJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (InfiniPackData infiniPackData : creationData.getEditorData().getPackData()) {
            if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData)) {
                i3++;
            } else {
                Iterator<T> it = infiniPackData.getOriginDataList().iterator();
                while (it.hasNext()) {
                    if (C417780GJp.LIZ[((InfiniClipOriginalData) it.next()).getType().ordinal()] == 1) {
                        i++;
                    } else {
                        i2++;
                    }
                }
            }
        }
        return C677710QbO.LIZ(i, i2, i3);
    }

    public static final String LJJLIIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        LivePhotoDraftModel livePhotoModel = creationData.getLivePhotoModel();
        if ((livePhotoModel != null && C0TWZ.LIZJ(livePhotoModel)) || c(creationData)) {
            return "live_photo";
        }
        if (S(creationData)) {
            return "single_image";
        }
        if (f(creationData)) {
            return "single_video";
        }
        if (creationData.getEditorData().originDataTypeIsMultiPhoto()) {
            return "multi_photo";
        }
        if (h(creationData)) {
            return "multi_materials";
        }
        return "other";
    }

    public static final List<TextStickerTextWrap> LJLJJLL(CreationData creationData) {
        Object objFromJson;
        boolean z;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<StickerItemModel> listP0 = p0(creationData);
        ArrayList arrayList = new ArrayList();
        for (StickerItemModel stickerItemModel : listP0) {
            if (stickerItemModel.type == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                arrayList.add(stickerItemModel);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                objFromJson = CukaieManifest.LJ().fromJson(((StickerItemModel) it.next()).extra, TextStickerData.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "gtestitewrali", "java/lang/Throwable", ProfileManager.VERSION);
                objFromJson = null;
            }
            if (objFromJson != null) {
                arrayList2.add(objFromJson);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((TextStickerData) it2.next()).getTextWrapList());
        }
        return arrayList3;
    }

    public static final String LJLJLLL(CreationData creationData) {
        InfiniClipOriginalData infiniClipOriginalData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null || (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) infiniPackData.getOriginDataList())) == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(infiniClipOriginalData.getOriginWidth());
        sb.append('*');
        sb.append(infiniClipOriginalData.getOriginHeight());
        return StringBuilderCache.release(sb);
    }

    public static final androidx.core.util.Pair<String, String> LJLL(CreationData creationData) {
        Object next;
        List<InteractStickerStruct> listEmptyList;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InteractStickerStruct> allProjectStickerStruct = creationData.getEditorData().getProjectStickerData().getAllProjectStickerStruct();
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            InteractStickerData interactStickerData = ((InfiniPackData) it.next()).getStickerData().getInteractStickerData();
            if (interactStickerData == null || (listEmptyList = interactStickerData.getPluginStickerStructs()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, listEmptyList);
        }
        Iterator it2 = CollectionsKt___CollectionsKt.plus((Collection) allProjectStickerStruct, (Iterable) arrayList).iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((InteractStickerStruct) next).getVoteStruct() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) next;
        if (interactStickerStruct == null) {
            return new androidx.core.util.Pair<>("", "");
        }
        androidx.core.util.Pair<String, String> pairLJIILLIIL = C0TMS.LJIILLIIL(interactStickerStruct);
        Intrinsics.checkNotNullExpressionValue(pairLJIILLIIL, "getVoteStickerIds(...)");
        return pairLJIILLIIL;
    }

    public static final boolean LJLLILLLL(CreationData creationData) {
        Object next;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
        } while (!C760300TlJ.LJ((InfiniPackData) next));
        if (next != null) {
            return true;
        }
        Iterator<T> it2 = creationData.getEditorData().getPackData().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (C760300TlJ.LIZJ((InfiniPackData) next2)) {
                if (next2 != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJLLJ(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        Effect postProcessEffect;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (ugcLoraData = aiCreationEditModel.getUgcLoraData()) == null || (postProcessEffect = ugcLoraData.getPostProcessEffect()) == null || C699860RQn.LJ(0, postProcessEffect.getSdk_extra(), "AIGCVideoDuration") <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LLD(CreationData creationData) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate() && slideGenericTemplateModel.getScene() == GenericTemplateScene.MultiToOne.getIndex()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLF(CreationData creationData) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (y(creationData) && g(creationData)) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                for (InfiniPackData infiniPackData : packData) {
                    InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                    if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getScene() == GenericTemplateScene.Single.getIndex() && InfiniPackDataReviewerExtKt.LJJIIJ(infiniPackData)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLFF(CreationData creationData) {
        List<InteractStickerStruct> pluginStickerStructs;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InteractStickerData interactStickerData = ((InfiniPackData) it.next()).getStickerData().getInteractStickerData();
                if (interactStickerData != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null && (!(pluginStickerStructs instanceof Collection) || !pluginStickerStructs.isEmpty())) {
                    Iterator<T> it2 = pluginStickerStructs.iterator();
                    while (it2.hasNext()) {
                        if (((InteractStickerStruct) it2.next()).getType() == 14) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLFFF(CreationData creationData) {
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLFII(creationData)) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
                    if (infoStickerModel != null && (list = infoStickerModel.stickers) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((StickerItemModel) it2.next()).isImageSticker()) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLFZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!creationData.getEditorData().getProjectStickerData().getAllProjectStickerStruct().isEmpty()) {
            return true;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJ((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLII(CreationData creationData) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate() && slideGenericTemplateModel.getScene() == GenericTemplateScene.Follow.getIndex()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0049 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LLIIIILZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r1 = p0(r5)
            r0 = 42
            kotlin.jvm.internal.AFLambdaS373S0000000_17 r4 = kotlin.jvm.internal.AFLambdaS373S0000000_17.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS373S0000000_17 r4 = (kotlin.jvm.internal.AFLambdaS373S0000000_17) r4
            boolean r0 = r1.isEmpty()
            r3 = 1
            if (r0 != 0) goto L43
            java.util.Iterator r2 = r1.iterator()
        L1c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.editSticker.model.StickerItemModel r1 = (com.ss.android.ugc.aweme.editSticker.model.StickerItemModel) r1
            if (r1 == 0) goto L1c
            boolean r0 = r1.isTextSticker()
            if (r0 == 0) goto L36
            boolean r0 = r1.isTextTemplateSticker()
            if (r0 != 0) goto L1c
        L36:
            java.lang.Object r0 = r4.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1c
        L42:
            return r3
        L43:
            boolean r0 = LL(r5)
            if (r0 != 0) goto L42
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLIIIILZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    public static final boolean LLIIIJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                List<InfiniClipOriginalData> originDataList = ((InfiniPackData) it.next()).getOriginDataList();
                if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                    Iterator<T> it2 = originDataList.iterator();
                    while (it2.hasNext()) {
                        if (((InfiniClipOriginalData) it2.next()).isRecordMp4()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLIIJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<StickerItemModel> listP0 = p0(creationData);
        AFLambdaS373S0000000_17 aFLambdaS373S0000000_17 = AFLambdaS373S0000000_17.get$arr$(43);
        if (listP0.isEmpty()) {
            return false;
        }
        for (StickerItemModel stickerItemModel : listP0) {
            if (stickerItemModel != null && (!stickerItemModel.isTextSticker() || !stickerItemModel.isTextTemplateSticker())) {
                if (((Boolean) aFLambdaS373S0000000_17.invoke(stickerItemModel)).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLIIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String strLJJJJ = LJJJJ(creationData);
        if (TextUtils.isEmpty(strLJJJJ)) {
            return false;
        }
        Intrinsics.checkNotNull(strLJJJJ);
        if (!TextUtils.isEmpty(strLJJJJ)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strLJJJJ).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("stickerId");
                    if (TextUtils.isEmpty(strOptString) || TextUtils.equals(strOptString, "0")) {
                        return false;
                    }
                    return true;
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "hathipar11tem7uppro5j", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static final boolean LLIL(List<InfiniPackData> list) {
        IMetadataCacheManager$TemplateInfo iMetadataCacheManager$TemplateInfoLJFF;
        String id;
        IMetadataCacheManager$TemplateInfo iMetadataCacheManager$TemplateInfoLJFF2;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<InfiniClipOriginalData> originDataList = ((InfiniPackData) it.next()).getOriginDataList();
                if (!(originDataList instanceof Collection) || !originDataList.isEmpty()) {
                    Iterator<T> it2 = originDataList.iterator();
                    while (it2.hasNext()) {
                        C749630TLy c749630TLyLIZIZ = C2268221DjV.LIZ().LJLLILLLL().LIZIZ(((InfiniClipOriginalData) it2.next()).getOriginResourcePath());
                        if (c749630TLyLIZIZ != null && (iMetadataCacheManager$TemplateInfoLJFF = c749630TLyLIZIZ.LJFF()) != null && (id = iMetadataCacheManager$TemplateInfoLJFF.getId()) != null && !StringsKt__StringsKt.isBlank(id) && (iMetadataCacheManager$TemplateInfoLJFF2 = c749630TLyLIZIZ.LJFF()) != null && iMetadataCacheManager$TemplateInfoLJFF2.getType() > 0) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLIZLLLIL(CreationData creationData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && editPageSlideEffectMobModel.isAICreationProp()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLJ(CreationData creationData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        List<String> customizedKeywords;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (customizedKeywords = editPageSlideEffectMobModel.getCustomizedKeywords()) != null && !customizedKeywords.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLJI(CreationData creationData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && editPageSlideEffectMobModel.isAICreationForSave()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLJJI(CreationData creationData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        try {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if ((packData instanceof Collection) && packData.isEmpty()) {
                return false;
            }
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && editPageSlideEffectMobModel.isAICreationProp()) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "isaicrewcat1", "java/lang/NullPointerException", ProfileManager.VERSION);
            return false;
        } catch (ConcurrentModificationException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.inf.cre1", "isaicrewcat1", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
            return false;
        }
    }

    public static final boolean LLJJIII(CreationData creationData) {
        String aigcType;
        List<RecordSegmentStickerModel> segmentStickerModels;
        RecordSegmentStickerModel recordSegmentStickerModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        RecordStickerModel recordStickerModel = creationData.getRecordPropModel().getRecordStickerModel();
        if (recordStickerModel != null && (segmentStickerModels = recordStickerModel.getSegmentStickerModels()) != null && (recordSegmentStickerModel = (RecordSegmentStickerModel) CollectionsKt___CollectionsKt.lastOrNull((List) segmentStickerModels)) != null) {
            aigcType = recordSegmentStickerModel.getAigcType();
        } else {
            aigcType = null;
        }
        if ((Intrinsics.areEqual(creationData.getEditorData().getEnterFrom(), "ai_dance_queue") || ((AigcRefactorMultiModeEnable.LIZ() && Intrinsics.areEqual(creationData.getEditorData().getEnterFrom(), "aigc_sync_image")) || Intrinsics.areEqual(creationData.getEditorData().getEnterFrom(), "aigc_notice_queue_without_draft") || (StringExtKt.isNotNullOrEmpty(aigcType) && aigcType != null && !StringsKt__StringsJVMKt.startsWith$default(aigcType, "real_camera_ai", false, 2, null)))) && g(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean LLJJIJI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<String> listLJJIIJZLJL = LJJIIJZLJL(creationData);
        if (listLJJIIJZLJL != null && TextUtils.equals(creationData.getRecordPropModel().isAigcSyncPropMode(), ProfileManager.VERSION) && (!(listLJJIIJZLJL instanceof Collection) || !listLJJIIJZLJL.isEmpty())) {
            Iterator<T> it = listLJJIIJZLJL.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (FileUtils.LIZJ((String) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
            if (i > 1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LLJJIJIIJIL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<String> listLJJIIJZLJL = LJJIIJZLJL(creationData);
        if (listLJJIIJZLJL != null && TextUtils.equals(creationData.getRecordPropModel().isAigcSyncPropMode(), ProfileManager.VERSION) && (!(listLJJIIJZLJL instanceof Collection) || !listLJJIIJZLJL.isEmpty())) {
            Iterator<T> it = listLJJIIJZLJL.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (FileUtils.LIZJ((String) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
            if (i == 1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean LLJJIJIL(CreationData creationData) {
        String aigcType;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        List<RecordSegmentStickerModel> segmentStickerModels;
        RecordSegmentStickerModel recordSegmentStickerModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        try {
            RecordStickerModel recordStickerModel = creationData.getRecordPropModel().getRecordStickerModel();
            if (recordStickerModel != null && (segmentStickerModels = recordStickerModel.getSegmentStickerModels()) != null && (recordSegmentStickerModel = (RecordSegmentStickerModel) CollectionsKt___CollectionsKt.lastOrNull((List) segmentStickerModels)) != null) {
                aigcType = recordSegmentStickerModel.getAigcType();
            } else {
                aigcType = null;
            }
            if (!Intrinsics.areEqual(aigcType, AIType.AILora.getValue())) {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null) {
                    return false;
                }
                if (aiCreationEditModel.getAigcType() != 4) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "isAILora", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final boolean LLJJJ(CreationData creationData) {
        String aigcType;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUGCLORAData ugcLoraData;
        List<RecordSegmentStickerModel> segmentStickerModels;
        RecordSegmentStickerModel recordSegmentStickerModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        try {
            RecordStickerModel recordStickerModel = creationData.getRecordPropModel().getRecordStickerModel();
            if (recordStickerModel != null && (segmentStickerModels = recordStickerModel.getSegmentStickerModels()) != null && (recordSegmentStickerModel = (RecordSegmentStickerModel) CollectionsKt___CollectionsKt.lastOrNull((List) segmentStickerModels)) != null) {
                aigcType = recordSegmentStickerModel.getAigcType();
            } else {
                aigcType = null;
            }
            if (!Intrinsics.areEqual(aigcType, AIType.AIUGCLora.getValue())) {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) == null || (ugcLoraData = aiCreationEditModel.getUgcLoraData()) == null) {
                    return false;
                }
                if (!Intrinsics.areEqual(ugcLoraData.isLoraUGC(), Boolean.TRUE)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "isAILoraUgc", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final boolean LLJJJJ(CreationData creationData) {
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCNewPipelineData newPipelineData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2;
        Effect effectLJJIIZI;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            for (InfiniPackData infiniPackData : packData) {
                InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                if (editPageEffectData != null && (editPageSlideEffectMobModel2 = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (effectLJJIIZI = LJJIIZI(editPageSlideEffectMobModel2)) != null && C418540GMn.LJJJJIZL(effectLJJIIZI)) {
                    return true;
                }
                InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
                if (editPageEffectData2 != null && (editPageSlideEffectMobModel = editPageEffectData2.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (newPipelineData = aiCreationEditModel.getNewPipelineData()) != null && Intrinsics.areEqual(newPipelineData.getCurrentNewPipeLine(), Boolean.TRUE)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLJJJJJIL(CreationData creationData) {
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String aiCreationSelectedImgPath;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<String> listLJJII = LJJII(creationData);
        if ((listLJJII != null && !listLJJII.isEmpty()) || !LLJI(creationData) || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (aiCreationSelectedImgPath = editPageSlideEffectMobModel.getAiCreationSelectedImgPath()) == null || !FileUtils.LIZJ(aiCreationSelectedImgPath)) {
            return false;
        }
        return true;
    }

    public static final boolean LLJLLIL(CreationData creationData) {
        String description;
        String sourceInfo;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ThirdMetaData metadata = creationData.getThirdPartyShare().getMetadata();
        String strOptString = null;
        if (metadata != null) {
            description = metadata.getDescription();
        } else {
            description = null;
        }
        if (!TextUtils.isEmpty(description)) {
            ThirdMetaData metadata2 = creationData.getThirdPartyShare().getMetadata();
            if (metadata2 != null) {
                sourceInfo = metadata2.getDescription();
            } else {
                sourceInfo = null;
            }
        } else {
            sourceInfo = creationData.getShareModel().getSourceInfo();
        }
        JSONObject jSONObjectLIZJ = C0TQV.LIZJ(sourceInfo);
        if (jSONObjectLIZJ != null) {
            strOptString = jSONObjectLIZJ.optString("product");
        }
        return Intrinsics.areEqual("lv", strOptString);
    }

    public static final boolean LLLI(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        for (Object obj : creationData.getEditorData().getPackData()) {
            Iterator<T> it = ((InfiniPackData) obj).getOriginDataList().iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (((InfiniClipOriginalData) next).isFastImport()) {
                        if (next != null) {
                            if (obj != null) {
                                return true;
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final boolean LLLILZJ(CreationData creationData) {
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        GeneralPostThemeCCGModel generalPostTemplateModel;
        List<CKGenericTemplateModel> data;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        GeneralPostThemeData generalPostThemeData = creationData.getGeneralPostThemeData();
        if ((generalPostThemeData == null || (data = generalPostThemeData.getData()) == null || !(!data.isEmpty())) && (!creationData.fromDraft() || creationData.getEditorData().getPackData().size() != 1 || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0)) == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (generalPostTemplateModel = editPageEffectData.getGeneralPostTemplateModel()) == null || !generalPostTemplateModel.getFromRemoteVideo())) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLIIL(CreationData creationData) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate() && slideGenericTemplateModel.getScene() == GenericTemplateScene.Follow.getIndex() && LLLLIILL(creationData, slideGenericTemplateModel.getTemplateId())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLLLIILLL(String str) {
        if (str == null) {
            return false;
        }
        if (!Intrinsics.areEqual(String.valueOf(InspirationMaterialType.ImageTemplate.getType()), str) && !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.VideoTemplateXingTu.getType()), str) && !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.VideoTemplateVimo.getType()), str) && !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.VideoTemplatePixel.getType()), str) && !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.UlikeVimoTemplate.getType()), str) && !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.UlikeTemplate.getType()), str)) {
            return false;
        }
        return true;
    }

    public static final boolean LLLLLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        AVMusic music = creationData.getEditorData().getAudioData().getMusic();
        if (LLLLLLLLLL(creationData) && !creationData.getEditContextModel().isPhotoMvMode()) {
            return true;
        }
        creationData.fromDraft();
        if (creationData.getEditContextModel().getRecordMode() == 1 && !creationData.fromDraft()) {
            return false;
        }
        if (LLLJ(creationData) && music != null && music.musicType == MusicModel.MusicType.LOCAL.ordinal()) {
            return false;
        }
        if ((!creationData.fromDraft() || creationData.isDynamicRecorder() || !creationData.getEditorData().getAudioData().getMusicModel().isLazyGetStreamMusicUrl()) && music != null) {
            return true;
        }
        return false;
    }

    public static final boolean LLLLLZ(CreationData creationData) {
        String aigcGenerateResourceType;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if ((k0(creationData) || LLLLLLZZ(creationData)) && StudioLivePhotoCompileSwitch.LIZ().getMoveUpArouseThumbnailPanel()) {
            if (AICreationLoraSupportLivePhoto.LIZ()) {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
                if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
                    aigcGenerateResourceType = aiCreationEditModel.getAigcGenerateResourceType();
                } else {
                    aigcGenerateResourceType = null;
                }
                if (!Intrinsics.areEqual(aigcGenerateResourceType, AigcMediaEnum.LivePhoto.getValue())) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static final boolean LLLLLZL(CreationData creationData) {
        ShareToStoryModel shareToStoryModel;
        Boolean boolIsShareOriginVideo;
        ShareToStoryModel shareToStoryModel2;
        String originAwemeId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel3 = creationData.getShareToStoryModel();
        if (shareToStoryModel3 == null || !Intrinsics.areEqual(shareToStoryModel3.isQuickShareToStoryPublish(), Boolean.TRUE) || (shareToStoryModel = creationData.getShareToStoryModel()) == null || (boolIsShareOriginVideo = shareToStoryModel.isShareOriginVideo()) == null || !boolIsShareOriginVideo.booleanValue() || (shareToStoryModel2 = creationData.getShareToStoryModel()) == null || (originAwemeId = shareToStoryModel2.getOriginAwemeId()) == null || StringsKt__StringsKt.isBlank(originAwemeId)) {
            return false;
        }
        if ((creationData.fromDraft() && !creationData.isFromCrash()) || !C01BB.LIZ() || creationData.getPublishModel().getNonCompileShareInfo() == null) {
            return false;
        }
        return true;
    }

    public static final boolean N(CreationData creationData) {
        SlideGenericTemplateModel slideGenericTemplateModel;
        String fromMvSource;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
                if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.getUseGenericTemplate() && slideGenericTemplateModel.getScene() == GenericTemplateScene.Follow.getIndex()) {
                    MvMobModel mvMobModel = slideGenericTemplateModel.getMvMobModel();
                    if (mvMobModel != null) {
                        fromMvSource = mvMobModel.getFromMvSource();
                    } else {
                        fromMvSource = null;
                    }
                    if (StringsKt__StringsJVMKt.equals$default(fromMvSource, "music_detail", false, 2, null)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean Q(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r4.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            r4 = 0
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r3 = r0.getEditPageEffectData()
            if (r3 == 0) goto L50
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r0 = r3.getAigcInfoModel()
            r2 = 0
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcAsyncTemplateInfo r1 = r0.getAigcAsyncTemplateInfo()
            if (r1 == 0) goto L52
            java.lang.String r0 = r1.getTemplateId()
        L2d:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L50
            if (r1 == 0) goto L39
            java.lang.String r2 = r1.getMvSource()
        L39:
            java.lang.String r0 = "dy_video_template_slide_bar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r3.getSlideGenericTemplateModel()
            java.lang.String r0 = r0.getGenericTemplateStr()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L50
            r4 = 1
        L50:
            return r4
        L51:
            r1 = r2
        L52:
            r0 = r2
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.Q(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    public static final boolean R(CreationData creationData) {
        boolean z;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLLLZLLIL(creationData) && !LLLZ(creationData)) {
            z = false;
        } else {
            z = true;
        }
        if (((!LLIFFJFJJ(creationData) || z) && ((!C0TSQ.LIZJ(creationData) || z || !AlbumSupportLivePhoto.LIZ()) && ((creationData.getEditorData().getPackData().size() <= 1 || z || !AlbumSupportLivePhoto.LIZ()) && !LLJILLL(creationData) && !LJIIJJI(creationData, false)))) || C0TWZ.LIZJ(creationData.getLivePhotoModel())) {
            return false;
        }
        return true;
    }

    public static final String T(CreationData creationData) {
        if (creationData == null) {
            return "";
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJJIJIL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((InfiniPackData) it.next()).getEditedData().getHasPixelTemplateEdited() ? 1 : 0));
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static final String U(CreationData creationData) {
        if (creationData == null) {
            return "";
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJJIJIL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((InfiniPackData) it.next()).getEditedData().getHasPixelTemplateStickerEdited() ? 1 : 0));
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static final String V(CreationData creationData) {
        if (creationData == null) {
            return "";
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJJIJIL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((InfiniPackData) it.next()).getEditedData().getHasPixelTemplateTextStickerEdited() ? 1 : 0));
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String W(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r9) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "pos4"
            java.lang.String r3 = "c.s.a.u.aw.sho.inf.cre1"
            java.lang.String r8 = "postscriptText"
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout r7 = LJJJJIZL(r9)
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.W(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):java.lang.String");
    }

    public static final boolean c(CreationData creationData) {
        AICreationEditModel aICreationEditModelLJJIFFI;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getEditorData().getPackData().size() != 1) {
            return LLJILLL(creationData) ? false : false;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (!InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) it.next())) {
                    if (LLJILLL(creationData) || (aICreationEditModelLJJIFFI = LJJIFFI(creationData)) == null || aICreationEditModelLJJIFFI.getAigcType() != 6) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final boolean d(CreationData creationData) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        boolean z = false;
        if (!c(creationData)) {
            return false;
        }
        try {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData != null && InfiniPackDataReviewerExtKt.LJJLIIIJLJLI(infiniPackData)) {
                z = true;
            }
            objCreateFailure = Boolean.valueOf(z);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "isSingleLivePublishAsVideo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static final boolean j(CreationData creationData) {
        InfiniPackData infiniPackData;
        InfiniPackCoverModel coverModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        try {
            if (creationData.getEditorData().isSlides()) {
                return true;
            }
            if (creationData.getEditorData().getPackData().size() == 1 && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null && (coverModel = infiniPackData.getCoverModel()) != null) {
                if (coverModel.getEnterCoverEditFromSlides()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "isSlides", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return ((Boolean) objCreateFailure).booleanValue();
        }
    }

    public static final boolean j0(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLIZLLLIL(creationData) || LLJZ(creationData) || !EnableSimplePublisher.LIZLLL()) {
            return false;
        }
        if (EnableSimplePublisher.LIZJ() != 1 || !EnableSimplePublisher.LIZLLL()) {
            if (EnableSimplePublisher.LIZIZ()) {
                return LLLFZ(creationData);
            }
            if (EnableSimplePublisher.LIZJ() == 3 && EnableSimplePublisher.LIZLLL()) {
                if ((!LLZZZIL(creationData) && !a(creationData)) || y(creationData)) {
                    return false;
                }
            } else {
                if (!EnableSimplePublisher.LIZ()) {
                    return false;
                }
                if (!LLZZZIL(creationData) && !a(creationData)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean l(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getSocialData().getExtraSocialExpressType() != 6 && creationData.getSocialData().getExtraSocialExpressType() != 7 && creationData.getSocialData().getExtraSocialExpressType() != 9 && creationData.getSocialData().getExtraSocialExpressType() != 10 && creationData.getSocialData().getExtraSocialExpressType() != 11) {
            return false;
        }
        return true;
    }

    public static final boolean r(CreationData creationData) {
        String customLayout;
        String dynamicLayout;
        ICloudCompileManager cloudCompileManager;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null && (dynamicLayout = shareToStoryModel.getDynamicLayout()) != null && StringExtKt.isNotNullOrEmpty(dynamicLayout)) {
            DynamicLayout dynamicLayoutLJJJJIZL = LJJJJIZL(creationData);
            if (dynamicLayoutLJJJJIZL != null && (cloudCompileManager = ICloudCompileManagerKt.getCloudCompileManager(dynamicLayoutLJJJJIZL)) != null && (boolValueOf = Boolean.valueOf(cloudCompileManager.isSupportCloudCompile())) != null) {
                return boolValueOf.booleanValue();
            }
            return false;
        }
        ShareToStoryModel shareToStoryModel2 = creationData.getShareToStoryModel();
        if (shareToStoryModel2 != null && (customLayout = shareToStoryModel2.getCustomLayout()) != null && StringExtKt.isNotNullOrEmpty(customLayout) && LJJJ(creationData) == 0) {
            return true;
        }
        return false;
    }

    public static final boolean s(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!j(creationData) && !LLLIZZ(creationData) && !LLZLL(creationData) && !Z(creationData) && !LLLIIIL(creationData) && !Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "comment_video_page") && !LLLLLLZ(creationData) && !LLIILII(creationData) && !LLLLIL(creationData) && !LLIFFJFJJ(creationData)) {
            return true;
        }
        return false;
    }

    public static final boolean w(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        boolean zAreEqual;
        Effect effectLJJIIZI;
        String effectId;
        AIGCUgcFusionToolsData fusionToolsData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        try {
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null) {
                return false;
            }
            AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null) {
                zAreEqual = Intrinsics.areEqual(fusionToolsData.getNeedGenerateSticker(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            if (!zAreEqual && ((effectLJJIIZI = LJJIIZI(editPageSlideEffectMobModel)) == null || !C418540GMn.LJJJJL(effectLJJIIZI))) {
                List<String> list = AigcUgcFusionCommonEffectId.LIZ;
                Effect effectLJJIIZI2 = LJJIIZI(editPageSlideEffectMobModel);
                if (effectLJJIIZI2 != null) {
                    effectId = effectLJJIIZI2.getEffectId();
                } else {
                    effectId = null;
                }
                if (!CollectionsKt___CollectionsKt.contains(list, effectId)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "isUGCFusion", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static final boolean x(CreationData creationData) {
        boolean zBooleanValue;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        AIGCUgcFusionToolsData fusionToolsData;
        Boolean needIntentDetect;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        try {
            infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "isUgcFusionAiProcessTask", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null && (fusionToolsData = aiCreationEditModel.getFusionToolsData()) != null && (needIntentDetect = fusionToolsData.getNeedIntentDetect()) != null) {
            zBooleanValue = needIntentDetect.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!w(creationData) && !zBooleanValue && !LLJJLIIIJLLLLLLLZ(creationData)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean y0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketDefaultSettings r0 = com.ss.android.ugc.aweme.shortvideo.redpacket.RedPacketSettings.LIZ()
            boolean r0 = r0.getEnable()
            r3 = 1
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r4.getEditContextModel()
            int r1 = r0.getActivityVideoType()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r4.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            if (r0 != 0) goto L24
            java.lang.String r0 = ""
        L24:
            boolean r0 = X.C749810TMq.LIZ(r1, r0)
            if (r0 != 0) goto L60
            r2 = 1
        L2b:
            com.ss.ugc.aweme.creative.RedPacketModel r0 = r4.getRedPacketModel()
            com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo r0 = r0.getRedPacketInfo()
            if (r0 == 0) goto L5e
            boolean r1 = r0.isMicroGameSwitchOn()
        L39:
            if (r2 == 0) goto L62
            if (r1 != 0) goto L4d
            com.ss.ugc.aweme.creative.RedPacketModel r0 = r4.getRedPacketModel()
            com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo r0 = r0.getRedPacketInfo()
            if (r0 == 0) goto L62
            boolean r0 = r0.hasPaid()
            if (r0 == 0) goto L62
        L4d:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r4.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            boolean r0 = X.C701330RWe.LJJIJLIJ(r0)
            if (r0 != 0) goto L62
            if (r1 == 0) goto L62
            return r3
        L5e:
            r1 = 0
            goto L39
        L60:
            r2 = 0
            goto L2b
        L62:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.y0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    public static final VideoExposureData LJIIIZ(CreationData creationData) {
        String outputPath;
        String draftDirFilePath;
        String localFinalPath;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
        }
        boolean zIsSaveLocal = false;
        String str = "";
        if (!g(creationData)) {
            outputPath = "";
            draftDirFilePath = "";
        } else {
            InfiniPackData infiniPackData = creationData.getEditorData().getPackData().get(0);
            outputPath = C0TGL.LIZJ(infiniPackData).getOutputPath();
            draftDirFilePath = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getDraftDirFilePath();
        }
        String mainBusinessData = creationData.getMainBusinessData();
        UploadSaveModel saveModel = creationData.getPublishModel().getSaveModel();
        if (saveModel != null) {
            zIsSaveLocal = saveModel.isSaveLocal();
        }
        UploadSaveModel saveModel2 = creationData.getPublishModel().getSaveModel();
        if (saveModel2 != null && (localFinalPath = saveModel2.getLocalFinalPath()) != null) {
            str = localFinalPath;
        }
        return new VideoExposureData(draftDirFilePath, 0.0f, mainBusinessData, outputPath, draftDirFilePath, creationId, zIsSaveLocal, str, creationData.getPublishModel().getSaveModel(), creationData.getEditContextModel().getOriginal(), creationId, creationData.getEditReportModel().getShootWay());
    }

    public static final EditInfoStickerConfigure LJIIJ(CreationData creationData) {
        InfiniPackStickerData stickerData;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        EditInfoStickerConfigure editInfoStickerConfigure = new EditInfoStickerConfigure();
        editInfoStickerConfigure.LIZ = creationData.getEditContextModel().getCreationId();
        editInfoStickerConfigure.LIZIZ = Integer.valueOf(creationData.getEditReportModel().getDraftId());
        creationData.getEditContextModel().getShootMode();
        editInfoStickerConfigure.LIZJ = creationData.getEditReportModel().getShootWay();
        editInfoStickerConfigure.LIZLLL = LJJIL(creationData);
        editInfoStickerConfigure.LJFF = LJJIJLIJ(creationData);
        editInfoStickerConfigure.LJ = MobUtilsKt.LJJJJZ(creationData);
        String absolutePath = C2316521FfD.e.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        editInfoStickerConfigure.LJI = absolutePath;
        new ALambdaS840S0100000_9(creationData, 233);
        creationData.getEditContextModel().getVideoType();
        editInfoStickerConfigure.LJIIIIZZ = new ALambdaS849S0100000_18(creationData, 85);
        editInfoStickerConfigure.LJIIIZ = new ALambdaS849S0100000_18(creationData, 86);
        editInfoStickerConfigure.LJIIJJI = new ALambdaS848S0100000_17(creationData, 184);
        AFLambdaS387S0000000_29 aFLambdaS387S0000000_29 = AFLambdaS387S0000000_29.get$arr$(178);
        Intrinsics.checkNotNullParameter(aFLambdaS387S0000000_29, "<set-?>");
        editInfoStickerConfigure.LJIILIIL = aFLambdaS387S0000000_29;
        AFLambdaS430S0000000_17 aFLambdaS430S0000000_17 = AFLambdaS430S0000000_17.get$arr$(2);
        Intrinsics.checkNotNullParameter(aFLambdaS430S0000000_17, "<set-?>");
        editInfoStickerConfigure.LJIILJJIL = aFLambdaS430S0000000_17;
        AFLambdaS316S0000000_18 aFLambdaS316S0000000_18 = AFLambdaS316S0000000_18.get$arr$(439);
        Intrinsics.checkNotNullParameter(aFLambdaS316S0000000_18, "<set-?>");
        editInfoStickerConfigure.LJIIZILJ = aFLambdaS316S0000000_18;
        editInfoStickerConfigure.LJIJ = false;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0);
        if (infiniPackData != null && (stickerData = infiniPackData.getStickerData()) != null) {
            stickerData.getRecordGrootModel();
        }
        return editInfoStickerConfigure;
    }

    public static final String LJJI(CreationData creationData) {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String musicId;
        Long type;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLIILII(creationData)) {
            return "";
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        Integer numValueOf = null;
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (musicId = slideGenericTemplateModel.getMusicId()) != null && musicId.length() != 0) {
            if (slideGenericTemplateModel != null && (type = slideGenericTemplateModel.getType()) != null) {
                numValueOf = Integer.valueOf((int) type.longValue());
            }
            int index = GenericTemplateType.None.getIndex();
            if (numValueOf != null && numValueOf.intValue() == index) {
                return "none";
            }
            int index2 = GenericTemplateType.Xingtu.getIndex();
            if (numValueOf != null && numValueOf.intValue() == index2) {
                return "xingtu_mv_default";
            }
            int index3 = GenericTemplateType.Vimo.getIndex();
            if (numValueOf != null && numValueOf.intValue() == index3) {
                return "jianying_mv_default";
            }
            int index4 = GenericTemplateType.PixelPlastic.getIndex();
            if (numValueOf != null && numValueOf.intValue() == index4) {
                return "xiangsu_mv_default";
            }
            return "default";
        }
        return "original";
    }

    public static final String LJJIJIIJI(CreationData creationData) {
        String passthoughEffectId;
        boolean z;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String strLJJZZIII = LJJZZIII(creationData);
        String strLJJJJJL = LJJJJJL(creationData);
        CreationModel creationModel = creationData.getEditReportModel().getCreationModel();
        if (creationModel == null || (passthoughEffectId = creationModel.getPassthoughEffectId()) == null) {
            passthoughEffectId = "";
        }
        if (strLJJZZIII.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !LLIZLLLIL(creationData)) {
            if (strLJJJJJL.length() == 0) {
                ToolsLogBusiness.PropInfo propInfo = ToolsLogBusiness.PropInfo.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAllEffectIds result: ");
                sb.append(strLJJZZIII);
                sb.append(", recordPropIds: ");
                sb.append(strLJJZZIII);
                sb.append(", editEffectIds: ");
                sb.append(strLJJJJJL);
                sb.append(", passThrough:");
                sb.append(passthoughEffectId);
                C1G59.LJIILIIL(propInfo, StringBuilderCache.release(sb));
                return LJII(strLJJZZIII, passthoughEffectId);
            }
            String strLJII = LJII(LJII(strLJJZZIII, strLJJJJJL), passthoughEffectId);
            ToolsLogBusiness.PropInfo propInfo2 = ToolsLogBusiness.PropInfo.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getAllEffectIds result: ");
            sb2.append(strLJII);
            sb2.append(", recordPropIds: ");
            sb2.append(strLJJZZIII);
            sb2.append(", editEffectIds: ");
            sb2.append(strLJJJJJL);
            sb2.append(", passThrough:");
            sb2.append(passthoughEffectId);
            C1G59.LJIILIIL(propInfo2, StringBuilderCache.release(sb2));
            return strLJII;
        }
        ToolsLogBusiness.PropInfo propInfo3 = ToolsLogBusiness.PropInfo.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getAllEffectIds result: ");
        sb3.append(strLJJJJJL);
        sb3.append(", recordPropIds: ");
        sb3.append(strLJJZZIII);
        sb3.append(", editEffectIds: ");
        sb3.append(strLJJJJJL);
        sb3.append(", passThrough:");
        sb3.append(passthoughEffectId);
        C1G59.LJIILIIL(propInfo3, StringBuilderCache.release(sb3));
        return LJII(strLJJJJJL, passthoughEffectId);
    }

    public static final int LJJJJI(CreationData creationData) throws Exception {
        List<InfiniPackData> packData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniProjectData editorData = creationData.getEditorData();
        if (editorData != null && (packData = editorData.getPackData()) != null) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJIFFI((InfiniPackData) it.next())) {
                    return 1060;
                }
            }
        }
        if (LLZLL(creationData)) {
            return 1054;
        }
        if (LLLLLLLZIL(creationData)) {
            return 1061;
        }
        if (y(creationData) || (Intrinsics.areEqual(creationData.getEditReportModel().getContentSource(), "auto_product") && Intrinsics.areEqual(creationData.getEditReportModel().getShootWay(), "playlist_auto_product_entrance"))) {
            if (LLLFF(creationData) && y(creationData)) {
                return 1057;
            }
            if (j(creationData)) {
                return 1055;
            }
            if (g(creationData)) {
                return 1050;
            }
            if (LLZZZIL(creationData)) {
                return 1051;
            }
            return 1038;
        }
        if (LLZLLIL(creationData)) {
            if (LLLZLZ(creationData)) {
                return 1052;
            }
            if (!LLLIILIL(creationData)) {
                if (LLLFF(creationData) && LLZLLIL(creationData)) {
                    return 1056;
                }
                if (LLZZZIL(creationData)) {
                    return 1051;
                }
                if (LLLLLJIL(creationData)) {
                    return 1058;
                }
                if (g(creationData)) {
                    return 1050;
                }
                return 1053;
            }
            return 1053;
        }
        if (EditorAnrCrashFixSwitch.LIZ().getDraftTypeCalcCrashOpt()) {
            return -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreationData.getDraftType() unknown type.editReportModel.contentSource:");
        sb.append(creationData.getEditReportModel().getContentSource());
        throw new Exception(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093 A[PHI: r0
      0x0093: PHI (r0v19 java.lang.String) = (r0v18 java.lang.String), (r0v23 java.lang.String) binds: [B:30:0x0086, B:18:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.lang.String> LJJJJL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r5.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJIILIIL(r0)
            if (r0 == 0) goto L16
            r3.add(r1)
            goto L16
        L2d:
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r3.iterator()
        L3c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
            boolean r0 = LLIZLLLIL(r5)
            java.lang.String r1 = ""
            if (r0 == 0) goto L70
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L62
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L62
            java.lang.String r0 = r0.getCustomizedPropId()
            if (r0 != 0) goto L93
        L62:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L6c
            java.lang.String r1 = r0.getMStickerID()
        L6c:
            r4.add(r1)
            goto L3c
        L70:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJIIZILJ(r2)
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto L88
            java.lang.String r0 = r0.getTemplateId()
            if (r0 != 0) goto L93
        L88:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L6c
            java.lang.String r1 = r0.getMStickerID()
            goto L6c
        L93:
            r1 = r0
            goto L6c
        L95:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getMStickerID()
            if (r0 == 0) goto L6c
            r1 = r0
            goto L6c
        La3:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r4.iterator()
        Lac:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 <= 0) goto Lac
            r3.add(r1)
            goto Lac
        Lc3:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJJJL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<java.lang.String> LJJJJLI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r4.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r2 = r0.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJIILIIL(r0)
            if (r0 == 0) goto L16
            r4.add(r1)
            goto L16
        L2d:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r4.iterator()
        L3c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8d
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r1
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJIIZILJ(r1)
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r1.getEditPageEffectData()
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel r0 = r0.getMvMobModel()
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.getProvider()
            if (r0 != 0) goto L68
        L66:
            java.lang.String r0 = ""
        L68:
            r3.add(r0)
            goto L3c
        L6c:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r1.getEditPageEffectData()
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L66
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L66
            int r0 = r0.getProvider()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L68
            goto L66
        L8d:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L9a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb1
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L9a
            r3.add(r1)
            goto L9a
        Lb1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJJJLI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):java.util.List");
    }

    public static final String LJJJLIIL(CreationData creationData) throws IOException {
        boolean z;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Sequence map = SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(creationData.getEditorData().getPackData()), AFLambdaS375S0000000_18.get$arr$(54))), AFLambdaS356S0000000_4.get$arr$(570));
        Iterator it = map.iterator();
        while (true) {
            if (it.hasNext()) {
                if (!Intrinsics.areEqual(it.next(), GeckoXAdapter.INVALID_BUCKET_ID)) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        String str = "";
        if (!z) {
            strJoinToString$default = "";
        } else {
            strJoinToString$default = SequencesKt___SequencesKt.joinToString$default(map, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        String curFilterIds = creationData.getShootModel().getDraftShootModel().getCurFilterIds();
        if (curFilterIds != null) {
            str = curFilterIds;
        }
        if (str.length() != 0 && strJoinToString$default != null && strJoinToString$default.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(',');
            sb.append(strJoinToString$default);
            return StringBuilderCache.release(sb);
        }
        if (str.length() == 0) {
            return strJoinToString$default;
        }
        return str;
    }

    public static final String LJJJLZIJ(CreationData creationData) {
        boolean z;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        GeneralPostThemeCCGModel generalPostTemplateModel;
        InfiniPackData infiniPackData2;
        InfiniEditEffectData editPageEffectData2;
        GeneralPostThemeCCGModel generalPostTemplateModel2;
        List<CKGenericTemplateModel> data;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        GeneralPostThemeData generalPostThemeData = creationData.getGeneralPostThemeData();
        if (generalPostThemeData != null && (data = generalPostThemeData.getData()) != null && (!data.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            GeneralPostThemeData generalPostThemeData2 = creationData.getGeneralPostThemeData();
            if (generalPostThemeData2 == null) {
                return null;
            }
            return generalPostThemeData2.getThemeId();
        }
        if (!creationData.fromDraft() || creationData.getEditorData().getPackData().size() != 1 || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0)) == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (generalPostTemplateModel = editPageEffectData.getGeneralPostTemplateModel()) == null || !generalPostTemplateModel.getFromRemoteVideo() || (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0)) == null || (editPageEffectData2 = infiniPackData2.getEditPageEffectData()) == null || (generalPostTemplateModel2 = editPageEffectData2.getGeneralPostTemplateModel()) == null) {
            return null;
        }
        return generalPostTemplateModel2.getThemeId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final int LJJLIIIJILLIZJL(CreationData creationData) {
        int i;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        int size = 0;
        if ((packData instanceof Collection) && packData.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = packData.iterator();
            i = 0;
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        int i2 = i;
        if (!((Boolean) LivePhotoStatisticFix.LIZ.getValue()).booleanValue()) {
            return i == true ? 1 : 0;
        }
        if (i <= 0) {
            int iLIZJ = C0TWZ.LIZJ(creationData.getLivePhotoModel());
            i2 = iLIZJ;
            if (iLIZJ <= 0) {
                i2 = iLIZJ;
                if (StringExtKt.isNotNullOrEmpty(creationData.getAlbumLiveStatus())) {
                    try {
                        String albumLiveStatus = creationData.getAlbumLiveStatus();
                        if (albumLiveStatus != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) albumLiveStatus, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                            size = listSplit$default.size();
                        }
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        Result.m1866constructorimpl(Unit.INSTANCE);
                        return size;
                    } catch (Throwable th2) {
                        th = th2;
                        iLIZJ = size;
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "getLivePhotoCount", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return iLIZJ;
                    }
                }
            }
        }
        return i2;
    }

    public static final String LJLJJL(CreationData creationData) {
        int shootMode;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getEditContextModel().getOriginal() == 1 && creationData.getEditGameModel().isGame() && TextUtils.equals(creationData.getEditGameModel().getMiniGameLaunchFrom(), "kuaipai")) {
            return "micro_game";
        }
        if (LLLLLJIL(creationData) || ((!LLZLL(creationData) && LLZZZIL(creationData) && creationData.getEditContextModel().getShootMode() != 15 && creationData.getEditContextModel().getShootMode() != 26 && creationData.getEditContextModel().getShootMode() != 9) || (shootMode = creationData.getEditContextModel().getShootMode()) == 2)) {
            return UGCMonitor.TYPE_PHOTO;
        }
        if (shootMode != 14) {
            if (shootMode != 15) {
                if (shootMode == 25 || shootMode == 26) {
                    return "now";
                }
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
            return "fast_shoot";
        }
        return "video_180";
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJLLLL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = X.C0TMS.LJIIZILJ(r4)
            r3 = 1
            if (r0 == 0) goto Ld
            return r3
        Ld:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel r0 = r4.getShootModel()
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData r1 = r0.getMultiEditVideoRecordData()
            r0 = 0
            if (r1 == 0) goto L1a
            java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension> r0 = r1.editSegments
        L1a:
            boolean r0 = com.bytedance.common.utility.Lists.notEmpty(r0)
            if (r0 == 0) goto L4a
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel r0 = r4.getShootModel()
            com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData r0 = r0.getMultiEditVideoRecordData()
            if (r0 == 0) goto L5b
            java.util.ArrayList<com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension> r0 = r0.editSegments
        L2c:
            if (r0 == 0) goto L5b
            java.util.Iterator r1 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L37:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension r0 = (com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension) r0
            boolean r0 = r0.isBusiSticker()
            if (r0 == 0) goto L37
            return r3
        L4a:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel r0 = r4.getShootModel()
            com.ss.ugc.aweme.creative.ShootModel r0 = r0.getDraftShootModel()
            java.lang.String r0 = r0.getVideoSegmentsdesc()
            java.util.ArrayList r0 = com.ss.android.ugc.aweme.shortvideo.ShortVideoContext.LJLLL(r0)
            goto L2c
        L5b:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r4.getEditorData()
            java.util.List r1 = r0.getPackData()
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L72
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L72
        L70:
            r3 = 0
            return r3
        L72:
            java.util.Iterator r2 = r1.iterator()
        L76:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r1.getEditPageEffectData()
            if (r0 == 0) goto L9b
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L9b
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L9b
            boolean r0 = r0.isBusiness()
            if (r0 != r3) goto L9b
            return r3
        L9b:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r1.getEditPageEffectData()
            if (r0 == 0) goto L76
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto L76
            boolean r0 = r0.isBusiness()
            if (r0 != r3) goto L76
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJLLLL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    public static final boolean LLJJJIL(CreationData creationData) {
        List<RecordSegmentStickerModel> segmentStickerModels;
        RecordSegmentStickerModel recordSegmentStickerModel;
        String aigcExtraInfo;
        Object objCreateFailure;
        String inputResource;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (effect = editPageSlideEffectMobModel.getEffect()) != null) {
            return C418540GMn.LJJJLZIJ(effect);
        }
        RecordStickerModel recordStickerModel = creationData.getRecordPropModel().getRecordStickerModel();
        if (recordStickerModel != null && (segmentStickerModels = recordStickerModel.getSegmentStickerModels()) != null && (recordSegmentStickerModel = (RecordSegmentStickerModel) CollectionsKt___CollectionsKt.lastOrNull((List) segmentStickerModels)) != null && (aigcExtraInfo = recordSegmentStickerModel.getAigcExtraInfo()) != null) {
            Object obj = null;
            try {
                AigcInfoExtra aigcInfoExtra = (AigcInfoExtra) CreativeNetworkFactory.LIZLLL().fromJson(aigcExtraInfo, AigcInfoExtra.class);
                if (aigcInfoExtra != null && (inputResource = aigcInfoExtra.getInputResource()) != null) {
                    objCreateFailure = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) inputResource, (CharSequence) "multi_photo", false, 2, (Object) null));
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "isaimulcon2ef", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Boolean bool = (Boolean) obj;
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean LLLII(CreationData creationData) {
        AVMusic music;
        AVChallenge aVChallenge;
        ArrayList<AVChallenge> nonRedundantChallenges;
        AVChallenge aVChallenge2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (C701690RXo.LJ().LIZLLL != null || (((music = creationData.getEditorData().getAudioData().getMusic()) != null && (aVChallenge2 = music.challenge) != null && aVChallenge2.isCommerce) || ((aVChallenge = C701580RXd.LIZ) != null && aVChallenge.isCommerce))) {
            return true;
        }
        List<AVChallenge> challengeList = creationData.getEditChallengeModel().getChallengeList();
        if (!(challengeList instanceof Collection) || !challengeList.isEmpty()) {
            Iterator<T> it = challengeList.iterator();
            while (it.hasNext()) {
                if (((AVChallenge) it.next()).isCommerce) {
                    return true;
                }
            }
        }
        ChallengeCenter challengeCenter = creationData.getEditChallengeModel().getChallengeCenter();
        if (challengeCenter != null && (nonRedundantChallenges = challengeCenter.getNonRedundantChallenges()) != null && !nonRedundantChallenges.isEmpty()) {
            Iterator<AVChallenge> it2 = nonRedundantChallenges.iterator();
            while (it2.hasNext()) {
                if (it2.next().isCommerce) {
                    return true;
                }
            }
        }
        if (!C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(creationData.getCommerceModel())) {
            return true;
        }
        return false;
    }

    public static final String X(CreationData creationData) {
        String speakId;
        FlashMobInfoStruct flashMobInfoStruct;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) p0(creationData)).iterator();
        while (true) {
            speakId = null;
            Object objFromJson = null;
            speakId = null;
            if (!it.hasNext()) {
                break;
            }
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            if (stickerItemModel != null && (stickerItemModel.isTextSticker() || stickerItemModel.isTextTemplateSticker())) {
                try {
                    objFromJson = CukaieManifest.LJ().fromJson(stickerItemModel.extra, SimpleTextStickerData.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "reateton1li", "java/lang/Throwable", ProfileManager.VERSION);
                }
                SimpleTextStickerData simpleTextStickerData = (SimpleTextStickerData) objFromJson;
                if (simpleTextStickerData != null && simpleTextStickerData.getHasReadTextAudio()) {
                    sb.append(simpleTextStickerData.getSpeakerID());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (LL(creationData)) {
            InteractStickerStruct flashMobStickerStruct = creationData.getEditorData().getProjectStickerData().getFlashMobStickerStruct();
            if (flashMobStickerStruct != null && (flashMobInfoStruct = flashMobStickerStruct.flashMobInfo) != null) {
                speakId = flashMobInfoStruct.getSpeakId();
            }
            sb.append(speakId);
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

    public static final boolean b(CreationData creationData) {
        InfiniPackData infiniPackData;
        InfiniPackData infiniPackData2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        boolean z = true;
        if (AiCreationFixLoadMusicConfig.LIZ()) {
            if ((!c(creationData) || LLLLLZIL(creationData)) && ((!LLLLLZIL(creationData) || packData.size() != 1 || (((infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) == null || !InfiniPackDataReviewerExtKt.LJJIJ(infiniPackData2)) && ((FixLivePhotoSaveSwitch.LIZ() & 2) == 0 || !d(creationData)))) && c(creationData))) {
                return false;
            }
            return true;
        }
        if ((!c(creationData) || LLLLLZIL(creationData)) && ((!LLLLLZIL(creationData) || packData.size() != 1 || (((infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) == null || !InfiniPackDataReviewerExtKt.LJJIJ(infiniPackData)) && ((FixLivePhotoSaveSwitch.LIZ() & 2) == 0 || !d(creationData)))) && c(creationData))) {
            z = false;
        }
        if (LJIIJJI(creationData, false)) {
            return false;
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final boolean h0(CreationData creationData) {
        String shootWay;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!LLLLZLLIL(creationData) && !LLLZ(creationData) && (shootWay = creationData.getEditReportModel().getShootWay()) != null) {
            switch (shootWay.hashCode()) {
                case -1731750228:
                    if (!shootWay.equals("single_song")) {
                        return false;
                    }
                    return true;
                case -728228373:
                    if (!shootWay.equals("prop_page")) {
                        return false;
                    }
                    return true;
                case 3094784:
                    if (shootWay.equals("duet")) {
                        return true;
                    }
                    break;
                case 377239212:
                    if (!shootWay.equals("ai_anchor")) {
                        return false;
                    }
                    return true;
                case 598119234:
                    if (!shootWay.equals("draft_again")) {
                        return false;
                    }
                    return true;
                case 669986889:
                    if (!shootWay.equals("direct_shoot")) {
                        return false;
                    }
                    return true;
                case 1423060837:
                    if (!shootWay.equals("mv_page")) {
                        return false;
                    }
                    return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean x0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r6.getCreation()
            r2 = 0
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor r0 = r0.getPageEditor()
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor r0 = r0.getFeature()
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorQuickSave r0 = r0.getQuickSave()
            if (r0 == 0) goto L30
            java.lang.Boolean r1 = r0.getDisableNewShare()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L67
        L30:
            boolean r0 = i(r6)
            if (r0 != 0) goto L67
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.SaveLocalOptShootWayBlackList.LIZ
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r6.getEditReportModel()
            java.lang.String r3 = r0.getShootWay()
            if (r3 == 0) goto Lc1
            int r0 = r3.length()
            if (r0 == 0) goto Lc1
            r0 = 0
        L49:
            r5 = 0
            r4 = 2
            if (r0 != 0) goto L68
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.property.SaveLocalOptShootWayBlackList.LIZ
            java.lang.Object r0 = r1.getValue()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L68
            java.lang.Object r0 = r1.getValue()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r3, r2, r4, r5)
            if (r0 == 0) goto L68
        L67:
            return r2
        L68:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.SaveLocalOptContentTypeBlackList.LIZ
            java.lang.String r3 = LJJIL(r6)
            if (r3 == 0) goto L91
            int r0 = r3.length()
            if (r0 == 0) goto L91
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.property.SaveLocalOptContentTypeBlackList.LIZ
            java.lang.Object r0 = r1.getValue()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L91
            java.lang.Object r0 = r1.getValue()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r3, r2, r4, r5)
            if (r0 == 0) goto L91
            return r2
        L91:
            com.ss.ugc.aweme.creative.PublishModel r0 = r6.getPublishModel()
            java.lang.String r0 = r0.getFixChain()
            if (r0 == 0) goto Lb9
            int r0 = r0.length()
            if (r0 == 0) goto Lb9
            com.ss.ugc.aweme.creative.PublishModel r0 = r6.getPublishModel()
            java.lang.String r0 = r0.getFixChain()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L67
            com.ss.ugc.aweme.creative.PublishModel r0 = r6.getPublishModel()
            boolean r0 = r0.getDisableDeleteTitleChain()
            if (r0 != 0) goto L67
        Lb9:
            boolean r0 = LLZLL(r6)
            if (r0 != 0) goto L67
            r2 = 1
            return r2
        Lc1:
            r0 = 1
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.x0(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    public static final boolean z0(CreationData creationData) {
        boolean zAreEqual;
        String remoteVideoScene;
        boolean z;
        String remoteVideoResourceId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        boolean zLIZ = C746720TAt.LIZ();
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null) {
            zAreEqual = Intrinsics.areEqual(shareToStoryModel.getHasEdit(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        ShareToStoryModel shareToStoryModel2 = creationData.getShareToStoryModel();
        String remoteVideoResourceId2 = null;
        if (shareToStoryModel2 != null) {
            remoteVideoScene = shareToStoryModel2.getRemoteVideoScene();
        } else {
            remoteVideoScene = null;
        }
        if (LJJJ(creationData) == 0) {
            z = true;
        } else {
            z = false;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportRemoteVidPublish hasEdit: ");
        sb.append(zAreEqual);
        sb.append("  enable:");
        sb.append(zLIZ);
        sb.append(" videoScene: ");
        sb.append(remoteVideoScene);
        sb.append(" vid: ");
        ShareToStoryModel shareToStoryModel3 = creationData.getShareToStoryModel();
        if (shareToStoryModel3 != null) {
            remoteVideoResourceId = shareToStoryModel3.getRemoteVideoResourceId();
        } else {
            remoteVideoResourceId = null;
        }
        sb.append(remoteVideoResourceId);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (!zLIZ || zAreEqual || !z || !VideoPublishEditModelExtKt.LJLLILLLL(remoteVideoScene)) {
            return false;
        }
        ShareToStoryModel shareToStoryModel4 = creationData.getShareToStoryModel();
        if (shareToStoryModel4 != null) {
            remoteVideoResourceId2 = shareToStoryModel4.getRemoteVideoResourceId();
        }
        if (TextUtils.isEmpty(remoteVideoResourceId2)) {
            return false;
        }
        return true;
    }

    public static final int LJJIJIL(CreationData creationData) {
        int mode;
        InfiniPackLivePhotoData livePhotoData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Integer forceAwemeType = creationData.getEditReportModel().getForceAwemeType();
        if (forceAwemeType != null && forceAwemeType.intValue() > 0) {
            Integer forceAwemeType2 = creationData.getEditReportModel().getForceAwemeType();
            Intrinsics.checkNotNull(forceAwemeType2);
            return forceAwemeType2.intValue();
        }
        CommentVideoModel commentVideoModel = creationData.getCommentVideoModel();
        if (commentVideoModel != null && commentVideoModel.getType() == 5) {
            if (LLLJ(creationData)) {
                return 134;
            }
            return 133;
        }
        if (!LLLLLLLLLL(creationData) && !LLLF(creationData)) {
            if (LLLLLZIL(creationData)) {
                if (d(creationData)) {
                    return 0;
                }
                return 68;
            }
            if (!C0TWZ.LIZJ(creationData.getLivePhotoModel()) && !c(creationData)) {
                if (j(creationData)) {
                    return 151;
                }
                if (LJZL(creationData)) {
                    return 61;
                }
                if (LLLLLLZ(creationData)) {
                    return 68;
                }
                if (!C0TMS.LJIIZILJ(creationData) && CollectionUtils.isEmpty(C0TMS.LJIIJJI(creationData.getMainBusinessContext(), 2, InteractTrackPage.TRACK_PAGE_EDIT))) {
                    if (!g(creationData)) {
                        return -1;
                    }
                    if (!a(creationData) && ((!LLD(creationData) || LLLLJI(creationData)) && !LLII(creationData))) {
                        return 0;
                    }
                    return 61;
                }
                return 54;
            }
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData != null && (livePhotoData = infiniPackData.getLivePhotoData()) != null) {
                mode = livePhotoData.getMode();
            } else {
                LivePhotoDraftModel livePhotoModel = creationData.getLivePhotoModel();
                if (livePhotoModel != null) {
                    mode = livePhotoModel.getMode();
                }
                if (!LLLJ(creationData) || (LLLLLLZ(creationData) && ((Boolean) BugFixLivephotoAwemeTypeError.LIZ.getValue()).booleanValue())) {
                    return 68;
                }
                return 61;
            }
            Integer numValueOf = Integer.valueOf(mode);
            if (numValueOf != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 2)) {
                return 0;
            }
            if (!LLLJ(creationData)) {
            }
            return 68;
        }
        int iLJLJI = LJLJI(creationData);
        if (iLJLJI != 2) {
            if (iLJLJI != 3) {
                return 53;
            }
            return 67;
        }
        return 66;
    }

    public static final String LJJIL(CreationData creationData) {
        String liveType;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLZLL(creationData)) {
            return "share";
        }
        if (LJIILL(creationData)) {
            return "origin_text";
        }
        if (LJIIIIZZ(creationData)) {
            return "native_text";
        }
        String contentType = creationData.getEditReportModel().getContentType();
        if (creationData.getEditContextModel().isVideoComposerCreation() && contentType != null && contentType.length() != 0) {
            return contentType;
        }
        if (c(creationData)) {
            if (!d(creationData)) {
                return "live_photo";
            }
            return UGCMonitor.TYPE_VIDEO;
        }
        if (C0TWZ.LIZJ(creationData.getLivePhotoModel())) {
            return "live_photo";
        }
        if (LLZIL(creationData)) {
            return "reality";
        }
        if (Intrinsics.areEqual(creationData.getEditReportModel().getShootEnterFrom(), "im_friend_at_to_daily")) {
            return "share";
        }
        if (j(creationData)) {
            return "slides";
        }
        if (LLLLLLZ(creationData)) {
            return "multi_photo";
        }
        if (!LLZZZIL(creationData) && !a(creationData)) {
            if (LLIIJLIL(creationData)) {
                return "ai_upload";
            }
            if (LJLJI(creationData) == 3) {
                return "smart_mv";
            }
            if (LLLLLLLLLL(creationData)) {
                return "mv";
            }
            if (LLLF(creationData)) {
                return "jianying_mv";
            }
            if (LLLFF(creationData)) {
                return "duet_video";
            }
            if (creationData.getLiveModel() != null) {
                LiveModel liveModel = creationData.getLiveModel();
                if (liveModel == null || (liveType = liveModel.getLiveType()) == null) {
                    return "";
                }
                return liveType;
            }
            if (contentType != null && contentType.length() != 0 && !Objects.equals(contentType, UGCMonitor.TYPE_VIDEO)) {
                return contentType;
            }
            if (!((Boolean) BufixNoteContentTypeError.LIZ.getValue()).booleanValue() || (!LLLLZLLIL(creationData) && !LLLZ(creationData))) {
                return UGCMonitor.TYPE_VIDEO;
            }
            return "multi_photo";
        }
        return "slideshow";
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel LJJJZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r8) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJJZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel");
    }

    public static final String LJJL(CreationData creationData) {
        Object next;
        androidx.core.util.Pair<String, String> pairLJI;
        String str;
        List<InteractStickerStruct> listEmptyList;
        String str2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJIL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new ALambdaS901S0100000_17(sb, 156), 30, null);
        androidx.core.util.Pair<String, String> pairLJLL = LJLL(creationData);
        boolean zIsEmpty = TextUtils.isEmpty(pairLJLL.first);
        String str3 = Constants.ACCEPT_TIME_SEPARATOR_SP;
        if (!zIsEmpty) {
            if (TextUtils.isEmpty(sb)) {
                str2 = "";
            } else {
                str2 = Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
            sb.append(str2);
            sb.append(pairLJLL.first);
        }
        List<InteractStickerStruct> allProjectStickerStruct = creationData.getEditorData().getProjectStickerData().getAllProjectStickerStruct();
        List<InfiniPackData> packData2 = creationData.getEditorData().getPackData();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = packData2.iterator();
        while (it.hasNext()) {
            InteractStickerData interactStickerData = ((InfiniPackData) it.next()).getStickerData().getInteractStickerData();
            if (interactStickerData == null || (listEmptyList = interactStickerData.getPluginStickerStructs()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listEmptyList);
        }
        Iterator it2 = CollectionsKt___CollectionsKt.plus((Collection) allProjectStickerStruct, (Iterable) arrayList2).iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((InteractStickerStruct) next).getLiveNoticeStruct() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) next;
        if (interactStickerStruct == null) {
            pairLJI = new androidx.core.util.Pair<>("", "");
        } else {
            pairLJI = C0TMS.LJI(interactStickerStruct);
            Intrinsics.checkNotNullExpressionValue(pairLJI, "getLiveNoticeStickerIds(...)");
        }
        if (!TextUtils.isEmpty(pairLJI.first)) {
            if (TextUtils.isEmpty(sb)) {
                str = "";
            } else {
                str = Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
            sb.append(str);
            sb.append(pairLJI.first);
        }
        if (LLI(creationData, 24)) {
            if (TextUtils.isEmpty(sb)) {
                str3 = "";
            }
            sb.append(str3);
            sb.append("flash_mob");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJJZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):java.lang.String");
    }

    public static final String LJJZZI(CreationData creationData) {
        Object next;
        EpTemplate epTemplate;
        MergedTemplateItem mergedTemplateItem;
        TemplateResponseItem cutSameInfo;
        Music music;
        String musicId;
        String musicId2;
        InfiniEditEffectData editPageEffectData;
        SlideEffectMusicModel slideEffectMusicModel;
        List<String> musicIdList;
        String str;
        boolean z;
        SlideEffectMusicModel slideEffectMusicModel2;
        List<String> musicIdList2;
        InfiniEditEffectData editPageEffectData2;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String musicId3;
        boolean z2;
        String shareMusicId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!TextUtils.isEmpty(creationData.getEditorData().getAudioData().getMusicId())) {
            return creationData.getEditorData().getAudioData().getMusicId();
        }
        if (!TextUtils.isEmpty(creationData.getSocialData().getDeliveredMusicId())) {
            return creationData.getSocialData().getDeliveredMusicId();
        }
        if (!TextUtils.isEmpty(creationData.getEditorData().getAudioData().getMusicModel().getImportMusicId())) {
            return creationData.getEditorData().getAudioData().getMusicModel().getImportMusicId();
        }
        if (LLZLL(creationData)) {
            ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
            if (shareToStoryModel != null) {
                shareMusicId = shareToStoryModel.getShareMusicId();
            } else {
                shareMusicId = null;
            }
            if (!TextUtils.isEmpty(shareMusicId)) {
                ShareToStoryModel shareToStoryModel2 = creationData.getShareToStoryModel();
                if (shareToStoryModel2 == null) {
                    return null;
                }
                return shareToStoryModel2.getShareMusicId();
            }
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        boolean z3 = false;
        if (infiniPackData != null && (editPageEffectData2 = infiniPackData.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData2.getSlideGenericTemplateModel()) != null && (musicId3 = slideGenericTemplateModel.getMusicId()) != null) {
            if (musicId3.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                musicId3 = null;
            }
            if (musicId3 != null) {
                return musicId3;
            }
        }
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InfiniEditEffectData editPageEffectData3 = ((InfiniPackData) next).getEditPageEffectData();
                if (editPageEffectData3 != null && (slideEffectMusicModel2 = editPageEffectData3.getSlideEffectMusicModel()) != null && (musicIdList2 = slideEffectMusicModel2.getMusicIdList()) != null && (!musicIdList2.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniPackData infiniPackData2 = (InfiniPackData) next;
        if (infiniPackData2 != null && (editPageEffectData = infiniPackData2.getEditPageEffectData()) != null && (slideEffectMusicModel = editPageEffectData.getSlideEffectMusicModel()) != null && (musicIdList = slideEffectMusicModel.getMusicIdList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) musicIdList)) != null) {
            return str;
        }
        if (!TextUtils.isEmpty(LJJJJ(creationData))) {
            String strLJLJLJ = LJLJLJ(creationData);
            if (strLJLJLJ != null && (Intrinsics.areEqual("lv", strLJLJLJ) || Intrinsics.areEqual("beautyme", strLJLJLJ) || Intrinsics.areEqual("retouch", strLJLJLJ))) {
                z3 = true;
            }
            if (z3) {
                ThirdMetaData metadata = creationData.getThirdPartyShare().getMetadata();
                if (metadata != null) {
                    musicId2 = metadata.getMusicId();
                } else {
                    musicId2 = null;
                }
                if (!TextUtils.isEmpty(musicId2)) {
                    return musicId2;
                }
            }
        }
        if (LLLF(creationData) && LJLJI(creationData) == 0) {
            CutSameEditData cutSameEditData = creationData.getCutSameEditData();
            if (cutSameEditData != null) {
                musicId = cutSameEditData.getMusicId();
            } else {
                musicId = null;
            }
            if (!TextUtils.isEmpty(musicId)) {
                CutSameEditData cutSameEditData2 = creationData.getCutSameEditData();
                Intrinsics.checkNotNull(cutSameEditData2);
                return cutSameEditData2.getMusicId();
            }
        }
        if (!k(creationData) || LJLJI(creationData) != 2) {
            return null;
        }
        try {
            epTemplate = (EpTemplate) GsonUtil.getGson().fromJson(LJLILLLLZI(creationData).getSvSelectedTemplate(), EpTemplate.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "gpubmuid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            epTemplate = null;
        }
        if (epTemplate == null || (mergedTemplateItem = epTemplate.getMergedTemplateItem()) == null || (cutSameInfo = mergedTemplateItem.getCutSameInfo()) == null || (music = cutSameInfo.getMusic()) == null) {
            return null;
        }
        return music.getMid();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LLILZIL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r10) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLILZIL(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|(1:9)(7:6|(1:8)|74|11|(1:24)(1:21)|25|(2:27|28)(4:29|(1:44)(1:33)|34|(2:45|(6:51|(1:73)(1:57)|58|(1:72)|70|71)(2:49|50))(2:42|43)))|10|74|11|(2:13|24)(0)|25|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.s.a.u.aw.sho.inf.cre1", "isUGCFusionWithAgent", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LLLLII(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r9) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLLII(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    public static final boolean LLLLLLZZ(CreationData creationData) {
        boolean z;
        boolean z2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!j(creationData) || !LLIFFJFJJ(creationData)) {
            return false;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InfiniPackLivePhotoData livePhotoData = ((InfiniPackData) it.next()).getLivePhotoData();
                if (livePhotoData == null || !livePhotoData.isNewSingleLive()) {
                    z = false;
                    break;
                }
            }
            z = true;
        } else {
            z = true;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((InfiniPackData) it2.next()).getOriginDataList().size() != 3) {
                    z2 = false;
                    break;
                }
            }
            z2 = true;
        } else {
            z2 = true;
        }
        C1G59.LJIILIIL(C761940Tnx.LIZIZ, "isNewLiveSlides result:" + z + " data:" + z2);
        if (z && !z2 && (FixLivePhotoSaveSwitch.LIZ() & 8) != 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (((InfiniPackData) next).getOriginDataList().size() != 3) {
                    arrayList2.add(next);
                }
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                InfiniPackData infiniPackData = (InfiniPackData) it4.next();
                InfiniPackLivePhotoData livePhotoData2 = infiniPackData.getLivePhotoData();
                if (livePhotoData2 != null) {
                    numValueOf = Integer.valueOf(livePhotoData2.getVersion());
                } else {
                    numValueOf = null;
                }
                LivePhotoImportErrorMobUtilsKt.LIZ(numValueOf, Integer.valueOf(infiniPackData.getOriginDataList().size()), "isNewLiveSlides live photo originDataList size error");
            }
        }
        return z;
    }

    public static final boolean LLLLLZIL(CreationData creationData) {
        Object objCreateFailure;
        boolean z;
        boolean z2;
        Integer numValueOf;
        List<InfiniClipOriginalData> originDataList;
        InfiniPackLivePhotoData livePhotoData;
        List<InfiniClipOriginalData> originDataList2;
        AICreationEditModel aICreationEditModelLJJIFFI;
        AigcLivePhotoInfo aigcLivePhotoInfoLJJIIJ;
        boolean z3;
        InfiniPackData infiniPackData;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        try {
            if (packData.size() == 1 && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && InfiniPackDataReviewerExtKt.LJJJLZIJ(infiniPackData)) {
                z3 = true;
            } else {
                z3 = false;
            }
            objCreateFailure = Boolean.valueOf(z3);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "isNewSingleLive", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        Integer numValueOf2 = null;
        if (!((Boolean) objCreateFailure).booleanValue() && ((!LLJILLL(creationData) && !LJIIJJI(creationData, false)) || C702620RaT.LIZJ(creationData, null, 2) != 1 || ((((aICreationEditModelLJJIFFI = LJJIFFI(creationData)) == null || aICreationEditModelLJJIFFI.getAigcType() != 6) && ((aigcLivePhotoInfoLJJIIJ = LJJIIJ(creationData)) == null || aigcLivePhotoInfoLJJIIJ.getAiType() != 6)) || !StudioLivePhotoCompileSwitch.LIZIZ() || !StudioLivePhotoCompileSwitch.LIZ().getAiCreationLoraSupport()))) {
            z = false;
        } else {
            z = true;
        }
        try {
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(packData, 0);
            if (infiniPackData2 != null && (originDataList2 = infiniPackData2.getOriginDataList()) != null && originDataList2.size() != 3) {
                z2 = false;
            } else {
                z2 = true;
            }
            C1G59.LJIILIIL(C761940Tnx.LIZIZ, "isNewSingleLive result:" + z + " data:" + z2);
            if (z && !z2 && (FixLivePhotoSaveSwitch.LIZ() & 8) != 0) {
                InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData);
                if (infiniPackData3 != null && (livePhotoData = infiniPackData3.getLivePhotoData()) != null) {
                    numValueOf = Integer.valueOf(livePhotoData.getVersion());
                } else {
                    numValueOf = null;
                }
                InfiniPackData infiniPackData4 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData);
                if (infiniPackData4 != null && (originDataList = infiniPackData4.getOriginDataList()) != null) {
                    numValueOf2 = Integer.valueOf(originDataList.size());
                }
                LivePhotoImportErrorMobUtilsKt.LIZ(numValueOf, numValueOf2, "isNewSingleLive live photo originDataList size error");
                return z;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.inf.cre1", "isNewSingleLive", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJI(C761940Tnx.LIZIZ, "isNewSingleLive error: " + th2.getMessage());
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LLZZZZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLZZZZ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }

    public static final void b0(CreationData creationData) {
        String musicId;
        com.ss.ugc.aweme.music.Music music;
        Activity activity;
        String activityExtraJson;
        com.ss.android.ugc.aweme.services.social.composer.slabs.Music music2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Creation creation = creationData.getCreation();
        if (creation == null) {
            return;
        }
        PublishComposer publish = creation.getPublish();
        if (publish != null) {
            ComposerExt.LJII(creationData, publish);
        }
        if (creation.getBizData() instanceof BizDataCompat) {
            VideoComposer oldEditor = creation.getOldEditor();
            if (oldEditor == null || (music2 = oldEditor.getMusic()) == null || (musicId = music2.getId()) == null) {
                EditComposerCompat editor = creation.getEditor();
                if (editor != null && (music = editor.getMusic()) != null) {
                    musicId = music.getMusicId();
                } else {
                    musicId = null;
                }
            }
            BizData bizData = creation.getBizData();
            Intrinsics.checkNotNull(bizData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.common.BizDataCompat");
            BizDataCompat bizDataCompat = (BizDataCompat) bizData;
            Intrinsics.checkNotNullParameter(bizDataCompat, "<this>");
            CreationData creationDataLJI = ComposerExt.LJI(creationData, bizDataCompat);
            creationDataLJI.getPassThroughData().setUnModifyPublishParams(bizDataCompat.parseUnModifyPublishParams());
            Integer awemeType = bizDataCompat.getAwemeType();
            if (awemeType != null) {
                awemeType.intValue();
                creationDataLJI.getEditReportModel().setForceAwemeType(bizDataCompat.getAwemeType());
            }
            String scanId = bizDataCompat.getScanId();
            if ((!StringsKt__StringsKt.isBlank(scanId)) && scanId != null) {
                creationDataLJI.getScanModel().getEditScanModel().setScanId(scanId);
            }
            String scanTosId = bizDataCompat.getScanTosId();
            if ((!StringsKt__StringsKt.isBlank(scanTosId)) && scanTosId != null) {
                creationDataLJI.getScanModel().getEditScanModel().setSrcImageTosId(scanTosId);
            }
            List<ScanResultCrop> scanCrops = bizDataCompat.getScanCrops();
            if (scanCrops != null) {
                creationDataLJI.getScanModel().getEditScanModel().setScanCrops(scanCrops);
            }
            String musicPublishFrom = bizDataCompat.getMusicPublishFrom();
            if (musicPublishFrom != null && (!StringsKt__StringsKt.isBlank(musicPublishFrom))) {
                creationDataLJI.getEditReportModel().setMusicPublishFrom(musicPublishFrom);
            }
            String musicSelectedFrom = bizDataCompat.getMusicSelectedFrom();
            if ((!StringsKt__StringsKt.isBlank(musicSelectedFrom)) && musicSelectedFrom != null) {
                creationDataLJI.getEditorData().getAudioData().getMusicModel().setSelectedFrom(musicSelectedFrom);
            }
            if (Intrinsics.areEqual(creationDataLJI.getEditReportModel().getShootWay(), "others_share") && (activity = bizDataCompat.getActivity()) != null && (activityExtraJson = activity.getActivityExtraJson()) != null) {
                creationDataLJI.getEditReportModel().setActivityExtraJson(activityExtraJson);
            }
            creationDataLJI.getSafeData().setNeedUploadAudioFrame(Intrinsics.areEqual(bizDataCompat.getNeedUploadAudioFrames(), Boolean.TRUE));
            if (musicId == null || StringsKt__StringsKt.isBlank(musicId)) {
                AVMusic aVMusic = C701690RXo.LJ().LIZ;
                if (aVMusic != null) {
                    musicId = aVMusic.getMusicId();
                } else {
                    musicId = null;
                }
            }
            creationDataLJI.setSocialData(bizDataCompat.parseSocialData(musicId));
            String contentType = bizDataCompat.getContentType();
            if (contentType != null && (!StringsKt__StringsKt.isBlank(contentType))) {
                creationDataLJI.getEditReportModel().setContentType(contentType);
            }
            String shootWay = bizDataCompat.getShootWay();
            if (shootWay != null && (!StringsKt__StringsKt.isBlank(shootWay))) {
                creationDataLJI.getEditReportModel().setShootWay(shootWay);
            }
            String shootEnterFrom = bizDataCompat.getShootEnterFrom();
            if (shootEnterFrom != null && (!StringsKt__StringsKt.isBlank(shootEnterFrom))) {
                creationDataLJI.getEditReportModel().setShootEnterFrom(shootEnterFrom);
            }
            String shootEnterMethod = bizDataCompat.getShootEnterMethod();
            if (shootEnterMethod != null && (!StringsKt__StringsKt.isBlank(shootEnterMethod))) {
                creationDataLJI.getEditReportModel().setShootEnterMethod(shootEnterMethod);
            }
            CommentVideoConfig commentVideoConfig = bizDataCompat.getCommentVideoConfig();
            if (commentVideoConfig != null) {
                creationDataLJI.setCommentVideoModel(commentVideoConfig.getCommentVideoModel());
                return;
            }
            return;
        }
        BizData bizData2 = creation.getBizData();
        if (bizData2 == null) {
            return;
        }
        ComposerExt.LJI(creationData, bizData2);
    }

    public static final boolean n0(CreationData creationData) {
        String strW;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<String> listLJJJI = LJJJI(creationData);
        if ((listLJJJI != null && !((ArrayList) listLJJJI).isEmpty()) || (((strW = W(creationData)) != null && !StringsKt__StringsKt.isBlank(strW)) || C758310Ti6.LIZ(creationData.getNleCoverEditDraftModel()) || C676810QZw.LIZIZ(creationData.getAdvanceEditorModel().getTransitionEffectList()) || LJLLLLLL(creationData) || C0RQX.LJJ(creationData.getEditDuetModel().getDuetLayout()))) {
            return true;
        }
        ArrayList<TimeSpeedModelExtension> arrayListLJJIJIIJIL = LJJIJIIJIL(creationData);
        if (arrayListLJJIJIIJIL != null) {
            Iterator<TimeSpeedModelExtension> it = arrayListLJJIJIIJIL.iterator();
            while (it.hasNext()) {
                if (it.next().isSupportExtractFrame()) {
                    return true;
                }
            }
        }
        String propId = creationData.getRecordPropModel().getPropId();
        if ((propId != null && propId.length() != 0 && !TextUtils.equals(creationData.getRecordPropModel().getPropId(), "0") && !LLJJIII(creationData) && ((!Intrinsics.areEqual(creationData.getEditorData().getEnterFrom(), "aigc_notice_queue_without_draft") && !Intrinsics.areEqual(creationData.getEditorData().getEnterFrom(), "aigc_sync_image")) || !LLZZZIL(creationData))) || LLLLLLLLLL(creationData) || LLLF(creationData) || LLIIIL(creationData)) {
            return true;
        }
        if ((Z(creationData) && LLLLLLZ(creationData)) || LJIIIIZZ(creationData)) {
            return true;
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it2 = packData.iterator();
            while (it2.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJLJ((InfiniPackData) it2.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LLLLLLJ(CreationData creationData, InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLLLLIL(creationData, infiniPackData) && LJJLIIIJL(creationData, infiniPackData) != null) {
            return true;
        }
        return false;
    }

    public static final String LJJLIIIJL(CreationData creationData, InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        AlbumAutoFilmCCGModel albumAutoFilmModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if ((infiniPackData != null || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null) && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (albumAutoFilmModel = editPageEffectData.getAlbumAutoFilmModel()) != null) {
            return albumAutoFilmModel.getInsertBeatMusicId();
        }
        return null;
    }

    public static final boolean LLIIII(CreationData creationData, boolean z) {
        IUploadInfoService iUploadInfoServiceLIZJ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (TextUtils.isEmpty(LJJIJIIJI(creationData)) || TextUtils.equals(LJJIJIIJI(creationData), "0")) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUploadInfoService.class, false);
            if (serviceFromMap != null) {
                iUploadInfoServiceLIZJ = (IUploadInfoService) serviceFromMap;
            } else {
                iUploadInfoServiceLIZJ = UploadInfoServiceImpl.LIZJ();
            }
            if (TextUtils.isEmpty(iUploadInfoServiceLIZJ.LIZ(creationData, z))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LLLLIILL(CreationData creationData, String str) {
        RecordInspireModel recordInspireModel;
        String materialId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (str == null || (recordInspireModel = creationData.getRecordInspireModel()) == null || !LLLLIILLL(recordInspireModel.getMaterialType()) || (materialId = recordInspireModel.getMaterialId()) == null || StringsKt__StringsKt.isBlank(materialId)) {
            return false;
        }
        return Intrinsics.areEqual(str, recordInspireModel.getMaterialId());
    }

    public static final boolean LLLLLLIL(CreationData creationData, InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        AlbumAutoFilmCCGModel albumAutoFilmModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (infiniPackData == null) {
            infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        }
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (albumAutoFilmModel = editPageEffectData.getAlbumAutoFilmModel()) == null || !albumAutoFilmModel.isMusicAutoFilm()) {
            return false;
        }
        return true;
    }

    public static final boolean LLZLI(CreationData creationData, String effectId) {
        EditInsertPropParam editInsertPropParam;
        List<String> customPropIds;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        if (!LLLLII(creationData) || effectId.length() == 0) {
            return false;
        }
        if (!Intrinsics.areEqual(creationData.getRecordPropModel().isDefaultProp(), ProfileManager.VERSION) && ((editInsertPropParam = creationData.getRecordPropModel().getEditInsertPropParam()) == null || (customPropIds = editInsertPropParam.getCustomPropIds()) == null || !customPropIds.contains(effectId))) {
            return false;
        }
        return true;
    }

    public static final void d0(CreationData creationData, AigcLivePhotoInfo aigcLivePhotoInfo) {
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null) {
            aigcInfoModel.setAigcLivePhotoInfo(aigcLivePhotoInfo);
        }
    }

    public static final void f0(CreationData creationData, String ugcId) {
        TimeSpeedModelExtension timeSpeedModelExtension;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(ugcId, "ugcId");
        ArrayList<TimeSpeedModelExtension> arrayListLJJIJIIJIL = LJJIJIIJIL(creationData);
        if (arrayListLJJIJIIJIL != null && (timeSpeedModelExtension = (TimeSpeedModelExtension) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJIJIIJIL, 0)) != null) {
            StickerInfo stickerInfo = timeSpeedModelExtension.getStickerInfo();
            if (stickerInfo != null) {
                stickerInfo.setEffectUGCId(ugcId);
            }
            StickerInfo stickerInfo2 = creationData.getStickerInfo();
            if (stickerInfo2 != null) {
                stickerInfo2.setEffectUGCId(ugcId);
            }
        }
    }

    public static final boolean r0(CreationData creationData, boolean z) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!TextUtils.equals("upload", LJJIJLIJ(creationData)) || Z(creationData)) {
            return false;
        }
        String svRecommendTemplateList = LJLILLLLZI(creationData).getSvRecommendTemplateList();
        if ((svRecommendTemplateList == null || svRecommendTemplateList.length() <= 0) && !C0(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean K(CreationData creationData, InfiniResourceMode mode) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (!LLLFF(creationData) || !y(creationData) || creationData.getEditorData().getPackData().size() != 1) {
            return false;
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData());
        if (infiniPackData.getOriginDataList().size() == 1 && ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getType() == mode) {
            return true;
        }
        return false;
    }

    public static final String LJII(String str, String str2) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !Intrinsics.areEqual(str, Constants.ACCEPT_TIME_SEPARATOR_SP) && !Intrinsics.areEqual(str, "0")) {
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && !Intrinsics.areEqual(str2, Constants.ACCEPT_TIME_SEPARATOR_SP) && !Intrinsics.areEqual(str2, "0")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(',');
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        if (Intrinsics.areEqual(str2, Constants.ACCEPT_TIME_SEPARATOR_SP) || Intrinsics.areEqual(str2, "0") || str2 == null) {
            return "";
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIJJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r4, boolean r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment r0 = com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment.LIZ
            boolean r0 = com.ss.android.ugc.aweme.toolbar.AILivePhotoEditToolbarExperiment.LIZIZ()
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L52
            boolean r0 = LLJJJ(r4)
            if (r0 != 0) goto L1b
            boolean r0 = LLJJIJIL(r4)
            if (r0 == 0) goto L37
        L1b:
            boolean r0 = LLLLIL(r4)
            if (r0 != 0) goto L37
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = LJJIFFI(r4)
            if (r0 == 0) goto L53
            java.lang.String r1 = r0.getAigcGenerateResourceType()
        L2b:
            com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum r0 = com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum.Video
            java.lang.String r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L49
        L37:
            boolean r0 = r4.realFromDraft()
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo r0 = LJJIIJ(r4)
            if (r0 == 0) goto L52
            boolean r0 = r0.taskIsCompleteButNotUpdate()
            if (r0 != r2) goto L52
        L49:
            if (r5 == 0) goto L51
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo r0 = LJJIIJ(r4)
            if (r0 != 0) goto L52
        L51:
            r3 = 1
        L52:
            return r3
        L53:
            r1 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJIIJJI(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, boolean):boolean");
    }

    public static final boolean LLI(CreationData creationData, int i) {
        List<InteractStickerStruct> pluginStickerStructs;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            for (InfiniPackData infiniPackData : packData) {
                Intrinsics.checkNotNullParameter(infiniPackData, "<this>");
                InteractStickerData interactStickerData = infiniPackData.getStickerData().getInteractStickerData();
                if (interactStickerData != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null && (!(pluginStickerStructs instanceof Collection) || !pluginStickerStructs.isEmpty())) {
                    Iterator<T> it = pluginStickerStructs.iterator();
                    while (it.hasNext()) {
                        if (((InteractStickerStruct) it.next()).getType() == i) {
                            return true;
                        }
                    }
                }
            }
        }
        if (creationData.getEditorData().getProjectStickerData().hasInteractionSticker(i)) {
            return true;
        }
        return false;
    }

    public static final boolean LLJZIJLIL(CreationData creationData, AVMusic aVMusic) {
        String str;
        String mid;
        Object objFirstOrNull;
        UrlModel playUrl;
        List<String> urlList;
        UrlModel urlModel;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        EditMusicModel musicModel = creationData.getEditorData().getAudioData().getMusicModel();
        if (musicModel.getSingleSongMusic() != null && musicModel.getSingleSongMergedMusic() != null) {
            Object objFirstOrNull2 = null;
            if (aVMusic != null) {
                str = aVMusic.mid;
            } else {
                str = null;
            }
            Music singleSongMergedMusic = musicModel.getSingleSongMergedMusic();
            if (singleSongMergedMusic != null) {
                mid = singleSongMergedMusic.getMid();
            } else {
                mid = null;
            }
            if (Intrinsics.areEqual(str, mid)) {
                if (aVMusic != null && (urlModel = aVMusic.playUrl) != null && (urlList2 = urlModel.getUrlList()) != null) {
                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2);
                } else {
                    objFirstOrNull = null;
                }
                Music singleSongMergedMusic2 = musicModel.getSingleSongMergedMusic();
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

    public static final void c0(InfiniComposer composer, CreationData creationData) {
        boolean z;
        List<ClipComposer> clips;
        ClipComposer clipComposer;
        String voicePath;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(composer, "composer");
        creationData.getEditorData().setEnterFrom(composer.getEnterFrom());
        creationData.getEditorData().getAudioData().restoreFirstTime(composer.getAudio());
        EditMusicModel musicModel = creationData.getEditorData().getAudioData().getMusicModel();
        PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) composer.getPacks());
        if (packComposer != null && (clips = packComposer.getClips()) != null && (clipComposer = (ClipComposer) CollectionsKt___CollectionsKt.firstOrNull((List) clips)) != null && (voicePath = clipComposer.getVoicePath()) != null && voicePath.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        musicModel.setVoiceVolumeDisable(z);
    }

    public static final boolean l0(CreationData creationData, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString("shareId");
        String strOptString2 = jSONObject.optString("videoId");
        String strOptString3 = jSONObject.optString("pictureId");
        String strOptString4 = jSONObject.optString("templateId");
        if (strOptString == null || StringsKt__StringsKt.isBlank(strOptString)) {
            if (strOptString2 == null || StringsKt__StringsKt.isBlank(strOptString2)) {
                if (strOptString3 == null || StringsKt__StringsKt.isBlank(strOptString3)) {
                    if (strOptString4 == null || StringsKt__StringsKt.isBlank(strOptString4)) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static final String LJJJJJ(CreationData creationData, InfiniPackData infiniPackData) {
        InfiniEditEffectData editPageEffectData;
        AlbumAutoFilmCCGModel albumAutoFilmModel;
        String mvSource;
        AlbumAutoFilmCCGModel albumAutoFilmModel2;
        String mvSource2;
        InfiniEditEffectData editPageEffectData2;
        GeneralPostThemeCCGModel generalPostTemplateModel;
        String mvSource3;
        GeneralPostThemeCCGModel generalPostTemplateModel2;
        String mvSource4;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (LLLILZJ(creationData)) {
            if (infiniPackData != null) {
                InfiniEditEffectData editPageEffectData3 = infiniPackData.getEditPageEffectData();
                if (editPageEffectData3 == null || (generalPostTemplateModel2 = editPageEffectData3.getGeneralPostTemplateModel()) == null || (mvSource4 = generalPostTemplateModel2.getMvSource()) == null) {
                    return "general_post";
                }
                return mvSource4;
            }
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0);
            if (infiniPackData2 == null || (editPageEffectData2 = infiniPackData2.getEditPageEffectData()) == null || (generalPostTemplateModel = editPageEffectData2.getGeneralPostTemplateModel()) == null || (mvSource3 = generalPostTemplateModel.getMvSource()) == null) {
                return "general_post";
            }
            return mvSource3;
        }
        if (LIZIZ(creationData)) {
            if (infiniPackData != null) {
                InfiniEditEffectData editPageEffectData4 = infiniPackData.getEditPageEffectData();
                if (editPageEffectData4 == null || (albumAutoFilmModel2 = editPageEffectData4.getAlbumAutoFilmModel()) == null || (mvSource2 = albumAutoFilmModel2.getMvSource()) == null) {
                    return "album_ai_upload";
                }
                return mvSource2;
            }
            InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0);
            if (infiniPackData3 == null || (editPageEffectData = infiniPackData3.getEditPageEffectData()) == null || (albumAutoFilmModel = editPageEffectData.getAlbumAutoFilmModel()) == null || (mvSource = albumAutoFilmModel.getMvSource()) == null) {
                return "album_ai_upload";
            }
            return mvSource;
        }
        return "";
    }

    public static final String LJLJL(CreationData creationData, boolean z) {
        String strRelease;
        SimpleTextStickerData simpleTextStickerData;
        String voiceEffectId;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ArrayList arrayList = new ArrayList();
        if (LLFII(creationData)) {
            for (InfiniPackData infiniPackData : creationData.getEditorData().getPackData()) {
                if (InfiniPackDataReviewerExtKt.LJJII(infiniPackData) && infiniPackData.getStickerData().getInfoStickerModel() != null) {
                    InfoStickerModel infoStickerModel = infiniPackData.getStickerData().getInfoStickerModel();
                    Intrinsics.checkNotNull(infoStickerModel);
                    for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                        if (stickerItemModel != null && stickerItemModel.isTextSticker() && (simpleTextStickerData = (SimpleTextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, SimpleTextStickerData.class)) != null && simpleTextStickerData.getHasReadTextAudio() && (voiceEffectId = simpleTextStickerData.getVoiceEffectId()) != null) {
                            arrayList.add(voiceEffectId);
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        String strRelease2 = "";
        for (int i = 0; i < size; i++) {
            if (i == 0) {
                strRelease2 = (String) arrayList.get(i);
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('\"');
                    sb.append(strRelease2);
                    sb.append('\"');
                    strRelease2 = StringBuilderCache.release(sb);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append(',');
                if (z) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('\"');
                    sb3.append(arrayList);
                    sb3.append("[i]\"");
                    strRelease = StringBuilderCache.release(sb3);
                } else {
                    strRelease = (String) arrayList.get(i);
                }
                sb2.append(strRelease);
                strRelease2 = StringBuilderCache.release(sb2);
            }
        }
        return strRelease2;
    }

    public static final void a0(CreationData creationData, AVChallenge aVChallenge) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (aVChallenge == null) {
            return;
        }
        String strReplace$default = null;
        if (!TextUtils.isEmpty(creationData.getPublishModel().getText())) {
            PublishModel publishModel = creationData.getPublishModel();
            String text = creationData.getPublishModel().getText();
            if (text != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(aVChallenge.challengeName);
                sb.append(' ');
                strReplace$default = StringsKt__StringsJVMKt.replace$default(text, StringBuilderCache.release(sb), "", false, 4, (Object) null);
            }
            publishModel.setText(strReplace$default);
        }
        List<TextExtraStruct> textExtra = creationData.getPublishModel().getTextExtra();
        if (textExtra != null && !textExtra.isEmpty() && creationData.getPublishModel().getTextExtra() != null) {
            for (TextExtraStruct textExtraStruct : creationData.getPublishModel().getTextExtra()) {
                if (aVChallenge.challengeName.equals(textExtraStruct.getHashTagName())) {
                    creationData.getPublishModel().getTextExtra().remove(textExtraStruct);
                    if (creationData.getPublishModel().getTextExtra() != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('#');
                        sb2.append(aVChallenge.challengeName);
                        sb2.append(' ');
                        int length = StringBuilderCache.release(sb2).length();
                        for (TextExtraStruct textExtraStruct2 : creationData.getPublishModel().getTextExtra()) {
                            if (textExtraStruct2.getStart() >= textExtraStruct.getEnd()) {
                                textExtraStruct2.setStart(textExtraStruct2.getStart() - length);
                                textExtraStruct2.setEnd(textExtraStruct2.getEnd() - length);
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static final void e0(CreationData creationData, Function1<? super AigcLivePhotoInfo, Unit> builder) {
        InfiniEditEffectData editPageEffectData;
        AigcInfoModel aigcInfoModel;
        AigcLivePhotoInfo aigcLivePhotoInfoCopy;
        InfiniEditEffectData editPageEffectData2;
        AigcInfoModel aigcInfoModel2;
        AigcLivePhotoInfo aigcLivePhotoInfo;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (aigcInfoModel = editPageEffectData.getAigcInfoModel()) != null) {
            InfiniPackData infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
            if (infiniPackData2 != null && (editPageEffectData2 = infiniPackData2.getEditPageEffectData()) != null && (aigcInfoModel2 = editPageEffectData2.getAigcInfoModel()) != null && (aigcLivePhotoInfo = aigcInfoModel2.getAigcLivePhotoInfo()) != null && (aigcLivePhotoInfoCopy = aigcLivePhotoInfo.copy(aigcLivePhotoInfo.mode, aigcLivePhotoInfo.fromTaskId, aigcLivePhotoInfo.taskId, aigcLivePhotoInfo.taskStatus, aigcLivePhotoInfo.effect, aigcLivePhotoInfo.taskProgress, aigcLivePhotoInfo.estimatedMinutes, aigcLivePhotoInfo.isSyncToAsync, aigcLivePhotoInfo.originalImage, aigcLivePhotoInfo.livePhotoResult, aigcLivePhotoInfo.aiType, aigcLivePhotoInfo.scene, aigcLivePhotoInfo.draftIsAutoUpdate, aigcLivePhotoInfo.isAigcRequestingUseExpand, aigcLivePhotoInfo.isAigcRequestingUseErase, aigcLivePhotoInfo.loraAigcInfoExtra, aigcLivePhotoInfo.extra)) != null) {
                builder.invoke(aigcLivePhotoInfoCopy);
            } else {
                aigcLivePhotoInfoCopy = null;
            }
            aigcInfoModel.setAigcLivePhotoInfo(aigcLivePhotoInfoCopy);
        }
    }

    public static final boolean m0(CreationData creationData, String str) {
        JSONObject jSONObjectLIZJ;
        boolean z;
        String strOptString;
        boolean z2;
        Object objCreateFailure;
        boolean zBooleanValue;
        boolean z3;
        boolean z4;
        boolean z5;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (str == null || (jSONObjectLIZJ = C0TQV.LIZJ(str)) == null) {
            return false;
        }
        String strOptString2 = jSONObjectLIZJ.optString("stickerId");
        if (!TextUtils.isEmpty(strOptString2) && !TextUtils.equals(strOptString2, "0")) {
            z = true;
        } else {
            z = false;
        }
        boolean zAreEqual = Intrinsics.areEqual(jSONObjectLIZJ.optString("product"), "retouch");
        Object obj = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                strOptString = new JSONObject(str).optString("source_type");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "shosxtandjyanc6soty", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else {
            strOptString = null;
        }
        boolean zAreEqual2 = Intrinsics.areEqual(strOptString, "douyin_beauty_me");
        String strOptString3 = jSONObjectLIZJ.optString("editType");
        if (!TextUtils.isEmpty(strOptString3) && TextUtils.equals(strOptString3, "text_to_image")) {
            z2 = true;
        } else {
            z2 = false;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObjectLIZJ.optJSONArray("capabilities");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            objCreateFailure = Boolean.valueOf(z5);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "shosxtandjyanc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (JYToolAnchorLocalUploadEnabled.LIZ() && C0TQV.LIZIZ(jSONObjectLIZJ)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (C0TQV.LIZ(jSONObjectLIZJ) != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult();
        if ((!zAreEqual || !zAreEqual2) && !z && !z2 && !zBooleanValue && !z3 && !z4) {
            return false;
        }
        return true;
    }

    public static final boolean LLJJL(CreationData creationData, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (A0(creationData, z, bool) && C723980SLh.LIZ()) {
            return true;
        }
        return false;
    }

    public static final boolean A0(CreationData creationData, boolean z, Boolean bool) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (z && !LLLFF(creationData) && !LLJJI(creationData) && !LLLLIL(creationData) && !C0TWZ.LIZJ(creationData.getLivePhotoModel()) && !LLD(creationData) && UnitExtensionKt.isNotTrue(bool)) {
            return true;
        }
        return false;
    }
}
